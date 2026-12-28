package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefineModes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013JJ\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0006J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "Landroid/os/Parcelable;", "taskList", "", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "targetResolution", "", "isMoireOnlyCropRegion", "", "ratioCorrectionAfterDewarper", "textStraightenAfterDewarper", "<init>", "(Ljava/util/List;IZLjava/lang/Boolean;Ljava/lang/Boolean;)V", "getTaskList", "()Ljava/util/List;", "getTargetResolution", "()I", "()Z", "getRatioCorrectionAfterDewarper", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTextStraightenAfterDewarper", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;IZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkDocumentRefinerParams implements Parcelable {
    private final boolean isMoireOnlyCropRegion;
    private final Boolean ratioCorrectionAfterDewarper;
    private final int targetResolution;
    private final List<VexFwkDocRefineModes.Companion.TaskType> taskList;
    private final Boolean textStraightenAfterDewarper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkDocumentRefinerParams> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkDocumentRefinerParams> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(8));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkDocumentRefinerParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDocumentRefinerParams createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(VexFwkDocRefineModes.Companion.TaskType.valueOf(parcel.readString()));
            }
            int i13 = parcel.readInt();
            boolean z9 = true;
            if (parcel.readInt() == 0) {
                z9 = false;
            }
            return new VexFwkDocumentRefinerParams(arrayList, i13, z9, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0 ? z9 : false), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDocumentRefinerParams[] newArray(int i11) {
            return new VexFwkDocumentRefinerParams[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VexFwkDocumentRefinerParams(List<? extends VexFwkDocRefineModes.Companion.TaskType> taskList, int i11, boolean z9, Boolean bool, Boolean bool2) {
        AbstractC6405j.m14278f(taskList, "taskList");
        this.taskList = taskList;
        this.targetResolution = i11;
        this.isMoireOnlyCropRegion = z9;
        this.ratioCorrectionAfterDewarper = bool;
        this.textStraightenAfterDewarper = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VexFwkDocumentRefinerParams copy$default(VexFwkDocumentRefinerParams vexFwkDocumentRefinerParams, List list, int i11, boolean z9, Boolean bool, Boolean bool2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = vexFwkDocumentRefinerParams.taskList;
        }
        if ((i12 & 2) != 0) {
            i11 = vexFwkDocumentRefinerParams.targetResolution;
        }
        if ((i12 & 4) != 0) {
            z9 = vexFwkDocumentRefinerParams.isMoireOnlyCropRegion;
        }
        if ((i12 & 8) != 0) {
            bool = vexFwkDocumentRefinerParams.ratioCorrectionAfterDewarper;
        }
        if ((i12 & 16) != 0) {
            bool2 = vexFwkDocumentRefinerParams.textStraightenAfterDewarper;
        }
        Boolean bool3 = bool2;
        boolean z11 = z9;
        return vexFwkDocumentRefinerParams.copy(list, i11, z11, bool, bool3);
    }

    public final List<VexFwkDocRefineModes.Companion.TaskType> component1() {
        return this.taskList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTargetResolution() {
        return this.targetResolution;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMoireOnlyCropRegion() {
        return this.isMoireOnlyCropRegion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getRatioCorrectionAfterDewarper() {
        return this.ratioCorrectionAfterDewarper;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getTextStraightenAfterDewarper() {
        return this.textStraightenAfterDewarper;
    }

    public final VexFwkDocumentRefinerParams copy(List<? extends VexFwkDocRefineModes.Companion.TaskType> taskList, int targetResolution, boolean isMoireOnlyCropRegion, Boolean ratioCorrectionAfterDewarper, Boolean textStraightenAfterDewarper) {
        AbstractC6405j.m14278f(taskList, "taskList");
        return new VexFwkDocumentRefinerParams(taskList, targetResolution, isMoireOnlyCropRegion, ratioCorrectionAfterDewarper, textStraightenAfterDewarper);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkDocumentRefinerParams)) {
            return false;
        }
        VexFwkDocumentRefinerParams vexFwkDocumentRefinerParams = (VexFwkDocumentRefinerParams) other;
        return AbstractC6405j.m14274b(this.taskList, vexFwkDocumentRefinerParams.taskList) && this.targetResolution == vexFwkDocumentRefinerParams.targetResolution && this.isMoireOnlyCropRegion == vexFwkDocumentRefinerParams.isMoireOnlyCropRegion && AbstractC6405j.m14274b(this.ratioCorrectionAfterDewarper, vexFwkDocumentRefinerParams.ratioCorrectionAfterDewarper) && AbstractC6405j.m14274b(this.textStraightenAfterDewarper, vexFwkDocumentRefinerParams.textStraightenAfterDewarper);
    }

    public final Boolean getRatioCorrectionAfterDewarper() {
        return this.ratioCorrectionAfterDewarper;
    }

    public final int getTargetResolution() {
        return this.targetResolution;
    }

    public final List<VexFwkDocRefineModes.Companion.TaskType> getTaskList() {
        return this.taskList;
    }

    public final Boolean getTextStraightenAfterDewarper() {
        return this.textStraightenAfterDewarper;
    }

    public int hashCode() {
        int iM151c = AbstractC0073a.m151c(AbstractC2834b.m8485b(this.targetResolution, this.taskList.hashCode() * 31, 31), 31, this.isMoireOnlyCropRegion);
        Boolean bool = this.ratioCorrectionAfterDewarper;
        int iHashCode = (iM151c + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.textStraightenAfterDewarper;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final boolean isMoireOnlyCropRegion() {
        return this.isMoireOnlyCropRegion;
    }

    public String toString() {
        return "VexFwkDocumentRefinerParams(taskList=" + this.taskList + ", targetResolution=" + this.targetResolution + ", isMoireOnlyCropRegion=" + this.isMoireOnlyCropRegion + ", ratioCorrectionAfterDewarper=" + this.ratioCorrectionAfterDewarper + ", textStraightenAfterDewarper=" + this.textStraightenAfterDewarper + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.taskList);
        while (itM17558s.hasNext()) {
            dest.writeString(((VexFwkDocRefineModes.Companion.TaskType) itM17558s.next()).name());
        }
        dest.writeInt(this.targetResolution);
        dest.writeInt(this.isMoireOnlyCropRegion ? 1 : 0);
        Boolean bool = this.ratioCorrectionAfterDewarper;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.textStraightenAfterDewarper;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public /* synthetic */ VexFwkDocumentRefinerParams(List list, int i11, boolean z9, Boolean bool, Boolean bool2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? true : z9, (i12 & 8) != 0 ? null : bool, (i12 & 16) != 0 ? null : bool2);
    }
}
