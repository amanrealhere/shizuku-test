package p025b2;

import p008a7.C0138j0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.C1488z1;
import p042c2.InterfaceC1447m;
import p135f1.AbstractC4518k;
import p474u9.AbstractC10198n;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: b2.e */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0985e extends InterfaceC0987g, InterfaceC1447m {
    /* JADX INFO: renamed from: H */
    default AbstractC10198n mo2537H() {
        return C0982b.f4116a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [b2.e, c2.m] */
    /* JADX WARN: Type inference failed for: r8v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // p025b2.InterfaceC0987g
    /* JADX INFO: renamed from: d */
    default Object mo2538d(C0988h c0988h) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k = ((AbstractC4518k) this).f22174a;
        boolean z9 = abstractC4518k.f22173Y;
        if (!z9) {
            AbstractC12687ve.m22202a("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z9) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(this);
        while (c1433h0M3137v != null) {
            if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & 32) != 0) {
                while (abstractC4518k2 != null) {
                    if ((abstractC4518k2.f22176c & 32) != 0) {
                        ?? M3121f = abstractC4518k2;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC0985e) {
                                InterfaceC0985e interfaceC0985e = (InterfaceC0985e) M3121f;
                                if (interfaceC0985e.mo2537H().mo2532a(c0988h)) {
                                    return interfaceC0985e.mo2537H().mo2533b(c0988h);
                                }
                            } else if ((M3121f.f22176c & 32) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k3 = ((AbstractC1450n) M3121f).f5839V1;
                                int i11 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k3 != null) {
                                    if ((abstractC4518k3.f22176c & 32) != 0) {
                                        i11++;
                                        c10629d = c10629d;
                                        if (i11 == 1) {
                                            M3121f = abstractC4518k3;
                                        } else {
                                            if (c10629d == 0) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d.m19930b(abstractC4518k3);
                                        }
                                    }
                                    abstractC4518k3 = abstractC4518k3.f22179f;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                }
                                if (i11 == 1) {
                                }
                            }
                            M3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k2 = abstractC4518k2.f22178e;
                }
            }
            c1433h0M3137v = c1433h0M3137v.m3184t();
            abstractC4518k2 = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
        }
        return c0988h.f4123a.invoke();
    }
}
