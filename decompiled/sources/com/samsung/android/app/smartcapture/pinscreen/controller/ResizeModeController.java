package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowResizeMode;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/ResizeModeController;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ResizeModeController {

    /* JADX INFO: renamed from: a */
    public final Context f13649a;

    /* JADX INFO: renamed from: b */
    public final FloatingWindow f13650b;

    /* JADX INFO: renamed from: c */
    public final FloatingWindowData f13651c;

    /* JADX INFO: renamed from: d */
    public final PinLoggerImpl f13652d;

    /* JADX INFO: renamed from: e */
    public int f13653e;

    /* JADX INFO: renamed from: f */
    public int f13654f;

    /* JADX INFO: renamed from: g */
    public boolean f13655g;

    /* JADX INFO: renamed from: h */
    public int f13656h;

    /* JADX INFO: renamed from: i */
    public int f13657i;

    /* JADX INFO: renamed from: j */
    public int f13658j;

    /* JADX INFO: renamed from: k */
    public int f13659k;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/ResizeModeController$Companion;", "", "<init>", "()V", "TAG", "", "TOUCH_MARGIN", "", "OUTSIDE_TOUCH_MARGIN", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ResizeModeController(Context context, FloatingWindow floatingWindow, FloatingWindowData floatingWindowData) {
        AbstractC6405j.m14278f(context, "context");
        this.f13649a = context;
        this.f13650b = floatingWindow;
        this.f13651c = floatingWindowData;
        PinLogger.f13827a.getClass();
        this.f13652d = PinLogger.Companion.m6994a("ResizeModeController");
    }

    /* JADX INFO: renamed from: a */
    public final void m6974a(MotionEvent motionEvent, boolean z9) {
        FloatingWindowData floatingWindowData = this.f13651c;
        if (floatingWindowData.f13760l || z9) {
            floatingWindowData.f13760l = false;
            PinWindowResizeMode pinWindowResizeMode = PinWindowResizeMode.LEFT_TOP;
            PinWindowResizeMode pinWindowResizeMode2 = floatingWindowData.f13758j;
            PinWindowResizeMode pinWindowResizeModeM6976c = PinWindowResizeMode.TAP;
            if (pinWindowResizeMode2 == pinWindowResizeModeM6976c && floatingWindowData.f13756h.x - motionEvent.getRawX() == 0.0f && floatingWindowData.f13756h.y - motionEvent.getRawY() == 0.0f) {
                floatingWindowData.f13760l = true;
            } else if (z9) {
                pinWindowResizeModeM6976c = m6976c((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            } else {
                Point point = floatingWindowData.f13755g;
                pinWindowResizeModeM6976c = m6976c(point.x, point.y);
            }
            this.f13652d.m6514d("calculateResizeMode current: " + floatingWindowData.f13758j + " new: " + pinWindowResizeModeM6976c, new Object[0]);
            AbstractC6405j.m14278f(pinWindowResizeModeM6976c, "<set-?>");
            floatingWindowData.f13758j = pinWindowResizeModeM6976c;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m6975b() {
        if (this.f13651c.m6986a()) {
            return C7339v.f30921a;
        }
        Rect thumbnailContainerRect = this.f13650b.m6949e().getThumbnailContainerRect();
        List<Point> listM15780j = AbstractC7333p.m15780j(new Point(thumbnailContainerRect.left, thumbnailContainerRect.top), new Point(thumbnailContainerRect.right, thumbnailContainerRect.top), new Point(thumbnailContainerRect.left, thumbnailContainerRect.bottom), new Point(thumbnailContainerRect.right, thumbnailContainerRect.bottom));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15780j, 10));
        for (Point point : listM15780j) {
            int i11 = point.x;
            int i12 = point.y;
            arrayList.add(new Rect(i11 - 20, i12 - 20, i11 + 20, i12 + 20));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final PinWindowResizeMode m6976c(int i11, int i12) {
        Rect thumbnailContainerRect = this.f13650b.m6949e().getThumbnailContainerRect();
        int i13 = thumbnailContainerRect.left;
        if (i11 <= i13 - 50 || i11 >= i13 + 50) {
            int i14 = thumbnailContainerRect.right;
            if (i11 > i14 - 50 && i11 < i14 + 50) {
                int i15 = thumbnailContainerRect.top;
                if (i12 > i15 - 50 && i12 < i15 + 50) {
                    return PinWindowResizeMode.RIGHT_TOP;
                }
                int i16 = thumbnailContainerRect.bottom;
                if (i12 > i16 - 50 && i12 < i16 + 50) {
                    return PinWindowResizeMode.RIGHT_BOTTOM;
                }
            }
        } else {
            int i17 = thumbnailContainerRect.top;
            if (i12 > i17 - 50 && i12 < i17 + 50) {
                return PinWindowResizeMode.LEFT_TOP;
            }
            int i18 = thumbnailContainerRect.bottom;
            if (i12 > i18 - 50 && i12 < i18 + 50) {
                return PinWindowResizeMode.LEFT_BOTTOM;
            }
        }
        return PinWindowResizeMode.MOVE;
    }

    /* JADX INFO: renamed from: d */
    public final void m6977d(int i11, int i12, int i13, int i14) {
        Context context = this.f13649a;
        Point pointM6332p = DeviceUtils.m6332p(context, context.getDisplay());
        FloatingWindowData floatingWindowData = this.f13651c;
        if (i11 < floatingWindowData.f13764p.x) {
            int i15 = floatingWindowData.f13751c;
            if (i11 < i15 || i12 < i15) {
                return;
            }
        } else if (i11 > pointM6332p.x || i12 > pointM6332p.y) {
            return;
        }
        Bitmap bitmap = floatingWindowData.f13762n;
        if (bitmap != null && !AbstractC6405j.m14274b(bitmap, floatingWindowData.f13761m)) {
            Bitmap bitmap2 = floatingWindowData.f13762n;
            AbstractC6405j.m14275c(bitmap2);
            bitmap2.recycle();
            floatingWindowData.f13762n = null;
        }
        Bitmap bitmap3 = floatingWindowData.f13761m;
        AbstractC6405j.m14275c(bitmap3);
        floatingWindowData.f13762n = Bitmap.createScaledBitmap(bitmap3, i11, i12, true);
        Point point = new Point(i11, i12);
        FloatingWindow floatingWindow = this.f13650b;
        Point pointM6945a = floatingWindow.m6945a(point);
        floatingWindow.m6949e().m7004a(pointM6945a.x, pointM6945a.y);
        floatingWindow.m6952h(i13, i14);
        floatingWindow.m6955k(floatingWindowData.f13762n);
        Point point2 = floatingWindowData.f13764p;
        point2.x = i11;
        point2.y = i12;
    }
}
