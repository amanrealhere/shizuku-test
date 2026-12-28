package p040c0;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p081d2.C3768l1;
import p135f1.C4508a;
import p135f1.InterfaceC4521n;
import p450t0.C9629d;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c0.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1273e {

    /* JADX INFO: renamed from: a */
    public static final C1293o f5283a = new C1293o(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b */
    public static final C1295p f5284b = new C1295p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c */
    public static final C1297q f5285c = new C1297q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d */
    public static final C1299r f5286d = new C1299r(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e */
    public static final C1293o f5287e = new C1293o(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f */
    public static final C1295p f5288f = new C1295p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g */
    public static final C1297q f5289g = new C1297q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h */
    public static final C1299r f5290h = new C1299r(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: a */
    public static C1271d m3003a(float f11) {
        return new C1271d(Float.valueOf(f11), AbstractC1306u0.f5397a, Float.valueOf(0.01f), 8);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public static final Object m3004b(C1291n c1291n, InterfaceC1281i interfaceC1281i, long j11, Function1 function1, Continuation continuation) {
        C1288l0 c1288l0;
        C6415t c6415t;
        C1291n c1291n2;
        C1291n c1291n3;
        C6415t c6415t2;
        Function1 function2;
        C1287l c1287l;
        C1287l c1287l2;
        C1294o0 c1294o0;
        InterfaceC1281i interfaceC1281i2 = interfaceC1281i;
        if (continuation instanceof C1288l0) {
            c1288l0 = (C1288l0) continuation;
            int i11 = c1288l0.f5326M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1288l0.f5326M = i11 - Integer.MIN_VALUE;
            } else {
                c1288l0 = new C1288l0(continuation);
            }
        } else {
            c1288l0 = new C1288l0(continuation);
        }
        C1288l0 c1288l1 = c1288l0;
        Object obj = c1288l1.f5325L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c1288l1.f5326M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            Object objMo3020l = interfaceC1281i2.mo3020l(0L);
            AbstractC1301s abstractC1301sMo3018j = interfaceC1281i2.mo3018j(0L);
            c6415t = new C6415t();
            if (j11 == Long.MIN_VALUE) {
                try {
                    c1291n2 = c1291n;
                    try {
                        C1292n0 c1292n0 = new C1292n0(c6415t, objMo3020l, interfaceC1281i2, abstractC1301sMo3018j, c1291n2, m3009g(c1288l1.getContext()), function1);
                        c6415t2 = c6415t;
                        try {
                            c1288l1.f5327e = c1291n2;
                            c1288l1.f5328f = interfaceC1281i2;
                            c1288l1.f5329s = function1;
                            c1288l1.f5324H = c6415t2;
                            c1288l1.f5326M = 1;
                            if (m3006d(interfaceC1281i2, c1292n0, c1288l1) != enumC9174a) {
                                c1291n3 = c1291n2;
                                function2 = function1;
                                c6415t = c6415t2;
                            }
                            return enumC9174a;
                        } catch (CancellationException e2) {
                            e = e2;
                            c1291n3 = c1291n2;
                            c6415t = c6415t2;
                            c1287l = (C1287l) c6415t.f28155a;
                            if (c1287l != null) {
                                c1287l.f5323i.setValue(Boolean.FALSE);
                            }
                            c1287l2 = (C1287l) c6415t.f28155a;
                            if (c1287l2 != null) {
                                c1291n3.f5337f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c1291n3 = c1291n2;
                        c1287l = (C1287l) c6415t.f28155a;
                        if (c1287l != null) {
                            c1287l.f5323i.setValue(Boolean.FALSE);
                        }
                        c1287l2 = (C1287l) c6415t.f28155a;
                        if (c1287l2 != null) {
                            c1291n3.f5337f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    c1291n2 = c1291n;
                }
            } else {
                c6415t2 = c6415t;
                try {
                    C1287l c1287l3 = new C1287l(objMo3020l, interfaceC1281i2.mo3017i(), abstractC1301sMo3018j, j11, interfaceC1281i2.mo3021m(), j11, new C1290m0(c1291n, 1));
                    m3008f(c1287l3, j11, m3009g(c1288l1.getContext()), interfaceC1281i2, c1291n, function1);
                    c6415t2.f28155a = c1287l3;
                    c1291n3 = c1291n;
                    interfaceC1281i2 = interfaceC1281i;
                    function2 = function1;
                    c6415t = c6415t2;
                } catch (CancellationException e13) {
                    e = e13;
                    c1291n3 = c1291n;
                    c6415t = c6415t2;
                    c1287l = (C1287l) c6415t.f28155a;
                    if (c1287l != null) {
                        c1287l.f5323i.setValue(Boolean.FALSE);
                    }
                    c1287l2 = (C1287l) c6415t.f28155a;
                    if (c1287l2 != null && c1287l2.f5321g == c1291n3.f5335d) {
                        c1291n3.f5337f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i12 != 1 && i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6415t = c1288l1.f5324H;
            function2 = c1288l1.f5329s;
            interfaceC1281i2 = c1288l1.f5328f;
            c1291n3 = c1288l1.f5327e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (CancellationException e14) {
                e = e14;
                c1287l = (C1287l) c6415t.f28155a;
                if (c1287l != null) {
                    c1287l.f5323i.setValue(Boolean.FALSE);
                }
                c1287l2 = (C1287l) c6415t.f28155a;
                if (c1287l2 != null) {
                    c1291n3.f5337f = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = c6415t.f28155a;
            AbstractC6405j.m14275c(obj2);
            if (!((Boolean) ((C1287l) obj2).f5323i.getValue()).booleanValue()) {
                return Unit.f28134a;
            }
            C6415t c6415t3 = c6415t;
            Function1 function3 = function2;
            InterfaceC1281i interfaceC1281i3 = interfaceC1281i2;
            C1291n c1291n4 = c1291n3;
            try {
                c1294o0 = new C1294o0(c6415t3, m3009g(c1288l1.getContext()), interfaceC1281i3, c1291n4, function3);
                c6415t = c6415t3;
                interfaceC1281i2 = interfaceC1281i3;
                c1291n3 = c1291n4;
                function2 = function3;
                c1288l1.f5327e = c1291n3;
                c1288l1.f5328f = interfaceC1281i2;
                c1288l1.f5329s = function2;
                c1288l1.f5324H = c6415t;
                c1288l1.f5326M = 2;
            } catch (CancellationException e15) {
                e = e15;
                c6415t = c6415t3;
                c1291n3 = c1291n4;
                c1287l = (C1287l) c6415t.f28155a;
                if (c1287l != null) {
                    c1287l.f5323i.setValue(Boolean.FALSE);
                }
                c1287l2 = (C1287l) c6415t.f28155a;
                if (c1287l2 != null) {
                    c1291n3.f5337f = false;
                }
                throw e;
            }
        } while (m3006d(interfaceC1281i2, c1294o0, c1288l1) != enumC9174a);
        return enumC9174a;
    }

    /* JADX INFO: renamed from: c */
    public static Object m3005c(C1291n c1291n, Float f11, C1286k0 c1286k0, AbstractC9534h abstractC9534h) {
        Object objM3004b = m3004b(c1291n, new C1300r0(c1286k0, c1291n.f5332a, c1291n.f5333b.getValue(), f11, c1291n.f5334c), c1291n.f5335d, C1296p0.f5361c, abstractC9534h);
        return objM3004b == EnumC9174a.COROUTINE_SUSPENDED ? objM3004b : Unit.f28134a;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m3006d(InterfaceC1281i interfaceC1281i, Function1 function1, C1288l0 c1288l0) {
        if (!interfaceC1281i.mo3015g()) {
            return C9629d.m18743A(c1288l0.getContext()).mo11162W(new C1298q0(0, function1), c1288l0);
        }
        if (c1288l0.getContext().mo2090U(C3768l1.f20105a) == null) {
            return C9629d.m18743A(c1288l0.getContext()).mo11162W(function1, c1288l0);
        }
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC1301s m3007e(AbstractC1301s abstractC1301s) {
        AbstractC1301s abstractC1301sMo3025c = abstractC1301s.mo3025c();
        int iMo3024b = abstractC1301sMo3025c.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            abstractC1301sMo3025c.mo3027e(abstractC1301s.mo3023a(i11), i11);
        }
        return abstractC1301sMo3025c;
    }

    /* JADX INFO: renamed from: f */
    public static final void m3008f(C1287l c1287l, long j11, float f11, InterfaceC1281i interfaceC1281i, C1291n c1291n, Function1 function1) {
        long jMo3016h = f11 == 0.0f ? interfaceC1281i.mo3016h() : (long) ((j11 - c1287l.f5317c) / f11);
        c1287l.f5321g = j11;
        c1287l.f5319e.setValue(interfaceC1281i.mo3020l(jMo3016h));
        c1287l.f5320f = interfaceC1281i.mo3018j(jMo3016h);
        if (interfaceC1281i.m3019k(jMo3016h)) {
            c1287l.f5322h = c1287l.f5321g;
            c1287l.f5323i.setValue(Boolean.FALSE);
        }
        m3012j(c1287l, c1291n);
        function1.invoke(c1287l);
    }

    /* JADX INFO: renamed from: g */
    public static final float m3009g(CoroutineContext coroutineContext) {
        InterfaceC4521n interfaceC4521n = (InterfaceC4521n) coroutineContext.mo2090U(C4508a.f22147V1);
        float fMo11107y = interfaceC4521n != null ? interfaceC4521n.mo11107y() : 1.0f;
        if (fMo11107y >= 0.0f) {
            return fMo11107y;
        }
        throw new IllegalStateException("negative scale factor");
    }

    /* JADX INFO: renamed from: h */
    public static C1286k0 m3010h(int i11, Object obj) {
        float f11 = (i11 & 2) != 0 ? 1500.0f : 400.0f;
        if ((i11 & 4) != 0) {
            obj = null;
        }
        return new C1286k0(obj, f11);
    }

    /* JADX INFO: renamed from: i */
    public static C1302s0 m3011i(int i11, InterfaceC1313y interfaceC1313y, int i12) {
        if ((i12 & 1) != 0) {
            i11 = 300;
        }
        if ((i12 & 4) != 0) {
            interfaceC1313y = AbstractC1315z.f5424a;
        }
        return new C1302s0(i11, interfaceC1313y);
    }

    /* JADX INFO: renamed from: j */
    public static final void m3012j(C1287l c1287l, C1291n c1291n) {
        c1291n.f5333b.setValue(c1287l.f5319e.getValue());
        AbstractC1301s abstractC1301s = c1291n.f5334c;
        AbstractC1301s abstractC1301s2 = c1287l.f5320f;
        int iMo3024b = abstractC1301s.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            abstractC1301s.mo3027e(abstractC1301s2.mo3023a(i11), i11);
        }
        c1291n.f5336e = c1287l.f5322h;
        c1291n.f5335d = c1287l.f5321g;
        c1291n.f5337f = ((Boolean) c1287l.f5323i.getValue()).booleanValue();
    }
}
