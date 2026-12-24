package moduifixes.mixin.bountiful;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 의뢰 보상 이름은 NBT에 저장된 리터럴이라 표시할 때 번역한다. 저장 데이터는 바꾸지 않는다. */
@Pseudo
@Mixin(targets = "io.ejekta.bountiful.bounty.BountyDataEntry", remap = false)
public abstract class BountyDataEntryMixin {
    @Inject(method = "getName", at = @At("RETURN"), cancellable = true, require = 0)
    private void moduifixes$name(CallbackInfoReturnable<String> cir) {
        String name = cir.getReturnValue();
        if (name != null) {
            cir.setReturnValue(Lang.getOr("moduifixes.bountiful." + name, name));
        }
    }
}
