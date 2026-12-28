package p106dy;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.InterfaceC0945z1;
import p203hy.AbstractC5532q;
import p203hy.AbstractC5533r;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dy.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4056e implements InterfaceC0945z1 {

    /* JADX INFO: renamed from: a */
    public Object f20911a = AbstractC4063l.f20948p;

    /* JADX INFO: renamed from: b */
    public C0904m f20912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4061j f20913c;

    public C4056e(C4061j c4061j) {
        this.f20913c = c4061j;
    }

    /* JADX INFO: renamed from: a */
    public final Object m11475a(AbstractC9529c abstractC9529c) throws Throwable {
        C4069r c4069rM11497p;
        Object obj = this.f20911a;
        boolean z9 = true;
        if (obj == AbstractC4063l.f20948p || obj == AbstractC4063l.f20944l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4061j.f20930s;
            C4061j c4061j = this.f20913c;
            C4069r c4069r = (C4069r) atomicReferenceFieldUpdater.get(c4061j);
            while (!c4061j.m11503w()) {
                long andIncrement = C4061j.f20926c.getAndIncrement(c4061j);
                long j11 = AbstractC4063l.f20934b;
                long j12 = andIncrement / j11;
                int i11 = (int) (andIncrement % j11);
                if (c4069r.f25396c != j12) {
                    c4069rM11497p = c4061j.m11497p(j12, c4069r);
                    if (c4069rM11497p == null) {
                        continue;
                    }
                } else {
                    c4069rM11497p = c4069r;
                }
                Object objM11489I = c4061j.m11489I(c4069rM11497p, i11, andIncrement, null);
                C4223b c4223b = AbstractC4063l.f20945m;
                if (objM11489I == c4223b) {
                    throw new IllegalStateException("unreachable");
                }
                C4223b c4223b2 = AbstractC4063l.f20947o;
                if (objM11489I == c4223b2) {
                    if (andIncrement < c4061j.m11501t()) {
                        c4069rM11497p.m13055b();
                    }
                    c4069r = c4069rM11497p;
                } else {
                    if (objM11489I == AbstractC4063l.f20946n) {
                        C4061j c4061j2 = this.f20913c;
                        C0904m c0904mM2380v = AbstractC0878d0.m2380v(AbstractC11698d8.m20977b(abstractC9529c));
                        try {
                            this.f20912b = c0904mM2380v;
                            Object objM11489I2 = c4061j2.m11489I(c4069rM11497p, i11, andIncrement, this);
                            if (objM11489I2 != c4223b) {
                                if (objM11489I2 == c4223b2) {
                                    if (andIncrement < c4061j2.m11501t()) {
                                        c4069rM11497p.m13055b();
                                    }
                                    C4069r c4069r2 = (C4069r) C4061j.f20930s.get(c4061j2);
                                    while (true) {
                                        if (c4061j2.m11503w()) {
                                            C0904m c0904m = this.f20912b;
                                            AbstractC6405j.m14275c(c0904m);
                                            this.f20912b = null;
                                            this.f20911a = AbstractC4063l.f20944l;
                                            Throwable thM11498q = c4061j.m11498q();
                                            if (thM11498q != null) {
                                                c0904m.resumeWith(AbstractC11267qe.m20541a(thM11498q));
                                                break;
                                            }
                                            c0904m.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = C4061j.f20926c.getAndIncrement(c4061j2);
                                        long j13 = AbstractC4063l.f20934b;
                                        long j14 = andIncrement2 / j13;
                                        int i12 = (int) (andIncrement2 % j13);
                                        if (c4069r2.f25396c != j14) {
                                            C4069r c4069rM11497p2 = c4061j2.m11497p(j14, c4069r2);
                                            if (c4069rM11497p2 != null) {
                                                c4069r2 = c4069rM11497p2;
                                            }
                                        }
                                        Object objM11489I3 = c4061j2.m11489I(c4069r2, i12, andIncrement2, this);
                                        if (objM11489I3 == AbstractC4063l.f20945m) {
                                            mo2452b(c4069r2, i12);
                                            break;
                                        }
                                        if (objM11489I3 == AbstractC4063l.f20947o) {
                                            if (andIncrement2 < c4061j2.m11501t()) {
                                                c4069r2.m13055b();
                                            }
                                        } else {
                                            if (objM11489I3 == AbstractC4063l.f20946n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            c4069r2.m13055b();
                                            this.f20911a = objM11489I3;
                                            this.f20912b = null;
                                        }
                                    }
                                } else {
                                    c4069rM11497p.m13055b();
                                    this.f20911a = objM11489I2;
                                    this.f20912b = null;
                                }
                                c0904mM2380v.mo2442v(Boolean.TRUE, null);
                                break;
                            }
                            mo2452b(c4069rM11497p, i11);
                            Object objM2458o = c0904mM2380v.m2458o();
                            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                            return objM2458o;
                        } catch (Throwable th2) {
                            c0904mM2380v.m2448A();
                            throw th2;
                        }
                    }
                    c4069rM11497p.m13055b();
                    this.f20911a = objM11489I;
                }
            }
            this.f20911a = AbstractC4063l.f20944l;
            Throwable thM11498q2 = c4061j.m11498q();
            if (thM11498q2 != null) {
                int i13 = AbstractC5533r.f25397a;
                throw thM11498q2;
            }
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    @Override // p021ay.InterfaceC0945z1
    /* JADX INFO: renamed from: b */
    public final void mo2452b(AbstractC5532q abstractC5532q, int i11) {
        C0904m c0904m = this.f20912b;
        if (c0904m != null) {
            c0904m.mo2452b(abstractC5532q, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m11476c() throws Throwable {
        Object obj = this.f20911a;
        C4223b c4223b = AbstractC4063l.f20948p;
        if (obj == c4223b) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f20911a = c4223b;
        if (obj != AbstractC4063l.f20944l) {
            return obj;
        }
        Throwable thM11499r = this.f20913c.m11499r();
        int i11 = AbstractC5533r.f25397a;
        throw thM11499r;
    }
}
