package n30;

import androidx.fragment.app.C0454i2;
import h00.InterfaceC5238g;
import l00.C6479c0;
import l00.C6483e0;
import l00.C6485f0;
import l00.C6489h0;
import o00.C7716a;

/* JADX INFO: renamed from: n30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7467a implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final C0454i2 f31265a;

    /* JADX INFO: renamed from: b */
    public static final C7467a f31255b = new C7467a(2, false, false);

    /* JADX INFO: renamed from: c */
    public static final C7467a f31256c = new C7467a(3, false, false);

    /* JADX INFO: renamed from: d */
    public static final C7467a f31257d = new C7467a(4, false, false);

    /* JADX INFO: renamed from: e */
    public static final C7467a f31258e = new C7467a(2, false, false);

    /* JADX INFO: renamed from: f */
    public static final C7467a f31259f = new C7467a(3, false, false);

    /* JADX INFO: renamed from: s */
    public static final C7467a f31264s = new C7467a(4, false, false);

    /* JADX INFO: renamed from: H */
    public static final C7467a f31247H = new C7467a(2, false, false);

    /* JADX INFO: renamed from: L */
    public static final C7467a f31248L = new C7467a(3, false, false);

    /* JADX INFO: renamed from: M */
    public static final C7467a f31249M = new C7467a(4, false, false);

    /* JADX INFO: renamed from: Q */
    public static final C7467a f31250Q = new C7467a(2, true, false);

    /* JADX INFO: renamed from: X */
    public static final C7467a f31252X = new C7467a(3, true, false);

    /* JADX INFO: renamed from: Y */
    public static final C7467a f31253Y = new C7467a(4, true, false);

    /* JADX INFO: renamed from: Z */
    public static final C7467a f31254Z = new C7467a(2, false, true);

    /* JADX INFO: renamed from: V1 */
    public static final C7467a f31251V1 = new C7467a(3, false, true);

    /* JADX INFO: renamed from: h2 */
    public static final C7467a f31260h2 = new C7467a(4, false, true);

    /* JADX INFO: renamed from: i2 */
    public static final C7467a f31261i2 = new C7467a(2, true, true);

    /* JADX INFO: renamed from: j2 */
    public static final C7467a f31262j2 = new C7467a(3, true, true);

    /* JADX INFO: renamed from: k2 */
    public static final C7467a f31263k2 = new C7467a(4, true, true);

    public C7467a(int i11, boolean z9, boolean z11) {
        C0454i2 c0454i2 = new C0454i2();
        if (z9) {
            new C6479c0();
            new C6485f0();
            C7716a.m16260e();
        } else {
            new C6489h0(128);
            new C6483e0(256);
            new C6483e0(512);
        }
        c0454i2.f1920a = z11 ? 12 : 13;
        int i12 = ((c0454i2.f1920a * 256) / 8) * i11;
        int i13 = (i11 * 320) + 32;
        c0454i2.f1921b = i13;
        c0454i2.f1922c = i12 + i13 + 64;
        this.f31265a = c0454i2;
    }
}
