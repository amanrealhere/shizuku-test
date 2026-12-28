package com.samsung.android.app.sdk.deepsky.contract.suggestion.view;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControlViewHost;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0001DB\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0014\u0010\u0018J\u0018\u0010,\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0003H\u0017J\b\u0010/\u001a\u00020\u0003H\u0016J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J¦\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020\u000f2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020\u0003HÖ\u0001J\t\u0010C\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b#\u0010!R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b$\u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b%\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001e¨\u0006E"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewResponse;", "Landroid/os/Parcelable;", "revision", "", "surfacePackage", "Landroid/view/SurfaceControlViewHost$SurfacePackage;", "itemId", "", "dataId", "viewId", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "actionId", "cause", "isValid", "", "errorMessage", "extras", "Landroid/os/Bundle;", "actionUrl", "<init>", "(ILandroid/view/SurfaceControlViewHost$SurfacePackage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRevision", "()I", "getSurfacePackage", "()Landroid/view/SurfaceControlViewHost$SurfacePackage;", "getItemId", "()Ljava/lang/String;", "getDataId", "getViewId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWidth", "getHeight", "getActionId", "getCause", "()Z", "getErrorMessage", "getExtras", "()Landroid/os/Bundle;", "getActionUrl", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(ILandroid/view/SurfaceControlViewHost$SurfacePackage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewResponse;", "equals", "other", "", "hashCode", "toString", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SuggestionViewResponse implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer actionId;
    private final String actionUrl;
    private final String cause;
    private final String dataId;
    private final String errorMessage;
    private final Bundle extras;
    private final Integer height;
    private final boolean isValid;
    private final String itemId;
    private final int revision;
    private final SurfaceControlViewHost.SurfacePackage surfacePackage;
    private final Integer viewId;
    private final Integer width;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.view.SuggestionViewResponse$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewResponse$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewResponse;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewResponse;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SuggestionViewResponse> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionViewResponse createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SuggestionViewResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionViewResponse[] newArray(int size) {
            return new SuggestionViewResponse[size];
        }
    }

    public SuggestionViewResponse() {
        this(0, null, null, null, null, null, null, null, null, false, null, null, null, 8191, null);
    }

    public static /* synthetic */ SuggestionViewResponse copy$default(SuggestionViewResponse suggestionViewResponse, int i11, SurfaceControlViewHost.SurfacePackage surfacePackage, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, boolean z9, String str4, Bundle bundle, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = suggestionViewResponse.revision;
        }
        return suggestionViewResponse.copy(i11, (i12 & 2) != 0 ? suggestionViewResponse.surfacePackage : surfacePackage, (i12 & 4) != 0 ? suggestionViewResponse.itemId : str, (i12 & 8) != 0 ? suggestionViewResponse.dataId : str2, (i12 & 16) != 0 ? suggestionViewResponse.viewId : num, (i12 & 32) != 0 ? suggestionViewResponse.width : num2, (i12 & 64) != 0 ? suggestionViewResponse.height : num3, (i12 & 128) != 0 ? suggestionViewResponse.actionId : num4, (i12 & 256) != 0 ? suggestionViewResponse.cause : str3, (i12 & 512) != 0 ? suggestionViewResponse.isValid : z9, (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? suggestionViewResponse.errorMessage : str4, (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? suggestionViewResponse.extras : bundle, (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? suggestionViewResponse.actionUrl : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Bundle getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        return this.surfacePackage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDataId() {
        return this.dataId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getActionId() {
        return this.actionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCause() {
        return this.cause;
    }

    public final SuggestionViewResponse copy(int revision, SurfaceControlViewHost.SurfacePackage surfacePackage, String itemId, String dataId, Integer viewId, Integer width, Integer height, Integer actionId, String cause, boolean isValid, String errorMessage, Bundle extras, String actionUrl) {
        return new SuggestionViewResponse(revision, surfacePackage, itemId, dataId, viewId, width, height, actionId, cause, isValid, errorMessage, extras, actionUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionViewResponse)) {
            return false;
        }
        SuggestionViewResponse suggestionViewResponse = (SuggestionViewResponse) other;
        return this.revision == suggestionViewResponse.revision && AbstractC6405j.m14274b(this.surfacePackage, suggestionViewResponse.surfacePackage) && AbstractC6405j.m14274b(this.itemId, suggestionViewResponse.itemId) && AbstractC6405j.m14274b(this.dataId, suggestionViewResponse.dataId) && AbstractC6405j.m14274b(this.viewId, suggestionViewResponse.viewId) && AbstractC6405j.m14274b(this.width, suggestionViewResponse.width) && AbstractC6405j.m14274b(this.height, suggestionViewResponse.height) && AbstractC6405j.m14274b(this.actionId, suggestionViewResponse.actionId) && AbstractC6405j.m14274b(this.cause, suggestionViewResponse.cause) && this.isValid == suggestionViewResponse.isValid && AbstractC6405j.m14274b(this.errorMessage, suggestionViewResponse.errorMessage) && AbstractC6405j.m14274b(this.extras, suggestionViewResponse.extras) && AbstractC6405j.m14274b(this.actionUrl, suggestionViewResponse.actionUrl);
    }

    public final Integer getActionId() {
        return this.actionId;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final String getCause() {
        return this.cause;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        return this.surfacePackage;
    }

    public final Integer getViewId() {
        return this.viewId;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.revision) * 31;
        SurfaceControlViewHost.SurfacePackage surfacePackage = this.surfacePackage;
        int iHashCode2 = (iHashCode + (surfacePackage == null ? 0 : surfacePackage.hashCode())) * 31;
        String str = this.itemId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dataId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.viewId;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.height;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.actionId;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.cause;
        int iM151c = AbstractC0073a.m151c((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isValid);
        String str4 = this.errorMessage;
        int iHashCode9 = (iM151c + (str4 == null ? 0 : str4.hashCode())) * 31;
        Bundle bundle = this.extras;
        int iHashCode10 = (iHashCode9 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        String str5 = this.actionUrl;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        int i11 = this.revision;
        SurfaceControlViewHost.SurfacePackage surfacePackage = this.surfacePackage;
        String str = this.itemId;
        String str2 = this.dataId;
        Integer num = this.viewId;
        Integer num2 = this.width;
        Integer num3 = this.height;
        Integer num4 = this.actionId;
        String str3 = this.cause;
        boolean z9 = this.isValid;
        String str4 = this.errorMessage;
        Bundle bundle = this.extras;
        String str5 = this.actionUrl;
        StringBuilder sb2 = new StringBuilder("SuggestionViewResponse(revision=");
        sb2.append(i11);
        sb2.append(", surfacePackage=");
        sb2.append(surfacePackage);
        sb2.append(", itemId=");
        AbstractC0073a.m146B(sb2, str, ", dataId=", str2, ", viewId=");
        sb2.append(num);
        sb2.append(", width=");
        sb2.append(num2);
        sb2.append(", height=");
        sb2.append(num3);
        sb2.append(", actionId=");
        sb2.append(num4);
        sb2.append(", cause=");
        sb2.append(str3);
        sb2.append(", isValid=");
        sb2.append(z9);
        sb2.append(", errorMessage=");
        sb2.append(str4);
        sb2.append(", extras=");
        sb2.append(bundle);
        sb2.append(", actionUrl=");
        return AbstractC0073a.m167s(sb2, str5, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeInt(this.revision);
        parcel.writeParcelable(this.surfacePackage, flags);
        parcel.writeString(this.itemId);
        parcel.writeString(this.dataId);
        parcel.writeValue(this.viewId);
        parcel.writeValue(this.width);
        parcel.writeValue(this.height);
        parcel.writeValue(this.actionId);
        parcel.writeString(this.cause);
        parcel.writeByte(this.isValid ? (byte) 1 : (byte) 0);
        parcel.writeString(this.errorMessage);
        parcel.writeBundle(this.extras);
        parcel.writeString(this.actionUrl);
    }

    public SuggestionViewResponse(int i11, SurfaceControlViewHost.SurfacePackage surfacePackage, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, boolean z9, String str4, Bundle bundle, String str5) {
        this.revision = i11;
        this.surfacePackage = surfacePackage;
        this.itemId = str;
        this.dataId = str2;
        this.viewId = num;
        this.width = num2;
        this.height = num3;
        this.actionId = num4;
        this.cause = str3;
        this.isValid = z9;
        this.errorMessage = str4;
        this.extras = bundle;
        this.actionUrl = str5;
    }

    public /* synthetic */ SuggestionViewResponse(int i11, SurfaceControlViewHost.SurfacePackage surfacePackage, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, boolean z9, String str4, Bundle bundle, String str5, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 3 : i11, (i12 & 2) != 0 ? null : surfacePackage, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : num2, (i12 & 64) != 0 ? null : num3, (i12 & 128) != 0 ? null : num4, (i12 & 256) != 0 ? null : str3, (i12 & 512) != 0 ? true : z9, (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? null : str4, (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? null : bundle, (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? null : str5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestionViewResponse(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        int i11 = parcel.readInt();
        SurfaceControlViewHost.SurfacePackage surfacePackage = (SurfaceControlViewHost.SurfacePackage) parcel.readParcelable(SurfaceControlViewHost.SurfacePackage.class.getClassLoader());
        String string = parcel.readString();
        String string2 = parcel.readString();
        Class cls = Integer.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Integer num = value instanceof Integer ? (Integer) value : null;
        Object value2 = parcel.readValue(cls.getClassLoader());
        Integer num2 = value2 instanceof Integer ? (Integer) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Integer num3 = value3 instanceof Integer ? (Integer) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        this(i11, surfacePackage, string, string2, num, num2, num3, value4 instanceof Integer ? (Integer) value4 : null, parcel.readString(), parcel.readByte() != 0, parcel.readString(), parcel.readBundle(Bundle.class.getClassLoader()), parcel.readString());
    }
}
