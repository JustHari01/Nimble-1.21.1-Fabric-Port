package snownee.nimble.mixin;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import snownee.nimble.NimbleHandler;
@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerMixin {
    @Inject(method="<init>", at=@At("TAIL"))
    private void nimble$init(CallbackInfo ci) { NimbleHandler.modelFading = true; }
    @Redirect(method="renderModel", at=@At(value="INVOKE",target="Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType nimble$type(ResourceLocation location) {
        return NimbleHandler.isAnimating() && NimbleHandler.getAlphaFactor() != 0 ? RenderType.entityTranslucentCull(location) : RenderType.armorCutoutNoCull(location);
    }
    @ModifyArg(method="renderModel", at=@At(value="INVOKE", target="Lnet/minecraft/client/model/HumanoidModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"),index=4)
    private int nimble$color(int color) { return NimbleHandler.isAnimating() ? NimbleHandler.withAlpha(color) : color; }
}
