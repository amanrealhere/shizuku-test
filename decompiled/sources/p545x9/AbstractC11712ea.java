package p545x9;

import android.content.Context;
import android.graphics.Insets;
import android.view.WindowInsets;
import android.view.WindowManager;

/* JADX INFO: renamed from: x9.ea */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11712ea {
    /* JADX INFO: renamed from: a */
    public static Insets m20986a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return null;
        }
        return windowManager.getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
    }
}
