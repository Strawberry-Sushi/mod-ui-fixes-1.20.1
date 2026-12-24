package moduifixes.mixin.mcjty;

import mcjty.lib.gui.widgets.ToggleButton;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** 토글 버튼의 폭 계산에 쓰는 문구를 번역한다 (그리기는 AbstractLabel.drawOffset이 처리). */
@Mixin(value = ToggleButton.class, remap = false)
public abstract class ToggleButtonMixin {
    @Redirect(method = "getDesiredWidth",
            at = @At(value = "INVOKE", target = "Lmcjty/lib/gui/widgets/ToggleButton;getText()Ljava/lang/String;"),
            require = 0)
    private String moduifixes$text(ToggleButton button) {
        return Lang.mcjty(button.getText());
    }
}
