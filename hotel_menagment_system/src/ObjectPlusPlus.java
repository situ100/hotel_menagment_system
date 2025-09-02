import java.io.Serializable;
import java.util.*;

public abstract class ObjectPlusPlus extends ObjectPlus implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<String, Map<Object, ObjectPlusPlus>> links = new Hashtable<>();
    private static final Map<ObjectPlusPlus, ObjectPlusPlus> partOwner = new HashMap<>();

    public ObjectPlusPlus() {
        super();
    }

    private void ensureRole(String roleName) {
        if (!links.containsKey(roleName)) {
            links.put(roleName, new LinkedHashMap<>());
        }
    }

    private void addLinkInternal(String roleName,
                                 String reverseRoleName,
                                 ObjectPlusPlus targetObject,
                                 Object qualifier,
                                 int counter,
                                 boolean reverseCall) {
        if (targetObject == null) throw new IllegalArgumentException("target == null");
        ensureRole(roleName);
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);

        Object key = (qualifier != null) ? qualifier : targetObject;
        boolean already = objectLinks.containsKey(key) || objectLinks.containsValue(targetObject);
        if (!already) {
            if (counter != -1 && objectLinks.size() >= counter) {
                throw new RuntimeException("Przekroczono krotność roli: " + roleName);
            }
        }

        objectLinks.put(key, targetObject);

        if (!reverseCall && reverseRoleName != null && !reverseRoleName.isEmpty()) {
            targetObject.addLinkInternal(reverseRoleName, roleName, this, this, -1, true);
        }
    }

    public void addLink(String roleName, String reverseRoleName,
                        ObjectPlusPlus targetObject, Object qualifier, int counter) {
        addLinkInternal(roleName, reverseRoleName, targetObject, qualifier, counter, false);
    }

    public void addLink(String roleName, String reverseRoleName, ObjectPlusPlus targetObject) {
        addLinkInternal(roleName, reverseRoleName, targetObject, targetObject, -1, false);
    }
    public void addPart(String roleName, String reverseRoleName, ObjectPlusPlus partObject) throws Exception {
        if (partObject == null) throw new IllegalArgumentException("part == null");
        synchronized (partOwner) {
            if (partOwner.containsKey(partObject)) {
                throw new Exception("Ta część jest już połączona z inną całością!");
            }
            addLinkInternal(roleName, reverseRoleName, partObject, partObject, -1, false);
            partOwner.put(partObject, this);
        }
    }
    public void removePart(String roleName, String reverseRoleName, ObjectPlusPlus partObject) {
        if (partObject == null) return;
        synchronized (partOwner) {
            ObjectPlusPlus owner = partOwner.get(partObject);
            if (owner == this) {
                removeLinkInternal(roleName, reverseRoleName, partObject, false, true);
                partOwner.remove(partObject);
            }
        }
    }
    private void removeLinkInternal(String roleName,
                                    String reverseRoleName,
                                    ObjectPlusPlus targetObject,
                                    boolean reverseCall,
                                    boolean compositionLink) {
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);
        if (objectLinks == null) return;

        objectLinks.values().removeIf(obj -> obj == targetObject);

        if (!reverseCall && reverseRoleName != null && !reverseRoleName.isEmpty()) {
            targetObject.removeLinkInternal(reverseRoleName, roleName, this, true, compositionLink);
        }

        if (compositionLink) {
            synchronized (partOwner) {
                ObjectPlusPlus owner = partOwner.get(targetObject);
                if (owner == this) {
                    partOwner.remove(targetObject);
                }
            }
        }
    }

    public void removeLink(String roleName, String reverseRoleName, ObjectPlusPlus targetObject) {
        removeLinkInternal(roleName, reverseRoleName, targetObject, false, false);
    }

    public java.util.List<ObjectPlusPlus> getLinks(String roleName) {
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);
        if (objectLinks == null) return java.util.Collections.emptyList();
        return new java.util.ArrayList<>(objectLinks.values());
    }

    public ObjectPlusPlus getLinkedObject(String roleName, Object qualifier) {
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);
        if (objectLinks == null) return null;
        return objectLinks.get(qualifier);
    }

    public boolean isLink(String roleName, ObjectPlusPlus targetObject) {
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);
        return objectLinks != null && objectLinks.containsValue(targetObject);
    }

    public void showLinks(String roleName) {
        Map<Object, ObjectPlusPlus> objectLinks = links.get(roleName);
        if (objectLinks == null || objectLinks.isEmpty()) {
            System.out.println("Brak powiązań dla roli: " + roleName);
            return;
        }
        System.out.println(this.getClass().getSimpleName() + " ==> " + roleName);
        for (Object obj : objectLinks.values()) {
            System.out.println("   " + obj);
        }
    }
}
