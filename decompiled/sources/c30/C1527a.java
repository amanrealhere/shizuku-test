package c30;

import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: c30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1527a implements InterfaceC5238g {

    /* JADX INFO: renamed from: d */
    public static final C1527a f6223d = new C1527a("hqc-128", 17669, 2241, 2321);

    /* JADX INFO: renamed from: e */
    public static final C1527a f6224e = new C1527a("hqc-192", 35851, 4514, 4602);

    /* JADX INFO: renamed from: f */
    public static final C1527a f6225f = new C1527a("hqc-256", 57637, 7237, 7333);

    /* JADX INFO: renamed from: a */
    public final String f6226a;

    /* JADX INFO: renamed from: b */
    public final int f6227b;

    /* JADX INFO: renamed from: c */
    public final int f6228c;

    public C1527a(String str, int i11, int i12, int i13) {
        this.f6226a = str;
        this.f6227b = i12;
        this.f6228c = i13;
        int i14 = SpenWritingView.CAPTURE_BACKGROUND / i11;
    }
}
