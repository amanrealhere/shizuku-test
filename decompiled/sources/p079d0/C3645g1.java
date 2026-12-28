package p079d0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p20.C8114d;
import p450t0.C9618a0;
import p450t0.C9641g1;
import p450t0.C9675s;
import p450t0.InterfaceC9666p;
import p522w9.AbstractC11346v1;
import p600z.C12954u;
import p600z.C12957x;

/* JADX INFO: renamed from: d0.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3645g1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19648b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19649c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19650d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19651e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3645g1(Object obj, int i11, Object obj2, int i12) {
        super(1);
        this.f19648b = i12;
        this.f19650d = obj;
        this.f19649c = i11;
        this.f19651e = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11;
        int i12;
        int i13;
        switch (this.f19648b) {
            case 0:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                C3648h1 c3648h1 = (C3648h1) this.f19650d;
                int i14 = -AbstractC11346v1.m20596c(c3648h1.f19657Z.f19629a.m18965d(), 0, this.f19649c);
                boolean z9 = c3648h1.f19656V1;
                int i15 = z9 ? 0 : i14;
                if (!z9) {
                    i14 = 0;
                }
                AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) this.f19651e;
                abstractC0053r0.f102a = true;
                AbstractC0053r0.m130g(abstractC0053r0, abstractC0055s0, i15, i14);
                abstractC0053r0.f102a = false;
                break;
            default:
                InterfaceC9666p interfaceC9666p = (InterfaceC9666p) obj;
                C12954u c12954u = (C12954u) this.f19651e;
                C9641g1 c9641g1 = (C9641g1) this.f19650d;
                int i16 = c9641g1.f39800e;
                int i17 = this.f19649c;
                if (i16 == i17 && AbstractC6405j.m14274b(c12954u, c9641g1.f39801f) && (interfaceC9666p instanceof C9675s)) {
                    long[] jArr = c12954u.f47907a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i18 = 0;
                        while (true) {
                            long j11 = jArr[i18];
                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i19 = 8;
                                int i21 = 8 - ((~(i18 - length)) >>> 31);
                                int i22 = 0;
                                while (i22 < i21) {
                                    if ((255 & j11) < 128) {
                                        int i23 = (i18 << 3) + i22;
                                        Object obj2 = c12954u.f47908b[i23];
                                        boolean z11 = c12954u.f47909c[i23] != i17;
                                        if (z11) {
                                            C9675s c9675s = (C9675s) interfaceC9666p;
                                            i13 = i19;
                                            C8114d c8114d = c9675s.f39995s;
                                            c8114d.m17202s(obj2, c9641g1);
                                            i12 = i17;
                                            if (obj2 instanceof C9618a0) {
                                                C9618a0 c9618a0 = (C9618a0) obj2;
                                                if (!((C12957x) c8114d.f34309b).m22487b(c9618a0)) {
                                                    c9675s.f39980M.m17203t(c9618a0);
                                                }
                                                C12957x c12957x = c9641g1.f39802g;
                                                if (c12957x != null) {
                                                    c12957x.m22492g(obj2);
                                                }
                                            }
                                        } else {
                                            i12 = i17;
                                            i13 = i19;
                                        }
                                        if (z11) {
                                            c12954u.m22478e(i23);
                                        }
                                    } else {
                                        i12 = i17;
                                        i13 = i19;
                                    }
                                    j11 >>= i13;
                                    i22++;
                                    i19 = i13;
                                    i17 = i12;
                                }
                                i11 = i17;
                                if (i21 == i19) {
                                }
                            } else {
                                i11 = i17;
                            }
                            if (i18 != length) {
                                i18++;
                                i17 = i11;
                            }
                        }
                    }
                }
                break;
        }
        return Unit.f28134a;
    }
}
