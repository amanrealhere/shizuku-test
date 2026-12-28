package p025b2;

import java.util.HashSet;
import p003a2.C0069z0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.C1416c;
import p042c2.C1433h0;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: b2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0984d {

    /* JADX INFO: renamed from: a */
    public final C3790r f4117a;

    /* JADX INFO: renamed from: b */
    public final C10629d f4118b = new C10629d(new C1416c[16]);

    /* JADX INFO: renamed from: c */
    public final C10629d f4119c = new C10629d(new C0988h[16]);

    /* JADX INFO: renamed from: d */
    public final C10629d f4120d = new C10629d(new C1433h0[16]);

    /* JADX INFO: renamed from: e */
    public final C10629d f4121e = new C10629d(new C0988h[16]);

    /* JADX INFO: renamed from: f */
    public boolean f4122f;

    public C0984d(C3790r c3790r) {
        this.f4117a = c3790r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: b */
    public static void m2535b(AbstractC4518k abstractC4518k, C0988h c0988h, HashSet hashSet) {
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22174a;
        if (!abstractC4518k2.f22173Y) {
            AbstractC12687ve.m22203b("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
        AbstractC4518k abstractC4518k3 = abstractC4518k2.f22179f;
        if (abstractC4518k3 == null) {
            AbstractC1426f.m3117b(c10629d, abstractC4518k2);
        } else {
            c10629d.m19930b(abstractC4518k3);
        }
        while (c10629d.m19940m()) {
            AbstractC4518k abstractC4518k4 = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
            if ((abstractC4518k4.f22177d & 32) != 0) {
                AbstractC4518k abstractC4518k5 = abstractC4518k4;
                while (true) {
                    if (abstractC4518k5 != null) {
                        if ((abstractC4518k5.f22176c & 32) != 0) {
                            ?? c10629d2 = 0;
                            ?? M3121f = abstractC4518k5;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC0985e) {
                                    InterfaceC0985e interfaceC0985e = (InterfaceC0985e) M3121f;
                                    if (interfaceC0985e instanceof C1416c) {
                                        C1416c c1416c = (C1416c) interfaceC0985e;
                                        if ((c1416c.f5698Z instanceof InterfaceC0983c) && c1416c.f5699h2.contains(c0988h)) {
                                            hashSet.add(interfaceC0985e);
                                        }
                                    }
                                    if (interfaceC0985e.mo2537H().mo2532a(c0988h)) {
                                        break;
                                    }
                                } else if ((M3121f.f22176c & 32) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k6 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i11 = 0;
                                    M3121f = M3121f;
                                    c10629d2 = c10629d2;
                                    while (abstractC4518k6 != null) {
                                        if ((abstractC4518k6.f22176c & 32) != 0) {
                                            i11++;
                                            c10629d2 = c10629d2;
                                            if (i11 == 1) {
                                                M3121f = abstractC4518k6;
                                            } else {
                                                if (c10629d2 == 0) {
                                                    c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (M3121f != 0) {
                                                    c10629d2.m19930b(M3121f);
                                                    M3121f = 0;
                                                }
                                                c10629d2.m19930b(abstractC4518k6);
                                            }
                                        }
                                        abstractC4518k6 = abstractC4518k6.f22179f;
                                        M3121f = M3121f;
                                        c10629d2 = c10629d2;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M3121f = AbstractC1426f.m3121f(c10629d2);
                            }
                        }
                        abstractC4518k5 = abstractC4518k5.f22179f;
                    }
                }
            }
            AbstractC1426f.m3117b(c10629d, abstractC4518k4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2536a() {
        if (this.f4122f) {
            return;
        }
        this.f4122f = true;
        C0069z0 c0069z0 = new C0069z0(2, this);
        C10629d c10629d = this.f4117a.f20206g3;
        if (c10629d.m19936i(c0069z0)) {
            return;
        }
        c10629d.m19930b(c0069z0);
    }
}
