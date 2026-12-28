package com.samsung.android.aidrawing.view.ftu;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/ftu/FtuParams;", "", "Lcom/samsung/android/aidrawing/view/ftu/BarTypeFtuParams;", "Lcom/samsung/android/aidrawing/view/ftu/FoldFtuParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class FtuParams {

    /* JADX INFO: renamed from: a */
    public final int f9734a;

    /* JADX INFO: renamed from: b */
    public final int f9735b;

    public FtuParams(DrawingActivity drawingActivity) {
        DisplayUtils.f8715a.getClass();
        this.f9734a = DisplayUtils.m4892d(drawingActivity);
        this.f9735b = DisplayUtils.m4890b(drawingActivity);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo5085a();

    /* JADX INFO: renamed from: b */
    public abstract int mo5086b();

    /* JADX INFO: renamed from: c */
    public abstract int mo5087c();
}
