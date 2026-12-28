package com.samsung.android.app.smartcapture.screenshot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.C0421a1;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.InterfaceC0528d1;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$getTranslateListener$1;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenshot.textextraction.CaptureTextExtractionData;
import com.samsung.android.app.smartcapture.screenshot.textextraction.CaptureTextExtractionDataHolder;
import com.samsung.android.app.smartcapture.toolbar.model.TextExtractionConfiguration;
import com.samsung.android.app.smartcapture.toolbar.view.SystemBarsPaddingLayout;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p012ab.ViewOnTouchListenerC0203o;
import p021ay.C0915p1;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p133f.C4451h;
import p312n1.C7441d;
import p315n4.C7476g;
import p499v8.C10725d;
import p522w9.AbstractC11042eg;
import p541x4.AbstractC11612b;
import p578y9.AbstractC12670uf;
import tj.C9796a;
import tj.RunnableC9798c;

/* JADX INFO: loaded from: classes.dex */
public class CaptureTextExtractionActivity extends SamsungAccountCommonActivity {

    /* JADX INFO: renamed from: R2 */
    public static final /* synthetic */ int f14650R2 = 0;

    /* JADX INFO: renamed from: E2 */
    public Context f14651E2;

    /* JADX INFO: renamed from: F2 */
    public TextExtractionCustomView f14652F2;

    /* JADX INFO: renamed from: G2 */
    public Uri f14653G2;

    /* JADX INFO: renamed from: H2 */
    public TextData f14654H2;

    /* JADX INFO: renamed from: I2 */
    public List f14655I2;

    /* JADX INFO: renamed from: J2 */
    public String f14656J2;

    /* JADX INFO: renamed from: M2 */
    public C4451h f14659M2;

    /* JADX INFO: renamed from: N2 */
    public Function2 f14660N2;

    /* JADX INFO: renamed from: K2 */
    public Boolean f14657K2 = Boolean.FALSE;

    /* JADX INFO: renamed from: L2 */
    public boolean f14658L2 = false;

    /* JADX INFO: renamed from: O2 */
    public final AbstractC11042eg f14661O2 = new C24692();

    /* JADX INFO: renamed from: P2 */
    public final ExecutorService f14662P2 = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: Q2 */
    public final BroadcastReceiver f14663Q2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("reason");
            Log.m6504d("CaptureTextExtractionActivity", "onReceive : Action = " + action + " Reason = " + stringExtra);
            boolean zEquals = "com.samsung.android.action.START_DOCK_OR_HOME".equals(action);
            CaptureTextExtractionActivity captureTextExtractionActivity = CaptureTextExtractionActivity.this;
            if (zEquals || "android.intent.action.SCREEN_OFF".equals(action)) {
                int i11 = CaptureTextExtractionActivity.f14650R2;
                captureTextExtractionActivity.m7266D();
            } else if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && "homekey".equals(stringExtra)) {
                int i12 = CaptureTextExtractionActivity.f14650R2;
                captureTextExtractionActivity.m7266D();
            }
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity$2 */
    public class C24692 extends AbstractC11042eg {
        @Override // p522w9.AbstractC11042eg
        /* JADX INFO: renamed from: a */
        public final float mo7268a(Object obj) {
            return ((FrameLayout) obj).getScaleX();
        }

        @Override // p522w9.AbstractC11042eg
        /* JADX INFO: renamed from: b */
        public final void mo7269b(Object obj, float f11) {
            FrameLayout frameLayout = (FrameLayout) obj;
            frameLayout.setScaleX(f11);
            frameLayout.setScaleY(f11);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m7266D() {
        new Handler().postDelayed(new RunnableC9798c(this, 1), 100L);
    }

    /* JADX INFO: renamed from: E */
    public final void m7267E() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.layout_toast_touch_highlight);
        frameLayout.setElevation(getApplicationContext().getResources().getDimensionPixelSize(R.dimen.sesl_figma_elevation_sm));
        SpringAnimation springAnimation = new SpringAnimation(frameLayout, this.f14661O2);
        springAnimation.mo1236c();
        springAnimation.m1238f(0.002f);
        C7476g c7476g = new C7476g();
        c7476g.m16002b(361.0f);
        c7476g.m16001a(1.0f);
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(0.85f);
        springAnimation.m1242j(1.0f);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onBackPressed() {
        TextExtractionDrawHelper textExtractionDrawHelper;
        TextExtractionCustomView textExtractionCustomView = this.f14652F2;
        if (textExtractionCustomView != null && (textExtractionDrawHelper = textExtractionCustomView.f17807c) != null) {
            textExtractionDrawHelper.clearAllSelection();
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m6504d("CaptureTextExtractionActivity", "onCreate");
        this.f14651E2 = getApplicationContext();
        int i11 = 2;
        this.f14659M2 = (C4451h) m2984v(new C0421a1(i11), new C9796a(this));
        setContentView(R.layout.vision_text_layout);
        C0534f1 viewModelStore = getViewModelStore();
        InterfaceC0528d1 factory = mo2980r();
        AbstractC11612b defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        AbstractC6405j.m14278f(factory, "factory");
        C10725d c10725d = new C10725d(viewModelStore, factory, defaultViewModelCreationExtras);
        KClass kClassM22195e = AbstractC12670uf.m22195e(CaptureTextExtractionViewModel.class);
        String strMo14266i = kClassM22195e.mo14266i();
        if (strMo14266i == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        CaptureTextExtractionViewModel captureTextExtractionViewModel = (CaptureTextExtractionViewModel) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e);
        CaptureTextExtractionData captureTextExtractionDataM7436a = captureTextExtractionViewModel.f14666b;
        if (captureTextExtractionDataM7436a == null) {
            CaptureTextExtractionDataHolder.f15101a.getClass();
            captureTextExtractionDataM7436a = CaptureTextExtractionDataHolder.m7436a();
            if (captureTextExtractionDataM7436a != null) {
                captureTextExtractionViewModel.f14666b = captureTextExtractionDataM7436a;
                C0915p1 c0915p1 = CaptureTextExtractionDataHolder.f15103c;
                if (c0915p1 != null) {
                    c0915p1.mo2419e(null);
                }
                CaptureTextExtractionDataHolder.f15102b.set(null);
            }
        }
        if (captureTextExtractionDataM7436a == null) {
            Log.m6504d("CaptureTextExtractionActivity", "textExtractionData is null");
            finish();
            return;
        }
        Intent intent = getIntent();
        this.f14653G2 = captureTextExtractionDataM7436a.f15099c;
        this.f14654H2 = captureTextExtractionDataM7436a.f15097a;
        this.f14655I2 = captureTextExtractionDataM7436a.f15098b;
        this.f14656J2 = captureTextExtractionDataM7436a.f15100d;
        final boolean booleanExtra = intent.getBooleanExtra("isPartialCapture", false);
        ViewHelper.m6759f(findViewById(R.id.blur_background), this.f14651E2.getResources().getDimensionPixelSize(R.dimen.activity_corner_blur_radius), getColor(R.color.vision_text_background_view_bg_color), isInMultiWindowMode());
        getWindow().setNavigationBarColor(getColor(R.color.vision_text_background_view_bg_color));
        TextExtractionCustomView textExtractionCustomView = (TextExtractionCustomView) findViewById(R.id.visionTextView);
        this.f14652F2 = textExtractionCustomView;
        textExtractionCustomView.setImageURI(this.f14653G2);
        this.f14652F2.setHostActivity(this);
        if (this.f14653G2 != null) {
            this.f14652F2.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.a
                @Override // java.lang.Runnable
                public final void run() {
                    final CaptureTextExtractionActivity captureTextExtractionActivity = this.f14851a;
                    captureTextExtractionActivity.f14652F2.m8341b(new TextExtractionConfiguration(captureTextExtractionActivity.f14653G2, captureTextExtractionActivity.f14654H2, booleanExtra ? "" : "capture", captureTextExtractionActivity.f14656J2));
                    FrameLayout frameLayout = (FrameLayout) captureTextExtractionActivity.findViewById(R.id.layout_toast_touch_highlight);
                    if (frameLayout != null) {
                        View viewInflate = LayoutInflater.from(captureTextExtractionActivity.getApplicationContext()).inflate(R.layout.vision_text_help_popup, (ViewGroup) null);
                        viewInflate.findViewById(R.id.vision_text_help_text_container).setBackground(ViewHelper.m6756c(captureTextExtractionActivity.getResources().getDimensionPixelSize(R.dimen.vision_text_help_popup_corner_radius), captureTextExtractionActivity.getResources().getColor(R.color.vision_text_help_popup_bg_color)));
                        frameLayout.setContentDescription(captureTextExtractionActivity.getString(R.string.vision_text_help_guide_text));
                        frameLayout.sendAccessibilityEvent(16384);
                        frameLayout.addView(viewInflate);
                        captureTextExtractionActivity.m7267E();
                    }
                    FrameLayout frameLayout2 = (FrameLayout) captureTextExtractionActivity.findViewById(R.id.layout_handle_touch_event);
                    if (frameLayout2 != null) {
                        frameLayout2.setOnTouchListener(new ViewOnTouchListenerC0203o(16, captureTextExtractionActivity));
                    }
                    captureTextExtractionActivity.f14652F2.setHideHelpToastCallback(new RunnableC9798c(captureTextExtractionActivity, 0));
                    TextExtractionDrawHelper textExtractionHelper = captureTextExtractionActivity.f14652F2.getTextExtractionHelper();
                    captureTextExtractionActivity.f13351t2 = textExtractionHelper;
                    SamsungAccountCommonActivity$getTranslateListener$1 samsungAccountCommonActivity$getTranslateListener$1 = captureTextExtractionActivity.f13357z2;
                    if (samsungAccountCommonActivity$getTranslateListener$1 == null) {
                        samsungAccountCommonActivity$getTranslateListener$1 = new SamsungAccountCommonActivity$getTranslateListener$1(captureTextExtractionActivity);
                        captureTextExtractionActivity.f13357z2 = samsungAccountCommonActivity$getTranslateListener$1;
                    }
                    textExtractionHelper.setTranslateClickListener(samsungAccountCommonActivity$getTranslateListener$1);
                    captureTextExtractionActivity.f13351t2.setCapsuleListener(captureTextExtractionActivity.f13356y2);
                    captureTextExtractionActivity.f13351t2.setViewTableEnabled(false);
                    CapsuleHelper capsuleHelper = captureTextExtractionActivity.f13351t2.getCapsuleHelper();
                    if (capsuleHelper != null) {
                        capsuleHelper.setTranslationOnboarding("voeocpsgfr", captureTextExtractionActivity.getString(R.string.samsung_capture), new C9796a(captureTextExtractionActivity));
                    }
                    captureTextExtractionActivity.f13351t2.setOnSelectedTextChangeListener(captureTextExtractionActivity.f13347A2);
                    captureTextExtractionActivity.f13351t2.setProgressBarCallback(new TextExtractionDrawHelper.ProgressBarCallback() { // from class: com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity.1
                        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.ProgressBarCallback
                        public final void finishProgressBar() {
                            ((ProgressBar) CaptureTextExtractionActivity.this.findViewById(R.id.progress_dialog)).setVisibility(8);
                        }

                        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.ProgressBarCallback
                        public final void startProgressBar() {
                            ((ProgressBar) CaptureTextExtractionActivity.this.findViewById(R.id.progress_dialog)).setVisibility(0);
                        }
                    });
                    HashMap map = DeviceUtils.f12964a;
                    if (!Rune.f13046b) {
                        captureTextExtractionActivity.f14657K2 = Boolean.FALSE;
                    }
                    if (captureTextExtractionActivity.f13351t2 == null || captureTextExtractionActivity.f14657K2.booleanValue()) {
                        return;
                    }
                    captureTextExtractionActivity.f13351t2.setDimEnabled(true);
                    captureTextExtractionActivity.f13351t2.startTextSelectionByButton();
                }
            });
        }
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13046b) {
            this.f14662P2.execute(new RunnableC9798c(this, i11));
            if (this.f14657K2.booleanValue()) {
                m7266D();
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        registerReceiver(this.f14663Q2, intentFilter, 4);
        this.f14658L2 = true;
        this.f14651E2.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        SystemBarsPaddingLayout systemBarsPaddingLayout = (SystemBarsPaddingLayout) findViewById(R.id.system_bars_padding);
        C7441d c7441d = new C7441d(18);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(systemBarsPaddingLayout, c7441d);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity, p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        BroadcastReceiver broadcastReceiver;
        Log.m6504d("CaptureTextExtractionActivity", "onDestroy()");
        if (isFinishing()) {
            CaptureTextExtractionDataHolder.f15101a.getClass();
            C0915p1 c0915p1 = CaptureTextExtractionDataHolder.f15103c;
            if (c0915p1 != null) {
                c0915p1.mo2419e(null);
            }
            CaptureTextExtractionDataHolder.f15102b.set(null);
        }
        TextExtractionDrawHelper textExtractionDrawHelper = this.f13351t2;
        if (textExtractionDrawHelper != null) {
            textExtractionDrawHelper.dismissPopupMenu();
        }
        TextExtractionCustomView textExtractionCustomView = this.f14652F2;
        if (textExtractionCustomView != null) {
            textExtractionCustomView.f17806b.sendBroadcast(new Intent("com.samsung.android.app.interpreter.action.TRANSLATION_FINISH_NEEDED"));
        }
        if (this.f14658L2 && (broadcastReceiver = this.f14663Q2) != null) {
            try {
                try {
                    unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException e2) {
                    Log.m6502b("CaptureTextExtractionActivity", e2.toString());
                }
                this.f14658L2 = false;
            } catch (Throwable th2) {
                this.f14658L2 = false;
                throw th2;
            }
        }
        super.onDestroy();
    }
}
