package snownee.nimble.mixin;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import snownee.nimble.NimbleHandler;
@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Unique private float nimble$roll;
    @Inject(method="renderLevel", at=@At(value="INVOKE", target="Lnet/minecraft/client/Camera;setup(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/world/entity/Entity;ZZF)V", shift=At.Shift.AFTER))
    private void nimble$camera(DeltaTracker timer, CallbackInfo ci) {
        MutableFloat roll = new MutableFloat();
        NimbleHandler.cameraSetup(((GameRenderer)(Object)this).getMainCamera(), roll::setValue);
        nimble$roll = roll.floatValue();
    }
    @Redirect(method="renderLevel", at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;last()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;", ordinal=0))
    private PoseStack.Pose nimble$rotate(PoseStack stack) {
        if (nimble$roll != 0) stack.mulPose(Axis.ZP.rotationDegrees(nimble$roll));
        return stack.last();
    }
}
