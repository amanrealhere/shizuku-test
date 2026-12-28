package v20;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: v20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10655b implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final String f42555a;

    /* JADX INFO: renamed from: b */
    public final int f42556b;

    /* JADX INFO: renamed from: c */
    public final C10654a f42557c;

    /* JADX INFO: renamed from: d */
    public static final C10655b f42551d = new C10655b("mceliece348864", 12, 3488, 64, false);

    /* JADX INFO: renamed from: e */
    public static final C10655b f42552e = new C10655b("mceliece348864f", 12, 3488, 64, true);

    /* JADX INFO: renamed from: f */
    public static final C10655b f42553f = new C10655b("mceliece460896", 13, 4608, 96, false);

    /* JADX INFO: renamed from: s */
    public static final C10655b f42554s = new C10655b("mceliece460896f", 13, 4608, 96, true);

    /* JADX INFO: renamed from: H */
    public static final C10655b f42545H = new C10655b("mceliece6688128", 13, 6688, 128, false);

    /* JADX INFO: renamed from: L */
    public static final C10655b f42546L = new C10655b("mceliece6688128f", 13, 6688, 128, true);

    /* JADX INFO: renamed from: M */
    public static final C10655b f42547M = new C10655b("mceliece6960119", 13, 6960, 119, false);

    /* JADX INFO: renamed from: Q */
    public static final C10655b f42548Q = new C10655b("mceliece6960119f", 13, 6960, 119, true);

    /* JADX INFO: renamed from: X */
    public static final C10655b f42549X = new C10655b("mceliece8192128", 13, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 128, false);

    /* JADX INFO: renamed from: Y */
    public static final C10655b f42550Y = new C10655b("mceliece8192128f", 13, SpenSettingSelectionInfo.FIND_TYPE_PAINTING, 128, true);

    public C10655b(String str, int i11, int i12, int i13, boolean z9) {
        this.f42555a = str;
        this.f42556b = i13;
        C10654a c10654a = new C10654a();
        c10654a.f42544j = z9;
        c10654a.f42535a = i12;
        c10654a.f42536b = i13;
        c10654a.f42537c = i11;
        c10654a.f42538d = i13 * 2;
        int i14 = i13 * i11;
        c10654a.f42539e = i14;
        c10654a.f42540f = i12 - i14;
        c10654a.f42541g = (1 << i11) - 1;
        c10654a.f42542h = i11 == 12 ? new C10658e(0) : new C10658e(1);
        c10654a.f42543i = i13 % 8 != 0;
        this.f42557c = c10654a;
    }
}
