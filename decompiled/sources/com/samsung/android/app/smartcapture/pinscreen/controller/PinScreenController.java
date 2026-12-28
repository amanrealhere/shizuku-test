package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import com.samsung.android.app.SemDualAppManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.observer.DisplayStateManager;
import com.samsung.android.app.smartcapture.pinscreen.observer.FontChangeObserver;
import com.samsung.android.app.smartcapture.pinscreen.observer.PinBroadcastReceiver;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenSamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastReason;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p127eq.C4291c;
import p196hj.C5427a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinScreenController;", "Lcom/samsung/android/app/smartcapture/baseutil/user/UserSwitchObserver$UserSwitchObserverCallback;", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinScreenController implements UserSwitchObserver.UserSwitchObserverCallback {

    /* JADX INFO: renamed from: i2 */
    public static boolean f13591i2;

    /* JADX INFO: renamed from: j2 */
    public static boolean f13592j2;

    /* JADX INFO: renamed from: H */
    public final int f13593H;

    /* JADX INFO: renamed from: L */
    public final GuideTourHelper f13594L;

    /* JADX INFO: renamed from: M */
    public int f13595M;

    /* JADX INFO: renamed from: Q */
    public final PinBroadcastReceiver f13596Q;

    /* JADX INFO: renamed from: V1 */
    public HashMap f13597V1;

    /* JADX INFO: renamed from: X */
    public final FontChangeObserver f13598X;

    /* JADX INFO: renamed from: Y */
    public final DisplayStateManager f13599Y;

    /* JADX INFO: renamed from: Z */
    public final ArrayList f13600Z;

    /* JADX INFO: renamed from: a */
    public final Context f13601a;

    /* JADX INFO: renamed from: b */
    public final Window f13602b;

    /* JADX INFO: renamed from: c */
    public final int f13603c;

    /* JADX INFO: renamed from: d */
    public final Function0 f13604d;

    /* JADX INFO: renamed from: e */
    public final Function0 f13605e;

    /* JADX INFO: renamed from: f */
    public final PinLoggerImpl f13606f;

    /* JADX INFO: renamed from: h2 */
    public final PinScreenController$computeListenerReflection$1 f13607h2;

    /* JADX INFO: renamed from: s */
    public final Object f13608s;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/PinScreenController$Companion;", "", "<init>", "()V", "TAG", "", "GESTURE_NAVIGATION_EVENT_DELAY", "", "isHomeOrRecentKeyPressed", "", "skipUpdatePinUiControllerMap", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: Type inference failed for: r2v2, types: [com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$computeListenerReflection$1] */
    public PinScreenController(Context displayContext, Window window, int i11, C5427a stopServiceCallback, C5427a notifyUiVisibleCallback) {
        AbstractC6405j.m14278f(displayContext, "displayContext");
        AbstractC6405j.m14278f(stopServiceCallback, "stopServiceCallback");
        AbstractC6405j.m14278f(notifyUiVisibleCallback, "notifyUiVisibleCallback");
        this.f13601a = displayContext;
        this.f13602b = window;
        this.f13603c = i11;
        this.f13604d = stopServiceCallback;
        this.f13605e = notifyUiVisibleCallback;
        PinLogger.f13827a.getClass();
        this.f13606f = PinLogger.Companion.m6994a("PinScreenController");
        this.f13608s = UserSwitchObserver.m6712m(this);
        this.f13593H = DeviceUtils.m6330o(displayContext);
        C4291c c4291c = new C4291c(5);
        this.f13594L = new GuideTourHelper(displayContext, window);
        this.f13595M = displayContext.getResources().getConfiguration().densityDpi;
        this.f13596Q = new PinBroadcastReceiver(displayContext, this, stopServiceCallback, c4291c);
        this.f13598X = new FontChangeObserver(displayContext, stopServiceCallback, new Handler(Looper.getMainLooper()));
        this.f13599Y = new DisplayStateManager(displayContext, i11, stopServiceCallback);
        this.f13600Z = new ArrayList(0);
        this.f13607h2 = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$computeListenerReflection$1
            @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
            /* JADX INFO: renamed from: a */
            public final void mo6601a(Object obj) {
                ReflectionContainer.m6591a().m6597h(obj);
                ReflectionContainer.m6591a().m6600k(obj);
                Region regionM6598i = ReflectionContainer.m6591a().m6598i(obj);
                if (regionM6598i != null) {
                    HashMap map = this.f13609d.f13597V1;
                    if (map == null) {
                        AbstractC6405j.m14283k("pinUiControllerMap");
                        throw null;
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        FloatingWindow floatingWindow = ((PinUiController) entry.getValue()).f13616e;
                        ThumbnailView thumbnailViewM6949e = floatingWindow.m6949e();
                        FloatingMenuController floatingMenuController = floatingWindow.f13553o;
                        regionM6598i.union(thumbnailViewM6949e.getThumbnailContainerRect());
                        PinUiController pinUiController = (PinUiController) entry.getValue();
                        Iterator it = (pinUiController.f13614c.f13773f ? C7339v.f30921a : pinUiController.f13618g.m6975b()).iterator();
                        while (it.hasNext()) {
                            regionM6598i.union((Rect) it.next());
                        }
                        PinHoverController pinHoverController = floatingWindow.f13552n;
                        if (pinHoverController != null) {
                            regionM6598i.union(pinHoverController.f13580i);
                        }
                        View view = floatingMenuController.f13527g;
                        if (view != null && view.getVisibility() == 0) {
                            Point framePosition = floatingMenuController.f13522b.getFramePosition();
                            int i12 = framePosition.x;
                            View view2 = floatingMenuController.f13527g;
                            AbstractC6405j.m14275c(view2);
                            int left = view2.getLeft() + i12;
                            int i13 = framePosition.y;
                            View view3 = floatingMenuController.f13527g;
                            AbstractC6405j.m14275c(view3);
                            int top = view3.getTop() + i13;
                            int i14 = framePosition.x;
                            View view4 = floatingMenuController.f13527g;
                            AbstractC6405j.m14275c(view4);
                            int right = view4.getRight() + i14;
                            int i15 = framePosition.y;
                            View view5 = floatingMenuController.f13527g;
                            AbstractC6405j.m14275c(view5);
                            regionM6598i.union(new Rect(left, top, right, view5.getBottom() + i15));
                        }
                    }
                }
                ReflectionContainer.m6591a().m6599j(obj, ReflectionContainer.m6591a().f13344e);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final int m6962a() {
        int i11 = Rune.f13098y0 ? 2 : 1;
        this.f13606f.mo6511c(AbstractC8471a.m17545f(i11, "maxPinWindowCount: "), new Object[0]);
        return i11;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver.UserSwitchObserverCallback
    /* JADX INFO: renamed from: b */
    public final void mo6713b(int i11) {
        int i12 = this.f13593H;
        PinLoggerImpl pinLoggerImpl = this.f13606f;
        pinLoggerImpl.mo6511c(AbstractC6317a.m14163g(i11, i12, "onForegroundProfileSwitch newProfileId: ", " mFocusedUserId: "), new Object[0]);
        if (i11 == i12 || SemDualAppManager.isDualAppId(i11) || SemDualAppManager.isDualAppId(i12)) {
            return;
        }
        pinLoggerImpl.mo6511c("Save and close pin image because of enter/exit user profile", new Object[0]);
        m6966f();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0100  */
    /* JADX INFO: renamed from: c */
    public final boolean m6963c(Bundle bundle) {
        Rect thumbnailContainerRect;
        HashMap map = this.f13597V1;
        if (map == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        PinLoggerImpl pinLoggerImpl = this.f13606f;
        pinLoggerImpl.mo6511c(AbstractC8471a.m17545f(map.size(), "Count of currently pinned window : "), new Object[0]);
        HashMap map2 = this.f13597V1;
        if (map2 == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        if (map2.size() == m6962a()) {
            pinLoggerImpl.mo6510b("handlePinRequest: maximum pin windows reached", new Object[0]);
            String string = bundle.getString("savedFilePath", "");
            AbstractC6405j.m14277e(string, "getString(...)");
            FileUtils.m6404f(string);
            ToastHelper toastHelper = ToastHelper.f13831a;
            ToastReason toastReason = ToastReason.MAX_PIN_WINDOW_REACHED;
            toastHelper.getClass();
            ToastHelper.m7000a(this.f13601a, toastReason);
            int i11 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("327", "3275");
            return false;
        }
        if (bundle.isEmpty()) {
            pinLoggerImpl.mo6510b("handlePinRequest: bundle is empty", new Object[0]);
            return false;
        }
        pinLoggerImpl.mo6511c("add new pin window", new Object[0]);
        PinScreenController$handlePinRequest$onUiActionListener$1 pinScreenController$handlePinRequest$onUiActionListener$1 = new PinScreenController$handlePinRequest$onUiActionListener$1(this);
        PinData.f13767m.getClass();
        String string2 = bundle.getString("savedFilePath", "");
        AbstractC6405j.m14277e(string2, "getString(...)");
        Rect rect = (Rect) bundle.getParcelable("cropRect", Rect.class);
        if (rect == null) {
            rect = new Rect();
        }
        boolean z9 = bundle.getBoolean("fromPreview", false);
        float f11 = bundle.getFloat("resizeScaleRate");
        SmartClipDataExtractor.WebData webData = (SmartClipDataExtractor.WebData) bundle.getParcelable("webData", SmartClipDataExtractor.WebData.class);
        boolean z11 = bundle.getBoolean("isGif", false);
        boolean z12 = bundle.getBoolean("isMultiWindow", false);
        float f12 = bundle.getFloat("startX", 0.0f);
        float f13 = bundle.getFloat("startY", 0.0f);
        String string3 = bundle.getString("topApplication", "");
        AbstractC6405j.m14277e(string3, "getString(...)");
        String string4 = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string4, "toString(...)");
        PinData pinData = new PinData();
        pinData.f13768a = string2;
        pinData.f13769b = rect;
        pinData.f13770c = z9;
        pinData.f13771d = f11;
        pinData.f13772e = webData;
        pinData.f13773f = z11;
        pinData.f13774g = z12;
        pinData.f13775h = f12;
        pinData.f13776i = f13;
        pinData.f13777j = string4;
        pinData.f13778k = string3;
        pinData.f13779l = pinScreenController$handlePinRequest$onUiActionListener$1;
        ArrayList arrayList = this.f13600Z;
        if (arrayList.isEmpty()) {
            thumbnailContainerRect = null;
        } else {
            HashMap map3 = this.f13597V1;
            if (map3 == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            PinUiController pinUiController = (PinUiController) map3.get(AbstractC7332o.m15729Q(arrayList));
            if (pinUiController == null || pinUiController.m6971d()) {
                thumbnailContainerRect = null;
            } else {
                thumbnailContainerRect = pinUiController.f13616e.m6949e().getThumbnailContainerRect();
            }
        }
        PinUiController pinUiController2 = new PinUiController(this.f13601a, this.f13602b, pinData, thumbnailContainerRect, this.f13594L);
        arrayList.add(string4);
        HashMap map4 = this.f13597V1;
        if (map4 == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        map4.put(string4, pinUiController2);
        HashMap map5 = this.f13597V1;
        if (map5 == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        if (map5.size() == m6962a()) {
            int i12 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("327", "3274");
        }
        pinLoggerImpl.mo6511c("handlePinRequest pinWindowListSize: " + arrayList.size() + " uniqueId: " + string4, new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m6964d(String str) {
        HashMap map = this.f13597V1;
        if (map == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        PinUiController pinUiController = (PinUiController) map.get(str);
        if (pinUiController != null) {
            FloatingWindow floatingWindow = pinUiController.f13616e;
            floatingWindow.f13553o.f13529i.m6982b();
            floatingWindow.m6949e().setVisibility(8);
            floatingWindow.f13553o.m6943f(8);
            FileUtils.m6404f(pinUiController.f13614c.f13768a);
        }
        if (!f13592j2) {
            HashMap map2 = this.f13597V1;
            if (map2 == null) {
                AbstractC6405j.m14283k("pinUiControllerMap");
                throw null;
            }
            map2.remove(str);
        }
        ArrayList arrayList = this.f13600Z;
        arrayList.remove(str);
        if (arrayList.isEmpty()) {
            this.f13606f.mo6511c("needToStopUiService: stopUiSupportService", new Object[0]);
            this.f13604d.invoke();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6965e() {
        HashMap map = this.f13597V1;
        if (map == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            PinUiController pinUiController = (PinUiController) ((Map.Entry) it.next()).getValue();
            FloatingWindow floatingWindow = pinUiController.f13616e;
            floatingWindow.f13553o.m6943f(4);
            floatingWindow.m6950f(true);
            if (!pinUiController.f13617f.m6986a()) {
                floatingWindow.f13553o.f13529i.m6982b();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6966f() {
        f13592j2 = true;
        HashMap map = this.f13597V1;
        if (map == null) {
            AbstractC6405j.m14283k("pinUiControllerMap");
            throw null;
        }
        for (Map.Entry entry : map.entrySet()) {
            ((PinUiController) entry.getValue()).f13620i.mo6988a();
            m6964d((String) entry.getKey());
        }
    }
}
