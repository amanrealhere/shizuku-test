package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.room.C0624a0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.DisplayInfo;
import com.samsung.android.app.smartcapture.pinscreen.util.OnGuidePopVisibilityChangeListener;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.ocr.AbstractC2834b;
import fj.C4745c;
import fj.RunnableC4746d;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/FloatingWindow;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FloatingWindow {

    /* JADX INFO: renamed from: E */
    public static final /* synthetic */ int f13534E = 0;

    /* JADX INFO: renamed from: A */
    public final FloatingWindow$requestNewPositionHandler$1 f13535A;

    /* JADX INFO: renamed from: B */
    public final FloatingWindow$onFloatingViewTouchListener$1 f13536B;

    /* JADX INFO: renamed from: C */
    public final C4745c f13537C;

    /* JADX INFO: renamed from: D */
    public final C0624a0 f13538D;

    /* JADX INFO: renamed from: a */
    public final Context f13539a;

    /* JADX INFO: renamed from: b */
    public final Window f13540b;

    /* JADX INFO: renamed from: c */
    public final PinData f13541c;

    /* JADX INFO: renamed from: d */
    public final PinLoggerImpl f13542d;

    /* JADX INFO: renamed from: e */
    public final Resources f13543e;

    /* JADX INFO: renamed from: f */
    public final PinUiAnimator f13544f;

    /* JADX INFO: renamed from: g */
    public final View f13545g;

    /* JADX INFO: renamed from: h */
    public final TrashBoxHelper f13546h;

    /* JADX INFO: renamed from: i */
    public final View f13547i;

    /* JADX INFO: renamed from: j */
    public BitmapDrawable f13548j;

    /* JADX INFO: renamed from: k */
    public BitmapDrawable f13549k;

    /* JADX INFO: renamed from: l */
    public final C6866o f13550l;

    /* JADX INFO: renamed from: m */
    public final Point f13551m;

    /* JADX INFO: renamed from: n */
    public PinHoverController f13552n;

    /* JADX INFO: renamed from: o */
    public final FloatingMenuController f13553o;

    /* JADX INFO: renamed from: p */
    public PinUiController$getOnFloatingAnimationEndListener$1 f13554p;

    /* JADX INFO: renamed from: q */
    public PinUiController$getOnFloatingWindowTouchListener$1 f13555q;

    /* JADX INFO: renamed from: r */
    public OnGuidePopVisibilityChangeListener f13556r;

    /* JADX INFO: renamed from: s */
    public PinUiController f13557s;

    /* JADX INFO: renamed from: t */
    public PinUiController$getPinResizeHoverListener$1 f13558t;

    /* JADX INFO: renamed from: u */
    public int f13559u;

    /* JADX INFO: renamed from: v */
    public int f13560v;

    /* JADX INFO: renamed from: w */
    public boolean f13561w;

    /* JADX INFO: renamed from: x */
    public Locale f13562x;

    /* JADX INFO: renamed from: y */
    public final Rect f13563y;

    /* JADX INFO: renamed from: z */
    public final Rect f13564z;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/FloatingWindow$Companion;", "", "<init>", "()V", "TAG", "", "HANDLE_MESSAGE_REQUEST_NEW_POSITION", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: Type inference failed for: r4v0, types: [com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow$requestNewPositionHandler$1] */
    public FloatingWindow(Context displayContext, Window window, PinData pinData) {
        AbstractC6405j.m14278f(displayContext, "displayContext");
        this.f13539a = displayContext;
        this.f13540b = window;
        this.f13541c = pinData;
        PinLogger.f13827a.getClass();
        this.f13542d = PinLogger.Companion.m6994a("FloatingWindow");
        Resources resources = displayContext.getResources();
        this.f13543e = resources;
        View decorView = window.getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        this.f13545g = decorView;
        TrashBoxHelper trashBoxHelper = new TrashBoxHelper(displayContext, window, pinData);
        this.f13546h = trashBoxHelper;
        int i11 = 0;
        this.f13550l = AbstractC11248pe.m20529b(new C4745c(this, i11));
        this.f13563y = new Rect();
        this.f13564z = new Rect();
        final Looper mainLooper = Looper.getMainLooper();
        this.f13535A = new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow$requestNewPositionHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Point pointM6992b;
                AbstractC6405j.m14278f(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1001) {
                    FloatingWindow floatingWindow = this.f13566a;
                    PinUiController$getOnFloatingAnimationEndListener$1 pinUiController$getOnFloatingAnimationEndListener$1 = floatingWindow.f13554p;
                    if (pinUiController$getOnFloatingAnimationEndListener$1 == null) {
                        AbstractC6405j.m14283k("onFloatingAnimationEndListener");
                        throw null;
                    }
                    Rect frameRect = floatingWindow.m6949e().getFrameRect();
                    AbstractC6405j.m14278f(frameRect, "frameRect");
                    PinUiController pinUiController = pinUiController$getOnFloatingAnimationEndListener$1.f13630a;
                    FloatingWindowData floatingWindowData = pinUiController.f13617f;
                    FloatingWindow floatingWindow2 = pinUiController.f13616e;
                    pinUiController.f13615d.m6514d("onFloatingAnimationEnd : " + frameRect + " isMinimizedState = " + floatingWindowData.m6986a(), new Object[0]);
                    FloatingMenuController floatingMenuController = floatingWindow2.f13553o;
                    FloatingMenuController floatingMenuController2 = floatingWindow2.f13553o;
                    floatingMenuController.m6942e();
                    floatingWindowData.m6987b(floatingWindow2.m6948d());
                    floatingWindow2.m6949e().post(new RunnableC4746d(floatingWindow2, 1));
                    if (floatingWindowData.m6986a()) {
                        DisplayInfo.f13817g.getClass();
                        DisplayInfo displayInfo = DisplayInfo.f13820j;
                        if (displayInfo == null || (pointM6992b = displayInfo.m6992b()) == null || new Rect(0, 0, pointM6992b.x, pointM6992b.y).contains(frameRect)) {
                            return;
                        }
                        pinUiController.m6972e(frameRect);
                        return;
                    }
                    if (floatingWindow2.m6951g()) {
                        floatingWindow2.m6956l();
                        return;
                    }
                    if (floatingMenuController2.f13529i.f13731o) {
                        floatingMenuController2.m6943f(0);
                        FloatingWindowTextExtraction floatingWindowTextExtraction = floatingMenuController2.f13529i.f13729m;
                        if (floatingWindowTextExtraction != null) {
                            FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = floatingWindowTextExtraction.f13667a;
                            AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView);
                            floatingWindowTextExtractionCustomView.setVisibility(0);
                        }
                    }
                }
            }
        };
        this.f13536B = new FloatingWindow$onFloatingViewTouchListener$1(this);
        this.f13562x = resources.getConfiguration().getLocales().get(0);
        PinUiAnimator pinUiAnimator = new PinUiAnimator(displayContext, m6949e());
        this.f13544f = pinUiAnimator;
        this.f13553o = new FloatingMenuController(displayContext, m6949e(), pinData, pinUiAnimator, this.f13552n);
        window.getDecorView().postDelayed(new RunnableC4746d(this, i11), pinData.f13774g ? 100 : 0);
        trashBoxHelper.m6979b(pinData.f13770c);
        WindowInsetsController insetsController = window.getInsetsController();
        if (insetsController != null) {
            insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        }
        View viewFindViewById = m6949e().findViewById(R.id.minimized_pin_image_layout);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f13547i = viewFindViewById;
        viewFindViewById.setContentDescription(resources.getString(R.string.minimize, resources.getString(R.string.preview_pin)));
        ViewHelper.m6754a(viewFindViewById);
        this.f13561w = DeviceUtils.m6321j0(displayContext);
        window.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: fj.e
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i12) {
                Rect rect;
                if (i12 != 0) {
                    int i13 = FloatingWindow.f13534E;
                    return;
                }
                PinUiController pinUiController = this.f23113a.f13557s;
                if (pinUiController == null) {
                    AbstractC6405j.m14283k("onSystemUiVisibilityChangeListener");
                    throw null;
                }
                FloatingWindowData floatingWindowData = pinUiController.f13617f;
                Context context = pinUiController.f13612a;
                if (floatingWindowData.m6986a()) {
                    DisplayInfo.f13817g.getClass();
                    DisplayInfo displayInfo = DisplayInfo.f13820j;
                    if (displayInfo != null) {
                        int iM6316h = DeviceUtils.m6316h(context);
                        Point pointM6992b = displayInfo.m6992b();
                        Point pointM6948d = pinUiController.f13616e.m6948d();
                        int i14 = pointM6948d.x;
                        int i15 = pointM6948d.y;
                        int i16 = floatingWindowData.f13751c;
                        Rect rect2 = new Rect(i14, i15, i14 + i16, i16 + i15);
                        if (NavigationBarUtils.m6737c(context) && iM6316h == 8 && NavigationBarUtils.m6736b(context) == 1) {
                            int iM6991a = displayInfo.m6991a();
                            rect = new Rect(iM6991a, 0, pointM6992b.x + iM6991a, pointM6992b.y);
                        } else {
                            rect = new Rect(0, 0, pointM6992b.x, pointM6992b.y);
                        }
                        if (rect.contains(rect2)) {
                            return;
                        }
                        pinUiController.m6972e(rect2);
                    }
                }
            }
        });
        Point pointM6945a = m6945a(PinScreenUtils.m6999e(pinData.f13771d, pinData.f13769b));
        this.f13551m = pointM6945a;
        m6949e().m7004a(pointM6945a.x, pointM6945a.y);
        this.f13537C = new C4745c(this, 1);
        this.f13538D = new C0624a0(29, this);
    }

    /* JADX INFO: renamed from: a */
    public final Point m6945a(Point point) {
        Point point2 = new Point();
        Resources resources = this.f13543e;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_border);
        int i11 = point.x;
        int i12 = dimensionPixelSize3 * 2;
        int i13 = i11 + i12;
        int i14 = point.y + i12;
        if (i11 >= m6946b()) {
            point2.x = i13;
        } else {
            int i15 = dimensionPixelSize + dimensionPixelSize4;
            point2.x = i15 * 2;
            this.f13559u = i15 - (i13 / 2);
        }
        this.f13560v = dimensionPixelSize2;
        point2.y = (dimensionPixelSize2 * 2) + i14;
        this.f13542d.m6514d("calculateThumbnailViewSize: " + point2, new Object[0]);
        return point2;
    }

    /* JADX INFO: renamed from: b */
    public final int m6946b() {
        Resources resources = this.f13543e;
        return ((resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_width) + resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_border)) - resources.getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding)) * 2;
    }

    /* JADX INFO: renamed from: c */
    public final int m6947c(boolean z9) {
        return PinScreenUtils.m6998d(this.f13539a, m6949e(), z9, false, 0);
    }

    /* JADX INFO: renamed from: d */
    public final Point m6948d() {
        return m6949e().getFramePosition();
    }

    /* JADX INFO: renamed from: e */
    public final ThumbnailView m6949e() {
        return (ThumbnailView) this.f13550l.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final void m6950f(boolean z9) {
        OnGuidePopVisibilityChangeListener onGuidePopVisibilityChangeListener = this.f13556r;
        if (onGuidePopVisibilityChangeListener != null) {
            ((GuideTourHelper) onGuidePopVisibilityChangeListener).m6958a(z9);
        } else {
            AbstractC6405j.m14283k("onGuidePopVisibilityChangeListener");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c4, code lost:
    
        if (r2.height() <= r0.m6992b().y) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c8, code lost:
    
        if (r2.top <= r12) goto L53;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6951g() {
        int iM6947c;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        if (displayInfo != null) {
            Rect frameRect = m6949e().getFrameRect();
            Point point = new Point(frameRect.centerX(), frameRect.centerY());
            Context context = this.f13539a;
            int iM6736b = NavigationBarUtils.m6736b(context);
            this.f13542d.m6514d("centerPoint: " + point, new Object[0]);
            if ((iM6736b == 1 || iM6736b == 2) && NavigationBarUtils.m6737c(context) && !NavigationBarUtils.m6739e(context)) {
                int i11 = point.x;
                int i12 = displayInfo.m6992b().x;
                DisplayInfo displayInfo2 = DisplayInfo.f13820j;
                if (displayInfo2 != null) {
                    boolean z9 = iM6736b == 1 ? false : false;
                    boolean z11 = iM6736b != 2 ? i11 > i12 : i11 > i12 - displayInfo2.m6991a();
                    if (!z9 && !z11) {
                    }
                }
                iM6947c = m6947c(false);
                if (frameRect.top >= iM6947c) {
                    if (iM6736b == 0) {
                    }
                }
            } else {
                int i13 = point.x;
                if (i13 >= 0 && i13 <= displayInfo.m6992b().x) {
                    iM6947c = m6947c(false);
                    if (frameRect.top >= iM6947c) {
                        if (iM6736b == 0) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m6952h(int i11, int i12) {
        Point point = new Point(i11, i12);
        m6949e().getRootView().bringToFront();
        m6949e().setFramePosition(point);
    }

    /* JADX INFO: renamed from: i */
    public final void m6953i(int i11) {
        PinUiAnimator pinUiAnimator = this.f13544f;
        this.f13542d.mo6511c("setDecorViewVisibility visibility: " + i11 + " + isAnimating: " + pinUiAnimator.f13840h, new Object[0]);
        if (pinUiAnimator.f13840h) {
            return;
        }
        this.f13540b.getDecorView().setVisibility(i11);
    }

    /* JADX INFO: renamed from: j */
    public final void m6954j() {
        FloatingMenuController floatingMenuController = this.f13553o;
        TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
        View view = floatingMenuController.f13527g;
        AbstractC6405j.m14275c(view);
        view.setVisibility(4);
        if (textExtractionHelper.f13733q) {
            textExtractionHelper.f13730n.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6955k(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable;
        if (bitmap != null) {
            Resources resources = this.f13539a.getApplicationContext().getResources();
            AbstractC6405j.m14277e(resources, "getResources(...)");
            bitmapDrawable = new BitmapDrawable(resources, bitmap);
        } else {
            bitmapDrawable = null;
        }
        this.f13549k = bitmapDrawable;
        m6949e().setImageBitmap(this.f13549k);
    }

    /* JADX INFO: renamed from: l */
    public final void m6956l() {
        int iM6947c = m6947c(false);
        final C4745c c4745c = new C4745c(this, 3);
        final PinUiAnimator pinUiAnimator = this.f13544f;
        ThumbnailView thumbnailView = pinUiAnimator.f13834b;
        Context context = pinUiAnimator.f13833a;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        if (displayInfo != null) {
            Rect rectM6328n = DeviceUtils.m6328n(context, displayInfo.m6992b().x, displayInfo.m6992b().y, false, false);
            Point point = new Point(rectM6328n.width(), rectM6328n.height());
            Rect frameRect = thumbnailView.getFrameRect();
            Point point2 = new Point(frameRect.left, frameRect.top);
            Point point3 = new Point(frameRect.centerX(), frameRect.centerY());
            pinUiAnimator.f13835c.m6514d("centerPoint: " + point3, new Object[0]);
            if (DeviceUtils.m6316h(context) == 8 && NavigationBarUtils.m6737c(context) && !NavigationBarUtils.m6739e(context) && NavigationBarUtils.m6736b(context) == 1) {
                int iM6991a = displayInfo.m6991a();
                int i11 = point3.x;
                if (i11 < iM6991a) {
                    point2.x = iM6991a - (frameRect.width() / 2);
                } else {
                    int i12 = point.x;
                    if (i11 > i12) {
                        point2.x = i12 - (frameRect.width() / 2);
                    }
                }
            } else {
                int i13 = point3.x;
                if (i13 < 0) {
                    point2.x = -(frameRect.width() / 2);
                } else {
                    int i14 = point.x;
                    if (i13 > i14) {
                        point2.x = i14 - (frameRect.width() / 2);
                    }
                }
            }
            if (frameRect.top < iM6947c) {
                point2.y = iM6947c;
            } else {
                int i15 = point3.y;
                int i16 = point.y;
                if (i15 > i16) {
                    int iHeight = i16 - (frameRect.height() / 2);
                    point2.y = iHeight;
                    if (iHeight < iM6947c) {
                        point2.y = iM6947c;
                    }
                }
            }
            SmartClipAnimator smartClipAnimator = pinUiAnimator.f13839g;
            if (smartClipAnimator != null) {
                smartClipAnimator.m6698b(thumbnailView.getThumbFrameView());
            }
            SmartClipAnimator smartClipAnimator2 = new SmartClipAnimator(context);
            pinUiAnimator.f13839g = smartClipAnimator2;
            smartClipAnimator2.m6700d(thumbnailView.getThumbFrameView(), point2.x, point2.y);
            SmartClipAnimator smartClipAnimator3 = pinUiAnimator.f13839g;
            AbstractC6405j.m14275c(smartClipAnimator3);
            smartClipAnimator3.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.vi.PinUiAnimator$startInAreaAnimation$1$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    pinUiAnimator.f13840h = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    c4745c.invoke();
                    pinUiAnimator.f13840h = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    pinUiAnimator.f13840h = true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m6957m(Rect rect, int i11, int i12) {
        if (rect != null) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("destX: ", " destY: ", " prevPinWindowRect: ", i11, i12);
            sbM8502s.append(rect);
            this.f13542d.mo6511c(sbM8502s.toString(), new Object[0]);
            PinLoggerImpl pinLoggerImpl = PinScreenUtils.f13830a;
            Context context = this.f13539a;
            AbstractC6405j.m14278f(context, "context");
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.multi_pin_ui_floating_pinned_thumbnail_gap);
            i11 -= dimensionPixelSize;
            i12 += dimensionPixelSize;
        }
        this.f13544f.m7002b(i11, i12, new C4745c(this, 2));
    }
}
