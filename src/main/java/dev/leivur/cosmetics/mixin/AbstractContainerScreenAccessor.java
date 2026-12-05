package dev.leivur.cosmetics.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Where the inventory window is (it moves with the recipe book), to place the hat button. */
@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
    @Accessor("leftPos")
    int cosmetics$leftPos();

    @Accessor("topPos")
    int cosmetics$topPos();
}
