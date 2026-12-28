package p430rr;

import io.grpc.Metadata;
import java.io.InputStream;
import java.util.logging.Logger;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.InterfaceC8620d1;
import p509vt.AbstractC10805b;
import p509vt.C10804a;
import r50.C8886s;

/* JADX INFO: renamed from: rr.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9098s extends AbstractRunnableC9008f0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37716c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7238b f37717d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f37718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9098s(C7238b c7238b, Metadata metadata) {
        super(0, ((C9119v) c7238b.f30699d).f37769n);
        this.f37717d = c7238b;
        this.f37718e = metadata;
    }

    @Override // p430rr.AbstractRunnableC9008f0
    /* JADX INFO: renamed from: b */
    public final void mo18309b() {
        switch (this.f37716c) {
            case 0:
                C7238b c7238b = this.f37717d;
                AbstractC10805b.m20142c();
                try {
                    AbstractC10805b.m20140a();
                    AbstractC10805b.f43109a.getClass();
                    if (((C8668t1) c7238b.f30698c) == null) {
                        try {
                            ((AbstractC8618d) c7238b.f30697b).mo12321z((Metadata) this.f37718e);
                        } catch (Throwable th2) {
                            C8668t1 c8668t1M17841h = C8668t1.f36450f.m17840g(th2).m17841h("Failed to read headers");
                            c7238b.f30698c = c8668t1M17841h;
                            ((C9119v) c7238b.f30699d).f37773r.mo18275g(c8668t1M17841h);
                        }
                        break;
                    }
                    AbstractC10805b.f43109a.getClass();
                    return;
                } catch (Throwable th3) {
                    try {
                        AbstractC10805b.f43109a.getClass();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                AbstractC10805b.m20142c();
                try {
                    AbstractC10805b.m20140a();
                    C10804a c10804a = AbstractC10805b.f43109a;
                    c10804a.getClass();
                    m18406c();
                    c10804a.getClass();
                    return;
                } catch (Throwable th5) {
                    try {
                        AbstractC10805b.f43109a.getClass();
                        break;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18406c() {
        C8886s c8886s = (C8886s) this.f37718e;
        C7238b c7238b = this.f37717d;
        C9119v c9119v = (C9119v) c7238b.f30699d;
        if (((C8668t1) c7238b.f30698c) != null) {
            Logger logger = AbstractC9023h1.f37425a;
            while (true) {
                InputStream inputStreamM18154d = c8886s.m18154d();
                if (inputStreamM18154d == null) {
                    return;
                } else {
                    AbstractC9023h1.m18315b(inputStreamM18154d);
                }
            }
        } else {
            while (true) {
                try {
                    InputStream inputStreamM18154d2 = c8886s.m18154d();
                    if (inputStreamM18154d2 == null) {
                        return;
                    }
                    try {
                        ((AbstractC8618d) c7238b.f30697b).mo12318A(((InterfaceC8620d1) c9119v.f37765j.f31300g).mo12325a(inputStreamM18154d2));
                        inputStreamM18154d2.close();
                    } catch (Throwable th2) {
                        AbstractC9023h1.m18315b(inputStreamM18154d2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Logger logger2 = AbstractC9023h1.f37425a;
                    while (true) {
                        InputStream inputStreamM18154d3 = c8886s.m18154d();
                        if (inputStreamM18154d3 == null) {
                            C8668t1 c8668t1M17841h = C8668t1.f36450f.m17840g(th3).m17841h("Failed to read message.");
                            c7238b.f30698c = c8668t1M17841h;
                            c9119v.f37773r.mo18275g(c8668t1M17841h);
                            return;
                        }
                        AbstractC9023h1.m18315b(inputStreamM18154d3);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9098s(C7238b c7238b, C8886s c8886s) {
        super(0, ((C9119v) c7238b.f30699d).f37769n);
        this.f37717d = c7238b;
        this.f37718e = c8886s;
    }
}
