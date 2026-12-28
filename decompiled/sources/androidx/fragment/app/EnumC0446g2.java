package androidx.fragment.app;

import android.util.SparseArray;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: androidx.fragment.app.g2 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0446g2 {
    CLOSE_EXIT(R.animator.sesl_fragment_close_exit),
    CLOSE_ENTER(R.animator.sesl_fragment_close_enter),
    OPEN_ENTER(R.animator.sesl_fragment_open_enter),
    OPEN_EXIT(R.animator.sesl_fragment_open_exit),
    CLOSE_EXIT_RTL(R.animator.sesl_fragment_close_exit_rtl),
    CLOSE_ENTER_RTL(R.animator.sesl_fragment_close_enter_rtl),
    OPEN_ENTER_RTL(R.animator.sesl_fragment_open_enter_rtl),
    OPEN_EXIT_RTL(R.animator.sesl_fragment_open_exit_rtl);

    private static final SparseArray<EnumC0446g2> LOOKUP = new SparseArray<>();
    final int resId;

    static {
        for (EnumC0446g2 enumC0446g2 : values()) {
            LOOKUP.put(enumC0446g2.resId, enumC0446g2);
        }
    }

    EnumC0446g2(int i11) {
        this.resId = i11;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC0446g2 m1332a(int i11) {
        return LOOKUP.get(i11);
    }
}
