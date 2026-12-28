package com.samsung.android.app.settings;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.RunnableC0315g;
import com.google.android.material.appbar.AbstractC1723g;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import java.util.HashMap;
import java.util.List;
import p083d4.C3899n1;
import p083d4.ViewTreeObserverOnPreDrawListenerC3897n;
import p183h3.C5302f;
import p191hb.C5374f;
import p228j.AbstractActivityC5956p;
import p301m3.C7141d;
import p522w9.AbstractC11094hb;
import p545x9.AbstractC11770j8;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseScreenshotSettingsActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: v2 */
    public static final /* synthetic */ int f9957v2 = 0;

    /* JADX INFO: renamed from: s2 */
    public AppBarLayout f9958s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f9959t2;

    /* JADX INFO: renamed from: u2 */
    public MultiWindowManagerReflection f9960u2;

    /* JADX INFO: renamed from: com.samsung.android.app.settings.BaseScreenshotSettingsActivity$1 */
    class C22201 extends AbstractC1723g {
    }

    /* JADX INFO: renamed from: D */
    public final void m5471D(AppBarLayout appBarLayout, FloatingToolbarLayout floatingToolbarLayout, C7141d c7141d) {
        int i11;
        int iM5474G = m5474G();
        boolean z9 = iM5474G >= 0;
        int i12 = z9 ? 0 : c7141d.f30401b;
        appBarLayout.m3622m(AbstractC11770j8.m21079a(appBarLayout.getContext()) + appBarLayout.f6865L2 + i12, true);
        appBarLayout.m3626q(i12);
        if (DeviceUtils.m6291P()) {
            i11 = 0;
        } else {
            int i13 = getResources().getConfiguration().screenWidthDp;
            i11 = (int) ((i13 > 840 ? ((i13 - 840) / 2) - 10 : 0) * getResources().getDisplayMetrics().density);
        }
        int i14 = c7141d.f30400a + i11;
        int dimensionPixelSize = c7141d.f30402c + i11;
        if (z9) {
            dimensionPixelSize += getResources().getDimensionPixelSize(R.dimen.settings_caption_button_gap) + iM5474G;
        }
        m5472E(floatingToolbarLayout, C7141d.m15477b(i14, i12, dimensionPixelSize, 0), z9);
    }

    /* JADX INFO: renamed from: E */
    public final void m5472E(FloatingToolbarLayout floatingToolbarLayout, C7141d c7141d, boolean z9) {
        WindowInsetsController insetsController;
        if ((z9 || this.f9959t2) && (insetsController = getWindow().getInsetsController()) != null) {
            int i11 = z9 ? 128 : 0;
            if (z9 && !DeviceUtils.m6321j0(this)) {
                i11 |= 256;
            }
            insetsController.setSystemBarsAppearance(i11, 384);
        }
        this.f9959t2 = z9;
        floatingToolbarLayout.setPadding(c7141d.f30400a, c7141d.f30401b, c7141d.f30402c, c7141d.f30403d);
        View navButtonView = ((Toolbar) floatingToolbarLayout.findViewById(R.id.toolbar)).getNavButtonView();
        if (navButtonView != null) {
            ViewTreeObserverOnPreDrawListenerC3897n.m11314a(navButtonView, new RunnableC0315g(navButtonView, 1, z9));
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m5473F() {
        AppBarLayout appBarLayout = this.f9958s2;
        if (appBarLayout == null) {
            return;
        }
        C5302f c5302f = (C5302f) appBarLayout.getLayoutParams();
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) c5302f.f24552a;
        if (behavior == null) {
            behavior = new AppBarLayout.Behavior();
            c5302f.m12759b(behavior);
        }
        behavior.f6909k2 = new C22201();
        if (behavior instanceof DisableableAppBarLayoutBehavior) {
            ((DisableableAppBarLayoutBehavior) behavior).f9961x2 = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX INFO: renamed from: G */
    public final int m5474G() {
        WindowInsets rootWindowInsets = getWindow().getDecorView().getRootWindowInsets();
        if (isInMultiWindowMode() && rootWindowInsets != null) {
            List<Rect> boundingRects = rootWindowInsets.getBoundingRects(WindowInsets.Type.captionBar());
            if (!boundingRects.isEmpty()) {
                int iMax = 0;
                boolean zM6360i = true;
                if (!DeviceUtils.m6291P()) {
                    Display display = getDisplay();
                    if (display == null || display.getDisplayId() == 0) {
                        zM6360i = false;
                    } else if (Rune.f13092v0) {
                        zM6360i = DexUtils.m6360i(display);
                    } else {
                        int displayId = display.getDisplayId();
                        Display displayM6353b = DexUtils.m6353b(this, displayId);
                        if (displayM6353b == null || displayM6353b.getDisplayId() != displayId || !DexUtils.m6355d(this)) {
                            zM6360i = false;
                        }
                    }
                }
                if (zM6360i) {
                    int width = rootWindowInsets.getFrame().getWidth();
                    for (Rect rect : boundingRects) {
                        if (rect.right >= width) {
                            int i11 = rect.left;
                            if (i11 <= 0) {
                                return -1;
                            }
                            iMax = Math.max(iMax, width - i11);
                        }
                    }
                    return iMax;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: H */
    public final void m5475H(int i11) {
        WindowInsetsController windowInsetsController = new C3899n1(getWindow(), new C5374f(getWindow().getDecorView())).f20465a;
        if (i11 != 2 || isInMultiWindowMode()) {
            windowInsetsController.show(1);
        } else {
            windowInsetsController.hide(1 & (-9));
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m5476I(BaseScreenshotSettingsActivity baseScreenshotSettingsActivity, String str) {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        m13645C(toolbar);
        AbstractC11094hb abstractC11094hbM13647z = m13647z();
        if (abstractC11094hbM13647z != null) {
            if ("from_quick_panel".equals(baseScreenshotSettingsActivity.getIntent().getStringExtra("key_from"))) {
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("238", "5556");
            }
            abstractC11094hbM13647z.mo13634m(true);
            abstractC11094hbM13647z.mo13637p(str);
        }
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.setTitle(str);
        }
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.app_bar);
        this.f9958s2 = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(false);
        }
        if (SettingsUtils.m5500c(this)) {
            m5473F();
        }
        View navButtonView = toolbar.getNavButtonView();
        if (navButtonView != null) {
            navButtonView.setFocusedByDefault(true);
            navButtonView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m5477J(View view) {
        SepWrapper.View.m6676c(view);
        SepWrapper.View.m6675b(view, getColor(R.color.settings_default_bg_color));
        try {
            ReflectionUtils.m6593b(view, null, "semSetRoundedCorners", 12, new Pair(0, 0));
        } catch (Exception e2) {
            ReflectionUtils.m6593b(view, null, "semSetRoundedCornerOffset", 0);
            Log.m6502b("BaseScreenshotSettingsActivity", e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: K */
    public final void m5478K() {
        int color;
        View viewFindViewById;
        if (DeviceUtils.m6317h0(this)) {
            this.f9960u2.getClass();
            if (MultiWindowManagerReflection.m6580s()) {
                color = getColor(R.color.about_page_background_color);
            } else {
                color = getColor(R.color.settings_default_bg_color);
            }
        } else {
            color = getColor(R.color.about_page_background_color);
        }
        if (DeviceUtils.m6317h0(this)) {
            this.f9960u2.getClass();
            if (!MultiWindowManagerReflection.m6580s() && (viewFindViewById = findViewById(R.id.coordinator_layout)) != null) {
                try {
                    m5477J(viewFindViewById);
                } catch (Exception e2) {
                    Log.m6502b("BaseScreenshotSettingsActivity", e2.getMessage());
                }
            }
        }
        Window window = getWindow();
        window.setNavigationBarColor(color);
        window.setStatusBarColor(color);
    }

    @Override // p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (SettingsUtils.m5500c(this)) {
            m5473F();
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9960u2 = new MultiWindowManagerReflection();
    }
}
