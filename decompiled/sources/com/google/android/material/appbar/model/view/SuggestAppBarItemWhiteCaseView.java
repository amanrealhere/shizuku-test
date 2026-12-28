package com.google.android.material.appbar.model.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11782k8;
import p573y3.C12263a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u000bH\u0002¨\u0006\u000f"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/SuggestAppBarItemWhiteCaseView;", "Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "updateResource", "", "getCloseDrawable", "Landroid/graphics/drawable/Drawable;", "getViewPagerItemBackgroundWhiteWhiteCaseColor", "", "getSuggestTitleWithWhiteCaseColor", "getSuggestSubTitleWithWhiteCaseColor", "getSuggestButtonTextColorWithWhiteCase", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarItemWhiteCaseView extends SuggestAppBarItemView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarItemWhiteCaseView(Context context) {
        super(context, null, 2, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final Drawable getCloseDrawable(Context context) {
        int i11;
        AbstractC6405j.m14278f(context, "context");
        if (AbstractC11782k8.m21091c(context)) {
            i11 = AbstractC11782k8.m21089a(context) ? R.drawable.sesl_close_button_recoil_background_with_white_case_for_theme : R.drawable.sesl_close_button_recoil_background_dark_for_theme;
        } else {
            i11 = AbstractC11782k8.m21089a(context) ? R.drawable.sesl_close_button_recoil_background_with_white_case : R.drawable.sesl_close_button_recoil_background_dark;
        }
        return context.getDrawable(i11);
    }

    private final int getSuggestButtonTextColorWithWhiteCase() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        boolean zM21091c = AbstractC11782k8.m21091c(context);
        int i11 = R.color.sesl_suggest_button_text_color_with_white_case;
        if (zM21091c) {
            if (!AbstractC11782k8.m21089a(context)) {
                i11 = R.color.sesl_suggest_button_text_color_dark_for_theme;
            }
        } else if (!AbstractC11782k8.m21089a(context)) {
            i11 = R.color.sesl_suggest_button_text_color_dark;
        }
        return context.getColor(i11);
    }

    private final int getSuggestSubTitleWithWhiteCaseColor(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return context.getColor(AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_suggest_sub_title_with_white_case : R.color.sesl_appbar_suggest_sub_title_with_white_case_dark);
    }

    private final int getSuggestTitleWithWhiteCaseColor(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return context.getColor(AbstractC11782k8.m21089a(context) ? R.color.sesl_appbar_suggest_title_with_white_case : R.color.sesl_appbar_suggest_title_with_white_case_dark);
    }

    private final int getViewPagerItemBackgroundWhiteWhiteCaseColor(Context context) {
        AbstractC6405j.m14278f(context, "context");
        boolean zM21091c = AbstractC11782k8.m21091c(context);
        int i11 = R.color.sesl_viewpager_item_background_dark;
        if (zM21091c) {
            if (AbstractC11782k8.m21089a(context)) {
                i11 = R.color.sesl_viewpager_item_background_with_white_case_for_theme;
            }
        } else if (AbstractC11782k8.m21089a(context)) {
            i11 = R.color.sesl_viewpager_item_background_with_white_case;
        }
        return context.getColor(i11);
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarItemView, com.google.android.material.appbar.model.view.SuggestAppBarView, ga.AbstractC5124a
    public void updateResource(Context context) {
        AbstractC6405j.m14278f(context, "context");
        super.updateResource(context);
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            rootView.setBackgroundTintList(ColorStateList.valueOf(getViewPagerItemBackgroundWhiteWhiteCaseColor(context)));
        }
        TextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setTextColor(getSuggestTitleWithWhiteCaseColor(context));
        }
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            subTitleView.setTextColor(getSuggestSubTitleWithWhiteCaseColor(context));
        }
        ImageButton close = getClose();
        if (close != null) {
            close.setBackground(getCloseDrawable(context));
        }
        ImageButton close2 = getClose();
        if (close2 != null && (close2.getBackground() instanceof SeslRecoilDrawable)) {
            C12263a.m21795a(close2);
        }
        updateButtons(getButtons());
    }
}
