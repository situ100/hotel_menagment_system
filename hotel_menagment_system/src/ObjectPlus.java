import java.io.*;
import java.util.*;

public abstract class ObjectPlus implements Serializable {
    private static final long serialVersionUID = 1L;

    private static Map<Class<?>, List<ObjectPlus>> allExtents = new Hashtable<>();

    public ObjectPlus() {
        Class<?> theClass = this.getClass();
        List<ObjectPlus> extent = allExtents.get(theClass);
        if (extent == null) {
            extent = new ArrayList<>();
            allExtents.put(theClass, extent);
        }
        extent.add(this);
    }

    public static synchronized <T> Iterable<T> getExtent(Class<T> theClass) throws ClassNotFoundException {
        if (allExtents.containsKey(theClass)) {
            Iterable<T> it = (Iterable<T>) allExtents.get(theClass);
            return it;
        }
        throw new ClassNotFoundException("Brak ekstensji dla klasy: " + theClass.getName());
    }

    public static synchronized Map<Class<?>, List<ObjectPlus>> peekAllExtents() {
        return Collections.unmodifiableMap(allExtents);
    }

    public static synchronized void restoreAllExtents(Map<Class<?>, List<ObjectPlus>> newMap) {
        allExtents = new Hashtable<>(newMap);
    }

    public static synchronized void writeExtents(OutputStream os) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(os);
        oos.writeObject(allExtents);
        oos.flush();
    }
    public static synchronized void readExtents(InputStream is) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(is);
        Object o = ois.readObject();
        if (o instanceof Map) {
            allExtents = (Map<Class<?>, List<ObjectPlus>>) o;
        } else {
            throw new IOException("Nieprawidłowy format ekstensji");
        }
    }

    public static synchronized void clearAll() {
        allExtents.clear();
    }
}
