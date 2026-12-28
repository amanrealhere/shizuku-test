package com.google.android.material.oneui.floatingdock.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
public final class FloatingMenuItemView extends AppCompatImageView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FloatingMenuItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.Button";
    }

    public /* synthetic */ FloatingMenuItemView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        setBackground(context.getDrawable(AbstractC11782k8.m21089a(context) ? R.drawable.sesl_floating_pane_menu_item_background_ripple : R.drawable.sesl_floating_pane_menu_item_background_ripple_dark));
    }
}
