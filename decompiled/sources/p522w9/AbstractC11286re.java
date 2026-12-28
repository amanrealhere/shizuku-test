package p522w9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: w9.re */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11286re {
    /* JADX INFO: renamed from: a */
    public static final double m20548a(long j11) {
        return ((j11 >>> 11) * ((double) SpenSettingSelectionInfo.FIND_TYPE_TABLE)) + (j11 & 2047);
    }

    /* JADX INFO: renamed from: b */
    public static final String m20549b(int i11, long j11) {
        if (j11 >= 0) {
            AbstractC12524md.m22040a(i11);
            String string = Long.toString(j11, i11);
            AbstractC6405j.m14277e(string, "toString(...)");
            return string;
        }
        long j12 = i11;
        long j13 = ((j11 >>> 1) / j12) << 1;
        long j14 = j11 - (j13 * j12);
        if (j14 >= j12) {
            j14 -= j12;
            j13++;
        }
        AbstractC12524md.m22040a(i11);
        String string2 = Long.toString(j13, i11);
        AbstractC6405j.m14277e(string2, "toString(...)");
        AbstractC12524md.m22040a(i11);
        String string3 = Long.toString(j14, i11);
        AbstractC6405j.m14277e(string3, "toString(...)");
        return string2.concat(string3);
    }
}
