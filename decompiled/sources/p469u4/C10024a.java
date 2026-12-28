package p469u4;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;

/* JADX INFO: renamed from: u4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10024a {

    /* JADX INFO: renamed from: a */
    public final float[] f41034a;

    public C10024a(float[] fArr) {
        this.f41034a = fArr;
        if (fArr.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    /* JADX INFO: renamed from: a */
    public final float m19299a() {
        return this.f41034a[6];
    }

    /* JADX INFO: renamed from: b */
    public final float m19300b() {
        return this.f41034a[7];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10024a)) {
            return false;
        }
        return Arrays.equals(this.f41034a, ((C10024a) obj).f41034a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f41034a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("anchor0: (");
        float[] fArr = this.f41034a;
        sb2.append(fArr[0]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(fArr[1]);
        sb2.append(") control0: (");
        sb2.append(fArr[2]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(fArr[3]);
        sb2.append("), control1: (");
        sb2.append(fArr[4]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(fArr[5]);
        sb2.append("), anchor1: (");
        sb2.append(m19299a());
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m19300b());
        sb2.append(')');
        return sb2.toString();
    }
}
