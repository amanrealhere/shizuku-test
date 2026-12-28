package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.DebugImageFileUtil;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SettingManager;
import com.samsung.android.app.smartcapture.screenshot.debug.ScrollInfoView;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.app.smartcapture.solution.solutionadapter.live.OverlappedAreaDetector;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.Constants;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p357ou.C8030a;
import p527wj.RunnableC11456a;
import p527wj.RunnableC11458c;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager;", "", "OnScrollFinishListener", "DragRange", "DragAdjustResult", "ComposeReport", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollCaptureManager {

    /* JADX INFO: renamed from: H */
    public static String f14941H;

    /* JADX INFO: renamed from: A */
    public volatile boolean f14948A;

    /* JADX INFO: renamed from: B */
    public volatile boolean f14949B;

    /* JADX INFO: renamed from: C */
    public boolean f14950C;

    /* JADX INFO: renamed from: D */
    public boolean f14951D;

    /* JADX INFO: renamed from: E */
    public boolean f14952E;

    /* JADX INFO: renamed from: F */
    public float f14953F;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f14954a;

    /* JADX INFO: renamed from: b */
    public TouchEventInjector f14955b;

    /* JADX INFO: renamed from: c */
    public final ScrollCaptureComposer f14956c;

    /* JADX INFO: renamed from: d */
    public final int f14957d;

    /* JADX INFO: renamed from: e */
    public final int f14958e;

    /* JADX INFO: renamed from: f */
    public float f14959f;

    /* JADX INFO: renamed from: g */
    public final boolean f14960g;

    /* JADX INFO: renamed from: h */
    public final float f14961h;

    /* JADX INFO: renamed from: i */
    public final float f14962i;

    /* JADX INFO: renamed from: j */
    public float f14963j;

    /* JADX INFO: renamed from: k */
    public int f14964k;

    /* JADX INFO: renamed from: l */
    public final int f14965l;

    /* JADX INFO: renamed from: m */
    public Context f14966m;

    /* JADX INFO: renamed from: n */
    public final Handler f14967n;

    /* JADX INFO: renamed from: o */
    public Rect f14968o;

    /* JADX INFO: renamed from: p */
    public int f14969p;

    /* JADX INFO: renamed from: q */
    public float f14970q;

    /* JADX INFO: renamed from: r */
    public View f14971r;

    /* JADX INFO: renamed from: s */
    public IBinder f14972s;

    /* JADX INFO: renamed from: t */
    public ScrollInfoView f14973t;

    /* JADX INFO: renamed from: u */
    public boolean f14974u;

    /* JADX INFO: renamed from: v */
    public int f14975v;

    /* JADX INFO: renamed from: w */
    public int f14976w;

    /* JADX INFO: renamed from: x */
    public boolean f14977x;

    /* JADX INFO: renamed from: y */
    public boolean f14978y;

    /* JADX INFO: renamed from: z */
    public boolean f14979z;

    /* JADX INFO: renamed from: G */
    public static final Companion f14940G = new Companion(0);

    /* JADX INFO: renamed from: I */
    public static int f14942I = 100;

    /* JADX INFO: renamed from: J */
    public static final List f14943J = AbstractC7333p.m15780j("com.android.settings", "com.samsung.android.messaging", "com.samsung.android.app.contacts", "com.samsung.android.dialer", "com.sec.android.app.myfiles", "com.microsoft.office.outlook", "com.google.android.cellbroadcastreceiver", "com.sec.android.app.voicenote", "com.samsung.android.app.telephonyui", Constants.ROUTINE_PKG_NAME);

    /* JADX INFO: renamed from: K */
    public static final Object f14944K = AbstractC7313b0.m15640g(new Pair("com.android.vending", Float.valueOf(0.1f)), new Pair("com.iloen.melon", Float.valueOf(0.2f)));

    /* JADX INFO: renamed from: L */
    public static final List f14945L = AbstractC7333p.m15780j("wellcee.dream", DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME);

    /* JADX INFO: renamed from: M */
    public static final List f14946M = AbstractC7333p.m15779i("com.google.android.googlequicksearchbox");

    /* JADX INFO: renamed from: N */
    public static final Map f14947N = AbstractC7315c0.m15648b(new Pair("com.tencent.mobileqq", 650L));

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0016\u0010\u0018\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u0010R\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\tR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001e¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "SCREEN_CAPTURE_SCALE_RATIO", "F", "MIN_SCROLL_AREA_HEIGHT_RATIO", "", "ANIMATION_FINISH_DEFAULT_TIMEOUT", "J", "", "MINIMAL_INTERVAL_FOR_GIF", "I", "MAX_CAPTURE_ATTEMPTS", "MAX_SETTLE_WAITS_BEFORE_RETRY", "DRAG_DURATION", "COMPOSE_METHOD_VIEW_POSITION", "COMPOSE_METHOD_WEB_VIEW_SCROLL_Y", "COMPOSE_METHOD_OVERLAPPED_AREA", "targetAppPackageName", "minScrollAreaHeight", "", "multiWindowAppList", "Ljava/util/List;", "", "adjustedScrollRatioMap", "Ljava/util/Map;", "dragInterceptAvoidPackageList", "scrollAreaTrimAtSmallViewPackageList", "DRAG_INTERCEPT_AVOID_OFFSET", "MIN_ADJUSTED_DRAG_TRAVEL_RATIO", "screenAnimationFinishTimeoutMap", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static Rect m7408a(Context context, int i11, int i12, Rect rect) {
            boolean z9;
            Context context2 = context;
            long j11 = i11;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Rect rect2 = new Rect(rect == null ? DeviceUtils.m6348x(context2) : rect);
            float f11 = 0.25f;
            rect2.top = (int) (rect2.top * 0.25f);
            rect2.bottom = (int) (rect2.bottom * 0.25f);
            rect2.left = (int) (rect2.left * 0.25f);
            rect2.right = (int) (rect2.right * 0.25f);
            long jCurrentTimeMillis2 = 0;
            int i13 = 0;
            Bitmap bitmap = null;
            Rect rectM8100b = null;
            while (true) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                Bitmap bitmapM6616a = ScrollCaptureUtils.m6616a(context2, f11, true, ScrollCaptureManager.f14941H);
                if (bitmapM6616a != null) {
                    i13++;
                    if (bitmap != null) {
                        AbstractC6405j.m14275c(context2);
                        rectM8100b = new OverlappedAreaDetector(context2).f17063b.m8100b(bitmapM6616a, bitmap, null);
                        Log.m6504d("ScrollCaptureManager", i13 + " screenshot taken diffRect: " + rectM8100b);
                        if (i13 == 2 && rectM8100b.width() != 0 && rectM8100b.height() != 0) {
                            Log.m6504d("ScrollCaptureManager", "Animation detected, try wait for animation finish");
                            j11 += 500;
                            ScrollCaptureUtils.m6621f(500L);
                        }
                        long j12 = j11;
                        if (jCurrentTimeMillis2 < ((long) i12) * 2 || (rectM8100b.width() != 0 && rectM8100b.height() != 0 && Rect.intersects(rect2, rectM8100b))) {
                            j11 = j12;
                        }
                    }
                    ScrollCaptureUtils.m6621f((long) Math.max(((long) i12) - (System.currentTimeMillis() - jCurrentTimeMillis3), 0.0d));
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 >= j11) {
                        z9 = false;
                        break;
                    }
                    context2 = context;
                    bitmap = bitmapM6616a;
                    f11 = 0.25f;
                }
                z9 = true;
                break;
            }
            Log.m6504d("ScrollCaptureManager", "waitUntilFinishScreenAnimation : " + i13 + " frame captured. Elapsed = " + jCurrentTimeMillis2 + " isFinishScroll:" + z9);
            if (z9) {
                return null;
            }
            return rectM8100b;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$ComposeReport;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ComposeReport {

        /* JADX INFO: renamed from: a */
        public final int f14980a = 0;

        /* JADX INFO: renamed from: b */
        public final ComposeResult f14981b;

        /* JADX INFO: renamed from: c */
        public final boolean f14982c;

        public ComposeReport(ComposeResult composeResult, boolean z9) {
            this.f14981b = composeResult;
            this.f14982c = z9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ComposeReport)) {
                return false;
            }
            ComposeReport composeReport = (ComposeReport) obj;
            return this.f14980a == composeReport.f14980a && this.f14981b == composeReport.f14981b && this.f14982c == composeReport.f14982c;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.f14980a) * 31;
            ComposeResult composeResult = this.f14981b;
            return Boolean.hashCode(this.f14982c) + ((iHashCode + (composeResult == null ? 0 : composeResult.hashCode())) * 31);
        }

        public final String toString() {
            return "ComposeReport(scrolledHeight=" + this.f14980a + ", composeResult=" + this.f14981b + ", isBottomReached=" + this.f14982c + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult;", "", "<init>", "()V", "NotNeeded", "Adjusted", "NoSafePosition", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$Adjusted;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$NoSafePosition;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$NotNeeded;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static abstract class DragAdjustResult {

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$Adjusted;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class Adjusted extends DragAdjustResult {

            /* JADX INFO: renamed from: a */
            public final DragRange f14983a;

            public Adjusted(DragRange dragRange) {
                super(0);
                this.f14983a = dragRange;
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$NoSafePosition;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult;", "<init>", "()V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class NoSafePosition extends DragAdjustResult {

            /* JADX INFO: renamed from: a */
            public static final NoSafePosition f14984a = new NoSafePosition();

            private NoSafePosition() {
                super(0);
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult$NotNeeded;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragAdjustResult;", "<init>", "()V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class NotNeeded extends DragAdjustResult {

            /* JADX INFO: renamed from: a */
            public static final NotNeeded f14985a = new NotNeeded();

            private NotNeeded() {
                super(0);
            }
        }

        public /* synthetic */ DragAdjustResult(int i11) {
            this();
        }

        private DragAdjustResult() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$DragRange;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DragRange {

        /* JADX INFO: renamed from: a */
        public final int f14986a;

        /* JADX INFO: renamed from: b */
        public final int f14987b;

        public DragRange(int i11, int i12) {
            this.f14986a = i11;
            this.f14987b = i12;
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureManager$OnScrollFinishListener;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface OnScrollFinishListener {
        /* JADX INFO: renamed from: a */
        void mo7342a(ComposeResult composeResult);
    }

    public ScrollCaptureManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("ScrollCaptureManager");
        this.f14954a = loggerBaseM6513b;
        this.f14958e = -1;
        this.f14959f = 0.7f;
        this.f14961h = 1.0f;
        this.f14962i = 0.5f;
        this.f14967n = new Handler(Looper.getMainLooper());
        this.f14970q = 2.0f;
        Context applicationContext = context.getApplicationContext();
        this.f14966m = applicationContext;
        SettingManager settingManagerM6622b = SettingManager.m6622b(applicationContext);
        float fFloatValue = this.f14959f;
        String str = (String) settingManagerM6622b.f13381b.get("scrollAmountRatio");
        fFloatValue = str != null ? Float.valueOf(str).floatValue() : fFloatValue;
        if (0.3f <= fFloatValue && fFloatValue <= 0.9f) {
            this.f14959f = fFloatValue;
        }
        int i11 = this.f14958e;
        String str2 = (String) settingManagerM6622b.f13381b.get("maxImageBuffSize");
        this.f14958e = str2 != null ? Integer.valueOf(str2).intValue() : i11;
        DebugImageFileUtil.m6603a();
        boolean z9 = this.f14960g;
        String str3 = (String) settingManagerM6622b.f13381b.get("showHiddenFunctions");
        this.f14960g = str3 != null ? Boolean.valueOf(str3).booleanValue() : z9;
        float fFloatValue2 = this.f14961h;
        String str4 = (String) settingManagerM6622b.f13381b.get("scaleRatioLevel1");
        fFloatValue2 = str4 != null ? Float.valueOf(str4).floatValue() : fFloatValue2;
        float fFloatValue3 = this.f14962i;
        String str5 = (String) settingManagerM6622b.f13381b.get("scaleRatioLevel2");
        fFloatValue3 = str5 != null ? Float.valueOf(str5).floatValue() : fFloatValue3;
        if (0.1f <= fFloatValue2 && fFloatValue2 <= 1.0f && 0.1f <= fFloatValue3 && fFloatValue3 <= 1.0f && fFloatValue2 >= fFloatValue3) {
            this.f14961h = fFloatValue2;
            this.f14962i = fFloatValue3;
        }
        int iIntValue = this.f14965l;
        String str6 = (String) settingManagerM6622b.f13381b.get("captureRange");
        iIntValue = str6 != null ? Integer.valueOf(str6).intValue() : iIntValue;
        this.f14965l = iIntValue;
        loggerBaseM6513b.m6514d("loadSettings :  scrollRatio=" + this.f14959f + " imgBufSize=" + this.f14958e + " showHidden=" + this.f14960g + " scaleLv1=" + this.f14961h + " scaleLv2=" + this.f14962i + " capRange=" + iIntValue, new Object[0]);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
        ScrollCaptureComposer scrollCaptureComposer = new ScrollCaptureComposer(applicationContext2);
        this.f14956c = scrollCaptureComposer;
        float f11 = this.f14961h;
        int i12 = this.f14958e;
        if (scrollCaptureComposer.f14927f != null) {
            scrollCaptureComposer.f14927f = null;
        }
        Bitmap bitmap = scrollCaptureComposer.f14926e;
        if (bitmap != null) {
            bitmap.recycle();
            scrollCaptureComposer.f14926e = null;
        }
        scrollCaptureComposer.f14925d = f11;
        if (i12 > 0) {
            scrollCaptureComposer.f14924c = i12;
        } else {
            Point pointM6350y = DeviceUtils.m6350y(scrollCaptureComposer.f14923b);
            scrollCaptureComposer.f14924c = (int) (pointM6350y.x * pointM6350y.y * 4 * 6.0f);
        }
        scrollCaptureComposer.f14922a.mo6511c("init : scale=" + f11 + "x  buffSize=" + ((scrollCaptureComposer.f14924c / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + "MB", new Object[0]);
        f14942I = (int) (((float) DeviceUtils.m6350y(this.f14966m).y) * 0.15f);
        this.f14957d = context.getResources().getDimensionPixelSize(R.dimen.scrollbar_area_width);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final boolean m7388c(Context context, IBinder iBinder) {
        boolean z9;
        boolean z11;
        ScrollInfo scrollInfoM7422c;
        boolean z12;
        boolean z13;
        boolean z14;
        f14940G.getClass();
        AbstractC6405j.m14278f(context, "context");
        ComponentName componentNameM6277B = DeviceUtils.m6277B(context);
        String packageName = componentNameM6277B.getPackageName();
        AbstractC6405j.m14277e(packageName, "getPackageName(...)");
        String className = componentNameM6277B.getClassName();
        AbstractC6405j.m14277e(className, "getClassName(...)");
        boolean z15 = false;
        if (DeviceUtils.m6319i0(context)) {
            Log.m6502b("ScrollCaptureManager", "canScrollCapture : MultiWindow exists!");
            return false;
        }
        int iHashCode = className.hashCode();
        if (iHashCode == -752162969 ? className.equals("com.samsung.android.app.scrollcapture.CaptureTextExtractionActivity") : !(iHashCode == -720817509 ? !className.equals("com.samsung.android.service.aircommand.ui.settings.shortcut.ShortcutSettingsActivity") : !(iHashCode == 650767865 && className.equals("com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity")))) {
            return false;
        }
        ScrollableViewDetector scrollableViewDetectorM7424a = ScrollableViewDetector.f15023d.m7424a(context);
        boolean zContains = f14943J.contains(packageName);
        if (DeviceUtils.m6317h0(context) && zContains) {
            ScrollInfo scrollInfoM7423d = scrollableViewDetectorM7424a.m7423d(iBinder, false);
            if (scrollInfoM7423d == null) {
                z13 = false;
                z9 = false;
            } else {
                Rect rectM6348x = DeviceUtils.m6348x(scrollableViewDetectorM7424a.f15032b);
                Rect rect = scrollInfoM7423d.f15070d;
                if (rect == null || rect.width() != rectM6348x.width()) {
                    z9 = false;
                    z13 = false;
                } else {
                    ArrayList views = scrollInfoM7423d.f15076j;
                    AbstractC6405j.m14278f(views, "views");
                    int iWidth = (int) ((!DeviceUtils.m6307c0(scrollableViewDetectorM7424a.f15032b) || DeviceUtils.m6298W(scrollableViewDetectorM7424a.f15032b)) ? rectM6348x.width() * 0.3f : rectM6348x.width() * 0.15f);
                    int iHeight = (int) (rectM6348x.height() * 0.3f);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : views) {
                        RemoteAppViewInfo remoteAppViewInfo = (RemoteAppViewInfo) obj;
                        Rect rect2 = remoteAppViewInfo.f15061b;
                        if (rect2 != null && rect2.width() >= iWidth) {
                            Rect rect3 = remoteAppViewInfo.f15061b;
                            AbstractC6405j.m14275c(rect3);
                            if (rect3.height() >= iHeight) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    List listM15754p0 = AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableViewDetector$hasMultiPaneViewsExist$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            Rect rect4 = ((RemoteAppViewInfo) obj2).f15061b;
                            AbstractC6405j.m14275c(rect4);
                            Integer numValueOf = Integer.valueOf(rect4.left);
                            Rect rect5 = ((RemoteAppViewInfo) obj3).f15061b;
                            AbstractC6405j.m14275c(rect5);
                            return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(rect5.left));
                        }
                    });
                    int size = listM15754p0.size();
                    int i11 = 0;
                    loop1: while (true) {
                        if (i11 >= size) {
                            z9 = z15;
                            z14 = z9;
                            break;
                        }
                        int i12 = i11 + 1;
                        int size2 = listM15754p0.size();
                        int i13 = i12;
                        while (true) {
                            if (i13 < size2) {
                                RemoteAppViewInfo remoteAppViewInfo2 = (RemoteAppViewInfo) listM15754p0.get(i11);
                                RemoteAppViewInfo remoteAppViewInfo3 = (RemoteAppViewInfo) listM15754p0.get(i13);
                                Rect rect4 = remoteAppViewInfo2.f15061b;
                                AbstractC6405j.m14275c(rect4);
                                int i14 = rect4.right;
                                z9 = z15;
                                Rect rect5 = remoteAppViewInfo3.f15061b;
                                AbstractC6405j.m14275c(rect5);
                                if (i14 > rect5.left) {
                                    Rect rect6 = remoteAppViewInfo3.f15061b;
                                    AbstractC6405j.m14275c(rect6);
                                    int i15 = rect6.right;
                                    Rect rect7 = remoteAppViewInfo2.f15061b;
                                    AbstractC6405j.m14275c(rect7);
                                    if (i15 > rect7.left) {
                                        i13++;
                                        z15 = z9;
                                    }
                                }
                                z14 = true;
                                break loop1;
                            }
                            i11 = i12;
                        }
                    }
                    z13 = !z14;
                }
            }
            if (!z13) {
                Log.m6502b("ScrollCaptureManager", "canScrollCapture : MultiView Window exists ".concat(packageName));
                return z9;
            }
        } else {
            z9 = false;
        }
        if (DeviceUtils.m6309d0(context)) {
            Rect rectM6348x2 = DeviceUtils.m6348x(scrollableViewDetectorM7424a.f15032b);
            Rect rect8 = new Rect(rectM6348x2.left, rectM6348x2.top, rectM6348x2.centerX(), rectM6348x2.bottom);
            Rect rect9 = new Rect(rectM6348x2.centerX(), rectM6348x2.top, rectM6348x2.right, rectM6348x2.bottom);
            ScrollInfo scrollInfoM7422c2 = scrollableViewDetectorM7424a.m7422c(iBinder, rect8, true);
            if (scrollInfoM7422c2 == null || (scrollInfoM7422c = scrollableViewDetectorM7424a.m7422c(iBinder, rect9, true)) == null) {
                z12 = z9;
            } else {
                scrollableViewDetectorM7424a.f15031a.mo6511c("Window bounds in left half = " + scrollInfoM7422c2.f15070d + ", Window bounds in right half = " + scrollInfoM7422c.f15070d, new Object[z9]);
                Rect rect10 = scrollInfoM7422c2.f15070d;
                if (rect10 == null || scrollInfoM7422c.f15070d == null) {
                    z12 = false;
                } else {
                    int iWidth2 = rect10.width();
                    Rect rect11 = scrollInfoM7422c.f15070d;
                    AbstractC6405j.m14275c(rect11);
                    if (iWidth2 != rect11.width()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
            }
            if (z12) {
                Log.m6502b("ScrollCaptureManager", "canScrollCapture : Multiple activities exist side by side!");
                return false;
            }
            z9 = false;
        }
        if (DeviceUtils.m6300Y(context)) {
            Log.m6502b("ScrollCaptureManager", "canScrollCapture : Keyboard is present!");
            return z9;
        }
        ScrollInfo scrollInfoM7423d2 = scrollableViewDetectorM7424a.m7423d(iBinder, true);
        if (scrollInfoM7423d2 != null) {
            scrollableViewDetectorM7424a.f15033c = scrollInfoM7423d2.f15068b;
            ArrayList arrayList2 = scrollInfoM7423d2.f15076j;
            AbstractC6405j.m14275c(arrayList2);
            z11 = !arrayList2.isEmpty();
        } else {
            z11 = z9;
        }
        f14941H = scrollableViewDetectorM7424a.f15033c;
        Log.m6501a("ScrollCaptureManager", "canScrollCapture : " + z11);
        return z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m7389a(final String str) {
        if (this.f14973t != null) {
            this.f14967n.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager$addLog$1
                @Override // java.lang.Runnable
                public final void run() {
                    ScrollInfoView scrollInfoView = this.f14988a.f14973t;
                    AbstractC6405j.m14275c(scrollInfoView);
                    scrollInfoView.m7363a(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7390b() {
        OverlappedAreaDetector.Companion companion = OverlappedAreaDetector.f17059c;
        String strM7398k = m7398k();
        companion.getClass();
        return !AbstractC7332o.m15710A(OverlappedAreaDetector.f17060d, strM7398k) && this.f14977x && this.f14974u && this.f14963j == 1.0f && m7397j() == 2.0f;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Bitmap m7391d() {
        return m7392e(null);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Bitmap m7392e(Rect rect) {
        if (m7399l()) {
            this.f14954a.mo6510b("captureScreen : ScrollCaptureManager is already released", new Object[0]);
            return null;
        }
        Bitmap bitmapM6616a = ScrollCaptureUtils.m6616a(this.f14966m, 1.0f, this.f14956c.f14931j < 1, m7398k());
        if (bitmapM6616a != null && rect != null) {
            if (rect.right > bitmapM6616a.getWidth()) {
                rect.right = bitmapM6616a.getWidth();
            }
            if (rect.bottom > bitmapM6616a.getHeight()) {
                rect.bottom = bitmapM6616a.getHeight();
            }
            bitmapM6616a = Bitmap.createBitmap(bitmapM6616a, rect.left, rect.top, rect.width(), rect.height());
        }
        return bitmapM6616a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ComposeResult m7393f(Bitmap bitmap, Rect rect, int i11, Rect rect2, String str) {
        ComposeResult composeResultM7378b;
        try {
            if (rect != null) {
                composeResultM7378b = this.f14956c.m7378b(i11, rect, bitmap);
                ComposeResult composeResult = ComposeResult.COMPOSING_BUFFER_FULL;
                if (composeResultM7378b == composeResult) {
                    float f11 = this.f14956c.f14925d;
                    if (Math.abs(f11 - this.f14961h) < 0.0010000000474974513d) {
                        this.f14954a.m6514d("addCurrentScreen : Needs to down scaling.. curComposedHeight = " + this.f14956c.m7382f(), new Object[0]);
                        m7389a("Rescaling " + this.f14961h + " to " + this.f14962i);
                        this.f14956c.m7387k(this.f14962i);
                        composeResultM7378b = this.f14956c.m7378b(i11, rect, bitmap);
                    } else if (Math.abs(f11 - this.f14962i) < 0.0010000000474974513d) {
                        composeResultM7378b = composeResult;
                    } else {
                        this.f14954a.mo6510b("addCurrentScreen : Composing buffer full. Scale = " + f11, new Object[0]);
                    }
                }
            } else if (this.f14956c.m7382f() == 0) {
                this.f14956c.m7377a(bitmap, rect, this.f14957d, 0, this.f14970q, rect2, 0, 0);
                composeResultM7378b = ComposeResult.SAME_IMAGE;
            } else {
                composeResultM7378b = ComposeResult.SAME_IMAGE;
            }
            this.f14954a.mo6511c("composeCurrentScreen : Compose result = " + composeResultM7378b + " method = " + str + " scrolledHeight = " + i11, new Object[0]);
            int iM7384h = this.f14956c.m7384h();
            int iM7382f = this.f14956c.m7382f();
            if (iM7384h != 0) {
                m7389a("Compose(ABS) : " + composeResultM7378b + " / " + iM7382f + " (" + ((iM7382f * 100) / iM7384h) + "%)");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return composeResultM7378b;
    }

    /* JADX INFO: renamed from: g */
    public final ComposeReport m7394g(Bitmap bitmap, ScrollInfoExtractor scrollInfoExtractor, RemoteAppViewInfo remoteAppViewInfo, Rect rect) {
        ComposeResult composeResultM7393f;
        boolean z9;
        ComposeResult composeResultM7377a;
        ComposeReport composeReport;
        boolean z11 = true;
        this.f14974u = true;
        RemoteAppViewInfo remoteAppViewInfoM7412d = scrollInfoExtractor.m7412d(this.f14969p, this.f14972s);
        boolean z12 = false;
        if (remoteAppViewInfo == null || remoteAppViewInfoM7412d == null || remoteAppViewInfo.f15060a != remoteAppViewInfoM7412d.f15060a) {
            composeResultM7393f = ComposeResult.UNKNOWN;
            this.f14954a.mo6510b("scrollOnePageAndCompose : View mismatch", new Object[0]);
        } else {
            composeResultM7393f = null;
            if (this.f14952E) {
                LoggerBase loggerBase = this.f14954a;
                Rect rect2 = remoteAppViewInfoM7412d.f15061b;
                if (rect2 != null) {
                    float f11 = remoteAppViewInfoM7412d.f15065f;
                    float f12 = f11 - rect2.top;
                    int i11 = (int) (f12 - this.f14953F);
                    AbstractC6405j.m14275c(rect2);
                    loggerBase.mo6511c("scrollCaptureAndCompose : webview compose : scrollY = " + f11 + " mRect.top = " + rect2.top + " scrolledHeight = " + i11, new Object[0]);
                    if (remoteAppViewInfoM7412d.f15065f == 0.0f || i11 < 0 || i11 > bitmap.getHeight() || remoteAppViewInfoM7412d.f15065f == remoteAppViewInfo.f15065f) {
                        this.f14952E = false;
                        composeResultM7393f = ComposeResult.SAME_IMAGE;
                    } else if (i11 != 0) {
                        this.f14974u = false;
                        this.f14953F = f12;
                        composeResultM7393f = m7393f(bitmap, this.f14968o, i11, rect, "SCROLLED_HEIGHT_BY_WEB_VIEW_SCROLL_Y");
                    } else if (this.f14956c.f14931j > 1) {
                        loggerBase.mo6511c("scrollOnePageAndCompose : Reached bottom of the page", new Object[0]);
                        composeReport = new ComposeReport(ComposeResult.SAME_IMAGE, true);
                    } else {
                        this.f14952E = false;
                    }
                    composeReport = new ComposeReport(composeResultM7393f, false);
                } else {
                    composeReport = new ComposeReport(composeResultM7393f, false);
                }
                composeResultM7393f = composeReport.f14981b;
                z9 = composeReport.f14982c;
                if (z9) {
                    return composeReport;
                }
            } else {
                z9 = false;
            }
            if (this.f14974u) {
                Rect rect3 = this.f14968o;
                synchronized (this) {
                    try {
                        if (rect3 != null) {
                            int iHeight = (int) (((1 - this.f14959f) * rect3.height()) / (this.f14970q > 2.0f ? 4 : 3));
                            if (this.f14956c.f14931j != 1 || !this.f14977x || !this.f14974u || this.f14976w <= 0) {
                                z11 = false;
                            }
                            int i12 = this.f14964k;
                            int iHeight2 = z11 ? this.f14976w + (rect3.height() / 2) : 0;
                            ComposeResult composeResultM7377a2 = this.f14956c.m7377a(bitmap, rect3, this.f14957d, iHeight, this.f14970q, rect, i12, iHeight2);
                            ComposeResult composeResult = ComposeResult.COMPOSING_BUFFER_FULL;
                            if (composeResultM7377a2 == composeResult) {
                                float f13 = this.f14956c.f14925d;
                                if (Math.abs(f13 - this.f14961h) < 0.0010000000474974513d) {
                                    this.f14954a.m6514d("addCurrentScreen : Needs to down scaling.. curComposedHeight = " + this.f14956c.m7382f(), new Object[0]);
                                    m7389a("Rescaling " + this.f14961h + " to " + this.f14962i);
                                    this.f14956c.m7387k(this.f14962i);
                                    composeResultM7377a = this.f14956c.m7377a(bitmap, rect3, this.f14957d, iHeight, this.f14970q, rect, i12, iHeight2);
                                } else if (Math.abs(f13 - this.f14962i) < 0.0010000000474974513d) {
                                    composeResultM7377a = composeResult;
                                } else {
                                    this.f14954a.mo6510b("addCurrentScreen : Composing buffer full. Scale = " + f13, new Object[0]);
                                    composeResultM7377a = composeResultM7377a2;
                                }
                            } else {
                                composeResultM7377a = composeResultM7377a2;
                            }
                        } else if (this.f14956c.m7382f() == 0) {
                            this.f14956c.m7377a(bitmap, rect3, this.f14957d, 0, this.f14970q, rect, 0, 0);
                            composeResultM7377a = ComposeResult.SAME_IMAGE;
                        } else {
                            composeResultM7377a = ComposeResult.SAME_IMAGE;
                        }
                        this.f14954a.mo6511c("composeCurrentScreen : Compose result = " + composeResultM7377a + " method = OVERLAPPED_AREA_DETECTION", new Object[0]);
                        int iM7384h = this.f14956c.m7384h();
                        int iM7382f = this.f14956c.m7382f();
                        if (iM7384h > 0) {
                            m7389a("Compose(Overlap) : " + composeResultM7377a + " / " + iM7382f + " (" + ((iM7382f * 100) / iM7384h) + "%)");
                        } else {
                            m7389a("Compose(Overlap) : " + composeResultM7377a + " / " + iM7382f + " (MaxHeight is 0)");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                composeResultM7393f = composeResultM7377a;
            }
            this.f14954a.mo6511c("scrollCaptureAndCompose : result " + composeResultM7393f, new Object[0]);
            z12 = z9;
        }
        return new ComposeReport(composeResultM7393f, z12);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: h */
    public final float m7395h(String str, int i11, float f11) {
        if (this.f14950C) {
            return 0.1f;
        }
        if (i11 != 1) {
            return f11;
        }
        Float f12 = (Float) f14944K.get(str);
        if (f12 != null) {
            return f12.floatValue();
        }
        if (!m7390b()) {
            return f11 * 0.5f;
        }
        if (this.f14978y) {
            return f11;
        }
        Rect rect = this.f14968o;
        int iHeight = rect != null ? rect.height() : 0;
        int i12 = this.f14976w;
        if (i12 <= 0 || iHeight <= 0) {
            return f11 * 0.5f;
        }
        float fMax = Math.max(f11 - (i12 / iHeight), f11 * 0.5f);
        StringBuilder sbM8502s = AbstractC2834b.m8502s("getFirstDragRatio : movedHeightByDetection=", " areaHeight=", " ratio=", this.f14976w, iHeight);
        sbM8502s.append(fMax);
        this.f14954a.mo6511c(sbM8502s.toString(), new Object[0]);
        return fMax;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized int m7396i() {
        return this.f14956c.f14931j;
    }

    /* JADX INFO: renamed from: j */
    public final float m7397j() {
        if (m7396i() != 1 || this.f14975v < 200) {
            return this.f14952E ? 2.5f : 2.0f;
        }
        return 3.0f;
    }

    /* JADX INFO: renamed from: k */
    public final synchronized String m7398k() {
        return f14941H;
    }

    /* JADX INFO: renamed from: l */
    public final synchronized boolean m7399l() {
        return this.f14966m == null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0387  */
    /* JADX WARN: Code duplicated, block: B:109:0x0395  */
    /* JADX WARN: Code duplicated, block: B:111:0x039d  */
    /* JADX WARN: Code duplicated, block: B:113:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:125:0x0413 A[Catch: all -> 0x0442, TryCatch #0 {all -> 0x0442, blocks: (B:123:0x040d, B:125:0x0413, B:127:0x0417, B:128:0x042d, B:130:0x0433, B:133:0x0444), top: B:141:0x040d }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0417 A[Catch: all -> 0x0442, TryCatch #0 {all -> 0x0442, blocks: (B:123:0x040d, B:125:0x0413, B:127:0x0417, B:128:0x042d, B:130:0x0433, B:133:0x0444), top: B:141:0x040d }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0433 A[Catch: all -> 0x0442, LOOP:0: B:128:0x042d->B:130:0x0433, LOOP_END, TryCatch #0 {all -> 0x0442, blocks: (B:123:0x040d, B:125:0x0413, B:127:0x0417, B:128:0x042d, B:130:0x0433, B:133:0x0444), top: B:141:0x040d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x044a A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:141:0x040d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    public final int m7400m() {
        int i11;
        ScrollCaptureManager scrollCaptureManager;
        int i12;
        TouchEventInjector touchEventInjector;
        float f11;
        float f12;
        float f13;
        TouchEventInjector.TouchTransaction touchTransaction;
        Iterator it;
        Object next;
        Object next2;
        Object next3;
        Object adjusted;
        DragRange dragRange;
        Iterator it2;
        Rect rect = this.f14968o;
        AbstractC6405j.m14275c(rect);
        int iCenterX = (int) (rect.centerX() / this.f14963j);
        Rect rect2 = this.f14968o;
        AbstractC6405j.m14275c(rect2);
        int iCenterY = (int) (rect2.centerY() / this.f14963j);
        this.f14954a.mo6511c("ScrollCaptureManager", "scrollAmountRatio = " + this.f14959f + ", scrollCaptureComposer.composedCount = " + this.f14956c.f14931j);
        float fM7395h = m7395h(m7398k(), this.f14956c.f14931j, this.f14959f);
        Rect rect3 = this.f14968o;
        AbstractC6405j.m14275c(rect3);
        int iHeight = (int) ((((float) rect3.height()) * fM7395h) / m7397j());
        Context context = this.f14966m;
        AbstractC6405j.m14275c(context);
        int dimensionPixelSize = iCenterX - context.getResources().getDimensionPixelSize(R.dimen.scroll_capture_drag_position_offsetX);
        int i13 = iCenterY + iHeight;
        int i14 = iCenterY - iHeight;
        Rect rect4 = this.f14968o;
        AbstractC6405j.m14275c(rect4);
        int iCenterY2 = rect4.centerY() + iHeight;
        if (AbstractC7332o.m15710A(f14945L, m7398k())) {
            LoggerBase loggerBase = this.f14954a;
            Rect rect5 = this.f14968o;
            if (rect5 != null) {
                ScrollableViewDetector.Companion companion = ScrollableViewDetector.f15023d;
                Context context2 = this.f14966m;
                AbstractC6405j.m14275c(context2);
                i11 = iCenterY2;
                ScrollInfo scrollInfoM7423d = companion.m7424a(context2).m7423d(this.f14972s, true);
                if (scrollInfoM7423d == null) {
                    loggerBase.mo6510b("adjustDragRangeToAvoidInterceptViews : Failed to get scroll info", new Object[0]);
                    adjusted = DragAdjustResult.NotNeeded.f14985a;
                } else {
                    float f14 = rect5.left;
                    float f15 = this.f14963j;
                    iHeight = iHeight;
                    Rect rect6 = new Rect((int) (f14 / f15), (int) (rect5.top / f15), (int) (rect5.right / f15), (int) (rect5.bottom / f15));
                    List listM7432a = scrollInfoM7423d.m7432a(rect6);
                    if (listM7432a.isEmpty()) {
                        adjusted = DragAdjustResult.NotNeeded.f14985a;
                    } else {
                        Iterator it3 = listM7432a.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!((Rect) next).contains(dimensionPixelSize, i13));
                        Rect rect7 = (Rect) next;
                        if (rect7 == null) {
                            StringBuilder sbM8502s = AbstractC2834b.m8502s("adjustDragRangeToAvoidInterceptViews : Drag start (", ArcCommonLog.TAG_COMMA, ") is outside intercept views ", dimensionPixelSize, i13);
                            sbM8502s.append(listM7432a);
                            loggerBase.mo6511c(sbM8502s.toString(), new Object[0]);
                            adjusted = DragAdjustResult.NotNeeded.f14985a;
                        } else {
                            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("adjustDragRangeToAvoidInterceptViews : Drag start (", ArcCommonLog.TAG_COMMA, ") is inside intercept view ", dimensionPixelSize, i13);
                            sbM8502s2.append(rect7);
                            loggerBase.mo6511c(sbM8502s2.toString(), new Object[0]);
                            int i15 = 10;
                            int i16 = rect6.top + 10;
                            int i17 = rect6.bottom - 10;
                            ArrayList<Rect> arrayList = new ArrayList();
                            Iterator it4 = listM7432a.iterator();
                            while (it4.hasNext()) {
                                Object next4 = it4.next();
                                int i18 = i15;
                                Rect rect8 = (Rect) next4;
                                Iterator it5 = it4;
                                if (dimensionPixelSize >= rect8.left && dimensionPixelSize < rect8.right) {
                                    arrayList.add(next4);
                                }
                                i15 = i18;
                                it4 = it5;
                            }
                            int i19 = i15;
                            ArrayList arrayList2 = new ArrayList();
                            for (Rect rect9 : arrayList) {
                                AbstractC7337t.m15788r(arrayList2, AbstractC7333p.m15780j(Integer.valueOf(rect9.top - 10), Integer.valueOf(rect9.bottom + 10)));
                            }
                            List listM15712B = AbstractC7332o.m15712B(arrayList2);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it6 = listM15712B.iterator();
                            while (it6.hasNext()) {
                                Object next5 = it6.next();
                                int iIntValue = ((Number) next5).intValue();
                                if (iIntValue <= i16 || iIntValue >= i17) {
                                    it2 = it6;
                                } else if (listM7432a.isEmpty()) {
                                    it2 = it6;
                                    arrayList3.add(next5);
                                } else {
                                    Iterator it7 = listM7432a.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            it2 = it6;
                                            if (!((Rect) it7.next()).contains(dimensionPixelSize, iIntValue)) {
                                                it6 = it2;
                                            }
                                        } else {
                                            it2 = it6;
                                            arrayList3.add(next5);
                                        }
                                    }
                                }
                                it6 = it2;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : arrayList3) {
                                if (((Number) obj).intValue() < i13) {
                                    arrayList4.add(obj);
                                }
                            }
                            List listM15754p0 = AbstractC7332o.m15754p0(arrayList4, C8030a.f33999c);
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj2 : arrayList3) {
                                if (((Number) obj2).intValue() > i13) {
                                    arrayList5.add(obj2);
                                }
                            }
                            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(listM15754p0, AbstractC7332o.m15753o0(arrayList5));
                            int i21 = i13 - i14;
                            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayListM15744f0, i19));
                            for (Iterator it8 = arrayListM15744f0.iterator(); it8.hasNext(); it8 = it8) {
                                int iIntValue2 = ((Number) it8.next()).intValue();
                                arrayList6.add(new DragRange(iIntValue2, Math.max(iIntValue2 - i21, i16)));
                            }
                            int iHeight2 = (int) (rect6.height() * 0.25f);
                            Iterator it9 = arrayList6.iterator();
                            do {
                                if (!it9.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it9.next();
                                dragRange = (DragRange) next2;
                            } while (dragRange.f14986a - dragRange.f14987b < iHeight2);
                            DragRange dragRange2 = (DragRange) next2;
                            if (dragRange2 != null) {
                                StringBuilder sbM8502s3 = AbstractC2834b.m8502s("adjustDragRangeToAvoidInterceptViews : Adjusted drag range startY=", " endY=", " (was ", dragRange2.f14986a, dragRange2.f14987b);
                                sbM8502s3.append(i13);
                                sbM8502s3.append(" -> ");
                                sbM8502s3.append(i14);
                                sbM8502s3.append(")");
                                loggerBase.mo6511c(sbM8502s3.toString(), new Object[0]);
                                adjusted = new DragAdjustResult.Adjusted(dragRange2);
                            } else {
                                scrollCaptureManager = this;
                                Context context3 = scrollCaptureManager.f14966m;
                                AbstractC6405j.m14275c(context3);
                                int scaledTouchSlop = ViewConfiguration.get(context3).getScaledTouchSlop() * 2;
                                ArrayList arrayList7 = new ArrayList();
                                Iterator it10 = arrayList6.iterator();
                                while (it10.hasNext()) {
                                    Object next6 = it10.next();
                                    DragRange dragRange3 = (DragRange) next6;
                                    Iterator it11 = it10;
                                    if (dragRange3.f14986a - dragRange3.f14987b >= scaledTouchSlop) {
                                        arrayList7.add(next6);
                                    }
                                    it10 = it11;
                                }
                                Iterator it12 = arrayList7.iterator();
                                if (it12.hasNext()) {
                                    next3 = it12.next();
                                    if (it12.hasNext()) {
                                        DragRange dragRange4 = (DragRange) next3;
                                        int i22 = dragRange4.f14986a - dragRange4.f14987b;
                                        while (true) {
                                            Object next7 = it12.next();
                                            DragRange dragRange5 = (DragRange) next7;
                                            Iterator it13 = it12;
                                            int i23 = dragRange5.f14986a - dragRange5.f14987b;
                                            if (i22 < i23) {
                                                i22 = i23;
                                                next3 = next7;
                                            }
                                            if (!it13.hasNext()) {
                                                break;
                                            }
                                            it12 = it13;
                                        }
                                    }
                                } else {
                                    next3 = null;
                                }
                                DragRange dragRange6 = (DragRange) next3;
                                if (dragRange6 != null) {
                                    StringBuilder sbM8502s4 = AbstractC2834b.m8502s("adjustDragRangeToAvoidInterceptViews : Adjusted to a shorter drag range startY=", " endY=", " (was ", dragRange6.f14986a, dragRange6.f14987b);
                                    sbM8502s4.append(i13);
                                    sbM8502s4.append(" -> ");
                                    sbM8502s4.append(i14);
                                    sbM8502s4.append(")");
                                    loggerBase.mo6511c(sbM8502s4.toString(), new Object[0]);
                                    adjusted = new DragAdjustResult.Adjusted(dragRange6);
                                } else {
                                    loggerBase.mo6510b("adjustDragRangeToAvoidInterceptViews : No safe drag start position found. area=" + rect6 + " intercept=" + listM7432a, new Object[0]);
                                    adjusted = DragAdjustResult.NoSafePosition.f14984a;
                                }
                            }
                        }
                    }
                    scrollCaptureManager = this;
                }
                if (adjusted instanceof DragAdjustResult.Adjusted) {
                    DragRange dragRange7 = ((DragAdjustResult.Adjusted) adjusted).f14983a;
                    i13 = dragRange7.f14986a;
                    i14 = dragRange7.f14987b;
                    i12 = (int) (i13 * scrollCaptureManager.f14963j);
                } else {
                    if (AbstractC6405j.m14274b(adjusted, DragAdjustResult.NoSafePosition.f14984a)) {
                        scrollCaptureManager.f14954a.mo6510b("scrollOnePageAndCompose : Skip drag as every drag start position is on drag intercept views", new Object[0]);
                        scrollCaptureManager.f14964k = 0;
                        return i11;
                    }
                    if (!AbstractC6405j.m14274b(adjusted, DragAdjustResult.NotNeeded.f14985a)) {
                        throw new C0436e0(7);
                    }
                }
                float f16 = (i13 - i14) * scrollCaptureManager.f14963j;
                Context context4 = scrollCaptureManager.f14966m;
                AbstractC6405j.m14275c(context4);
                int iMax = Math.max(0, (int) (f16 - ViewConfiguration.get(context4).getScaledTouchSlop()));
                scrollCaptureManager.f14964k = iMax;
                LoggerBase loggerBase2 = scrollCaptureManager.f14954a;
                StringBuilder sbM8502s5 = AbstractC2834b.m8502s("scrollOnePageAndCompose : Start scroll with dragDistance(", ") x=", " startY=", iHeight, dimensionPixelSize);
                AbstractC6317a.m14178v(sbM8502s5, i13, " endY=", i14, " expectedTravel=");
                sbM8502s5.append(iMax);
                loggerBase2.mo6511c(sbM8502s5.toString(), new Object[0]);
                touchEventInjector = scrollCaptureManager.f14955b;
                AbstractC6405j.m14275c(touchEventInjector);
                f11 = dimensionPixelSize;
                f12 = i13;
                f13 = i14;
                synchronized (touchEventInjector) {
                    try {
                        if (!touchEventInjector.m7428d(0, f11, f12)) {
                            scrollCaptureManager.f14954a.mo6510b("scrollOnePageAndCompose : Failed to drag!", new Object[0]);
                            return i12;
                        }
                        touchTransaction = touchEventInjector.f15040e;
                        if (touchTransaction != null) {
                            ArrayList arrayListM7426b = TouchEventInjector.m7426b(f11, f12, f11, f13, 300, touchTransaction.f15041a);
                            touchEventInjector.m7427c(arrayListM7426b, true);
                            it = arrayListM7426b.iterator();
                            AbstractC6405j.m14277e(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next8 = it.next();
                                AbstractC6405j.m14277e(next8, "next(...)");
                                ((MotionEvent) next8).recycle();
                            }
                        }
                        touchEventInjector.m7428d(3, f11, f13);
                        return i12;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            adjusted = DragAdjustResult.NotNeeded.f14985a;
            i11 = iCenterY2;
            scrollCaptureManager = this;
            if (adjusted instanceof DragAdjustResult.Adjusted) {
                DragRange dragRange8 = ((DragAdjustResult.Adjusted) adjusted).f14983a;
                i13 = dragRange8.f14986a;
                i14 = dragRange8.f14987b;
                i12 = (int) (i13 * scrollCaptureManager.f14963j);
            } else {
                if (AbstractC6405j.m14274b(adjusted, DragAdjustResult.NoSafePosition.f14984a)) {
                    scrollCaptureManager.f14954a.mo6510b("scrollOnePageAndCompose : Skip drag as every drag start position is on drag intercept views", new Object[0]);
                    scrollCaptureManager.f14964k = 0;
                    return i11;
                }
                if (!AbstractC6405j.m14274b(adjusted, DragAdjustResult.NotNeeded.f14985a)) {
                    throw new C0436e0(7);
                }
            }
            float f17 = (i13 - i14) * scrollCaptureManager.f14963j;
            Context context5 = scrollCaptureManager.f14966m;
            AbstractC6405j.m14275c(context5);
            int iMax2 = Math.max(0, (int) (f17 - ViewConfiguration.get(context5).getScaledTouchSlop()));
            scrollCaptureManager.f14964k = iMax2;
            LoggerBase loggerBase3 = scrollCaptureManager.f14954a;
            StringBuilder sbM8502s6 = AbstractC2834b.m8502s("scrollOnePageAndCompose : Start scroll with dragDistance(", ") x=", " startY=", iHeight, dimensionPixelSize);
            AbstractC6317a.m14178v(sbM8502s6, i13, " endY=", i14, " expectedTravel=");
            sbM8502s6.append(iMax2);
            loggerBase3.mo6511c(sbM8502s6.toString(), new Object[0]);
            touchEventInjector = scrollCaptureManager.f14955b;
            AbstractC6405j.m14275c(touchEventInjector);
            f11 = dimensionPixelSize;
            f12 = i13;
            f13 = i14;
            synchronized (touchEventInjector) {
                if (!touchEventInjector.m7428d(0, f11, f12)) {
                    scrollCaptureManager.f14954a.mo6510b("scrollOnePageAndCompose : Failed to drag!", new Object[0]);
                    return i12;
                }
                touchTransaction = touchEventInjector.f15040e;
                if (touchTransaction != null) {
                    ArrayList arrayListM7426b2 = TouchEventInjector.m7426b(f11, f12, f11, f13, 300, touchTransaction.f15041a);
                    touchEventInjector.m7427c(arrayListM7426b2, true);
                    it = arrayListM7426b2.iterator();
                    AbstractC6405j.m14277e(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next9 = it.next();
                        AbstractC6405j.m14277e(next9, "next(...)");
                        ((MotionEvent) next9).recycle();
                    }
                }
                touchEventInjector.m7428d(3, f11, f13);
                return i12;
            }
        }
        iHeight = iHeight;
        i11 = iCenterY2;
        scrollCaptureManager = this;
        i12 = i11;
        float f18 = (i13 - i14) * scrollCaptureManager.f14963j;
        Context context6 = scrollCaptureManager.f14966m;
        AbstractC6405j.m14275c(context6);
        int iMax3 = Math.max(0, (int) (f18 - ViewConfiguration.get(context6).getScaledTouchSlop()));
        scrollCaptureManager.f14964k = iMax3;
        LoggerBase loggerBase4 = scrollCaptureManager.f14954a;
        StringBuilder sbM8502s7 = AbstractC2834b.m8502s("scrollOnePageAndCompose : Start scroll with dragDistance(", ") x=", " startY=", iHeight, dimensionPixelSize);
        AbstractC6317a.m14178v(sbM8502s7, i13, " endY=", i14, " expectedTravel=");
        sbM8502s7.append(iMax3);
        loggerBase4.mo6511c(sbM8502s7.toString(), new Object[0]);
        touchEventInjector = scrollCaptureManager.f14955b;
        AbstractC6405j.m14275c(touchEventInjector);
        f11 = dimensionPixelSize;
        f12 = i13;
        f13 = i14;
        synchronized (touchEventInjector) {
            if (!touchEventInjector.m7428d(0, f11, f12)) {
                scrollCaptureManager.f14954a.mo6510b("scrollOnePageAndCompose : Failed to drag!", new Object[0]);
                return i12;
            }
            touchTransaction = touchEventInjector.f15040e;
            if (touchTransaction != null) {
                ArrayList arrayListM7426b3 = TouchEventInjector.m7426b(f11, f12, f11, f13, 300, touchTransaction.f15041a);
                touchEventInjector.m7427c(arrayListM7426b3, true);
                it = arrayListM7426b3.iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next10 = it.next();
                    AbstractC6405j.m14277e(next10, "next(...)");
                    ((MotionEvent) next10).recycle();
                }
            }
            touchEventInjector.m7428d(3, f11, f13);
            return i12;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7401n(Bitmap bitmap, boolean z9) {
        if (this.f14956c.m7382f() == 0) {
            Rect rect = this.f14968o;
            if (rect != null) {
                this.f14956c.m7378b(0, rect, bitmap);
                return;
            }
            return;
        }
        ScrollCaptureComposer scrollCaptureComposer = this.f14956c;
        synchronized (scrollCaptureComposer) {
            try {
                if (scrollCaptureComposer.f14927f == null) {
                    return;
                }
                Rect rect2 = scrollCaptureComposer.f14928g;
                if (rect2 != null) {
                    scrollCaptureComposer.f14922a.mo6511c("rect : " + rect2 + " bitmap.getWidth() : " + bitmap.getWidth() + " bitmap.getHeight() : " + bitmap.getHeight(), new Object[0]);
                    Rect rect3 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect3);
                    if (rect3.right > bitmap.getWidth()) {
                        Rect rect4 = scrollCaptureComposer.f14928g;
                        AbstractC6405j.m14275c(rect4);
                        rect4.right = bitmap.getWidth();
                    }
                    Rect rect5 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect5);
                    if (rect5.bottom > bitmap.getHeight()) {
                        Rect rect6 = scrollCaptureComposer.f14928g;
                        AbstractC6405j.m14275c(rect6);
                        rect6.bottom = bitmap.getHeight();
                    }
                    Rect rect7 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect7);
                    int i11 = rect7.left;
                    Rect rect8 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect8);
                    int i12 = rect8.top;
                    Rect rect9 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect9);
                    int iWidth = rect9.width();
                    Rect rect10 = scrollCaptureComposer.f14928g;
                    AbstractC6405j.m14275c(rect10);
                    bitmap = Bitmap.createBitmap(bitmap, i11, i12, iWidth, rect10.height());
                    AbstractC6405j.m14277e(bitmap, "createBitmap(...)");
                }
                ScrollCaptureComposer.ComposeInfo composeInfo = scrollCaptureComposer.f14927f;
                AbstractC6405j.m14275c(composeInfo);
                composeInfo.f14936a = bitmap;
                if (z9) {
                    ScrollCaptureComposer.ComposeInfo composeInfo2 = scrollCaptureComposer.f14927f;
                    AbstractC6405j.m14275c(composeInfo2);
                    Bitmap bitmap2 = composeInfo2.f14936a;
                    AbstractC6405j.m14275c(bitmap2);
                    ScrollCaptureComposer.ComposeInfo composeInfo3 = scrollCaptureComposer.f14927f;
                    AbstractC6405j.m14275c(composeInfo3);
                    Rect rect11 = composeInfo3.f14937b;
                    AbstractC6405j.m14275c(rect11);
                    ScrollCaptureComposer.ComposeInfo composeInfo4 = scrollCaptureComposer.f14927f;
                    AbstractC6405j.m14275c(composeInfo4);
                    Rect rect12 = composeInfo4.f14938c;
                    AbstractC6405j.m14275c(rect12);
                    int i13 = rect12.left;
                    ScrollCaptureComposer.ComposeInfo composeInfo5 = scrollCaptureComposer.f14927f;
                    AbstractC6405j.m14275c(composeInfo5);
                    Rect rect13 = composeInfo5.f14938c;
                    AbstractC6405j.m14275c(rect13);
                    scrollCaptureComposer.m7380d(bitmap2, rect11, new Point(i13, rect13.top));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01bb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX INFO: renamed from: o */
    public final void m7402o(Bitmap bitmap, Bitmap bitmap2, ScrollInfoExtractor scrollInfoExtractor, RemoteAppViewInfo remoteAppViewInfo, int i11, Rect rect, final OnScrollFinishListener onScrollFinishListener) {
        int i12;
        int i13;
        ComposeResult composeResultM7393f;
        int i14;
        int i15;
        ?? r15;
        if (this.f14949B) {
            this.f14954a.mo6510b("processScreenshotAfterScroll : Compose cancelled by UI close request", new Object[0]);
            final int i16 = 0;
            this.f14967n.post(new Runnable() { // from class: wj.b
                @Override // java.lang.Runnable
                public final void run() {
                    int i17 = i16;
                    ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener2 = onScrollFinishListener;
                    switch (i17) {
                        case 0:
                            ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
                            if (onScrollFinishListener2 != null) {
                                onScrollFinishListener2.mo7342a(ComposeResult.INCORRECT_BITMAP);
                            }
                            break;
                        case 1:
                            ScrollCaptureManager.Companion companion2 = ScrollCaptureManager.f14940G;
                            if (onScrollFinishListener2 != null) {
                                onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                            }
                            break;
                        default:
                            ScrollCaptureManager.Companion companion3 = ScrollCaptureManager.f14940G;
                            if (onScrollFinishListener2 != null) {
                                onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                            }
                            break;
                    }
                }
            });
            return;
        }
        C6415t c6415t = new C6415t();
        if (this.f14951D) {
            i12 = 0;
            this.f14954a.mo6511c("Ignore composing using scrolled height as estimated height using child view position change is incorrect on this app or screen", new Object[0]);
            i13 = i12;
        } else {
            ScrollableAreaDetector.f14998m.getClass();
            if (AbstractC7332o.m15710A(ScrollableAreaDetector.f15000o, m7398k())) {
                i12 = 0;
                this.f14954a.mo6511c("Ignore composing using scrolled height as estimated height using child view position change is incorrect on this app or screen", new Object[0]);
            } else if (this.f14974u || this.f14952E || this.f14969p == 0) {
                i12 = 0;
            } else {
                Context context = this.f14966m;
                AbstractC6405j.m14275c(context);
                int iM7414b = new ScrollableAreaDetector(context).m7414b(remoteAppViewInfo, scrollInfoExtractor.m7412d(this.f14969p, this.f14972s), i11, this.f14963j);
                LoggerBase loggerBase = this.f14954a;
                loggerBase.mo6511c("scrollOnePageAndCompose : scrollYSupported:" + this.f14952E + " estimateScrolledHeight:" + iM7414b, new Object[0]);
                if (iM7414b > 0 || this.f14975v > 0) {
                    int i17 = this.f14975v + iM7414b;
                    this.f14975v = 0;
                    composeResultM7393f = m7393f(bitmap2, this.f14968o, i17, rect, "SCROLLED_HEIGHT_BY_VIEW_POSITION");
                    i13 = i17;
                    i14 = 0;
                } else {
                    if (this.f14956c.f14931j > 1) {
                        int i18 = this.f14957d;
                        Rect rect2 = this.f14968o;
                        if (rect2 == null) {
                            i15 = 0;
                            r15 = i15;
                        } else if (bitmap.getWidth() == bitmap2.getWidth() && bitmap.getHeight() == bitmap2.getHeight()) {
                            Rect rect3 = new Rect(rect2);
                            if (DeviceUtils.m6311e0(this.f14966m)) {
                                rect3.left += i18;
                            } else {
                                rect3.right -= i18;
                            }
                            if (!rect3.intersect(0, 0, bitmap.getWidth(), bitmap.getHeight()) || rect3.isEmpty()) {
                                loggerBase.mo6510b(AbstractC6317a.m14164h(rect2, "isScrollAreaImageChanged : Invalid compare rect. scrollArea="), new Object[0]);
                                i15 = 0;
                                r15 = i15;
                            } else {
                                Context context2 = this.f14966m;
                                AbstractC6405j.m14275c(context2);
                                Rect rectM8100b = new OverlappedAreaDetector(context2).f17063b.m8100b(bitmap, bitmap2, rect3);
                                int iHeight = (int) (rect3.height() * 0.15f);
                                boolean z9 = rectM8100b.height() > 0 && rectM8100b.height() >= iHeight;
                                loggerBase.mo6511c("isScrollAreaImageChanged : compareRect=" + rect3 + " diffRect=" + rectM8100b + " minDiffHeight=" + iHeight + " changed=" + z9, new Object[0]);
                                i15 = 0;
                                r15 = z9;
                            }
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            StringBuilder sbM8502s = AbstractC2834b.m8502s("isScrollAreaImageChanged : Bitmap size mismatch. before=(", ",", ") after=(", width, height);
                            sbM8502s.append(width2);
                            sbM8502s.append(",");
                            sbM8502s.append(height2);
                            sbM8502s.append(")");
                            i15 = 0;
                            loggerBase.mo6510b(sbM8502s.toString(), new Object[0]);
                            r15 = i15;
                        }
                        if (r15 != 0) {
                            loggerBase.mo6511c("scrollOnePageAndCompose : Estimated height is 0 but scroll area image changed. Fallback to overlap area composing", new Object[i15]);
                        } else {
                            loggerBase.mo6511c("scrollOnePageAndCompose : Reached bottom of the page", new Object[i15]);
                            i13 = iM7414b;
                            composeResultM7393f = null;
                            i14 = 1;
                        }
                    } else {
                        i15 = 0;
                    }
                    i13 = iM7414b;
                    i14 = i15;
                    composeResultM7393f = null;
                }
                c6415t.f28155a = composeResultM7393f;
                if (i14 != 0) {
                    final int i19 = 1;
                    this.f14967n.post(new Runnable() { // from class: wj.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i110 = i19;
                            ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener2 = onScrollFinishListener;
                            switch (i110) {
                                case 0:
                                    ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
                                    if (onScrollFinishListener2 != null) {
                                        onScrollFinishListener2.mo7342a(ComposeResult.INCORRECT_BITMAP);
                                    }
                                    break;
                                case 1:
                                    ScrollCaptureManager.Companion companion2 = ScrollCaptureManager.f14940G;
                                    if (onScrollFinishListener2 != null) {
                                        onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                                    }
                                    break;
                                default:
                                    ScrollCaptureManager.Companion companion3 = ScrollCaptureManager.f14940G;
                                    if (onScrollFinishListener2 != null) {
                                        onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
            i13 = i12;
        }
        if (i13 <= 0) {
            ComposeReport composeReportM7394g = m7394g(bitmap2, scrollInfoExtractor, remoteAppViewInfo, rect);
            c6415t.f28155a = composeReportM7394g.f14981b;
            if (composeReportM7394g.f14982c) {
                if (m7404q(bitmap, scrollInfoExtractor, remoteAppViewInfo, onScrollFinishListener)) {
                    return;
                }
                final int i21 = 2;
                this.f14967n.post(new Runnable() { // from class: wj.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i110 = i21;
                        ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener2 = onScrollFinishListener;
                        switch (i110) {
                            case 0:
                                ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
                                if (onScrollFinishListener2 != null) {
                                    onScrollFinishListener2.mo7342a(ComposeResult.INCORRECT_BITMAP);
                                }
                                break;
                            case 1:
                                ScrollCaptureManager.Companion companion2 = ScrollCaptureManager.f14940G;
                                if (onScrollFinishListener2 != null) {
                                    onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                                }
                                break;
                            default:
                                ScrollCaptureManager.Companion companion3 = ScrollCaptureManager.f14940G;
                                if (onScrollFinishListener2 != null) {
                                    onScrollFinishListener2.mo7342a(ComposeResult.SAME_IMAGE);
                                }
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (c6415t.f28155a == ComposeResult.SAME_IMAGE && m7404q(bitmap, scrollInfoExtractor, remoteAppViewInfo, onScrollFinishListener)) {
            return;
        }
        this.f14967n.post(new RunnableC6343c(29, onScrollFinishListener, c6415t));
    }

    /* JADX INFO: renamed from: p */
    public final void m7403p(String str, OnScrollFinishListener onScrollFinishListener) {
        this.f14954a.mo6510b("Screen capture failed: stage=" + str + " composedCount=" + this.f14956c.f14931j + " result=CAPTURE_FAILED", new Object[0]);
        this.f14967n.post(new RunnableC11456a(this, onScrollFinishListener, 1));
    }

    /* JADX INFO: renamed from: q */
    public final boolean m7404q(Bitmap bitmap, ScrollInfoExtractor scrollInfoExtractor, RemoteAppViewInfo remoteAppViewInfo, OnScrollFinishListener onScrollFinishListener) {
        boolean z9;
        if (!this.f14948A) {
            if (this.f14956c.f14931j == 1 && !this.f14979z && m7390b()) {
                this.f14979z = true;
                int i11 = 0;
                while (true) {
                    if (i11 >= 3) {
                        z9 = false;
                        break;
                    }
                    if (!this.f14948A) {
                        if (m7407t() == null) {
                            z9 = true;
                            break;
                        }
                        i11++;
                    }
                }
                if (!this.f14948A) {
                    if (z9) {
                        Bitmap bitmapM7391d = m7391d();
                        if (!this.f14948A) {
                            if (bitmapM7391d == null) {
                                m7403p("BEFORE_RETRY_SCROLL", onScrollFinishListener);
                                return true;
                            }
                            ComposeResult composeResult = m7394g(bitmapM7391d, scrollInfoExtractor, remoteAppViewInfo, null).f14981b;
                            if (!this.f14948A) {
                                if (composeResult != ComposeResult.SAME_IMAGE) {
                                    this.f14967n.post(new RunnableC11458c(0, onScrollFinishListener, composeResult));
                                    return true;
                                }
                                this.f14978y = true;
                                this.f14975v = 0;
                                this.f14954a.mo6511c("retryFirstPage : Settled first page did not move. Retry once with the full drag distance", new Object[0]);
                                int iM7400m = m7400m();
                                if (!this.f14948A) {
                                    if (m7399l()) {
                                        this.f14954a.mo6510b("retryFirstPage : ScrollCaptureManager is already released", new Object[0]);
                                        return true;
                                    }
                                    Rect rectM7407t = m7407t();
                                    if (!this.f14948A) {
                                        Bitmap bitmapM7391d2 = m7391d();
                                        if (bitmapM7391d2 == null) {
                                            m7403p("AFTER_RETRY_SCROLL", onScrollFinishListener);
                                            return true;
                                        }
                                        m7402o(bitmap, bitmapM7391d2, scrollInfoExtractor, remoteAppViewInfo, iM7400m, rectM7407t, onScrollFinishListener);
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final synchronized void m7405r(Bitmap bitmap, OnScrollFinishListener onScrollFinishListener) {
        Throwable th2;
        ScrollCaptureManager scrollCaptureManager;
        try {
            try {
                this.f14954a.m6514d("scrollOnePageAndCompose", new Object[0]);
                try {
                    if (m7399l()) {
                        this.f14954a.mo6510b("scrollOnePageAndCompose : ScrollCaptureManager is already released", new Object[0]);
                        return;
                    }
                    if (bitmap == null && (bitmap = m7391d()) == null) {
                        m7403p("BEFORE_SCROLL", onScrollFinishListener);
                        return;
                    }
                    if (this.f14968o == null) {
                        this.f14954a.mo6510b("scrollOnePageAndCompose : Scroll area not detected.", new Object[0]);
                        this.f14967n.post(new RunnableC11456a(this, onScrollFinishListener, 0));
                        return;
                    }
                    Context context = this.f14966m;
                    AbstractC6405j.m14275c(context);
                    ScrollInfoExtractor scrollInfoExtractor = new ScrollInfoExtractor(context);
                    int i11 = this.f14969p;
                    RemoteAppViewInfo remoteAppViewInfoM7412d = i11 != 0 ? scrollInfoExtractor.m7412d(i11, this.f14972s) : null;
                    m7401n(bitmap, remoteAppViewInfoM7412d != null);
                    int iM7400m = m7400m();
                    if (m7399l()) {
                        this.f14954a.mo6510b("scrollOnePageAndCompose : ScrollCaptureManager is already released", new Object[0]);
                        return;
                    }
                    Rect rectM7407t = m7407t();
                    Bitmap bitmapM7391d = m7391d();
                    if (bitmapM7391d != null) {
                        scrollCaptureManager = this;
                        scrollCaptureManager.m7402o(bitmap, bitmapM7391d, scrollInfoExtractor, remoteAppViewInfoM7412d, iM7400m, rectM7407t, onScrollFinishListener);
                    } else {
                        scrollCaptureManager = this;
                        scrollCaptureManager.m7403p("AFTER_SCROLL", onScrollFinishListener);
                    }
                    return;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: s */
    public final void m7406s(ImageView imageView, Bitmap bitmap) {
        this.f14954a.m6514d(AbstractC0073a.m164p("showBlindImage : Show bitmap = ", bitmap != null), new Object[0]);
        imageView.setImageBitmap(bitmap);
    }

    /* JADX INFO: renamed from: t */
    public final Rect m7407t() {
        Long l11;
        if (!this.f14974u) {
            String strM7398k = m7398k();
            ScrollCaptureUtils.m6621f((strM7398k == null || (l11 = (Long) f14947N.get(strM7398k)) == null) ? 500L : l11.longValue());
            return null;
        }
        Rect rect = new Rect(this.f14968o);
        rect.right -= this.f14957d;
        Context context = this.f14966m;
        f14940G.getClass();
        Rect rectM7408a = Companion.m7408a(context, 198, 66, rect);
        this.f14954a.mo6511c("scrollOnePageAndCompose animationRect=" + rectM7408a + ", animationDetectRect: " + rect, new Object[0]);
        return rectM7408a;
    }
}
