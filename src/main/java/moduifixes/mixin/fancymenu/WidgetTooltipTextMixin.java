package moduifixes.mixin.fancymenu;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** FancyMenu: 버튼 툴팁(description) 문구를 번역 키로 표시. 키 = moduifixes.fancymenu. + 레이아웃에 적힌 원문 */
@Pseudo
@Mixin(targets = "de.keksuccino.fancymenu.customization.element.elements.WidgetTooltipText", remap = false)
public abstract class WidgetTooltipTextMixin {
    @ModifyVariable(method = "replacePlaceholdersAndFormattingCodes", at = @At("HEAD"), argsOnly = true, require = 0, remap = false)
    private static String moduifixes$tooltip(String text) {
        return Lang.tr("moduifixes.fancymenu.", text);
    }
}
