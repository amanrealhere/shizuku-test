package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.room.C0624a0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowResizeMode;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowState;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.pinscreen.view.TrashBoxLayout;
import fj.C4745c;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;
import p242jj.C6150b;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinWindowTouchHandler;", "", "GestureListener", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinWindowTouchHandler {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f13634l = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13635a;

    /* JADX INFO: renamed from: b */
    public final DragDropControlUtils f13636b;

    /* JADX INFO: renamed from: c */
    public final FloatingWindow f13637c;

    /* JADX INFO: renamed from: d */
    public final FloatingWindowData f13638d;

    /* JADX INFO: renamed from: e */
    public final PinData f13639e;

    /* JADX INFO: renamed from: f */
    public final ResizeModeController f13640f;

    /* JADX INFO: renamed from: g */
    public final PinLoggerImpl f13641g;

    /* JADX INFO: renamed from: h */
    public final GestureDetector f13642h;

    /* JADX INFO: renamed from: i */
    public boolean f13643i;

    /* JADX INFO: renamed from: j */
    public final ViewOnDragListenerC2158f f13644j;

    /* JADX INFO: renamed from: k */
    public final PinWindowTouchHandler$mHandler$1 f13645k;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinWindowTouchHandler$Companion;", "", "<init>", "()V", "TAG", "", "MOVE_TIME_THRESHOLD", "", "HANDLE_MESSAGE_HIDE_FLOATING_MENU", "HANDLE_MESSAGE_SHOW_TRASH_BOX", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinWindowTouchHandler$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent e2) {
            AbstractC6405j.m14278f(e2, "e");
            PinWindowTouchHandler pinWindowTouchHandler = PinWindowTouchHandler.this;
            FloatingWindow floatingWindow = pinWindowTouchHandler.f13637c;
            floatingWindow.m6950f(true);
            if (pinWindowTouchHandler.f13638d.m6986a()) {
                return;
            }
            TextExtractionHelper textExtractionHelper = floatingWindow.f13553o.f13529i;
            if (textExtractionHelper.f13731o || textExtractionHelper.f13732p) {
                textExtractionHelper.m6982b();
                PinScreenUtils.m6996b(pinWindowTouchHandler.f13635a);
            } else if (!pinWindowTouchHandler.f13639e.f13773f && pinWindowTouchHandler.f13640f.m6976c((int) e2.getRawX(), (int) e2.getRawY()) != PinWindowResizeMode.MOVE) {
                pinWindowTouchHandler.f13641g.m6514d("onLongPress on resize corner", new Object[0]);
            } else {
                floatingWindow.f13545g.setOnDragListener(pinWindowTouchHandler.f13644j);
                pinWindowTouchHandler.f13636b.m6729a("pintoscreenUri", "image/jpeg");
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e2) {
            AbstractC6405j.m14278f(e2, "e");
            PinWindowTouchHandler pinWindowTouchHandler = PinWindowTouchHandler.this;
            FloatingWindowData floatingWindowData = pinWindowTouchHandler.f13638d;
            PinLoggerImpl pinLoggerImpl = pinWindowTouchHandler.f13641g;
            pinLoggerImpl.m6514d("onSingleTapConfirmed", new Object[0]);
            FloatingWindow floatingWindow = pinWindowTouchHandler.f13637c;
            floatingWindow.m6950f(true);
            pinLoggerImpl.m6514d(AbstractC0073a.m164p("onSingleTapConfirmed mIsOverMoveTimeThreshold: ", pinWindowTouchHandler.f13643i), new Object[0]);
            if (!pinWindowTouchHandler.f13643i) {
                if (!floatingWindowData.m6986a()) {
                    FloatingMenuController floatingMenuController = floatingWindow.f13553o;
                    View view = floatingMenuController.f13527g;
                    AbstractC6405j.m14275c(view);
                    view.post(new RunnableC0272g(29, floatingMenuController));
                    return true;
                }
                PinUiAnimator pinUiAnimator = floatingWindow.f13544f;
                if (!pinUiAnimator.f13840h) {
                    PinWindowState pinWindowState = PinWindowState.EXPANDED;
                    AbstractC6405j.m14278f(pinWindowState, "<set-?>");
                    floatingWindowData.f13757i = pinWindowState;
                    floatingWindow.m6953i(0);
                    Point point = floatingWindowData.f13763o;
                    PinHoverController pinHoverController = floatingWindow.f13552n;
                    AbstractC6405j.m14275c(pinHoverController);
                    pinHoverController.f13581j = false;
                    pinHoverController.f13579h.sendEmptyMessage(2);
                    PinHoverController pinHoverController2 = floatingWindow.f13552n;
                    AbstractC6405j.m14275c(pinHoverController2);
                    pinHoverController2.m6961c(floatingWindow.m6949e(), 20001);
                    PinLoggerImpl pinLoggerImpl2 = floatingWindow.f13542d;
                    Rect originalFrameViewRect = floatingWindow.f13563y;
                    pinLoggerImpl2.m6514d(AbstractC6317a.m14164h(originalFrameViewRect, "originalFrameViewRect: "), new Object[0]);
                    Rect originalContainerViewRect = floatingWindow.f13564z;
                    C4745c startAction = floatingWindow.f13537C;
                    C0624a0 endAction = floatingWindow.f13538D;
                    pinUiAnimator.getClass();
                    AbstractC6405j.m14278f(originalFrameViewRect, "originalFrameViewRect");
                    AbstractC6405j.m14278f(originalContainerViewRect, "originalContainerViewRect");
                    AbstractC6405j.m14278f(startAction, "startAction");
                    AbstractC6405j.m14278f(endAction, "endAction");
                    ThumbnailView thumbnailView = pinUiAnimator.f13834b;
                    FrameLayout thumbFrameView = thumbnailView.getThumbFrameView();
                    Context context = pinUiAnimator.f13833a;
                    int iWidth = ((originalFrameViewRect.width() - PinScreenUtils.m6997c(context)) / 2) + ((int) thumbFrameView.getX());
                    int y6 = (int) thumbFrameView.getY();
                    SmartClipAnimator smartClipAnimator = new SmartClipAnimator(context);
                    FrameLayout thumbImageContainerView = thumbnailView.getThumbImageContainerView();
                    ImageView thumbImageView = thumbnailView.getThumbImageView();
                    Rect rect = new Rect(iWidth, y6, originalContainerViewRect.width() + iWidth, originalContainerViewRect.height() + y6);
                    Log.d("SmartClipAnimator", "setExpandChangeAnimator()");
                    smartClipAnimator.m6697a(thumbFrameView, thumbImageContainerView, thumbImageView, rect, point, false);
                    pinUiAnimator.m7001a(smartClipAnimator, false, startAction, new C6150b(endAction, 0));
                    return true;
                }
            }
            return true;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13647a;

        static {
            int[] iArr = new int[PinWindowResizeMode.values().length];
            try {
                iArr[PinWindowResizeMode.TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PinWindowResizeMode.MOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PinWindowResizeMode.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PinWindowResizeMode.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PinWindowResizeMode.RIGHT_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PinWindowResizeMode.LEFT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f13647a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.samsung.android.app.smartcapture.pinscreen.controller.PinWindowTouchHandler$mHandler$1] */
    public PinWindowTouchHandler(Context context, DragDropControlUtils dragDropControlUtils, FloatingWindow floatingWindow, FloatingWindowData floatingWindowData, PinData pinData, ResizeModeController resizeModeController) {
        AbstractC6405j.m14278f(context, "context");
        this.f13635a = context;
        this.f13636b = dragDropControlUtils;
        this.f13637c = floatingWindow;
        this.f13638d = floatingWindowData;
        this.f13639e = pinData;
        this.f13640f = resizeModeController;
        PinLogger.f13827a.getClass();
        this.f13641g = PinLogger.Companion.m6994a("PinWindowTouchHandler");
        this.f13642h = new GestureDetector(context, new GestureListener());
        this.f13644j = new ViewOnDragListenerC2158f(2, this);
        final Looper mainLooper = Looper.getMainLooper();
        this.f13645k = new Handler(mainLooper) { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.PinWindowTouchHandler$mHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                FloatingWindow floatingWindow2 = this.f13648a.f13637c;
                AbstractC6405j.m14278f(msg, "msg");
                super.handleMessage(msg);
                int i11 = msg.what;
                if (i11 == 1001) {
                    View view = floatingWindow2.f13553o.f13527g;
                    AbstractC6405j.m14275c(view);
                    if (view.getVisibility() == 0) {
                        floatingWindow2.f13553o.m6943f(4);
                        return;
                    }
                    return;
                }
                if (i11 == 1003) {
                    TrashBoxHelper trashBoxHelper = floatingWindow2.f13546h;
                    trashBoxHelper.f13663d.m6514d("TrashBox - Show", new Object[0]);
                    TrashBoxLayout trashBoxLayout = trashBoxHelper.f13664e;
                    if (trashBoxLayout == null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    trashBoxLayout.m7005a(true);
                    Rect rect = trashBoxHelper.f13665f;
                    if (rect == null) {
                        AbstractC6405j.m14283k("trashBoxPosition");
                        throw null;
                    }
                    TrashBoxLayout trashBoxLayout2 = trashBoxHelper.f13664e;
                    if (trashBoxLayout2 == null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    rect.left = trashBoxLayout2.getTrashBoxLocation().x;
                    Rect rect2 = trashBoxHelper.f13665f;
                    if (rect2 == null) {
                        AbstractC6405j.m14283k("trashBoxPosition");
                        throw null;
                    }
                    TrashBoxLayout trashBoxLayout3 = trashBoxHelper.f13664e;
                    if (trashBoxLayout3 == null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    rect2.top = trashBoxLayout3.getTrashBoxLocation().y;
                    Rect rect3 = trashBoxHelper.f13665f;
                    if (rect3 == null) {
                        AbstractC6405j.m14283k("trashBoxPosition");
                        throw null;
                    }
                    int i12 = rect3.left;
                    TrashBoxLayout trashBoxLayout4 = trashBoxHelper.f13664e;
                    if (trashBoxLayout4 == null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    rect3.right = trashBoxLayout4.getTrashButtonWidth() + i12;
                    Rect rect4 = trashBoxHelper.f13665f;
                    if (rect4 == null) {
                        AbstractC6405j.m14283k("trashBoxPosition");
                        throw null;
                    }
                    int i13 = rect4.top;
                    TrashBoxLayout trashBoxLayout5 = trashBoxHelper.f13664e;
                    if (trashBoxLayout5 != null) {
                        rect4.bottom = trashBoxLayout5.getTrashButtonHeight() + i13;
                    } else {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                }
            }
        };
    }
}
