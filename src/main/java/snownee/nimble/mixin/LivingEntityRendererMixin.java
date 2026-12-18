package snownee.nimble.mixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import snownee.nimble.NimbleHandler;
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin extends EntityRenderer<LivingEntity> {
    protected LivingEntityRendererMixin(EntityRendererProvider.Context context) { super(context); }
    private static final String RENDER = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";
    @Inject(method=RENDER, at=@At("HEAD"))
    private void nimble$begin(LivingEntity entity, float yaw, float tick, PoseStack stack, MultiBufferSource buffer, int light, CallbackInfo ci) {
        if (entity == Minecraft.getInstance().player && NimbleHandler.isAnimating()) NimbleHandler.applyAlphaFactor();
    }
    @Inject(method=RENDER, at=@At("RETURN"))
    private void nimble$end(LivingEntity entity, float yaw, float tick, PoseStack stack, MultiBufferSource buffer, int light, CallbackInfo ci) {
        if (entity == Minecraft.getInstance().player) NimbleHandler.clearAlphaFactor();
    }
    @ModifyArg(method=RENDER, at=@At(value="INVOKE", target="Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"), index=4)
    private int nimble$color(int color) {
        return NimbleHandler.isAnimating() ? NimbleHandler.withAlpha(color) : color;
    }
    @Inject(method="getRenderType", at=@At("HEAD"), cancellable=true)
    private void nimble$type(LivingEntity entity, boolean visible, boolean translucent, boolean glowing, CallbackInfoReturnable<RenderType> ci) {
        if (entity == Minecraft.getInstance().player && NimbleHandler.isAnimating() && visible && !translucent)
            ci.setReturnValue(RenderType.entityTranslucentCull(getTextureLocation(entity)));
    }
}
