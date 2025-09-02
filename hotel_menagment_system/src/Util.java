import java.util.ArrayList;
import java.util.List;

public class Util {
    public static <T> List<T> all(Class<T> cls) {
        List<T> out = new ArrayList<>();
        try {
            for (T t : ObjectPlus.getExtent(cls)) out.add(t);
        } catch (Exception ignored) {}
        return out;
    }
    public static <T> boolean hasAny(Class<T> cls) {
        try {
            return ObjectPlus.getExtent(cls).iterator().hasNext();
        } catch (Exception e) {
            return false;
        }
    }
}
