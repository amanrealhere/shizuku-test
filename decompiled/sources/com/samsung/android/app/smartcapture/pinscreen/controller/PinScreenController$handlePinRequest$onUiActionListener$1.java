package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.room.C0624a0;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowState;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenSamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.ocr.AbstractC2834b;
import fj.C4745c;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p242jj.C6150b;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/pinscreen/controller/PinScreenController$handlePinRequest$onUiActionListener$1", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinScreenController$handlePinRequest$onUiActionListener$1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PinScreenController f13610a;

    public PinScreenController$handlePinRequest$onUiActionListener$1(PinScreenController pinScreenController) {
        this.f13610a = pinScreenController;
    }

    /* JADX INFO: renamed from: a */
    public final void m6967a(String uniqueId) {
        Rect thumbnailContainerRect;
        AbstractC6405j.m14278f(uniqueId, "uniqueId");
        PinScreenController pinScreenController = this.f13610a;
        boolean z9 = false;
        pinScreenController.f13606f.mo6511c("onSelectedMinimize: ".concat(uniqueId), new Object[0]);
        pinScreenController.f13594L.m6958a(true);
        Iterator it = pinScreenController.f13600Z.iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                AbstractC6405j.m14277e(next, "next(...)");
                String str = (String) next;
                if (!uniqueId.equals(str)) {
                    HashMap map = pinScreenController.f13597V1;
                    if (map == null) {
                        AbstractC6405j.m14283k("pinUiControllerMap");
                        throw null;
                    }
                    PinUiController pinUiController = (PinUiController) map.get(str);
                    HashMap map2 = pinScreenController.f13597V1;
                    if (map2 == null) {
                        AbstractC6405j.m14283k("pinUiControllerMap");
                        throw null;
                    }
                    Object obj = map2.get(uniqueId);
                    AbstractC6405j.m14275c(obj);
                    boolean zM6971d = ((PinUiController) obj).m6971d();
                    AbstractC6405j.m14275c(pinUiController);
                    boolean zM6971d2 = pinUiController.m6971d();
                    PinLoggerImpl pinLoggerImpl = pinUiController.f13615d;
                    String str2 = pinUiController.f13614c.f13777j;
                    FloatingWindowData floatingWindowData = pinUiController.f13617f;
                    pinLoggerImpl.mo6511c(str2 + " isMinimizedState: " + floatingWindowData.m6986a(), new Object[0]);
                    boolean zM6986a = floatingWindowData.m6986a();
                    if (!zM6971d && !zM6971d2 && zM6986a) {
                        thumbnailContainerRect = pinUiController.f13616e.m6949e().getThumbnailContainerRect();
                        break;
                    }
                    break;
                }
            }
            thumbnailContainerRect = null;
            break;
        }
        HashMap map3 = pinScreenController.f13597V1;
        if (map3 == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        PinUiController pinUiController2 = (PinUiController) map3.get(uniqueId);
        if (pinUiController2 != null) {
            FloatingWindowData floatingWindowData2 = pinUiController2.f13617f;
            PinWindowState pinWindowState = PinWindowState.MINIMIZED;
            floatingWindowData2.getClass();
            AbstractC6405j.m14278f(pinWindowState, "<set-?>");
            floatingWindowData2.f13757i = pinWindowState;
            FloatingWindow floatingWindow = pinUiController2.f13616e;
            TextExtractionHelper textExtractionHelper = floatingWindow.f13553o.f13529i;
            if (textExtractionHelper.f13731o) {
                FloatingWindowTextExtraction floatingWindowTextExtraction = textExtractionHelper.f13729m;
                if (floatingWindowTextExtraction != null) {
                    TextExtractionDrawHelper textExtractionDrawHelper = floatingWindowTextExtraction.f13668b;
                    AbstractC6405j.m14275c(textExtractionDrawHelper);
                    textExtractionDrawHelper.clearAllSelection();
                    TextExtractionDrawHelper textExtractionDrawHelper2 = floatingWindowTextExtraction.f13668b;
                    AbstractC6405j.m14275c(textExtractionDrawHelper2);
                    textExtractionDrawHelper2.dismissPopupMenu();
                }
                FloatingWindowTextExtraction floatingWindowTextExtraction2 = floatingWindow.f13553o.f13529i.f13729m;
                if (floatingWindowTextExtraction2 != null) {
                    FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = floatingWindowTextExtraction2.f13667a;
                    AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView);
                    floatingWindowTextExtractionCustomView.setVisibility(8);
                }
            }
            floatingWindow.m6953i(0);
            floatingWindow.m6954j();
            Point point = floatingWindowData2.f13763o;
            Rect rectM6970c = pinUiController2.m6970c();
            FrameLayout thumbFrameView = floatingWindow.m6949e().getThumbFrameView();
            FrameLayout thumbImageContainerView = floatingWindow.m6949e().getThumbImageContainerView();
            Rect rect = floatingWindow.f13563y;
            rect.set((int) thumbFrameView.getX(), (int) thumbFrameView.getY(), thumbFrameView.getWidth() + ((int) thumbFrameView.getX()), thumbFrameView.getHeight() + ((int) thumbFrameView.getY()));
            Rect rect2 = floatingWindow.f13564z;
            rect2.set(thumbImageContainerView.getLeft(), thumbImageContainerView.getTop(), thumbImageContainerView.getRight(), thumbImageContainerView.getBottom());
            floatingWindow.f13542d.m6514d(AbstractC6317a.m14164h(rect, "startCollapseAnimation mOriginalFrameViewRect: "), new Object[0]);
            if (floatingWindow.f13552n == null) {
                floatingWindow.f13552n = new PinHoverController(floatingWindow.f13539a, floatingWindow.m6949e(), floatingWindow.f13541c.f13768a, new Point(rect2.width(), rect2.height()), new FloatingWindow$startCollapseAnimation$1(floatingWindow));
            } else {
                Point point2 = new Point(rect2.width(), rect2.height());
                point2.x = point2.x;
                point2.y = point2.y;
            }
            PinUiAnimator pinUiAnimator = floatingWindow.f13544f;
            C4745c startAction = floatingWindow.f13537C;
            C0624a0 endAction = floatingWindow.f13538D;
            pinUiAnimator.getClass();
            AbstractC6405j.m14278f(startAction, "startAction");
            AbstractC6405j.m14278f(endAction, "endAction");
            ThumbnailView thumbnailView = pinUiAnimator.f13834b;
            FrameLayout thumbFrameView2 = thumbnailView.getThumbFrameView();
            Context context = pinUiAnimator.f13833a;
            int iM6997c = PinScreenUtils.m6997c(context);
            int x2 = (int) (thumbFrameView2.getX() + ((thumbFrameView2.getWidth() - iM6997c) / 2.0f));
            int y6 = (int) thumbFrameView2.getY();
            if (thumbnailContainerRect != null) {
                PinLoggerImpl pinLoggerImpl2 = pinUiAnimator.f13835c;
                StringBuilder sbM8502s = AbstractC2834b.m8502s("left: ", " top: ", " prevMinimizedPinRect: ", x2, y6);
                sbM8502s.append(thumbnailContainerRect);
                pinLoggerImpl2.mo6511c(sbM8502s.toString(), new Object[0]);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.multi_pin_ui_floating_mini_thumbnail_gap);
                int i11 = thumbnailContainerRect.right + dimensionPixelSize;
                x2 = i11 + iM6997c > rectM6970c.right ? (thumbnailContainerRect.left - dimensionPixelSize) - iM6997c : i11;
                y6 = thumbnailContainerRect.top;
                z9 = true;
            }
            int i12 = x2;
            int i13 = y6;
            SmartClipAnimator smartClipAnimator = new SmartClipAnimator(context);
            FrameLayout thumbImageContainerView2 = thumbnailView.getThumbImageContainerView();
            ImageView thumbImageView = thumbnailView.getThumbImageView();
            Rect rect3 = new Rect(i12, i13, i12 + iM6997c, iM6997c + i13);
            Log.d("SmartClipAnimator", "setCollapseChangeAnimator()");
            smartClipAnimator.m6697a(thumbFrameView2, thumbImageContainerView2, thumbImageView, rect3, point, true);
            pinUiAnimator.m7001a(smartClipAnimator, true, startAction, new C6150b(endAction, 1));
            if (z9) {
                pinUiAnimator.m7002b(i12, i13, null);
            }
            int i14 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6200f("327");
        }
    }
}
