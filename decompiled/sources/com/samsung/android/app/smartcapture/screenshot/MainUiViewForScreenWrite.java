package com.samsung.android.app.smartcapture.screenshot;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.RunnableC0315g;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.debug.ScrollInfoView;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ScrollCaptureUtil;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.view.animation.SineInOut80;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import mh.RunnableC7272e;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0127e;
import p012ab.ViewOnTouchListenerC0203o;
import p261kb.RunnableC6343c;
import p264kj.ViewOnTouchListenerC6363a;
import p474u9.AbstractC10177l0;
import p615zj.ViewOnLongClickListenerC13143b;
import tj.ViewOnClickListenerC9802g;

/* JADX INFO: loaded from: classes.dex */
public class MainUiViewForScreenWrite extends ScrollCaptureAbstractMainUiView {

    /* JADX INFO: renamed from: P2 */
    public static final /* synthetic */ int f14706P2 = 0;

    /* JADX INFO: renamed from: H2 */
    public View f14707H2;

    /* JADX INFO: renamed from: I2 */
    public View f14708I2;

    /* JADX INFO: renamed from: J2 */
    public View f14709J2;

    /* JADX INFO: renamed from: K2 */
    public String f14710K2;

    /* JADX INFO: renamed from: L2 */
    public AlertDialog f14711L2;

    /* JADX INFO: renamed from: M2 */
    public boolean f14712M2;

    /* JADX INFO: renamed from: N2 */
    public ViewOnClickListenerC9802g f14713N2;

    /* JADX INFO: renamed from: O2 */
    public ViewOnLongClickListenerC13143b f14714O2;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite$1 */
    class C24721 implements ScrollCaptureUiAnimation.AnimationHandler {

        /* JADX INFO: renamed from: a */
        public int f14715a = 0;

        public C24721() {
        }

        @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation.AnimationHandler
        public final void onAnimationEnd() {
            int i11 = this.f14715a + 1;
            this.f14715a = i11;
            if (i11 == 1) {
                MainUiViewForScreenWrite.this.f14787a.m7368f();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m7280A() {
        Log.m6504d("MainUiViewForScreenWrite", "onClickDone");
        int iM7396i = this.f14792f.m7396i();
        HashMap map = SamsungAnalyticsUtils.f13370a;
        int i11 = iM7396i - 2;
        if (i11 <= 0) {
            i11 = 0;
        }
        SmartCaptureSamsungAnalyticsUtils.m6196b("322", "3221", String.valueOf(i11));
        String str = this.f14710K2;
        m7334k();
        this.f14710K2 = ScrollCaptureUtil.m7447a(this.f14789c, str);
        if (m7334k()) {
            setProgressVisibility(true);
            m7281B(this.f14710K2, new BitmapEncoder.Listener() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite.2
                @Override // com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder.Listener
                /* JADX INFO: renamed from: a */
                public final void mo6443a(BitmapEncoder.Transaction transaction, BitmapEncoder.Result result) {
                    MainUiViewForScreenWrite mainUiViewForScreenWrite = MainUiViewForScreenWrite.this;
                    mainUiViewForScreenWrite.setProgressVisibility(false);
                    if (result.m6444a()) {
                        String strM6445a = transaction.m6445a();
                        int i12 = MainUiViewForScreenWrite.f14706P2;
                        mainUiViewForScreenWrite.m7295z(strM6445a);
                        mainUiViewForScreenWrite.m7330c(true);
                    }
                }
            });
            return;
        }
        Log.m6504d("MainUiViewForScreenWrite", "onClickDone : There is no scroll captured image");
        String str2 = this.f14710K2;
        if (str2 == null) {
            Log.m6502b("MainUiViewForScreenWrite", "onClickDone : No default file path present!");
        } else {
            m7295z(str2);
            m7330c(true);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m7281B(final String str, final BitmapEncoder.Listener listener) {
        if (str == null) {
            Log.m6502b("MainUiViewForScreenWrite", "saveScrollCapturedImage : Dest image file path name is not present!");
            return;
        }
        BitmapEncoder bitmapEncoder = new BitmapEncoder(getContext());
        Bitmap scrollCapturedBitmap = getScrollCapturedBitmap();
        if (scrollCapturedBitmap != null) {
            bitmapEncoder.m6441a(null, str, scrollCapturedBitmap, new BitmapEncoder.Listener() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite.3
                @Override // com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder.Listener
                /* JADX INFO: renamed from: a */
                public final void mo6443a(BitmapEncoder.Transaction transaction, BitmapEncoder.Result result) {
                    boolean zM6444a = result.m6444a();
                    BitmapEncoder.Listener listener2 = listener;
                    if (!zM6444a) {
                        listener2.mo6443a(transaction, result);
                        return;
                    }
                    C2paEmbedder.m6449e(MainUiViewForScreenWrite.this.getContext(), str, C2paProvenance.SCROLL_CAPTURE, new RunnableC0127e(listener2, transaction, result, 15));
                }
            });
        } else {
            Log.m6502b("MainUiViewForScreenWrite", "saveScrollCapturedImage : Failed to get scroll captured image!");
            listener.mo6443a(null, new BitmapEncoder.Result("Failed to get scroll captured image!"));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7282C() {
        if (NavigationBarUtils.m6738d(getContext()) || DeviceUtils.m6316h(getContext()) != 1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f14709J2.getLayoutParams();
        layoutParams.height -= NavigationBarUtils.m6735a(getContext());
        this.f14709J2.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: D */
    public final void m7283D(int i11) {
        Resources resources = getResources();
        CustomToast.m6728a(this, resources.getString(i11), resources.getDimensionPixelSize(R.dimen.screen_write_toast_margin_bottom) + resources.getDimensionPixelSize(R.dimen.custom_toast_bottom_margin));
    }

    /* JADX INFO: renamed from: E */
    public final void m7284E(final boolean z9) {
        Log.m6504d("MainUiViewForScreenWrite", "startScroll :: longClick : " + z9);
        if (this.f14804s) {
            setScrollButtonEnabled(false);
            m7340u(null, z9);
        } else {
            setScrollButtonEnabled(false);
            m7332g(new ScrollAreaDetectListener() { // from class: tj.f
                @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener
                /* JADX INFO: renamed from: f */
                public final void mo7364f(DetectionResult detectionResult) {
                    int i11 = MainUiViewForScreenWrite.f14706P2;
                    MainUiViewForScreenWrite mainUiViewForScreenWrite = this.f40218a;
                    mainUiViewForScreenWrite.m7337r(detectionResult);
                    mainUiViewForScreenWrite.m7340u(detectionResult.f15048f, z9);
                }
            });
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m7285F() {
        Bitmap bitmapM6472i;
        Bitmap bitmapM7383g;
        ScrollCaptureManager scrollCaptureManager = this.f14792f;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        if (m7334k()) {
            synchronized (scrollCaptureManager) {
                bitmapM6472i = scrollCaptureManager.f14956c.m7383g(dimensionPixelSize);
            }
        } else {
            bitmapM6472i = ImageUtils.m6472i(this.f14710K2);
        }
        Bitmap bitmap = bitmapM6472i;
        if (bitmap == null) {
            return;
        }
        if (!this.f14798m2) {
            ScrollCaptureUiAnimation scrollCaptureUiAnimation = this.f14786V1;
            RevealImageView revealImageView = this.f14785Q;
            scrollCaptureUiAnimation.getClass();
            ScrollCaptureUiAnimation.m7350e(revealImageView, bitmap, false, 0, false, 0L, false);
            this.f14798m2 = true;
            return;
        }
        synchronized (scrollCaptureManager) {
            bitmapM7383g = scrollCaptureManager.f14956c.m7383g(dimensionPixelSize);
        }
        if (bitmapM7383g != null) {
            ScrollCaptureUiAnimation scrollCaptureUiAnimation2 = this.f14786V1;
            RevealImageView revealImageView2 = this.f14785Q;
            scrollCaptureUiAnimation2.getClass();
            ScrollCaptureUiAnimation.m7349c(revealImageView2, bitmap, 0, false, false);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: b */
    public final ScrollInfoView mo7286b() {
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: d */
    public final void mo7287d() {
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    public String getPreviousImageFilePath() {
        return this.f14710K2;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: i */
    public final void mo7288i(ComposeResult composeResult) {
        if (composeResult == ComposeResult.CAPTURE_FAILED) {
            m7283D(R.string.scroll_capture_not_available);
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
            return;
        }
        if (composeResult == ComposeResult.COMPOSING_BUFFER_FULL) {
            m7283D(R.string.scroll_capture_size_full);
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else if (composeResult == ComposeResult.NO_OVERLAPPED_AREA || composeResult == ComposeResult.SAME_IMAGE) {
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
        } else {
            if (composeResult == ComposeResult.SUCCESS) {
                setScrollButtonEnabled(true);
                return;
            }
            this.f14793h2 = false;
            setScrollButtonEnabled(false);
            Log.m6502b("MainUiViewForScreenWrite", "handleComposeResult : Unhandled error :" + composeResult);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: n */
    public final void mo7289n(ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener) {
        m7285F();
        if (this.f14707H2.isPressed()) {
            new Thread(new RunnableC6343c(18, this, onScrollFinishListener)).start();
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: o */
    public final boolean mo7290o(boolean z9) {
        if (z9) {
            return true;
        }
        final C24721 c24721 = new C24721();
        this.f14790d.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.b
            @Override // java.lang.Runnable
            public final void run() {
                int i11 = MainUiViewForScreenWrite.f14706P2;
                Log.m6504d("MainUiViewForScreenWrite", "hideUi");
                MainUiViewForScreenWrite mainUiViewForScreenWrite = this.f14854a;
                ScrollCaptureUiAnimation scrollCaptureUiAnimation = mainUiViewForScreenWrite.f14786V1;
                View[] viewArr = {mainUiViewForScreenWrite.f14785Q};
                scrollCaptureUiAnimation.getClass();
                ArrayList<ViewAnimationController> arrayList = new ArrayList();
                arrayList.add(new ViewAnimationController(viewArr[0]));
                for (ViewAnimationController viewAnimationController : arrayList) {
                    View view = viewAnimationController.f14847a;
                    viewAnimationController.f14848b = c24721;
                    AnimationSet animationSet = new AnimationSet(false);
                    animationSet.setDuration(150);
                    animationSet.setAnimationListener(viewAnimationController.f14849c);
                    FadeOutAnimation fadeOutAnimation = new FadeOutAnimation(1.0f, 0.0f);
                    fadeOutAnimation.setInterpolator(new SineInOut80());
                    animationSet.addAnimation(fadeOutAnimation);
                    view.clearAnimation();
                    view.startAnimation(animationSet);
                    Log.m6501a("ScrollCaptureUiAnimation", "startAnimation : Custom animation finish handler is present");
                    new Handler().postDelayed(new RunnableC2492d(4, viewAnimationController), 200);
                }
            }
        });
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Context context = getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.scroll_capture_main_screen_write, (ViewGroup) null);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        super.onAttachedToWindow();
        new ToastManager(context);
        this.f14708I2 = findViewById(R.id.capture_more_two_btn_layout);
        this.f14707H2 = findViewById(R.id.scroll_capture_more_layout_text);
        this.f14785Q = (RevealImageView) findViewById(R.id.thumb_animation_view);
        this.f14709J2 = findViewById(R.id.scroll_more_layout_bottom_margin_view);
        m7282C();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.screen_write_image_thumbnail_top_margin);
        if ((DeviceUtils.m6343u0() || DeviceUtils.m6341t0() || getResources().getConfiguration().orientation == 2) && StatusBarUtils.m6749b()) {
            dimensionPixelSize += StatusBarUtils.m6748a(getContext());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f14785Q.getLayoutParams();
        layoutParams.topMargin = dimensionPixelSize;
        this.f14785Q.setLayoutParams(layoutParams);
        setOnTouchListener(new ViewOnTouchListenerC0203o(17, this));
        this.f14785Q.setOnClickListener(new ViewOnClickListenerC9802g(this, 1));
        findViewById(R.id.progress_container).setOnTouchListener(new ViewOnTouchListenerC6363a(1));
        View viewFindViewById = findViewById(R.id.scroll_capture_more_layout_text);
        viewFindViewById.setOnClickListener(this.f14713N2);
        viewFindViewById.setOnLongClickListener(this.f14714O2);
        SepWrapper.TextView.m6669a((TextView) viewFindViewById, getContext().getColor(R.color.highlight_button_text_color));
        View viewFindViewById2 = findViewById(R.id.scroll_capture_done_layout_text);
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC9802g(this, 2));
        SepWrapper.TextView.m6669a((TextView) viewFindViewById2, getContext().getColor(R.color.highlight_button_text_color));
        m7338s(viewInflate);
        setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        if (!this.f14793h2) {
            Log.m6504d("MainUiViewForScreenWrite", "onAttachedToWindow : Scroll capture button will be disabled");
            setScrollButtonEnabled(false);
        }
        m7333h();
        ScrollCaptureManager.f14940G.getClass();
        ScrollCaptureManager.Companion.m7408a(context, 1000, 200, null);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC3093a(4, this));
        HashMap map = SamsungAnalyticsUtils.f13370a;
        SmartCaptureSamsungAnalyticsUtils.m6200f("322");
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        m7282C();
        m7285F();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AlertDialog alertDialog = this.f14711L2;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f14711L2 = null;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.onKeyUp(i11, keyEvent);
        }
        Log.m6501a("MainUiViewForScreenWrite", "onKeyUp : Back key");
        Log.m6501a("MainUiViewForScreenWrite", "showDiscardDialog");
        final Context context = getContext();
        AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.DialogAlertTheme);
        builder.setTitle((CharSequence) null);
        builder.setMessage(R.string.cancel_popup);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.samsung.android.app.smartcapture.screenshot.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                int i13 = MainUiViewForScreenWrite.f14706P2;
                if (i12 == -3) {
                    Log.m6501a("MainUiViewForScreenWrite", "showDiscardDialog : Cancel");
                    return;
                }
                final MainUiViewForScreenWrite mainUiViewForScreenWrite = this.f14856a;
                if (i12 == -2) {
                    Log.m6504d("MainUiViewForScreenWrite", "showDiscardDialog : Negative");
                    mainUiViewForScreenWrite.m7294y();
                    mainUiViewForScreenWrite.m7330c(false);
                    return;
                }
                if (i12 != -1) {
                    return;
                }
                Log.m6504d("MainUiViewForScreenWrite", "showDiscardDialog : Positive");
                String strM6280E = DeviceUtils.m6280E(mainUiViewForScreenWrite.getContext());
                long jCurrentTimeMillis = System.currentTimeMillis();
                final Context context2 = context;
                final String strM19442h = AbstractC10177l0.m19442h(CaptureUtils.m6727l(context2, true), "/", FileUtils.m6413o(jCurrentTimeMillis, strM6280E, "jpg"));
                if (mainUiViewForScreenWrite.m7334k()) {
                    mainUiViewForScreenWrite.m7281B(strM19442h, new BitmapEncoder.Listener() { // from class: com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite.4
                        @Override // com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder.Listener
                        /* JADX INFO: renamed from: a */
                        public final void mo6443a(BitmapEncoder.Transaction transaction, BitmapEncoder.Result result) {
                            boolean zM6444a = result.m6444a();
                            MainUiViewForScreenWrite mainUiViewForScreenWrite2 = MainUiViewForScreenWrite.this;
                            if (zM6444a) {
                                Uri uri = MediaUtils.f13108a;
                                MediaScannerConnection.scanFile(context2, new String[]{strM19442h}, null, null);
                                int i14 = MainUiViewForScreenWrite.f14706P2;
                                mainUiViewForScreenWrite2.m7294y();
                            }
                            mainUiViewForScreenWrite2.m7330c(false);
                        }
                    });
                    return;
                }
                File file = new File(mainUiViewForScreenWrite.f14710K2);
                if (!file.exists()) {
                    Log.m6502b("MainUiViewForScreenWrite", "showDiscardDialog : Src image file not exist! " + mainUiViewForScreenWrite.f14710K2);
                } else if (file.renameTo(new File(strM19442h))) {
                    Uri uri = MediaUtils.f13108a;
                    MediaScannerConnection.scanFile(context2, new String[]{strM19442h}, null, null);
                } else {
                    Log.m6502b("MainUiViewForScreenWrite", "showDiscardDialog : Failed to move the src file! src=" + mainUiViewForScreenWrite.f14710K2 + ", dest=" + strM19442h);
                }
                mainUiViewForScreenWrite.m7330c(false);
            }
        };
        builder.setNeutralButton(R.string.cancel, onClickListener);
        builder.setNegativeButton(R.string.discard, onClickListener);
        builder.setPositiveButton(R.string.save, onClickListener);
        AlertDialog alertDialogCreate = builder.create();
        this.f14711L2 = alertDialogCreate;
        if (alertDialogCreate == null) {
            Log.m6502b("MainUiViewForScreenWrite", "showDiscardDialog : Failed to create dialog!");
            return true;
        }
        alertDialogCreate.getWindow().setType(DeviceUtils.m6286K("SEM_TYPE_SCROLL_CAPTURE"));
        this.f14711L2.show();
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: p */
    public final void mo7291p(Intent intent) {
        super.mo7291p(intent);
        String stringExtra = intent != null ? intent.getStringExtra("capturedFilePath") : null;
        if (stringExtra == null) {
            Log.m6504d("ScrollCaptureAbstractMainUiView", "onCreate : No image file information present");
            stringExtra = AbstractC10177l0.m19442h(CaptureUtils.m6727l(getContext(), true), "/", FileUtils.m6413o(System.currentTimeMillis(), DeviceUtils.m6280E(getContext()), "jpg"));
        }
        this.f14710K2 = stringExtra;
        AbstractC0073a.m148D("onCreate : ", stringExtra, "MainUiViewForScreenWrite");
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    public void setScrollButtonEnabled(boolean z9) {
        if (!this.f14793h2) {
            z9 = false;
        }
        this.f14790d.post(new RunnableC0315g(this, 2, z9));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: w */
    public final void mo7292w() {
        this.f14790d.post(new RunnableC7272e(21, this));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView
    /* JADX INFO: renamed from: x */
    public final void mo7293x() {
        m7285F();
    }

    /* JADX INFO: renamed from: y */
    public final void m7294y() {
        if (TextUtils.isEmpty(this.f14710K2)) {
            Log.m6502b("MainUiViewForScreenWrite", "deleteTempScreenWriteImageFile : Empty temp image file path name");
            return;
        }
        File file = new File(this.f14710K2);
        if (!file.exists()) {
            Log.m6502b("MainUiViewForScreenWrite", "deleteTempScreenWriteImageFile : File not exist - " + this.f14710K2);
        } else if (file.delete()) {
            Log.m6504d("MainUiViewForScreenWrite", "deleteTempScreenWriteImageFile : Temp image file deleted - " + this.f14710K2);
        } else {
            Log.m6502b("MainUiViewForScreenWrite", "deleteTempScreenWriteImageFile : Failed to delete " + this.f14710K2);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m7295z(String str) {
        Log.m6504d("MainUiViewForScreenWrite", "launchScreenWrite : Launching screen write. File = " + str);
        Rect rect = new Rect(this.f14785Q.getEndRect());
        rect.offset(getResources().getDimensionPixelSize(R.dimen.stand_alone_thumbnail_margin_start), 0);
        Intent intent = new Intent();
        intent.setFlags(335609856);
        intent.setClassName(this.f14789c.getPackageName(), "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity");
        intent.putExtra("savepath", str);
        intent.putExtra("from", "scroll_capture");
        intent.putExtra("origin", "screenWrite");
        intent.putExtra("capturedLength", this.f14792f.m7396i());
        intent.putExtra("thumbnailBounds", rect);
        intent.putExtra("thumbnailRadius", this.f14785Q.getCornerRadius());
        if (this.f14783L != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("webData", this.f14783L);
            intent.putExtra("webData", bundle);
        }
        GlobalScreenshotParams globalScreenshotParams = this.f14794i2;
        if (globalScreenshotParams != null) {
            intent.putExtra("globalScreenshotParams", globalScreenshotParams.m6688i());
        }
        getContext().startActivity(intent);
    }
}
