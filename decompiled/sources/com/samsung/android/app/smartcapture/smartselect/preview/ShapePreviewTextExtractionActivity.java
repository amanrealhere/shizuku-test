package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionData;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDataHolder;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView;
import p021ay.C0915p1;
import p265kk.RunnableC6371g;
import p315n4.C7476g;
import p522w9.AbstractC11042eg;

/* JADX INFO: loaded from: classes.dex */
public class ShapePreviewTextExtractionActivity extends SamsungAccountCommonActivity {

    /* JADX INFO: renamed from: M2 */
    public static SmartSelectEnv f16087M2;

    /* JADX INFO: renamed from: E2 */
    public TextExtractionCustomView f16088E2;

    /* JADX INFO: renamed from: F2 */
    public Uri f16089F2;

    /* JADX INFO: renamed from: G2 */
    public TextData f16090G2;

    /* JADX INFO: renamed from: H2 */
    public String f16091H2;

    /* JADX INFO: renamed from: I2 */
    public final Handler f16092I2 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: J2 */
    public final Handler f16093J2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            ShapePreviewTextExtractionActivity shapePreviewTextExtractionActivity = ShapePreviewTextExtractionActivity.this;
            shapePreviewTextExtractionActivity.finish();
            shapePreviewTextExtractionActivity.overridePendingTransition(0, 0);
        }
    };

    /* JADX INFO: renamed from: K2 */
    public final AbstractC11042eg f16094K2 = new C25942();

    /* JADX INFO: renamed from: L2 */
    public final BroadcastReceiver f16095L2 = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity.3
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String stringExtra;
            String action = intent.getAction();
            Log.m6504d("ShapePreviewTextExtractionActivity", "onReceive : Action = " + action);
            if ("com.samsung.android.action.START_DOCK_OR_HOME".equals(action) || "android.intent.action.SCREEN_OFF".equals(action)) {
                ((SmartClipMainService) ShapePreviewTextExtractionActivity.f16087M2).m7631x(false);
                ShapePreviewTextExtractionActivity shapePreviewTextExtractionActivity = ShapePreviewTextExtractionActivity.this;
                shapePreviewTextExtractionActivity.f16092I2.postDelayed(new RunnableC6371g(shapePreviewTextExtractionActivity, 2), 330L);
            } else if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && (stringExtra = intent.getStringExtra("reason")) != null && stringExtra.equals("recentapps")) {
                Log.m6504d("ShapePreviewTextExtractionActivity", "onReceive : setRecentMode true");
                if (((SmartClipMainService) ShapePreviewTextExtractionActivity.f16087M2).m7620m()) {
                    return;
                }
                ((SmartClipMainService) ShapePreviewTextExtractionActivity.f16087M2).m7631x(true);
            }
        }
    };

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity$2 */
    public class C25942 extends AbstractC11042eg {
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
    public final void m7739D() {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.layout_toast_touch_highlight);
        frameLayout.setElevation(getApplicationContext().getResources().getDimensionPixelSize(R.dimen.sesl_figma_elevation_sm));
        SpringAnimation springAnimation = new SpringAnimation(frameLayout, this.f16094K2);
        springAnimation.mo1236c();
        springAnimation.m1238f(0.002f);
        C7476g c7476g = new C7476g();
        c7476g.m16002b(361.0f);
        c7476g.m16001a(1.0f);
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(0.85f);
        springAnimation.m1242j(1.0f);
        ((FrameLayout) findViewById(R.id.layout_toast_touch_highlight)).removeAllViews();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onBackPressed() {
        TextExtractionDrawHelper textExtractionDrawHelper;
        TextExtractionCustomView textExtractionCustomView = this.f16088E2;
        if (textExtractionCustomView != null && (textExtractionDrawHelper = textExtractionCustomView.f17807c) != null) {
            textExtractionDrawHelper.clearAllSelection();
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m6504d("ShapePreviewTextExtractionActivity", "onCreate");
        setContentView(R.layout.smart_select_vision_text_layout);
        ShapePreviewTextExtractionDataHolder.f16110a.getClass();
        ShapePreviewTextExtractionData shapePreviewTextExtractionDataM7740a = ShapePreviewTextExtractionDataHolder.m7740a();
        if (shapePreviewTextExtractionDataM7740a == null) {
            Log.m6504d("ShapePreviewTextExtractionActivity", "textExtractionData is null");
            finish();
            return;
        }
        this.f16089F2 = shapePreviewTextExtractionDataM7740a.f16108b;
        this.f16090G2 = shapePreviewTextExtractionDataM7740a.f16107a;
        this.f16091H2 = shapePreviewTextExtractionDataM7740a.f16109c;
        C0915p1 c0915p1 = ShapePreviewTextExtractionDataHolder.f16112c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        ShapePreviewTextExtractionDataHolder.f16111b.set(null);
        ViewHelper.m6759f(findViewById(R.id.blur_background), getApplicationContext().getResources().getDimensionPixelSize(R.dimen.activity_corner_blur_radius), getColor(R.color.vision_text_background_view_bg_color), isInMultiWindowMode());
        getWindow().setNavigationBarColor(getColor(R.color.vision_text_background_view_bg_color));
        TextExtractionCustomView textExtractionCustomView = (TextExtractionCustomView) findViewById(R.id.visionTextView);
        this.f16088E2 = textExtractionCustomView;
        textExtractionCustomView.setImageURI(this.f16089F2);
        this.f16088E2.setHostActivity(this);
        this.f16088E2.post(new RunnableC6371g(this, 0));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        registerReceiver(this.f16095L2, intentFilter, 4);
        ((SmartClipMainService) f16087M2).f15707L.add(new Messenger(this.f16093J2));
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity, p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        Log.m6504d("ShapePreviewTextExtractionActivity", "onDestroy()");
        TextExtractionDrawHelper textExtractionDrawHelper = this.f13351t2;
        if (textExtractionDrawHelper != null) {
            textExtractionDrawHelper.dismissPopupMenu();
        }
        TextExtractionCustomView textExtractionCustomView = this.f16088E2;
        if (textExtractionCustomView != null) {
            textExtractionCustomView.f17806b.sendBroadcast(new Intent("com.samsung.android.app.interpreter.action.TRANSLATION_FINISH_NEEDED"));
        }
        BroadcastReceiver broadcastReceiver = this.f16095L2;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                Log.m6502b("ShapePreviewTextExtractionActivity", e2.toString());
            }
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onPause() {
        Log.m6504d("ShapePreviewTextExtractionActivity", "onPause");
        super.onPause();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        SmartSelectEnv smartSelectEnv = f16087M2;
        if (smartSelectEnv != null) {
            ((SmartClipMainService) smartSelectEnv).m7631x(false);
        }
        super.onResume();
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStop() {
        Log.m6504d("ShapePreviewTextExtractionActivity", "onStop, needs to check service is alive");
        if (!((SmartClipMainService) f16087M2).m7620m()) {
            Log.m6504d("ShapePreviewTextExtractionActivity", "SmartSelect service is not recent mode");
            SmartClipMainService smartClipMainService = (SmartClipMainService) f16087M2;
            if (smartClipMainService.f15704B2.hasMessages(1)) {
                smartClipMainService.f15704B2.removeMessages(1);
            }
            smartClipMainService.f15704B2.sendEmptyMessageDelayed(1, 500L);
        }
        super.onStop();
    }
}
