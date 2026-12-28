package com.google.android.material.appbar.model.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/SuggestAppBarHorizontalItemView;", "Lcom/google/android/material/appbar/model/view/SuggestAppBarItemView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "contentContainer", "Landroid/view/ViewGroup;", "getContentContainer", "()Landroid/view/ViewGroup;", "setContentContainer", "(Landroid/view/ViewGroup;)V", "inflate", "", "setContentView", "view", "Landroid/view/View;", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SuggestAppBarHorizontalItemView extends SuggestAppBarItemView {
    private ViewGroup contentContainer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SuggestAppBarHorizontalItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarItemView
    public ViewGroup getContentContainer() {
        return this.contentContainer;
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarItemView, com.google.android.material.appbar.model.view.SuggestAppBarView
    public void inflate() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.sesl_app_bar_suggest_horizontal_in_viewpager, (ViewGroup) this, false);
        ImageButton imageButton = null;
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.sesl_appbar_suggest_in_viewpager);
        viewGroup2.setBackgroundResource(R.drawable.sesl_viewpager_item_background);
        setRootView(viewGroup2);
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

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarItemView
    public void setContentContainer(ViewGroup viewGroup) {
        this.contentContainer = viewGroup;
    }

    @Override // com.google.android.material.appbar.model.view.SuggestAppBarItemView
    public void setContentView(View view) {
        ViewGroup contentContainer = getContentContainer();
        if (contentContainer != null) {
            contentContainer.removeAllViews();
            if (view != null) {
                contentContainer.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            contentContainer.setVisibility(view != null ? 0 : 8);
        }
    }

    public /* synthetic */ SuggestAppBarHorizontalItemView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestAppBarHorizontalItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
