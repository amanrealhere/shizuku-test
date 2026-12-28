package t30;

import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;

/* JADX INFO: renamed from: t30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9712a {

    /* JADX INFO: renamed from: f */
    public static final C9712a f40081f = new C9712a(16, MOCRLang.GURMUKHI, 64, 0, "uov-is");

    /* JADX INFO: renamed from: g */
    public static final C9712a f40082g = new C9712a(16, MOCRLang.GURMUKHI, 64, 1, "uov-is-pkc");

    /* JADX INFO: renamed from: h */
    public static final C9712a f40083h = new C9712a(16, MOCRLang.GURMUKHI, 64, 2, "uov-is-pkc-skc");

    /* JADX INFO: renamed from: i */
    public static final C9712a f40084i = new C9712a(256, 112, 44, 0, "uov-ip");

    /* JADX INFO: renamed from: j */
    public static final C9712a f40085j = new C9712a(256, 112, 44, 1, "uov-ip-pkc");

    /* JADX INFO: renamed from: k */
    public static final C9712a f40086k = new C9712a(256, 112, 44, 2, "uov-ip-pkc-skc");

    /* JADX INFO: renamed from: l */
    public static final C9712a f40087l = new C9712a(256, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 72, 0, "uov-iii");

    /* JADX INFO: renamed from: m */
    public static final C9712a f40088m = new C9712a(256, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 72, 1, "uov-iii-pkc");

    /* JADX INFO: renamed from: n */
    public static final C9712a f40089n = new C9712a(256, LlmServiceConst.Error.Code.DEVICE_WATCH_NOT_SUPPORT_TASK_ERROR, 72, 2, "uov-iii-pkc-skc");

    /* JADX INFO: renamed from: o */
    public static final C9712a f40090o = new C9712a(256, 244, 96, 0, "uov-v");

    /* JADX INFO: renamed from: p */
    public static final C9712a f40091p = new C9712a(256, 244, 96, 1, "uov-v-pkc");

    /* JADX INFO: renamed from: q */
    public static final C9712a f40092q = new C9712a(256, 244, 96, 2, "uov-v-pkc-skc");

    /* JADX INFO: renamed from: a */
    public final String f40093a;

    /* JADX INFO: renamed from: b */
    public final int f40094b;

    /* JADX INFO: renamed from: c */
    public final int f40095c;

    /* JADX INFO: renamed from: d */
    public final int f40096d;

    /* JADX INFO: renamed from: e */
    public final int f40097e;

    public C9712a(int i11, int i12, int i13, int i14, String str) {
        this.f40093a = str;
        this.f40094b = i11;
        this.f40095c = i13;
        this.f40096d = i12 - i13;
        this.f40097e = i14;
    }

    /* JADX INFO: renamed from: a */
    public final int m18995a(int i11) {
        return this.f40094b == 16 ? (i11 + 1) >>> 1 : i11;
    }
}
