package p545x9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p267ks.C6431d;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7990n;
import p355os.InterfaceC7989m;
import p355os.InterfaceC7995s;
import p355os.InterfaceC7996t;

/* JADX INFO: renamed from: x9.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11941y {
    /* JADX INFO: renamed from: a */
    public static final C7978e m21327a(InterfaceC7995s interfaceC7995s) {
        AbstractC6405j.m14278f(interfaceC7995s, "<this>");
        InterfaceC7989m interfaceC7989mMo2301a = interfaceC7995s.mo2301a();
        List list = AbstractC7994r.f33901a;
        String strMo10783n = interfaceC7989mMo2301a.mo10783n("Content-Type");
        if (strMo10783n == null) {
            return null;
        }
        C7978e c7978e = C7978e.f33867f;
        return AbstractC11905v.m21302a(strMo10783n);
    }

    /* JADX INFO: renamed from: b */
    public static final C7978e m21328b(InterfaceC7996t interfaceC7996t) {
        AbstractC6405j.m14278f(interfaceC7996t, "<this>");
        C7990n c7990nMo12331a = interfaceC7996t.mo12331a();
        List list = AbstractC7994r.f33901a;
        String strM2705O0 = c7990nMo12331a.m2705O0("Content-Type");
        if (strM2705O0 == null) {
            return null;
        }
        C7978e c7978e = C7978e.f33867f;
        return AbstractC11905v.m21302a(strM2705O0);
    }

    /* JADX INFO: renamed from: c */
    public static final void m21329c(C6431d c6431d, C7978e type) {
        AbstractC6405j.m14278f(type, "type");
        C7990n c7990n = c6431d.f28188c;
        List list = AbstractC7994r.f33901a;
        String value = type.toString();
        c7990n.getClass();
        AbstractC6405j.m14278f(value, "value");
        c7990n.mo2712V0(value);
        List listM2701K0 = c7990n.m2701K0("Content-Type");
        listM2701K0.clear();
        listM2701K0.add(value);
    }
}
