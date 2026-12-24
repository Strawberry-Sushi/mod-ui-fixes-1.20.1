package moduifixes.mixin.mnsextras;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** MnS Extras 직업 상점: 목록이 비었을 때의 "No items available" (render = SRG m_88315_) */
@Pseudo
@Mixin(targets = "net.mahjerion.mns_extras.client.gui.ProfessionShopScreen", remap = false)
public abstract class ShopScreenMixin {
    @ModifyConstant(method = "m_88315_", constant = @Constant(stringValue = "No items available"), require = 0, remap = false)
    private String moduifixes$noItems(String original) {
        return Lang.getOr("moduifixes.mns_extras.no_items", original);
    }
}
