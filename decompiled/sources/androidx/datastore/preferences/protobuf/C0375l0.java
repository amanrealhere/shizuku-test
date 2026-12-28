package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0375l0 {

    /* JADX INFO: renamed from: b */
    public static final C0407w f1687b = new C0407w(1);

    /* JADX INFO: renamed from: a */
    public final Object f1688a;

    public C0375l0(C0377m c0377m) {
        AbstractC0348c0.m902a(c0377m, "output");
        this.f1688a = c0377m;
        c0377m.f1691a = this;
    }

    /* JADX INFO: renamed from: a */
    public void m1112a(int i11, C0356f c0356f) {
        ((C0377m) this.f1688a).m1139r(i11, c0356f);
    }

    /* JADX INFO: renamed from: b */
    public void m1113b(int i11, Object obj, InterfaceC0352d1 interfaceC0352d1) {
        C0377m c0377m = (C0377m) this.f1688a;
        c0377m.m1123C(i11, 3);
        interfaceC0352d1.mo909e((AbstractC0340a) obj, c0377m.f1691a);
        c0377m.m1123C(i11, 4);
    }

    public C0375l0() {
        InterfaceC0393r0 interfaceC0393r0;
        C0342a1 c0342a1 = C0342a1.f1611c;
        try {
            interfaceC0393r0 = (InterfaceC0393r0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC0393r0 = f1687b;
        }
        InterfaceC0393r0[] interfaceC0393r0Arr = {C0407w.f1748b, interfaceC0393r0};
        C0372k0 c0372k0 = new C0372k0();
        c0372k0.f1679a = interfaceC0393r0Arr;
        Charset charset = AbstractC0348c0.f1620a;
        this.f1688a = c0372k0;
    }
}
