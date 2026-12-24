package moduifixes.mixin.mnsextras;

import moduifixes.EnNames;
import moduifixes.Lang;
import net.mahjerion.mns_extras.config.ProfessionShopConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

/** MnS Extras 직업 상점: 아이템 버튼 툴팁 */
@Pseudo
@Mixin(targets = "net.mahjerion.mns_extras.client.gui.ProfessionShopScreen$ItemButton", remap = false)
public abstract class ShopItemButtonMixin {
    @ModifyConstant(method = "createTooltip", constant = @Constant(stringValue = "\u00a7cInsufficient funds!"), require = 0, remap = false)
    private String moduifixes$insufficientFunds(String original) {
        return Lang.getOr("moduifixes.mns_extras.insufficient_funds", original);
    }

    /**
     * 상점 설정(profession_shop.json)의 displayName이 아이템의 영어 이름 그대로일 때만 현재 언어의 이름으로 바꾼다.
     * 모드팩이 따로 붙인 이름은 그대로 둔다. itemId "mmorpg:material/farming/0" -> 키 "item.mmorpg.material.farming.0"
     */
    @Redirect(method = "createTooltip",
            at = @At(value = "FIELD", target = "Lnet/mahjerion/mns_extras/config/ProfessionShopConfig$ShopItem;displayName:Ljava/lang/String;", opcode = 180),
            require = 0, remap = false)
    private String moduifixes$displayName(ProfessionShopConfig.ShopItem item) {
        String name = item.displayName;
        if (name == null || item.itemId == null) {
            return name;
        }
        int colon = item.itemId.indexOf(':');
        String namespace = colon < 0 ? "minecraft" : item.itemId.substring(0, colon);
        String path = item.itemId.substring(colon + 1).replace('/', '.');
        String plain = name.replaceAll("\u00a7.", "").trim();
        for (String key : new String[] {"item." + namespace + "." + path, "block." + namespace + "." + path}) {
            String english = EnNames.get(namespace, key);
            String value = Lang.get(key);
            if (english != null && value != null && !value.isEmpty()
                    && english.replaceAll("\u00a7.", "").trim().equals(plain)) {
                return value.replaceAll("\u00a7.", "");
            }
        }
        return name;
    }
}
