package p491v;

import android.graphics.Insets;
import android.view.WindowInsets;
import android.view.WindowManager;

/* JADX INFO: renamed from: v.u1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10598u1 {
    /* JADX INFO: renamed from: a */
    public static Insets m19906a(WindowManager windowManager) {
        return windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    }
}
