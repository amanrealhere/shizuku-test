package p594yr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: yr.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12852c0 extends AbstractC12860k {

    /* JADX INFO: renamed from: s */
    public static final C8646m0 f47558s = C8646m0.m17813b("round_robin connecting: TCP/TLS handshake in progress to child balancers");

    /* JADX INFO: renamed from: q */
    public final AtomicInteger f47559q;

    /* JADX INFO: renamed from: r */
    public AbstractC8652o0 f47560r;

    public C12852c0(AbstractC8618d abstractC8618d) {
        super(abstractC8618d);
        this.f47559q = new AtomicInteger(new Random().nextInt());
        this.f47560r = new C8643l0(f47558s);
    }

    @Override // p594yr.AbstractC12860k
    /* JADX INFO: renamed from: Q */
    public final void mo22350Q() {
        ArrayList arrayList = new ArrayList();
        for (C12848a0 c12848a0 : this.f47584j) {
            if (c12848a0.f47550c == EnumC8645m.READY) {
                arrayList.add(c12848a0);
            }
        }
        if (!arrayList.isEmpty()) {
            m22352S(EnumC8645m.READY, m22351R(arrayList));
            return;
        }
        Iterator it = this.f47584j.iterator();
        while (it.hasNext()) {
            EnumC8645m enumC8645m = ((C12848a0) it.next()).f47550c;
            EnumC8645m enumC8645m2 = EnumC8645m.CONNECTING;
            if (enumC8645m == enumC8645m2 || enumC8645m == EnumC8645m.IDLE) {
                m22352S(enumC8645m2, new C8643l0(f47558s));
                return;
            }
        }
        m22352S(EnumC8645m.TRANSIENT_FAILURE, m22351R(this.f47584j));
    }

    /* JADX INFO: renamed from: R */
    public final C12850b0 m22351R(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C12848a0) it.next()).f47551d);
        }
        return new C12850b0(arrayList2, this.f47559q);
    }

    /* JADX INFO: renamed from: S */
    public final void m22352S(EnumC8645m enumC8645m, AbstractC8652o0 abstractC8652o0) {
        if (enumC8645m == this.f47588n && abstractC8652o0.equals(this.f47560r)) {
            return;
        }
        this.f47585k.mo17706N(enumC8645m, abstractC8652o0);
        this.f47588n = enumC8645m;
        this.f47560r = abstractC8652o0;
    }
}
