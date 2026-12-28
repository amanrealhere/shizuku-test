package p475ub;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.lang.reflect.Field;
import java.util.AbstractMap;
import java.util.Set;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ub.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10350k extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public final Object f41506a;

    /* JADX INFO: renamed from: b */
    public final C10345f f41507b;

    public C10350k(Object obj, boolean z9) {
        this.f41506a = obj;
        this.f41507b = C10345f.m19605b(obj.getClass(), z9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C0367i1(4, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        C10354o c10354oM19606a;
        if ((obj instanceof String) && (c10354oM19606a = this.f41507b.m19606a((String) obj)) != null) {
            return C10354o.m19619a(this.f41506a, c10354oM19606a.f41522b);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        C10354o c10354oM19606a = this.f41507b.m19606a(str);
        AbstractC12580pf.m22112i(c10354oM19606a, "no field of key " + str);
        Field field = c10354oM19606a.f41522b;
        Object obj3 = this.f41506a;
        Object objM19619a = C10354o.m19619a(obj3, field);
        obj2.getClass();
        c10354oM19606a.m19623e(obj3, obj2);
        return objM19619a;
    }
}
