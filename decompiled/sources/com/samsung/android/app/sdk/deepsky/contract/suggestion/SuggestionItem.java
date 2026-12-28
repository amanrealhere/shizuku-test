package com.samsung.android.app.sdk.deepsky.contract.suggestion;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 O2\u00020\u0001:\u0001OB\u0083\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0015\u0010\u0019J\b\u00109\u001a\u00020:H\u0016J\u0018\u0010;\u001a\u00020<2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010=\u001a\u00020:H\u0016J\t\u0010>\u001a\u00020\u0003HÂ\u0003J\t\u0010?\u001a\u00020\u0003HÂ\u0003J\t\u0010@\u001a\u00020\u0003HÂ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÂ\u0003J\t\u0010D\u001a\u00020\rHÂ\u0003J\t\u0010E\u001a\u00020\u000fHÂ\u0003J\t\u0010F\u001a\u00020\u0011HÂ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0013HÂ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0085\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010J\u001a\u00020\u000f2\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\t\u0010M\u001a\u00020:HÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0013\u0010!\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00102\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b6\u00107\u001a\u0004\b8\u0010\u001c¨\u0006P"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionItem;", "Landroid/os/Parcelable;", "idParam", "", "titleParam", "descriptionParam", "iconParam", "Landroid/net/Uri;", "backgroundParam", "itemsParam", "", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionData;", "scoreParam", "", "validParam", "", "validTimeParam", "", "extrasParam", "Landroid/os/Bundle;", "urlParam", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Ljava/util/List;DZJLandroid/os/Bundle;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "id", "getId", "()Ljava/lang/String;", "title", DynamicActionBarProvider.METHOD_GET_DATA, "description", "getDescription", "icon", "getIcon", "()Landroid/net/Uri;", ActionHandler.ACTION_BACKGROUND, "getBackground", "items", "getItems", "()Ljava/util/List;", "score", "getScore", "()D", "valid", "getValid", "()Z", "validTime", "getValidTime", "()J", "extras", "getExtras", "()Landroid/os/Bundle;", "url", "getUrl$annotations", "()V", "getUrl", "describeContents", "", "writeToParcel", "", "flags", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SuggestionItem implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Uri backgroundParam;
    private final String descriptionParam;
    private final Bundle extrasParam;
    private final Uri iconParam;
    private final String idParam;
    private final List<SuggestionData> itemsParam;
    private final double scoreParam;
    private final String titleParam;
    private final String urlParam;
    private final boolean validParam;
    private final long validTimeParam;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.SuggestionItem$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionItem$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionItem;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionItem;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SuggestionItem> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionItem createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SuggestionItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionItem[] newArray(int size) {
            return new SuggestionItem[size];
        }
    }

    public SuggestionItem() {
        this(null, null, null, null, null, null, 0.0d, false, 0L, null, null, 2047, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getIdParam() {
        return this.idParam;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final Bundle getExtrasParam() {
        return this.extrasParam;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    private final String getUrlParam() {
        return this.urlParam;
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

    private final List<SuggestionData> component6() {
        return this.itemsParam;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final double getScoreParam() {
        return this.scoreParam;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final boolean getValidParam() {
        return this.validParam;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final long getValidTimeParam() {
        return this.validTimeParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestionItem copy$default(SuggestionItem suggestionItem, String str, String str2, String str3, Uri uri, Uri uri2, List list, double d11, boolean z9, long j11, Bundle bundle, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = suggestionItem.idParam;
        }
        return suggestionItem.copy(str, (i11 & 2) != 0 ? suggestionItem.titleParam : str2, (i11 & 4) != 0 ? suggestionItem.descriptionParam : str3, (i11 & 8) != 0 ? suggestionItem.iconParam : uri, (i11 & 16) != 0 ? suggestionItem.backgroundParam : uri2, (i11 & 32) != 0 ? suggestionItem.itemsParam : list, (i11 & 64) != 0 ? suggestionItem.scoreParam : d11, (i11 & 128) != 0 ? suggestionItem.validParam : z9, (i11 & 256) != 0 ? suggestionItem.validTimeParam : j11, (i11 & 512) != 0 ? suggestionItem.extrasParam : bundle, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? suggestionItem.urlParam : str4);
    }

    @InterfaceC6854c
    public static /* synthetic */ void getUrl$annotations() {
    }

    public final SuggestionItem copy(String idParam, String titleParam, String descriptionParam, Uri iconParam, Uri backgroundParam, List<SuggestionData> itemsParam, double scoreParam, boolean validParam, long validTimeParam, Bundle extrasParam, String urlParam) {
        AbstractC6405j.m14278f(idParam, "idParam");
        AbstractC6405j.m14278f(titleParam, "titleParam");
        AbstractC6405j.m14278f(descriptionParam, "descriptionParam");
        AbstractC6405j.m14278f(itemsParam, "itemsParam");
        return new SuggestionItem(idParam, titleParam, descriptionParam, iconParam, backgroundParam, itemsParam, scoreParam, validParam, validTimeParam, extrasParam, urlParam);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionItem)) {
            return false;
        }
        SuggestionItem suggestionItem = (SuggestionItem) other;
        return AbstractC6405j.m14274b(this.idParam, suggestionItem.idParam) && AbstractC6405j.m14274b(this.titleParam, suggestionItem.titleParam) && AbstractC6405j.m14274b(this.descriptionParam, suggestionItem.descriptionParam) && AbstractC6405j.m14274b(this.iconParam, suggestionItem.iconParam) && AbstractC6405j.m14274b(this.backgroundParam, suggestionItem.backgroundParam) && AbstractC6405j.m14274b(this.itemsParam, suggestionItem.itemsParam) && Double.compare(this.scoreParam, suggestionItem.scoreParam) == 0 && this.validParam == suggestionItem.validParam && this.validTimeParam == suggestionItem.validTimeParam && AbstractC6405j.m14274b(this.extrasParam, suggestionItem.extrasParam) && AbstractC6405j.m14274b(this.urlParam, suggestionItem.urlParam);
    }

    public final Uri getBackground() {
        return this.backgroundParam;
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

    public final List<SuggestionData> getItems() {
        return this.itemsParam;
    }

    public final double getScore() {
        return this.scoreParam;
    }

    public final String getTitle() {
        return this.titleParam;
    }

    public final String getUrl() {
        return this.urlParam;
    }

    public final boolean getValid() {
        return this.validParam;
    }

    public final long getValidTime() {
        return this.validTimeParam;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.idParam.hashCode() * 31, 31, this.titleParam), 31, this.descriptionParam);
        Uri uri = this.iconParam;
        int iHashCode = (iM14159c + (uri == null ? 0 : uri.hashCode())) * 31;
        Uri uri2 = this.backgroundParam;
        int iM153e = AbstractC0073a.m153e(AbstractC0073a.m151c((Double.hashCode(this.scoreParam) + AbstractC8471a.m17541b((iHashCode + (uri2 == null ? 0 : uri2.hashCode())) * 31, 31, this.itemsParam)) * 31, 31, this.validParam), this.validTimeParam, 31);
        Bundle bundle = this.extrasParam;
        int iHashCode2 = (iM153e + (bundle == null ? 0 : bundle.hashCode())) * 31;
        String str = this.urlParam;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.idParam;
        String str2 = this.titleParam;
        String str3 = this.descriptionParam;
        Uri uri = this.iconParam;
        Uri uri2 = this.backgroundParam;
        List<SuggestionData> list = this.itemsParam;
        double d11 = this.scoreParam;
        boolean z9 = this.validParam;
        long j11 = this.validTimeParam;
        Bundle bundle = this.extrasParam;
        String str4 = this.urlParam;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SuggestionItem(idParam=", str, ", titleParam=", str2, ", descriptionParam=");
        sbM17555p.append(str3);
        sbM17555p.append(", iconParam=");
        sbM17555p.append(uri);
        sbM17555p.append(", backgroundParam=");
        sbM17555p.append(uri2);
        sbM17555p.append(", itemsParam=");
        sbM17555p.append(list);
        sbM17555p.append(", scoreParam=");
        sbM17555p.append(d11);
        sbM17555p.append(", validParam=");
        sbM17555p.append(z9);
        sbM17555p.append(", validTimeParam=");
        sbM17555p.append(j11);
        sbM17555p.append(", extrasParam=");
        sbM17555p.append(bundle);
        sbM17555p.append(", urlParam=");
        sbM17555p.append(str4);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeString(this.idParam);
        parcel.writeString(this.titleParam);
        parcel.writeString(this.descriptionParam);
        parcel.writeParcelable(this.iconParam, flags);
        parcel.writeParcelable(this.backgroundParam, flags);
        parcel.writeTypedList(this.itemsParam);
        parcel.writeDouble(this.scoreParam);
        parcel.writeByte(this.validParam ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.validTimeParam);
        parcel.writeBundle(this.extrasParam);
        parcel.writeString(this.urlParam);
    }

    public SuggestionItem(String idParam, String titleParam, String descriptionParam, Uri uri, Uri uri2, List<SuggestionData> itemsParam, double d11, boolean z9, long j11, Bundle bundle, String str) {
        AbstractC6405j.m14278f(idParam, "idParam");
        AbstractC6405j.m14278f(titleParam, "titleParam");
        AbstractC6405j.m14278f(descriptionParam, "descriptionParam");
        AbstractC6405j.m14278f(itemsParam, "itemsParam");
        this.idParam = idParam;
        this.titleParam = titleParam;
        this.descriptionParam = descriptionParam;
        this.iconParam = uri;
        this.backgroundParam = uri2;
        this.itemsParam = itemsParam;
        this.scoreParam = d11;
        this.validParam = z9;
        this.validTimeParam = j11;
        this.extrasParam = bundle;
        this.urlParam = str;
    }

    public /* synthetic */ SuggestionItem(String str, String str2, String str3, Uri uri, Uri uri2, List list, double d11, boolean z9, long j11, Bundle bundle, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) == 0 ? str3 : "", (i11 & 8) != 0 ? null : uri, (i11 & 16) != 0 ? null : uri2, (i11 & 32) != 0 ? C7339v.f30921a : list, (i11 & 64) != 0 ? 0.0d : d11, (i11 & 128) != 0 ? false : z9, (i11 & 256) != 0 ? 0L : j11, (i11 & 512) != 0 ? null : bundle, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? null : str4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestionItem(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        Uri uri2 = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        List listCreateTypedArrayList = parcel.createTypedArrayList(SuggestionData.INSTANCE);
        this(str, str2, str3, uri, uri2, listCreateTypedArrayList == null ? C7339v.f30921a : listCreateTypedArrayList, parcel.readDouble(), parcel.readByte() != 0, parcel.readLong(), parcel.readBundle(Bundle.class.getClassLoader()), parcel.readString());
    }
}
