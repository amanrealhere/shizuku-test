package com.samsung.android.app.smartcapture.screenshot;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.io.File;
import mh.RunnableC7272e;
import tj.RunnableC9803h;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2492d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14883b;

    public /* synthetic */ RunnableC2492d(int i11, Object obj) {
        this.f14882a = i11;
        this.f14883b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f14882a;
        Object obj = this.f14883b;
        switch (i11) {
            case 0:
                final MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj;
                int i12 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "onCloseUi : Playing close animation..");
                final ScrollCaptureUiAnimation.AnimationHandler animationHandler = new ScrollCaptureUiAnimation.AnimationHandler() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone.2

                    /* JADX INFO: renamed from: a */
                    public int f14746a = 0;

                    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation.AnimationHandler
                    public final void onAnimationEnd() {
                        this.f14746a++;
                        Log.m6501a("MainUiViewForStandAlone", "AnimationFinishViewCount" + this.f14746a);
                        if (this.f14746a == 1) {
                            Log.m6504d("MainUiViewForStandAlone", "onCloseUi : Closing animation finished. Stopping service..");
                            MainUiViewForStandAlone mainUiViewForStandAlone2 = MainUiViewForStandAlone.this;
                            mainUiViewForStandAlone2.f14787a.m7368f();
                            MainUiScrollTips mainUiScrollTips = mainUiViewForStandAlone2.f14733P2;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Context context = mainUiScrollTips.f14704a;
                            if (mainUiScrollTips.f14705b) {
                                ComponentName componentNameM6278C = DeviceUtils.m6278C(context);
                                if (componentNameM6278C == null) {
                                    Log.m6501a("MainUiScrollTips", "shouldShowScrollTips, topMostActivityInfo is null");
                                    return;
                                }
                                String packageName = componentNameM6278C.getPackageName();
                                String shortClassName = componentNameM6278C.getShortClassName();
                                SharedPreferences.Editor editorEdit = context.getSharedPreferences("tip_notification", 0).edit();
                                editorEdit.putString("tip_key_current_datatip_key_top_package_name", packageName);
                                editorEdit.putString("tip_key_current_datatip_key_top_activity_name", shortClassName);
                                editorEdit.putLong("tip_key_current_datatip_key_screenshot_time", jCurrentTimeMillis);
                                editorEdit.apply();
                            }
                        }
                    }
                };
                mainUiViewForStandAlone.f14790d.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i13;
                        CueAnimationLayout cueAnimationLayout;
                        Log.m6504d("MainUiViewForStandAlone", "hideMainUi");
                        MainUiViewForStandAlone mainUiViewForStandAlone2 = MainUiViewForStandAlone.this;
                        Context context = mainUiViewForStandAlone2.f14789c;
                        View viewFindViewById = mainUiViewForStandAlone2.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
                        mainUiViewForStandAlone2.f14732O2.getClass();
                        if (Rune.f13053d0 || (cueAnimationLayout = (CueAnimationLayout) mainUiViewForStandAlone2.f14732O2.f15257u) == null || cueAnimationLayout.getVisibility() != 0) {
                            i13 = 0;
                        } else {
                            mainUiViewForStandAlone2.f14786V1.getClass();
                            int i14 = -(cueAnimationLayout.getResources().getDimensionPixelSize(R.dimen.thumbnail_animation_image_spacing) / 2);
                            PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                            cueAnimationLayout.m7275g(i14, 0, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, pathInterpolator, true);
                            cueAnimationLayout.animate().setInterpolator(pathInterpolator).alpha(0.0f).setStartDelay(400L).setDuration(150L).start();
                            i13 = 400;
                        }
                        ScrollCaptureUiAnimation scrollCaptureUiAnimation = mainUiViewForStandAlone2.f14786V1;
                        ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone2.f14732O2;
                        ViewGroup viewGroup = screenshotToolbarContainerController.f15258v;
                        RevealImageView revealImageView = screenshotToolbarContainerController.f15259w;
                        MultiWindowAnimationLayout multiWindowAnimationLayout = screenshotToolbarContainerController.f15257u;
                        RunnableC7272e runnableC7272e = new RunnableC7272e(22, animationHandler);
                        scrollCaptureUiAnimation.getClass();
                        ScrollCaptureUiAnimation.m7348b(viewFindViewById, viewGroup, revealImageView, multiWindowAnimationLayout, i13, runnableC7272e);
                        mainUiViewForStandAlone2.m7298A();
                        mainUiViewForStandAlone2.setEnabled(false);
                        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                            return;
                        }
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(32);
                        accessibilityEventObtain.setClassName(getClass().getName());
                        accessibilityEventObtain.setPackageName(context.getPackageName());
                        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    }
                });
                break;
            case 1:
                MainUiViewForStandAlone mainUiViewForStandAlone2 = MainUiViewForStandAlone.this;
                int i13 = MainUiViewForStandAlone.f14724b3;
                if (!mainUiViewForStandAlone2.f14806t2) {
                    FileUtils.m6406h(new File(ScrollCaptureAbstractMainUiView.f14775F2));
                    ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = mainUiViewForStandAlone2.f14787a;
                    if (scrollCaptureBaseServiceFragment.m7366c()) {
                        scrollCaptureBaseServiceFragment.m7367e(mainUiViewForStandAlone2, "SmartCapture");
                    }
                } else {
                    mainUiViewForStandAlone2.m7303F(new RunnableC9803h(mainUiViewForStandAlone2, 5));
                }
                break;
            case 2:
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = ScrollCaptureAbstractMainUiView.this;
                String str = ScrollCaptureAbstractMainUiView.f14775F2;
                scrollCaptureAbstractMainUiView.m7331f();
                break;
            case 3:
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView2 = ScrollCaptureAbstractMainUiView.this;
                String str2 = ScrollCaptureAbstractMainUiView.f14775F2;
                scrollCaptureAbstractMainUiView2.m7331f();
                break;
            default:
                ViewAnimationController viewAnimationController = (ViewAnimationController) obj;
                if (viewAnimationController.f14848b != null) {
                    Log.m6501a("ScrollCaptureUiAnimation", "startAnimation : Animation time expired. Invoking custom animation finish handler");
                    ((MainUiViewForScreenWrite.C24721) viewAnimationController.f14848b).onAnimationEnd();
                }
                break;
        }
    }
}
