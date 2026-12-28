package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppScrollInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableViewDetector;", "", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollableViewDetector {

    /* JADX INFO: renamed from: e */
    public static ScrollableViewDetector f15024e;

    /* JADX INFO: renamed from: k */
    public static final HashMap f15030k;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f15031a;

    /* JADX INFO: renamed from: b */
    public Context f15032b;

    /* JADX INFO: renamed from: c */
    public String f15033c;

    /* JADX INFO: renamed from: d */
    public static final Companion f15023d = new Companion(0);

    /* JADX INFO: renamed from: f */
    public static final ArrayList f15025f = new ArrayList(AbstractC7333p.m15782l("org.chromium.components.embedder_support.view.ContentView", "org.chromium.chrome.browser.compositor.CompositorViewHolder", "org.chromium.content.browser.ContentView", "org.chromium.components.content_view.ContentView"));

    /* JADX INFO: renamed from: g */
    public static final ArrayList f15026g = new ArrayList(AbstractC7333p.m15782l("android.widget.AbsListView", "android.widget.ScrollView", "android.webkit.WebView", "android.support.v7.widget.RecyclerView", "android.support.v4.widget.NestedScrollView", "androidx.recyclerview.widget.RecyclerView", "androidx.core.widget.NestedScrollView", "com.tencent.widget.AbsListView", "com.sec.android.touchwiz.widget.TwAbsListView", "com.samsung.android.withtalk.ui.composer.BubbleListView", "com.samsung.android.sdk.composer.SpenComposer"));

    /* JADX INFO: renamed from: h */
    public static final ArrayList f15027h = new ArrayList(AbstractC7333p.m15782l("android.widget.TextView", "android.widget.Button", "android.support.v4.view.ViewPager", "com.samsung.android.sdk.pen.engine.SpenSurfaceView", "com.sec.android.app.camera.layer.LayerManagerView", "com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView", "com.google.android.gms.ads.internal.webview.ac", "com.microsoft.office.outlook.scrolling.NestedScrollingRecyclerView", "com.tencent.qqnt.chats.view.ClipSkinnableRecycleView", "com.baidu.searchbox.comment.list.CommonRecyclerView", "kr.co.quicket.productdetail.presentation.view.ProductDetailFeatureRecyclerview", "com.samsung.android.dialer.fab.view.NavigationRailArea", "com.samsung.android.dialtacts.common.widget.RoundedCornerCoordinatorLayout", "com.samsung.android.dialer.fab.view.DialtactsMainLayout", "com.samsung.android.dialer.navigationrail.view.DialtactsSlidingPaneLayout", "org.chromium.chrome.browser.edge_ntp.NewTabPageScrollView", "com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView", "com.google.android.material.oneui.responsivepane.ResponsivePaneLayout", "com.alphaapp.corelib.control.container.ContainerVScroll", "com.sec.android.app.sbrowser.toolbar.Toolbar", "com.opera.android.feed.FeedScrollView", "com.truefriend.corelib.view.common.LayoutVertScrollView"));

    /* JADX INFO: renamed from: i */
    public static final ArrayList f15028i = new ArrayList(AbstractC7333p.m15782l("androidx.picker.widget.SeslNumberPicker", "androidx.appcompat.widget.SeslSeekBar", "com.renting.view.MapContainer", "com.baidu.platform.comapi.map.MapTextureView", "com.naver.maps.map.MapView"));

    /* JADX INFO: renamed from: j */
    public static final ArrayList f15029j = new ArrayList(AbstractC7333p.m15782l("com.google.android.apps.youtube.app.player.overlay.FullscreenEngagementPanelCoordinatorLayout", "com.samsung.android.gallery.widget.abstraction.ViewerContentLayout", "com.samsung.android.app.calendar.view.quickadd.SwipeTouchLayout", "com.samsung.android.dialer.dialpad.view.widget.EllipsisEditText"));

    @Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\tR\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070 j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`!8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R(\u0010$\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070 j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R(\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070 j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R(\u0010&\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070 j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R(\u0010'\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070 j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R8\u0010*\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00180(j\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0018`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableViewDetector$Companion;", "", "<init>", "()V", "", "MAX_WINDOW_LAYER", "I", "", "TAG", "Ljava/lang/String;", "LAUNCHER_PACKAGE_NAME", "SYSTEM_UI_PACKAGE_NAME", "HOME_VIEW_CLASS_NAME", "HOME_VIEW_U_OS_CLASS_NAME", "VERTICAL_APP_LIST_RECYCLER_VIEW_CLASS_NAME", "APP_LIST_CONTAINER_VIEW_CLASS_NAME", "RECENTS_ACTIVITY_NAME", "RECENT_VIEW_CLASS_NAME", "WIDGETS_LIST_VIEW_CLASS_NAME", "EMERGENCY_LAUNCHER_PACKAGE_NAME", "EMERGENCY_HOME_VIEW_CLASS_NAME", "QUICK_SETTING_VIEW_NAME", "NOTIFICATION_PANEL_VIEW_NAME", "VIEW_PAGER_WIDGET_VIEW_NAME", "", "MULTI_PANE_MIN_WIDTH_RATIO_PORTRAIT", "F", "MULTI_PANE_MIN_WIDTH_RATIO_LANDSCAPE", "MULTI_PANE_MIN_HEIGHT_RATIO", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableViewDetector;", "instance", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableViewDetector;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "browserViewList", "Ljava/util/ArrayList;", "scrollableViewNameTable", "unscrollableViewNameTable", "dragInterceptViewNameTable", "unsupportedViews", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "imageMatchToleranceMap", "Ljava/util/HashMap;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized ScrollableViewDetector m7424a(Context context) {
            ScrollableViewDetector scrollableViewDetector;
            try {
                AbstractC6405j.m14278f(context, "context");
                if (ScrollableViewDetector.f15024e == null) {
                    ScrollableViewDetector.f15024e = new ScrollableViewDetector(context);
                }
                ScrollableViewDetector scrollableViewDetector2 = ScrollableViewDetector.f15024e;
                AbstractC6405j.m14275c(scrollableViewDetector2);
                scrollableViewDetector2.f15032b = context.getApplicationContext();
                scrollableViewDetector = ScrollableViewDetector.f15024e;
                AbstractC6405j.m14275c(scrollableViewDetector);
            } catch (Throwable th2) {
                throw th2;
            }
            return scrollableViewDetector;
        }

        private Companion() {
        }
    }

    static {
        HashMap map = new HashMap();
        f15030k = map;
        Float fValueOf = Float.valueOf(3.9f);
        map.put("com.sec.android.app.sbrowser", fValueOf);
        map.put("com.android.chrome", fValueOf);
        map.put("com.tencent.mm", fValueOf);
        map.put("org.zwanoo.android.speedtest", Float.valueOf(0.2f));
        map.put("com.android.settings", Float.valueOf(0.1f));
        Float fValueOf2 = Float.valueOf(1.0f);
        map.put("com.samsung.android.calendar", fValueOf2);
        Float fValueOf3 = Float.valueOf(3.0f);
        map.put("com.samsung.android.app.notes", fValueOf3);
        map.put("com.sec.android.app.clockpackage", fValueOf2);
        map.put("com.sec.android.app.voicenote", fValueOf3);
        map.put("com.samsung.android.messaging", fValueOf3);
    }

    public ScrollableViewDetector(Context context) {
        Logger.f13199a.getClass();
        this.f15031a = Logger.Companion.m6513b("ScrollableViewDetector");
        this.f15032b = context.getApplicationContext();
        this.f15033c = "";
        f15026g.addAll(f15025f);
    }

    /* JADX INFO: renamed from: b */
    public static String m7419b(ArrayList arrayList, List list) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (list.contains(str)) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m7420e(RemoteAppViewInfo remoteAppViewInfo) {
        if (remoteAppViewInfo == null) {
            return false;
        }
        ArrayList<String> arrayList = f15025f;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (String str : arrayList) {
            AbstractC6405j.m14275c(str);
            if (remoteAppViewInfo.f15062c.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final RemoteAppViewInfo m7421a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RemoteAppViewInfo remoteAppViewInfo = (RemoteAppViewInfo) it.next();
            String str = (String) AbstractC7332o.m15722J(remoteAppViewInfo.f15062c);
            if (f15029j.contains(str)) {
                String strM7430a = remoteAppViewInfo.m7430a();
                Rect rect = remoteAppViewInfo.f15061b;
                StringBuilder sbM17555p = AbstractC8471a.m17555p("{", str, "} is unsupported view/layout ", strM7430a, " ");
                sbM17555p.append(rect);
                this.f15031a.mo6510b(sbM17555p.toString(), new Object[0]);
                return remoteAppViewInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0319  */
    /* JADX WARN: Code duplicated, block: B:127:0x031e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0328  */
    /* JADX WARN: Code duplicated, block: B:138:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0353  */
    /* JADX WARN: Code duplicated, block: B:140:0x0359  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final ScrollInfo m7422c(IBinder iBinder, Rect rect, boolean z9) {
        Object next;
        float f11;
        float f12;
        Rect rect2;
        Rect rectM7431b;
        String str;
        ArrayList arrayList;
        ScrollableViewDetector scrollableViewDetector = this;
        Context context = scrollableViewDetector.f15032b;
        AbstractC6405j.m14277e(context, "context");
        RemoteAppScrollInfo remoteAppScrollInfoM7411c = new ScrollInfoExtractor(context).m7411c(iBinder, rect);
        LoggerBase loggerBase = scrollableViewDetector.f15031a;
        boolean z11 = false;
        if (remoteAppScrollInfoM7411c == null) {
            loggerBase.mo6510b("getScrollInfoFromRemoteApp : Could not get scroll info from remote app!", new Object[0]);
            return null;
        }
        loggerBase.mo6511c("getScrollInfoFromRemoteApp : Before filtering - " + remoteAppScrollInfoM7411c, new Object[0]);
        ScrollInfo scrollInfo = new ScrollInfo();
        String str2 = remoteAppScrollInfoM7411c.f15054c;
        scrollInfo.f15068b = str2;
        scrollInfo.f15069c = remoteAppScrollInfoM7411c.f15055d;
        scrollInfo.f15070d = remoteAppScrollInfoM7411c.f15052a;
        scrollInfo.f15072f = remoteAppScrollInfoM7411c.f15057f;
        scrollInfo.f15071e = remoteAppScrollInfoM7411c.f15056e;
        Float f13 = (Float) f15030k.get(str2);
        if (f13 != null) {
            scrollInfo.f15073g = f13.floatValue();
        }
        boolean z12 = true;
        scrollInfo.f15074h = scrollableViewDetector.m7421a(remoteAppScrollInfoM7411c.f15058g) != null;
        Iterator it = remoteAppScrollInfoM7411c.f15058g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            arrayList = ((RemoteAppViewInfo) next).f15062c;
            ScrollableAreaDetector.f14998m.getClass();
        } while (m7419b(arrayList, ScrollableAreaDetector.f15001p) == null);
        RemoteAppViewInfo remoteAppViewInfo = (RemoteAppViewInfo) next;
        if (remoteAppViewInfo != null) {
            loggerBase.mo6511c("getScrollInfoFromRemoteApp : View position unsupported view " + remoteAppViewInfo.m7430a() + " " + remoteAppViewInfo.f15061b + " " + AbstractC7332o.m15722J(remoteAppViewInfo.f15062c), new Object[0]);
            scrollInfo.f15075i = true;
        }
        String str3 = remoteAppScrollInfoM7411c.f15054c;
        if (str3 == null || str3.equals("com.sec.android.app.launcher") || AbstractC6405j.m14274b(remoteAppScrollInfoM7411c.f15054c, "com.sec.android.emergencylauncher")) {
            if (!AbstractC6405j.m14274b(DeviceUtils.m6277B(scrollableViewDetector.f15032b).getClassName(), "com.android.quickstep.RecentsActivity")) {
                Iterator it2 = remoteAppScrollInfoM7411c.f15058g.iterator();
                AbstractC6405j.m14277e(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    AbstractC6405j.m14277e(next2, "next(...)");
                    String str4 = (String) ((RemoteAppViewInfo) next2).f15062c.get(0);
                    if (str4 != null) {
                        switch (str4.hashCode()) {
                            case -1828140932:
                                if (!str4.equals("com.android.quickstep.views.LauncherRecentsView")) {
                                    continue;
                                }
                                break;
                            case -1535303529:
                                if (str4.equals("com.honeyspace.ui.honeypots.verticalapplist.presentation.VerticalApplistRecyclerView")) {
                                }
                                break;
                            case -1482254482:
                                if (!str4.equals("com.honeyspace.ui.honeypots.applist.presentation.ApplistContainer")) {
                                    continue;
                                }
                                break;
                            case -1300412626:
                                if (!str4.equals("com.honeyspace.ui.honeypots.homescreen.presentation.HomeView")) {
                                    continue;
                                }
                                break;
                            case -918466286:
                                if (!str4.equals("com.android.launcher3.pageindicators.HomePageIndicatorView")) {
                                    continue;
                                }
                                break;
                            case 1140557027:
                                if (str4.equals("com.honeyspace.ui.honeypots.widgetlist.presentation.ListRecyclerView")) {
                                }
                                break;
                            case 1380196187:
                                if (!str4.equals("com.sec.android.emergencylauncher.launcher.EMGridView")) {
                                    continue;
                                }
                                break;
                            default:
                                continue;
                        }
                    }
                }
            }
            loggerBase.mo6510b("Scroll capture blocked on unscrollable Home and Recent app screen", new Object[0]);
            return scrollInfo;
        }
        String str5 = remoteAppScrollInfoM7411c.f15054c;
        if (str5 == null || str5.equals("com.android.systemui")) {
            Iterator it3 = remoteAppScrollInfoM7411c.f15058g.iterator();
            AbstractC6405j.m14277e(it3, "iterator(...)");
            while (it3.hasNext()) {
                Object next3 = it3.next();
                AbstractC6405j.m14277e(next3, "next(...)");
                String str6 = (String) ((RemoteAppViewInfo) next3).f15062c.get(0);
                if (AbstractC6405j.m14274b(str6, "com.android.systemui.qs.QSContainerImpl") || AbstractC6405j.m14274b(str6, "com.android.systemui.shade.NotificationPanelView")) {
                    loggerBase.mo6510b("Scroll capture blocked on quick or notification panel screen", new Object[0]);
                    return scrollInfo;
                }
            }
        }
        int i11 = remoteAppScrollInfoM7411c.f15053b;
        if (i11 > 29999) {
            loggerBase.mo6510b(AbstractC8471a.m17545f(i11, "getScrollInfoFromRemoteApp : Target window layer is too high. Layer = "), new Object[0]);
            return scrollInfo;
        }
        scrollInfo.f15076j.clear();
        scrollInfo.f15076j.addAll(remoteAppScrollInfoM7411c.f15058g);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = scrollInfo.f15076j;
        int size = arrayList3.size() - 1;
        while (true) {
            if (-1 >= size) {
                boolean z13 = z12;
                if (!arrayList2.isEmpty()) {
                    scrollInfo.f15078l.clear();
                    scrollInfo.f15078l.addAll(arrayList2);
                }
                ArrayList arrayList4 = scrollInfo.f15076j;
                int size2 = arrayList4.size() - 1;
                while (-1 < size2) {
                    Object obj = arrayList4.get(size2);
                    AbstractC6405j.m14277e(obj, "get(...)");
                    RemoteAppViewInfo remoteAppViewInfo2 = (RemoteAppViewInfo) obj;
                    Iterator it4 = remoteAppViewInfo2.f15062c.iterator();
                    AbstractC6405j.m14277e(it4, "iterator(...)");
                    while (true) {
                        if (it4.hasNext()) {
                            str = (String) it4.next();
                            if (!f15027h.contains(str) && (str == null || AbstractC12165o.m21672s(str, "androidx.viewpager2.widget", false) != z13)) {
                                z13 = true;
                            }
                        } else {
                            str = null;
                        }
                    }
                    if (str != null) {
                        Rect rect3 = remoteAppViewInfo2.f15061b;
                        loggerBase.m6514d(AbstractC2834b.m8492i("removeUnscrollableView : ", AbstractC10177l0.m19442h("Black view " + remoteAppViewInfo2.m7430a() + " " + rect3, " ", str)), new Object[0]);
                        arrayList4.remove(size2);
                    }
                    size2--;
                    z13 = true;
                }
                if (z9) {
                    Context context2 = scrollableViewDetector.f15032b;
                    Point pointM6350y = DeviceUtils.m6350y(context2);
                    int i12 = (int) (pointM6350y.x * 0.65f);
                    if (DeviceUtils.m6309d0(context2) || !DeviceUtils.m6307c0(context2)) {
                        f11 = pointM6350y.y;
                        f12 = 0.2f;
                    } else {
                        f11 = pointM6350y.y;
                        f12 = 0.4f;
                    }
                    Point point = new Point(i12, (int) (f11 * f12));
                    int i13 = point.x;
                    int i14 = point.y;
                    loggerBase.mo6511c(AbstractC6317a.m14163g(i13, i14, "removeInessentialViews : MinWidth = ", " MinHeight="), new Object[0]);
                    ArrayList arrayList5 = scrollInfo.f15076j;
                    int size3 = arrayList5.size() - 1;
                    for (int i15 = -1; i15 < size3; i15 = -1) {
                        Object obj2 = arrayList5.get(size3);
                        AbstractC6405j.m14277e(obj2, "get(...)");
                        RemoteAppViewInfo remoteAppViewInfo3 = (RemoteAppViewInfo) obj2;
                        Rect rect4 = remoteAppViewInfo3.f15061b;
                        if (rect4 == null) {
                            loggerBase.mo6511c(AbstractC2834b.m8492i("removeInessentialViews [Invalid View]: Remove ", remoteAppViewInfo3.m7430a()), new Object[z11]);
                            arrayList5.remove(size3);
                        } else if (rect4.top < 0) {
                            AbstractC6405j.m14275c(rect4);
                            if (rect4.bottom <= DeviceUtils.m6336r(scrollableViewDetector.f15032b).height()) {
                                rect2 = remoteAppViewInfo3.f15061b;
                                AbstractC6405j.m14275c(rect2);
                                if (rect2.left < 0) {
                                    loggerBase.mo6511c(AbstractC2834b.m8492i("removeInessentialViews [Invalid View]: Remove ", remoteAppViewInfo3.m7430a()), new Object[z11]);
                                    arrayList5.remove(size3);
                                } else {
                                    Context context3 = scrollableViewDetector.f15032b;
                                    Rect rectM6336r = DeviceUtils.m6336r(context3);
                                    rectM7431b = remoteAppViewInfo3.m7431b(DeviceUtils.m6328n(context3, rectM6336r.width(), rectM6336r.height(), true, z11));
                                    if (rectM7431b != null || rectM7431b.width() < i13 || rectM7431b.height() < i14) {
                                        if (rectM7431b == null) {
                                            rectM7431b = new Rect();
                                        } else {
                                            scrollInfo.f15079m.add(rectM7431b);
                                        }
                                        String strM7430a = remoteAppViewInfo3.m7430a();
                                        int iWidth = rectM7431b.width();
                                        int iHeight = rectM7431b.height();
                                        StringBuilder sbM171w = AbstractC0073a.m171w("removeInessentialViews [Small View]: Remove ", iWidth, strM7430a, " W=", " H=");
                                        sbM171w.append(iHeight);
                                        sbM171w.append(" ");
                                        sbM171w.append(rectM7431b);
                                        loggerBase.mo6511c(sbM171w.toString(), new Object[0]);
                                        arrayList5.remove(size3);
                                    }
                                }
                            } else {
                                loggerBase.mo6511c(AbstractC2834b.m8492i("removeInessentialViews [Invalid View]: Remove ", remoteAppViewInfo3.m7430a()), new Object[z11]);
                                arrayList5.remove(size3);
                            }
                        } else {
                            rect2 = remoteAppViewInfo3.f15061b;
                            AbstractC6405j.m14275c(rect2);
                            if (rect2.left < 0) {
                                loggerBase.mo6511c(AbstractC2834b.m8492i("removeInessentialViews [Invalid View]: Remove ", remoteAppViewInfo3.m7430a()), new Object[z11]);
                                arrayList5.remove(size3);
                            } else {
                                Context context4 = scrollableViewDetector.f15032b;
                                Rect rectM6336r2 = DeviceUtils.m6336r(context4);
                                rectM7431b = remoteAppViewInfo3.m7431b(DeviceUtils.m6328n(context4, rectM6336r2.width(), rectM6336r2.height(), true, z11));
                                if (rectM7431b != null) {
                                    if (rectM7431b == null) {
                                        rectM7431b = new Rect();
                                    } else {
                                        scrollInfo.f15079m.add(rectM7431b);
                                    }
                                    String strM7430a2 = remoteAppViewInfo3.m7430a();
                                    int iWidth2 = rectM7431b.width();
                                    int iHeight2 = rectM7431b.height();
                                    StringBuilder sbM171w2 = AbstractC0073a.m171w("removeInessentialViews [Small View]: Remove ", iWidth2, strM7430a2, " W=", " H=");
                                    sbM171w2.append(iHeight2);
                                    sbM171w2.append(" ");
                                    sbM171w2.append(rectM7431b);
                                    loggerBase.mo6511c(sbM171w2.toString(), new Object[0]);
                                    arrayList5.remove(size3);
                                } else {
                                    if (rectM7431b == null) {
                                        rectM7431b = new Rect();
                                    } else {
                                        scrollInfo.f15079m.add(rectM7431b);
                                    }
                                    String strM7430a3 = remoteAppViewInfo3.m7430a();
                                    int iWidth3 = rectM7431b.width();
                                    int iHeight3 = rectM7431b.height();
                                    StringBuilder sbM171w3 = AbstractC0073a.m171w("removeInessentialViews [Small View]: Remove ", iWidth3, strM7430a3, " W=", " H=");
                                    sbM171w3.append(iHeight3);
                                    sbM171w3.append(" ");
                                    sbM171w3.append(rectM7431b);
                                    loggerBase.mo6511c(sbM171w3.toString(), new Object[0]);
                                    arrayList5.remove(size3);
                                }
                            }
                        }
                        size3--;
                        scrollableViewDetector = this;
                        i13 = i13;
                        z11 = false;
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = scrollInfo.f15076j;
                for (int size4 = arrayList7.size() - 1; -1 < size4; size4--) {
                    Object obj3 = arrayList7.get(size4);
                    AbstractC6405j.m14277e(obj3, "get(...)");
                    RemoteAppViewInfo remoteAppViewInfo4 = (RemoteAppViewInfo) obj3;
                    String strM7419b = m7419b(remoteAppViewInfo4.f15062c, f15026g);
                    if (strM7419b != null) {
                        Rect rect5 = remoteAppViewInfo4.f15061b;
                        loggerBase.mo6511c(AbstractC2834b.m8492i("filterWhiteView : ", AbstractC10177l0.m19442h("White view " + remoteAppViewInfo4.m7430a() + " " + rect5, " ", strM7419b)), new Object[0]);
                        arrayList6.add(remoteAppViewInfo4);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    scrollInfo.f15077k.clear();
                    scrollInfo.f15077k.addAll(arrayList6);
                }
                loggerBase.mo6511c(AbstractC6317a.m14163g(scrollInfo.f15076j.size(), scrollInfo.f15077k.size(), "getScrollInfoFromRemoteApp : Candidate view count = ", " White view count = "), new Object[0]);
                Iterator it5 = scrollInfo.f15076j.iterator();
                AbstractC6405j.m14277e(it5, "iterator(...)");
                while (it5.hasNext()) {
                    Object next4 = it5.next();
                    AbstractC6405j.m14277e(next4, "next(...)");
                    loggerBase.mo6511c("Candidate : " + ((RemoteAppViewInfo) next4), new Object[0]);
                }
                return scrollInfo;
            }
            Object obj4 = arrayList3.get(size);
            AbstractC6405j.m14277e(obj4, "get(...)");
            RemoteAppViewInfo remoteAppViewInfo5 = (RemoteAppViewInfo) obj4;
            String strM7419b2 = m7419b(remoteAppViewInfo5.f15062c, f15028i);
            if (strM7419b2 != null) {
                Rect rect6 = remoteAppViewInfo5.f15061b;
                loggerBase.mo6511c(AbstractC2834b.m8492i("filterDragInterceptView : ", AbstractC10177l0.m19442h("Drag intercept view " + remoteAppViewInfo5.m7430a() + " " + rect6, " ", strM7419b2)), new Object[0]);
                arrayList2.add(remoteAppViewInfo5);
            }
            size--;
            z12 = z12;
        }
    }

    /* JADX INFO: renamed from: d */
    public final ScrollInfo m7423d(IBinder iBinder, boolean z9) {
        return m7422c(iBinder, DeviceUtils.m6348x(this.f15032b), z9);
    }
}
