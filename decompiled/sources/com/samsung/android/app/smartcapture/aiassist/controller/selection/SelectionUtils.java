package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.graphics.RectF;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/SelectionUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectionUtils {

    /* JADX INFO: renamed from: a */
    public static final SelectionUtils f11646a = new SelectionUtils();

    private SelectionUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static MotionEvent m5888a(MotionEvent event, RectF rectF) {
        AbstractC6405j.m14278f(event, "event");
        return MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), event.getX() - rectF.left, event.getY() - rectF.top, event.getMetaState());
    }
}
