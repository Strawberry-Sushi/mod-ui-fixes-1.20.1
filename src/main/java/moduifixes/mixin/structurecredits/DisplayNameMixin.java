package moduifixes.mixin.structurecredits;

import java.util.Map;

import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** 구조물 이름을 ID에서 만들기 전에 structure.<namespace>.<path> 번역을 찾는다. */
@Pseudo
@Mixin(targets = "com.eccarrascon.structurecredits.event.DisplayNameClient", remap = false)
public class DisplayNameMixin {
    @Redirect(method = "displayStructureMessage",
            at = @At(value = "INVOKE", target = "Ljava/util/Map;getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"),
            remap = false)
    private static Object moduifixes$translate(Map<Object, Object> custom, Object id, Object fallback) {
        Object configured = custom.get(id);
        if (configured != null) {
            return configured; // 사용자가 config에 정한 이름이 우선
        }
        String text = String.valueOf(id);
        int colon = text.indexOf(':');
        if (colon < 0) {
            return fallback;
        }
        String namespace = text.substring(0, colon);
        String name = Lang.get("structure." + namespace + "." + text.substring(colon + 1).replace('/', '.'));
        // 원본은 "제작자:이름" 두 조각일 때만 표시한다
        return name == null || name.indexOf(':') >= 0 ? fallback : namespace + ":" + name;
    }
}
