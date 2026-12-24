package moduifixes;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

/** 현재 언어와 상관없이 en_us 번역 값을 읽는다. 클라이언트 전용. */
public final class EnNames {
    private static final Map<String, Map<String, String>> CACHE = new HashMap<>();

    private EnNames() {
    }

    public static String get(String namespace, String key) {
        return CACHE.computeIfAbsent(namespace, EnNames::load).get(key);
    }

    private static Map<String, String> load(String namespace) {
        Map<String, String> names = new HashMap<>();
        try {
            ResourceLocation file = new ResourceLocation(namespace, "lang/en_us.json");
            // 뒤에 오는 것(리소스팩)이 덮어쓴다
            for (Resource resource : Minecraft.m_91087_().m_91098_().m_213829_(file)) {
                try (InputStream in = resource.m_215507_()) {
                    JsonObject json = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
                    for (Map.Entry<String, JsonElement> e : json.entrySet()) {
                        if (e.getValue().isJsonPrimitive()) {
                            names.put(e.getKey(), e.getValue().getAsString());
                        }
                    }
                }
            }
        } catch (Throwable t) {
            // 읽지 못하면 설정에 적힌 이름을 그대로 쓴다
        }
        return names;
    }
}
