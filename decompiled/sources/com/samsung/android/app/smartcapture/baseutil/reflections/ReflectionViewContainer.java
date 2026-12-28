package com.samsung.android.app.smartcapture.baseutil.reflections;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReflectionViewContainer {

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverReflection f13342a;

    /* JADX INFO: renamed from: b */
    public static ViewTreeObserverInternalInsetsInfoReflection f13343b;

    /* JADX INFO: renamed from: a */
    public static ViewTreeObserverReflection m6594a() {
        if (f13342a == null) {
            f13342a = new ViewTreeObserverReflection();
        }
        return f13342a;
    }
}
