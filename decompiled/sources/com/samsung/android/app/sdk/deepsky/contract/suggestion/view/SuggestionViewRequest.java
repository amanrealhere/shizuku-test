package com.samsung.android.app.sdk.deepsky.contract.suggestion.view;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0015J\u0018\u0010'\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0003H\u0016J\b\u0010*\u001a\u00020\u0003H\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u0080\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%¨\u0006="}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewRequest;", "Landroid/os/Parcelable;", "revision", "", "surfaceHash", "", "suggestionItemId", "surfaceViewInfo", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "viewSpec", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "maxSuggestionCount", "extras", "Landroid/os/Bundle;", "includedDataIdList", "", "excludedDataIdList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;Ljava/lang/Integer;Landroid/os/Bundle;Ljava/util/List;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRevision", "()I", "getSurfaceHash", "()Ljava/lang/String;", "getSuggestionItemId", "getSurfaceViewInfo", "()Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "getViewSpec", "()Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "getMaxSuggestionCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExtras", "()Landroid/os/Bundle;", "getIncludedDataIdList", "()Ljava/util/List;", "getExcludedDataIdList", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;Ljava/lang/Integer;Landroid/os/Bundle;Ljava/util/List;Ljava/util/List;)Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewRequest;", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SuggestionViewRequest implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Integer> excludedDataIdList;
    private final Bundle extras;
    private final List<Integer> includedDataIdList;
    private final Integer maxSuggestionCount;
    private final int revision;
    private final String suggestionItemId;
    private final String surfaceHash;
    private final SurfaceViewInfo surfaceViewInfo;
    private final SuggestionViewSpec viewSpec;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.view.SuggestionViewRequest$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0006\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000fH\u0082\b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewRequest$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewRequest;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewRequest;", "toListOrNull", "T", "Ljava/io/Serializable;", "(Ljava/io/Serializable;)Ljava/lang/Object;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SuggestionViewRequest> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ <T> T toListOrNull(Serializable serializable) {
            AbstractC6405j.m14281i();
            throw null;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionViewRequest createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SuggestionViewRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionViewRequest[] newArray(int size) {
            return new SuggestionViewRequest[size];
        }
    }

    public SuggestionViewRequest(int i11, String surfaceHash, String suggestionItemId, SurfaceViewInfo surfaceViewInfo, SuggestionViewSpec suggestionViewSpec, Integer num, Bundle bundle, List<Integer> list, List<Integer> list2) {
        AbstractC6405j.m14278f(surfaceHash, "surfaceHash");
        AbstractC6405j.m14278f(suggestionItemId, "suggestionItemId");
        this.revision = i11;
        this.surfaceHash = surfaceHash;
        this.suggestionItemId = suggestionItemId;
        this.surfaceViewInfo = surfaceViewInfo;
        this.viewSpec = suggestionViewSpec;
        this.maxSuggestionCount = num;
        this.extras = bundle;
        this.includedDataIdList = list;
        this.excludedDataIdList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestionViewRequest copy$default(SuggestionViewRequest suggestionViewRequest, int i11, String str, String str2, SurfaceViewInfo surfaceViewInfo, SuggestionViewSpec suggestionViewSpec, Integer num, Bundle bundle, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = suggestionViewRequest.revision;
        }
        if ((i12 & 2) != 0) {
            str = suggestionViewRequest.surfaceHash;
        }
        if ((i12 & 4) != 0) {
            str2 = suggestionViewRequest.suggestionItemId;
        }
        if ((i12 & 8) != 0) {
            surfaceViewInfo = suggestionViewRequest.surfaceViewInfo;
        }
        if ((i12 & 16) != 0) {
            suggestionViewSpec = suggestionViewRequest.viewSpec;
        }
        if ((i12 & 32) != 0) {
            num = suggestionViewRequest.maxSuggestionCount;
        }
        if ((i12 & 64) != 0) {
            bundle = suggestionViewRequest.extras;
        }
        if ((i12 & 128) != 0) {
            list = suggestionViewRequest.includedDataIdList;
        }
        if ((i12 & 256) != 0) {
            list2 = suggestionViewRequest.excludedDataIdList;
        }
        List list3 = list;
        List list4 = list2;
        Integer num2 = num;
        Bundle bundle2 = bundle;
        SuggestionViewSpec suggestionViewSpec2 = suggestionViewSpec;
        String str3 = str2;
        return suggestionViewRequest.copy(i11, str, str3, surfaceViewInfo, suggestionViewSpec2, num2, bundle2, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSurfaceHash() {
        return this.surfaceHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuggestionItemId() {
        return this.suggestionItemId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SurfaceViewInfo getSurfaceViewInfo() {
        return this.surfaceViewInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SuggestionViewSpec getViewSpec() {
        return this.viewSpec;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMaxSuggestionCount() {
        return this.maxSuggestionCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Bundle getExtras() {
        return this.extras;
    }

    public final List<Integer> component8() {
        return this.includedDataIdList;
    }

    public final List<Integer> component9() {
        return this.excludedDataIdList;
    }

    public final SuggestionViewRequest copy(int revision, String surfaceHash, String suggestionItemId, SurfaceViewInfo surfaceViewInfo, SuggestionViewSpec viewSpec, Integer maxSuggestionCount, Bundle extras, List<Integer> includedDataIdList, List<Integer> excludedDataIdList) {
        AbstractC6405j.m14278f(surfaceHash, "surfaceHash");
        AbstractC6405j.m14278f(suggestionItemId, "suggestionItemId");
        return new SuggestionViewRequest(revision, surfaceHash, suggestionItemId, surfaceViewInfo, viewSpec, maxSuggestionCount, extras, includedDataIdList, excludedDataIdList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionViewRequest)) {
            return false;
        }
        SuggestionViewRequest suggestionViewRequest = (SuggestionViewRequest) other;
        return this.revision == suggestionViewRequest.revision && AbstractC6405j.m14274b(this.surfaceHash, suggestionViewRequest.surfaceHash) && AbstractC6405j.m14274b(this.suggestionItemId, suggestionViewRequest.suggestionItemId) && AbstractC6405j.m14274b(this.surfaceViewInfo, suggestionViewRequest.surfaceViewInfo) && AbstractC6405j.m14274b(this.viewSpec, suggestionViewRequest.viewSpec) && AbstractC6405j.m14274b(this.maxSuggestionCount, suggestionViewRequest.maxSuggestionCount) && AbstractC6405j.m14274b(this.extras, suggestionViewRequest.extras) && AbstractC6405j.m14274b(this.includedDataIdList, suggestionViewRequest.includedDataIdList) && AbstractC6405j.m14274b(this.excludedDataIdList, suggestionViewRequest.excludedDataIdList);
    }

    public final List<Integer> getExcludedDataIdList() {
        return this.excludedDataIdList;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final List<Integer> getIncludedDataIdList() {
        return this.includedDataIdList;
    }

    public final Integer getMaxSuggestionCount() {
        return this.maxSuggestionCount;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final String getSuggestionItemId() {
        return this.suggestionItemId;
    }

    public final String getSurfaceHash() {
        return this.surfaceHash;
    }

    public final SurfaceViewInfo getSurfaceViewInfo() {
        return this.surfaceViewInfo;
    }

    public final SuggestionViewSpec getViewSpec() {
        return this.viewSpec;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(Integer.hashCode(this.revision) * 31, 31, this.surfaceHash), 31, this.suggestionItemId);
        SurfaceViewInfo surfaceViewInfo = this.surfaceViewInfo;
        int iHashCode = (iM14159c + (surfaceViewInfo == null ? 0 : surfaceViewInfo.hashCode())) * 31;
        SuggestionViewSpec suggestionViewSpec = this.viewSpec;
        int iHashCode2 = (iHashCode + (suggestionViewSpec == null ? 0 : suggestionViewSpec.hashCode())) * 31;
        Integer num = this.maxSuggestionCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Bundle bundle = this.extras;
        int iHashCode4 = (iHashCode3 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        List<Integer> list = this.includedDataIdList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.excludedDataIdList;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        int i11 = this.revision;
        String str = this.surfaceHash;
        String str2 = this.suggestionItemId;
        SurfaceViewInfo surfaceViewInfo = this.surfaceViewInfo;
        SuggestionViewSpec suggestionViewSpec = this.viewSpec;
        Integer num = this.maxSuggestionCount;
        Bundle bundle = this.extras;
        List<Integer> list = this.includedDataIdList;
        List<Integer> list2 = this.excludedDataIdList;
        StringBuilder sbM8499p = AbstractC2834b.m8499p("SuggestionViewRequest(revision=", i11, ", surfaceHash=", str, ", suggestionItemId=");
        sbM8499p.append(str2);
        sbM8499p.append(", surfaceViewInfo=");
        sbM8499p.append(surfaceViewInfo);
        sbM8499p.append(", viewSpec=");
        sbM8499p.append(suggestionViewSpec);
        sbM8499p.append(", maxSuggestionCount=");
        sbM8499p.append(num);
        sbM8499p.append(", extras=");
        sbM8499p.append(bundle);
        sbM8499p.append(", includedDataIdList=");
        sbM8499p.append(list);
        sbM8499p.append(", excludedDataIdList=");
        sbM8499p.append(list2);
        sbM8499p.append(")");
        return sbM8499p.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeInt(this.revision);
        parcel.writeString(this.surfaceHash);
        parcel.writeString(this.suggestionItemId);
        parcel.writeParcelable(this.surfaceViewInfo, flags);
        parcel.writeParcelable(this.viewSpec, flags);
        parcel.writeValue(this.maxSuggestionCount);
        parcel.writeBundle(this.extras);
        parcel.writeSerializable(this.includedDataIdList != null ? new ArrayList(this.includedDataIdList) : null);
        parcel.writeSerializable(this.excludedDataIdList != null ? new ArrayList(this.excludedDataIdList) : null);
    }

    public /* synthetic */ SuggestionViewRequest(int i11, String str, String str2, SurfaceViewInfo surfaceViewInfo, SuggestionViewSpec suggestionViewSpec, Integer num, Bundle bundle, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 2 : i11, str, str2, (i12 & 8) != 0 ? null : surfaceViewInfo, (i12 & 16) != 0 ? null : suggestionViewSpec, (i12 & 32) != 0 ? null : num, (i12 & 64) != 0 ? null : bundle, (i12 & 128) != 0 ? null : list, (i12 & 256) != 0 ? null : list2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestionViewRequest(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        int i11 = parcel.readInt();
        String string = parcel.readString();
        if (string != null) {
            String string2 = parcel.readString();
            if (string2 != null) {
                SurfaceViewInfo surfaceViewInfo = (SurfaceViewInfo) parcel.readParcelable(SurfaceViewInfo.class.getClassLoader());
                SuggestionViewSpec suggestionViewSpec = (SuggestionViewSpec) parcel.readParcelable(SuggestionViewSpec.class.getClassLoader());
                Object value = parcel.readValue(Integer.TYPE.getClassLoader());
                Integer num = value instanceof Integer ? (Integer) value : null;
                Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
                Serializable serializable = parcel.readSerializable();
                List list = serializable != null ? (List) serializable : null;
                Serializable serializable2 = parcel.readSerializable();
                this(i11, string, string2, surfaceViewInfo, suggestionViewSpec, num, bundle, list, serializable2 != null ? (List) serializable2 : null);
                return;
            }
            throw new IllegalStateException("suggestionItemId is null");
        }
        throw new IllegalStateException("surfaceHash is null");
    }
}
