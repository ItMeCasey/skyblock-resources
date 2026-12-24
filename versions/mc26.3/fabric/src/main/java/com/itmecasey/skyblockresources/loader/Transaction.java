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

	/** The transaction the caller may already have open. Fabric offers only this call for code that takes no transaction. */
	@SuppressWarnings("deprecation")
	private static net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext current() {
		return net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.getCurrentUnsafe();
	}

	public static Transaction openRoot() {
		return new Transaction(net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.openNested(
				current()));
	}

	public static Transaction open(@Nullable Transaction parent) {
		net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext base = parent != null ? parent.handle
				: current();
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
