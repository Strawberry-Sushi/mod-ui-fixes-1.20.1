package moduifixes.mixin.mcjty;

import moduifixes.Lang;
import mcjty.lib.tooltips.TooltipRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** "<Press F1 for help>" 줄의 고정 문구를 번역한다 (키: moduifixes.mcjty.<Press , moduifixes.mcjty. for help>). */
@Mixin(value = TooltipRender.class, remap = false)
public abstract class TooltipRenderMixin {
    @ModifyArg(method = "onItemTooltipEvent",
            at = @At(value = "INVOKE", target = "Lmcjty/lib/varia/ComponentFactory;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"),
            require = 0)
    private String moduifixes$helpHint(String text) {
        return Lang.mcjty(text);
    }
}
