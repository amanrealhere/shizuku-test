package p040c0;

import android.view.KeyEvent;
import io.ktor.client.engine.cio.C5715c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.channels.Channel;
import p003a2.AbstractC0051q0;
import p003a2.AbstractC0053r0;
import p008a7.C0138j0;
import p012ab.C0204p;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1442k0;
import p042c2.AbstractC1450n;
import p042c2.AbstractC1475v0;
import p042c2.C1433h0;
import p042c2.C1460q0;
import p042c2.C1466s0;
import p042c2.C1472u0;
import p042c2.C1476v1;
import p042c2.C1488z1;
import p042c2.InterfaceC1485y1;
import p079d0.C3632c0;
import p081d2.C3739e0;
import p081d2.C3790r;
import p081d2.C3796s1;
import p081d2.C3804u1;
import p111e4.C4179e;
import p135f1.AbstractC4518k;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5616m;
import p230j1.C5978b;
import p230j1.C5979c;
import p255k1.C6274u;
import p450t0.C9675s;
import p471u6.C10037b;
import p492v0.C10629d;
import p494v2.C10646g;
import p497v6.InterfaceC10686a;
import p600z.C12958y;

/* JADX INFO: renamed from: c0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1275f extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5291b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5292c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1275f(int i11, Object obj, Object obj2) {
        super(0);
        this.f5291b = i11;
        this.f5292c = obj;
        this.f5293d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005f A[LOOP:0: B:9:0x002a->B:19:0x005f, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r0v27, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v17, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC0053r0 placementScope;
        C5616m c5616m;
        C1433h0 c1433h0;
        switch (this.f5291b) {
            case 0:
                ((Channel) this.f5292c).mo11473c(this.f5293d);
                return Unit.f28134a;
            case 1:
                C0138j0 c0138j0 = ((C1433h0) this.f5292c).f5763p2;
                C6415t c6415t = (C6415t) this.f5293d;
                if ((((AbstractC4518k) c0138j0.f389f).f22177d & 8) != 0) {
                    for (AbstractC4518k abstractC4518k = (C1488z1) c0138j0.f388e; abstractC4518k != null; abstractC4518k = abstractC4518k.f22178e) {
                        if ((abstractC4518k.f22176c & 8) != 0) {
                            ?? M3121f = abstractC4518k;
                            ?? c10629d = 0;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC1485y1) {
                                    InterfaceC1485y1 interfaceC1485y1 = (InterfaceC1485y1) M3121f;
                                    if (interfaceC1485y1.mo3321w()) {
                                        C5612i c5612i = new C5612i();
                                        c6415t.f28155a = c5612i;
                                        c5612i.f25617c = true;
                                    }
                                    if (interfaceC1485y1.mo3320b0()) {
                                        ((C5612i) c6415t.f28155a).f25616b = true;
                                    }
                                    interfaceC1485y1.mo3084O((C5612i) c6415t.f28155a);
                                } else if ((M3121f.f22176c & 8) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i11 = 0;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                    while (abstractC4518k2 != null) {
                                        if ((abstractC4518k2.f22176c & 8) != 0) {
                                            i11++;
                                            c10629d = c10629d;
                                            if (i11 == 1) {
                                                M3121f = abstractC4518k2;
                                            } else {
                                                if (c10629d == 0) {
                                                    c10629d = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (M3121f != 0) {
                                                    c10629d.m19930b(M3121f);
                                                    M3121f = 0;
                                                }
                                                c10629d.m19930b(abstractC4518k2);
                                            }
                                        }
                                        abstractC4518k2 = abstractC4518k2.f22179f;
                                        M3121f = M3121f;
                                        c10629d = c10629d;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M3121f = AbstractC1426f.m3121f(c10629d);
                            }
                        }
                    }
                }
                return Unit.f28134a;
            case 2:
                C1466s0 c1466s0 = (C1466s0) this.f5292c;
                AbstractC1440j1 abstractC1440j1 = c1466s0.m3295a().f5814Z;
                if (abstractC1440j1 == null || (placementScope = abstractC1440j1.f5950L) == null) {
                    placementScope = ((C3790r) AbstractC1442k0.m3248a(c1466s0.f5909a)).getPlacementScope();
                }
                C1460q0 c1460q0 = (C1460q0) this.f5293d;
                Function1 function1 = c1460q0.f5893s2;
                if (function1 == null) {
                    AbstractC1440j1 abstractC1440j1M3295a = c1466s0.m3295a();
                    long j11 = c1460q0.f5894t2;
                    float f11 = c1460q0.f5895u2;
                    placementScope.getClass();
                    AbstractC0053r0.m126a(placementScope, abstractC1440j1M3295a);
                    abstractC1440j1M3295a.mo108a0(C10646g.m19973c(j11, abstractC1440j1M3295a.f108e), f11, null);
                } else {
                    AbstractC1440j1 abstractC1440j1M3295a2 = c1466s0.m3295a();
                    long j12 = c1460q0.f5894t2;
                    float f12 = c1460q0.f5895u2;
                    placementScope.getClass();
                    AbstractC0053r0.m126a(placementScope, abstractC1440j1M3295a2);
                    abstractC1440j1M3295a2.mo108a0(C10646g.m19973c(j12, abstractC1440j1M3295a2.f108e), f12, function1);
                }
                return Unit.f28134a;
            case 3:
                Function1 function1Mo103c = ((C1476v1) this.f5292c).f5955a.mo103c();
                if (function1Mo103c != null) {
                    function1Mo103c.invoke(new C1472u0((AbstractC1475v0) this.f5293d));
                }
                return Unit.f28134a;
            case 4:
                ((C6415t) this.f5292c).f28155a = AbstractC1426f.m3124i((C3632c0) this.f5293d, AbstractC0051q0.f101a);
                return Unit.f28134a;
            case 5:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.f5293d));
            case 6:
                C3739e0 c3739e0 = (C3739e0) this.f5293d;
                C3796s1 c3796s1 = (C3796s1) this.f5292c;
                C5610g c5610g = c3796s1.f20258e;
                C5610g c5610g2 = c3796s1.f20259f;
                Float f13 = c3796s1.f20256c;
                Float f14 = c3796s1.f20257d;
                float fFloatValue = (c5610g == null || f13 == null) ? 0.0f : ((Number) c5610g.f25587a.invoke()).floatValue() - f13.floatValue();
                float fFloatValue2 = (c5610g2 == null || f14 == null) ? 0.0f : ((Number) c5610g2.f25587a.invoke()).floatValue() - f14.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iM11071u = c3739e0.m11071u(c3796s1.f20254a);
                    C3804u1 c3804u1 = (C3804u1) c3739e0.m11066k().m22453d(c3739e0.f19987k);
                    if (c3804u1 != null) {
                        try {
                            C4179e c4179e = c3739e0.f19988l;
                            if (c4179e != null) {
                                c4179e.f21294a.setBoundsInScreen(c3739e0.m11057b(c3804u1));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    c3739e0.f19977a.invalidate();
                    C3804u1 c3804u2 = (C3804u1) c3739e0.m11066k().m22453d(iM11071u);
                    if (c3804u2 != null && (c5616m = c3804u2.f20287a) != null && (c1433h0 = c5616m.f25624c) != null) {
                        if (c5610g != null) {
                            c3739e0.f19990n.m22456g(iM11071u, c5610g);
                        }
                        if (c5610g2 != null) {
                            c3739e0.f19991o.m22456g(iM11071u, c5610g2);
                        }
                        c3739e0.m11070q(c1433h0);
                    }
                }
                if (c5610g != null) {
                    c3796s1.f20256c = (Float) c5610g.f25587a.invoke();
                }
                if (c5610g2 != null) {
                    c3796s1.f20257d = (Float) c5610g2.f25587a.invoke();
                }
                return Unit.f28134a;
            case 7:
                ((C5715c) this.f5292c).f25908s.remove((String) this.f5293d);
                return Unit.f28134a;
            case 8:
                ((C5978b) this.f5292c).f26820h2.invoke((C5979c) this.f5293d);
                return Unit.f28134a;
            case 9:
                ((C6415t) this.f5292c).f28155a = ((C6274u) this.f5293d).m14122v0();
                return Unit.f28134a;
            case 10:
                C12958y c12958y = (C12958y) this.f5292c;
                C9675s c9675s = (C9675s) this.f5293d;
                Object[] objArr = c12958y.f47928b;
                long[] jArr = c12958y.f47927a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j13 = jArr[i12];
                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j13) < 128) {
                                    c9675s.m18962w(objArr[(i12 << 3) + i14]);
                                }
                                j13 >>= 8;
                            }
                            if (i13 == 8) {
                                if (i12 != length) {
                                    i12++;
                                }
                            }
                        } else if (i12 != length) {
                            i12++;
                        }
                    }
                }
                return Unit.f28134a;
            default:
                ((InterfaceC10686a) ((C10037b) this.f5292c).f41070c).mo20021b((C0204p) this.f5293d);
                return Unit.f28134a;
        }
    }
}
