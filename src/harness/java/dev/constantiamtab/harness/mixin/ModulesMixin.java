package dev.constantiamtab.harness.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Stands in for Meteorist, whose own loopCategories hook isn't ready until the addons have been set up. */
@Mixin(value = Modules.class, remap = false)
public abstract class ModulesMixin {
    @ModifyReturnValue(method = "loopCategories", at = @At("RETURN"))
    private static Iterable<Category> harness$notReady(Iterable<Category> categories) {
        if (Categories.REGISTERING) throw new NullPointerException("loopCategories called while categories are being registered");
        return categories;
    }
}
