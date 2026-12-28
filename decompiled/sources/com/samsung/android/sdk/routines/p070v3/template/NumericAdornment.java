package com.samsung.android.sdk.routines.p070v3.template;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;", "", "Lcom/samsung/android/sdk/routines/v3/template/NumericAdornmentIcon;", "icon", "Lcom/samsung/android/sdk/routines/v3/template/UiText;", "accessibilityLabel", "<init>", "(Lcom/samsung/android/sdk/routines/v3/template/NumericAdornmentIcon;Lcom/samsung/android/sdk/routines/v3/template/UiText;)V", "component1", "()Lcom/samsung/android/sdk/routines/v3/template/NumericAdornmentIcon;", "component2", "()Lcom/samsung/android/sdk/routines/v3/template/UiText;", "copy", "(Lcom/samsung/android/sdk/routines/v3/template/NumericAdornmentIcon;Lcom/samsung/android/sdk/routines/v3/template/UiText;)Lcom/samsung/android/sdk/routines/v3/template/NumericAdornment;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/samsung/android/sdk/routines/v3/template/NumericAdornmentIcon;", "getIcon", "b", "Lcom/samsung/android/sdk/routines/v3/template/UiText;", "getAccessibilityLabel", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class NumericAdornment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NumericAdornmentIcon icon;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UiText accessibilityLabel;

    public NumericAdornment(NumericAdornmentIcon icon, UiText accessibilityLabel) {
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(accessibilityLabel, "accessibilityLabel");
        this.icon = icon;
        this.accessibilityLabel = accessibilityLabel;
    }

    public static /* synthetic */ NumericAdornment copy$default(NumericAdornment numericAdornment, NumericAdornmentIcon numericAdornmentIcon, UiText uiText, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            numericAdornmentIcon = numericAdornment.icon;
        }
        if ((i11 & 2) != 0) {
            uiText = numericAdornment.accessibilityLabel;
        }
        return numericAdornment.copy(numericAdornmentIcon, uiText);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NumericAdornmentIcon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UiText getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final NumericAdornment copy(NumericAdornmentIcon icon, UiText accessibilityLabel) {
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(accessibilityLabel, "accessibilityLabel");
        return new NumericAdornment(icon, accessibilityLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumericAdornment)) {
            return false;
        }
        NumericAdornment numericAdornment = (NumericAdornment) other;
        return this.icon == numericAdornment.icon && AbstractC6405j.m14274b(this.accessibilityLabel, numericAdornment.accessibilityLabel);
    }

    public final UiText getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final NumericAdornmentIcon getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return this.accessibilityLabel.hashCode() + (this.icon.hashCode() * 31);
    }

    public String toString() {
        return "NumericAdornment(icon=" + this.icon + ", accessibilityLabel=" + this.accessibilityLabel + ')';
    }
}
