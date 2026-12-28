package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11228od;

/* JADX INFO: renamed from: l1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6516a {

    /* JADX INFO: renamed from: a */
    public static final long f28590a = AbstractC11209nd.m20504a(0.0f, 0.0f);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f28591b = 0;

    /* JADX INFO: renamed from: a */
    public static final boolean m14513a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static final float m14514b(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m14515c(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: d */
    public static String m14516d(long j11) {
        if (m14514b(j11) == m14515c(j11)) {
            return "CornerRadius.circular(" + AbstractC11228od.m20517a(m14514b(j11)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC11228od.m20517a(m14514b(j11)) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(m14515c(j11)) + ')';
    }
}
