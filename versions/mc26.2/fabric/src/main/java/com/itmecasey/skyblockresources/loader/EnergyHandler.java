package com.itmecasey.skyblockresources.loader;

/** Energy handler stub on Fabric (the generators do not produce or consume energy). */
public final class EnergyHandler {
	private EnergyHandler() {
	}

	public int insert(int amount, Transaction transaction) {
		return 0;
	}

	public int extract(int amount, Transaction transaction) {
		return 0;
	}
}
