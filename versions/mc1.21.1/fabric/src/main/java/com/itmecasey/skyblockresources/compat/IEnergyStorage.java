package com.itmecasey.skyblockresources.compat;

/** Minimal energy storage surface on Fabric 1.21.1 (generators do not produce or consume energy). */
public interface IEnergyStorage {
	int receiveEnergy(int maxReceive, boolean simulate);

	int extractEnergy(int maxExtract, boolean simulate);
}
