package com.itmecasey.skyblockresources.loader;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;

/** {@code ResourceHandler<FluidResource>} over Fabric's {@link Storage}<{@link FluidVariant}> in whole millibuckets. */
final class FluidHandlerAdapter implements ResourceHandler<FluidResource> {
	private static final long DROPLETS = 81L;
	private final Storage<FluidVariant> storage;

	FluidHandlerAdapter(Storage<FluidVariant> storage) {
		this.storage = storage;
	}

	private List<StorageView<FluidVariant>> views() {
		List<StorageView<FluidVariant>> list = new ArrayList<>();
		storage.iterator().forEachRemaining(list::add);
		return list;
	}

	@Override
	public int size() {
		return views().size();
	}

	@Override
	public FluidResource getResource(int index) {
		List<StorageView<FluidVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return FluidResource.EMPTY;
		}
		StorageView<FluidVariant> view = list.get(index);
		return view.isResourceBlank() || view.getAmount() < DROPLETS ? FluidResource.EMPTY : FluidResource.of(view.getResource().getFluid());
	}

	@Override
	public long getAmountAsLong(int index) {
		List<StorageView<FluidVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		return list.get(index).getAmount() / DROPLETS;
	}

	@Override
	public long getCapacityAsLong(int index, FluidResource resource) {
		List<StorageView<FluidVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		return list.get(index).getCapacity() / DROPLETS;
	}

	@Override
	public boolean isValid(int index, FluidResource resource) {
		return !resource.isEmpty() && index >= 0 && index < views().size();
	}

	@Override
	public int insert(int index, FluidResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		List<StorageView<FluidVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		if (list.get(index) instanceof SingleSlotStorage<?> slot) {
			@SuppressWarnings("unchecked")
			SingleSlotStorage<FluidVariant> single = (SingleSlotStorage<FluidVariant>) slot;
			return (int) (single.insert(FluidVariant.of(resource.getFluid()), amount * DROPLETS, transaction.fabric()) / DROPLETS);
		}
		return insert(resource, amount, transaction);
	}

	@Override
	public int insert(FluidResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		return (int) (storage.insert(FluidVariant.of(resource.getFluid()), amount * DROPLETS, transaction.fabric()) / DROPLETS);
	}

	@Override
	public int extract(int index, FluidResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		List<StorageView<FluidVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		StorageView<FluidVariant> view = list.get(index);
		if (view.isResourceBlank()) {
			return 0;
		}
		FluidVariant variant = view.getResource();
		if (variant.getFluid() != resource.getFluid()) {
			return 0;
		}
		return (int) (view.extract(variant, amount * DROPLETS, transaction.fabric()) / DROPLETS);
	}

	@Override
	public int extract(FluidResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		return (int) (storage.extract(FluidVariant.of(resource.getFluid()), amount * DROPLETS, transaction.fabric()) / DROPLETS);
	}
}
