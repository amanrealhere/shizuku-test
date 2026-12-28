package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.baseutil.view.GifSupportedImageView;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinFileSaveTask;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowResizeMode;
import com.samsung.android.app.smartcapture.pinscreen.repository.GifFileSaveFactory;
import com.samsung.android.app.smartcapture.pinscreen.repository.ImageFileSaveFactory;
import com.samsung.android.app.smartcapture.pinscreen.repository.PinFileSaveManager;
import com.samsung.android.app.smartcapture.pinscreen.util.DisplayInfo;
import com.samsung.android.app.smartcapture.pinscreen.util.OnGuidePopVisibilityChangeListener;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.RunnableC3100c;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinUiController;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinUiController {

    /* JADX INFO: renamed from: s */
    public static final String f13611s;

    /* JADX INFO: renamed from: a */
    public final Context f13612a;

    /* JADX INFO: renamed from: b */
    public final Window f13613b;

    /* JADX INFO: renamed from: c */
    public final PinData f13614c;

    /* JADX INFO: renamed from: d */
    public final PinLoggerImpl f13615d;

    /* JADX INFO: renamed from: e */
    public final FloatingWindow f13616e;

    /* JADX INFO: renamed from: f */
    public final FloatingWindowData f13617f;

    /* JADX INFO: renamed from: g */
    public final ResizeModeController f13618g;

    /* JADX INFO: renamed from: h */
    public final PinWindowTouchHandler f13619h;

    /* JADX INFO: renamed from: i */
    public final PinFileSaveTask f13620i;

    /* JADX INFO: renamed from: j */
    public final Resources f13621j;

    /* JADX INFO: renamed from: k */
    public Point f13622k;

    /* JADX INFO: renamed from: l */
    public int f13623l;

    /* JADX INFO: renamed from: m */
    public int f13624m;

    /* JADX INFO: renamed from: n */
    public boolean f13625n;

    /* JADX INFO: renamed from: o */
    public Bitmap f13626o;

    /* JADX INFO: renamed from: p */
    public int f13627p;

    /* JADX INFO: renamed from: q */
    public boolean f13628q;

    /* JADX INFO: renamed from: r */
    public final PinUiController$onGoingOptionHandler$1 f13629r;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinUiController$Companion;", "", "<init>", "()V", "TAG", "", "LID_ABSENT", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f13611s = "PinUiController";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00de  */
    /* JADX WARN: Code duplicated, block: B:30:0x0215  */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$getPinResizeHoverListener$1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$onGoingOptionHandler$1] */
    public PinUiController(Context displayContext, Window window, PinData pinData, Rect rect, OnGuidePopVisibilityChangeListener guidePopVisibilityChangeListener) {
        Bitmap bitmapCreateScaledBitmap;
        boolean z9;
        Point pointM6992b;
        BitmapDrawable bitmapDrawable;
        Point pointM6992b2;
        AbstractC6405j.m14278f(displayContext, "displayContext");
        float f11 = pinData.f13776i;
        float f12 = pinData.f13775h;
        boolean z11 = pinData.f13770c;
        float f13 = pinData.f13771d;
        Rect cropRect = pinData.f13769b;
        AbstractC6405j.m14278f(guidePopVisibilityChangeListener, "guidePopVisibilityChangeListener");
        this.f13612a = displayContext;
        this.f13613b = window;
        this.f13614c = pinData;
        PinLogger.f13827a.getClass();
        PinLoggerImpl pinLoggerImplM6994a = PinLogger.Companion.m6994a(f13611s);
        this.f13615d = pinLoggerImplM6994a;
        FloatingWindow floatingWindow = new FloatingWindow(displayContext, window, pinData);
        this.f13616e = floatingWindow;
        FloatingWindowData floatingWindowData = new FloatingWindowData(m6970c(), floatingWindow.m6947c(true), PinScreenUtils.m6997c(displayContext));
        this.f13617f = floatingWindowData;
        ResizeModeController resizeModeController = new ResizeModeController(displayContext, floatingWindow, floatingWindowData);
        this.f13618g = resizeModeController;
        ThumbnailView thumbnailViewM6949e = floatingWindow.m6949e();
        String str = pinData.f13768a;
        this.f13619h = new PinWindowTouchHandler(displayContext, new DragDropControlUtils(displayContext, thumbnailViewM6949e, str), floatingWindow, floatingWindowData, pinData, resizeModeController);
        PinFileSaveManager.f13816a.getClass();
        boolean z12 = pinData.f13773f;
        this.f13620i = z12 ? new GifFileSaveFactory(displayContext, pinData) : new ImageFileSaveFactory(displayContext, pinData);
        Resources resources = displayContext.getResources();
        AbstractC6405j.m14277e(resources, "getResources(...)");
        this.f13621j = resources;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        this.f13622k = (displayInfo == null || (pointM6992b2 = displayInfo.m6992b()) == null) ? new Point() : pointM6992b2;
        this.f13623l = resources.getConfiguration().semMobileKeyboardCovered;
        this.f13624m = resources.getConfiguration().orientation;
        this.f13627p = -1;
        final Looper mainLooper = Looper.getMainLooper();
        this.f13629r = new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$onGoingOptionHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                AbstractC6405j.m14278f(msg, "msg");
                super.handleMessage(msg);
                removeMessages(0);
                this.f13633a.f13628q = false;
            }
        };
        if (DeviceUtils.m6341t0()) {
            this.f13627p = DeviceUtils.m6334q(displayContext);
        }
        floatingWindow.f13556r = guidePopVisibilityChangeListener;
        pinLoggerImplM6994a.mo6511c("prepareFloating", new Object[0]);
        if (str == null || str.length() == 0) {
            bitmapCreateScaledBitmap = null;
        } else {
            File file = new File(str);
            if (file.exists()) {
                pinLoggerImplM6994a.m6514d("setImageFromFile() : ".concat(str), new Object[0]);
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, (int) (bitmapDecodeFile.getWidth() * f13), (int) (bitmapDecodeFile.getHeight() * f13), true);
            } else {
                bitmapCreateScaledBitmap = null;
            }
        }
        if (bitmapCreateScaledBitmap != null) {
            floatingWindowData.f13761m = bitmapCreateScaledBitmap;
            floatingWindowData.f13763o = new Point(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight());
            if (Rune.f13098y0) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.multi_pin_ui_floating_mini_thumbnail_icon_size);
                Rect rect2 = new Rect(0, 0, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight());
                int iMin = Math.min(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight());
                Rect rect3 = new Rect();
                int i11 = iMin / 2;
                rect3.left = rect2.centerX() - i11;
                rect3.top = rect2.centerY() - i11;
                rect3.right = rect2.centerX() + i11;
                rect3.bottom = rect2.centerY() + i11;
                PinScreenUtils.f13830a.mo6511c("bitmapRect: " + rect2 + " cropSquareHeight: " + iMin + " cropRect: " + rect3 + " scaleSize: " + dimensionPixelSize, new Object[0]);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, rect3.left, rect3.top, rect3.width(), rect3.height());
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCreateBitmap, dimensionPixelSize, dimensionPixelSize, true);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                float f14 = (float) dimensionPixelSize;
                RectF rectF = new RectF(0.0f, 0.0f, f14, f14);
                canvas.drawOval(rectF, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                Rect rect4 = new Rect();
                rectF.roundOut(rect4);
                canvas.drawBitmap(bitmapCreateScaledBitmap2, rect4, rectF, paint);
                if (bitmapCreateBitmap2 != null) {
                    Resources resources2 = floatingWindow.f13543e;
                    AbstractC6405j.m14277e(resources2, "resources");
                    bitmapDrawable = new BitmapDrawable(resources2, bitmapCreateBitmap2);
                } else {
                    bitmapDrawable = null;
                }
                floatingWindow.f13548j = bitmapDrawable;
                ((ImageView) floatingWindow.f13547i.findViewById(R.id.minimized_pin_image_icon)).setImageDrawable(floatingWindow.f13548j);
            }
        }
        pinLoggerImplM6994a.mo6511c("prepareFloating: mCropRect = " + cropRect + ", mResizedBitmapSize = " + floatingWindowData.f13763o, new Object[0]);
        floatingWindow.f13555q = new PinUiController$getOnFloatingWindowTouchListener$1(this);
        floatingWindow.f13554p = new PinUiController$getOnFloatingAnimationEndListener$1(this);
        floatingWindow.f13557s = this;
        floatingWindow.f13558t = new View.OnHoverListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$getPinResizeHoverListener$1
            @Override // android.view.View.OnHoverListener
            public final boolean onHover(View view, MotionEvent event) {
                PinWindowResizeMode pinWindowResizeMode;
                PinUiController pinUiController = this.f13632a;
                FloatingWindowData floatingWindowData2 = pinUiController.f13617f;
                AbstractC6405j.m14278f(view, "view");
                AbstractC6405j.m14278f(event, "event");
                int action = event.getAction();
                if (action == 7 || action == 9) {
                    pinUiController.f13616e.m6949e().getThumbnailContainerRect();
                    floatingWindowData2.getClass();
                    pinUiController.f13618g.m6974a(event, true);
                    boolean z13 = event.isFromSource(8194) || event.isFromSource(1048584);
                    if (floatingWindowData2.f13758j != PinWindowResizeMode.TAP) {
                        if (!floatingWindowData2.m6986a() && !pinUiController.f13614c.f13773f && (pinWindowResizeMode = floatingWindowData2.f13758j) != PinWindowResizeMode.MOVE) {
                            boolean z14 = pinWindowResizeMode == PinWindowResizeMode.LEFT_BOTTOM || pinWindowResizeMode == PinWindowResizeMode.RIGHT_TOP;
                            if (!z13) {
                                PinUiController.m6969b(pinUiController, view, z14 ? R.drawable.resize_pointer_left_bottom : R.drawable.resize_pointer_right_bottom);
                                return false;
                            }
                            view.setPointerIcon(PointerIcon.getSystemIcon(pinUiController.f13612a, z14 ? 1016 : 1017));
                            pinUiController.f13625n = true;
                            return false;
                        }
                        if (pinUiController.f13625n) {
                            PinUiController.m6968a(pinUiController, view, z13);
                        }
                    }
                } else if (action == 10 && pinUiController.f13625n && !event.isFromSource(8194) && !event.isFromSource(1048584) && (event.getButtonState() & 1) == 0) {
                    PinUiController.m6968a(pinUiController, view, false);
                    return false;
                }
                return false;
            }
        };
        if (z12) {
            ThumbnailView thumbnailViewM6949e2 = floatingWindow.m6949e();
            Point pointM6999e = PinScreenUtils.m6999e(f13, cropRect);
            thumbnailViewM6949e2.getClass();
            thumbnailViewM6949e2.f13855a.mo6511c("setImageGif", new Object[0]);
            thumbnailViewM6949e2.thumbImageView.setVisibility(4);
            thumbnailViewM6949e2.thumbGifView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = thumbnailViewM6949e2.thumbGifView.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = pointM6999e.x;
            layoutParams2.height = pointM6999e.y;
            thumbnailViewM6949e2.thumbGifView.setLayoutParams(layoutParams2);
            thumbnailViewM6949e2.thumbImageView.setVisibility(8);
            thumbnailViewM6949e2.thumbGifView.setVisibility(0);
            thumbnailViewM6949e2.thumbGifView.addView(new GifSupportedImageView(thumbnailViewM6949e2.getContext(), str), new ViewGroup.LayoutParams(-1, -1));
        } else {
            floatingWindow.m6955k(floatingWindowData.f13761m);
        }
        boolean z13 = pinData.f13774g;
        Point point = floatingWindow.f13551m;
        if (z13 && z11) {
            AbstractC6405j.m14278f(cropRect, "cropRect");
            int iWidth = ((int) f12) - ((point.x - cropRect.width()) / 2);
            int iM6998d = PinScreenUtils.m6998d(displayContext, floatingWindow.m6949e(), false, true, (int) f11);
            floatingWindow.m6952h(iWidth, iM6998d);
            floatingWindow.m6957m(rect, iWidth, iM6998d);
            return;
        }
        int i12 = cropRect.left;
        int i13 = cropRect.top;
        if (z11) {
            floatingWindow.m6952h(((int) f12) - floatingWindow.f13559u, ((int) f11) - floatingWindow.f13560v);
        } else {
            floatingWindow.m6952h(i12 - floatingWindow.f13559u, i13 - floatingWindow.f13560v);
        }
        int i14 = point.x - floatingWindow.f13559u;
        DisplayInfo displayInfo2 = DisplayInfo.f13820j;
        int dimensionPixelSize2 = (((displayInfo2 == null || (pointM6992b = displayInfo2.m6992b()) == null) ? 0 : pointM6992b.x) - i14) - displayContext.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin);
        if (DeviceUtils.m6287L(displayContext) && DeviceUtils.m6294S(displayContext)) {
            z9 = false;
            dimensionPixelSize2 -= Settings.System.getInt(displayContext.getContentResolver(), "pinned_edge_width", 0);
        } else {
            z9 = false;
        }
        floatingWindow.m6957m(rect, dimensionPixelSize2, floatingWindow.m6947c(z9));
    }

    /* JADX INFO: renamed from: a */
    public static final void m6968a(PinUiController pinUiController, View view, boolean z9) {
        try {
            if (z9) {
                view.setPointerIcon(null);
            } else {
                view.semSetPointerIcon(2, PointerIcon.getSystemIcon(pinUiController.f13612a, 20001));
                Bitmap bitmap = pinUiController.f13626o;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                pinUiController.f13626o = null;
            }
            pinUiController.f13625n = false;
        } catch (Resources.NotFoundException e2) {
            pinUiController.f13615d.mo6510b("releaseCustomHoverIcon : Could not change hover icon! " + e2, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6969b(PinUiController pinUiController, View view, int i11) {
        Resources resources = pinUiController.f13621j;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.pin_resize_pointer_icon_hotspot_x);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.pin_resize_pointer_icon_hotspot_y);
        try {
            Drawable drawable = pinUiController.f13612a.getDrawable(i11);
            AbstractC6405j.m14275c(drawable);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            pinUiController.f13626o = bitmapCreateBitmap;
            AbstractC6405j.m14275c(bitmapCreateBitmap);
            view.semSetPointerIcon(2, PointerIcon.create(bitmapCreateBitmap, dimensionPixelOffset, dimensionPixelOffset2));
            pinUiController.f13625n = true;
        } catch (Resources.NotFoundException e2) {
            pinUiController.f13615d.mo6510b("setCustomHoverIcon : Could not change hover icon! " + e2, new Object[0]);
            pinUiController.f13625n = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Rect m6970c() {
        Point pointM6992b;
        Point pointM6992b2;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        int i11 = (displayInfo == null || (pointM6992b2 = displayInfo.m6992b()) == null) ? 0 : pointM6992b2.x;
        DisplayInfo displayInfo2 = DisplayInfo.f13820j;
        Rect rect = new Rect(0, 0, i11, (displayInfo2 == null || (pointM6992b = displayInfo2.m6992b()) == null) ? 0 : pointM6992b.y);
        rect.inset(DeviceUtils.m6284I(this.f13612a, WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout(), false));
        this.f13615d.mo6511c(AbstractC6317a.m14164h(rect, "getDisplayRectWithInsets displayRect: "), new Object[0]);
        return rect;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6971d() {
        String str = this.f13614c.f13777j;
        FloatingWindowData floatingWindowData = this.f13617f;
        this.f13615d.mo6511c(str + " isThumbnailMoved: " + floatingWindowData.f13765q, new Object[0]);
        return floatingWindowData.f13765q;
    }

    /* JADX INFO: renamed from: e */
    public final void m6972e(Rect rect) {
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        if (displayInfo != null) {
            Point pointM6992b = displayInfo.m6992b();
            int i11 = rect.left;
            int i12 = rect.top;
            Context context = this.f13612a;
            int iM6991a = (NavigationBarUtils.m6737c(context) && !NavigationBarUtils.m6739e(context) && DeviceUtils.m6316h(context) == 8 && NavigationBarUtils.m6736b(context) == 1) ? displayInfo.m6991a() : 0;
            int i13 = rect.left;
            FloatingWindowData floatingWindowData = this.f13617f;
            if (i13 < iM6991a) {
                i11 = iM6991a;
            } else {
                int i14 = rect.right;
                int i15 = pointM6992b.x + iM6991a;
                if (i14 > i15) {
                    i11 = i15 - floatingWindowData.f13751c;
                }
            }
            FloatingWindow floatingWindow = this.f13616e;
            int iM6947c = floatingWindow.m6947c(true);
            if (rect.top <= iM6947c) {
                i12 = iM6947c;
            } else {
                int i16 = rect.bottom;
                int i17 = pointM6992b.y;
                if (i16 > i17) {
                    i12 = i17 - floatingWindowData.f13751c;
                }
            }
            floatingWindow.m6953i(4);
            floatingWindow.m6952h(i11, i12);
            floatingWindow.m6953i(0);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6973f(Configuration configuration) {
        Point point;
        float f11;
        float f12;
        int i11;
        DisplayInfo.f13817g.getClass();
        DisplayInfo displayInfo = DisplayInfo.f13820j;
        Point pointM6992b = displayInfo != null ? displayInfo.m6992b() : null;
        if (pointM6992b == null) {
            return;
        }
        int iM6334q = DeviceUtils.m6334q(this.f13612a);
        FloatingWindowData floatingWindowData = this.f13617f;
        PointF pointF = floatingWindowData.f13753e;
        float f13 = pointF.x;
        float f14 = pointF.y;
        int i12 = this.f13623l;
        int i13 = configuration.semMobileKeyboardCovered;
        if (i12 == i13) {
            if (configuration.orientation != this.f13624m || ((i11 = this.f13627p) != -1 && i11 != iM6334q)) {
                FloatingWindow floatingWindow = this.f13616e;
                floatingWindow.m6953i(4);
                if (floatingWindowData.m6986a()) {
                    int i14 = floatingWindowData.f13751c;
                    point = new Point(i14, i14);
                } else {
                    point = floatingWindow.f13551m;
                }
                float f15 = point.x / 2.0f;
                float f16 = point.y / 2.0f;
                PointF pointF2 = floatingWindowData.f13753e;
                float f17 = (pointF2.x + f15) * pointM6992b.x;
                Point point2 = this.f13622k;
                float f18 = ((f17 / point2.x) - f15) + 0.5f;
                float f19 = ((((pointF2.y + f16) * pointM6992b.y) / point2.y) - f16) + 0.5f;
                this.f13624m = configuration.orientation;
                this.f13627p = iM6334q;
                floatingWindow.m6950f(false);
                f11 = f19;
                f12 = f18;
            }
            this.f13622k = pointM6992b;
            floatingWindowData.f13749a = m6970c();
            this.f13613b.getDecorView().post(new RunnableC3100c(this, f12, f11, configuration, 6));
        }
        this.f13623l = i13;
        f11 = f14;
        f12 = f13;
        this.f13622k = pointM6992b;
        floatingWindowData.f13749a = m6970c();
        this.f13613b.getDecorView().post(new RunnableC3100c(this, f12, f11, configuration, 6));
    }
}
