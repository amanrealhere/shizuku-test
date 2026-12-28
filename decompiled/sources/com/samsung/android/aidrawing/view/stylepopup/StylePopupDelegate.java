package com.samsung.android.aidrawing.view.stylepopup;

import android.widget.PopupWindow;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/stylepopup/StylePopupDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StylePopupDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9832a;

    /* JADX INFO: renamed from: b */
    public final AiDrawingBodyLayoutBinding f9833b;

    /* JADX INFO: renamed from: c */
    public PopupWindow f9834c;

    /* JADX INFO: renamed from: d */
    public int f9835d;

    /* JADX INFO: renamed from: e */
    public int f9836e;

    public StylePopupDelegate(DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9832a = drawingActivity;
        this.f9833b = binding;
    }
}
