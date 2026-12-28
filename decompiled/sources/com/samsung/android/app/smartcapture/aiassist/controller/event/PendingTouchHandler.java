package com.samsung.android.app.smartcapture.aiassist.controller.event;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/PendingTouchHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PendingTouchHandler {

    /* JADX INFO: renamed from: a */
    public final C11450b f11315a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f11316b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public MotionEvent f11317c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/PendingTouchHandler$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PendingTouchHandler(C11450b c11450b) {
        this.f11315a = c11450b;
    }

    /* JADX INFO: renamed from: a */
    public final void m5819a(MotionEvent event, boolean z9) {
        AbstractC6405j.m14278f(event, "event");
        AtomicBoolean atomicBoolean = this.f11316b;
        if (atomicBoolean.get()) {
            return;
        }
        if (z9) {
            int action = event.getAction();
            if (action == 0) {
                this.f11317c = MotionEvent.obtain(event);
                Log.m6504d("PendingTouchHandler", "onTouchEvent, keep event now");
                return;
            } else {
                if (action == 1 || action == 3) {
                    MotionEvent motionEvent = this.f11317c;
                    if (motionEvent != null) {
                        motionEvent.recycle();
                    }
                    this.f11317c = null;
                    return;
                }
                return;
            }
        }
        if (event.getAction() != 2) {
            atomicBoolean.set(true);
            Log.m6507g("PendingTouchHandler", "onTouchEvent, ignore case");
            return;
        }
        MotionEvent motionEvent2 = this.f11317c;
        if (motionEvent2 == null || atomicBoolean.getAndSet(true)) {
            return;
        }
        Log.m6504d("PendingTouchHandler", "onTouchEvent, isInitialized true!");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, motionEvent2.getAction(), event.getX(), event.getY(), motionEvent2.getMetaState());
        AbstractC6405j.m14275c(motionEventObtain);
        this.f11315a.invoke(motionEventObtain);
        motionEvent2.recycle();
        motionEventObtain.recycle();
    }
}
