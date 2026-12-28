package p275l2;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: l2.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6545v {

    /* JADX INFO: renamed from: a */
    public static final C6543t f28668a = new C6543t();

    /* JADX INFO: renamed from: b */
    public static final long f28669b;

    static {
        long j11 = 0;
        f28669b = (j11 & SeslTokenColorPrimitives.basic_token_gray_white) | (j11 << 32);
    }

    /* JADX INFO: renamed from: a */
    public static final TextDirectionHeuristic m14587a(int i11) {
        if (i11 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i11 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i11 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i11 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i11 != 4) {
            return i11 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}
