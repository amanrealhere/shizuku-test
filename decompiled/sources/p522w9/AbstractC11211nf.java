package p522w9;

import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: w9.nf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11211nf {
    /* JADX INFO: renamed from: a */
    public static boolean m20511a(int i11) {
        int i12;
        if (i11 < -1) {
            return false;
        }
        return i11 == -1 || (i12 = i11 & ScoverState.TYPE_NFC_SMART_COVER) == 0 || i12 == 255 || (i11 & 65280) == 0;
    }
}
