package com.samsung.android.aidrawing.view.ftu;

import android.content.res.Resources;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/ftu/FoldFtuParams;", "Lcom/samsung/android/aidrawing/view/ftu/FtuParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FoldFtuParams extends FtuParams {

    /* JADX INFO: renamed from: c */
    public final DrawingActivity f9724c;

    public FoldFtuParams(DrawingActivity drawingActivity) {
        super(drawingActivity);
        this.f9724c = drawingActivity;
    }

    @Override // com.samsung.android.aidrawing.view.ftu.FtuParams
    /* JADX INFO: renamed from: a */
    public final int mo5085a() {
        return R.layout.ai_drawing_fold_ftu_layout;
    }

    @Override // com.samsung.android.aidrawing.view.ftu.FtuParams
    /* JADX INFO: renamed from: b */
    public final int mo5086b() {
        float fraction;
        DeviceUtils.f8709a.getClass();
        DrawingActivity drawingActivity = this.f9724c;
        if (DeviceUtils.m4885d(drawingActivity)) {
            Resources resources = drawingActivity.getResources();
            int i11 = this.f9734a;
            fraction = resources.getFraction(R.fraction.ai_drawing_ftu_fold_start_button_bottom_margin, i11, i11);
        } else {
            Resources resources2 = drawingActivity.getResources();
            int i12 = this.f9735b;
            fraction = resources2.getFraction(R.fraction.ai_drawing_ftu_fold_start_button_bottom_margin, i12, i12);
        }
        return (int) fraction;
    }

    @Override // com.samsung.android.aidrawing.view.ftu.FtuParams
    /* JADX INFO: renamed from: c */
    public final int mo5087c() {
        float fraction;
        DeviceUtils.f8709a.getClass();
        DrawingActivity drawingActivity = this.f9724c;
        if (DeviceUtils.m4885d(drawingActivity)) {
            Resources resources = drawingActivity.getResources();
            int i11 = this.f9734a;
            fraction = resources.getFraction(R.fraction.ai_drawing_ftu_fold_textview_bottom_margin, i11, i11);
        } else {
            Resources resources2 = drawingActivity.getResources();
            int i12 = this.f9735b;
            fraction = resources2.getFraction(R.fraction.ai_drawing_ftu_fold_textview_bottom_margin, i12, i12);
        }
        return (int) fraction;
    }
}
