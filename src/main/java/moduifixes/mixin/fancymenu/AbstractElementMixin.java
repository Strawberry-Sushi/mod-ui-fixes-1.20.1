package moduifixes.mixin.fancymenu;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** FancyMenu: 버튼 라벨 문구를 번역 키로 표시 */
@Pseudo
@Mixin(targets = "de.keksuccino.fancymenu.customization.element.AbstractElement", remap = false)
public abstract class AbstractElementMixin {
    @ModifyVariable(method = "buildComponent", at = @At("HEAD"), argsOnly = true, require = 0, remap = false)
    private static String moduifixes$label(String text) {
        return Lang.tr("moduifixes.fancymenu.", text);
    }
}
