package moduifixes.mixin.mcjty;

import mcjty.lib.gui.widgets.AbstractLabel;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** McJtyLib 라벨의 text 필드 읽기를 번역 키 조회로 바꾼다 (폭 계산, 그리기, 정렬 오프셋). */
@Mixin(value = AbstractLabel.class, remap = false)
public abstract class AbstractLabelMixin {
    @Redirect(method = {"getDesiredWidth", "drawOffset", "calculateHorizontalOffset"},
            at = @At(value = "FIELD", target = "Lmcjty/lib/gui/widgets/AbstractLabel;text:Ljava/lang/String;", opcode = 180 /* GETFIELD */),
            require = 0)
    private String moduifixes$text(AbstractLabel<?> label) {
        return Lang.mcjty(label.getText());
    }
}
