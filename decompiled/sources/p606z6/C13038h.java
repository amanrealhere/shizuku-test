package p606z6;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p554xk.C12033a;
import p578y9.AbstractC12365df;

/* JADX INFO: renamed from: z6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13038h {

    /* JADX INFO: renamed from: b */
    public static final C13038h f48185b;

    /* JADX INFO: renamed from: a */
    public final HashMap f48186a;

    static {
        C13038h c13038h = new C13038h(new LinkedHashMap());
        AbstractC12365df.m21892c(c13038h);
        f48185b = c13038h;
    }

    public C13038h(C13038h other) {
        AbstractC6405j.m14278f(other, "other");
        this.f48186a = new HashMap(other.f48186a);
    }

    /* JADX INFO: renamed from: a */
    public final String m22535a(String str) {
        Object obj = this.f48186a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22536b(String str) {
        Object obj = this.f48186a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && C13038h.class.equals(obj.getClass())) {
                HashMap map = ((C13038h) obj).f48186a;
                HashMap map2 = this.f48186a;
                Set<String> setKeySet = map2.keySet();
                if (AbstractC6405j.m14274b(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = AbstractC7329l.m15690g(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.f48186a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return AbstractC0073a.m167s(new StringBuilder("Data {"), AbstractC7332o.m15727O(this.f48186a.entrySet(), null, null, null, new C12033a(11), 31), ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    public C13038h(LinkedHashMap values) {
        AbstractC6405j.m14278f(values, "values");
        this.f48186a = new HashMap(values);
    }
}
