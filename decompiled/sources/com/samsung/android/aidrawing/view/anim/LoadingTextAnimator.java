package com.samsung.android.aidrawing.view.anim;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView;
import com.samsung.android.aidrawing.view.anim.LoadingTextAnimator;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p301m3.AbstractC7140c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/LoadingTextAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LoadingTextAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f9610f = 0;

    /* JADX INFO: renamed from: d */
    public final DrawingActivity f9611d;

    /* JADX INFO: renamed from: e */
    public final AnimatedHelpTextView f9612e;

    public LoadingTextAnimator(DrawingActivity drawingActivity, AnimatedHelpTextView loadingHelpText) {
        AbstractC6405j.m14278f(loadingHelpText, "loadingHelpText");
        this.f9611d = drawingActivity;
        this.f9612e = loadingHelpText;
        loadingHelpText.setFactory(new ViewSwitcher.ViewFactory() { // from class: ef.b
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                int i11 = LoadingTextAnimator.f9610f;
                TextView textView = new TextView(this.f21500a.f9611d);
                textView.setTextSize(2, 15.0f);
                textView.setTextColor(AbstractC7140c.m15475i(textView.getContext().getColor(R.color.loading_help_text_color), 178));
                textView.setSingleLine(false);
                textView.setMaxLines(2);
                textView.setGravity(17);
                textView.setTextAppearance(R.style.SecRegular);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 17;
                textView.setLayoutParams(layoutParams);
                return textView;
            }
        });
    }
}
