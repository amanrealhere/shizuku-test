package com.samsung.android.aidrawing.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.body.viewmodel.BodyLayoutViewModel;
import com.samsung.android.aidrawing.view.boundingbox.BoundingBoxView;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.viewmodel.StylePopupViewModel;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public abstract class AiDrawingBodyLayoutBinding extends AbstractC5638l {

    /* JADX INFO: renamed from: A2 */
    public final LinearLayout f8763A2;

    /* JADX INFO: renamed from: B2 */
    public final LinearLayout f8764B2;

    /* JADX INFO: renamed from: C2 */
    public final TextView f8765C2;

    /* JADX INFO: renamed from: D2 */
    public BodyLayoutViewModel f8766D2;

    /* JADX INFO: renamed from: E2 */
    public StylePopupViewModel f8767E2;

    /* JADX INFO: renamed from: i2 */
    public final FrameLayout f8768i2;

    /* JADX INFO: renamed from: j2 */
    public final BodyLayout f8769j2;

    /* JADX INFO: renamed from: k2 */
    public final BoundingBoxView f8770k2;

    /* JADX INFO: renamed from: l2 */
    public final LinearLayout f8771l2;

    /* JADX INFO: renamed from: m2 */
    public final LinearLayout f8772m2;

    /* JADX INFO: renamed from: n2 */
    public final ConstraintLayout f8773n2;

    /* JADX INFO: renamed from: o2 */
    public final TextView f8774o2;

    /* JADX INFO: renamed from: p2 */
    public final LinearLayout f8775p2;

    /* JADX INFO: renamed from: q2 */
    public final AnimatedHelpTextView f8776q2;

    /* JADX INFO: renamed from: r2 */
    public final LinearLayout f8777r2;

    /* JADX INFO: renamed from: s2 */
    public final ImageView f8778s2;

    /* JADX INFO: renamed from: t2 */
    public final ViewPager2 f8779t2;

    /* JADX INFO: renamed from: u2 */
    public final TabLayout f8780u2;

    /* JADX INFO: renamed from: v2 */
    public final FrameLayout f8781v2;

    /* JADX INFO: renamed from: w2 */
    public final TextView f8782w2;

    /* JADX INFO: renamed from: x2 */
    public final SpenDrawingView f8783x2;

    /* JADX INFO: renamed from: y2 */
    public final LinearLayout f8784y2;

    /* JADX INFO: renamed from: z2 */
    public final FrameLayout f8785z2;

    public AiDrawingBodyLayoutBinding(InterfaceC5630d interfaceC5630d, View view, FrameLayout frameLayout, BodyLayout bodyLayout, BoundingBoxView boundingBoxView, LinearLayout linearLayout, LinearLayout linearLayout2, ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout3, AnimatedHelpTextView animatedHelpTextView, LinearLayout linearLayout4, ImageView imageView, ViewPager2 viewPager2, TabLayout tabLayout, FrameLayout frameLayout2, TextView textView2, SpenDrawingView spenDrawingView, LinearLayout linearLayout5, FrameLayout frameLayout3, LinearLayout linearLayout6, LinearLayout linearLayout7, TextView textView3) {
        super(interfaceC5630d, view, 1);
        this.f8768i2 = frameLayout;
        this.f8769j2 = bodyLayout;
        this.f8770k2 = boundingBoxView;
        this.f8771l2 = linearLayout;
        this.f8772m2 = linearLayout2;
        this.f8773n2 = constraintLayout;
        this.f8774o2 = textView;
        this.f8775p2 = linearLayout3;
        this.f8776q2 = animatedHelpTextView;
        this.f8777r2 = linearLayout4;
        this.f8778s2 = imageView;
        this.f8779t2 = viewPager2;
        this.f8780u2 = tabLayout;
        this.f8781v2 = frameLayout2;
        this.f8782w2 = textView2;
        this.f8783x2 = spenDrawingView;
        this.f8784y2 = linearLayout5;
        this.f8785z2 = frameLayout3;
        this.f8763A2 = linearLayout6;
        this.f8764B2 = linearLayout7;
        this.f8765C2 = textView3;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo4926q(BodyLayoutViewModel bodyLayoutViewModel);
}
