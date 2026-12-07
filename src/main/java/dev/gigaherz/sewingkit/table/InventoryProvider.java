package dev.gigaherz.sewingkit.table;

import net.minecraft.world.Container;

public interface InventoryProvider
{
    void addWeakListener(SewingTableMenu e);

    Container getInventory();

    default boolean isDummy()
    {
        return false;
    }
}
