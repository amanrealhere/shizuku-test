package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7277j;
import mh.RunnableC7278k;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/LiveGestureRouter;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LiveGestureRouter {

    /* JADX INFO: renamed from: a */
    public final List f11406a;

    /* JADX INFO: renamed from: b */
    public LiveGestureHandler f11407b;

    public LiveGestureRouter(List list) {
        this.f11406a = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m5826a() {
        LiveGestureHandler liveGestureHandler = this.f11407b;
        if (liveGestureHandler != null) {
            ScrollGestureHandler scrollGestureHandler = (ScrollGestureHandler) liveGestureHandler;
            LiveScrollCallback liveScrollCallback = scrollGestureHandler.f11473d;
            if (scrollGestureHandler.f11478i == ScrollGestureHandler.Phase.SCROLLING) {
                if (scrollGestureHandler.f11475f) {
                    ScrollInjector scrollInjector = scrollGestureHandler.f11471b;
                    List points = scrollGestureHandler.f11488s;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    AbstractC6405j.m14278f(points, "points");
                    Handler handler = scrollInjector.f11509l;
                    if (handler != null) {
                        handler.post(new RunnableC7278k(scrollInjector, points, jUptimeMillis, 2));
                    }
                } else {
                    ScrollInjector scrollInjector2 = scrollGestureHandler.f11471b;
                    float f11 = scrollGestureHandler.f11479j;
                    float f12 = scrollGestureHandler.f11480k;
                    float f13 = scrollGestureHandler.f11481l;
                    float f14 = scrollGestureHandler.f11482m;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    Handler handler2 = scrollInjector2.f11509l;
                    if (handler2 != null) {
                        handler2.post(new RunnableC7277j(scrollInjector2, f11, f12, f13, f14, jUptimeMillis2, 0));
                    }
                }
                if (scrollGestureHandler.f11469C) {
                    liveScrollCallback.mo5612b(scrollGestureHandler.f11486q);
                }
                liveScrollCallback.mo5611a(true);
            }
            scrollGestureHandler.f11478i = ScrollGestureHandler.Phase.IDLE;
            scrollGestureHandler.f11485p = false;
            scrollGestureHandler.f11487r = 0.0f;
            scrollGestureHandler.f11488s = C7339v.f30921a;
            scrollGestureHandler.f11493x = 0.0f;
            scrollGestureHandler.f11494y = 0.0f;
            scrollGestureHandler.f11495z = 0.0f;
            scrollGestureHandler.f11489t = -1;
            scrollGestureHandler.f11490u = -1;
            scrollGestureHandler.f11491v = 0.0f;
            scrollGestureHandler.f11492w = 0.0f;
        }
        this.f11407b = null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5827b(MotionEvent motionEvent) {
        LiveGestureHandler liveGestureHandler = this.f11407b;
        if (liveGestureHandler != null) {
            ScrollGestureHandler scrollGestureHandler = (ScrollGestureHandler) liveGestureHandler;
            boolean zM5866h = scrollGestureHandler.m5866h(motionEvent);
            if (!scrollGestureHandler.m5863e()) {
                this.f11407b = null;
            }
            return zM5866h;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            return false;
        }
        for (LiveGestureHandler liveGestureHandler2 : this.f11406a) {
            ScrollGestureHandler scrollGestureHandler2 = (ScrollGestureHandler) liveGestureHandler2;
            scrollGestureHandler2.getClass();
            if (scrollGestureHandler2.f11478i == ScrollGestureHandler.Phase.IDLE && motionEvent.getPointerCount() >= scrollGestureHandler2.f11470a) {
                this.f11407b = liveGestureHandler2;
                boolean zM5866h2 = scrollGestureHandler2.m5866h(motionEvent);
                if (!scrollGestureHandler2.m5863e()) {
                    this.f11407b = null;
                }
                return zM5866h2;
            }
        }
        return false;
    }
}
