package p430rr;

import aq.C0726b0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.p2 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9080p2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37657a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9094r2 f37658b;

    public /* synthetic */ RunnableC9080p2(C9094r2 c9094r2, int i11) {
        this.f37657a = i11;
        this.f37658b = c9094r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        switch (this.f37657a) {
            case 0:
                C9094r2 c9094r2 = this.f37658b;
                C9122v2 c9122v2 = c9094r2.f37708m;
                AtomicReference atomicReference = c9094r2.f37705j;
                if (c9122v2.f37822L == null) {
                    if (atomicReference.get() == C9122v2.f37808t0) {
                        atomicReference.set(null);
                    }
                    c9094r2.f37708m.f37825O.m2248d0(C9122v2.f37805q0);
                    return;
                }
                return;
            case 1:
                if (this.f37658b.f37705j.get() == C9122v2.f37808t0) {
                    this.f37658b.f37705j.set(null);
                }
                LinkedHashSet linkedHashSet = this.f37658b.f37708m.f37822L;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((C9087q2) it.next()).mo12614h("Channel is forcefully shutdown", null);
                    }
                }
                C0726b0 c0726b0 = this.f37658b.f37708m.f37825O;
                C8668t1 c8668t1 = C9122v2.f37804p0;
                c0726b0.m2248d0(c8668t1);
                synchronized (c0726b0.f3519b) {
                    arrayList = new ArrayList((HashSet) c0726b0.f3520c);
                    break;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC9125w) it2.next()).mo18275g(c8668t1);
                }
                ((C9122v2) c0726b0.f3522e).f37824N.mo18267b(c8668t1);
                return;
            default:
                this.f37658b.f37708m.m18428a0();
                return;
        }
    }
}
