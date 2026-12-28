package p430rr;

import java.util.Map;
import p403qr.C8635i1;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.a5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8978a5 {

    /* JADX INFO: renamed from: a */
    public final boolean f37312a;

    /* JADX INFO: renamed from: b */
    public final int f37313b;

    /* JADX INFO: renamed from: c */
    public final int f37314c;

    /* JADX INFO: renamed from: d */
    public final C9021h f37315d;

    public C8978a5(boolean z9, int i11, int i12, C9021h c9021h) {
        this.f37312a = z9;
        this.f37313b = i11;
        this.f37314c = i12;
        this.f37315d = c9021h;
    }

    /* JADX INFO: renamed from: a */
    public final C8635i1 m18255a(Map map) {
        Object obj;
        try {
            C8635i1 c8635i1Mo13234P = this.f37315d.mo13234P(map);
            if (c8635i1Mo13234P == null) {
                obj = null;
            } else {
                C8668t1 c8668t1 = c8635i1Mo13234P.f36383a;
                if (c8668t1 != null) {
                    return new C8635i1(c8668t1);
                }
                obj = c8635i1Mo13234P.f36384b;
            }
            return new C8635i1(C8983b3.m18270a(map, this.f37312a, this.f37313b, this.f37314c, obj));
        } catch (RuntimeException e2) {
            return new C8635i1(C8668t1.f36451g.m17841h("failed to parse service config").m17840g(e2));
        } catch (Throwable th2) {
            return new C8635i1(C8668t1.f36456l.m17841h("Unexpected error parsing service config").m17840g(th2));
        }
    }
}
