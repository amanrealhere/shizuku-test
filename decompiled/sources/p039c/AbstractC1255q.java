package p039c;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3899n1;
import p191hb.C5374f;

/* JADX INFO: renamed from: c.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1255q extends AbstractC1254p {
    @Override // p039c.AbstractC1253o
    /* JADX INFO: renamed from: a */
    public void mo2986a(C1242d0 statusBarStyle, C1242d0 navigationBarStyle, Window window, View view, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(statusBarStyle, "statusBarStyle");
        AbstractC6405j.m14278f(navigationBarStyle, "navigationBarStyle");
        AbstractC6405j.m14278f(window, "window");
        AbstractC6405j.m14278f(view, "view");
        window.setDecorFitsSystemWindows(false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        C3899n1 c3899n1 = new C3899n1(window, new C5374f(view));
        WindowInsetsController windowInsetsController = c3899n1.f20465a;
        Window window2 = c3899n1.f20466b;
        if (z9) {
            if (window2 != null) {
                c3899n1.m11326b(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            }
            windowInsetsController.setSystemBarsAppearance(0, 8);
        } else {
            if (window2 != null) {
                c3899n1.m11325a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        }
        Window window3 = c3899n1.f20466b;
        if (z11) {
            if (window3 != null) {
                c3899n1.m11326b(16);
            }
            windowInsetsController.setSystemBarsAppearance(0, 16);
        } else {
            if (window3 != null) {
                c3899n1.m11325a(16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
        }
    }
}
