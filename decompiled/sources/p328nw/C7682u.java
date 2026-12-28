package p328nw;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: renamed from: nw.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7682u {

    /* JADX INFO: renamed from: i */
    public static final C7682u f32144i = new C7682u(new C7682u(null, 2047), 2012);

    /* JADX INFO: renamed from: a */
    public final boolean f32145a;

    /* JADX INFO: renamed from: b */
    public final boolean f32146b;

    /* JADX INFO: renamed from: c */
    public final C7682u f32147c;

    /* JADX INFO: renamed from: d */
    public final boolean f32148d;

    /* JADX INFO: renamed from: e */
    public final C7682u f32149e;

    /* JADX INFO: renamed from: f */
    public final C7682u f32150f;

    /* JADX INFO: renamed from: g */
    public final boolean f32151g;

    /* JADX INFO: renamed from: h */
    public final boolean f32152h;

    public C7682u(boolean z9, boolean z11, C7682u c7682u, boolean z12, C7682u c7682u2, C7682u c7682u3, boolean z13, boolean z14) {
        this.f32145a = z9;
        this.f32146b = z11;
        this.f32147c = c7682u;
        this.f32148d = z12;
        this.f32149e = c7682u2;
        this.f32150f = c7682u3;
        this.f32151g = z13;
        this.f32152h = z14;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C7682u(C7682u c7682u, int i11) {
        boolean z9 = (i11 & 1) != 0;
        boolean z11 = (i11 & 2) != 0;
        C7682u c7682u2 = (i11 & 32) != 0 ? null : c7682u;
        this(z9, z11, c7682u2, true, c7682u2, c7682u2, (i11 & 512) == 0, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0);
    }
}
