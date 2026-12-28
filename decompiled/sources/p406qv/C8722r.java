package p406qv;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7341x;
import p106dy.C4075x;
import p202hx.C5500k;
import p226ix.C5895a;
import p226ix.C5897c;
import p226ix.C5898d;
import p271kx.C6450j;
import p271kx.C6452l;
import p271kx.EnumC6451k;
import p358ov.AbstractC8047q;
import p359ow.C8055d;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9204i0;
import p488uv.C10467z;
import p489uw.C10470c;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11037eb;

/* JADX INFO: renamed from: qv.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C8722r implements InterfaceC9204i0 {

    /* JADX INFO: renamed from: a */
    public final C6452l f36582a;

    /* JADX INFO: renamed from: b */
    public final C10467z f36583b;

    /* JADX INFO: renamed from: c */
    public C5500k f36584c;

    /* JADX INFO: renamed from: d */
    public final C6450j f36585d;

    public C8722r(C6452l c6452l, C8055d c8055d, C10467z c10467z) {
        this.f36582a = c6452l;
        this.f36583b = c10467z;
        this.f36585d = c6452l.m14339c(new C4075x(7, this));
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: a */
    public final void mo13020a(C10470c fqName, ArrayList arrayList) {
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC10488k.m19782a(arrayList, this.f36585d.invoke(fqName));
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: b */
    public final boolean mo13021b(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        C6450j c6450j = this.f36585d;
        Object obj = c6450j.f28234b.get(fqName);
        return ((obj == null || obj == EnumC6451k.COMPUTING) ? m17876c(fqName) : (InterfaceC9197f0) c6450j.invoke(fqName)) == null;
    }

    /* JADX INFO: renamed from: c */
    public final C5897c m17876c(C10470c fqName) throws IOException {
        InputStream inputStreamM13483a;
        AbstractC6405j.m14278f(fqName, "fqName");
        C10473f segment = AbstractC8047q.f34098k;
        AbstractC6405j.m14278f(segment, "segment");
        if (fqName.f41884a.m19769h(segment)) {
            C5895a.f26483m.getClass();
            inputStreamM13483a = C5898d.m13483a(C5895a.m13481a(fqName));
        } else {
            inputStreamM13483a = null;
        }
        if (inputStreamM13483a != null) {
            return AbstractC11037eb.m20368a(fqName, this.f36582a, this.f36583b, inputStreamM13483a);
        }
        return null;
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: i */
    public final Collection mo13023i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return C7341x.f30923a;
    }
}
