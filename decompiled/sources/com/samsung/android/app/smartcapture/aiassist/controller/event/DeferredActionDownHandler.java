package com.samsung.android.app.smartcapture.aiassist.controller.event;

import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import fj.RunnableC4750h;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11449a;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/DeferredActionDownHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeferredActionDownHandler {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f11309f = 0;

    /* JADX INFO: renamed from: a */
    public final View f11310a;

    /* JADX INFO: renamed from: b */
    public final C11449a f11311b;

    /* JADX INFO: renamed from: c */
    public final C11450b f11312c;

    /* JADX INFO: renamed from: d */
    public MotionEvent f11313d;

    /* JADX INFO: renamed from: e */
    public final RunnableC4750h f11314e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/DeferredActionDownHandler$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public DeferredActionDownHandler(View view, C11449a c11449a, C11450b c11450b) {
        AbstractC6405j.m14278f(view, "view");
        this.f11310a = view;
        this.f11311b = c11449a;
        this.f11312c = c11450b;
        this.f11314e = new RunnableC4750h(10, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m5817a() {
        this.f11310a.removeCallbacks(this.f11314e);
        MotionEvent motionEvent = this.f11313d;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f11313d = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5818b() {
        this.f11310a.removeCallbacks(this.f11314e);
        MotionEvent motionEvent = this.f11313d;
        if (motionEvent != null) {
            this.f11313d = null;
            Log.m6504d("DeferredActionDownHandler", "Flushing deferred ACTION_DOWN");
            this.f11312c.invoke(motionEvent);
            motionEvent.recycle();
        }
    }
}
