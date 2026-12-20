package dev.ninefoldrin.ccapothcompat.mixin;

import dev.ninefoldrin.ccapothcompat.ConstructionWindow;
import dev.shadowsoffire.attributeslib.util.IEntityOwned;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AttributeMap.class, priority = 750)
public class ApothicAttributeMapCompatMixin {

    @Inject(
            method = {
                    "onAttributeModified(Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;)V",
                    "m_22157_(Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;)V"
            },
            at = @At("HEAD"),
            cancellable = true
    )
    private void ccapoth$tolerateUnownedConstruction(AttributeInstance instance, CallbackInfo ci) {
        if (ConstructionWindow.ACTIVE.get()
                && ((IEntityOwned) (Object) this).getOwner() == null) {
            ci.cancel();
        }
    }
}