package p517w1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.C0915p1;
import p108e0.C4149t0;
import p405qu.C8703g;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9527a;

/* JADX INFO: renamed from: w1.u */
/* JADX INFO: loaded from: classes.dex */
public final class C10916u implements InterfaceC10641b, Continuation {

    /* JADX INFO: renamed from: a */
    public final C0904m f43504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10918w f43505b;

    /* JADX INFO: renamed from: c */
    public C0904m f43506c;

    /* JADX INFO: renamed from: d */
    public EnumC10903h f43507d = EnumC10903h.Main;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C10918w f43508e;

    public C10916u(C10918w c10918w, C0904m c0904m) {
        this.f43508e = c10918w;
        this.f43504a = c0904m;
        this.f43505b = c10918w;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f43505b.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return f11 / this.f43505b.mo122b();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f43505b.mo117J();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f43505b.mo122b() * f11;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f43505b.mo119T(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f43505b.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f43505b.mo121Z(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f43505b.mo122b();
    }

    /* JADX INFO: renamed from: d */
    public final Object m20305d(EnumC10903h enumC10903h, AbstractC9527a abstractC9527a) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9527a));
        c0904m.m2459p();
        this.f43507d = enumC10903h;
        this.f43506c = c0904m;
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m20306e(long j11, Function2 function2, AbstractC9527a abstractC9527a) throws Throwable {
        C10915t c10915t;
        Throwable th2;
        C0915p1 c0915p1;
        C0904m c0904m;
        if (abstractC9527a instanceof C10915t) {
            c10915t = (C10915t) abstractC9527a;
            int i11 = c10915t.f43500H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10915t.f43500H = i11 - Integer.MIN_VALUE;
            } else {
                c10915t = new C10915t(this, abstractC9527a);
            }
        } else {
            c10915t = new C10915t(this, abstractC9527a);
        }
        Object objInvoke = c10915t.f43502f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10915t.f43500H;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0915p1 = c10915t.f43501e;
            try {
                AbstractC11267qe.m20542b(objInvoke);
                c0915p1.mo2419e(C10896a.f43444a);
                return objInvoke;
            } catch (Throwable th3) {
                th2 = th3;
                c0915p1.mo2419e(C10896a.f43444a);
                throw th2;
            }
        }
        AbstractC11267qe.m20542b(objInvoke);
        if (j11 <= 0 && (c0904m = this.f43506c) != null) {
            c0904m.resumeWith(AbstractC11267qe.m20541a(new C10904i(j11)));
        }
        C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(this.f43508e.m11933j0(), null, null, new C4149t0(j11, this, null), 3);
        try {
            c10915t.f43501e = c0915p1M2345C;
            c10915t.f43500H = 1;
            objInvoke = function2.invoke(this, c10915t);
            if (objInvoke == obj) {
                return obj;
            }
            c0915p1 = c0915p1M2345C;
            c0915p1.mo2419e(C10896a.f43444a);
            return objInvoke;
        } catch (Throwable th4) {
            th2 = th4;
            c0915p1 = c0915p1M2345C;
            c0915p1.mo2419e(C10896a.f43444a);
            throw th2;
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return C8703g.f36530a;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f43505b.mo123j(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f43505b.mo124o(j11);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        C10918w c10918w = this.f43508e;
        synchronized (c10918w.f43515k2) {
            c10918w.f43515k2.m19941n(this);
        }
        this.f43504a.resumeWith(obj);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f43505b.mo125y(f11);
    }
}
