package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.DebugImageFileUtil;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo;
import com.samsung.android.app.smartcapture.solution.solutionadapter.live.OverlappedAreaDetector;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p257k3.AbstractC6317a;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableAreaDetector;", "", "ScrollAreaDetectTask", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollableAreaDetector {

    /* JADX INFO: renamed from: n */
    public static boolean f14999n;

    /* JADX INFO: renamed from: a */
    public final Context f15003a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f15004b;

    /* JADX INFO: renamed from: c */
    public IBinder f15005c;

    /* JADX INFO: renamed from: d */
    public C3058g f15006d;

    /* JADX INFO: renamed from: e */
    public int f15007e;

    /* JADX INFO: renamed from: f */
    public int f15008f;

    /* JADX INFO: renamed from: g */
    public ScrollInfo f15009g;

    /* JADX INFO: renamed from: h */
    public int f15010h;

    /* JADX INFO: renamed from: i */
    public int f15011i;

    /* JADX INFO: renamed from: j */
    public boolean f15012j;

    /* JADX INFO: renamed from: k */
    public final float f15013k;

    /* JADX INFO: renamed from: l */
    public final float f15014l;

    /* JADX INFO: renamed from: m */
    public static final Companion f14998m = new Companion(0);

    /* JADX INFO: renamed from: o */
    public static final List f15000o = AbstractC7333p.m15780j("com.google.android.videos", "kr.co.influential.youngkangapp", "com.samsung.android.app.interpreter", "com.sec.android.app.shealth", "wellcee.dream");

    /* JADX INFO: renamed from: p */
    public static final List f15001p = AbstractC7333p.m15779i("com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView");

    /* JADX INFO: renamed from: q */
    public static final Map f15002q = AbstractC7315c0.m15648b(new Pair("com.sec.android.daemonapp", Float.valueOf(24.0f)));

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\tR\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\tR\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000f¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableAreaDetector$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "DETECTION_TYPE_ERROR", "I", "DETECTION_TYPE_SLIGHT_DRAG", "DETECTION_TYPE_VIEW_POS", "DETECTION_TYPE_WEB_VIEW", "", "DETECTION_TYPE_THRESHOLD", "F", "DEFAULT_DRAG_DISTANCE_RATIO", "LARGE_DRAG_DISTANCE_RATIO", "LARGE_DRAG_DISTANCE_RATIO_FOR_LARGE_TOUCH_SLOP", "BOTTOM_SHADOW_HEIGHT", "", "ACTION_CANCEL_EVENT_DELAY", "J", "DRAG_ANIMATION_FINISH_DELAY", "DRAG_DURATION", "MIN_TOUCH_SLOP", "DRAG_START_OFFSET", "MIN_DIFF_IN_DETECTED_OVERLAP_POSITION", "", "debugSaveScrollAreaDetectionImage", "Z", "MAX_UNRECOGNIZED_SURFACE_PROBE_SCREEN_FRACTION", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollableAreaDetector$ScrollAreaDetectTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class ScrollAreaDetectTask extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a */
        public final Bitmap f15015a;

        /* JADX INFO: renamed from: b */
        public final HashMap f15016b = new HashMap();

        /* JADX INFO: renamed from: c */
        public Rect f15017c;

        /* JADX INFO: renamed from: d */
        public Rect f15018d;

        /* JADX INFO: renamed from: e */
        public Rect f15019e;

        /* JADX INFO: renamed from: f */
        public RemoteAppViewInfo f15020f;

        public ScrollAreaDetectTask(Bitmap bitmap) {
            this.f15015a = bitmap;
        }

        /* JADX INFO: renamed from: a */
        public final Rect m7415a(RemoteAppViewInfo remoteAppViewInfo, int i11) {
            Rect rectM7431b;
            Companion companion = ScrollableAreaDetector.f14998m;
            ScrollableAreaDetector scrollableAreaDetector = ScrollableAreaDetector.this;
            LoggerBase loggerBase = scrollableAreaDetector.f15004b;
            ScrollInfo scrollInfo = scrollableAreaDetector.f15009g;
            companion.getClass();
            if (scrollInfo != null && (AbstractC7332o.m15710A(ScrollableAreaDetector.f15000o, scrollInfo.f15068b) || scrollInfo.f15075i)) {
                loggerBase.mo6511c("detectScrollAreaByChildViewPos : unsupported package or view", new Object[0]);
                return null;
            }
            if (remoteAppViewInfo == null) {
                loggerBase.mo6510b("ScrollAreaDetectTask : No information before scroll!", new Object[0]);
                return null;
            }
            loggerBase.mo6511c(AbstractC2834b.m8492i("ScrollAreaDetectTask : Trying to detect view position change.. Target = ", remoteAppViewInfo.m7430a()), new Object[0]);
            RemoteAppViewInfo remoteAppViewInfoM7416b = m7416b(remoteAppViewInfo.f15060a);
            if (remoteAppViewInfoM7416b == null) {
                loggerBase.mo6510b("ScrollAreaDetectTask : No information after scroll!", new Object[0]);
                return null;
            }
            ScrollInfo scrollInfo2 = scrollableAreaDetector.f15009g;
            int iM7414b = scrollableAreaDetector.m7414b(remoteAppViewInfo, remoteAppViewInfoM7416b, i11, scrollInfo2 != null ? scrollInfo2.f15072f : 0.0f);
            if (iM7414b > 0) {
                scrollableAreaDetector.f15010h = iM7414b;
                if (scrollableAreaDetector.f15011i == 0) {
                    scrollableAreaDetector.f15011i = iM7414b;
                }
                ScrollInfo scrollInfo3 = scrollableAreaDetector.f15009g;
                rectM7431b = remoteAppViewInfo.m7431b(scrollInfo3 != null ? scrollInfo3.f15071e : null);
                loggerBase.mo6511c("ScrollAreaDetectTask : Scroll detected by child view. Height=" + iM7414b + " Area=" + rectM7431b, new Object[0]);
            } else {
                rectM7431b = null;
            }
            if (this.f15019e != null && remoteAppViewInfoM7416b.f15065f == 0.0f) {
                loggerBase.mo6511c("Ignore detectedAreaWebView as scrollY is zero", new Object[0]);
                this.f15019e = null;
                RemoteAppViewInfo remoteAppViewInfo2 = this.f15020f;
                if (remoteAppViewInfo2 != null) {
                    remoteAppViewInfo2.f15064e = false;
                }
            }
            return rectM7431b;
        }

        /* JADX INFO: renamed from: b */
        public final RemoteAppViewInfo m7416b(int i11) {
            ScrollableAreaDetector scrollableAreaDetector = ScrollableAreaDetector.this;
            RemoteAppViewInfo remoteAppViewInfoM7412d = new ScrollInfoExtractor(scrollableAreaDetector.f15003a).m7412d(i11, scrollableAreaDetector.f15005c);
            scrollableAreaDetector.f15004b.m6514d("getDetailedViewInfo : " + remoteAppViewInfoM7412d, new Object[0]);
            return remoteAppViewInfoM7412d;
        }

        /* JADX INFO: renamed from: c */
        public final int m7417c() {
            int scaledTouchSlop = ViewConfiguration.get(ScrollableAreaDetector.this.f15003a).getScaledTouchSlop();
            if (scaledTouchSlop < 21) {
                return 21;
            }
            return scaledTouchSlop;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m7418d() {
            Rect rectM7431b;
            Context context = ScrollableAreaDetector.this.f15003a;
            Rect rectM6348x = DeviceUtils.m6348x(context);
            RemoteAppViewInfo remoteAppViewInfo = this.f15020f;
            if (remoteAppViewInfo == null || (rectM7431b = remoteAppViewInfo.m7431b(rectM6348x)) == null) {
                return false;
            }
            return (!DeviceUtils.m6307c0(context) || DeviceUtils.m6309d0(context)) && ((float) rectM7431b.height()) > ((float) rectM6348x.height()) * 0.4f;
        }

        /* JADX WARN: Code duplicated, block: B:116:0x02af  */
        /* JADX WARN: Code duplicated, block: B:140:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:180:0x056d  */
        /* JADX WARN: Code duplicated, block: B:183:0x0573  */
        /* JADX WARN: Code duplicated, block: B:186:0x0593  */
        /* JADX WARN: Code duplicated, block: B:193:0x05a7  */
        /* JADX WARN: Code duplicated, block: B:198:0x05b7  */
        /* JADX WARN: Code duplicated, block: B:201:0x05bd  */
        /* JADX WARN: Code duplicated, block: B:208:0x05df  */
        /* JADX WARN: Code duplicated, block: B:209:0x05e2  */
        /* JADX WARN: Code duplicated, block: B:213:0x05f8  */
        /* JADX WARN: Code duplicated, block: B:221:0x0632  */
        /* JADX WARN: Code duplicated, block: B:225:0x063a  */
        /* JADX WARN: Code duplicated, block: B:228:0x0651  */
        /* JADX WARN: Code duplicated, block: B:233:0x0675  */
        /* JADX WARN: Code duplicated, block: B:245:0x059b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:246:0x05aa A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:247:0x05b4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:249:0x058d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:250:0x058d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:251:0x058d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:258:0x0667 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:259:0x0669 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:260:0x0680 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:262:0x064b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:263:0x064b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:79:0x020a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10, types: [android.graphics.Point, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v26 */
        /* JADX WARN: Type inference failed for: r11v27 */
        /* JADX WARN: Type inference failed for: r11v28 */
        /* JADX WARN: Type inference failed for: r11v29 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7, types: [android.graphics.Rect, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r16v10 */
        /* JADX WARN: Type inference failed for: r16v12 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r17v3 */
        /* JADX WARN: Type inference failed for: r17v5 */
        /* JADX WARN: Type inference failed for: r17v6 */
        /* JADX WARN: Type inference failed for: r17v7 */
        /* JADX WARN: Type inference failed for: r17v8 */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo] */
        /* JADX WARN: Type inference failed for: r2v31, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo] */
        /* JADX WARN: Type inference failed for: r2v32, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo] */
        /* JADX WARN: Type inference failed for: r3v7, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.ScrollInfo] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo] */
        /* JADX WARN: Type inference failed for: r4v3, types: [com.samsung.android.app.smartcapture.screenshot.scroll.model.RemoteAppViewInfo] */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r5v10, types: [android.graphics.Point] */
        /* JADX WARN: Type inference failed for: r5v19, types: [android.graphics.Point] */
        /* JADX WARN: Type inference failed for: r5v24 */
        /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v34 */
        /* JADX WARN: Type inference failed for: r5v35 */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v100 */
        /* JADX WARN: Type inference failed for: r6v103 */
        /* JADX WARN: Type inference failed for: r6v24, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [android.graphics.Rect] */
        /* JADX WARN: Type inference failed for: r6v49, types: [java.lang.Number] */
        /* JADX WARN: Type inference failed for: r6v66 */
        /* JADX WARN: Type inference failed for: r6v67, types: [android.graphics.Rect] */
        /* JADX WARN: Type inference failed for: r6v96 */
        /* JADX WARN: Type inference failed for: r6v98 */
        /* JADX WARN: Type inference failed for: r6v99 */
        /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            String str;
            HashMap map;
            ArrayList arrayList;
            Object next;
            ArrayList arrayList2;
            ?? point;
            ?? ValueOf;
            float fFloatValue;
            boolean z9;
            int i11;
            ?? r11;
            ?? r17;
            ?? r16;
            RemoteAppViewInfo remoteAppViewInfo;
            ?? r5;
            final ?? r12;
            Rect rect;
            Rect rect2;
            ArrayList arrayList3;
            Iterator it;
            String str2;
            ?? r13;
            String str3;
            int i12;
            Iterator it2;
            RemoteAppViewInfo remoteAppViewInfo2;
            Rect rect3;
            int iWidth;
            int iHeight;
            Rect rectM7431b;
            RemoteAppViewInfo remoteAppViewInfo3;
            boolean z11;
            Rect rectM7415a;
            boolean z12;
            ?? r18;
            Object obj;
            Object obj2;
            RemoteAppViewInfo remoteAppViewInfo4;
            Void[] args = voidArr;
            AbstractC6405j.m14278f(args, "args");
            ScrollableAreaDetector scrollableAreaDetector = ScrollableAreaDetector.this;
            ?? r14 = scrollableAreaDetector.f15009g;
            Context context = scrollableAreaDetector.f15003a;
            LoggerBase loggerBase = scrollableAreaDetector.f15004b;
            Void r15 = null;
            if (r14 == 0) {
                loggerBase.mo6510b("Invalid request: scrollInfo is null", new Object[0]);
                return null;
            }
            ArrayList arrayList4 = r14.f15076j;
            ArrayList arrayList5 = r14.f15077k;
            AbstractC6405j.m14275c(arrayList4);
            if (arrayList4.isEmpty()) {
                loggerBase.mo6510b("ScrollAreaDetectTask : Scrollable view area not detected!", new Object[0]);
                return null;
            }
            Thread.currentThread().setName("ScrollableAreaDetector");
            Iterator it3 = arrayList5.iterator();
            String str4 = "iterator(...)";
            AbstractC6405j.m14277e(it3, "iterator(...)");
            while (true) {
                boolean zHasNext = it3.hasNext();
                str = "next(...)";
                map = this.f15016b;
                if (!zHasNext) {
                    break;
                }
                Object next2 = it3.next();
                AbstractC6405j.m14277e(next2, "next(...)");
                RemoteAppViewInfo remoteAppViewInfo5 = (RemoteAppViewInfo) next2;
                map.put(Integer.valueOf(remoteAppViewInfo5.f15060a), m7416b(remoteAppViewInfo5.f15060a));
            }
            Iterator it4 = arrayList5.iterator();
            AbstractC6405j.m14277e(it4, "iterator(...)");
            RemoteAppViewInfo remoteAppViewInfo6 = null;
            int i13 = 0;
            while (it4.hasNext()) {
                Object next3 = it4.next();
                AbstractC6405j.m14277e(next3, "next(...)");
                RemoteAppViewInfo remoteAppViewInfo7 = (RemoteAppViewInfo) next3;
                Void r35 = r15;
                Rect rectM7431b2 = remoteAppViewInfo7.m7431b(r14.f15070d);
                if (rectM7431b2 != null) {
                    int iHeight2 = rectM7431b2.height() * rectM7431b2.width();
                    if (iHeight2 >= i13) {
                        i13 = iHeight2;
                        remoteAppViewInfo6 = remoteAppViewInfo7;
                    }
                }
                r15 = r35;
            }
            Void r36 = r15;
            this.f15020f = remoteAppViewInfo6;
            if (remoteAppViewInfo6 != null && (remoteAppViewInfo4 = (RemoteAppViewInfo) map.get(Integer.valueOf(remoteAppViewInfo6.f15060a))) != null && remoteAppViewInfo4.f15064e) {
                remoteAppViewInfo6.f15064e = true;
                Rect rect4 = new Rect(remoteAppViewInfo6.f15061b);
                this.f15019e = rect4;
                loggerBase.mo6511c(AbstractC6317a.m14164h(rect4, "ScrollAreaDetectTask : mDetectedAreaWebView = "), new Object[0]);
            }
            Point pointM6350y = DeviceUtils.m6350y(context);
            float f11 = (1 - scrollableAreaDetector.f15013k) * pointM6350y.y;
            RemoteAppViewInfo remoteAppViewInfo8 = this.f15020f;
            ?? M7431b = remoteAppViewInfo8 != null ? remoteAppViewInfo8.m7431b(r14.f15070d) : r36;
            if (M7431b == 0) {
                arrayList = arrayList4;
                arrayList2 = arrayList5;
                point = new Point(pointM6350y.x / 2, pointM6350y.y / 2);
            } else {
                Point point2 = new Point(M7431b.centerX(), M7431b.centerY());
                RemoteAppViewInfo remoteAppViewInfo9 = this.f15020f;
                List listM7432a = r14.m7432a(remoteAppViewInfo9 != null ? remoteAppViewInfo9.m7431b(r14.f15070d) : r36);
                arrayList = arrayList4;
                loggerBase.mo6511c("targetViewCenterPos: " + point2 + ", avoidable views that intercepts drag event: " + listM7432a, new Object[0]);
                if (listM7432a.isEmpty()) {
                    arrayList2 = arrayList5;
                    if (point2.y > f11) {
                        point2.y = (int) (((pointM6350y.y / 2) + f11) / 2);
                    }
                    point = point2;
                } else {
                    Iterator it5 = listM7432a.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Iterator it6 = it5;
                            if (((Rect) it5.next()).contains(point2.x, point2.y)) {
                                Iterator it7 = listM7432a.iterator();
                                if (it7.hasNext()) {
                                    next = it7.next();
                                    if (it7.hasNext()) {
                                        int i14 = ((Rect) next).bottom;
                                        while (true) {
                                            Object next4 = it7.next();
                                            Iterator it8 = it7;
                                            int i15 = ((Rect) next4).bottom;
                                            if (i14 < i15) {
                                                i14 = i15;
                                                next = next4;
                                            }
                                            if (!it8.hasNext()) {
                                                break;
                                            }
                                            it7 = it8;
                                        }
                                    }
                                } else {
                                    next = r36;
                                }
                                Rect rect5 = (Rect) next;
                                arrayList2 = arrayList5;
                                loggerBase.mo6511c(AbstractC6317a.m14164h(rect5, "dragStartPos is in view that consumes drag event, bottommost view rect: "), new Object[0]);
                                if (rect5 != null) {
                                    int i16 = rect5.bottom + 10;
                                    point2.y = i16;
                                    if (!M7431b.contains(point2.x, i16) || point2.y > f11) {
                                        loggerBase.mo6510b("adjusted drag start position is not valid, scrollTargetViewRect: " + M7431b + ", adjustedPos: " + point2 + ", maxPosY: " + f11, new Object[0]);
                                    } else {
                                        if (point2.y > f11) {
                                            point2.y = (int) (((pointM6350y.y / 2) + f11) / 2);
                                        }
                                        point = point2;
                                    }
                                }
                                point = r36;
                            } else {
                                it5 = it6;
                            }
                        } else {
                            arrayList2 = arrayList5;
                            if (point2.y > f11) {
                                point2.y = (int) (((pointM6350y.y / 2) + f11) / 2);
                            }
                            point = point2;
                        }
                    }
                }
            }
            if (point != 0) {
                int iM7417c = m7417c();
                ScrollInfo scrollInfo = scrollableAreaDetector.f15009g;
                if (scrollInfo == null) {
                    ValueOf = r36;
                    break;
                }
                ScrollableAreaDetector.f14998m.getClass();
                Float f12 = (Float) ScrollableAreaDetector.f15002q.get(scrollInfo.f15068b);
                if (f12 == null) {
                    ValueOf = r36;
                    break;
                }
                float fFloatValue2 = f12.floatValue();
                if (!scrollInfo.f15077k.isEmpty()) {
                    ValueOf = r36;
                    break;
                }
                Rect rectM6348x = DeviceUtils.m6348x(context);
                ArrayList arrayList6 = scrollInfo.f15076j;
                if (arrayList6 != null && arrayList6.isEmpty()) {
                    ValueOf = r36;
                    break;
                }
                Iterator it9 = arrayList6.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        ValueOf = r36;
                        break;
                    }
                    Rect rectM7431b3 = ((RemoteAppViewInfo) it9.next()).m7431b(rectM6348x);
                    if ((rectM7431b3 != null ? rectM7431b3.height() : 0) > rectM6348x.height() * 0.4f) {
                        ValueOf = Float.valueOf(Math.min(fFloatValue2, (rectM6348x.height() * 0.25f) / m7417c()));
                        break;
                    }
                }
                if (ValueOf != 0) {
                    fFloatValue = ValueOf.floatValue();
                } else if (m7418d()) {
                    RemoteAppViewInfo remoteAppViewInfo10 = this.f15020f;
                    if (remoteAppViewInfo10 != null ? ScrollCaptureUtils.f13372b.contains(remoteAppViewInfo10.f15062c.get(0)) : false) {
                        fFloatValue = 5.0f;
                    } else {
                        fFloatValue = m7417c() >= 27 ? 17.0f : 15.0f;
                    }
                } else {
                    fFloatValue = 5.0f;
                }
                int i17 = (int) (iM7417c * fFloatValue);
                loggerBase.mo6511c("ScrollAreaDetectTask : Drag pos = " + point + " / scaledTouchSlop = " + iM7417c + ", distance = " + i17, new Object[0]);
                Bitmap bitmap = this.f15015a;
                if (bitmap != null) {
                    int i18 = ((Point) point).x;
                    int i19 = ((Point) point).y;
                    int i21 = scrollableAreaDetector.f15008f;
                    TouchEventInjector.Companion companion = TouchEventInjector.f15034f;
                    IBinder iBinder = scrollableAreaDetector.f15005c;
                    companion.getClass();
                    TouchEventInjector touchEventInjectorM7429a = TouchEventInjector.Companion.m7429a(context, iBinder);
                    float f13 = i18;
                    float f14 = i19;
                    if (touchEventInjectorM7429a.m7428d(0, f13, f14)) {
                        float f15 = i19 - i17;
                        ArrayList arrayListM7426b = TouchEventInjector.m7426b(f13, f14, f13, f15, 40, 0L);
                        int size = arrayListM7426b.size();
                        str = "next(...)";
                        int i22 = 0;
                        ?? r19 = point;
                        while (i22 < size) {
                            int i23 = size;
                            Object obj3 = arrayListM7426b.get(i22);
                            AbstractC6405j.m14277e(obj3, "get(...)");
                            MotionEvent motionEvent = (MotionEvent) obj3;
                            touchEventInjectorM7429a.m7428d(2, motionEvent.getX(), motionEvent.getY());
                            motionEvent.recycle();
                            ScrollCaptureUtils.m6621f(5);
                            str4 = str4;
                            r19 = r19;
                            size = i23;
                            i22++;
                            arrayListM7426b = arrayListM7426b;
                        }
                        String str5 = str4;
                        ?? r110 = r19;
                        ScrollCaptureUtils.m6621f(180L);
                        touchEventInjectorM7429a.m7428d(3, f13, f15);
                        loggerBase.m6514d("ScrollAreaDetectTask : detectScrollAreaBySlightDrag - Cancel event sent", new Object[0]);
                        ScrollInfo scrollInfo2 = scrollableAreaDetector.f15009g;
                        Bitmap bitmapM6616a = ScrollCaptureUtils.m6616a(context, 1.0f, true, scrollInfo2 != null ? scrollInfo2.f15068b : r36);
                        if (bitmapM6616a == null) {
                            loggerBase.mo6510b("detectScrollAreaBySlightDrag : Failed to capture!", new Object[0]);
                            r11 = r36;
                            r16 = r14;
                            str4 = str5;
                            z9 = true;
                            i11 = 0;
                            r17 = r110;
                        } else {
                            ScrollCaptureUtils.m6621f(200L);
                            Rect rect6 = new Rect();
                            Rect rect7 = new Rect();
                            Rect rect8 = new Rect(0, 0, bitmapM6616a.getWidth(), bitmapM6616a.getHeight());
                            boolean zM6311e0 = DeviceUtils.m6311e0(context);
                            if (zM6311e0) {
                                int i24 = rect8.left;
                                if (i24 < i21) {
                                    rect8.left = i24 + i21;
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            } else {
                                int i25 = rect8.right;
                                if (i25 > i21) {
                                    rect8.right = i25 - i21;
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            }
                            int iM7417c2 = i17 - m7417c();
                            int i26 = (iM7417c2 * 3) / 4;
                            OverlappedAreaDetector overlappedAreaDetector = new OverlappedAreaDetector(context);
                            int i27 = scrollableAreaDetector.f15007e;
                            ScrollInfo scrollInfo3 = scrollableAreaDetector.f15009g;
                            int iM8102a = overlappedAreaDetector.m8102a(bitmap, bitmapM6616a, rect8, rect6, rect7, i27, scrollInfo3 != null ? scrollInfo3.f15073g : 0.0f, false, i26, iM7417c2 - i26);
                            str4 = str5;
                            if (iM8102a != 0 || rect7.height() < scrollableAreaDetector.f15007e) {
                                r18 = r14;
                                loggerBase.mo6510b(AbstractC6317a.m14163g(i17, iM8102a, "detectScrollAreaBySlightDrag : Could not find the scroll area using slight scroll. dragDistance = ", " Result="), new Object[0]);
                                z9 = true;
                                if (iM8102a == 1) {
                                    scrollableAreaDetector.f15012j = true;
                                }
                                obj = r36;
                            } else {
                                if (z12) {
                                    if (zM6311e0) {
                                        rect6.left -= i21;
                                        rect7.left -= i21;
                                    } else {
                                        rect6.right += i21;
                                        rect7.right += i21;
                                    }
                                }
                                loggerBase.m6514d("detectScrollAreaBySlightDrag : Overlap1=" + rect6 + " Overlap2=" + rect7, new Object[0]);
                                if (rect6.top - rect7.top < 10) {
                                    loggerBase.mo6510b("Overlap rect bounds cannot be same when page is actually scrollable, so ignore false detected area", new Object[0]);
                                    obj2 = r36;
                                } else {
                                    Rect rect9 = new Rect(rect7.left, rect7.top, rect7.right, rect6.bottom);
                                    scrollableAreaDetector.f15011i = rect6.top - rect7.top;
                                    obj2 = rect9;
                                }
                                z9 = true;
                                obj = obj2;
                                r18 = r14;
                            }
                            if (ScrollableAreaDetector.f14999n) {
                                DebugImageFileUtil.m6604b(context, bitmap, "Drag_01");
                                DebugImageFileUtil.m6604b(context, bitmapM6616a, "Drag_02");
                                DebugImageFileUtil.m6605c(rect8.left + ",", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c(rect8.top + ",", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c(rect8.right + ",", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c(rect8.bottom + ",", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c(scrollableAreaDetector.f15007e + ",", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c("2.0\n", "findOverlappedArea_parameters");
                                DebugImageFileUtil.m6605c(iM8102a + "\n", "findOverlappedArea_result");
                            }
                            i11 = 0;
                            loggerBase.m6514d("ScrollAreaDetectTask :  : detectScrollAreaBySlightDrag - Finish", new Object[0]);
                            r11 = obj;
                            r16 = r18;
                            r17 = r110;
                        }
                    } else {
                        z9 = true;
                        i11 = 0;
                        loggerBase.mo6510b("detectScrollAreaBySlightDrag : Failed to drag!", new Object[0]);
                    }
                    this.f15017c = r11;
                    loggerBase.mo6511c(AbstractC6317a.m14164h(r11, "ScrollAreaDetectTask : Detected area by slight drag = "), new Object[i11]);
                    remoteAppViewInfo = this.f15020f;
                    if (remoteAppViewInfo != null || map.get(Integer.valueOf(remoteAppViewInfo.f15060a)) == null) {
                        r5 = r17;
                    } else {
                        RemoteAppViewInfo remoteAppViewInfo11 = this.f15020f;
                        ?? r20 = r17;
                        this.f15018d = m7415a((RemoteAppViewInfo) map.get(remoteAppViewInfo11 != null ? Integer.valueOf(remoteAppViewInfo11.f15060a) : r36), ((Point) r20).y);
                        r5 = r20;
                    }
                    if (this.f15018d == null) {
                        Collection collectionValues = map.values();
                        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                        r12 = r16;
                        for (RemoteAppViewInfo remoteAppViewInfo12 : AbstractC7332o.m15754p0(collectionValues, new Comparator() { // from class: com.samsung.android.app.smartcapture.screenshot.scroll.ScrollableAreaDetector$ScrollAreaDetectTask$doInBackground$$inlined$sortedByDescending$1
                            @Override // java.util.Comparator
                            public final int compare(Object obj4, Object obj5) {
                                Rect rectM7431b4;
                                Rect rectM7431b5;
                                RemoteAppViewInfo remoteAppViewInfo13 = (RemoteAppViewInfo) obj5;
                                int iHeight3 = 0;
                                ScrollInfo scrollInfo4 = r12;
                                Integer numValueOf = Integer.valueOf((remoteAppViewInfo13 == null || (rectM7431b5 = remoteAppViewInfo13.m7431b(scrollInfo4.f15071e)) == null) ? 0 : rectM7431b5.height());
                                RemoteAppViewInfo remoteAppViewInfo14 = (RemoteAppViewInfo) obj4;
                                if (remoteAppViewInfo14 != null && (rectM7431b4 = remoteAppViewInfo14.m7431b(scrollInfo4.f15071e)) != null) {
                                    iHeight3 = rectM7431b4.height();
                                }
                                return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(iHeight3));
                            }
                        })) {
                            if (remoteAppViewInfo12 == null) {
                                remoteAppViewInfo3 = this.f15020f;
                                if (remoteAppViewInfo3 == null && remoteAppViewInfo12.f15060a == remoteAppViewInfo3.f15060a) {
                                    z11 = z9;
                                } else {
                                    z11 = false;
                                }
                                if (!z11) {
                                    rectM7415a = m7415a(remoteAppViewInfo12, ((Point) r5).y);
                                    this.f15018d = rectM7415a;
                                    if (rectM7415a != null) {
                                        this.f15020f = remoteAppViewInfo12;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else {
                        r12 = r16;
                    }
                    rect = this.f15018d;
                    if (rect != null) {
                        rect.bottom -= 5;
                    }
                    loggerBase.mo6511c(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : Detected area by check child = "), new Object[0]);
                    if (this.f15020f == null && (rect2 = this.f15017c) != null) {
                        if (arrayList2.isEmpty()) {
                            arrayList3 = arrayList;
                        } else {
                            arrayList3 = arrayList2;
                        }
                        AbstractC6405j.m14275c(arrayList3);
                        it = arrayList3.iterator();
                        str2 = str4;
                        AbstractC6405j.m14277e(it, str2);
                        r13 = r36;
                        while (it.hasNext()) {
                            Object next5 = it.next();
                            String str6 = str;
                            AbstractC6405j.m14277e(next5, str6);
                            RemoteAppViewInfo remoteAppViewInfo13 = (RemoteAppViewInfo) next5;
                            rectM7431b = remoteAppViewInfo13.m7431b(r12.f15070d);
                            if (rectM7431b == null && rectM7431b.contains(rect2)) {
                                if (r13 == 0) {
                                    r13 = remoteAppViewInfo13;
                                } else {
                                    Rect rect10 = remoteAppViewInfo13.f15061b;
                                    Rect rect11 = r13.f15061b;
                                    AbstractC6405j.m14275c(rect10);
                                    int iHeight3 = rect10.height() * rect10.width();
                                    AbstractC6405j.m14275c(rect11);
                                    if (iHeight3 <= rect11.height() * rect11.width()) {
                                        r13 = remoteAppViewInfo13;
                                    }
                                }
                            }
                            str = str6;
                            r13 = r13;
                        }
                        str3 = str;
                        if (r13 == 0) {
                            i12 = 0;
                            r12.f15067a.mo6510b("getMinSizedView : Could not find completely containing view.", new Object[0]);
                            it2 = arrayList3.iterator();
                            AbstractC6405j.m14277e(it2, str2);
                            while (it2.hasNext()) {
                                Object next6 = it2.next();
                                AbstractC6405j.m14277e(next6, str3);
                                remoteAppViewInfo2 = (RemoteAppViewInfo) next6;
                                rect3 = new Rect(remoteAppViewInfo2.f15061b);
                                if (!rect3.intersect(rect2)) {
                                    if (r13 == 0) {
                                        iWidth = rect3.width();
                                        iHeight = rect3.height();
                                    } else if (rect3.height() * rect3.width() >= i12) {
                                        iWidth = rect3.width();
                                        iHeight = rect3.height();
                                    }
                                    i12 = iHeight * iWidth;
                                    r13 = remoteAppViewInfo2;
                                }
                            }
                        }
                        this.f15020f = r13;
                    }
                } else {
                    z9 = true;
                    i11 = 0;
                }
                r11 = r36;
                r16 = r14;
                r17 = point;
                this.f15017c = r11;
                loggerBase.mo6511c(AbstractC6317a.m14164h(r11, "ScrollAreaDetectTask : Detected area by slight drag = "), new Object[i11]);
                remoteAppViewInfo = this.f15020f;
                if (remoteAppViewInfo != null) {
                    r5 = r17;
                } else {
                    r5 = r17;
                }
                if (this.f15018d == null) {
                    Collection collectionValues2 = map.values();
                    AbstractC6405j.m14277e(collectionValues2, "<get-values>(...)");
                    r12 = r16;
                    while (r1.hasNext()) {
                        if (remoteAppViewInfo12 == null) {
                            remoteAppViewInfo3 = this.f15020f;
                            if (remoteAppViewInfo3 == null) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                rectM7415a = m7415a(remoteAppViewInfo12, ((Point) r5).y);
                                this.f15018d = rectM7415a;
                                if (rectM7415a != null) {
                                    this.f15020f = remoteAppViewInfo12;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    r12 = r16;
                }
                rect = this.f15018d;
                if (rect != null) {
                    rect.bottom -= 5;
                }
                loggerBase.mo6511c(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : Detected area by check child = "), new Object[0]);
                if (this.f15020f == null) {
                    if (arrayList2.isEmpty()) {
                        arrayList3 = arrayList2;
                    } else {
                        arrayList3 = arrayList;
                    }
                    AbstractC6405j.m14275c(arrayList3);
                    it = arrayList3.iterator();
                    str2 = str4;
                    AbstractC6405j.m14277e(it, str2);
                    r13 = r36;
                    while (it.hasNext()) {
                        Object next7 = it.next();
                        String str7 = str;
                        AbstractC6405j.m14277e(next7, str7);
                        RemoteAppViewInfo remoteAppViewInfo14 = (RemoteAppViewInfo) next7;
                        rectM7431b = remoteAppViewInfo14.m7431b(r12.f15070d);
                        if (rectM7431b == null) {
                        }
                        str = str7;
                        r13 = r13;
                    }
                    str3 = str;
                    if (r13 == 0) {
                        i12 = 0;
                        r12.f15067a.mo6510b("getMinSizedView : Could not find completely containing view.", new Object[0]);
                        it2 = arrayList3.iterator();
                        AbstractC6405j.m14277e(it2, str2);
                        while (it2.hasNext()) {
                            Object next8 = it2.next();
                            AbstractC6405j.m14277e(next8, str3);
                            remoteAppViewInfo2 = (RemoteAppViewInfo) next8;
                            rect3 = new Rect(remoteAppViewInfo2.f15061b);
                            if (!rect3.intersect(rect2)) {
                                if (r13 == 0) {
                                    iWidth = rect3.width();
                                    iHeight = rect3.height();
                                } else if (rect3.height() * rect3.width() >= i12) {
                                    iWidth = rect3.width();
                                    iHeight = rect3.height();
                                }
                                i12 = iHeight * iWidth;
                                r13 = remoteAppViewInfo2;
                            }
                        }
                    }
                    this.f15020f = r13;
                }
            }
            return r36;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0216  */
        /* JADX WARN: Code duplicated, block: B:103:0x0233  */
        /* JADX WARN: Code duplicated, block: B:105:0x0237  */
        /* JADX WARN: Code duplicated, block: B:90:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:96:0x0202  */
        /* JADX WARN: Code duplicated, block: B:98:0x0205  */
        /* JADX WARN: Instruction removed from duplicated block: B:100:0x0216, please report this as an issue */
        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r29) {
            float f11;
            int i11;
            Rect rect;
            Rect rect2;
            int iHeight;
            int i12;
            int i13;
            Rect rectM6336r;
            Rect rectM6328n;
            Rect rect3;
            Rect rect4;
            Rect rect5;
            boolean zContains;
            Boolean boolValueOf;
            ScrollableAreaDetector scrollableAreaDetector = ScrollableAreaDetector.this;
            LoggerBase loggerBase = scrollableAreaDetector.f15004b;
            float f12 = scrollableAreaDetector.f15013k;
            Context context = scrollableAreaDetector.f15003a;
            loggerBase.m6514d("ScrollAreaDetectTask : onPostExecute", new Object[0]);
            super.onPostExecute(r29);
            RemoteAppViewInfo remoteAppViewInfo = this.f15020f;
            float f13 = 0.3f;
            if (remoteAppViewInfo != null) {
                ScrollInfo scrollInfo = scrollableAreaDetector.f15009g;
                if (scrollInfo == null) {
                    loggerBase.mo6510b("Invalid request: scrollInfo is null", new Object[0]);
                    i13 = 0;
                    f13 = 0.3f;
                    f11 = 0.6f;
                    rect = null;
                } else {
                    loggerBase.mo6511c(AbstractC2834b.m8492i("ScrollAreaDetectTask : Final target view = ", remoteAppViewInfo.m7430a()), new Object[0]);
                    float f14 = scrollInfo.f15072f;
                    if (f14 != 1.0f) {
                        loggerBase.mo6511c("DSS scaling required: " + f14, new Object[0]);
                        RemoteAppViewInfo remoteAppViewInfo2 = this.f15020f;
                        AbstractC6405j.m14275c(remoteAppViewInfo2);
                        ScrollableAreaDetector.m7413a(scrollableAreaDetector, remoteAppViewInfo2.f15061b, f14);
                        ScrollableAreaDetector.m7413a(scrollableAreaDetector, this.f15018d, f14);
                        ScrollableAreaDetector.m7413a(scrollableAreaDetector, scrollInfo.f15070d, f14);
                        ScrollableAreaDetector.m7413a(scrollableAreaDetector, scrollInfo.f15071e, f14);
                    }
                    Rect rectM7431b = remoteAppViewInfo.m7431b(scrollInfo.f15070d);
                    rect = this.f15017c;
                    if (rect == null && this.f15019e == null) {
                        Rect rect6 = this.f15018d;
                        if (rect6 != null) {
                            rectM7431b = rect6;
                        } else if (!m7418d()) {
                            rectM7431b = scrollInfo.f15071e;
                        }
                        rect = rectM7431b;
                        f11 = 0.6f;
                        i13 = 2;
                    } else {
                        Rect rect7 = this.f15018d;
                        f11 = 0.6f;
                        if (rect7 == null && this.f15019e == null) {
                            if (rect != null && rectM7431b != null) {
                                rect.left = rectM7431b.left;
                                rect.right = rectM7431b.right;
                            }
                            i13 = 1;
                        } else {
                            Rect rect8 = this.f15019e;
                            if (rect8 != null) {
                                Rect rectM6348x = scrollInfo.f15070d;
                                if (rectM6348x == null) {
                                    rectM6348x = DeviceUtils.m6348x(context);
                                }
                                int iHeight2 = (int) (rectM6348x.height() * 0.2f);
                                if (!DeviceUtils.m6309d0(context) && DeviceUtils.m6307c0(context)) {
                                    iHeight2 = (int) (rectM6348x.height() * 0.3f);
                                }
                                if (rect8.top < iHeight2) {
                                    rect8.top = iHeight2;
                                }
                                int iHeight3 = rect8.height();
                                Rect rect9 = this.f15017c;
                                if (rect9 != null) {
                                    rect9.height();
                                }
                                Rect rectM6336r2 = DeviceUtils.m6336r(context);
                                int iHeight4 = DeviceUtils.m6328n(context, rectM6336r2.width(), rectM6336r2.height(), true, false).height();
                                int i14 = (int) (iHeight4 * f12);
                                if (rect8.bottom >= iHeight4 - 5 && iHeight3 > i14 * 2) {
                                    Rect rect10 = this.f15017c;
                                    rect8.bottom = iHeight4 - Math.min(iHeight4 - (rect10 != null ? rect10.bottom : 0), i14);
                                }
                                loggerBase.mo6511c(AbstractC6317a.m14164h(rect8, "ScrollAreaDetectTask onPostExecute() : mDetectedAreaWebView (adjusted) = "), new Object[0]);
                                rect = this.f15019e;
                                i13 = 3;
                            } else {
                                f13 = 0.3f;
                                if (rect7 != null) {
                                    if (rect != null) {
                                        int iHeight5 = rect.height();
                                        int iHeight6 = rect7.height();
                                        loggerBase.mo6511c(AbstractC6317a.m14163g(iHeight5, iHeight6, "ScrollAreaDetectTask : By SlightDrag = ", " By CheckChild = "), new Object[0]);
                                        int iHeight7 = DeviceUtils.m6326m(context, Boolean.FALSE).height();
                                        float f15 = iHeight7;
                                        int i15 = (int) (scrollableAreaDetector.f15014l * f15);
                                        int i16 = rect7.top;
                                        int i17 = rect.top;
                                        if (i16 < i17 && i16 < i15 && iHeight6 > i15 * 2) {
                                            rect7.top = Math.min(i17, i15);
                                        }
                                        int i18 = (int) (f15 * f12);
                                        int i19 = rect7.bottom;
                                        if (i19 >= iHeight7 - i18 && iHeight6 > i18 * 2) {
                                            rect7.bottom = iHeight7 - Math.min(iHeight7 - rect.bottom, i18);
                                        } else if (iHeight6 < iHeight5 * 0.6f) {
                                            if (Math.min(rect.bottom, i19) - Math.max(rect.top, rect7.top) > scrollableAreaDetector.f15007e) {
                                                rect.intersect(rect7);
                                            }
                                            i13 = 1;
                                        }
                                        i13 = 2;
                                    } else {
                                        i13 = 0;
                                    }
                                    i12 = 1;
                                } else {
                                    i12 = 1;
                                    i13 = 0;
                                }
                                if (i13 == i12) {
                                    rect = this.f15017c;
                                    if (rect != null && rectM7431b != null) {
                                        rect.left = rectM7431b.left;
                                        rect.right = rectM7431b.right;
                                    }
                                } else {
                                    rect = this.f15018d;
                                }
                            }
                            rectM6336r = scrollInfo.f15070d;
                            if (rectM6336r == null) {
                                rectM6336r = DeviceUtils.m6336r(context);
                            }
                            rectM6328n = DeviceUtils.m6328n(context, rectM6336r.width(), rectM6336r.height(), true, false);
                            if (rect != null) {
                                zContains = rectM6328n.contains(rect);
                                boolValueOf = Boolean.valueOf(zContains);
                                if (zContains) {
                                    boolValueOf = null;
                                }
                                if (boolValueOf != null) {
                                    loggerBase.m6514d(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - Final detection area exceeds screen bounds. Area = "), new Object[0]);
                                    if (!rect.intersect(rectM6328n)) {
                                        loggerBase.m6514d("ScrollAreaDetectTask : onPostExecute - finalDetectedArea = " + rect + " screenRect = " + rectM6328n, new Object[0]);
                                    }
                                }
                            }
                            rect3 = remoteAppViewInfo.f15061b;
                            if (rect3 != null) {
                                rect4 = scrollInfo.f15070d;
                                if (rect4 != null) {
                                    rect4.contains(rect3);
                                }
                                loggerBase.m6514d(AbstractC6317a.m14164h(rect3, "ScrollAreaDetectTask : onPostExecute - View area exceeds screen bounds. Area = "), new Object[0]);
                                rect5 = scrollInfo.f15070d;
                                if (rect5 != null && !rect3.intersect(rect5)) {
                                    loggerBase.m6514d("ScrollAreaDetectTask : onPostExecute - mFinalScrollableViewInfo.mRect = " + rect3 + " screenRect = " + rectM6328n, new Object[0]);
                                }
                            }
                        }
                    }
                    rectM6336r = scrollInfo.f15070d;
                    if (rectM6336r == null) {
                        rectM6336r = DeviceUtils.m6336r(context);
                    }
                    rectM6328n = DeviceUtils.m6328n(context, rectM6336r.width(), rectM6336r.height(), true, false);
                    if (rect != null) {
                        zContains = rectM6328n.contains(rect);
                        boolValueOf = Boolean.valueOf(zContains);
                        if (zContains) {
                            boolValueOf = null;
                        }
                        if (boolValueOf != null) {
                            loggerBase.m6514d(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - Final detection area exceeds screen bounds. Area = "), new Object[0]);
                            if (!rect.intersect(rectM6328n)) {
                                loggerBase.m6514d("ScrollAreaDetectTask : onPostExecute - finalDetectedArea = " + rect + " screenRect = " + rectM6328n, new Object[0]);
                            }
                        }
                    }
                    rect3 = remoteAppViewInfo.f15061b;
                    if (rect3 != null) {
                        rect4 = scrollInfo.f15070d;
                        if (rect4 != null) {
                            rect4.contains(rect3);
                        }
                        loggerBase.m6514d(AbstractC6317a.m14164h(rect3, "ScrollAreaDetectTask : onPostExecute - View area exceeds screen bounds. Area = "), new Object[0]);
                        rect5 = scrollInfo.f15070d;
                        if (rect5 != null) {
                            loggerBase.m6514d("ScrollAreaDetectTask : onPostExecute - mFinalScrollableViewInfo.mRect = " + rect3 + " screenRect = " + rectM6328n, new Object[0]);
                        }
                    }
                }
                i11 = i13;
            } else {
                f13 = 0.3f;
                f11 = 0.6f;
                i11 = 0;
                rect = null;
            }
            loggerBase.mo6511c("ScrollAreaDetectTask : onPostExecute - Detected type=" + i11 + " area=" + rect, new Object[0]);
            RemoteAppViewInfo remoteAppViewInfo3 = this.f15020f;
            if (remoteAppViewInfo3 != null) {
                ScrollableViewDetector.f15023d.m7424a(context);
                if (ScrollableViewDetector.m7420e(this.f15020f) && (rect2 = remoteAppViewInfo3.f15061b) != null) {
                    int iHeight8 = (int) (rect2.height() * f13);
                    int iHeight9 = (int) (rect2.height() * 0.7f);
                    loggerBase.mo6511c("ScrollAreaDetectTask : onPostExecute - Chromium detected.  /  detectedScrollableArea=" + rect + "  /  detectedHeight=" + (rect != null ? Integer.valueOf(rect.height()) : null) + "  /  webBrowserRect=" + rect2 + "  /  minHeight=" + iHeight8, new Object[0]);
                    if (rect == null) {
                        rect = new Rect(rect2);
                    }
                    if (rect.height() < iHeight8) {
                        int i21 = iHeight8 / 2;
                        rect.top = rect2.centerY() - i21;
                        rect.bottom = rect2.centerY() + i21;
                        loggerBase.mo6510b(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - Too small scroll area. Adjusted area = "), new Object[0]);
                    } else if (rect.height() > iHeight9) {
                        float fHeight = rect.height() - iHeight9;
                        rect.top += (int) (fHeight * f11);
                        rect.bottom -= (int) (fHeight * 0.4f);
                        loggerBase.mo6510b(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - Too large scroll area. Adjusted area = "), new Object[0]);
                    }
                    Rect rect11 = remoteAppViewInfo3.f15066g;
                    if (rect11 != null) {
                        int i22 = rect.bottom;
                        int i23 = rect11.bottom;
                        if (i22 > i23) {
                            rect.bottom = i23;
                            loggerBase.mo6511c(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - adjusted area due to browser toolbar = "), new Object[0]);
                        }
                    }
                    if (DeviceUtils.m6298W(context)) {
                        if (rect11 != null) {
                            ScrollInfo scrollInfo2 = scrollableAreaDetector.f15009g;
                            if (scrollInfo2 == null || scrollInfo2.f15071e == null) {
                                iHeight = 0;
                            } else {
                                Rect rect12 = scrollInfo2.f15070d;
                                int iHeight10 = rect12 != null ? rect12.height() : 0;
                                ScrollInfo scrollInfo3 = scrollableAreaDetector.f15009g;
                                AbstractC6405j.m14275c(scrollInfo3);
                                Rect rect13 = scrollInfo3.f15071e;
                                iHeight = iHeight10 - (rect13 != null ? rect13.height() : 0);
                            }
                            rect.top += iHeight;
                            rect.bottom -= iHeight;
                            rect2 = rect11;
                        }
                        rect.bottom -= (int) (rect2.height() * 0.05f);
                        rect.right -= (int) (rect2.width() * 0.25f);
                        loggerBase.mo6511c(AbstractC6317a.m14164h(rect, "ScrollAreaDetectTask : onPostExecute - Adjusted detectedArea (fold main screen) = "), new Object[0]);
                    }
                }
            }
            Rect rect14 = rect;
            C3058g c3058g = scrollableAreaDetector.f15006d;
            if (c3058g != null) {
                c3058g.mo7364f(new DetectionResult(rect14, i11, scrollableAreaDetector.f15010h, this.f15020f, scrollableAreaDetector.f15009g, this.f15015a, scrollableAreaDetector.f15012j, scrollableAreaDetector.f15011i, 128));
            }
        }
    }

    public ScrollableAreaDetector(Context mContext) {
        AbstractC6405j.m14278f(mContext, "mContext");
        this.f15003a = mContext;
        Logger.f13199a.getClass();
        this.f15004b = Logger.Companion.m6513b("ScrollableAreaDetector");
        this.f15013k = 0.15f;
        this.f15014l = 0.2f;
        f14999n = ScrollCaptureUtils.m6619d();
        if (DeviceUtils.m6309d0(mContext) || !DeviceUtils.m6307c0(mContext)) {
            return;
        }
        this.f15013k = 0.33f;
    }

    /* JADX INFO: renamed from: a */
    public static final void m7413a(ScrollableAreaDetector scrollableAreaDetector, Rect rect, float f11) {
        scrollableAreaDetector.getClass();
        if (rect != null) {
            rect.left = (int) (rect.left * f11);
            rect.top = (int) (rect.top * f11);
            rect.right = (int) (rect.right * f11);
            rect.bottom = (int) (rect.bottom * f11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m7414b(RemoteAppViewInfo remoteAppViewInfo, RemoteAppViewInfo remoteAppViewInfo2, int i11, float f11) {
        RemoteAppViewInfo remoteAppViewInfo3;
        int i12;
        LoggerBase loggerBase = this.f15004b;
        if (remoteAppViewInfo == null || remoteAppViewInfo2 == null) {
            loggerBase.mo6510b("estimateScrolledHeight : Incorrect parameter!", new Object[0]);
            return 0;
        }
        if (remoteAppViewInfo.f15060a != remoteAppViewInfo2.f15060a) {
            loggerBase.mo6510b("estimateScrolledHeight : Not same view", new Object[0]);
            return 0;
        }
        RemoteAppViewInfo remoteAppViewInfo4 = null;
        if (remoteAppViewInfo.f15063d.isEmpty()) {
            loggerBase.mo6510b("estimateScrolledHeight : There is no child view before scroll", new Object[0]);
            remoteAppViewInfo3 = null;
        } else {
            int size = remoteAppViewInfo.f15063d.size() - 1;
            int i13 = size;
            while (true) {
                if (-1 >= i13) {
                    remoteAppViewInfo3 = null;
                    break;
                }
                Object obj = remoteAppViewInfo.f15063d.get(i13);
                AbstractC6405j.m14277e(obj, "get(...)");
                remoteAppViewInfo3 = (RemoteAppViewInfo) obj;
                Rect rect = remoteAppViewInfo3.f15061b;
                if ((rect != null ? rect.top : 0) <= i11) {
                    if ((rect != null ? rect.bottom : 0) >= i11) {
                        break;
                    }
                }
                i13--;
            }
            if (remoteAppViewInfo3 == null) {
                loggerBase.mo6510b("childBeforeScroll is null as dragStartY lies outside view bounds", new Object[0]);
                while (-1 < size) {
                    Object obj2 = remoteAppViewInfo.f15063d.get(size);
                    AbstractC6405j.m14277e(obj2, "get(...)");
                    RemoteAppViewInfo remoteAppViewInfo5 = (RemoteAppViewInfo) obj2;
                    Rect rect2 = remoteAppViewInfo5.f15061b;
                    if ((rect2 != null ? rect2.bottom : 0) < i11) {
                        remoteAppViewInfo3 = remoteAppViewInfo5;
                        break;
                    }
                    size--;
                }
            }
            loggerBase.mo6511c("estimateScrolledHeight : Child before scroll : " + remoteAppViewInfo3, new Object[0]);
        }
        if (remoteAppViewInfo3 != null) {
            int i14 = remoteAppViewInfo3.f15060a;
            if (remoteAppViewInfo2.f15063d.isEmpty()) {
                Log.m6502b("RemoteAppViewInfo", "findChildViewByHashCode : There is no child information");
            } else {
                Iterator it = remoteAppViewInfo2.f15063d.iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC6405j.m14277e(next, "next(...)");
                    RemoteAppViewInfo remoteAppViewInfo6 = (RemoteAppViewInfo) next;
                    if (remoteAppViewInfo6.f15060a == i14) {
                        remoteAppViewInfo4 = remoteAppViewInfo6;
                        break;
                    }
                }
            }
            if (remoteAppViewInfo4 != null) {
                loggerBase.mo6511c("estimateScrolledHeight : Child after scroll : " + remoteAppViewInfo4, new Object[0]);
                Rect rect3 = remoteAppViewInfo3.f15061b;
                if (rect3 != null) {
                    int i15 = rect3.top;
                    Rect rect4 = remoteAppViewInfo4.f15061b;
                    i12 = i15 - (rect4 != null ? rect4.top : 0);
                }
            } else {
                loggerBase.mo6510b("estimateScrolledHeight : Could not find child view after scroll", new Object[0]);
                loggerBase.m6514d("estimateScrolledHeight : Before scroll : " + remoteAppViewInfo, new Object[0]);
                loggerBase.m6514d("estimateScrolledHeight : After scroll : " + remoteAppViewInfo2, new Object[0]);
            }
            i12 = 0;
        } else {
            i12 = 0;
        }
        if (f11 != 1.0f) {
            i12 = (int) (i12 * f11);
        }
        loggerBase.mo6511c(AbstractC8471a.m17545f(i12, "estimateScrolledHeight : Scrolled height = "), new Object[0]);
        return i12;
    }
}
