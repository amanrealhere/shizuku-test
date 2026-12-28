package p578y9;

import p037bu.AbstractC1204b;
import p530wt.InterfaceC11521g;

/* JADX INFO: renamed from: y9.kc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12487kc {
    /* JADX INFO: renamed from: a */
    public void m21997a(InterfaceC11521g interfaceC11521g) {
        AbstractC1204b.m2909a(interfaceC11521g, "observer is null");
        try {
            mo12346b(interfaceC11521g);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo12346b(InterfaceC11521g interfaceC11521g);
}
