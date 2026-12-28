package p256k2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11375wc;

/* JADX INFO: renamed from: k2.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6284b0 {

    /* JADX INFO: renamed from: b */
    public static final long f27773b = AbstractC11375wc.m20632a(0, 0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f27774c = 0;

    /* JADX INFO: renamed from: a */
    public final long f27775a;

    /* JADX INFO: renamed from: a */
    public static String m14125a(long j11) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j11 >> 32));
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m166r(sb2, (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6284b0) {
            return this.f27775a == ((C6284b0) obj).f27775a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27775a);
    }

    public final String toString() {
        return m14125a(this.f27775a);
    }
}
