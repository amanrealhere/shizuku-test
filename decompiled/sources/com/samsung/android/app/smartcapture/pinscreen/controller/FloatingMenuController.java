package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.room.C0624a0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.DisplayInfo;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenSamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import fj.C4744b;
import fj.RunnableC4750h;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p139f5.RunnableC4570b0;
import p242jj.RunnableC6149a;
import p242jj.RunnableC6151c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/FloatingMenuController;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FloatingMenuController {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f13520m = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13521a;

    /* JADX INFO: renamed from: b */
    public final ThumbnailView f13522b;

    /* JADX INFO: renamed from: c */
    public final PinData f13523c;

    /* JADX INFO: renamed from: d */
    public final PinUiAnimator f13524d;

    /* JADX INFO: renamed from: e */
    public final PinHoverController f13525e;

    /* JADX INFO: renamed from: f */
    public final PinLoggerImpl f13526f;

    /* JADX INFO: renamed from: g */
    public final View f13527g;

    /* JADX INFO: renamed from: h */
    public final Resources f13528h;

    /* JADX INFO: renamed from: i */
    public final TextExtractionHelper f13529i;

    /* JADX INFO: renamed from: j */
    public final boolean f13530j;

    /* JADX INFO: renamed from: k */
    public boolean f13531k;

    /* JADX INFO: renamed from: l */
    public final FloatingMenuController$onGoingOptionHandler$1 f13532l;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/FloatingMenuController$Companion;", "", "<init>", "()V", "LEFT_TOP", "", "LEFT_BOTTOM", "RIGHT_TOP", "RIGHT_BOTTOM", "EMPTY_SPACE", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController$onGoingOptionHandler$1] */
    public FloatingMenuController(Context context, ThumbnailView thumbnailView, PinData pinData, PinUiAnimator pinUiAnimator, PinHoverController pinHoverController) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        this.f13521a = context;
        this.f13522b = thumbnailView;
        this.f13523c = pinData;
        this.f13524d = pinUiAnimator;
        this.f13525e = pinHoverController;
        PinLogger.f13827a.getClass();
        this.f13526f = PinLogger.Companion.m6994a("FloatingMenuController");
        this.f13528h = context.getResources();
        this.f13530j = DeviceUtils.m6311e0(context);
        final Looper mainLooper = Looper.getMainLooper();
        this.f13532l = new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController$onGoingOptionHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                AbstractC6405j.m14278f(msg, "msg");
                super.handleMessage(msg);
                removeMessages(0);
                this.f13533a.f13531k = false;
            }
        };
        C0624a0 c0624a0 = new C0624a0(28, this);
        C4744b c4744b = new C4744b(this, 0);
        this.f13527g = thumbnailView.findViewById(R.id.floating_menu_container);
        m6938a();
        View view = this.f13527g;
        AbstractC6405j.m14275c(view);
        view.setVisibility(4);
        this.f13529i = new TextExtractionHelper(context, pinData, thumbnailView, c4744b, c0624a0);
    }

    /* JADX INFO: renamed from: a */
    public final void m6938a() {
        View view = this.f13527g;
        AbstractC6405j.m14275c(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pin_ui_floating_menu_save_button);
        if (linearLayout != null) {
            ViewHelper.m6754a(linearLayout);
            final int i11 = 0;
            linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: fj.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ FloatingMenuController f23106b;

                {
                    this.f23106b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i12 = i11;
                    FloatingMenuController floatingMenuController = this.f23106b;
                    switch (i12) {
                        case 0:
                            int i13 = FloatingMenuController.f13520m;
                            AbstractC6405j.m14275c(view2);
                            floatingMenuController.m6941d(view2);
                            break;
                        case 1:
                            int i14 = FloatingMenuController.f13520m;
                            if (floatingMenuController.m6939b()) {
                                TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
                                if (textExtractionHelper.f13732p) {
                                    textExtractionHelper.m6982b();
                                }
                                int i15 = PinScreenSamsungAnalyticsUtil.f13829a;
                                SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3262");
                                PinData pinData = floatingMenuController.f13523c;
                                pinData.f13779l.m6967a(pinData.f13777j);
                            }
                            break;
                        default:
                            int i16 = FloatingMenuController.f13520m;
                            floatingMenuController.m6940c();
                            break;
                    }
                }
            });
        }
        AbstractC6405j.m14275c(view);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.pin_ui_floating_menu_mini_button);
        if (linearLayout2 != null) {
            ViewHelper.m6754a(linearLayout2);
            final int i12 = 1;
            linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: fj.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ FloatingMenuController f23106b;

                {
                    this.f23106b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i13 = i12;
                    FloatingMenuController floatingMenuController = this.f23106b;
                    switch (i13) {
                        case 0:
                            int i14 = FloatingMenuController.f13520m;
                            AbstractC6405j.m14275c(view2);
                            floatingMenuController.m6941d(view2);
                            break;
                        case 1:
                            int i15 = FloatingMenuController.f13520m;
                            if (floatingMenuController.m6939b()) {
                                TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
                                if (textExtractionHelper.f13732p) {
                                    textExtractionHelper.m6982b();
                                }
                                int i16 = PinScreenSamsungAnalyticsUtil.f13829a;
                                SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3262");
                                PinData pinData = floatingMenuController.f13523c;
                                pinData.f13779l.m6967a(pinData.f13777j);
                            }
                            break;
                        default:
                            int i17 = FloatingMenuController.f13520m;
                            floatingMenuController.m6940c();
                            break;
                    }
                }
            });
        }
        AbstractC6405j.m14275c(view);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.pin_ui_floating_menu_close_button);
        if (linearLayout3 != null) {
            ViewHelper.m6754a(linearLayout3);
            final int i13 = 2;
            linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: fj.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ FloatingMenuController f23106b;

                {
                    this.f23106b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i14 = i13;
                    FloatingMenuController floatingMenuController = this.f23106b;
                    switch (i14) {
                        case 0:
                            int i15 = FloatingMenuController.f13520m;
                            AbstractC6405j.m14275c(view2);
                            floatingMenuController.m6941d(view2);
                            break;
                        case 1:
                            int i16 = FloatingMenuController.f13520m;
                            if (floatingMenuController.m6939b()) {
                                TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
                                if (textExtractionHelper.f13732p) {
                                    textExtractionHelper.m6982b();
                                }
                                int i17 = PinScreenSamsungAnalyticsUtil.f13829a;
                                SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3262");
                                PinData pinData = floatingMenuController.f13523c;
                                pinData.f13779l.m6967a(pinData.f13777j);
                            }
                            break;
                        default:
                            int i18 = FloatingMenuController.f13520m;
                            floatingMenuController.m6940c();
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6939b() {
        if (this.f13531k) {
            return false;
        }
        this.f13531k = true;
        sendEmptyMessageDelayed(0, 500L);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m6940c() {
        if (m6939b()) {
            TextExtractionHelper textExtractionHelper = this.f13529i;
            if (textExtractionHelper.f13732p) {
                textExtractionHelper.m6982b();
            }
            PinScreenUtils.m6996b(this.f13521a);
            final C4744b c4744b = new C4744b(this, 2);
            final PinUiAnimator pinUiAnimator = this.f13524d;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(pinUiAnimator.f13833a, R.anim.floating_menu_hide_scale_alpha_ani);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.vi.PinUiAnimator$startCloseAnimation$1
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    int i11 = PinScreenSamsungAnalyticsUtil.f13829a;
                    SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3263");
                    pinUiAnimator.f13834b.setVisibility(8);
                    c4744b.invoke();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    PinUiAnimator pinUiAnimator2 = pinUiAnimator;
                    PinScreenUtils.m6995a(pinUiAnimator2.f13833a, pinUiAnimator2.f13834b, false);
                }
            });
            animationLoadAnimation.setInterpolator(new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f));
            pinUiAnimator.f13834b.startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6941d(View view) {
        View viewFindViewById;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (m6939b()) {
            int i11 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3261");
            int id2 = view.getId();
            if (id2 == R.id.pin_hover_menu_save_button) {
                PinHoverController pinHoverController = this.f13525e;
                ViewGroup viewGroup3 = (pinHoverController == null || (viewGroup2 = pinHoverController.f13578g) == null) ? null : (ViewGroup) viewGroup2.findViewById(R.id.pin_hover_content);
                viewFindViewById = (pinHoverController == null || (viewGroup = pinHoverController.f13578g) == null) ? null : viewGroup.findViewById(R.id.pin_hover_progress_dialog);
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
            } else {
                viewFindViewById = id2 == R.id.pin_ui_floating_menu_save_button ? this.f13522b.findViewById(R.id.progress_dialog_pin) : null;
            }
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            PinScreenUtils.m6996b(this.f13521a);
            PinData pinData = this.f13523c;
            PinScreenController$handlePinRequest$onUiActionListener$1 pinScreenController$handlePinRequest$onUiActionListener$1 = pinData.f13779l;
            String uniqueId = pinData.f13777j;
            pinScreenController$handlePinRequest$onUiActionListener$1.getClass();
            AbstractC6405j.m14278f(uniqueId, "uniqueId");
            PinScreenController pinScreenController = pinScreenController$handlePinRequest$onUiActionListener$1.f13610a;
            pinScreenController.f13606f.mo6511c("onSelectedSave: ".concat(uniqueId), new Object[0]);
            HashMap map = pinScreenController.f13597V1;
            if (map == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            PinUiController pinUiController = (PinUiController) map.get(uniqueId);
            if (pinUiController == null || pinUiController.f13628q) {
                return;
            }
            pinUiController.f13628q = true;
            pinUiController.f13629r.sendEmptyMessageDelayed(0, 1000L);
            pinScreenController.f13594L.m6958a(true);
            pinUiController.f13620i.mo6988a();
            pinScreenController.m6964d(uniqueId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX INFO: renamed from: e */
    public final void m6942e() {
        int i11;
        char c11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        if (displayInfo == null) {
            return;
        }
        ThumbnailView thumbnailView = this.f13522b;
        FrameLayout thumbFrameView = thumbnailView.getThumbFrameView();
        FrameLayout thumbImageContainerView = thumbnailView.getThumbImageContainerView();
        Point framePosition = thumbnailView.getFramePosition();
        int width = thumbFrameView.getWidth() / 2;
        Resources resources = this.f13528h;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_border);
        int i21 = framePosition.x + width;
        int height = thumbFrameView.getHeight() + framePosition.y;
        Point pointM6992b = displayInfo.m6992b();
        Rect rectM6328n = DeviceUtils.m6328n(this.f13521a, pointM6992b.x, pointM6992b.y, false, false);
        int width2 = thumbImageContainerView.getWidth();
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_width);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
        int i22 = -dimensionPixelSize;
        TextExtractionHelper textExtractionHelper = this.f13529i;
        textExtractionHelper.f13735s = false;
        int i23 = width2 / 2;
        if (i23 < dimensionPixelSize2) {
            i22 = dimensionPixelSize2 - i23;
            i11 = i22 + dimensionPixelSize;
        } else {
            i11 = 0;
        }
        int iM6993c = displayInfo.m6993c();
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_offset_bottom_margin_when_overlapping);
        int i24 = rectM6328n.right;
        int i25 = i11;
        if (i21 > i24 / 2) {
            int i26 = rectM6328n.bottom;
            if (height > i26) {
                if (framePosition.y < iM6993c) {
                    textExtractionHelper.f13735s = true;
                    i16 = dimensionPixelSize3 + dimensionPixelSize4;
                    if (height - i16 > i26) {
                        i18 = i16;
                        c11 = 3;
                        i16 = 0;
                    } else {
                        c11 = 4;
                        i18 = 0;
                    }
                } else {
                    c11 = 3;
                }
                i19 = i21 + width;
                if (i19 - i22 > i24) {
                    i17 = (i19 - i24) + dimensionPixelSize;
                    i12 = i18;
                } else {
                    i12 = i18;
                    i17 = i25;
                }
            } else {
                c11 = 4;
            }
            i16 = 0;
            i18 = 0;
            i19 = i21 + width;
            if (i19 - i22 > i24) {
                i17 = (i19 - i24) + dimensionPixelSize;
                i12 = i18;
            } else {
                i12 = i18;
                i17 = i25;
            }
        } else {
            int i27 = rectM6328n.bottom;
            if (height > i27) {
                if (framePosition.y < iM6993c) {
                    textExtractionHelper.f13735s = true;
                    int i28 = dimensionPixelSize3 + dimensionPixelSize4;
                    if (height - i28 > i27) {
                        c11 = 1;
                        i12 = i28;
                        i13 = 0;
                    } else {
                        i13 = i28;
                        c11 = 2;
                        i12 = 0;
                    }
                } else {
                    c11 = 1;
                }
                i14 = (i21 - width) + i22;
                i15 = rectM6328n.left;
                if (i14 < i15) {
                    i17 = i15 + ((dimensionPixelSize + width) - i21);
                    i16 = i13;
                } else {
                    i16 = i13;
                    i17 = i25;
                }
            } else {
                c11 = 2;
            }
            i12 = 0;
            i13 = 0;
            i14 = (i21 - width) + i22;
            i15 = rectM6328n.left;
            if (i14 < i15) {
                i17 = i15 + ((dimensionPixelSize + width) - i21);
                i16 = i13;
            } else {
                i16 = i13;
                i17 = i25;
            }
        }
        View view = this.f13527g;
        AbstractC6405j.m14275c(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        AbstractC6405j.m14275c(view);
        ViewGroup.LayoutParams layoutParams3 = view.findViewById(R.id.view_for_blur_background).getLayoutParams();
        AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        AbstractC6405j.m14275c(view);
        ViewGroup.LayoutParams layoutParams5 = view.findViewById(R.id.pin_ui_floating_menu_view).getLayoutParams();
        AbstractC6405j.m14276d(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        if (!textExtractionHelper.f13733q && textExtractionHelper.f13730n.getVisibility() != 0) {
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_width);
            View viewFindViewById = thumbnailView.findViewById(R.id.floating_menu_container);
            ViewGroup.LayoutParams layoutParams7 = viewFindViewById.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams7, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) layoutParams7;
            layoutParams8.width = dimensionPixelSize5;
            viewFindViewById.setLayoutParams(layoutParams8);
        }
        boolean z9 = this.f13530j;
        if (c11 == 1) {
            layoutParams2.gravity = 51;
            if (!textExtractionHelper.f13733q) {
                layoutParams4.gravity = 8388611;
                layoutParams6.gravity = 8388611;
            }
            if (z9) {
                layoutParams2.setMarginEnd(i17);
            } else {
                layoutParams2.setMarginStart(i17);
            }
        } else if (c11 == 2) {
            layoutParams2.gravity = 83;
            if (!textExtractionHelper.f13733q) {
                layoutParams4.gravity = 8388611;
                layoutParams6.gravity = 8388611;
            }
            if (z9) {
                layoutParams2.setMarginEnd(i17);
            } else {
                layoutParams2.setMarginStart(i17);
            }
        } else if (c11 == 3) {
            layoutParams2.gravity = 53;
            layoutParams4.gravity = 8388613;
            layoutParams6.gravity = 8388613;
            if (z9) {
                layoutParams2.setMarginStart(i17);
            } else {
                layoutParams2.setMarginEnd(i17);
            }
        } else if (c11 == 4) {
            layoutParams2.gravity = 85;
            layoutParams4.gravity = 8388613;
            layoutParams6.gravity = 8388613;
            if (z9) {
                layoutParams2.setMarginStart(i17);
            } else {
                layoutParams2.setMarginEnd(i17);
            }
        }
        layoutParams2.topMargin = i12;
        layoutParams2.bottomMargin = i16;
        AbstractC6405j.m14275c(view);
        view.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: f */
    public final void m6943f(int i11) {
        View view = this.f13527g;
        AbstractC6405j.m14275c(view);
        view.post(new RunnableC4570b0(i11, 1, this));
    }

    /* JADX INFO: renamed from: g */
    public final void m6944g(int i11, boolean z9) {
        PinUiAnimator pinUiAnimator = this.f13524d;
        PathInterpolator pathInterpolator = pinUiAnimator.f13838f;
        int i12 = pinUiAnimator.f13837e;
        Context context = pinUiAnimator.f13833a;
        float f11 = pinUiAnimator.f13836d;
        int i13 = 0;
        this.f13526f.m6514d("setMenuViewVisibility visibility: " + i11 + " forced: " + z9, new Object[0]);
        if (!z9) {
            View view = this.f13527g;
            AbstractC6405j.m14275c(view);
            if (view.getAnimation() != null) {
                AbstractC6405j.m14275c(view);
                if (!view.getAnimation().hasEnded()) {
                    return;
                }
            }
        }
        ThumbnailView thumbnailView = this.f13522b;
        if (i11 != 0) {
            AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
            View viewFindViewById = thumbnailView.findViewById(R.id.floating_menu_container);
            AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
            viewFindViewById.animate().alpha(0.0f).scaleX(f11).scaleY(f11).setDuration(i12).setInterpolator(pathInterpolator).withEndAction(new RunnableC6149a(viewFindViewById, 0)).start();
            PinScreenUtils.m6995a(context, thumbnailView, false);
            return;
        }
        C4744b c4744b = new C4744b(this, 1);
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        View viewFindViewById2 = thumbnailView.findViewById(R.id.floating_menu_container);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        viewFindViewById2.setScaleX(f11);
        viewFindViewById2.setScaleY(f11);
        viewFindViewById2.setAlpha(0.0f);
        viewFindViewById2.setVisibility(0);
        viewFindViewById2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(i12).setInterpolator(pathInterpolator).withStartAction(new RunnableC4750h(11, c4744b)).withEndAction(new RunnableC6151c(i13, pinUiAnimator, thumbnailView, !(SmartCaptureSettingsUtils.m6695a(context, 0, "accessibility_reduce_transparency") == 1))).start();
        int i14 = PinScreenSamsungAnalyticsUtil.f13829a;
        SmartCaptureSamsungAnalyticsUtils.m6200f("326");
    }
}
