package com.itmecasey.skyblockresources.loader;

import org.jspecify.annotations.Nullable;

/**
 * Rollback scope backed by Fabric Transfer API's {@link net.fabricmc.fabric.api.transfer.v1.transaction.Transaction}.
 */
public final class Transaction implements AutoCloseable {
	private final net.fabricmc.fabric.api.transfer.v1.transaction.Transaction handle;

	private Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction handle) {
		this.handle = handle;
	}

	public static Transaction openRoot() {
		return new Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.openNested(
				net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.getCurrentUnsafe()));
	}

	public static Transaction open(@Nullable Transaction parent) {
		net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext base = parent != null ? parent.handle
				: net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.getCurrentUnsafe();
		return new Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.openNested(base));
	}

	net.fabricmc.fabric.api.transfer.v1.transaction.Transaction fabric() {
		return handle;
	}

	public void commit() {
		handle.commit();
	}

	@Override
	public void close() {
		handle.close();
	}
}
