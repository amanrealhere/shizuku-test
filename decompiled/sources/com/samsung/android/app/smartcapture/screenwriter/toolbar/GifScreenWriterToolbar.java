package com.samsung.android.app.smartcapture.screenwriter.toolbar;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;

/* JADX INFO: loaded from: classes.dex */
class GifScreenWriterToolbar extends ScreenWriterToolbar {

    /* JADX INFO: renamed from: d */
    public View f15591d;

    @Override // com.samsung.android.app.smartcapture.screenwriter.toolbar.ScreenWriterToolbar
    /* JADX INFO: renamed from: a */
    public final void mo7550a() {
        View view = this.f15591d;
        if (view == null) {
            return;
        }
        view.setTooltipText(null);
        this.f15591d.setOnClickListener(null);
        this.f15591d.setVisibility(8);
        this.f15591d = null;
    }

    @Override // com.samsung.android.app.smartcapture.screenwriter.toolbar.ScreenWriterToolbar
    /* JADX INFO: renamed from: b */
    public final void mo7551b(boolean z9) {
        View view = this.f15591d;
        if (view != null) {
            view.setVisibility(z9 ? 0 : 8);
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenwriter.toolbar.ScreenWriterToolbar
    /* JADX INFO: renamed from: c */
    public final void mo7552c() {
        View view = this.f15591d;
        if (view == null) {
            return;
        }
        ScreenWriterActivity screenWriterActivity = this.f15592a;
        view.setBackground(screenWriterActivity.getDrawable(R.drawable.screenwriter_toolbar_bg_shape));
        ImageView imageView = (ImageView) this.f15591d.findViewById(R.id.play_button_icon);
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(screenWriterActivity.getDrawable(R.drawable.ai_select_gif_play));
    }

    @Override // com.samsung.android.app.smartcapture.screenwriter.toolbar.ScreenWriterToolbar
    /* JADX INFO: renamed from: d */
    public final void mo7553d(ScreenWriterToolbarLayoutInfo screenWriterToolbarLayoutInfo, boolean z9) {
        int i11;
        int height;
        if (this.f15591d != null) {
            int i12 = screenWriterToolbarLayoutInfo.f15595a;
            if (screenWriterToolbarLayoutInfo.f15601g) {
                return;
            }
            ScreenWriterActivity screenWriterActivity = this.f15592a;
            Resources resources = screenWriterActivity.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.smart_select_toolbar_gif_button_size);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.gif_preview_toolbar_inside_margin);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.gif_preview_button_margin);
            int i13 = screenWriterToolbarLayoutInfo.f15600f;
            int i14 = screenWriterToolbarLayoutInfo.f15599e;
            View view = screenWriterToolbarLayoutInfo.f15598d;
            int i15 = screenWriterToolbarLayoutInfo.f15596b;
            int i16 = screenWriterToolbarLayoutInfo.f15597c;
            Resources resources2 = screenWriterActivity.getResources();
            View view2 = this.f15591d;
            boolean z11 = (i16 + (view2 != null ? view2.getWidth() : screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.smart_select_toolbar_gif_button_size))) + resources2.getDimensionPixelSize(R.dimen.gif_preview_button_margin) >= i12;
            int i17 = (i12 / 2) + i15;
            int width = view.getWidth();
            float dimensionPixelSize4 = z11 ? i17 - (width / 2.0f) : i17 - ((screenWriterActivity.getResources().getDimensionPixelSize(R.dimen.smart_select_toolbar_gif_button_size) + width) / 2.0f);
            view.setX(dimensionPixelSize4);
            int width2 = (int) ((dimensionPixelSize4 + view.getWidth()) - dimensionPixelSize2);
            if (z11) {
                i11 = width2 - dimensionPixelSize;
                height = z9 ? view.getHeight() + i14 + dimensionPixelSize3 : ((i13 + dimensionPixelSize2) - dimensionPixelSize) - dimensionPixelSize3;
            } else {
                i11 = width2 + dimensionPixelSize3;
                height = z9 ? i14 + dimensionPixelSize2 : i13 + dimensionPixelSize2;
            }
            int i18 = (i12 + i15) - dimensionPixelSize;
            if (i18 < i15) {
                i18 = i15;
            }
            this.f15591d.setX(Math.max(i15, Math.min(i11, i18)));
            this.f15591d.setY(height);
        }
    }
}
