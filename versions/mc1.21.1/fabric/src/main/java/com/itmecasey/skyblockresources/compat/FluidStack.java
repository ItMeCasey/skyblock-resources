package com.itmecasey.skyblockresources.compat;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

/** Minimal fluid stack value object for recipe and fluid-transfer matching on Fabric 1.21.1. */
public final class FluidStack {
	public static final FluidStack EMPTY = new FluidStack(Fluids.EMPTY, 0);

	private final Fluid fluid;
	private int amount;

	public FluidStack(Fluid fluid, int amount) {
		this.fluid = fluid == null ? Fluids.EMPTY : fluid;
		this.amount = Math.max(0, amount);
	}

	public FluidStack(FluidStack prototype, int amount) {
		this(prototype == null ? Fluids.EMPTY : prototype.fluid, amount);
	}

	public boolean isEmpty() {
		return amount <= 0 || fluid == Fluids.EMPTY;
	}

	public Fluid getFluid() {
		return fluid;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = Math.max(0, amount);
	}

	public FluidStack copy() {
		return isEmpty() ? EMPTY : new FluidStack(fluid, amount);
	}

	public boolean isFluidEqual(FluidStack other) {
		return other != null && !isEmpty() && fluid == other.fluid;
	}

	public boolean isFluidStackIdentical(FluidStack other) {
		if (other == null)
			return false;
		if (isEmpty() && other.isEmpty())
			return true;
		return fluid == other.fluid && amount == other.amount;
	}
}
