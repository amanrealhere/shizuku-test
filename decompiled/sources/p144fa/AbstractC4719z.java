package p144fa;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p301m3.C7141d;
import p468u3.AbstractC10017a;

/* JADX INFO: renamed from: fa.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4719z {

    /* JADX INFO: renamed from: a */
    public static final int[] f23034a = {R.attr.stateListAnimator};

    /* JADX INFO: renamed from: a */
    public static float m12200a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Configuration configuration = context.getResources().getConfiguration();
        if (AbstractC10017a.m19285a()) {
            Log.d("SeslAppBarLayoutHelper", "getAppBarProPortion: desktop, proportion=0");
            return 0.0f;
        }
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        int iHeight = currentWindowMetrics.getBounds().height();
        float fDeriveDimension = TypedValue.deriveDimension(1, iHeight, displayMetrics);
        Log.d("SeslAppBarLayoutHelper", "fullWindowHeight(dp)=" + fDeriveDimension + ", fullWindowHeight(px)=" + iHeight + ", screenHeightDp=" + context.getResources().getConfiguration().screenHeightDp);
        StringBuilder sb2 = new StringBuilder("orientation=");
        sb2.append(configuration.orientation);
        sb2.append(", fullWindowHeightDp=");
        sb2.append(fDeriveDimension);
        Log.d("SeslAppBarLayoutHelper", sb2.toString());
        if (fDeriveDimension < 441.0f) {
            return 0.0f;
        }
        if (fDeriveDimension < 545.0f) {
            return 0.63f;
        }
        if (fDeriveDimension < 580.0f) {
            return 0.51f;
        }
        if (fDeriveDimension < 616.0f) {
            return 0.48f;
        }
        if (fDeriveDimension < 655.0f) {
            return 0.44f;
        }
        if (fDeriveDimension < 700.0f) {
            return 0.42f;
        }
        if (fDeriveDimension < 750.0f) {
            return 0.395f;
        }
        if (fDeriveDimension < 780.0f) {
            return 0.365f;
        }
        if (fDeriveDimension < 830.0f) {
            return 0.35f;
        }
        if (fDeriveDimension < 960.0f) {
            return 0.33f;
        }
        if (fDeriveDimension < 1200.0f) {
            return 0.29f;
        }
        if (fDeriveDimension < 1400.0f) {
            return 0.25f;
        }
        return fDeriveDimension < 1690.0f ? 0.22f : 0.2f;
    }

    /* JADX INFO: renamed from: b */
    public static int m12201b(ViewGroup viewGroup) {
        C7141d c7141dMo11294f;
        Object systemService = viewGroup.getContext().getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(viewGroup);
        if (c3896m1M11290a == null || (c7141dMo11294f = c3896m1M11290a.f20458a.mo11294f(519)) == null) {
            c7141dMo11294f = C7141d.f30399e;
        }
        int i11 = c7141dMo11294f.f30401b;
        int i12 = c7141dMo11294f.f30403d;
        int iHeight = (currentWindowMetrics.getBounds().height() - i11) - i12;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("screenHeight(px)=", ", status=", ", navi=", iHeight, i11);
        sbM8502s.append(i12);
        Log.d("SeslAppBarLayoutHelper", sbM8502s.toString());
        return iHeight;
    }

    /* JADX INFO: renamed from: c */
    public static void m12202c(AppBarLayout appBarLayout, float f11) {
        int integer = appBarLayout.getResources().getInteger(com.samsung.android.app.smartcapture.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j11 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.samsung.android.app.smartcapture.R.attr.state_liftable, -com.samsung.android.app.smartcapture.R.attr.state_lifted}, ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(j11));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, "elevation", f11).setDuration(j11));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }
}
