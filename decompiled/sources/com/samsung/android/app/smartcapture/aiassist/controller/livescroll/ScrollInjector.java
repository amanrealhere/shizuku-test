package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.fragment.app.AbstractActivityC0464l0;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.content.smartclip.SemRemoteAppDataExtractionManager;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mh.RunnableC7278k;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollInjector;", "", "TouchPoint", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollInjector {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f11497m = 0;

    /* JADX INFO: renamed from: a */
    public final Function0 f11498a;

    /* JADX INFO: renamed from: b */
    public final Context f11499b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11500c;

    /* JADX INFO: renamed from: d */
    public SemRemoteAppDataExtractionManager f11501d;

    /* JADX INFO: renamed from: e */
    public IBinder f11502e;

    /* JADX INFO: renamed from: f */
    public int f11503f;

    /* JADX INFO: renamed from: g */
    public int f11504g;

    /* JADX INFO: renamed from: h */
    public long f11505h;

    /* JADX INFO: renamed from: i */
    public long f11506i;

    /* JADX INFO: renamed from: j */
    public long f11507j;

    /* JADX INFO: renamed from: k */
    public final C6866o f11508k;

    /* JADX INFO: renamed from: l */
    public volatile Handler f11509l;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollInjector$Companion;", "", "<init>", "()V", "TAG", "", "THREAD_NAME", "DEFAULT_DEVICE_ID", "", "DEFAULT_PRESSURE", "", "DEFAULT_SIZE", "MAX_PACE_GAP_MS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollInjector$TouchPoint;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TouchPoint {

        /* JADX INFO: renamed from: a */
        public final int f11510a;

        /* JADX INFO: renamed from: b */
        public final float f11511b;

        /* JADX INFO: renamed from: c */
        public final float f11512c;

        /* JADX INFO: renamed from: d */
        public final float f11513d;

        /* JADX INFO: renamed from: e */
        public final float f11514e;

        public TouchPoint(float f11, float f12, float f13, float f14, int i11) {
            this.f11510a = i11;
            this.f11511b = f11;
            this.f11512c = f12;
            this.f11513d = f13;
            this.f11514e = f14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TouchPoint)) {
                return false;
            }
            TouchPoint touchPoint = (TouchPoint) obj;
            return this.f11510a == touchPoint.f11510a && Float.compare(this.f11511b, touchPoint.f11511b) == 0 && Float.compare(this.f11512c, touchPoint.f11512c) == 0 && Float.compare(this.f11513d, touchPoint.f11513d) == 0 && Float.compare(this.f11514e, touchPoint.f11514e) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f11514e) + AbstractC0073a.m149a(this.f11513d, AbstractC0073a.m149a(this.f11512c, AbstractC0073a.m149a(this.f11511b, Integer.hashCode(this.f11510a) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TouchPoint(id=");
            sb2.append(this.f11510a);
            sb2.append(", x=");
            sb2.append(this.f11511b);
            sb2.append(", y=");
            AbstractC2834b.m8481B(sb2, this.f11512c, ", pressure=", this.f11513d, ", size=");
            sb2.append(this.f11514e);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        new Companion(0);
    }

    public ScrollInjector(AbstractActivityC0464l0 abstractActivityC0464l0, Function0 function0) {
        this.f11498a = function0;
        Context applicationContext = abstractActivityC0464l0.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f11499b = applicationContext;
        Logger.f13199a.getClass();
        this.f11500c = Logger.Companion.m6513b("ScrollInjector");
        this.f11508k = AbstractC11248pe.m20529b(new C4291c(22));
    }

    /* JADX INFO: renamed from: a */
    public static void m5868a(ScrollInjector scrollInjector, IBinder iBinder, float f11, float f12, long j11, float f13, float f14) {
        scrollInjector.f11502e = null;
        LoggerBase loggerBase = scrollInjector.f11500c;
        if (iBinder == null) {
            loggerBase.mo6510b("beginMulti ignored: window token is null", new Object[0]);
            return;
        }
        try {
            if (((Boolean) scrollInjector.f11498a.invoke()).booleanValue()) {
                if (scrollInjector.f11501d == null) {
                    scrollInjector.f11501d = new SemRemoteAppDataExtractionManager(scrollInjector.f11499b);
                }
                scrollInjector.f11502e = iBinder;
                scrollInjector.f11503f = (int) f11;
                scrollInjector.f11504g = (int) f12;
                scrollInjector.f11505h = j11;
                scrollInjector.m5872e(0, AbstractC7333p.m15779i(new TouchPoint(f11, f12, f13, f14, 0)), j11);
            }
        } catch (Throwable th2) {
            scrollInjector.f11502e = null;
            loggerBase.mo6510b(AbstractC2834b.m8492i("beginMulti failed: ", th2.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5869b(ScrollInjector scrollInjector, IBinder iBinder, float f11, float f12, long j11, float f13, float f14) {
        scrollInjector.f11502e = null;
        LoggerBase loggerBase = scrollInjector.f11500c;
        if (iBinder == null) {
            loggerBase.mo6510b("begin ignored: window token is null", new Object[0]);
            return;
        }
        try {
            if (((Boolean) scrollInjector.f11498a.invoke()).booleanValue()) {
                if (scrollInjector.f11501d == null) {
                    scrollInjector.f11501d = new SemRemoteAppDataExtractionManager(scrollInjector.f11499b);
                }
                scrollInjector.f11502e = iBinder;
                scrollInjector.f11503f = (int) f11;
                scrollInjector.f11504g = (int) f12;
                scrollInjector.f11505h = j11;
                scrollInjector.m5870c(f11, f12, f13, f14, 0, j11);
            }
        } catch (Throwable th2) {
            scrollInjector.f11502e = null;
            loggerBase.mo6510b(AbstractC2834b.m8492i("begin failed: ", th2.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5870c(float f11, float f12, float f13, float f14, int i11, long j11) {
        IBinder iBinder = this.f11502e;
        if (iBinder == null) {
            return;
        }
        float f15 = f13 > 0.0f ? f13 : 1.0f;
        float f16 = f14 > 0.0f ? f14 : 1.0f;
        long j12 = this.f11505h;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.clear();
        pointerProperties.id = 0;
        pointerProperties.toolType = 1;
        MotionEvent.PointerProperties[] pointerPropertiesArr = {pointerProperties};
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.clear();
        pointerCoords.x = f11;
        pointerCoords.y = f12;
        pointerCoords.pressure = f15;
        pointerCoords.size = f16;
        MotionEvent motionEventObtain = MotionEvent.obtain(j12, j11, i11, 1, pointerPropertiesArr, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, ((Number) this.f11508k.getValue()).intValue(), 0, 4098, 0);
        AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
        m5871d(motionEventObtain, iBinder);
    }

    /* JADX INFO: renamed from: d */
    public final void m5871d(MotionEvent motionEvent, IBinder iBinder) {
        try {
            if (motionEvent.getActionMasked() != 0) {
                long eventTime = (motionEvent.getEventTime() - this.f11506i) - (SystemClock.uptimeMillis() - this.f11507j);
                if (eventTime > 0) {
                    if (eventTime > 64) {
                        eventTime = 64;
                    }
                    Thread.sleep(eventTime);
                }
            }
            this.f11506i = motionEvent.getEventTime();
            this.f11507j = SystemClock.uptimeMillis();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(motionEvent);
            SemRemoteAppDataExtractionManager semRemoteAppDataExtractionManager = this.f11501d;
            if (semRemoteAppDataExtractionManager == null || !semRemoteAppDataExtractionManager.injectInputEvent(this.f11503f, this.f11504g, arrayList, false, iBinder) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.f11502e = null;
            }
        } finally {
            this.f11502e = null;
            motionEvent.recycle();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5872e(int i11, List list, long j11) {
        IBinder iBinder = this.f11502e;
        if (iBinder == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TouchPoint touchPoint = (TouchPoint) it.next();
            float f11 = touchPoint.f11513d;
            float f12 = f11 > 0.0f ? f11 : 1.0f;
            float f13 = touchPoint.f11514e;
            arrayList.add(new TouchPoint(touchPoint.f11511b, touchPoint.f11512c, f12, f13 > 0.0f ? f13 : 1.0f, touchPoint.f11510a));
        }
        long j12 = this.f11505h;
        int size = arrayList.size();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[size];
        for (int i12 = 0; i12 < size; i12++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.clear();
            pointerProperties.id = ((TouchPoint) arrayList.get(i12)).f11510a;
            pointerProperties.toolType = 1;
            pointerPropertiesArr[i12] = pointerProperties;
        }
        int size2 = arrayList.size();
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[size2];
        for (int i13 = 0; i13 < size2; i13++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.clear();
            pointerCoords.x = ((TouchPoint) arrayList.get(i13)).f11511b;
            pointerCoords.y = ((TouchPoint) arrayList.get(i13)).f11512c;
            pointerCoords.pressure = ((TouchPoint) arrayList.get(i13)).f11513d;
            pointerCoords.size = ((TouchPoint) arrayList.get(i13)).f11514e;
            pointerCoordsArr[i13] = pointerCoords;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(j12, j11, i11, arrayList.size(), pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, ((Number) this.f11508k.getValue()).intValue(), 0, 4098, 0);
        AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
        m5871d(motionEventObtain, iBinder);
    }

    /* JADX INFO: renamed from: f */
    public final void m5873f(long j11, List list) {
        Handler handler = this.f11509l;
        if (handler == null) {
            return;
        }
        handler.post(new RunnableC7278k(this, list, j11, 0));
    }
}
