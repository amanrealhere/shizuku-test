package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.content.smartclip.SemRemoteAppDataExtractionManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/TouchEventInjector;", "", "TouchTransaction", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TouchEventInjector {

    /* JADX INFO: renamed from: f */
    public static final Companion f15034f = new Companion(0);

    /* JADX INFO: renamed from: g */
    public static volatile TouchEventInjector f15035g;

    /* JADX INFO: renamed from: a */
    public Context f15036a;

    /* JADX INFO: renamed from: b */
    public IBinder f15037b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f15038c;

    /* JADX INFO: renamed from: d */
    public final SemRemoteAppDataExtractionManager f15039d;

    /* JADX INFO: renamed from: e */
    public TouchTransaction f15040e;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/TouchEventInjector$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/TouchEventInjector;", "instance", "Lcom/samsung/android/app/smartcapture/screenshot/scroll/TouchEventInjector;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static TouchEventInjector m7429a(Context context, IBinder iBinder) {
            AbstractC6405j.m14278f(context, "context");
            Context applicationContext = context.getApplicationContext();
            if (TouchEventInjector.f15035g == null) {
                synchronized (TouchEventInjector.class) {
                    if (TouchEventInjector.f15035g == null) {
                        AbstractC6405j.m14275c(applicationContext);
                        TouchEventInjector.f15035g = new TouchEventInjector(applicationContext, iBinder);
                    }
                }
            }
            TouchEventInjector touchEventInjector = TouchEventInjector.f15035g;
            AbstractC6405j.m14275c(touchEventInjector);
            AbstractC6405j.m14275c(applicationContext);
            touchEventInjector.f15036a = applicationContext;
            TouchEventInjector touchEventInjector2 = TouchEventInjector.f15035g;
            AbstractC6405j.m14275c(touchEventInjector2);
            touchEventInjector2.f15037b = iBinder;
            TouchEventInjector touchEventInjector3 = TouchEventInjector.f15035g;
            AbstractC6405j.m14275c(touchEventInjector3);
            return touchEventInjector3;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/TouchEventInjector$TouchTransaction;", "", "<init>", "()V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TouchTransaction {

        /* JADX INFO: renamed from: a */
        public long f15041a;

        /* JADX INFO: renamed from: b */
        public int f15042b;
    }

    public TouchEventInjector(Context context, IBinder iBinder) {
        this.f15036a = context;
        this.f15037b = iBinder;
        Logger.f13199a.getClass();
        this.f15038c = Logger.Companion.m6513b("TouchEventInjector");
        this.f15039d = new SemRemoteAppDataExtractionManager(this.f15036a);
    }

    /* JADX INFO: renamed from: a */
    public static MotionEvent m7425a(int i11, float f11, float f12, long j11, long j12) {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        MotionEvent.PointerProperties[] pointerPropertiesArr = {pointerProperties};
        pointerProperties.clear();
        MotionEvent.PointerProperties pointerProperties2 = pointerPropertiesArr[0];
        AbstractC6405j.m14275c(pointerProperties2);
        pointerProperties2.id = 0;
        MotionEvent.PointerProperties pointerProperties3 = pointerPropertiesArr[0];
        AbstractC6405j.m14275c(pointerProperties3);
        pointerProperties3.toolType = 1;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        MotionEvent.PointerCoords[] pointerCoordsArr = {pointerCoords};
        pointerCoords.clear();
        MotionEvent.PointerCoords pointerCoords2 = pointerCoordsArr[0];
        AbstractC6405j.m14275c(pointerCoords2);
        pointerCoords2.x = f11;
        MotionEvent.PointerCoords pointerCoords3 = pointerCoordsArr[0];
        AbstractC6405j.m14275c(pointerCoords3);
        pointerCoords3.y = f12;
        MotionEvent.PointerCoords pointerCoords4 = pointerCoordsArr[0];
        AbstractC6405j.m14275c(pointerCoords4);
        pointerCoords4.pressure = 1.0f;
        MotionEvent.PointerCoords pointerCoords5 = pointerCoordsArr[0];
        AbstractC6405j.m14275c(pointerCoords5);
        pointerCoords5.size = 1.0f;
        MotionEvent motionEventObtain = MotionEvent.obtain(j11, j12, i11, 1, pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
        AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m7426b(float f11, float f12, float f13, float f14, int i11, long j11) {
        ArrayList arrayList = new ArrayList(1);
        float f15 = f13 - f11;
        float f16 = f14 - f12;
        int i12 = i11 / 5;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i12 >= 0) {
            int i13 = 0;
            while (true) {
                double radians = (float) Math.toRadians((i13 * 90.0f) / i12);
                int i14 = i12;
                arrayList.add(m7425a(2, (float) ((Math.sin(radians) * ((double) f15)) + ((double) f11)), (float) ((Math.sin(radians) * ((double) f16)) + ((double) f12)), j11, (((long) i13) * ((long) 5)) + jUptimeMillis));
                if (i13 == i14) {
                    break;
                }
                i13++;
                i12 = i14;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final void m7427c(ArrayList arrayList, boolean z9) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IBinder iBinder = this.f15037b;
        LoggerBase loggerBase = this.f15038c;
        if (iBinder == null) {
            loggerBase.mo6510b("injectMotionEvent : Window token is null!", new Object[0]);
        }
        if (arrayList.isEmpty()) {
            loggerBase.mo6510b("injectMotionEvent : Empty events!", new Object[0]);
            return;
        }
        Object obj = arrayList.get(0);
        AbstractC6405j.m14277e(obj, "get(...)");
        MotionEvent motionEvent = (MotionEvent) obj;
        this.f15039d.injectInputEvent((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), new ArrayList(arrayList), z9, this.f15037b);
        loggerBase.m6514d("injectMotionEvent : Elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " wait=" + z9, new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m7428d(int i11, float f11, float f12) {
        try {
            if (i11 == 0) {
                this.f15038c.m6514d("sendMotionEvent : " + MotionEvent.actionToString(i11) + " (" + ((int) f11) + ArcCommonLog.TAG_COMMA + ((int) f12) + ")", new Object[0]);
                TouchTransaction touchTransaction = this.f15040e;
                if (touchTransaction != null) {
                    this.f15038c.mo6510b("sendMotionEvent : Last transaction was not finished yet! TID of last transaction = " + touchTransaction.f15042b, new Object[0]);
                    return false;
                }
                TouchTransaction touchTransaction2 = new TouchTransaction();
                this.f15040e = touchTransaction2;
                touchTransaction2.f15041a = SystemClock.uptimeMillis();
                TouchTransaction touchTransaction3 = this.f15040e;
                AbstractC6405j.m14275c(touchTransaction3);
                touchTransaction3.f15042b = Process.myTid();
            } else {
                if (i11 != 2) {
                    this.f15038c.m6514d("sendMotionEvent : " + MotionEvent.actionToString(i11) + " (" + ((int) f11) + ArcCommonLog.TAG_COMMA + ((int) f12) + ")", new Object[0]);
                }
                if (this.f15040e == null) {
                    this.f15038c.mo6510b("sendMotionEvent : Action down event was not sent before!", new Object[0]);
                    return false;
                }
            }
            TouchTransaction touchTransaction4 = this.f15040e;
            AbstractC6405j.m14275c(touchTransaction4);
            long j11 = touchTransaction4.f15041a;
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventM7425a = m7425a(i11, f11, f12, j11, jUptimeMillis);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(motionEventM7425a);
            m7427c(arrayList, false);
            motionEventM7425a.recycle();
            if (i11 == 1 || i11 == 3) {
                this.f15038c.m6514d("sendMotionEvent : Total transaction time = " + (jUptimeMillis - j11), new Object[0]);
                this.f15040e = null;
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
