package dev.ninefoldrin.ccapothcompat.mixin;

import dev.ninefoldrin.ccapothcompat.ConstructionWindow;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityConstructionMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void ccapoth$endConstruction(EntityType<?> type, Level level, CallbackInfo ci) {
        ConstructionWindow.ACTIVE.set(Boolean.FALSE);
    }
}