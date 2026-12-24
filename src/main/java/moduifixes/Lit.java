package moduifixes;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import com.google.gson.JsonParser;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

/**
 * Component.literal 대체. 번역을 등록한 문구만 translatableWithFallback으로 바꾼다.
 * 서버가 만든 메시지도 클라이언트에서 번역되고, 모드가 없는 클라이언트에는 원문이 보인다.
 */
public final class Lit {
    private static final String PREFIX = "moduifixes.literal.";
    private static final Set<String> KNOWN = loadKeys(PREFIX);

    /** 값이 뒤에 붙는 문구: "라벨: " + 값 */
    private static final Set<String> PREFIXES = loadKeys("moduifixes.prefix.");

    private Lit() {
    }

    private static Set<String> loadKeys(String prefix) {
        Set<String> out = new HashSet<>();
        try (InputStream in = Lit.class.getResourceAsStream("/assets/moduifixes/lang/ko_kr.json")) {
            for (String key : JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject().keySet()) {
                if (key.startsWith(prefix)) {
                    out.add(key.substring(prefix.length()));
                }
            }
        } catch (Exception e) {
            System.err.println("[moduifixes] literal keys not loaded: " + e);
        }
        return out;
    }

    public static MutableComponent of(String text) {
        if (text != null && KNOWN.contains(text)) {
            return Component.m_264642_(PREFIX + text, text);
        }
        if (text != null) {
            for (String p : PREFIXES) {
                if (text.length() > p.length() && text.startsWith(p)) {
                    return Component.m_237110_("moduifixes.prefix." + p, text.substring(p.length()));
                }
            }
        }
        return Component.m_237113_(text);
    }
}
