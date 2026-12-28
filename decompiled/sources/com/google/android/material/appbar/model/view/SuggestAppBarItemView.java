package com.google.android.material.appbar.model.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p362p.EnumC8074a;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11947y5;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0016\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0004J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0012\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\"H\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006#"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;", "Lcom/google/android/material/appbar/model/view/SuggestAppBarView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rootView", "Landroid/view/ViewGroup;", "getRootView", "()Landroid/view/ViewGroup;", "setRootView", "(Landroid/view/ViewGroup;)V", "contentContainer", "getContentContainer", "setContentContainer", "inflate", "", "updateResource", "updateButtons", "buttons", "", "Landroid/widget/Button;", "updateButton", "button", "getSuggestButtonTextColor", "", "getButtonTextColor", "setContentView", "view", "Landroid/view/View;", "setImage", "drawable", "Landroid/graphics/drawable/Drawable;", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarItemView extends SuggestAppBarView {
    private ViewGroup contentContainer;
    private ViewGroup rootView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SuggestAppBarItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    private final int getButtonTextColor() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        boolean zM21091c = AbstractC11782k8.m21091c(context);
        int i11 = R.color.sesl_button_text_color;
        if (zM21091c) {
            if (!AbstractC11782k8.m21089a(context)) {
                i11 = R.color.sesl_button_text_color_dark_for_theme;
            }
        } else if (!AbstractC11782k8.m21089a(context)) {
            i11 = R.color.sesl_button_text_color_dark;
        }
        return context.getColor(i11);
    }

    private final int getSuggestButtonTextColor() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        boolean zM21091c = AbstractC11782k8.m21091c(context);
        int i11 = R.color.sesl_suggest_button_text_color;
        if (zM21091c) {
            if (!AbstractC11782k8.m21089a(context)) {
                i11 = R.color.sesl_suggest_button_text_color_dark_for_theme;
            }
        } else if (!AbstractC11782k8.m21089a(context)) {
            i11 = R.color.sesl_suggest_button_text_color_dark;
        }
        return context.getColor(i11);
    }

    private final void updateButton(Button button) {
        button.setTextColor(getButtonTextColor());
        AbstractC11947y5.m21330a(button, R.dimen.sesl_appbar_button_text_size, EnumC8074a.MEDIUM);
    }

    public ViewGroup getContentContainer() {
        return this.contentContainer;
    }

    @Override // android.view.View
    public final ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarView
    public void inflate() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.sesl_app_bar_suggest_in_viewpager, (ViewGroup) this, false);
        ImageButton imageButton = null;
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.sesl_appbar_suggest_in_viewpager);
        if (viewGroup2 != null) {
            viewGroup2.setBackgroundResource(R.drawable.sesl_viewpager_item_background);
        } else {
            viewGroup2 = null;
        }
        this.rootView = viewGroup2;
        setTitleView((TextView) viewGroup.findViewById(R.id.suggest_app_bar_title));
        setSubTitleView((TextView) viewGroup.findViewById(R.id.suggest_app_bar_sub_title));
        setContentContainer((ViewGroup) viewGroup.findViewById(R.id.suggest_app_bar_content));
        ImageButton imageButton2 = (ImageButton) viewGroup.findViewById(R.id.suggest_app_bar_close);
        if (imageButton2 != null) {
            AbstractC12522mb.m22035f(imageButton2, AbstractC12685vc.m22200a());
            imageButton = imageButton2;
        }
        setClose(imageButton);
        setBottomLayout((ViewGroup) viewGroup.findViewById(R.id.suggest_app_bar_bottom_layout));
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        updateResource(context);
        addView(viewGroup);
    }

    public void setContentContainer(ViewGroup viewGroup) {
        this.contentContainer = viewGroup;
    }

    public void setContentView(View view) {
        boolean z9 = view != null;
        ViewGroup contentContainer = getContentContainer();
        if (contentContainer != null) {
            contentContainer.removeAllViews();
            if (z9) {
                contentContainer.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            contentContainer.setVisibility(view != null ? 0 : 8);
        }
        ViewGroup bottomLayout = getBottomLayout();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ViewGroup.LayoutParams layoutParams = bottomLayout != null ? bottomLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            int dimensionPixelSize = z9 ? 0 : getResources().getDimensionPixelSize(R.dimen.sesl_appbar_suggest_button_top_margin);
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i11 = marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i12 = marginLayoutParams4 != null ? marginLayoutParams4.rightMargin : 0;
            ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
            marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            marginLayoutParams2.setMargins(i11, dimensionPixelSize, i12, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            marginLayoutParams = marginLayoutParams2;
        }
        ViewGroup bottomLayout2 = getBottomLayout();
        if (bottomLayout2 != null) {
            bottomLayout2.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarView
    @InterfaceC6854c
    public void setImage(Drawable drawable) {
        ImageView imageView;
        if (drawable != null) {
            imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageDrawable(drawable);
        } else {
            imageView = null;
        }
        setContentView(imageView);
    }

    public final void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public final void updateButtons(List<? extends Button> buttons) {
        AbstractC6405j.m14278f(buttons, "buttons");
        Iterator<T> it = buttons.iterator();
        while (it.hasNext()) {
            updateButton((Button) it.next());
        }
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarView, ga.AbstractC5124a
    public void updateResource(Context context) {
        AbstractC6405j.m14278f(context, "context");
        super.updateResource(context);
        boolean zM21089a = AbstractC11782k8.m21089a(context);
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            viewGroup.setBackgroundTintList(ColorStateList.valueOf(context.getColor(zM21089a ? R.color.sesl_viewpager_item_background : R.color.sesl_viewpager_item_background_dark)));
        }
        TextView titleView = getTitleView();
        if (titleView != null) {
            AbstractC11947y5.m21330a(titleView, R.dimen.sesl_appbar_suggest_title_text_size, EnumC8074a.SMALL);
        }
        TextView subTitleView = getSubTitleView();
        if (subTitleView != null) {
            AbstractC11947y5.m21330a(subTitleView, R.dimen.sesl_appbar_suggest_sub_title_size, EnumC8074a.SMALL);
        }
        updateButtons(getButtons());
    }

    public /* synthetic */ SuggestAppBarItemView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
