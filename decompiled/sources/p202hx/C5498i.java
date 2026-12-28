package p202hx;

import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import p106dy.C4075x;
import p271kx.C6450j;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9196f;
import p489uw.C10469b;
import p489uw.C10470c;

/* JADX INFO: renamed from: hx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5498i {

    /* JADX INFO: renamed from: c */
    public static final Set f25277c;

    /* JADX INFO: renamed from: a */
    public final C5500k f25278a;

    /* JADX INFO: renamed from: b */
    public final C6450j f25279b;

    static {
        C10470c c10470cM19770i = AbstractC8046p.f34059c.m19770i();
        f25277c = AbstractC7325h0.m15659g(new C10469b(c10470cM19770i.m19761b(), c10470cM19770i.f41884a.m19768g()));
    }

    public C5498i(C5500k c5500k) {
        this.f25278a = c5500k;
        this.f25279b = c5500k.f25281a.m14339c(new C4075x(8, this));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC9196f m13024a(C10469b classId, C5495f c5495f) {
        AbstractC6405j.m14278f(classId, "classId");
        return (InterfaceC9196f) this.f25279b.invoke(new C5497h(classId, c5495f));
    }
}
