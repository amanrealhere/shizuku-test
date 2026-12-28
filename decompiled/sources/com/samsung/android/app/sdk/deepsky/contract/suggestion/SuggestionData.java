package com.samsung.android.app.sdk.deepsky.contract.suggestion;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CBk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0010\u0010\u0014J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\t\u00103\u001a\u00020\u0003HÂ\u0003J\t\u00104\u001a\u00020\u0003HÂ\u0003J\t\u00105\u001a\u00020\u0003HÂ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÂ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\fHÂ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010;\u001a\u00020\u000fHÂ\u0003Jm\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u000201HÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0013\u0010!\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010\u0017R\u0011\u0010)\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010\u0017¨\u0006D"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionData;", "Landroid/os/Parcelable;", "idParam", "", "titleParam", "descriptionParam", "iconParam", "Landroid/net/Uri;", "backgroundParam", "extrasParam", "Landroid/os/Bundle;", "structuredDataParam", "Lorg/json/JSONObject;", "urlParam", "creationTimeParam", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Landroid/os/Bundle;Lorg/json/JSONObject;Ljava/lang/String;J)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "id", "getId", "()Ljava/lang/String;", "title", DynamicActionBarProvider.METHOD_GET_DATA, "description", "getDescription", "icon", "getIcon", "()Landroid/net/Uri;", ActionHandler.ACTION_BACKGROUND, "getBackground", "extras", "getExtras", "()Landroid/os/Bundle;", "structuredData", "getStructuredData", "()Lorg/json/JSONObject;", "url", "getUrl", "creationTime", "getCreationTime", "()J", "suggestionFrom", "getSuggestionFrom", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SuggestionData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Uri backgroundParam;
    private final long creationTimeParam;
    private final String descriptionParam;
    private final Bundle extrasParam;
    private final Uri iconParam;
    private final String idParam;
    private final JSONObject structuredDataParam;
    private final String titleParam;
    private final String urlParam;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.SuggestionData$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionData;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SuggestionData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionData createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SuggestionData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionData[] newArray(int size) {
            return new SuggestionData[size];
        }
    }

    public SuggestionData() {
        this(null, null, null, null, null, null, null, null, 0L, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getIdParam() {
        return this.idParam;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getTitleParam() {
        return this.titleParam;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getDescriptionParam() {
        return this.descriptionParam;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Uri getIconParam() {
        return this.iconParam;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final Uri getBackgroundParam() {
        return this.backgroundParam;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final Bundle getExtrasParam() {
        return this.extrasParam;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final JSONObject getStructuredDataParam() {
        return this.structuredDataParam;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getUrlParam() {
        return this.urlParam;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final long getCreationTimeParam() {
        return this.creationTimeParam;
    }

    public static /* synthetic */ SuggestionData copy$default(SuggestionData suggestionData, String str, String str2, String str3, Uri uri, Uri uri2, Bundle bundle, JSONObject jSONObject, String str4, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = suggestionData.idParam;
        }
        if ((i11 & 2) != 0) {
            str2 = suggestionData.titleParam;
        }
        if ((i11 & 4) != 0) {
            str3 = suggestionData.descriptionParam;
        }
        if ((i11 & 8) != 0) {
            uri = suggestionData.iconParam;
        }
        if ((i11 & 16) != 0) {
            uri2 = suggestionData.backgroundParam;
        }
        if ((i11 & 32) != 0) {
            bundle = suggestionData.extrasParam;
        }
        if ((i11 & 64) != 0) {
            jSONObject = suggestionData.structuredDataParam;
        }
        if ((i11 & 128) != 0) {
            str4 = suggestionData.urlParam;
        }
        if ((i11 & 256) != 0) {
            j11 = suggestionData.creationTimeParam;
        }
        long j12 = j11;
        JSONObject jSONObject2 = jSONObject;
        String str5 = str4;
        Uri uri3 = uri2;
        Bundle bundle2 = bundle;
        return suggestionData.copy(str, str2, str3, uri, uri3, bundle2, jSONObject2, str5, j12);
    }

    public final SuggestionData copy(String idParam, String titleParam, String descriptionParam, Uri iconParam, Uri backgroundParam, Bundle extrasParam, JSONObject structuredDataParam, String urlParam, long creationTimeParam) {
        AbstractC6405j.m14278f(idParam, "idParam");
        AbstractC6405j.m14278f(titleParam, "titleParam");
        AbstractC6405j.m14278f(descriptionParam, "descriptionParam");
        return new SuggestionData(idParam, titleParam, descriptionParam, iconParam, backgroundParam, extrasParam, structuredDataParam, urlParam, creationTimeParam);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionData)) {
            return false;
        }
        SuggestionData suggestionData = (SuggestionData) other;
        return AbstractC6405j.m14274b(this.idParam, suggestionData.idParam) && AbstractC6405j.m14274b(this.titleParam, suggestionData.titleParam) && AbstractC6405j.m14274b(this.descriptionParam, suggestionData.descriptionParam) && AbstractC6405j.m14274b(this.iconParam, suggestionData.iconParam) && AbstractC6405j.m14274b(this.backgroundParam, suggestionData.backgroundParam) && AbstractC6405j.m14274b(this.extrasParam, suggestionData.extrasParam) && AbstractC6405j.m14274b(this.structuredDataParam, suggestionData.structuredDataParam) && AbstractC6405j.m14274b(this.urlParam, suggestionData.urlParam) && this.creationTimeParam == suggestionData.creationTimeParam;
    }

    public final Uri getBackground() {
        return this.backgroundParam;
    }

    public final long getCreationTime() {
        return this.creationTimeParam;
    }

    public final String getDescription() {
        return this.descriptionParam;
    }

    public final Bundle getExtras() {
        return this.extrasParam;
    }

    public final Uri getIcon() {
        return this.iconParam;
    }

    public final String getId() {
        return this.idParam;
    }

    public final JSONObject getStructuredData() {
        return this.structuredDataParam;
    }

    public final String getSuggestionFrom() {
        String string;
        Bundle bundle = this.extrasParam;
        if (bundle != null && (string = bundle.getString(SuggestionContract.EXTRA_SUGGESTION_FROM)) != null) {
            return string;
        }
        Bundle bundle2 = this.extrasParam;
        String string2 = bundle2 != null ? bundle2.getString("suggestionFrom") : null;
        return string2 == null ? "" : string2;
    }

    public final String getTitle() {
        return this.titleParam;
    }

    public final String getUrl() {
        return this.urlParam;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.idParam.hashCode() * 31, 31, this.titleParam), 31, this.descriptionParam);
        Uri uri = this.iconParam;
        int iHashCode = (iM14159c + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.backgroundParam;
        int iHashCode2 = (iHashCode + (uri2 == null ? 0 : uri2.hashCode())) * 31;
        Bundle bundle = this.extrasParam;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        JSONObject jSONObject = this.structuredDataParam;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.urlParam;
        return Long.hashCode(this.creationTimeParam) + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.idParam;
        String str2 = this.titleParam;
        String str3 = this.descriptionParam;
        Uri uri = this.iconParam;
        Uri uri2 = this.backgroundParam;
        Bundle bundle = this.extrasParam;
        JSONObject jSONObject = this.structuredDataParam;
        String str4 = this.urlParam;
        long j11 = this.creationTimeParam;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SuggestionData(idParam=", str, ", titleParam=", str2, ", descriptionParam=");
        sbM17555p.append(str3);
        sbM17555p.append(", iconParam=");
        sbM17555p.append(uri);
        sbM17555p.append(", backgroundParam=");
        sbM17555p.append(uri2);
        sbM17555p.append(", extrasParam=");
        sbM17555p.append(bundle);
        sbM17555p.append(", structuredDataParam=");
        sbM17555p.append(jSONObject);
        sbM17555p.append(", urlParam=");
        sbM17555p.append(str4);
        sbM17555p.append(", creationTimeParam=");
        return AbstractC0073a.m157i(j11, ")", sbM17555p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeString(this.idParam);
        parcel.writeString(this.titleParam);
        parcel.writeString(this.descriptionParam);
        parcel.writeParcelable(this.iconParam, flags);
        parcel.writeParcelable(this.backgroundParam, flags);
        parcel.writeBundle(this.extrasParam);
        JSONObject jSONObject = this.structuredDataParam;
        parcel.writeString(jSONObject != null ? jSONObject.toString() : null);
        parcel.writeString(this.urlParam);
        parcel.writeLong(this.creationTimeParam);
    }

    public SuggestionData(String idParam, String titleParam, String descriptionParam, Uri uri, Uri uri2, Bundle bundle, JSONObject jSONObject, String str, long j11) {
        AbstractC6405j.m14278f(idParam, "idParam");
        AbstractC6405j.m14278f(titleParam, "titleParam");
        AbstractC6405j.m14278f(descriptionParam, "descriptionParam");
        this.idParam = idParam;
        this.titleParam = titleParam;
        this.descriptionParam = descriptionParam;
        this.iconParam = uri;
        this.backgroundParam = uri2;
        this.extrasParam = bundle;
        this.structuredDataParam = jSONObject;
        this.urlParam = str;
        this.creationTimeParam = j11;
    }

    public /* synthetic */ SuggestionData(String str, String str2, String str3, Uri uri, Uri uri2, Bundle bundle, JSONObject jSONObject, String str4, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? null : uri, (i11 & 16) != 0 ? null : uri2, (i11 & 32) != 0 ? null : bundle, (i11 & 64) != 0 ? null : jSONObject, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? 0L : j11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestionData(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        Uri uri2 = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        String string4 = parcel.readString();
        this(str, str2, str3, uri, uri2, bundle, new JSONObject(string4 == null ? "{ }" : string4), parcel.readString(), parcel.readLong());
    }
}
