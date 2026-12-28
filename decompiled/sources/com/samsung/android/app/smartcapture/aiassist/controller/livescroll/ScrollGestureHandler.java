package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7277j;
import mh.RunnableC7278k;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p200hv.C5478g;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollGestureHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/LiveGestureHandler;", "Phase", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollGestureHandler implements LiveGestureHandler {

    /* JADX INFO: renamed from: A */
    public float f11467A;

    /* JADX INFO: renamed from: B */
    public float f11468B;

    /* JADX INFO: renamed from: C */
    public boolean f11469C;

    /* JADX INFO: renamed from: a */
    public final int f11470a;

    /* JADX INFO: renamed from: b */
    public final ScrollInjector f11471b;

    /* JADX INFO: renamed from: c */
    public final Function0 f11472c;

    /* JADX INFO: renamed from: d */
    public final LiveScrollCallback f11473d;

    /* JADX INFO: renamed from: e */
    public final boolean f11474e;

    /* JADX INFO: renamed from: f */
    public final boolean f11475f;

    /* JADX INFO: renamed from: g */
    public final int f11476g;

    /* JADX INFO: renamed from: h */
    public final int f11477h;

    /* JADX INFO: renamed from: i */
    public Phase f11478i;

    /* JADX INFO: renamed from: j */
    public float f11479j;

    /* JADX INFO: renamed from: k */
    public float f11480k;

    /* JADX INFO: renamed from: l */
    public float f11481l;

    /* JADX INFO: renamed from: m */
    public float f11482m;

    /* JADX INFO: renamed from: n */
    public float f11483n;

    /* JADX INFO: renamed from: o */
    public float f11484o;

    /* JADX INFO: renamed from: p */
    public boolean f11485p;

    /* JADX INFO: renamed from: q */
    public boolean f11486q;

    /* JADX INFO: renamed from: r */
    public float f11487r;

    /* JADX INFO: renamed from: s */
    public List f11488s;

    /* JADX INFO: renamed from: t */
    public int f11489t;

    /* JADX INFO: renamed from: u */
    public int f11490u;

    /* JADX INFO: renamed from: v */
    public float f11491v;

    /* JADX INFO: renamed from: w */
    public float f11492w;

    /* JADX INFO: renamed from: x */
    public float f11493x;

    /* JADX INFO: renamed from: y */
    public float f11494y;

    /* JADX INFO: renamed from: z */
    public float f11495z;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollGestureHandler$Companion;", "", "<init>", "()V", "MOTION_DECAY", "", "PINCH_DOMINANCE", "BRAKE_GAP_MS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/ScrollGestureHandler$Phase;", "", "IDLE", "ARMED", "SCROLLING", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Phase {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Phase[] $VALUES;
        public static final Phase ARMED;
        public static final Phase IDLE;
        public static final Phase SCROLLING;

        static {
            Phase phase = new Phase("IDLE", 0);
            IDLE = phase;
            Phase phase2 = new Phase("ARMED", 1);
            ARMED = phase2;
            Phase phase3 = new Phase("SCROLLING", 2);
            SCROLLING = phase3;
            Phase[] phaseArr = {phase, phase2, phase3};
            $VALUES = phaseArr;
            $ENTRIES = AbstractC11664aa.m20951a(phaseArr);
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11496a;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.ARMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.SCROLLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11496a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public ScrollGestureHandler(Context context, int i11, ScrollInjector scrollInjector, Function0 function0, LiveScrollCallback callback, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(callback, "callback");
        this.f11470a = i11;
        this.f11471b = scrollInjector;
        this.f11472c = function0;
        this.f11473d = callback;
        this.f11474e = z9;
        this.f11475f = z11;
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f11476g = scaledTouchSlop;
        this.f11477h = scaledTouchSlop * 2;
        this.f11478i = Phase.IDLE;
        this.f11488s = C7339v.f30921a;
        this.f11489t = -1;
        this.f11490u = -1;
    }

    /* JADX INFO: renamed from: b */
    public static float m5859b(MotionEvent motionEvent, int i11) {
        int pointerCount = motionEvent.getPointerCount();
        float rawX = 0.0f;
        int i12 = 0;
        for (int i13 = 0; i13 < pointerCount; i13++) {
            if (i13 != i11) {
                i12++;
                rawX = motionEvent.getRawX(i13) + rawX;
            }
        }
        return i12 > 0 ? rawX / i12 : motionEvent.getRawX();
    }

    /* JADX INFO: renamed from: c */
    public static float m5860c(MotionEvent motionEvent, int i11) {
        int pointerCount = motionEvent.getPointerCount();
        float rawY = 0.0f;
        int i12 = 0;
        for (int i13 = 0; i13 < pointerCount; i13++) {
            if (i13 != i11) {
                i12++;
                rawY = motionEvent.getRawY(i13) + rawY;
            }
        }
        return i12 > 0 ? rawY / i12 : motionEvent.getRawY();
    }

    /* JADX INFO: renamed from: a */
    public final void m5861a(MotionEvent motionEvent) {
        Function0 function0 = this.f11472c;
        final ScrollInjector scrollInjector = this.f11471b;
        final float pressure = motionEvent.getPressure(0);
        final float size = motionEvent.getSize(0);
        if (!this.f11475f) {
            final IBinder iBinder = (IBinder) function0.invoke();
            final float f11 = this.f11479j;
            final float f12 = this.f11480k;
            final long downTime = motionEvent.getDownTime();
            Handler handler = scrollInjector.f11509l;
            if (handler == null) {
                HandlerThread handlerThread = new HandlerThread("live-scroll-inject");
                handlerThread.start();
                Handler handler2 = new Handler(handlerThread.getLooper());
                scrollInjector.f11509l = handler2;
                handler = handler2;
            }
            final int i11 = 1;
            handler.post(new Runnable() { // from class: mh.l
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            ScrollInjector.m5868a(scrollInjector, iBinder, f11, f12, downTime, pressure, size);
                            break;
                        default:
                            ScrollInjector.m5869b(scrollInjector, iBinder, f11, f12, downTime, pressure, size);
                            break;
                    }
                }
            });
            return;
        }
        this.f11488s = AbstractC7333p.m15779i(new ScrollInjector.TouchPoint(this.f11483n, this.f11484o, pressure, size, 0));
        final IBinder iBinder2 = (IBinder) function0.invoke();
        final float f13 = this.f11483n;
        final float f14 = this.f11484o;
        final long downTime2 = motionEvent.getDownTime();
        Handler handler3 = scrollInjector.f11509l;
        if (handler3 == null) {
            HandlerThread handlerThread2 = new HandlerThread("live-scroll-inject");
            handlerThread2.start();
            Handler handler4 = new Handler(handlerThread2.getLooper());
            scrollInjector.f11509l = handler4;
            handler3 = handler4;
        }
        final int i12 = 0;
        handler3.post(new Runnable() { // from class: mh.l
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        ScrollInjector.m5868a(scrollInjector, iBinder2, f13, f14, downTime2, pressure, size);
                        break;
                    default:
                        ScrollInjector.m5869b(scrollInjector, iBinder2, f13, f14, downTime2, pressure, size);
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m5862d(MotionEvent motionEvent, int i11) {
        float rawX;
        float rawY;
        boolean z9 = this.f11478i == Phase.SCROLLING;
        this.f11478i = Phase.IDLE;
        if (z9) {
            boolean z11 = this.f11469C || this.f11485p;
            boolean z12 = motionEvent.getActionMasked() != 3 && z11;
            if (this.f11475f) {
                if (!z12) {
                    ScrollInjector scrollInjector = this.f11471b;
                    List points = this.f11488s;
                    long eventTime = motionEvent.getEventTime();
                    AbstractC6405j.m14278f(points, "points");
                    Handler handler = scrollInjector.f11509l;
                    if (handler != null) {
                        handler.post(new RunnableC7278k(scrollInjector, points, eventTime, 2));
                    }
                } else if (!this.f11485p || this.f11488s.size() < 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f11489t);
                    if (iFindPointerIndex >= 0) {
                        rawX = motionEvent.getRawX(iFindPointerIndex) + this.f11491v;
                    } else {
                        ScrollInjector.TouchPoint touchPoint = (ScrollInjector.TouchPoint) AbstractC7332o.m15722J(this.f11488s);
                        rawX = touchPoint != null ? touchPoint.f11511b : this.f11483n;
                    }
                    float f11 = rawX;
                    if (iFindPointerIndex >= 0) {
                        rawY = motionEvent.getRawY(iFindPointerIndex) + this.f11492w;
                    } else {
                        ScrollInjector.TouchPoint touchPoint2 = (ScrollInjector.TouchPoint) AbstractC7332o.m15722J(this.f11488s);
                        rawY = touchPoint2 != null ? touchPoint2.f11512c : this.f11484o;
                    }
                    float f12 = rawY;
                    float pressure = iFindPointerIndex >= 0 ? motionEvent.getPressure(iFindPointerIndex) : this.f11481l;
                    float size = iFindPointerIndex >= 0 ? motionEvent.getSize(iFindPointerIndex) : this.f11482m;
                    this.f11471b.m5873f(motionEvent.getEventTime(), AbstractC7333p.m15779i(new ScrollInjector.TouchPoint(f11, f12, pressure, size, 0)));
                    ScrollInjector scrollInjector2 = this.f11471b;
                    long eventTime2 = motionEvent.getEventTime() + 48;
                    Handler handler2 = scrollInjector2.f11509l;
                    if (handler2 != null) {
                        handler2.post(new RunnableC7277j(scrollInjector2, f11, f12, pressure, size, eventTime2, 3));
                    }
                } else {
                    ScrollInjector scrollInjector3 = this.f11471b;
                    List points2 = this.f11488s;
                    long eventTime3 = motionEvent.getEventTime();
                    AbstractC6405j.m14278f(points2, "points");
                    Handler handler3 = scrollInjector3.f11509l;
                    if (handler3 != null) {
                        handler3.post(new RunnableC7278k(scrollInjector3, points2, eventTime3, 1));
                    }
                    ScrollInjector.TouchPoint touchPoint3 = (ScrollInjector.TouchPoint) this.f11488s.get(0);
                    this.f11471b.m5873f(motionEvent.getEventTime(), AbstractC7333p.m15779i(touchPoint3));
                    ScrollInjector scrollInjector4 = this.f11471b;
                    float f13 = touchPoint3.f11511b;
                    float f14 = touchPoint3.f11512c;
                    float f15 = touchPoint3.f11513d;
                    float f16 = touchPoint3.f11514e;
                    long eventTime4 = motionEvent.getEventTime() + 48;
                    Handler handler4 = scrollInjector4.f11509l;
                    if (handler4 != null) {
                        handler4.post(new RunnableC7277j(scrollInjector4, f13, f14, f15, f16, eventTime4, 3));
                    }
                }
                this.f11485p = false;
                this.f11487r = 0.0f;
                this.f11488s = C7339v.f30921a;
                this.f11493x = 0.0f;
                this.f11494y = 0.0f;
                this.f11495z = 0.0f;
                this.f11489t = -1;
                this.f11490u = -1;
                this.f11491v = 0.0f;
                this.f11492w = 0.0f;
            } else {
                float fM5859b = m5859b(motionEvent, i11);
                float fM5860c = m5860c(motionEvent, i11);
                if (z12) {
                    ScrollInjector scrollInjector5 = this.f11471b;
                    float pressure2 = motionEvent.getPressure();
                    float size2 = motionEvent.getSize();
                    long eventTime5 = motionEvent.getEventTime();
                    Handler handler5 = scrollInjector5.f11509l;
                    if (handler5 != null) {
                        handler5.post(new RunnableC7277j(scrollInjector5, fM5859b, fM5860c, pressure2, size2, eventTime5, 2));
                    }
                    ScrollInjector scrollInjector6 = this.f11471b;
                    float pressure3 = motionEvent.getPressure();
                    float size3 = motionEvent.getSize();
                    long eventTime6 = motionEvent.getEventTime() + 48;
                    Handler handler6 = scrollInjector6.f11509l;
                    if (handler6 != null) {
                        handler6.post(new RunnableC7277j(scrollInjector6, fM5859b, fM5860c, pressure3, size3, eventTime6, 1));
                    }
                } else {
                    ScrollInjector scrollInjector7 = this.f11471b;
                    float pressure4 = motionEvent.getPressure();
                    float size4 = motionEvent.getSize();
                    long eventTime7 = motionEvent.getEventTime();
                    Handler handler7 = scrollInjector7.f11509l;
                    if (handler7 != null) {
                        handler7.post(new RunnableC7277j(scrollInjector7, fM5859b, fM5860c, pressure4, size4, eventTime7, 0));
                    }
                }
            }
            if (z11) {
                this.f11473d.mo5612b(this.f11486q);
            }
            this.f11473d.mo5611a(z11 || motionEvent.getActionMasked() != 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5863e() {
        return this.f11478i != Phase.IDLE;
    }

    /* JADX INFO: renamed from: f */
    public final void m5864f(MotionEvent motionEvent) {
        if (!this.f11475f) {
            float fM5859b = m5859b(motionEvent, -1);
            float fM5860c = m5860c(motionEvent, -1);
            if (!this.f11469C && ((float) Math.hypot(fM5859b - this.f11479j, fM5860c - this.f11480k)) > this.f11476g) {
                this.f11469C = true;
            }
            this.f11481l = motionEvent.getPressure();
            this.f11482m = motionEvent.getSize();
            ScrollInjector scrollInjector = this.f11471b;
            float pressure = motionEvent.getPressure();
            float size = motionEvent.getSize();
            long eventTime = motionEvent.getEventTime();
            Handler handler = scrollInjector.f11509l;
            if (handler == null) {
                return;
            }
            handler.post(new RunnableC7277j(scrollInjector, fM5859b, fM5860c, pressure, size, eventTime, 2));
            return;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f11489t);
        if (iFindPointerIndex < 0) {
            return;
        }
        float rawX = motionEvent.getRawX(iFindPointerIndex);
        float rawY = motionEvent.getRawY(iFindPointerIndex);
        if (!this.f11469C && ((float) Math.hypot(rawX - this.f11483n, rawY - this.f11484o)) > this.f11476g) {
            this.f11469C = true;
        }
        int i11 = this.f11490u;
        int iFindPointerIndex2 = i11 != -1 ? motionEvent.findPointerIndex(i11) : -1;
        if (iFindPointerIndex2 < 0) {
            List listM15779i = AbstractC7333p.m15779i(m5865g(0, rawX, rawY, motionEvent, iFindPointerIndex));
            this.f11488s = listM15779i;
            this.f11471b.m5873f(motionEvent.getEventTime(), listM15779i);
            return;
        }
        float rawX2 = motionEvent.getRawX(iFindPointerIndex2);
        float rawY2 = motionEvent.getRawY(iFindPointerIndex2);
        float fHypot = (float) Math.hypot(rawX2 - rawX, rawY2 - rawY);
        float f11 = (rawX + rawX2) / 2.0f;
        float f12 = (rawY + rawY2) / 2.0f;
        this.f11493x = Math.abs(fHypot - this.f11495z) + (this.f11493x * 0.8f);
        this.f11494y = (this.f11494y * 0.8f) + ((float) Math.hypot(f11 - this.f11467A, f12 - this.f11468B));
        this.f11495z = fHypot;
        this.f11467A = f11;
        this.f11468B = f12;
        if (this.f11485p) {
            List listM15780j = AbstractC7333p.m15780j(m5865g(0, rawX, rawY, motionEvent, iFindPointerIndex), m5865g(1, rawX2, rawY2, motionEvent, iFindPointerIndex2));
            this.f11488s = listM15780j;
            this.f11471b.m5873f(motionEvent.getEventTime(), listM15780j);
            return;
        }
        List listM15779i2 = AbstractC7333p.m15779i(m5865g(0, rawX, rawY, motionEvent, iFindPointerIndex));
        this.f11488s = listM15779i2;
        this.f11471b.m5873f(motionEvent.getEventTime(), listM15779i2);
        if (this.f11493x <= this.f11494y * 0.5f) {
            this.f11487r = fHypot;
            return;
        }
        if (Math.abs(fHypot - this.f11487r) > this.f11477h) {
            this.f11485p = true;
            this.f11486q = true;
            this.f11469C = true;
            List listM15780j2 = AbstractC7333p.m15780j(m5865g(0, rawX, rawY, motionEvent, iFindPointerIndex), m5865g(1, rawX2, rawY2, motionEvent, iFindPointerIndex2));
            this.f11488s = listM15780j2;
            ScrollInjector scrollInjector2 = this.f11471b;
            long eventTime2 = motionEvent.getEventTime();
            Handler handler2 = scrollInjector2.f11509l;
            if (handler2 == null) {
                return;
            }
            handler2.post(new RunnableC7278k(scrollInjector2, listM15780j2, eventTime2, 3));
        }
    }

    /* JADX INFO: renamed from: g */
    public final ScrollInjector.TouchPoint m5865g(int i11, float f11, float f12, MotionEvent motionEvent, int i12) {
        return new ScrollInjector.TouchPoint(f11 + this.f11491v, f12 + this.f11492w, motionEvent.getPressure(i12), motionEvent.getSize(i12), i11);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5866h(MotionEvent motionEvent) {
        int pointerId;
        Object next;
        LiveScrollCallback liveScrollCallback = this.f11473d;
        int i11 = this.f11470a;
        boolean z9 = this.f11475f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i12 = WhenMappings.f11496a[this.f11478i.ordinal()];
                    if (i12 != 1) {
                        if (i12 != 2) {
                            return false;
                        }
                        m5864f(motionEvent);
                        return true;
                    }
                    if (z9) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f11489t);
                        if (iFindPointerIndex >= 0) {
                            float rawX = motionEvent.getRawX(iFindPointerIndex);
                            float rawY = motionEvent.getRawY(iFindPointerIndex);
                            if (((float) Math.hypot(rawX - this.f11483n, rawY - this.f11484o)) <= this.f11476g) {
                                int i13 = this.f11490u;
                                int iFindPointerIndex2 = i13 != -1 ? motionEvent.findPointerIndex(i13) : -1;
                                if (iFindPointerIndex2 >= 0 && Math.abs(((float) Math.hypot(motionEvent.getRawX(iFindPointerIndex2) - rawX, motionEvent.getRawY(iFindPointerIndex2) - rawY)) - this.f11487r) > this.f11477h) {
                                }
                            }
                        }
                        return true;
                    }
                    if (((float) Math.hypot(m5859b(motionEvent, -1) - this.f11479j, m5860c(motionEvent, -1) - this.f11480k)) <= this.f11476g) {
                        return true;
                    }
                    this.f11478i = Phase.SCROLLING;
                    this.f11469C = true;
                    liveScrollCallback.mo5613c();
                    m5861a(motionEvent);
                    m5864f(motionEvent);
                    return true;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return m5863e();
                        }
                        boolean zM5863e = m5863e();
                        if (m5863e()) {
                            if (motionEvent.getPointerCount() - 1 < i11) {
                                m5862d(motionEvent, motionEvent.getActionIndex());
                            } else if (z9 && ((pointerId = motionEvent.getPointerId(motionEvent.getActionIndex())) == this.f11489t || pointerId == this.f11490u)) {
                                int i14 = this.f11490u;
                                int iFindPointerIndex3 = i14 == -1 ? -1 : motionEvent.findPointerIndex(i14);
                                if ((iFindPointerIndex3 < 0 || iFindPointerIndex3 == motionEvent.getActionIndex()) && ((iFindPointerIndex3 = motionEvent.findPointerIndex(this.f11489t)) < 0 || iFindPointerIndex3 == motionEvent.getActionIndex())) {
                                    C5478g it = AbstractC11346v1.m20600g(0, motionEvent.getPointerCount()).iterator();
                                    do {
                                        if (!it.f25227c) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (((Number) next).intValue() == motionEvent.getActionIndex());
                                    Integer num = (Integer) next;
                                    iFindPointerIndex3 = num != null ? num.intValue() : -1;
                                }
                                if (iFindPointerIndex3 >= 0) {
                                    if (this.f11485p && this.f11488s.size() >= 2) {
                                        ScrollInjector scrollInjector = this.f11471b;
                                        List points = this.f11488s;
                                        long eventTime = motionEvent.getEventTime();
                                        AbstractC6405j.m14278f(points, "points");
                                        Handler handler = scrollInjector.f11509l;
                                        if (handler != null) {
                                            handler.post(new RunnableC7278k(scrollInjector, points, eventTime, 1));
                                        }
                                        this.f11488s = AbstractC7333p.m15779i(this.f11488s.get(0));
                                    }
                                    if (pointerId == this.f11489t) {
                                        ScrollInjector.TouchPoint touchPoint = (ScrollInjector.TouchPoint) AbstractC7332o.m15722J(this.f11488s);
                                        if (touchPoint != null) {
                                            this.f11491v = touchPoint.f11511b - motionEvent.getRawX(iFindPointerIndex3);
                                            this.f11492w = touchPoint.f11512c - motionEvent.getRawY(iFindPointerIndex3);
                                        }
                                        this.f11489t = motionEvent.getPointerId(iFindPointerIndex3);
                                    }
                                    this.f11485p = false;
                                    this.f11490u = -1;
                                    this.f11487r = 0.0f;
                                    this.f11495z = 0.0f;
                                    this.f11493x = 0.0f;
                                    this.f11494y = 0.0f;
                                    return zM5863e;
                                }
                                m5862d(motionEvent, motionEvent.getActionIndex());
                            }
                        }
                        return zM5863e;
                    }
                }
            }
            boolean zM5863e2 = m5863e();
            m5862d(motionEvent, -1);
            return zM5863e2;
        }
        if (this.f11478i == Phase.IDLE && motionEvent.getPointerCount() >= i11) {
            this.f11479j = m5859b(motionEvent, -1);
            this.f11480k = m5860c(motionEvent, -1);
            this.f11481l = motionEvent.getPressure();
            this.f11482m = motionEvent.getSize();
            this.f11469C = false;
            this.f11485p = false;
            this.f11486q = false;
            if (z9) {
                this.f11489t = motionEvent.getPointerId(0);
                this.f11490u = -1;
                this.f11483n = motionEvent.getRawX(0);
                this.f11484o = motionEvent.getRawY(0);
                this.f11493x = 0.0f;
                this.f11494y = 0.0f;
                if (motionEvent.getPointerCount() >= 2) {
                    m5867i(motionEvent, 1);
                }
            }
            if (this.f11474e) {
                this.f11478i = Phase.ARMED;
            } else {
                this.f11478i = Phase.SCROLLING;
                liveScrollCallback.mo5613c();
                m5861a(motionEvent);
            }
        } else if (z9 && m5863e() && this.f11490u == -1) {
            m5867i(motionEvent, motionEvent.getActionIndex());
        }
        return m5863e();
    }

    /* JADX INFO: renamed from: i */
    public final void m5867i(MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f11489t);
        if (iFindPointerIndex < 0 || iFindPointerIndex == i11) {
            return;
        }
        this.f11490u = motionEvent.getPointerId(i11);
        float rawX = motionEvent.getRawX(iFindPointerIndex);
        float rawY = motionEvent.getRawY(iFindPointerIndex);
        float rawX2 = motionEvent.getRawX(i11);
        float rawY2 = motionEvent.getRawY(i11);
        float fHypot = (float) Math.hypot(rawX2 - rawX, rawY2 - rawY);
        this.f11487r = fHypot;
        this.f11495z = fHypot;
        this.f11467A = (rawX + rawX2) / 2.0f;
        this.f11468B = (rawY + rawY2) / 2.0f;
        this.f11493x = 0.0f;
        this.f11494y = 0.0f;
    }
}
