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
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ToggleState;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ToggleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.util.RoleDescriptionAccessibilityDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p083d4.AbstractC3898n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/ToggleCapsuleLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "layout", "iconView", "Landroid/widget/ImageView;", "capsuleColor", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "bind", "", "capsule", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;", "handleToggleEvent", "state", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ToggleCapsuleLayout extends LinearLayout {
    private CapsuleColor capsuleColor;
    private final ImageView iconView;
    private final LinearLayout layout;

    public /* synthetic */ ToggleCapsuleLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void bind(ToggleCapsule capsule, CapsuleColor capsuleColor) {
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(capsuleColor, "capsuleColor");
        this.capsuleColor = capsuleColor;
        this.iconView.setImageURI(capsule.getIcon());
        this.layout.setTooltipText(capsule.getTitle());
        this.layout.setContentDescription(capsule.getTitle());
        LinearLayout linearLayout = this.layout;
        String string = getContext().getResources().getString(R$string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(linearLayout, new RoleDescriptionAccessibilityDelegate(string));
        LinearLayout linearLayout2 = this.layout;
        Drawable drawableMutate = linearLayout2.getBackground().mutate();
        AbstractC6405j.m14276d(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        RippleDrawable rippleDrawable = (RippleDrawable) drawableMutate;
        rippleDrawable.setColor(ColorStateList.valueOf(capsuleColor.getRippleColor()));
        linearLayout2.setBackground(rippleDrawable);
        handleToggleEvent(capsule.getCurrentState());
        this.layout.setOnClickListener(new ViewOnClickListenerC0248f(26, capsule));
        this.layout.setClickable(true);
        this.layout.setFocusable(true);
    }

    public final void handleToggleEvent(ToggleState state) {
        AbstractC6405j.m14278f(state, "state");
        if (state instanceof ToggleState.C2170On) {
            Drawable background = this.layout.getBackground();
            CapsuleColor capsuleColor = this.capsuleColor;
            if (capsuleColor == null) {
                AbstractC6405j.m14283k("capsuleColor");
                throw null;
            }
            background.setTint(capsuleColor.getToggleOnBackgroundColor());
            ImageView imageView = this.iconView;
            CapsuleColor capsuleColor2 = this.capsuleColor;
            if (capsuleColor2 == null) {
                AbstractC6405j.m14283k("capsuleColor");
                throw null;
            }
            imageView.setImageTintList(ColorStateList.valueOf(capsuleColor2.getToggleOnTintColor()));
            this.layout.setStateDescription(getContext().getResources().getString(R$string.capsule_toggle_on));
            return;
        }
        if (!(state instanceof ToggleState.Off)) {
            throw new C0436e0(7);
        }
        Drawable background2 = this.layout.getBackground();
        CapsuleColor capsuleColor3 = this.capsuleColor;
        if (capsuleColor3 == null) {
            AbstractC6405j.m14283k("capsuleColor");
            throw null;
        }
        background2.setTint(capsuleColor3.getGeneralBackgroundColor());
        ImageView imageView2 = this.iconView;
        CapsuleColor capsuleColor4 = this.capsuleColor;
        if (capsuleColor4 == null) {
            AbstractC6405j.m14283k("capsuleColor");
            throw null;
        }
        imageView2.setImageTintList(ColorStateList.valueOf(capsuleColor4.getGeneralTintColor()));
        this.layout.setStateDescription(getContext().getResources().getString(R$string.capsule_toggle_off));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleCapsuleLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        setLayoutParams(layoutParams);
        LayoutInflater.from(context).inflate(R$layout.simple_capsule_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.text_extraction_capsule_simple);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.layout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.text_extraction_capsule_simple_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.iconView = (ImageView) viewFindViewById2;
    }
}
