package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.DebugImageFileUtil;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableAreaDetector.ScrollAreaDetectTask;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$estimateScrollArea$1", "Ljava/lang/Runnable;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollCaptureManager$estimateScrollArea$1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ScrollCaptureManager f14990a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f14991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ScrollAreaDetectListener f14992c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ImageView f14993d;

    public ScrollCaptureManager$estimateScrollArea$1(ScrollCaptureManager scrollCaptureManager, Bitmap bitmap, ScrollAreaDetectListener scrollAreaDetectListener, ImageView imageView) {
        this.f14990a = scrollCaptureManager;
        this.f14991b = bitmap;
        this.f14992c = scrollAreaDetectListener;
        this.f14993d = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
        ScrollCaptureManager scrollCaptureManager = this.f14990a;
        if (scrollCaptureManager.m7399l()) {
            scrollCaptureManager.f14954a.mo6510b("estimateScrollArea : ScrollCaptureManager is released", new Object[0]);
            return;
        }
        Context context = scrollCaptureManager.f14966m;
        ScrollableAreaDetector scrollableAreaDetector = context != null ? new ScrollableAreaDetector(context) : null;
        C3058g c3058g = new C3058g(scrollCaptureManager, this.f14992c, this.f14993d, 10);
        if (scrollableAreaDetector != null) {
            int i11 = ScrollCaptureManager.f14942I;
            int i12 = scrollCaptureManager.f14957d;
            scrollableAreaDetector.f15005c = scrollCaptureManager.f14972s;
            scrollableAreaDetector.f15006d = c3058g;
            scrollableAreaDetector.f15007e = i11;
            scrollableAreaDetector.f15008f = i12;
            LoggerBase loggerBase = scrollableAreaDetector.f15004b;
            ScrollableViewDetector.Companion companion2 = ScrollableViewDetector.f15023d;
            Context context2 = scrollableAreaDetector.f15003a;
            ScrollInfo scrollInfoM7423d = companion2.m7424a(context2).m7423d(scrollableAreaDetector.f15005c, true);
            if (scrollInfoM7423d == null) {
                loggerBase.mo6510b("getScrollInfoFromRemoteApp : Failed to get scroll info from target app", new Object[0]);
            } else {
                ArrayList arrayList2 = scrollInfoM7423d.f15076j;
                AbstractC6405j.m14275c(arrayList2);
                if (arrayList2.isEmpty()) {
                    loggerBase.mo6510b("getScrollInfoFromRemoteApp : Scrollable candidate view is not exist", new Object[0]);
                }
            }
            Bitmap bitmap = this.f14991b;
            if (scrollInfoM7423d != null) {
                ArrayList arrayList3 = scrollInfoM7423d.f15076j;
                AbstractC6405j.m14275c(arrayList3);
                if (!arrayList3.isEmpty()) {
                    scrollableAreaDetector.f15009g = scrollInfoM7423d;
                    if (ScrollableAreaDetector.f14999n) {
                        DebugImageFileUtil.m6605c(scrollInfoM7423d.f15068b, "findOverlappedArea_scroll_info");
                        ScrollInfo scrollInfo = scrollableAreaDetector.f15009g;
                        DebugImageFileUtil.m6605c("\n" + (scrollInfo != null ? scrollInfo.f15069c : null), "findOverlappedArea_scroll_info");
                        ScrollInfo scrollInfo2 = scrollableAreaDetector.f15009g;
                        DebugImageFileUtil.m6605c("\n" + (scrollInfo2 != null ? Float.valueOf(scrollInfo2.f15072f) : null), "findOverlappedArea_scroll_info");
                        ScrollInfo scrollInfo3 = scrollableAreaDetector.f15009g;
                        DebugImageFileUtil.m6605c("\n" + (scrollInfo3 != null ? scrollInfo3.f15070d : null), "findOverlappedArea_scroll_info");
                        ScrollInfo scrollInfo4 = scrollableAreaDetector.f15009g;
                        if (scrollInfo4 != null && (arrayList = scrollInfo4.f15076j) != null) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                DebugImageFileUtil.m6605c("\n" + ((RemoteAppViewInfo) it.next()), "findOverlappedArea_scroll_info");
                            }
                        }
                    }
                    ScrollableViewDetector scrollableViewDetectorM7424a = ScrollableViewDetector.f15023d.m7424a(context2);
                    ScrollInfo scrollInfo5 = scrollableAreaDetector.f15009g;
                    AbstractC6405j.m14275c(scrollInfo5);
                    if (!scrollInfo5.f15074h && scrollableViewDetectorM7424a.m7421a(scrollInfo5.f15076j) == null) {
                        scrollableAreaDetector.new ScrollAreaDetectTask(bitmap).execute(new Void[0]);
                        return;
                    } else {
                        loggerBase.mo6510b("detectScrollArea() : Unsupported view detected. Block scroll capture to prevent abnormal operation", new Object[0]);
                        c3058g.mo7364f(new DetectionResult(null, 0, 0, null, null, bitmap, false, 0, 320));
                        return;
                    }
                }
            }
            loggerBase.mo6510b("detectScrollArea : Scroll area detection failed", new Object[0]);
            c3058g.mo7364f(new DetectionResult(null, 0, 0, null, null, bitmap, false, 0, 448));
        }
    }
}
