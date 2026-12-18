package com.itmecasey.skyblockresources.compat;

/** Forge IFluidHandler API surface over Fabric's FluidStorage on 1.20.1. */
public interface IFluidHandler {
	enum FluidAction {
		EXECUTE, SIMULATE;

		public boolean simulate() {
			return this == SIMULATE;
		}
	}

	int getTanks();

	FluidStack getFluidInTank(int tank);

	int fill(FluidStack resource, FluidAction action);

	FluidStack drain(FluidStack resource, FluidAction action);
}
