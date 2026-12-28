package p378pv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7341x;
import p226ix.C5897c;
import p271kx.C6452l;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p488uv.C10464w;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import tv.InterfaceC9890c;

/* JADX INFO: renamed from: pv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8273a implements InterfaceC9890c {

    /* JADX INFO: renamed from: a */
    public final C6452l f34845a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9182a0 f34846b;

    public C8273a(C6452l c6452l, C10467z module) {
        AbstractC6405j.m14278f(module, "module");
        this.f34845a = c6452l;
        this.f34846b = module;
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: a */
    public final Collection mo17370a(C10470c packageFqName) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        return C7341x.f30923a;
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: b */
    public final InterfaceC9196f mo17371b(C10469b classId) {
        C10470c c10470c;
        C8285m c8285mM17375a;
        AbstractC6405j.m14278f(classId, "classId");
        if (classId.f41882c || classId.m19759g()) {
            return null;
        }
        String str = classId.f41881b.f41884a.f41887a;
        if (!AbstractC12165o.m21672s(str, "Function", false) || (c8285mM17375a = C8286n.f34865c.m17375a(str, (c10470c = classId.f41880a))) == null) {
            return null;
        }
        AbstractC8284l abstractC8284l = c8285mM17375a.f34863a;
        int i11 = c8285mM17375a.f34864b;
        List list = (List) AbstractC11190md.m20489a(((C10464w) this.f34846b.mo16221E(c10470c)).f41861f, C10464w.f41857L[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C5897c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (AbstractC7332o.m15722J(arrayList2) == null) {
            return new C8275c(this.f34845a, (C5897c) AbstractC7332o.m15720H(arrayList), abstractC8284l, i11);
        }
        throw new ClassCastException();
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: c */
    public final boolean mo17372c(C10470c packageFqName, C10473f name) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        AbstractC6405j.m14278f(name, "name");
        String strM19776b = name.m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return (AbstractC12172v.m21694o(strM19776b, "Function", false) || AbstractC12172v.m21694o(strM19776b, "KFunction", false) || AbstractC12172v.m21694o(strM19776b, "SuspendFunction", false) || AbstractC12172v.m21694o(strM19776b, "KSuspendFunction", false)) && C8286n.f34865c.m17375a(strM19776b, packageFqName) != null;
    }
}
