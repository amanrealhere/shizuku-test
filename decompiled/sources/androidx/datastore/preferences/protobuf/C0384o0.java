package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0384o0 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C0384o0 f1704b;

    /* JADX INFO: renamed from: a */
    public boolean f1705a = true;

    static {
        C0384o0 c0384o0 = new C0384o0();
        f1704b = c0384o0;
        c0384o0.f1705a = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m1159a() {
        if (!this.f1705a) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0384o0 m1160b() {
        if (isEmpty()) {
            return new C0384o0();
        }
        C0384o0 c0384o0 = new C0384o0(this);
        c0384o0.f1705a = true;
        return c0384o0;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m1159a();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z9;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    Iterator it = entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (map.containsKey(entry.getKey())) {
                                Object value = entry.getValue();
                                Object obj2 = map.get(entry.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z9 = true;
                        }
                    }
                }
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iHashCode;
        int i11 = 0;
        for (Map.Entry entry : entrySet()) {
            Object key = entry.getKey();
            int iHashCode2 = 1;
            if (key instanceof byte[]) {
                byte[] bArr = (byte[]) key;
                int length = bArr.length;
                Charset charset = AbstractC0348c0.f1620a;
                iHashCode = length;
                for (byte b9 : bArr) {
                    iHashCode = (iHashCode * 31) + b9;
                }
                if (iHashCode == 0) {
                    iHashCode = 1;
                }
            } else {
                iHashCode = key.hashCode();
            }
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr2 = (byte[]) value;
                int length2 = bArr2.length;
                Charset charset2 = AbstractC0348c0.f1620a;
                int i12 = length2;
                for (byte b11 : bArr2) {
                    i12 = (i12 * 31) + b11;
                }
                if (i12 != 0) {
                    iHashCode2 = i12;
                }
            } else {
                iHashCode2 = value.hashCode();
            }
            i11 += iHashCode ^ iHashCode2;
        }
        return i11;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m1159a();
        Charset charset = AbstractC0348c0.f1620a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m1159a();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC0348c0.f1620a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m1159a();
        return super.remove(obj);
    }
}
