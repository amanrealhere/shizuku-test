package p363p0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p040c0.AbstractC1273e;
import p040c0.C1271d;
import p274l1.C6518c;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: p0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8084j {

    /* JADX INFO: renamed from: a */
    public C6518c f34177a;

    /* JADX INFO: renamed from: b */
    public final float f34178b;

    /* JADX INFO: renamed from: c */
    public final boolean f34179c;

    /* JADX INFO: renamed from: d */
    public Float f34180d;

    /* JADX INFO: renamed from: e */
    public C6518c f34181e;

    /* JADX INFO: renamed from: f */
    public final C1271d f34182f = AbstractC1273e.m3003a(0.0f);

    /* JADX INFO: renamed from: g */
    public final C1271d f34183g = AbstractC1273e.m3003a(0.0f);

    /* JADX INFO: renamed from: h */
    public final C1271d f34184h = AbstractC1273e.m3003a(0.0f);

    /* JADX INFO: renamed from: i */
    public final C0919r f34185i;

    /* JADX INFO: renamed from: j */
    public final C9619a1 f34186j;

    /* JADX INFO: renamed from: k */
    public final C9619a1 f34187k;

    public C8084j(C6518c c6518c, float f11, boolean z9) {
        this.f34177a = c6518c;
        this.f34178b = f11;
        this.f34179c = z9;
        C0919r c0919r = new C0919r(true);
        c0919r.m2414Z(null);
        this.f34185i = c0919r;
        Boolean bool = Boolean.FALSE;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f34186j = C9629d.m18748F(bool, c9664o0);
        this.f34187k = C9629d.m18748F(bool, c9664o0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m17169a(AbstractC9529c abstractC9529c) {
        C8081g c8081g;
        Object objM2372n;
        if (abstractC9529c instanceof C8081g) {
            c8081g = (C8081g) abstractC9529c;
            int i11 = c8081g.f34167H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8081g.f34167H = i11 - Integer.MIN_VALUE;
            } else {
                c8081g = new C8081g(this, abstractC9529c);
            }
        } else {
            c8081g = new C8081g(this, abstractC9529c);
        }
        Object obj = c8081g.f34169f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8081g.f34167H;
        Unit unit = Unit.f28134a;
        Continuation continuation = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c8081g.f34168e = this;
            c8081g.f34167H = 1;
            Object objM2372n2 = AbstractC0878d0.m2372n(new C8083i(this, continuation, 0), c8081g);
            if (objM2372n2 != enumC9174a) {
                objM2372n2 = unit;
            }
            if (objM2372n2 != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c8081g.f34168e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            this = c8081g.f34168e;
            AbstractC11267qe.m20542b(obj);
        }
        c8081g.f34168e = null;
        c8081g.f34167H = 3;
        this.getClass();
        objM2372n = AbstractC0878d0.m2372n(new C8083i(this, continuation, 1), c8081g);
        if (objM2372n != enumC9174a) {
            objM2372n = unit;
        }
        if (objM2372n != enumC9174a) {
            return enumC9174a;
        }
        return unit;
        this.f34186j.setValue(Boolean.TRUE);
        C0919r c0919r = this.f34185i;
        c8081g.f34168e = this;
        c8081g.f34167H = 2;
        if (c0919r.m2433u(c8081g) != enumC9174a) {
            c8081g.f34168e = null;
            c8081g.f34167H = 3;
            this.getClass();
            objM2372n = AbstractC0878d0.m2372n(new C8083i(this, continuation, 1), c8081g);
            if (objM2372n != enumC9174a) {
                objM2372n = unit;
            }
            if (objM2372n != enumC9174a) {
                return unit;
            }
        }
        return enumC9174a;
    }
}
