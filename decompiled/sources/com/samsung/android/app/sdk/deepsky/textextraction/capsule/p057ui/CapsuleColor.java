package com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "", "", "generalBackgroundColor", "generalTintColor", "toggleOnBackgroundColor", "toggleOnTintColor", "entityBackgroundColor", "entityTintColor", "rippleColor", "<init>", "(IIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getGeneralBackgroundColor", "getGeneralTintColor", "getToggleOnBackgroundColor", "getToggleOnTintColor", "getEntityBackgroundColor", "getEntityTintColor", "getRippleColor", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class CapsuleColor {
    private final int entityBackgroundColor;
    private final int entityTintColor;
    private final int generalBackgroundColor;
    private final int generalTintColor;
    private final int rippleColor;
    private final int toggleOnBackgroundColor;
    private final int toggleOnTintColor;

    public CapsuleColor(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.generalBackgroundColor = i11;
        this.generalTintColor = i12;
        this.toggleOnBackgroundColor = i13;
        this.toggleOnTintColor = i14;
        this.entityBackgroundColor = i15;
        this.entityTintColor = i16;
        this.rippleColor = i17;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleColor)) {
            return false;
        }
        CapsuleColor capsuleColor = (CapsuleColor) other;
        return this.generalBackgroundColor == capsuleColor.generalBackgroundColor && this.generalTintColor == capsuleColor.generalTintColor && this.toggleOnBackgroundColor == capsuleColor.toggleOnBackgroundColor && this.toggleOnTintColor == capsuleColor.toggleOnTintColor && this.entityBackgroundColor == capsuleColor.entityBackgroundColor && this.entityTintColor == capsuleColor.entityTintColor && this.rippleColor == capsuleColor.rippleColor;
    }

    public final int getEntityBackgroundColor() {
        return this.entityBackgroundColor;
    }

    public final int getEntityTintColor() {
        return this.entityTintColor;
    }

    public final int getGeneralBackgroundColor() {
        return this.generalBackgroundColor;
    }

    public final int getGeneralTintColor() {
        return this.generalTintColor;
    }

    public final int getRippleColor() {
        return this.rippleColor;
    }

    public final int getToggleOnBackgroundColor() {
        return this.toggleOnBackgroundColor;
    }

    public final int getToggleOnTintColor() {
        return this.toggleOnTintColor;
    }

    public int hashCode() {
        return Integer.hashCode(this.rippleColor) + AbstractC2834b.m8485b(this.entityTintColor, AbstractC2834b.m8485b(this.entityBackgroundColor, AbstractC2834b.m8485b(this.toggleOnTintColor, AbstractC2834b.m8485b(this.toggleOnBackgroundColor, AbstractC2834b.m8485b(this.generalTintColor, Integer.hashCode(this.generalBackgroundColor) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i11 = this.generalBackgroundColor;
        int i12 = this.generalTintColor;
        int i13 = this.toggleOnBackgroundColor;
        int i14 = this.toggleOnTintColor;
        int i15 = this.entityBackgroundColor;
        int i16 = this.entityTintColor;
        int i17 = this.rippleColor;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("CapsuleColor(generalBackgroundColor=", ", generalTintColor=", ", toggleOnBackgroundColor=", i11, i12);
        AbstractC6317a.m14178v(sbM8502s, i13, ", toggleOnTintColor=", i14, ", entityBackgroundColor=");
        AbstractC6317a.m14178v(sbM8502s, i15, ", entityTintColor=", i16, ", rippleColor=");
        return AbstractC6317a.m14169m(sbM8502s, i17, ")");
    }
}
