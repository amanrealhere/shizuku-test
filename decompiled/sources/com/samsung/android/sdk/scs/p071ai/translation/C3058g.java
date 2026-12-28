package com.samsung.android.sdk.scs.p071ai.translation;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bd.C1118n;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.settings.AboutSamsungCaptureActivity;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.window.KeyboardVisibilityHandler;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.util.SaveScreenshotUtil;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotNotification;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.setting.SettingsLargeScreenModeHelper;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureComposer;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableAreaDetector;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import mn.C7288c;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p021ay.C0940y;
import p083d4.C3890k1;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p131ey.InterfaceC4424w0;
import p271kx.C6455o;
import p301m3.C7141d;
import p305m7.C7224m;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p399qn.C8598d;
import p491v.RunnableC10523f1;
import p526wg.C11449a;
import p556xn.AbstractC12036b;
import p602z2.C12972h;
import p602z2.C12977m;
import p602z2.InterfaceC12973i;
import p606z6.EnumC13044k;
import p606z6.RunnableC13056q;
import p606z6.RunnableC13058r;
import p610zc.C13109m;
import p610zc.C13113q;
import sn.AbstractC9469j;
import sn.C9463d;
import sn.C9470k;
import su.AbstractC9534h;
import tj.RunnableC9803h;
import tn.InterfaceC9812c;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.translation.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3058g implements OnCompleteListener, ImageFileManager.PrepareListener, PermissionManager.ResultHandler, InterfaceC3894m, InterfaceC9812c, ScrollAreaDetectListener, InterfaceC12973i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18459a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18460b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18461c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18462d;

    public /* synthetic */ C3058g(Object obj, Object obj2, Object obj3, int i11) {
        this.f18459a = i11;
        this.f18460b = obj;
        this.f18461c = obj2;
        this.f18462d = obj3;
    }

    @Override // com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager.ResultHandler
    /* JADX INFO: renamed from: a */
    public void mo7038a(boolean z9, boolean z11) {
        ScreenRecorderService screenRecorderService = (ScreenRecorderService) this.f18460b;
        String str = (String) this.f18461c;
        Context context = (Context) this.f18462d;
        int i11 = ScreenRecorderService.f13990c;
        Log.m7178d("ScreenRecorderService", "onStartCommand: onPermissionResult, hasPermission is " + z9);
        if (z9) {
            screenRecorderService.f13992b.m7024m(str);
        } else {
            if (PermissionManager.m7067c(context)) {
                return;
            }
            Log.m7176b("ScreenRecorderService", "onStartCommand : Permission acquire failed");
            screenRecorderService.stopSelf();
        }
    }

    @Override // tn.InterfaceC9812c
    /* JADX INFO: renamed from: b */
    public void mo5192b(TreeMap treeMap, InputStream inputStream) {
        C7568f c7568f;
        C9463d c9463d = (C9463d) this.f18460b;
        Map map = (Map) this.f18461c;
        C13113q c13113q = (C13113q) this.f18462d;
        c9463d.getClass();
        if (Integer.parseInt((String) ((List) treeMap.get("HTTP_STATUS")).get(0)) == 200) {
            C13113q c13113q2 = (C13113q) new C6455o(inputStream).m14355l(C13113q.class);
            c9463d.f38894b.m2768c(new C8598d(c13113q2, 1));
            AbstractC9469j.f38908a.f38924k2.accept(c13113q2.m22587A("dvcId").mo3828t());
            C13109m c13109mM22588B = c13113q2.m22588B("tokens");
            for (int i11 = 0; i11 < c13109mM22588B.f48316a.size(); i11++) {
                C13113q c13113qM3825q = c13109mM22588B.m22585w(i11).m3825q();
                String strMo3828t = c13113qM3825q.m22587A("type").mo3828t();
                String str = "Bearer " + c13113qM3825q.m22587A("accessToken").mo3828t();
                long jMo3827s = (c13113qM3825q.m22587A("expiresIn").mo3827s() * 1000) + System.currentTimeMillis();
                switch (c9463d.f38899g) {
                    case 0:
                        if ("device".equals(strMo3828t)) {
                            C9470k c9470k = AbstractC9469j.f38908a;
                            c9470k.f38919e.accept(str);
                            c9470k.f38920f.accept(Long.valueOf(jMo3827s));
                        }
                        break;
                    default:
                        if ("device".equals(strMo3828t)) {
                            C9470k c9470k2 = AbstractC9469j.f38908a;
                            c9470k2.f38919e.accept(str);
                            c9470k2.f38920f.accept(Long.valueOf(jMo3827s));
                        } else if ("user".equals(strMo3828t)) {
                            C9470k c9470k3 = AbstractC9469j.f38908a;
                            c9470k3.f38917c.accept(str);
                            c9470k3.f38918d.accept(Long.valueOf(jMo3827s));
                        }
                        break;
                }
            }
            switch (c9463d.f38899g) {
                case 0:
                    break;
                default:
                    C7288c c7288c = AbstractC9469j.f38908a.f38925s;
                    try {
                        try {
                            c7568f = new C7568f(AbstractC12036b.m21474a(MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(((String) map.get("x-sc-uid")).getBytes(StandardCharsets.UTF_8))));
                        } catch (NoSuchAlgorithmException e2) {
                            throw new IllegalArgumentException(e2);
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
                    }
                    c7288c.accept((String) c7568f.f31666d);
                    break;
            }
            C13113q c13113qM22589C = c13113q.m22589C("app");
            switch (c9463d.f38899g) {
                case 1:
                    c9463d.m18611c(c13113qM22589C);
                    C1118n c1118n = c13113qM22589C.f48318a;
                    if (c1118n.containsKey("e2eeType")) {
                        AbstractC9469j.f38908a.f38912Q.accept(c13113qM22589C.m22587A("e2eeType").mo3828t());
                    }
                    if (c1118n.containsKey("pushes")) {
                        AbstractC9469j.f38908a.f38911M.accept(c13113qM22589C.m22588B("pushes").toString());
                    }
                    break;
                default:
                    c9463d.m18611c(c13113qM22589C);
                    break;
            }
            C13113q c13113qM22589C2 = c13113q.m22589C("device");
            C9470k c9470k4 = AbstractC9469j.f38908a;
            c9470k4.f38913V1.accept(c13113qM22589C2.m22587A("osVersion").mo3828t());
            c9470k4.f38921h2.accept(c13113qM22589C2.m22587A("alias").mo3828t());
            c9470k4.f38922i2.accept(c13113qM22589C2.m22587A("platformVersion").mo3828t());
            c9470k4.f38923j2.accept(c13113qM22589C2.m22587A("countryCode").mo3828t());
            C1118n c1118n2 = c13113qM22589C2.f48318a;
            if (c1118n2.containsKey("simMcc")) {
                c9470k4.f38915Y.accept(c13113qM22589C2.m22587A("simMcc").mo3828t());
            }
            if (c1118n2.containsKey("simMnc")) {
                c9470k4.f38916Z.accept(c13113qM22589C2.m22587A("simMnc").mo3828t());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p602z2.InterfaceC12973i
    /* JADX INFO: renamed from: c */
    public Object mo2799c(C12972h c12972h) {
        switch (this.f18459a) {
            case 11:
                CoroutineContext coroutineContext = (CoroutineContext) this.f18460b;
                CoroutineStart coroutineStart = (CoroutineStart) this.f18461c;
                ?? r11 = (AbstractC9534h) this.f18462d;
                RunnableC10523f1 runnableC10523f1 = new RunnableC10523f1(15, (Job) coroutineContext.mo2090U(C0940y.f3999b));
                EnumC13044k enumC13044k = EnumC13044k.INSTANCE;
                C12977m c12977m = c12972h.f47975c;
                if (c12977m != null) {
                    c12977m.addListener(runnableC10523f1, enumC13044k);
                }
                return AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(coroutineContext), null, coroutineStart, new C7224m((Function2) r11, c12972h, (Continuation) null), 1);
            default:
                Executor executor = (Executor) this.f18460b;
                String str = (String) this.f18461c;
                Function0 function0 = (Function0) this.f18462d;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                RunnableC13056q runnableC13056q = new RunnableC13056q(atomicBoolean, 0);
                EnumC13044k enumC13044k2 = EnumC13044k.INSTANCE;
                C12977m c12977m2 = c12972h.f47975c;
                if (c12977m2 != null) {
                    c12977m2.addListener(runnableC13056q, enumC13044k2);
                }
                executor.execute(new RunnableC13058r(atomicBoolean, c12972h, function0, 0));
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0260  */
    @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener
    /* JADX INFO: renamed from: f */
    public void mo7364f(DetectionResult detectionResult) {
        Rect rect;
        Rect rect2;
        Rect rect3;
        Context context;
        Resources resources;
        Object next;
        final ScrollCaptureManager scrollCaptureManager = (ScrollCaptureManager) this.f18460b;
        ScrollAreaDetectListener scrollAreaDetectListener = (ScrollAreaDetectListener) this.f18461c;
        final ImageView imageView = (ImageView) this.f18462d;
        ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
        if (!scrollCaptureManager.m7399l()) {
            scrollCaptureManager.f14975v = detectionResult.f15045c;
            scrollCaptureManager.f14976w = detectionResult.f15051i;
            boolean z9 = detectionResult.f15044b == 1;
            scrollCaptureManager.f14977x = z9;
            scrollCaptureManager.f14978y = false;
            scrollCaptureManager.f14979z = false;
            if (z9) {
                scrollCaptureManager.f14974u = true;
            }
            scrollCaptureManager.f14968o = detectionResult.f15043a;
            ScrollInfo scrollInfo = detectionResult.f15047e;
            scrollCaptureManager.f14963j = scrollInfo != null ? scrollInfo.f15072f : 1.0f;
            if (!DeviceUtils.m6307c0(scrollCaptureManager.f14966m) || DeviceUtils.m6309d0(scrollCaptureManager.f14966m)) {
                Rect rect4 = scrollCaptureManager.f14968o;
                if (rect4 != null) {
                    Point pointM6350y = DeviceUtils.m6350y(scrollCaptureManager.f14966m);
                    if (rect4.height() < pointM6350y.y * 0.85f && rect4.height() >= pointM6350y.y * 0.75f) {
                        scrollCaptureManager.f14959f = 0.6f;
                    } else if (rect4.height() < pointM6350y.y * 0.75f) {
                        scrollCaptureManager.f14959f = 0.5f;
                    }
                }
            } else {
                scrollCaptureManager.f14959f = 0.5f;
            }
            RemoteAppViewInfo remoteAppViewInfo = detectionResult.f15046d;
            ScrollInfo scrollInfo2 = detectionResult.f15047e;
            if (scrollInfo2 != null) {
                String str = scrollInfo2.f15068b;
                synchronized (scrollCaptureManager) {
                    ScrollCaptureManager.f14941H = str;
                }
                scrollCaptureManager.f14970q = scrollInfo2.f15073g;
                ScrollableAreaDetector.f14998m.getClass();
                scrollCaptureManager.f14951D = AbstractC7332o.m15710A(ScrollableAreaDetector.f15000o, scrollInfo2.f15068b) || scrollInfo2.f15075i;
                ScrollCaptureComposer scrollCaptureComposer = scrollCaptureManager.f14956c;
                scrollCaptureManager.m7398k();
                scrollCaptureComposer.getClass();
            }
            if (remoteAppViewInfo != null && remoteAppViewInfo.f15061b != null) {
                scrollCaptureManager.f14969p = remoteAppViewInfo.f15060a;
                scrollCaptureManager.f14950C = ScrollCaptureUtils.f13372b.contains(remoteAppViewInfo.f15062c.get(0));
                scrollCaptureManager.f14952E = remoteAppViewInfo.f15064e;
                LoggerBase loggerBase = scrollCaptureManager.f14954a;
                float f11 = remoteAppViewInfo.f15065f;
                Rect rect5 = remoteAppViewInfo.f15061b;
                AbstractC6405j.m14275c(rect5);
                loggerBase.mo6511c("web view initial : scrollY = " + f11 + " viewTop = " + rect5.top, new Object[0]);
                float f12 = remoteAppViewInfo.f15065f;
                Rect rect6 = remoteAppViewInfo.f15061b;
                AbstractC6405j.m14275c(rect6);
                scrollCaptureManager.f14953F = f12 - ((float) rect6.top);
            }
            int i11 = detectionResult.f15044b;
            LoggerBase loggerBase2 = scrollCaptureManager.f14954a;
            Rect rect7 = scrollCaptureManager.f14968o;
            if (rect7 != null && i11 == 3 && AbstractC7332o.m15710A(ScrollCaptureManager.f14946M, scrollCaptureManager.m7398k()) && scrollCaptureManager.f14963j == 1.0f && scrollInfo2 != null && (context = scrollCaptureManager.f14966m) != null && (resources = context.getResources()) != null) {
                int iHeight = (int) ((rect7.height() * scrollCaptureManager.m7395h(scrollCaptureManager.m7398k(), 2, scrollCaptureManager.f14959f)) / scrollCaptureManager.m7397j());
                int iCenterX = rect7.centerX() - resources.getDimensionPixelSize(R.dimen.scroll_capture_drag_position_offsetX);
                int iCenterY = rect7.centerY() + iHeight;
                ArrayList arrayList = scrollInfo2.f15079m;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((Rect) obj).contains(iCenterX, iCenterY)) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i12 = ((Rect) next).top;
                        do {
                            Object next2 = it.next();
                            int i13 = ((Rect) next2).top;
                            if (i12 > i13) {
                                i12 = i13;
                                next = next2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Rect rect8 = (Rect) next;
                if (rect8 != null) {
                    int i14 = rect8.top;
                    if (i14 - rect7.top < ScrollCaptureManager.f14942I) {
                        loggerBase2.mo6511c("excludeSmallViewOnDragStart : Keep scroll area " + rect7 + ". Area above small view " + rect8 + " is too small", new Object[0]);
                    } else {
                        int i15 = rect7.bottom;
                        StringBuilder sbM8502s = AbstractC2834b.m8502s("excludeSmallViewOnDragStart : Drag start (", ArcCommonLog.TAG_COMMA, ") is on small view ", iCenterX, iCenterY);
                        sbM8502s.append(rect8);
                        sbM8502s.append(". Scroll area bottom ");
                        sbM8502s.append(i15);
                        sbM8502s.append(" -> ");
                        sbM8502s.append(i14);
                        loggerBase2.mo6511c(sbM8502s.toString(), new Object[0]);
                        rect7.bottom = rect8.top;
                    }
                }
            }
            if (remoteAppViewInfo != null && scrollInfo2 != null && (rect = scrollInfo2.f15070d) != null) {
                scrollCaptureManager.f14954a.mo6511c("onScrollAreaDetected : Visible display frame = " + scrollInfo2.f15071e + " / WindowRect = " + rect, new Object[0]);
                Rect rect9 = scrollInfo2.f15071e;
                if (rect9 != null) {
                    Rect rect10 = scrollInfo2.f15070d;
                    AbstractC6405j.m14275c(rect10);
                    if (!rect10.contains(rect9) || rect9.left < 0 || rect9.top < 0) {
                        scrollCaptureManager.f14954a.mo6510b("onScrollAreaDetected : Invalid visible display frame!", new Object[0]);
                        rect2 = null;
                        scrollInfo2.f15071e = null;
                    } else {
                        rect2 = null;
                    }
                } else {
                    rect2 = null;
                }
                int i16 = scrollCaptureManager.f14965l;
                if (i16 == 1) {
                    Rect rectM7431b = remoteAppViewInfo.m7431b(scrollInfo2.f15070d);
                    synchronized (scrollCaptureManager) {
                        scrollCaptureManager.f14956c.m7386j(rectM7431b);
                    }
                } else if (i16 != 2) {
                    if (scrollInfo2.f15071e != null) {
                        rect3 = new Rect(scrollInfo2.f15071e);
                        rect3.top = 0;
                    } else {
                        rect3 = rect2;
                    }
                    synchronized (scrollCaptureManager) {
                        scrollCaptureManager.f14956c.m7386j(rect3);
                    }
                } else {
                    Rect rect11 = scrollInfo2.f15071e;
                    synchronized (scrollCaptureManager) {
                        scrollCaptureManager.f14956c.m7386j(rect11);
                    }
                }
            }
            scrollAreaDetectListener.mo7364f(detectionResult);
        }
        scrollCaptureManager.f14967n.postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager$estimateScrollArea$1$run$scrollAreaDetectHandler$1$2
            @Override // java.lang.Runnable
            public final void run() {
                ScrollCaptureManager.Companion companion2 = ScrollCaptureManager.f14940G;
                scrollCaptureManager.m7406s(imageView, null);
            }
        }, 50L);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap) throws RemoteException {
        Pair pair;
        Display displayM6353b;
        int i11 = this.f18459a;
        Object obj = this.f18462d;
        Object obj2 = this.f18461c;
        Object obj3 = this.f18460b;
        switch (i11) {
            case 1:
                Context context = (Context) obj3;
                ImageFileManager imageFileManager = (ImageFileManager) obj2;
                C11449a c11449a = (C11449a) obj;
                SaveScreenshotUtil saveScreenshotUtil = SaveScreenshotUtil.f12453a;
                CapturePluginManager.f12885a.getClass();
                if (!CapturePluginManager.m6222b(context, "doNotCopyImageToClipboard")) {
                    CaptureUtils.m6722g(context, str, true);
                }
                new ScreenshotNotification(context).m6547c(null, MediaUtils.m6431a(str), str, 5758, false, new ArrayList());
                Iterator it = imageFileManager.f13143a.iterator();
                while (it.hasNext()) {
                    ((FileSaveTask) it.next()).mo6460c();
                }
                c11449a.invoke();
                break;
            case 7:
                BixbyResponseServiceManager bixbyResponseServiceManager = (BixbyResponseServiceManager) obj3;
                String str2 = (String) obj2;
                Message message = (Message) obj;
                Context context2 = bixbyResponseServiceManager.f10212a;
                Uri uriM6434d = MediaUtils.m6434d(context2, new File(str));
                if (uriM6434d != null) {
                    context2.grantUriPermission(str2, uriM6434d, 3);
                }
                message.obj = uriM6434d;
                Messenger messenger = bixbyResponseServiceManager.f10215d;
                if (messenger != null) {
                    messenger.send(message);
                }
                break;
            default:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj3;
                View view = (View) obj;
                int i12 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.setProgressVisibility(false);
                Context context3 = mainUiViewForStandAlone.f14789c;
                DeviceUtils.m6306c(context3);
                RevealImageView revealImageView = (RevealImageView) mainUiViewForStandAlone.findViewById(R.id.thumb_animation_view);
                Rect rect = new Rect(revealImageView.getEndRect());
                int[] iArr = new int[2];
                revealImageView.getLocationOnScreen(iArr);
                rect.offset(mainUiViewForStandAlone.f14732O2.f15247k.x, iArr[1]);
                Rect rectM6336r = DeviceUtils.m6336r(context3);
                Intent intent = new Intent();
                intent.setFlags(268468224);
                intent.setClassName(context3.getPackageName(), "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity");
                intent.putExtra("savepath", str);
                intent.putExtra("from", "scroll_capture");
                intent.putExtra("capturedLength", mainUiViewForStandAlone.f14792f.m7396i());
                intent.putExtra("windowCueRect", (Rect) obj2);
                intent.putExtra("revealBounds", iArr);
                intent.putExtra("thumbnailBounds", rect);
                intent.putExtra("thumbnailRadius", revealImageView.getEndRoundRadius());
                intent.putExtra("windowSize", rectM6336r);
                intent.putExtra("colorSpaceId", mainUiViewForStandAlone.f14736S2);
                if (mainUiViewForStandAlone.f14783L != null) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("webData", mainUiViewForStandAlone.f14783L);
                    intent.putExtra("webData", bundle);
                }
                intent.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
                GlobalScreenshotParams globalScreenshotParams = mainUiViewForStandAlone.f14794i2;
                if (globalScreenshotParams != null) {
                    intent.putExtra("globalScreenshotParams", globalScreenshotParams.m6688i());
                }
                if (mainUiViewForStandAlone.f14737T2) {
                    if (DexUtils.f12965a == null) {
                        DexUtils.f12965a = ActivityOptions.makeBasic();
                    }
                    ActivityOptions activityOptions = DexUtils.f12965a;
                    activityOptions.setLaunchBounds(new Rect(0, 0, 0, 0));
                    GlobalScreenshotParams globalScreenshotParams2 = mainUiViewForStandAlone.f14794i2;
                    if (DexUtils.m6358g(context3, globalScreenshotParams2 != null && globalScreenshotParams2.m6685f()) && (displayM6353b = DexUtils.m6353b(context3, -1)) != null) {
                        activityOptions.setLaunchDisplayId(displayM6353b.getDisplayId());
                    }
                    context3.startActivity(intent, activityOptions.toBundle());
                } else if (mainUiViewForStandAlone.m7335l()) {
                    HashMap mapM6586n = new MultiWindowManagerReflection().m6586n();
                    if (mapM6586n.size() > 1) {
                        ArrayList arrayList = new ArrayList(mapM6586n.keySet());
                        Integer num = (Integer) (((Rect) ((Pair) mapM6586n.get(arrayList.get(0))).first).top > ((Rect) ((Pair) mapM6586n.get(arrayList.get(1))).first).top ? arrayList.get(0) : arrayList.get(1));
                        num.getClass();
                        pair = new Pair(num, (Rect) ((Pair) mapM6586n.get(num)).first);
                    } else {
                        pair = new Pair(-10000, new Rect());
                    }
                    intent.putExtra("windowSize", (Parcelable) pair.second);
                    intent.putExtra("isInMultiWindow", true);
                    int iIntValue = ((Integer) pair.first).intValue();
                    if (iIntValue != -10000) {
                        SepWrapper.Intent.m6653a(iIntValue, intent);
                    }
                }
                context3.startActivity(intent);
                ActivityOptions activityOptions2 = DexUtils.f12965a;
                if (activityOptions2 == null || activityOptions2.getLaunchDisplayId() == -1 || !mainUiViewForStandAlone.m7330c(true)) {
                    mainUiViewForStandAlone.m7301D(bitmap, str);
                    mainUiViewForStandAlone.f14731N2 = false;
                    mainUiViewForStandAlone.setOnTouchListener(null);
                    if (((ActivityManager) context3.getSystemService("activity")).getLockTaskModeState() != 0 || mainUiViewForStandAlone.m7335l()) {
                        mainUiViewForStandAlone.m7330c(true);
                    } else {
                        ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone.f14732O2;
                        ScrollCaptureUiAnimation scrollCaptureUiAnimation = mainUiViewForStandAlone.f14786V1;
                        MultiWindowAnimationLayout multiWindowAnimationLayout = screenshotToolbarContainerController.f15257u;
                        ViewGroup viewGroup = screenshotToolbarContainerController.f15258v;
                        scrollCaptureUiAnimation.getClass();
                        ScrollCaptureUiAnimation.m7348b(view, viewGroup, null, multiWindowAnimationLayout, 0, null);
                        mainUiViewForStandAlone.setAnimationRunning(true);
                        mainUiViewForStandAlone.postDelayed(new RunnableC9803h(mainUiViewForStandAlone, 6), 2000L);
                    }
                } else {
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("MainUiViewForStandAlone", "already run this app in dex mode.");
                }
                break;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task task) {
        NeuralTranslator.lambda$translate$2((Handler) this.f18460b, (LlmTranslationRequest) this.f18461c, (NeuralTranslationRequest) this.f18462d, task);
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        int i11 = this.f18459a;
        Object obj = this.f18462d;
        Object obj2 = this.f18461c;
        Object obj3 = this.f18460b;
        switch (i11) {
            case 5:
                AboutSamsungCaptureActivity aboutSamsungCaptureActivity = (AboutSamsungCaptureActivity) obj3;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj2;
                FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) obj;
                int i12 = AboutSamsungCaptureActivity.f9944G2;
                C3890k1 c3890k1 = c3896m1.f20458a;
                C7141d c7141dMo11294f = c3890k1.mo11294f(655);
                int iM5474G = aboutSamsungCaptureActivity.m5474G();
                boolean z9 = iM5474G >= 0;
                int i13 = z9 ? c3890k1.mo11294f(651).f30401b : c7141dMo11294f.f30401b;
                int i14 = c7141dMo11294f.f30400a;
                int i15 = c7141dMo11294f.f30402c;
                view.setPadding(i14, i13, i15, c7141dMo11294f.f30403d);
                int iM6694a = DeviceUtils.m6291P() ? 0 : SettingsLargeScreenModeHelper.m6694a(aboutSamsungCaptureActivity);
                if (coordinatorLayout != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) coordinatorLayout.getLayoutParams();
                    marginLayoutParams.leftMargin = iM6694a;
                    marginLayoutParams.rightMargin = iM6694a;
                    coordinatorLayout.setLayoutParams(marginLayoutParams);
                }
                int iMax = z9 ? Math.max(0, ((aboutSamsungCaptureActivity.getResources().getDimensionPixelSize(R.dimen.settings_caption_button_gap) + iM5474G) - i15) - iM6694a) : 0;
                if (floatingToolbarLayout != null) {
                    aboutSamsungCaptureActivity.m5472E(floatingToolbarLayout, C7141d.m15477b(0, 0, iMax, 0), z9);
                }
                view.invalidate();
                break;
            default:
                Window window = (Window) obj3;
                AiSelectWindowStateManager aiSelectWindowStateManager = (AiSelectWindowStateManager) obj2;
                InterfaceC4424w0 windowState = (InterfaceC4424w0) obj;
                AbstractC6405j.m14278f(view, "<unused var>");
                C3890k1 c3890k2 = c3896m1.f20458a;
                boolean zMo11296m = c3890k2.mo11296m(8);
                if (!c3890k2.mo11296m(1)) {
                    window.addFlags(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
                }
                KeyboardVisibilityHandler keyboardVisibilityHandler = aiSelectWindowStateManager.f11935b;
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiSelectWindowStateManager.f11934a;
                keyboardVisibilityHandler.getClass();
                AbstractC6405j.m14278f(windowState, "windowState");
                boolean zEquals = Settings.Secure.getString(aiAssistSmartSelectActivity.getContentResolver(), "default_input_method").equals("com.samsung.android.honeyboard/com.samsung.android.writingtoolkit.service.FakeHoneyBoardService");
                Object obj4 = (zMo11296m && zEquals) ? WindowState.IsWritingAssistVisible.f11836a : WindowState.IsWritingAssistInVisible.f11835a;
                keyboardVisibilityHandler.f11936a.mo6511c("handleKeyboardVisibilityState - " + obj4 + ", isKeyboardVisible : " + zMo11296m + " isWritingToolkit : " + zEquals, new Object[0]);
                windowState.mo4803e(obj4);
                WindowInsets windowInsetsM11313e = c3896m1.m11313e();
                if (windowInsetsM11313e != null) {
                    Insets insets = windowInsetsM11313e.getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
                    AbstractC6405j.m14277e(insets, "getInsets(...)");
                    if (TaskBarUtils.m6751b(aiAssistSmartSelectActivity) == 0 || DexUtils.m6360i(aiAssistSmartSelectActivity.getDisplay())) {
                        ScreenBoundaryInfo.f11993o.getClass();
                        ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
                        if (screenBoundaryInfo != null) {
                            screenBoundaryInfo.f12000d = insets;
                            screenBoundaryInfo.f12005i = -1.0f;
                            screenBoundaryInfo.f12006j = -1.0f;
                            screenBoundaryInfo.f12009m = -1.0f;
                        }
                    } else {
                        ScreenBoundaryInfo.f11993o.getClass();
                        ScreenBoundaryInfo screenBoundaryInfo2 = ScreenBoundaryInfo.f11996r;
                        if (screenBoundaryInfo2 != null) {
                            Insets insetsOf = Insets.of(insets.left, insets.top, insets.right, Settings.Global.getInt(aiAssistSmartSelectActivity.getContentResolver(), "task_bar_current_size", 0));
                            AbstractC6405j.m14277e(insetsOf, "of(...)");
                            screenBoundaryInfo2.f12000d = insetsOf;
                            screenBoundaryInfo2.f12005i = -1.0f;
                            screenBoundaryInfo2.f12006j = -1.0f;
                            screenBoundaryInfo2.f12009m = -1.0f;
                        }
                    }
                }
                break;
        }
        return C3896m1.f20457b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C3058g(CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        this.f18459a = 11;
        this.f18460b = coroutineContext;
        this.f18461c = coroutineStart;
        this.f18462d = (AbstractC9534h) function2;
    }
}
