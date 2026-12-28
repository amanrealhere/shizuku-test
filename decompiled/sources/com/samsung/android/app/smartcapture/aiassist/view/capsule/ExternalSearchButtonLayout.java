package com.samsung.android.app.smartcapture.aiassist.view.capsule;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/capsule/ExternalSearchButtonLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View$OnTouchListener;", "l", "", "setOnTouchListener", "(Landroid/view/View$OnTouchListener;)V", "", "getSearchButtonLayoutWidth", "()I", "", "c", "Z", "isDisplayed", "()Z", "setDisplayed", "(Z)V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExternalSearchButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final LinearLayout f12808a;

    /* JADX INFO: renamed from: b */
    public final ImageView f12809b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isDisplayed;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExternalSearchButtonLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    public final int getSearchButtonLayoutWidth() {
        if (!this.isDisplayed) {
            return 0;
        }
        return (getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2) + getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_height_width);
    }

    public final void setDisplayed(boolean z9) {
        this.isDisplayed = z9;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l11) {
        this.f12808a.setOnTouchListener(l11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalSearchButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        View viewInflate = View.inflate(context, R.layout.ai_select_capsule_external_search, this);
        View viewFindViewById = viewInflate.findViewById(R.id.search_button);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f12808a = linearLayout;
        ViewHelper.m6754a(linearLayout);
        View viewFindViewById2 = viewInflate.findViewById(R.id.capture_ai_bottom_cts_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f12809b = imageView;
        viewInflate.setTooltipText(context.getString(R.string.ai_select_capsule_lens));
        linearLayout.setBackgroundDrawable(AbstractC11227oc.m20516a(getContext(), R.drawable.nudge_capsule_background));
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.ai_select_text_tint_unchecked)));
    }

    public /* synthetic */ ExternalSearchButtonLayout(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
