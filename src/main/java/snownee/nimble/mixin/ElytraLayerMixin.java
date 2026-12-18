package snownee.nimble.mixin;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.model.ElytraModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.entity.layers.ElytraLayer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import snownee.nimble.NimbleHandler;
@Mixin(ElytraLayer.class)
public class ElytraLayerMixin {
    @Redirect(method="render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at=@At(value="INVOKE",target="Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType nimble$type(ResourceLocation location) {
        return NimbleHandler.isAnimating() && NimbleHandler.getAlphaFactor() != 0 ? RenderType.entityTranslucentCull(location) : RenderType.armorCutoutNoCull(location);
    }
    @Redirect(method="render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/client/model/ElytraModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
    private void nimble$render(ElytraModel<?> model, PoseStack stack, VertexConsumer consumer, int light, int overlay) {
        model.renderToBuffer(stack, consumer, light, overlay, NimbleHandler.withAlpha(-1));
    }
}
