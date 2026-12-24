package moduifixes.mixin.keyflow;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** KeyFlow: 목록이 언어 로딩 전에 만들어져 영어로 굳은 경우를 대비해, 표시 직전에도 한 번 더 번역 */
@Pseudo
@Mixin(targets = "io.github.hxtomi.keyflow.model.ActionEntry", remap = false)
public abstract class ActionEntryMixin {
    @Inject(method = "title", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void moduifixes$title(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(Lang.tr("moduifixes.keyflow.", cir.getReturnValue()));
    }
}
