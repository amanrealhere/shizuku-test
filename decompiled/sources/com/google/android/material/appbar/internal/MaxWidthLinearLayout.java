package com.google.android.material.appbar.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.protobuf.EnumC1814f0;
import kotlin.jvm.internal.AbstractC6405j;
import p089da.AbstractC3985a;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
public final class MaxWidthLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public int f6990a;

    /* JADX INFO: renamed from: b */
    public final boolean f6991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxWidthLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20735t);
        AbstractC6405j.m14277e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f6991b = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean getExcludePaddingFromMaxWidth() {
        return this.f6991b;
    }

    public final int getMaxWidth() {
        return this.f6990a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int paddingRight;
        if (this.f6991b) {
            paddingRight = getPaddingRight() + getPaddingLeft() + this.f6990a;
        } else {
            paddingRight = this.f6990a;
        }
        if (this.f6990a == 0 || paddingRight <= 0) {
            paddingRight = EnumC1814f0.EDITION_MAX_VALUE;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(AbstractC11346v1.m20596c(View.MeasureSpec.getSize(i11), getSuggestedMinimumWidth(), paddingRight), 1073741824), i12);
    }

    public final void setMaxWidth(int i11) {
        if (this.f6990a != i11) {
            this.f6990a = i11;
            requestLayout();
        }
    }
}
