package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0011J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScanResult;", "Landroid/os/Parcelable;", "rawData", "", "qrPositionArray", "", "<init>", "(Ljava/lang/String;[I)V", "getRawData", "()Ljava/lang/String;", "getQrPositionArray", "()[I", "equals", "", "other", "", "hashCode", "", "component1", "component2", "copy", "describeContents", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkBarcodeScanResult implements Parcelable {
    public static final Parcelable.Creator<VexFwkBarcodeScanResult> CREATOR = new Creator();
    private final int[] qrPositionArray;
    private final String rawData;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkBarcodeScanResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBarcodeScanResult createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkBarcodeScanResult(parcel.readString(), parcel.createIntArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBarcodeScanResult[] newArray(int i11) {
            return new VexFwkBarcodeScanResult[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VexFwkBarcodeScanResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VexFwkBarcodeScanResult copy$default(VexFwkBarcodeScanResult vexFwkBarcodeScanResult, String str, int[] iArr, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vexFwkBarcodeScanResult.rawData;
        }
        if ((i11 & 2) != 0) {
            iArr = vexFwkBarcodeScanResult.qrPositionArray;
        }
        return vexFwkBarcodeScanResult.copy(str, iArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawData() {
        return this.rawData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int[] getQrPositionArray() {
        return this.qrPositionArray;
    }

    public final VexFwkBarcodeScanResult copy(String rawData, int[] qrPositionArray) {
        AbstractC6405j.m14278f(rawData, "rawData");
        AbstractC6405j.m14278f(qrPositionArray, "qrPositionArray");
        return new VexFwkBarcodeScanResult(rawData, qrPositionArray);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!VexFwkBarcodeScanResult.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.samsung.android.vexfwk.param.VexFwkBarcodeScanResult");
        VexFwkBarcodeScanResult vexFwkBarcodeScanResult = (VexFwkBarcodeScanResult) other;
        if (AbstractC6405j.m14274b(this.rawData, vexFwkBarcodeScanResult.rawData)) {
            return Arrays.equals(this.qrPositionArray, vexFwkBarcodeScanResult.qrPositionArray);
        }
        return false;
    }

    public final int[] getQrPositionArray() {
        return this.qrPositionArray;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public int hashCode() {
        return Arrays.hashCode(this.qrPositionArray) + (this.rawData.hashCode() * 31);
    }

    public String toString() {
        return AbstractC2834b.m8494k("VexFwkBarcodeScanResult(rawData=", this.rawData, ", qrPositionArray=", Arrays.toString(this.qrPositionArray), ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.rawData);
        dest.writeIntArray(this.qrPositionArray);
    }

    public VexFwkBarcodeScanResult(String rawData, int[] qrPositionArray) {
        AbstractC6405j.m14278f(rawData, "rawData");
        AbstractC6405j.m14278f(qrPositionArray, "qrPositionArray");
        this.rawData = rawData;
        this.qrPositionArray = qrPositionArray;
    }

    public /* synthetic */ VexFwkBarcodeScanResult(String str, int[] iArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? new int[0] : iArr);
    }
}
