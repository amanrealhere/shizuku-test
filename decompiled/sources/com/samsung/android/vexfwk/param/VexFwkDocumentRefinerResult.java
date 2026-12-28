package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefineModes;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u0003J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0012¨\u0006("}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult;", "Landroid/os/Parcelable;", "taskOrder", "", "taskType", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "isSuccess", "", "isCanceled", "isFingerExist", "isDogEarExist", "isMoireExist", "<init>", "(ILcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;ZZZZZ)V", "getTaskOrder", "()I", "getTaskType", "()Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkDocumentRefinerResult implements Parcelable {
    private final boolean isCanceled;
    private final boolean isDogEarExist;
    private final boolean isFingerExist;
    private final boolean isMoireExist;
    private final boolean isSuccess;
    private final int taskOrder;
    private final VexFwkDocRefineModes.Companion.TaskType taskType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkDocumentRefinerResult> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkDocumentRefinerResult> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(9));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkDocumentRefinerResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDocumentRefinerResult createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            VexFwkDocRefineModes.Companion.TaskType taskTypeValueOf = parcel.readInt() == 0 ? null : VexFwkDocRefineModes.Companion.TaskType.valueOf(parcel.readString());
            boolean z9 = false;
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z9 = true;
            }
            if (parcel.readInt() == 0) {
                z11 = z9;
            }
            if (parcel.readInt() == 0) {
                z11 = z9;
            }
            if (parcel.readInt() == 0) {
                z11 = z9;
            }
            return new VexFwkDocumentRefinerResult(i11, taskTypeValueOf, z9, z11, z11, z11, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDocumentRefinerResult[] newArray(int i11) {
            return new VexFwkDocumentRefinerResult[i11];
        }
    }

    public VexFwkDocumentRefinerResult(int i11, VexFwkDocRefineModes.Companion.TaskType taskType, boolean z9, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.taskOrder = i11;
        this.taskType = taskType;
        this.isSuccess = z9;
        this.isCanceled = z11;
        this.isFingerExist = z12;
        this.isDogEarExist = z13;
        this.isMoireExist = z14;
    }

    public static /* synthetic */ VexFwkDocumentRefinerResult copy$default(VexFwkDocumentRefinerResult vexFwkDocumentRefinerResult, int i11, VexFwkDocRefineModes.Companion.TaskType taskType, boolean z9, boolean z11, boolean z12, boolean z13, boolean z14, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = vexFwkDocumentRefinerResult.taskOrder;
        }
        if ((i12 & 2) != 0) {
            taskType = vexFwkDocumentRefinerResult.taskType;
        }
        if ((i12 & 4) != 0) {
            z9 = vexFwkDocumentRefinerResult.isSuccess;
        }
        if ((i12 & 8) != 0) {
            z11 = vexFwkDocumentRefinerResult.isCanceled;
        }
        if ((i12 & 16) != 0) {
            z12 = vexFwkDocumentRefinerResult.isFingerExist;
        }
        if ((i12 & 32) != 0) {
            z13 = vexFwkDocumentRefinerResult.isDogEarExist;
        }
        if ((i12 & 64) != 0) {
            z14 = vexFwkDocumentRefinerResult.isMoireExist;
        }
        boolean z15 = z13;
        boolean z16 = z14;
        boolean z17 = z12;
        boolean z18 = z9;
        return vexFwkDocumentRefinerResult.copy(i11, taskType, z18, z11, z17, z15, z16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTaskOrder() {
        return this.taskOrder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VexFwkDocRefineModes.Companion.TaskType getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCanceled() {
        return this.isCanceled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsFingerExist() {
        return this.isFingerExist;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsDogEarExist() {
        return this.isDogEarExist;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMoireExist() {
        return this.isMoireExist;
    }

    public final VexFwkDocumentRefinerResult copy(int taskOrder, VexFwkDocRefineModes.Companion.TaskType taskType, boolean isSuccess, boolean isCanceled, boolean isFingerExist, boolean isDogEarExist, boolean isMoireExist) {
        return new VexFwkDocumentRefinerResult(taskOrder, taskType, isSuccess, isCanceled, isFingerExist, isDogEarExist, isMoireExist);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkDocumentRefinerResult)) {
            return false;
        }
        VexFwkDocumentRefinerResult vexFwkDocumentRefinerResult = (VexFwkDocumentRefinerResult) other;
        return this.taskOrder == vexFwkDocumentRefinerResult.taskOrder && this.taskType == vexFwkDocumentRefinerResult.taskType && this.isSuccess == vexFwkDocumentRefinerResult.isSuccess && this.isCanceled == vexFwkDocumentRefinerResult.isCanceled && this.isFingerExist == vexFwkDocumentRefinerResult.isFingerExist && this.isDogEarExist == vexFwkDocumentRefinerResult.isDogEarExist && this.isMoireExist == vexFwkDocumentRefinerResult.isMoireExist;
    }

    public final int getTaskOrder() {
        return this.taskOrder;
    }

    public final VexFwkDocRefineModes.Companion.TaskType getTaskType() {
        return this.taskType;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.taskOrder) * 31;
        VexFwkDocRefineModes.Companion.TaskType taskType = this.taskType;
        return Boolean.hashCode(this.isMoireExist) + AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c((iHashCode + (taskType == null ? 0 : taskType.hashCode())) * 31, 31, this.isSuccess), 31, this.isCanceled), 31, this.isFingerExist), 31, this.isDogEarExist);
    }

    public final boolean isCanceled() {
        return this.isCanceled;
    }

    public final boolean isDogEarExist() {
        return this.isDogEarExist;
    }

    public final boolean isFingerExist() {
        return this.isFingerExist;
    }

    public final boolean isMoireExist() {
        return this.isMoireExist;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "VexFwkDocumentRefinerResult(taskOrder=" + this.taskOrder + ", taskType=" + this.taskType + ", isSuccess=" + this.isSuccess + ", isCanceled=" + this.isCanceled + ", isFingerExist=" + this.isFingerExist + ", isDogEarExist=" + this.isDogEarExist + ", isMoireExist=" + this.isMoireExist + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeInt(this.taskOrder);
        VexFwkDocRefineModes.Companion.TaskType taskType = this.taskType;
        if (taskType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(taskType.name());
        }
        dest.writeInt(this.isSuccess ? 1 : 0);
        dest.writeInt(this.isCanceled ? 1 : 0);
        dest.writeInt(this.isFingerExist ? 1 : 0);
        dest.writeInt(this.isDogEarExist ? 1 : 0);
        dest.writeInt(this.isMoireExist ? 1 : 0);
    }

    public /* synthetic */ VexFwkDocumentRefinerResult(int i11, VexFwkDocRefineModes.Companion.TaskType taskType, boolean z9, boolean z11, boolean z12, boolean z13, boolean z14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11, taskType, (i12 & 4) != 0 ? false : z9, (i12 & 8) != 0 ? false : z11, (i12 & 16) != 0 ? false : z12, (i12 & 32) != 0 ? false : z13, (i12 & 64) != 0 ? false : z14);
    }
}
