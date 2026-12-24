package moduifixes.mixin.keyflow;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** KeyFlow: 팩 프로필(pack-profile.json)의 displayNameOverrides 영어 이름을 번역 키로 표시 */
@Pseudo
@Mixin(targets = "io.github.hxtomi.keyflow.profile.ProfileManager", remap = false)
public abstract class ProfileManagerMixin {
    @Inject(method = "displayName", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void moduifixes$displayName(String id, String fallback, CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(Lang.tr("moduifixes.keyflow.", cir.getReturnValue()));
    }
}
