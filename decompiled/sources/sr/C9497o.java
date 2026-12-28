package sr;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import t00.C9699a;

/* JADX INFO: renamed from: sr.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9497o extends LinkedHashMap {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39028a = 0;

    public /* synthetic */ C9497o() {
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.f39028a) {
            case 1:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.f39028a) {
            case 1:
                if (obj instanceof String) {
                    return super.containsValue((String) obj);
                }
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object get(Object obj) {
        switch (this.f39028a) {
            case 1:
                if (obj instanceof String) {
                    return (String) super.get((String) obj);
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.f39028a) {
            case 1:
                return !(obj instanceof String) ? obj2 : (String) super.getOrDefault((String) obj, (String) obj2);
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ Object remove(Object obj) {
        switch (this.f39028a) {
            case 1:
                if (obj instanceof String) {
                    return (String) super.remove((String) obj);
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry eldest) {
        switch (this.f39028a) {
            case 0:
                return size() > 100;
            default:
                AbstractC6405j.m14278f(eldest, "eldest");
                return super.size() > 64;
        }
    }

    public C9497o(C9699a c9699a) {
        super(64, 0.75f, true);
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.f39028a) {
            case 1:
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove((String) obj, (String) obj2);
                }
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }
}
