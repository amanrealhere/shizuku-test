package p472u7;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p417r7.C8914b;

/* JADX INFO: renamed from: u7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10051e extends AbstractC10048b {

    /* JADX INFO: renamed from: b */
    public int f41091b = SpenSettingSelectionInfo.FIND_TYPE_TABLE;

    /* JADX INFO: renamed from: c */
    public String f41092c = "\n";

    /* JADX INFO: renamed from: d */
    public String f41093d = "  ";

    public final Object clone() {
        try {
            C10051e c10051e = new C10051e(this.f41088a);
            c10051e.f41091b = SpenSettingSelectionInfo.FIND_TYPE_TABLE;
            c10051e.f41092c = "\n";
            c10051e.f41093d = "  ";
            c10051e.f41093d = this.f41093d;
            c10051e.f41092c = this.f41092c;
            c10051e.f41091b = this.f41091b;
            return c10051e;
        } catch (C8914b unused) {
            return null;
        }
    }

    @Override // p472u7.AbstractC10048b
    /* JADX INFO: renamed from: d */
    public final int mo19310d() {
        return 14192;
    }

    /* JADX INFO: renamed from: f */
    public final String m19317f() {
        int i11 = this.f41088a;
        if ((i11 & 3) == 2) {
            return "UTF-16BE";
        }
        return (i11 & 3) == 3 ? "UTF-16LE" : "UTF-8";
    }

    /* JADX INFO: renamed from: g */
    public final void m19318g() {
        m19314e(16, true);
    }

    /* JADX INFO: renamed from: h */
    public final void m19319h() {
        m19314e(64, true);
    }
}
