package moduifixes;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import net.minecraft.server.packs.resources.Resource;

/**
 * Apocalypse Now 3.0.5의 ko_kr.json은 한글이 U+FFFD로 바뀐 채 배포되어 원문을 되살릴 수 없다.
 * 그 파일을 통째로 빼면 리소스팩 순서와 상관없이 정상 번역이 나오고, 번역이 없는 키는 영어로 나온다.
 */
public final class BrokenLang {
    private static final String MARKER = ".apocalypsenow.";

    private BrokenLang() {
    }

    public static List<Resource> filter(String lang, List<Resource> resources) {
        if (!"ko_kr".equals(lang)) {
            return resources;
        }
        List<Resource> kept = new ArrayList<>(resources.size());
        for (Resource resource : resources) {
            if (isBroken(resource)) {
                System.out.println("[moduifixes] skipped broken ko_kr.json of apocalypsenow in " + resource.m_215506_());
            } else {
                kept.add(resource);
            }
        }
        return kept;
    }

    private static boolean isBroken(Resource resource) {
        try (InputStream in = resource.m_215507_()) {
            return isBroken(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        } catch (Exception e) {
            return false; // 읽기 오류는 원래 로더가 처리한다
        }
    }

    static boolean isBroken(String json) {
        return json.indexOf('\uFFFD') >= 0 && json.contains(MARKER);
    }
}
