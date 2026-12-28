package com.samsung.android.spen.pen.pen;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/SpenPen;", "", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "<init>", "(Ljava/lang/String;F)V", "getClassName", "()Ljava/lang/String;", "getSize", "()F", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPen {
    private final String className;
    private final float size;

    public SpenPen(String className, float f11) {
        AbstractC6405j.m14278f(className, "className");
        this.className = className;
        this.size = f11;
    }

    public final String getClassName() {
        return this.className;
    }

    public final float getSize() {
        return this.size;
    }
}
