package p003a2;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p008a7.C0138j0;
import p023b0.C0960d;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1442k0;
import p042c2.AbstractC1450n;
import p042c2.C1433h0;
import p042c2.EnumC1411a2;
import p042c2.InterfaceC1415b2;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p492v0.C10626a;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: a2.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0017c0 implements InterfaceC0018c1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0023e0 f46a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f47b;

    public C0017c0(C0023e0 c0023e0, Object obj) {
        this.f46a = c0023e0;
        this.f47b = obj;
    }

    @Override // p003a2.InterfaceC0018c1
    /* JADX INFO: renamed from: a */
    public final int mo65a() {
        C1433h0 c1433h0 = (C1433h0) this.f46a.f58M.get(this.f47b);
        if (c1433h0 != null) {
            return ((C10626a) c1433h0.m3179o()).f42449a.f42457c;
        }
        return 0;
    }

    @Override // p003a2.InterfaceC0018c1
    /* JADX INFO: renamed from: b */
    public final void mo66b(int i11, long j11) {
        C0023e0 c0023e0 = this.f46a;
        C1433h0 c1433h0 = (C1433h0) c0023e0.f58M.get(this.f47b);
        if (c1433h0 == null || !c1433h0.m3150E()) {
            return;
        }
        int i12 = ((C10626a) c1433h0.m3179o()).f42449a.f42457c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException("Index (" + i11 + ") is out of bound of [0, " + i12 + ')');
        }
        if (c1433h0.m3151F()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        C1433h0 c1433h1 = c0023e0.f64a;
        c1433h1.f5744Q = true;
        ((C3790r) AbstractC1442k0.m3248a(c1433h0)).m11137o((C1433h0) ((C10626a) c1433h0.m3179o()).get(i11), j11);
        c1433h1.f5744Q = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [b0.d] */
    /* JADX WARN: Type inference failed for: r6v10, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // p003a2.InterfaceC0018c1
    /* JADX INFO: renamed from: c */
    public final void mo67c(C0960d c0960d) {
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518k;
        C1433h0 c1433h0 = (C1433h0) this.f46a.f58M.get(this.f47b);
        if (c1433h0 == null || (c0138j0 = c1433h0.f5763p2) == null || (abstractC4518k = (AbstractC4518k) c0138j0.f389f) == null) {
            return;
        }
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
            if ((abstractC4518k4.f22177d & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                AbstractC4518k abstractC4518k5 = abstractC4518k4;
                while (true) {
                    if (abstractC4518k5 != null) {
                        if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
                            ?? c10629d2 = 0;
                            ?? M3121f = abstractC4518k5;
                            while (M3121f != 0) {
                                if (M3121f instanceof InterfaceC1415b2) {
                                    InterfaceC1415b2 interfaceC1415b2 = (InterfaceC1415b2) M3121f;
                                    EnumC1411a2 enumC1411a2 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(interfaceC1415b2.mo3081g()) ? (EnumC1411a2) c0960d.invoke(interfaceC1415b2) : EnumC1411a2.ContinueTraversal;
                                    if (enumC1411a2 != EnumC1411a2.CancelTraversal) {
                                        if (enumC1411a2 == EnumC1411a2.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 && (M3121f instanceof AbstractC1450n)) {
                                    AbstractC4518k abstractC4518k6 = ((AbstractC1450n) M3121f).f5839V1;
                                    int i11 = 0;
                                    M3121f = M3121f;
                                    c10629d2 = c10629d2;
                                    while (abstractC4518k6 != null) {
                                        if ((abstractC4518k6.f22176c & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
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

    @Override // p003a2.InterfaceC0018c1
    public final void dispose() throws NoSuchMethodException, ClassNotFoundException {
        C0023e0 c0023e0 = this.f46a;
        C1433h0 c1433h0 = c0023e0.f64a;
        c0023e0.m74e();
        C1433h0 c1433h1 = (C1433h0) c0023e0.f58M.remove(this.f47b);
        if (c1433h1 != null) {
            if (c0023e0.f60V1 <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            int iM19938k = ((C10626a) c1433h0.m3181q()).f42449a.m19938k(c1433h1);
            int i11 = ((C10626a) c1433h0.m3181q()).f42449a.f42457c;
            int i12 = c0023e0.f60V1;
            if (iM19938k < i11 - i12) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            c0023e0.f63Z++;
            c0023e0.f60V1 = i12 - 1;
            int i13 = (((C10626a) c1433h0.m3181q()).f42449a.f42457c - c0023e0.f60V1) - c0023e0.f63Z;
            c1433h0.f5744Q = true;
            c1433h0.m3154I(iM19938k, i13, 1);
            c1433h0.f5744Q = false;
            c0023e0.m73d(i13);
        }
    }
}
