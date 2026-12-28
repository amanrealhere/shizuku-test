package com.samsung.android.vexfwk.param;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkInvisibleWatermarkResult;", "", "isWatermarkDetected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkInvisibleWatermarkResult {
    private final boolean isWatermarkDetected;

    public VexFwkInvisibleWatermarkResult() {
        this(false, 1, null);
    }

    public static /* synthetic */ VexFwkInvisibleWatermarkResult copy$default(VexFwkInvisibleWatermarkResult vexFwkInvisibleWatermarkResult, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z9 = vexFwkInvisibleWatermarkResult.isWatermarkDetected;
        }
        return vexFwkInvisibleWatermarkResult.copy(z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsWatermarkDetected() {
        return this.isWatermarkDetected;
    }

    public final VexFwkInvisibleWatermarkResult copy(boolean isWatermarkDetected) {
        return new VexFwkInvisibleWatermarkResult(isWatermarkDetected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VexFwkInvisibleWatermarkResult) && this.isWatermarkDetected == ((VexFwkInvisibleWatermarkResult) other).isWatermarkDetected;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isWatermarkDetected);
    }

    public final boolean isWatermarkDetected() {
        return this.isWatermarkDetected;
    }

    public String toString() {
        return "VexFwkInvisibleWatermarkResult(isWatermarkDetected=" + this.isWatermarkDetected + ")";
    }

    public VexFwkInvisibleWatermarkResult(boolean z9) {
        this.isWatermarkDetected = z9;
    }

    public /* synthetic */ VexFwkInvisibleWatermarkResult(boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z9);
    }
}
