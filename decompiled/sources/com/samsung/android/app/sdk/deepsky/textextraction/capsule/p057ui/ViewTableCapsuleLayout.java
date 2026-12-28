package com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ViewTableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.util.RoleDescriptionAccessibilityDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p083d4.AbstractC3898n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/ViewTableCapsuleLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "layout", "iconView", "Landroid/widget/ImageView;", "textView", "Landroid/widget/TextView;", "bind", "", "capsule", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;", "capsuleColor", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewTableCapsuleLayout extends LinearLayout {
    private final ImageView iconView;
    private final LinearLayout layout;
    private final TextView textView;

    public /* synthetic */ ViewTableCapsuleLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void bind(ViewTableCapsule capsule, CapsuleColor capsuleColor) {
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(capsuleColor, "capsuleColor");
        this.iconView.setImageURI(capsule.getIcon());
        this.iconView.setImageTintList(ColorStateList.valueOf(capsuleColor.getEntityTintColor()));
        this.textView.setText(capsule.getTitle());
        this.textView.setTextColor(capsuleColor.getEntityTintColor());
        LinearLayout linearLayout = this.layout;
        Drawable drawableMutate = linearLayout.getBackground().mutate();
        AbstractC6405j.m14276d(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        RippleDrawable rippleDrawable = (RippleDrawable) drawableMutate;
        rippleDrawable.setTint(capsuleColor.getEntityBackgroundColor());
        rippleDrawable.setColor(ColorStateList.valueOf(capsuleColor.getRippleColor()));
        linearLayout.setBackground(rippleDrawable);
        this.layout.setTooltipText(capsule.getTitle());
        this.layout.setContentDescription(capsule.getTitle());
        LinearLayout linearLayout2 = this.layout;
        String string = getContext().getResources().getString(R$string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(linearLayout2, new RoleDescriptionAccessibilityDelegate(string));
        this.layout.setOnClickListener(new ViewOnClickListenerC0248f(27, capsule));
        this.layout.setClickable(true);
        this.layout.setFocusable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTableCapsuleLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        setLayoutParams(layoutParams);
        LayoutInflater.from(context).inflate(R$layout.view_table_capsule_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.text_extraction_capsule_view_table);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.layout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.text_extraction_capsule_view_table_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.iconView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.text_extraction_capsule_view_table_text);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.textView = (TextView) viewFindViewById3;
    }
}
