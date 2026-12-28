package com.samsung.android.sdk.routines.p070v3.data;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/TargetInstanceInfoExtra;", "", "isNegative", "", "<init>", "(I)V", "()I", "setNegative", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class TargetInstanceInfoExtra {
    private int isNegative;

    public TargetInstanceInfoExtra() {
        this(0, 1, null);
    }

    public static /* synthetic */ TargetInstanceInfoExtra copy$default(TargetInstanceInfoExtra targetInstanceInfoExtra, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = targetInstanceInfoExtra.isNegative;
        }
        return targetInstanceInfoExtra.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsNegative() {
        return this.isNegative;
    }

    public final TargetInstanceInfoExtra copy(int isNegative) {
        return new TargetInstanceInfoExtra(isNegative);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TargetInstanceInfoExtra) && this.isNegative == ((TargetInstanceInfoExtra) other).isNegative;
    }

    public int hashCode() {
        return Integer.hashCode(this.isNegative);
    }

    public final int isNegative() {
        return this.isNegative;
    }

    public final void setNegative(int i11) {
        this.isNegative = i11;
    }

    public String toString() {
        return AbstractC0073a.m166r(new StringBuilder("TargetInstanceInfoExtra(isNegative="), this.isNegative, ')');
    }

    public TargetInstanceInfoExtra(int i11) {
        this.isNegative = i11;
    }

    public /* synthetic */ TargetInstanceInfoExtra(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }
}
