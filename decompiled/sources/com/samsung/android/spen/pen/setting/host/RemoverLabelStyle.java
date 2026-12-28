package com.samsung.android.spen.pen.setting.host;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/RemoverLabelStyle;", "", "textSizePx", "", "textColor", "Landroid/content/res/ColorStateList;", "typeface", "Landroid/graphics/Typeface;", "<init>", "(FLandroid/content/res/ColorStateList;Landroid/graphics/Typeface;)V", "getTextSizePx", "()F", "getTextColor", "()Landroid/content/res/ColorStateList;", "getTypeface", "()Landroid/graphics/Typeface;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RemoverLabelStyle {
    private final ColorStateList textColor;
    private final float textSizePx;
    private final Typeface typeface;

    public RemoverLabelStyle(float f11, ColorStateList colorStateList, Typeface typeface) {
        this.textSizePx = f11;
        this.textColor = colorStateList;
        this.typeface = typeface;
    }

    public static /* synthetic */ RemoverLabelStyle copy$default(RemoverLabelStyle removerLabelStyle, float f11, ColorStateList colorStateList, Typeface typeface, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = removerLabelStyle.textSizePx;
        }
        if ((i11 & 2) != 0) {
            colorStateList = removerLabelStyle.textColor;
        }
        if ((i11 & 4) != 0) {
            typeface = removerLabelStyle.typeface;
        }
        return removerLabelStyle.copy(f11, colorStateList, typeface);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTextSizePx() {
        return this.textSizePx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorStateList getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    public final RemoverLabelStyle copy(float textSizePx, ColorStateList textColor, Typeface typeface) {
        return new RemoverLabelStyle(textSizePx, textColor, typeface);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoverLabelStyle)) {
            return false;
        }
        RemoverLabelStyle removerLabelStyle = (RemoverLabelStyle) other;
        return Float.compare(this.textSizePx, removerLabelStyle.textSizePx) == 0 && AbstractC6405j.m14274b(this.textColor, removerLabelStyle.textColor) && AbstractC6405j.m14274b(this.typeface, removerLabelStyle.typeface);
    }

    public final ColorStateList getTextColor() {
        return this.textColor;
    }

    public final float getTextSizePx() {
        return this.textSizePx;
    }

    public final Typeface getTypeface() {
        return this.typeface;
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.textSizePx) * 31;
        ColorStateList colorStateList = this.textColor;
        int iHashCode2 = (iHashCode + (colorStateList == null ? 0 : colorStateList.hashCode())) * 31;
        Typeface typeface = this.typeface;
        return iHashCode2 + (typeface != null ? typeface.hashCode() : 0);
    }

    public String toString() {
        return "RemoverLabelStyle(textSizePx=" + this.textSizePx + ", textColor=" + this.textColor + ", typeface=" + this.typeface + ')';
    }
}
