package com.itmecasey.skyblockresources.compat;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.InventoryStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

/**
 * Wraps Fabric Transfer API ({@link ItemStorage#SIDED}, {@link FluidStorage#SIDED}) behind the
 * same {@link IItemHandler} / {@link IFluidHandler} helpers used on Forge 1.21.1.
 */
public final class Transfer {
	private static final long DROPLETS = 81L;

	private Transfer() {
	}

	@Nullable
	public static IItemHandler items(LevelAccessor level, BlockPos pos, @Nullable Direction side) {
		if (level instanceof Level world) {
			Storage<ItemVariant> storage = ItemStorage.SIDED.find(world, pos, side);
			if (storage != null) {
				return new FabricItemHandler(storage);
			}
		}
		BlockEntity be = level.getBlockEntity(pos);
		if (be instanceof WorldlyContainer wc) {
			return new FabricItemHandler(InventoryStorage.of(wc, side));
		}
		if (be instanceof Container c) {
			return new FabricItemHandler(InventoryStorage.of(c, side));
		}
		BlockState state = level.getBlockState(pos);
		if (state.getBlock() instanceof WorldlyContainerHolder holder && be == null) {
			WorldlyContainer container = holder.getContainer(state, level, pos);
			return new FabricItemHandler(InventoryStorage.of(container, side));
		}
		return null;
	}

	@Nullable
	public static IFluidHandler fluids(LevelAccessor level, BlockPos pos, @Nullable Direction side) {
		if (level instanceof Level world) {
			Storage<FluidVariant> storage = FluidStorage.SIDED.find(world, pos, side);
			if (storage != null) {
				return new FabricFluidHandler(storage);
			}
		}
		return null;
	}

	@Nullable
	public static IEnergyStorage energy(LevelAccessor level, BlockPos pos, @Nullable Direction side) {
		return null;
	}

	public static int slotCapacity(IItemHandler handler, int slot) {
		ItemStack held = handler.getStackInSlot(slot);
		int limit = handler.getSlotLimit(slot);
		return held.isEmpty() ? limit : Math.min(limit, held.getMaxStackSize());
	}

	public static boolean isFull(@Nullable IItemHandler inv) {
		if (inv == null || inv.getSlots() == 0)
			return false;
		for (int s = 0; s < inv.getSlots(); s++) {
			ItemStack held = inv.getStackInSlot(s);
			if (held.isEmpty())
				return false;
			if (held.getCount() < slotCapacity(inv, s))
				return false;
		}
		return true;
	}

	public static boolean isFull(LevelAccessor level, BlockPos pos) {
		return isFull(items(level, pos, null));
	}

	public static int insert(IItemHandler inv, Item item, int amount, int slot) {
		int inserted = 0;
		int left = amount;
		int stackMax = new ItemStack(item).getMaxStackSize();
		while (left > 0) {
			ItemStack chunk = new ItemStack(item, Math.min(left, stackMax));
			ItemStack remainder = put(inv, slot, chunk, false);
			int done = chunk.getCount() - remainder.getCount();
			if (done <= 0)
				break;
			inserted += done;
			left -= done;
		}
		return inserted;
	}

	public static int moveItems(IItemHandler src, IItemHandler dst, int max, int slot) {
		return moveItems(src, dst, max, slot, -1);
	}

	public static int moveItems(IItemHandler src, IItemHandler dst, int max, int slot, int dstSlot) {
		int remaining = max;
		int total = 0;
		int from = 0;
		int to = src.getSlots();
		if (slot >= 0) {
			if (slot >= src.getSlots())
				return 0;
			from = slot;
			to = slot + 1;
		}
		for (int s = from; s < to && remaining > 0; s++) {
			ItemStack probe = src.extractItem(s, remaining, true);
			if (probe.isEmpty())
				continue;
			ItemStack left = put(dst, dstSlot, probe.copy(), true);
			int fits = probe.getCount() - left.getCount();
			if (fits <= 0)
				continue;
			ItemStack taken = src.extractItem(s, fits, false);
			if (taken.isEmpty())
				continue;
			ItemStack rest = put(dst, dstSlot, taken, false);
			if (!rest.isEmpty())
				src.insertItem(s, rest, false);
			int moved = taken.getCount() - rest.getCount();
			total += moved;
			remaining -= moved;
			if (slot >= 0 && moved > 0)
				return total;
		}
		return total;
	}

	private static ItemStack put(IItemHandler dst, int dstSlot, ItemStack stack, boolean simulate) {
		if (stack.isEmpty())
			return ItemStack.EMPTY;
		if (dstSlot >= 0 && dstSlot < dst.getSlots())
			return dst.insertItem(dstSlot, stack, simulate);
		if (dst instanceof FabricItemHandler fabricHandler)
			return fabricHandler.insertAny(stack, simulate);
		ItemStack remaining = stack;
		for (int s = 0; s < dst.getSlots() && !remaining.isEmpty(); s++) {
			remaining = dst.insertItem(s, remaining, simulate);
		}
		return remaining;
	}

	public static int insertFluid(IFluidHandler handler, Fluid fluid, int amount) {
		return handler.fill(new FluidStack(fluid, amount), IFluidHandler.FluidAction.EXECUTE);
	}

	public static int moveFluid(IFluidHandler src, IFluidHandler dst, int max) {
		for (int i = 0; i < src.getTanks(); i++) {
			FluidStack held = src.getFluidInTank(i);
			if (held.isEmpty() || held.getAmount() <= 0)
				continue;
			FluidStack probe = src.drain(new FluidStack(held.getFluid(), Math.min(max, held.getAmount())), IFluidHandler.FluidAction.SIMULATE);
			if (probe.isEmpty())
				continue;
			int fits = dst.fill(probe, IFluidHandler.FluidAction.SIMULATE);
			if (fits <= 0)
				continue;
			FluidStack taken = src.drain(new FluidStack(held.getFluid(), fits), IFluidHandler.FluidAction.EXECUTE);
			if (taken.isEmpty())
				continue;
			int filled = dst.fill(taken, IFluidHandler.FluidAction.EXECUTE);
			if (filled < taken.getAmount()) {
				FluidStack back = taken.copy();
				back.setAmount(taken.getAmount() - filled);
				src.fill(back, IFluidHandler.FluidAction.EXECUTE);
			}
			if (filled > 0)
				return filled;
		}
		return 0;
	}

	public static int moveEnergy(IEnergyStorage src, IEnergyStorage dst, int max) {
		return 0;
	}

	/** Joins a transaction the caller may already have open. Fabric offers only this call for handlers that take no transaction. */
	@SuppressWarnings("deprecation")
	private static Transaction openTransaction() {
		return Transaction.openNested(Transaction.getCurrentUnsafe());
	}

	private static final class FabricItemHandler implements IItemHandler {
		private final Storage<ItemVariant> storage;

		FabricItemHandler(Storage<ItemVariant> storage) {
			this.storage = storage;
		}

		private List<StorageView<ItemVariant>> views() {
			List<StorageView<ItemVariant>> list = new ArrayList<>();
			storage.iterator().forEachRemaining(list::add);
			return list;
		}

		@Override
		public int getSlots() {
			return views().size();
		}

		@Override
		public ItemStack getStackInSlot(int slot) {
			List<StorageView<ItemVariant>> list = views();
			if (slot < 0 || slot >= list.size())
				return ItemStack.EMPTY;
			StorageView<ItemVariant> view = list.get(slot);
			return view.isResourceBlank() || view.getAmount() <= 0 ? ItemStack.EMPTY : view.getResource().toStack((int) Math.min(view.getAmount(), Integer.MAX_VALUE));
		}

		@Override
		public int getSlotLimit(int slot) {
			List<StorageView<ItemVariant>> list = views();
			if (slot < 0 || slot >= list.size())
				return 0;
			return (int) Math.min(list.get(slot).getCapacity(), 64);
		}

		@Override
		public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
			if (stack.isEmpty())
				return ItemStack.EMPTY;
			List<StorageView<ItemVariant>> list = views();
			if (slot < 0 || slot >= list.size())
				return stack;
			try (Transaction tx = openTransaction()) {
				long inserted;
				if (list.get(slot) instanceof SingleSlotStorage<?> singleSlot) {
					@SuppressWarnings("unchecked")
					SingleSlotStorage<ItemVariant> typed = (SingleSlotStorage<ItemVariant>) singleSlot;
					inserted = typed.insert(ItemVariant.of(stack), stack.getCount(), tx);
				} else if (slot == 0) {
					inserted = storage.insert(ItemVariant.of(stack), stack.getCount(), tx);
				} else {
					inserted = 0;
				}
				if (!simulate)
					tx.commit();
				int rem = stack.getCount() - (int) inserted;
				return rem <= 0 ? ItemStack.EMPTY : stack.copyWithCount(rem);
			}
		}

		ItemStack insertAny(ItemStack stack, boolean simulate) {
			if (stack.isEmpty())
				return ItemStack.EMPTY;
			try (Transaction tx = openTransaction()) {
				long inserted = storage.insert(ItemVariant.of(stack), stack.getCount(), tx);
				if (!simulate)
					tx.commit();
				int rem = stack.getCount() - (int) inserted;
				return rem <= 0 ? ItemStack.EMPTY : stack.copyWithCount(rem);
			}
		}

		@Override
		public ItemStack extractItem(int slot, int amount, boolean simulate) {
			if (amount <= 0)
				return ItemStack.EMPTY;
			List<StorageView<ItemVariant>> list = views();
			if (slot < 0 || slot >= list.size())
				return ItemStack.EMPTY;
			StorageView<ItemVariant> view = list.get(slot);
			if (view.isResourceBlank() || view.getAmount() <= 0)
				return ItemStack.EMPTY;
			try (Transaction tx = openTransaction()) {
				ItemVariant variant = view.getResource();
				long extracted = view.extract(variant, amount, tx);
				if (!simulate)
					tx.commit();
				return extracted <= 0 ? ItemStack.EMPTY : variant.toStack((int) extracted);
			}
		}
	}

	private static final class FabricFluidHandler implements IFluidHandler {
		private final Storage<FluidVariant> storage;

		FabricFluidHandler(Storage<FluidVariant> storage) {
			this.storage = storage;
		}

		private List<StorageView<FluidVariant>> views() {
			List<StorageView<FluidVariant>> list = new ArrayList<>();
			storage.iterator().forEachRemaining(list::add);
			return list;
		}

		@Override
		public int getTanks() {
			return views().size();
		}

		@Override
		public FluidStack getFluidInTank(int tank) {
			List<StorageView<FluidVariant>> list = views();
			if (tank < 0 || tank >= list.size())
				return FluidStack.EMPTY;
			StorageView<FluidVariant> view = list.get(tank);
			int mb = (int) (view.getAmount() / DROPLETS);
			return view.isResourceBlank() || mb <= 0 ? FluidStack.EMPTY : new FluidStack(view.getResource().getFluid(), mb);
		}

		@Override
		public int fill(FluidStack resource, FluidAction action) {
			if (resource.isEmpty())
				return 0;
			try (Transaction tx = openTransaction()) {
				long filled = storage.insert(FluidVariant.of(resource.getFluid()), resource.getAmount() * DROPLETS, tx);
				if (!action.simulate())
					tx.commit();
				return (int) (filled / DROPLETS);
			}
		}

		@Override
		public FluidStack drain(FluidStack resource, FluidAction action) {
			if (resource.isEmpty())
				return FluidStack.EMPTY;
			try (Transaction tx = openTransaction()) {
				long drained = storage.extract(FluidVariant.of(resource.getFluid()), resource.getAmount() * DROPLETS, tx);
				if (!action.simulate())
					tx.commit();
				int mb = (int) (drained / DROPLETS);
				return mb <= 0 ? FluidStack.EMPTY : new FluidStack(resource.getFluid(), mb);
			}
		}
	}
}
