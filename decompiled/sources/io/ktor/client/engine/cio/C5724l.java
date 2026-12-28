package io.ktor.client.engine.cio;

import aq.C0741k;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p046c6.C1564d;
import p077ct.C3540a;
import p077ct.C3548i;
import p155ft.C4882b;
import p267ks.AbstractC6435h;
import p267ks.C6431d;
import p267ks.C6432e;
import p267ks.C6434g;
import p355os.AbstractC7994r;
import p355os.C7990n;
import p355os.C7991o;
import p355os.C7997u;
import p355os.C7999w;
import p474u9.AbstractC10225p5;
import p522w9.AbstractC11206na;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import p545x9.AbstractC11690d0;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5724l extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f25950H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C4882b f25951L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC5753h0 f25952M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC5793k0 f25953Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ CoroutineContext f25954X;

    /* JADX INFO: renamed from: e */
    public int f25955e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6432e f25956f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC5793k0 f25957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5724l(C6432e c6432e, InterfaceC5793k0 interfaceC5793k0, boolean z9, C4882b c4882b, InterfaceC5753h0 interfaceC5753h0, InterfaceC5793k0 interfaceC5793k1, CoroutineContext coroutineContext, Continuation continuation) {
        super(2, continuation);
        this.f25956f = c6432e;
        this.f25957s = interfaceC5793k0;
        this.f25950H = z9;
        this.f25951L = c4882b;
        this.f25952M = interfaceC5753h0;
        this.f25953Q = interfaceC5793k1;
        this.f25954X = coroutineContext;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C5724l(this.f25956f, this.f25957s, this.f25950H, this.f25951L, this.f25952M, this.f25953Q, this.f25954X, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5724l) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[PHI: r15
      0x0056: PHI (r15v5 java.lang.Object) = (r15v4 java.lang.Object), (r15v0 java.lang.Object) binds: [B:16:0x0052, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c A[PHI: r1
      0x006c: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v16 java.lang.Object) binds: [B:21:0x0068, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5 A[PHI: r15
      0x00f5: PHI (r15v12 ks.e) = (r15v7 ks.e), (r7v0 ks.e), (r7v0 ks.e), (r15v13 ks.e) binds: [B:39:0x00f2, B:34:0x00e3, B:29:0x00d1, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0106 A[RETURN] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM2355M;
        C6434g c6434g;
        C7999w c7999w;
        Object objM2355M2;
        Object objM2355M3;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f25955e;
        InterfaceC5793k0 interfaceC5793k0 = this.f25953Q;
        C4882b c4882b = this.f25951L;
        InterfaceC5753h0 interfaceC5753h0 = this.f25952M;
        CoroutineContext coroutineContext = this.f25954X;
        int i12 = 1;
        InterfaceC5793k0 interfaceC5793k1 = this.f25957s;
        C6432e c6432e = this.f25956f;
        switch (i11) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                this.f25955e = 1;
                if (AbstractC11206na.m20500d(c6432e, interfaceC5793k1, this.f25950H, true, this) != enumC9174a) {
                    C5725m c5725m = new C5725m(interfaceC5753h0, null, i12);
                    this.f25955e = 2;
                    obj = AbstractC0878d0.m2357O(1000L, c5725m, this);
                    if (obj != enumC9174a) {
                        if (((Unit) obj) != null) {
                            this.f25955e = 3;
                            objM2355M = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                            if (objM2355M != enumC9174a) {
                                c6434g = (C6434g) objM2355M;
                                c7999w = c6434g.f28211a;
                                if (c7999w.equals(C7999w.f33917X)) {
                                    C6431d c6431d = new C6431d();
                                    C7997u c7997u = c6432e.f28193b;
                                    AbstractC6405j.m14278f(c7997u, "<set-?>");
                                    c6431d.f28187b = c7997u;
                                    c6431d.f28189d = c6432e.f28195d;
                                    C3540a c3540a = AbstractC6435h.f28218a;
                                    C3548i c3548i = c6431d.f28191f;
                                    c6431d.m14317c((C5470a) c3548i.m10777e(c3540a));
                                    AbstractC11690d0.m20973e(c6431d.f28186a, c6432e.f28192a);
                                    C7991o c7991o = c6432e.f28194c;
                                    C7990n c7990n = c6431d.f28188c;
                                    c7990n.m2698H0(c7991o);
                                    AbstractC10225p5.m19488a(c3548i, c6432e.f28197f);
                                    List list = AbstractC7994r.f33901a;
                                    ((Map) c7990n.f4851b).remove("Expect");
                                    C6432e c6432eM14316b = c6431d.m14316b();
                                    this.f25955e = 4;
                                    objM2355M2 = AbstractC0878d0.m2355M(coroutineContext, new C1564d(c6432eM14316b, this.f25957s, this.f25950H, true, coroutineContext, (Continuation) null), this);
                                    if (objM2355M2 != enumC9174a) {
                                        objM2355M2 = Unit.f28134a;
                                    }
                                    if (objM2355M2 != enumC9174a) {
                                        this.f25955e = 7;
                                        objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                        if (objM2355M3 != enumC9174a) {
                                            return objM2355M3;
                                        }
                                    }
                                } else {
                                    if (c7999w.equals(C7999w.f33919c)) {
                                        AbstractC11355va.m20601a(interfaceC5793k1);
                                        return c6434g;
                                    }
                                    this.f25955e = 5;
                                    if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                                        this.f25955e = 7;
                                        objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                        if (objM2355M3 != enumC9174a) {
                                            return objM2355M3;
                                        }
                                    }
                                }
                            }
                        } else {
                            c6432e = c6432e;
                            this.f25955e = 6;
                            if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                                this.f25955e = 7;
                                objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                if (objM2355M3 != enumC9174a) {
                                    return objM2355M3;
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 1:
                AbstractC11267qe.m20542b(obj);
                C5725m c5725m2 = new C5725m(interfaceC5753h0, null, i12);
                this.f25955e = 2;
                obj = AbstractC0878d0.m2357O(1000L, c5725m2, this);
                if (obj != enumC9174a) {
                    if (((Unit) obj) != null) {
                        this.f25955e = 3;
                        objM2355M = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                        if (objM2355M != enumC9174a) {
                            c6434g = (C6434g) objM2355M;
                            c7999w = c6434g.f28211a;
                            if (c7999w.equals(C7999w.f33917X)) {
                                C6431d c6431d2 = new C6431d();
                                C7997u c7997u2 = c6432e.f28193b;
                                AbstractC6405j.m14278f(c7997u2, "<set-?>");
                                c6431d2.f28187b = c7997u2;
                                c6431d2.f28189d = c6432e.f28195d;
                                C3540a c3540a2 = AbstractC6435h.f28218a;
                                C3548i c3548i2 = c6431d2.f28191f;
                                c6431d2.m14317c((C5470a) c3548i2.m10777e(c3540a2));
                                AbstractC11690d0.m20973e(c6431d2.f28186a, c6432e.f28192a);
                                C7991o c7991o2 = c6432e.f28194c;
                                C7990n c7990n2 = c6431d2.f28188c;
                                c7990n2.m2698H0(c7991o2);
                                AbstractC10225p5.m19488a(c3548i2, c6432e.f28197f);
                                List list2 = AbstractC7994r.f33901a;
                                ((Map) c7990n2.f4851b).remove("Expect");
                                C6432e c6432eM14316b2 = c6431d2.m14316b();
                                this.f25955e = 4;
                                objM2355M2 = AbstractC0878d0.m2355M(coroutineContext, new C1564d(c6432eM14316b2, this.f25957s, this.f25950H, true, coroutineContext, (Continuation) null), this);
                                if (objM2355M2 != enumC9174a) {
                                    objM2355M2 = Unit.f28134a;
                                }
                                if (objM2355M2 != enumC9174a) {
                                    this.f25955e = 7;
                                    objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                    if (objM2355M3 != enumC9174a) {
                                        return objM2355M3;
                                    }
                                }
                            } else {
                                if (c7999w.equals(C7999w.f33919c)) {
                                    AbstractC11355va.m20601a(interfaceC5793k1);
                                    return c6434g;
                                }
                                this.f25955e = 5;
                                if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                                    this.f25955e = 7;
                                    objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                    if (objM2355M3 != enumC9174a) {
                                        return objM2355M3;
                                    }
                                }
                            }
                        }
                    } else {
                        c6432e = c6432e;
                        this.f25955e = 6;
                        if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                            this.f25955e = 7;
                            objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                            if (objM2355M3 != enumC9174a) {
                                return objM2355M3;
                            }
                        }
                    }
                }
                return enumC9174a;
            case 2:
                AbstractC11267qe.m20542b(obj);
                if (((Unit) obj) != null) {
                    this.f25955e = 3;
                    objM2355M = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                    if (objM2355M != enumC9174a) {
                        c6434g = (C6434g) objM2355M;
                        c7999w = c6434g.f28211a;
                        if (c7999w.equals(C7999w.f33917X)) {
                            C6431d c6431d3 = new C6431d();
                            C7997u c7997u3 = c6432e.f28193b;
                            AbstractC6405j.m14278f(c7997u3, "<set-?>");
                            c6431d3.f28187b = c7997u3;
                            c6431d3.f28189d = c6432e.f28195d;
                            C3540a c3540a3 = AbstractC6435h.f28218a;
                            C3548i c3548i3 = c6431d3.f28191f;
                            c6431d3.m14317c((C5470a) c3548i3.m10777e(c3540a3));
                            AbstractC11690d0.m20973e(c6431d3.f28186a, c6432e.f28192a);
                            C7991o c7991o3 = c6432e.f28194c;
                            C7990n c7990n3 = c6431d3.f28188c;
                            c7990n3.m2698H0(c7991o3);
                            AbstractC10225p5.m19488a(c3548i3, c6432e.f28197f);
                            List list3 = AbstractC7994r.f33901a;
                            ((Map) c7990n3.f4851b).remove("Expect");
                            C6432e c6432eM14316b3 = c6431d3.m14316b();
                            this.f25955e = 4;
                            objM2355M2 = AbstractC0878d0.m2355M(coroutineContext, new C1564d(c6432eM14316b3, this.f25957s, this.f25950H, true, coroutineContext, (Continuation) null), this);
                            if (objM2355M2 != enumC9174a) {
                                objM2355M2 = Unit.f28134a;
                            }
                            if (objM2355M2 != enumC9174a) {
                                this.f25955e = 7;
                                objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                if (objM2355M3 != enumC9174a) {
                                    return objM2355M3;
                                }
                            }
                        } else {
                            if (c7999w.equals(C7999w.f33919c)) {
                                AbstractC11355va.m20601a(interfaceC5793k1);
                                return c6434g;
                            }
                            this.f25955e = 5;
                            if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                                this.f25955e = 7;
                                objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                                if (objM2355M3 != enumC9174a) {
                                    return objM2355M3;
                                }
                            }
                        }
                    }
                } else {
                    c6432e = c6432e;
                    this.f25955e = 6;
                    if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                        this.f25955e = 7;
                        objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                        if (objM2355M3 != enumC9174a) {
                            return objM2355M3;
                        }
                    }
                }
                return enumC9174a;
            case 3:
                AbstractC11267qe.m20542b(obj);
                objM2355M = obj;
                c6434g = (C6434g) objM2355M;
                c7999w = c6434g.f28211a;
                if (c7999w.equals(C7999w.f33917X)) {
                    C6431d c6431d4 = new C6431d();
                    C7997u c7997u4 = c6432e.f28193b;
                    AbstractC6405j.m14278f(c7997u4, "<set-?>");
                    c6431d4.f28187b = c7997u4;
                    c6431d4.f28189d = c6432e.f28195d;
                    C3540a c3540a4 = AbstractC6435h.f28218a;
                    C3548i c3548i4 = c6431d4.f28191f;
                    c6431d4.m14317c((C5470a) c3548i4.m10777e(c3540a4));
                    AbstractC11690d0.m20973e(c6431d4.f28186a, c6432e.f28192a);
                    C7991o c7991o4 = c6432e.f28194c;
                    C7990n c7990n4 = c6431d4.f28188c;
                    c7990n4.m2698H0(c7991o4);
                    AbstractC10225p5.m19488a(c3548i4, c6432e.f28197f);
                    List list4 = AbstractC7994r.f33901a;
                    ((Map) c7990n4.f4851b).remove("Expect");
                    C6432e c6432eM14316b4 = c6431d4.m14316b();
                    this.f25955e = 4;
                    objM2355M2 = AbstractC0878d0.m2355M(coroutineContext, new C1564d(c6432eM14316b4, this.f25957s, this.f25950H, true, coroutineContext, (Continuation) null), this);
                    if (objM2355M2 != enumC9174a) {
                        objM2355M2 = Unit.f28134a;
                    }
                    if (objM2355M2 != enumC9174a) {
                        this.f25955e = 7;
                        objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                        if (objM2355M3 != enumC9174a) {
                            return objM2355M3;
                        }
                    }
                } else {
                    if (c7999w.equals(C7999w.f33919c)) {
                        AbstractC11355va.m20601a(interfaceC5793k1);
                        return c6434g;
                    }
                    this.f25955e = 5;
                    if (AbstractC11206na.m20499c(c6432e, interfaceC5793k1, coroutineContext, true, this) != enumC9174a) {
                        this.f25955e = 7;
                        objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                        if (objM2355M3 != enumC9174a) {
                            return objM2355M3;
                        }
                    }
                }
                return enumC9174a;
            case 4:
            case 5:
            case 6:
                AbstractC11267qe.m20542b(obj);
                c6432e = c6432e;
                this.f25955e = 7;
                objM2355M3 = AbstractC0878d0.m2355M(coroutineContext, new C0741k(interfaceC5753h0, interfaceC5793k0, coroutineContext, c4882b, c6432e, (Continuation) null), this);
                if (objM2355M3 != enumC9174a) {
                    return enumC9174a;
                }
                return objM2355M3;
            case 7:
                AbstractC11267qe.m20542b(obj);
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
