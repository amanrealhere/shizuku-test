package p578y9;

import eu.C4303e;
import eu.C4305g;
import java.util.concurrent.TimeUnit;
import p037bu.AbstractC1204b;
import p248ju.AbstractC6197f;
import p530wt.AbstractC11520f;
import p530wt.InterfaceC11516b;

/* JADX INFO: renamed from: y9.jc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12469jc {
    /* JADX INFO: renamed from: a */
    public void m21984a(InterfaceC11516b interfaceC11516b) {
        AbstractC1204b.m2909a(interfaceC11516b, "observer is null");
        try {
            mo11765b(interfaceC11516b);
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
    public abstract void mo11765b(InterfaceC11516b interfaceC11516b);

    /* JADX INFO: renamed from: c */
    public C4303e m21985c() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        AbstractC11520f abstractC11520f = AbstractC6197f.f27539a;
        AbstractC1204b.m2909a(timeUnit, "unit is null");
        AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
        return new C4303e(this, new C4305g(Math.max(0L, 4L), abstractC11520f), 1);
    }
}
