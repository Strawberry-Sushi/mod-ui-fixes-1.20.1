package moduifixes.mixin.bountiful;

import moduifixes.Lang;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** 처치 목표 앞의 하드코딩된 "Kill ". */
@Pseudo
@Mixin(targets = "io.ejekta.bountiful.bounty.types.builtin.BountyTypeEntity", remap = false)
public abstract class BountyTypeEntityMixin {
    @Redirect(method = "textSummary", require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/network/chat/Component;m_237113_(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"))
    private MutableComponent moduifixes$kill(String text) {
        return Component.m_237113_(Lang.getOr("moduifixes.bountiful." + text, text));
    }
}
