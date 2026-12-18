package com.itmecasey.skyblockresources.compat;

import java.util.List;

/** SizedFluidIngredient replacement on Fabric 1.21.1; see {@link SizedIngredient}. */
public record SizedFluidIngredient(List<FluidStack> fluids, int amount) {
	public FluidStack[] getFluids() {
		return fluids.toArray(new FluidStack[0]);
	}

	public boolean test(FluidStack stack) {
		return fluids.stream().anyMatch(f -> f.getFluid() == stack.getFluid()) && stack.getAmount() >= amount;
	}
}
