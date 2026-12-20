package dev.ninefoldrin.ccapothcompat.mixin;

import dev.ninefoldrin.ccapothcompat.ConstructionWindow;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityConstructionMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void ccapoth$beginConstruction(EntityType<?> type, Level level, CallbackInfo ci) {
        ConstructionWindow.ACTIVE.set(Boolean.TRUE);
    }
}