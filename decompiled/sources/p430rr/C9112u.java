package p430rr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8657q;
import p403qr.C8668t1;
import p509vt.AbstractC10805b;

/* JADX INFO: renamed from: rr.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C9112u extends AbstractRunnableC9008f0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37745c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9112u(C9087q2 c9087q2, C8657q c8657q) {
        super(0, c8657q);
        this.f37746d = c9087q2;
    }

    @Override // p430rr.AbstractRunnableC9008f0
    /* JADX INFO: renamed from: b */
    public final void mo18309b() {
        List list;
        switch (this.f37745c) {
            case 0:
                C7238b c7238b = (C7238b) this.f37746d;
                AbstractC10805b.m20142c();
                try {
                    AbstractC10805b.m20140a();
                    AbstractC10805b.f43109a.getClass();
                    if (((C8668t1) c7238b.f30698c) == null) {
                        try {
                            ((AbstractC8618d) c7238b.f30697b).mo12319B();
                        } catch (Throwable th2) {
                            C8668t1 c8668t1M17841h = C8668t1.f36450f.m17840g(th2).m17841h("Failed to call onReady.");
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
            case 1:
                ((C9087q2) this.f37746d).m18398Q();
                return;
            default:
                C9050l0 c9050l0 = (C9050l0) this.f37746d;
                c9050l0.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (c9050l0) {
                        try {
                            if (c9050l0.f37576n.isEmpty()) {
                                c9050l0.f37576n = null;
                                c9050l0.f37574l = true;
                                return;
                            } else {
                                list = c9050l0.f37576n;
                                c9050l0.f37576n = arrayList;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    list.clear();
                    arrayList = list;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9112u(C9087q2 c9087q2, C9050l0 c9050l0) {
        super(0, c9087q2.f37676m);
        this.f37746d = c9050l0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9112u(C7238b c7238b) {
        super(0, ((C9119v) c7238b.f30699d).f37769n);
        this.f37746d = c7238b;
    }
}
