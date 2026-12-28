package p106dy;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6416u;
import p021ay.InterfaceC0945z1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: dy.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4072u extends C4061j {

    /* JADX INFO: renamed from: Q */
    public final EnumC4052c f20960Q;

    public C4072u(int i11, EnumC4052c enumC4052c) {
        super(i11);
        this.f20960Q = enumC4052c;
        if (enumC4052c != EnumC4052c.SUSPEND) {
            if (i11 < 1) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC6416u.f28156a.mo14287b(C4061j.class).mo14268k() + " instead").toString());
        }
    }

    /* JADX INFO: renamed from: L */
    public final Object m11518L(Object obj, boolean z9) {
        EnumC4052c enumC4052c = this.f20960Q;
        EnumC4052c enumC4052c2 = EnumC4052c.DROP_LATEST;
        Unit unit = Unit.f28134a;
        if (enumC4052c == enumC4052c2) {
            Object objMo11473c = super.mo11473c(obj);
            return (!(objMo11473c instanceof C4067p) || (objMo11473c instanceof C4066o)) ? objMo11473c : unit;
        }
        Object obj2 = AbstractC4063l.f20936d;
        C4069r c4069r = (C4069r) C4061j.f20929f.get(this);
        while (true) {
            long andIncrement = C4061j.f20925b.getAndIncrement(this);
            long j11 = 1152921504606846975L & andIncrement;
            boolean zM11502v = m11502v(andIncrement, false);
            int i11 = AbstractC4063l.f20934b;
            long j12 = i11;
            long j13 = j11 / j12;
            int i12 = (int) (j11 % j12);
            if (c4069r.f25396c != j13) {
                C4069r c4069rM11478a = C4061j.m11478a(this, j13, c4069r);
                if (c4069rM11478a != null) {
                    c4069r = c4069rM11478a;
                } else if (zM11502v) {
                    return new C4066o(m11500s());
                }
            }
            int iM11480h = C4061j.m11480h(this, c4069r, i12, obj, j11, obj2, zM11502v);
            if (iM11480h == 0) {
                c4069r.m13055b();
                return unit;
            }
            if (iM11480h != 1) {
                if (iM11480h != 2) {
                    if (iM11480h == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM11480h == 4) {
                        if (j11 < C4061j.f20926c.get(this)) {
                            c4069r.m13055b();
                        }
                        return new C4066o(m11500s());
                    }
                    if (iM11480h == 5) {
                        c4069r.m13055b();
                    }
                } else {
                    if (zM11502v) {
                        c4069r.m13077i();
                        return new C4066o(m11500s());
                    }
                    InterfaceC0945z1 interfaceC0945z1 = obj2 instanceof InterfaceC0945z1 ? (InterfaceC0945z1) obj2 : null;
                    if (interfaceC0945z1 != null) {
                        interfaceC0945z1.mo2452b(c4069r, i12 + i11);
                    }
                    m11495n((c4069r.f25396c * j12) + ((long) i12));
                }
            }
            return unit;
        }
    }

    @Override // p106dy.C4061j, p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: c */
    public final Object mo11473c(Object obj) {
        return m11518L(obj, false);
    }

    @Override // p106dy.C4061j, p106dy.InterfaceC4053c0
    /* JADX INFO: renamed from: k */
    public final Object mo11474k(Object obj, Continuation continuation) throws Throwable {
        if (m11518L(obj, true) instanceof C4066o) {
            throw m11500s();
        }
        return Unit.f28134a;
    }

    @Override // p106dy.C4061j
    /* JADX INFO: renamed from: y */
    public final boolean mo11505y() {
        return this.f20960Q == EnumC4052c.DROP_OLDEST;
    }
}
