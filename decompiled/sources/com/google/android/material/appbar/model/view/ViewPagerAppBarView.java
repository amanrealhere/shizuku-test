package com.google.android.material.appbar.model.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.internal.MaxWidthLinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import ga.AbstractC5124a;
import ga.C5127d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p083d4.AbstractC3898n0;
import p115e8.C4208e;
import p144fa.AbstractC4719z;
import p144fa.C4716w;
import p416r6.C8903i;
import p491v.C10599u2;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010&\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010*\u001a\u0004\u0018\u00010)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/ViewPagerAppBarView;", "Lga/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/content/res/ColorStateList;", "getViewPagerBackgroundColorStateList", "(Landroid/content/Context;)Landroid/content/res/ColorStateList;", "", "getViewPagerIndicatorOffColor", "(Landroid/content/Context;)I", "getViewPagerIndicatorOnColor", "", "adjustViewPagerLayout", "()V", "inflate", "updateResource", "(Landroid/content/Context;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewpager", "Landroidx/viewpager2/widget/ViewPager2;", "getViewpager", "()Landroidx/viewpager2/widget/ViewPager2;", "setViewpager", "(Landroidx/viewpager2/widget/ViewPager2;)V", "Landroid/view/ViewGroup;", "viewPagerContainer", "Landroid/view/ViewGroup;", "getViewPagerContainer", "()Landroid/view/ViewGroup;", "setViewPagerContainer", "(Landroid/view/ViewGroup;)V", "viewPagerParent", "getViewPagerParent", "setViewPagerParent", "bottomLayout", "getBottomLayout", "setBottomLayout", "Lv/u2;", "indicator", "Lv/u2;", "getIndicator", "()Lv/u2;", "setIndicator", "(Lv/u2;)V", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class ViewPagerAppBarView extends AbstractC5124a {
    private ViewGroup bottomLayout;
    private C10599u2 indicator;
    private ViewGroup viewPagerContainer;
    private ViewGroup viewPagerParent;
    private ViewPager2 viewpager;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewPagerAppBarView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    private final void adjustViewPagerLayout() {
        Pair pair;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        Integer numValueOf = Integer.valueOf(MOCRLang.GURMUKHI);
        int i11 = context.getResources().getDisplayMetrics().widthPixels;
        AbstractC4719z.m12201b(this);
        int i12 = (int) (i11 / context.getResources().getDisplayMetrics().density);
        float f11 = context.getResources().getDisplayMetrics().density;
        if (i12 <= 291) {
            int i13 = i12 - 20;
            if (i13 < 0) {
                i13 = 0;
            }
            pair = new Pair(Integer.valueOf(i13), numValueOf);
        } else {
            pair = new Pair(312, numValueOf);
        }
        int iIntValue = ((Number) pair.f28131a).intValue();
        int iIntValue2 = ((Number) pair.f28132b).intValue();
        Integer numValueOf2 = Integer.valueOf((int) (iIntValue * context.getResources().getDisplayMetrics().density));
        Integer numValueOf3 = Integer.valueOf((int) (iIntValue2 * context.getResources().getDisplayMetrics().density));
        int iIntValue3 = numValueOf2.intValue();
        int iIntValue4 = numValueOf3.intValue();
        if (iIntValue4 == 0) {
            iIntValue4 = -1;
        }
        ViewPager2 viewPager2 = this.viewpager;
        if (viewPager2 != null) {
            viewPager2.setLayoutParams(new LinearLayout.LayoutParams(-1, iIntValue4));
        }
        ViewGroup viewGroup = this.viewPagerParent;
        MaxWidthLinearLayout maxWidthLinearLayout = viewGroup instanceof MaxWidthLinearLayout ? (MaxWidthLinearLayout) viewGroup : null;
        if (maxWidthLinearLayout != null) {
            maxWidthLinearLayout.setMaxWidth(iIntValue3);
        }
    }

    private final ColorStateList getViewPagerBackgroundColorStateList(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            AbstractC11782k8.m21089a(context);
            i11 = R.color.sesl_viewpager_background_for_theme;
        } else {
            i11 = AbstractC11782k8.m21089a(context) ? R.color.sesl_viewpager_background : R.color.sesl_viewpager_background_dark;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(context.getColor(i11));
        AbstractC6405j.m14277e(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }

    private final int getViewPagerIndicatorOffColor(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            i11 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off_for_theme : R.color.sesl_appbar_viewpager_indicator_off_dark_for_theme;
        } else {
            i11 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off : R.color.sesl_appbar_viewpager_indicator_off_dark;
        }
        return context.getColor(i11);
    }

    private final int getViewPagerIndicatorOnColor(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            AbstractC11782k8.m21089a(context);
            i11 = R.color.sesl_appbar_viewpager_indicator_on_for_theme;
        } else {
            AbstractC11782k8.m21089a(context);
            i11 = R.color.sesl_appbar_viewpager_indicator_on;
        }
        return context.getColor(i11);
    }

    public final ViewGroup getBottomLayout() {
        return this.bottomLayout;
    }

    public final C10599u2 getIndicator() {
        return this.indicator;
    }

    public final ViewGroup getViewPagerContainer() {
        return this.viewPagerContainer;
    }

    public final ViewGroup getViewPagerParent() {
        return this.viewPagerParent;
    }

    public final ViewPager2 getViewpager() {
        return this.viewpager;
    }

    public void inflate() {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        int i11;
        int i12;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.sesl_app_bar_viewpager, (ViewGroup) this, false);
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup == null) {
            return;
        }
        this.viewpager = (ViewPager2) viewGroup.findViewById(R.id.app_bar_viewpager);
        this.viewPagerContainer = (ViewGroup) viewGroup.findViewById(R.id.app_bar_viewpager_container);
        this.viewPagerParent = (ViewGroup) viewGroup.findViewById(R.id.app_bar_viewpager_parent);
        this.bottomLayout = (ViewGroup) viewGroup.findViewById(R.id.bottom_layout);
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        C10599u2 c10599u2 = new C10599u2(context, null);
        c10599u2.f42341a = new ArrayList();
        Drawable drawable = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            drawableMutate = null;
        } else {
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                if (AbstractC11782k8.m21091c(context)) {
                    i12 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off_for_theme : R.color.sesl_appbar_viewpager_indicator_off_dark_for_theme;
                } else {
                    i12 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off : R.color.sesl_appbar_viewpager_indicator_off_dark;
                }
                gradientDrawable.setColor(ColorStateList.valueOf(context.getColor(i12)));
            }
        }
        c10599u2.f42343c = drawableMutate;
        Drawable drawable2 = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
        if (drawable2 == null || (drawableMutate2 = drawable2.mutate()) == null) {
            drawableMutate2 = null;
        } else {
            GradientDrawable gradientDrawable2 = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
            if (gradientDrawable2 != null) {
                if (AbstractC11782k8.m21091c(context)) {
                    AbstractC11782k8.m21089a(context);
                    i11 = R.color.sesl_appbar_viewpager_indicator_on_for_theme;
                } else {
                    AbstractC11782k8.m21089a(context);
                    i11 = R.color.sesl_appbar_viewpager_indicator_on;
                }
                gradientDrawable2.setColor(ColorStateList.valueOf(context.getColor(i11)));
            }
        }
        c10599u2.f42344d = drawableMutate2;
        c10599u2.f42345e = -1;
        c10599u2.setOnItemClickListener(new C4208e(12, this));
        this.indicator = c10599u2;
        ViewPager2 viewPager2 = this.viewpager;
        if (viewPager2 != null) {
            viewPager2.f3412s2 = true;
            viewPager2.f3391M.setEdgeEffectEnabled(false);
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.95f).setDuration(400L);
            viewPager2.f3408p2 = duration;
            PathInterpolator pathInterpolator = ViewPager2.f3388v2;
            duration.setInterpolator(pathInterpolator);
            viewPager2.f3408p2.addUpdateListener(new C8903i(viewPager2, 0));
            ValueAnimator duration2 = ValueAnimator.ofFloat(0.95f, 1.0f).setDuration(400L);
            viewPager2.f3409q2 = duration2;
            duration2.setInterpolator(pathInterpolator);
            viewPager2.f3409q2.addUpdateListener(new C8903i(viewPager2, 1));
            viewPager2.f3409q2.addListener(new C4716w(3, viewPager2));
            if (viewPager2.f3391M.getClipChildren()) {
                viewPager2.f3391M.setClipChildren(false);
            }
            Drawable drawable3 = viewPager2.getContext().getDrawable(R.drawable.sesl_viewpager_background);
            viewPager2.setBackground(drawable3 != null ? drawable3.mutate() : null);
        }
        ViewPager2 viewPager3 = this.viewpager;
        AbstractC6405j.m14275c(viewPager3);
        AbstractC3898n0.m11322h(viewPager3, new C5127d(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        ViewGroup viewGroup2 = this.bottomLayout;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.indicator, layoutParams);
        }
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        updateResource(context2);
        addView(viewGroup);
    }

    public final void setBottomLayout(ViewGroup viewGroup) {
        this.bottomLayout = viewGroup;
    }

    public final void setIndicator(C10599u2 c10599u2) {
        this.indicator = c10599u2;
    }

    public final void setViewPagerContainer(ViewGroup viewGroup) {
        this.viewPagerContainer = viewGroup;
    }

    public final void setViewPagerParent(ViewGroup viewGroup) {
        this.viewPagerParent = viewGroup;
    }

    public final void setViewpager(ViewPager2 viewPager2) {
        this.viewpager = viewPager2;
    }

    @Override // ga.AbstractC5124a
    public void updateResource(Context context) {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        AbstractC6405j.m14278f(context, "context");
        ViewPager2 viewPager2 = this.viewpager;
        if (viewPager2 != null) {
            adjustViewPagerLayout();
            viewPager2.setBackgroundTintList(getViewPagerBackgroundColorStateList(context));
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        C10599u2 c10599u2 = this.indicator;
        if (c10599u2 != null) {
            Drawable drawable = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
            Drawable drawable2 = null;
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                drawableMutate = null;
            } else {
                drawableMutate.setTint(getViewPagerIndicatorOffColor(context));
            }
            c10599u2.setDefaultCircle(drawableMutate);
            Drawable drawable3 = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
            if (drawable3 != null && (drawableMutate2 = drawable3.mutate()) != null) {
                drawableMutate2.setTint(getViewPagerIndicatorOnColor(context));
                drawable2 = drawableMutate2;
            }
            c10599u2.setSelectCircle(drawable2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerAppBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        inflate();
    }

    public /* synthetic */ ViewPagerAppBarView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
