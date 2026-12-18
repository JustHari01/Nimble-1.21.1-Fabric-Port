package snownee.nimble.mixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import net.minecraft.client.Camera;
@Mixin(Camera.class)
public interface CameraAccess {
    @Invoker("move") void nimble$move(float x, float y, float z);
    @Invoker("getMaxZoom") float nimble$getMaxZoom(float distance);
    @Invoker("setPosition") void callSetPosition(double x, double y, double z);
    @Accessor("eyeHeight") float getEyeHeight();
    @Accessor("eyeHeightOld") float getEyeHeightOld();
}
