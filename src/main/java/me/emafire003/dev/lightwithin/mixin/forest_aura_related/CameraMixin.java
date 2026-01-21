package me.emafire003.dev.lightwithin.mixin.forest_aura_related;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.emafire003.dev.lightwithin.lights.ForestAuraLight;
import me.emafire003.dev.lightwithin.status_effects.LightEffects;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Camera.class)
public abstract class CameraMixin {

    //Needed for the forest aura effect
    @ModifyExpressionValue(
            method = "getSubmersionType",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;isOf(Lnet/minecraft/block/Block;)Z")
    )
    public boolean injectForestAuraCameraVision(boolean original, @Local BlockState state){
        if (state.isIn(ForestAuraLight.FOREST_AURA_BLOCKS)){
            if (MinecraftClient.getInstance().getCameraEntity() instanceof LivingEntity livingEntity
                    && livingEntity.hasStatusEffect(LightEffects.FOREST_AURA)) {
                return true;
            }
        }
        return original;
    }
}