package moduifixes.mixin.chatplus;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ChatPlus: 채팅 탭 이름(config에 적힌 문자열)을 표시할 때만 번역. 설정 파일은 바뀌지 않는다. */
@Pseudo
@Mixin(targets = "com.ebicep.chatplus.features.chattabs.ChatTab", remap = false)
public abstract class ChatTabMixin {
    @Inject(method = "getName", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void moduifixes$getName(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(Lang.tr("moduifixes.chatplus.", cir.getReturnValue()));
    }
}
