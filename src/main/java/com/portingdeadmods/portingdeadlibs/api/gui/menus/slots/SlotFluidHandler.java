package com.portingdeadmods.portingdeadlibs.api.gui.menus.slots;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

public class SlotFluidHandler extends AbstractSlot {
    private final ResourceHandler<FluidResource> fluidHandler;
    private final int width;
    private final int height;

    public SlotFluidHandler(ResourceHandler<FluidResource> fluidHandler, int index, int x, int y, int width, int height) {
        super(index, x, y);
        this.fluidHandler = fluidHandler;
        this.width = width;
        this.height = height;
    }

    public FluidStack getFluidStack() {
        return fluidHandler.getResource(slot).toStack(fluidHandler.getAmountAsInt(slot));
    }

    public int getFluidCapacity() {
        return fluidHandler.getCapacityAsInt(slot, fluidHandler.getResource(slot));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public ResourceHandler<FluidResource> getFluidHandler() {
        return fluidHandler;
    }
}
