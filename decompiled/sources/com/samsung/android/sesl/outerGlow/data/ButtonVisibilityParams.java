package com.samsung.android.sesl.outerGlow.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/ButtonVisibilityParams;", "", "buttonsVisible", "", "(Z)V", "getButtonsVisible", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class ButtonVisibilityParams {
    private final boolean buttonsVisible;

    public ButtonVisibilityParams() {
        this(false, 1, null);
    }

    public static /* synthetic */ ButtonVisibilityParams copy$default(ButtonVisibilityParams buttonVisibilityParams, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = buttonVisibilityParams.buttonsVisible;
        }
        return buttonVisibilityParams.copy(z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getButtonsVisible() {
        return this.buttonsVisible;
    }

    public final ButtonVisibilityParams copy(boolean buttonsVisible) {
        return new ButtonVisibilityParams(buttonsVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ButtonVisibilityParams) && this.buttonsVisible == ((ButtonVisibilityParams) other).buttonsVisible;
    }

    public final boolean getButtonsVisible() {
        return this.buttonsVisible;
    }

    public int hashCode() {
        return Boolean.hashCode(this.buttonsVisible);
    }

    public String toString() {
        return "ButtonVisibilityParams(buttonsVisible=" + this.buttonsVisible + ")";
    }

    public ButtonVisibilityParams(boolean z9) {
        this.buttonsVisible = z9;
    }

    public /* synthetic */ ButtonVisibilityParams(boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z9);
    }
}
