package com.itmecasey.skyblockresources.loader;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;

/** {@code ResourceHandler<ItemResource>} over Fabric's {@link Storage}<{@link ItemVariant}>. */
final class ItemHandlerAdapter implements ResourceHandler<ItemResource> {
	private final Storage<ItemVariant> storage;

	ItemHandlerAdapter(Storage<ItemVariant> storage) {
		this.storage = storage;
	}

	private List<StorageView<ItemVariant>> views() {
		List<StorageView<ItemVariant>> list = new ArrayList<>();
		storage.iterator().forEachRemaining(list::add);
		return list;
	}

	@Override
	public int size() {
		return views().size();
	}

	@Override
	public ItemResource getResource(int index) {
		List<StorageView<ItemVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return ItemResource.EMPTY;
		}
		StorageView<ItemVariant> view = list.get(index);
		return view.isResourceBlank() || view.getAmount() <= 0 ? ItemResource.EMPTY : ItemResource.of(view.getResource().toStack(1));
	}

	@Override
	public long getAmountAsLong(int index) {
		List<StorageView<ItemVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		return list.get(index).getAmount();
	}

	@Override
	public long getCapacityAsLong(int index, ItemResource resource) {
		if (resource.isEmpty()) {
			return 0;
		}
		List<StorageView<ItemVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		return Math.min(list.get(index).getCapacity(), resource.getMaxStackSize());
	}

	@Override
	public boolean isValid(int index, ItemResource resource) {
		return !resource.isEmpty() && index >= 0 && index < views().size();
	}

	@Override
	public int insert(int index, ItemResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		List<StorageView<ItemVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		if (list.get(index) instanceof SingleSlotStorage<?> slot) {
			@SuppressWarnings("unchecked")
			SingleSlotStorage<ItemVariant> single = (SingleSlotStorage<ItemVariant>) slot;
			return (int) single.insert(ItemVariant.of(resource.toStack()), amount, transaction.fabric());
		}
		return index == 0 ? insert(resource, amount, transaction) : 0;
	}

	@Override
	public int insert(ItemResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		return (int) storage.insert(ItemVariant.of(resource.toStack()), amount, transaction.fabric());
	}

	@Override
	public int extract(int index, ItemResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		List<StorageView<ItemVariant>> list = views();
		if (index < 0 || index >= list.size()) {
			return 0;
		}
		StorageView<ItemVariant> view = list.get(index);
		if (view.isResourceBlank()) {
			return 0;
		}
		ItemVariant variant = view.getResource();
		if (!resource.matches(variant.toStack(1))) {
			return 0;
		}
		return (int) view.extract(variant, amount, transaction.fabric());
	}

	@Override
	public int extract(ItemResource resource, int amount, Transaction transaction) {
		if (resource.isEmpty() || amount <= 0) {
			return 0;
		}
		return (int) storage.extract(ItemVariant.of(resource.toStack()), amount, transaction.fabric());
	}
}
