package com.google.android.material.appbar.model.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p491v.C10599u2;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u000f"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/ViewPagerAppBarWhiteCaseView;", "Lcom/google/android/material/appbar/model/view/ViewPagerAppBarView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "updateResource", "", "getViewPagerBackgroundColorStateList", "Landroid/content/res/ColorStateList;", "getViewPagerIndicatorOffWithWhiteCaseColor", "", "getViewPagerIndicatorOnWithWhiteCaseColor", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class ViewPagerAppBarWhiteCaseView extends ViewPagerAppBarView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewPagerAppBarWhiteCaseView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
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

    private final int getViewPagerIndicatorOffWithWhiteCaseColor(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            i11 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off_with_white_case_for_theme : R.color.sesl_appbar_viewpager_indicator_off_dark_for_theme;
        } else {
            i11 = AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_viewpager_indicator_off_with_white_case : R.color.sesl_appbar_viewpager_indicator_off_dark;
        }
        return context.getColor(i11);
    }

    private final int getViewPagerIndicatorOnWithWhiteCaseColor(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            AbstractC11782k8.m21089a(context);
            i11 = R.color.sesl_appbar_viewpager_indicator_on_with_white_case_for_theme;
        } else {
            AbstractC11782k8.m21089a(context);
            i11 = R.color.sesl_appbar_viewpager_indicator_on_with_white_case;
        }
        return context.getColor(i11);
    }

    @Override // com.google.android.material.appbar.model.view.ViewPagerAppBarView, ga.AbstractC5124a
    public void updateResource(Context context) {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        AbstractC6405j.m14278f(context, "context");
        ViewPager2 viewpager = getViewpager();
        if (viewpager != null) {
            viewpager.setBackgroundTintList(getViewPagerBackgroundColorStateList(context));
            RecyclerView.Adapter adapter = viewpager.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        C10599u2 indicator = getIndicator();
        if (indicator != null) {
            Drawable drawable = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
            Drawable drawable2 = null;
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                drawableMutate = null;
            } else {
                drawableMutate.setTint(getViewPagerIndicatorOffWithWhiteCaseColor(context));
            }
            indicator.setDefaultCircle(drawableMutate);
            Drawable drawable3 = context.getDrawable(R.drawable.sesl_viewpager_indicator_on_off);
            if (drawable3 != null && (drawableMutate2 = drawable3.mutate()) != null) {
                drawableMutate2.setTint(getViewPagerIndicatorOnWithWhiteCaseColor(context));
                drawable2 = drawableMutate2;
            }
            indicator.setSelectCircle(drawable2);
        }
    }

    public /* synthetic */ ViewPagerAppBarWhiteCaseView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerAppBarWhiteCaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
