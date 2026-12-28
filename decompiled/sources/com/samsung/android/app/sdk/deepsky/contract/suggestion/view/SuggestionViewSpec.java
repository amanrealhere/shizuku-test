package com.samsung.android.app.sdk.deepsky.contract.suggestion.view;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0014\u0010\u0018J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0003H\u0016J\b\u00101\u001a\u00020\u0003H\u0016J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jª\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u00112\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020\u0003HÖ\u0001J\t\u0010E\u001a\u00020FHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b \u0010\u001cR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b!\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b(\u0010\u001cR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006H"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "Landroid/os/Parcelable;", "revision", "", "titleId", "descriptionId", "iconId", "suggestionFromId", "listViewId", "listViewItemId", "clickableIdList", "", "listView", "Landroid/widget/RemoteViews;", "listItemView", "maxListItemVisibleCount", "enableSwipeDismiss", "", "extras", "Landroid/os/Bundle;", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;Ljava/lang/Integer;Ljava/lang/Boolean;Landroid/os/Bundle;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRevision", "()I", "getTitleId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescriptionId", "getIconId", "getSuggestionFromId", "getListViewId", "getListViewItemId", "getClickableIdList", "()Ljava/util/List;", "getListView", "()Landroid/widget/RemoteViews;", "getListItemView", "getMaxListItemVisibleCount", "getEnableSwipeDismiss", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExtras", "()Landroid/os/Bundle;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;Ljava/lang/Integer;Ljava/lang/Boolean;Landroid/os/Bundle;)Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "equals", "other", "", "hashCode", "toString", "", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SuggestionViewSpec implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Integer> clickableIdList;
    private final Integer descriptionId;
    private final Boolean enableSwipeDismiss;
    private final Bundle extras;
    private final Integer iconId;
    private final RemoteViews listItemView;
    private final RemoteViews listView;
    private final Integer listViewId;
    private final int listViewItemId;
    private final Integer maxListItemVisibleCount;
    private final int revision;
    private final Integer suggestionFromId;
    private final Integer titleId;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.view.SuggestionViewSpec$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0006\b\u0000\u0010\u000e\u0018\u0001*\u00020\u000fH\u0082\b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SuggestionViewSpec;", "toListOrNull", "T", "Ljava/io/Serializable;", "(Ljava/io/Serializable;)Ljava/lang/Object;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SuggestionViewSpec> {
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
        public SuggestionViewSpec createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SuggestionViewSpec(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SuggestionViewSpec[] newArray(int size) {
            return new SuggestionViewSpec[size];
        }
    }

    public SuggestionViewSpec(int i11, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i12, List<Integer> list, RemoteViews remoteViews, RemoteViews listItemView, Integer num6, Boolean bool, Bundle bundle) {
        AbstractC6405j.m14278f(listItemView, "listItemView");
        this.revision = i11;
        this.titleId = num;
        this.descriptionId = num2;
        this.iconId = num3;
        this.suggestionFromId = num4;
        this.listViewId = num5;
        this.listViewItemId = i12;
        this.clickableIdList = list;
        this.listView = remoteViews;
        this.listItemView = listItemView;
        this.maxListItemVisibleCount = num6;
        this.enableSwipeDismiss = bool;
        this.extras = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuggestionViewSpec copy$default(SuggestionViewSpec suggestionViewSpec, int i11, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i12, List list, RemoteViews remoteViews, RemoteViews remoteViews2, Integer num6, Boolean bool, Bundle bundle, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = suggestionViewSpec.revision;
        }
        return suggestionViewSpec.copy(i11, (i13 & 2) != 0 ? suggestionViewSpec.titleId : num, (i13 & 4) != 0 ? suggestionViewSpec.descriptionId : num2, (i13 & 8) != 0 ? suggestionViewSpec.iconId : num3, (i13 & 16) != 0 ? suggestionViewSpec.suggestionFromId : num4, (i13 & 32) != 0 ? suggestionViewSpec.listViewId : num5, (i13 & 64) != 0 ? suggestionViewSpec.listViewItemId : i12, (i13 & 128) != 0 ? suggestionViewSpec.clickableIdList : list, (i13 & 256) != 0 ? suggestionViewSpec.listView : remoteViews, (i13 & 512) != 0 ? suggestionViewSpec.listItemView : remoteViews2, (i13 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? suggestionViewSpec.maxListItemVisibleCount : num6, (i13 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? suggestionViewSpec.enableSwipeDismiss : bool, (i13 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? suggestionViewSpec.extras : bundle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final RemoteViews getListItemView() {
        return this.listItemView;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getMaxListItemVisibleCount() {
        return this.maxListItemVisibleCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getEnableSwipeDismiss() {
        return this.enableSwipeDismiss;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Bundle getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTitleId() {
        return this.titleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSuggestionFromId() {
        return this.suggestionFromId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getListViewId() {
        return this.listViewId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getListViewItemId() {
        return this.listViewItemId;
    }

    public final List<Integer> component8() {
        return this.clickableIdList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RemoteViews getListView() {
        return this.listView;
    }

    public final SuggestionViewSpec copy(int revision, Integer titleId, Integer descriptionId, Integer iconId, Integer suggestionFromId, Integer listViewId, int listViewItemId, List<Integer> clickableIdList, RemoteViews listView, RemoteViews listItemView, Integer maxListItemVisibleCount, Boolean enableSwipeDismiss, Bundle extras) {
        AbstractC6405j.m14278f(listItemView, "listItemView");
        return new SuggestionViewSpec(revision, titleId, descriptionId, iconId, suggestionFromId, listViewId, listViewItemId, clickableIdList, listView, listItemView, maxListItemVisibleCount, enableSwipeDismiss, extras);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionViewSpec)) {
            return false;
        }
        SuggestionViewSpec suggestionViewSpec = (SuggestionViewSpec) other;
        return this.revision == suggestionViewSpec.revision && AbstractC6405j.m14274b(this.titleId, suggestionViewSpec.titleId) && AbstractC6405j.m14274b(this.descriptionId, suggestionViewSpec.descriptionId) && AbstractC6405j.m14274b(this.iconId, suggestionViewSpec.iconId) && AbstractC6405j.m14274b(this.suggestionFromId, suggestionViewSpec.suggestionFromId) && AbstractC6405j.m14274b(this.listViewId, suggestionViewSpec.listViewId) && this.listViewItemId == suggestionViewSpec.listViewItemId && AbstractC6405j.m14274b(this.clickableIdList, suggestionViewSpec.clickableIdList) && AbstractC6405j.m14274b(this.listView, suggestionViewSpec.listView) && AbstractC6405j.m14274b(this.listItemView, suggestionViewSpec.listItemView) && AbstractC6405j.m14274b(this.maxListItemVisibleCount, suggestionViewSpec.maxListItemVisibleCount) && AbstractC6405j.m14274b(this.enableSwipeDismiss, suggestionViewSpec.enableSwipeDismiss) && AbstractC6405j.m14274b(this.extras, suggestionViewSpec.extras);
    }

    public final List<Integer> getClickableIdList() {
        return this.clickableIdList;
    }

    public final Integer getDescriptionId() {
        return this.descriptionId;
    }

    public final Boolean getEnableSwipeDismiss() {
        return this.enableSwipeDismiss;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final Integer getIconId() {
        return this.iconId;
    }

    public final RemoteViews getListItemView() {
        return this.listItemView;
    }

    public final RemoteViews getListView() {
        return this.listView;
    }

    public final Integer getListViewId() {
        return this.listViewId;
    }

    public final int getListViewItemId() {
        return this.listViewItemId;
    }

    public final Integer getMaxListItemVisibleCount() {
        return this.maxListItemVisibleCount;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final Integer getSuggestionFromId() {
        return this.suggestionFromId;
    }

    public final Integer getTitleId() {
        return this.titleId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.revision) * 31;
        Integer num = this.titleId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.descriptionId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.iconId;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.suggestionFromId;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.listViewId;
        int iM8485b = AbstractC2834b.m8485b(this.listViewItemId, (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31, 31);
        List<Integer> list = this.clickableIdList;
        int iHashCode6 = (iM8485b + (list == null ? 0 : list.hashCode())) * 31;
        RemoteViews remoteViews = this.listView;
        int iHashCode7 = (this.listItemView.hashCode() + ((iHashCode6 + (remoteViews == null ? 0 : remoteViews.hashCode())) * 31)) * 31;
        Integer num6 = this.maxListItemVisibleCount;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool = this.enableSwipeDismiss;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Bundle bundle = this.extras;
        return iHashCode9 + (bundle != null ? bundle.hashCode() : 0);
    }

    public String toString() {
        return "SuggestionViewSpec(revision=" + this.revision + ", titleId=" + this.titleId + ", descriptionId=" + this.descriptionId + ", iconId=" + this.iconId + ", suggestionFromId=" + this.suggestionFromId + ", listViewId=" + this.listViewId + ", listViewItemId=" + this.listViewItemId + ", clickableIdList=" + this.clickableIdList + ", listView=" + this.listView + ", listItemView=" + this.listItemView + ", maxListItemVisibleCount=" + this.maxListItemVisibleCount + ", enableSwipeDismiss=" + this.enableSwipeDismiss + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeInt(this.revision);
        parcel.writeValue(this.titleId);
        parcel.writeValue(this.descriptionId);
        parcel.writeValue(this.iconId);
        parcel.writeValue(this.suggestionFromId);
        parcel.writeValue(this.listViewId);
        parcel.writeInt(this.listViewItemId);
        parcel.writeSerializable(this.clickableIdList != null ? new ArrayList(this.clickableIdList) : null);
        parcel.writeParcelable(this.listView, flags);
        parcel.writeParcelable(this.listItemView, flags);
        parcel.writeValue(this.maxListItemVisibleCount);
        parcel.writeValue(this.enableSwipeDismiss);
        parcel.writeBundle(this.extras);
    }

    public /* synthetic */ SuggestionViewSpec(int i11, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i12, List list, RemoteViews remoteViews, RemoteViews remoteViews2, Integer num6, Boolean bool, Bundle bundle, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 1 : i11, (i13 & 2) != 0 ? null : num, (i13 & 4) != 0 ? null : num2, (i13 & 8) != 0 ? null : num3, (i13 & 16) != 0 ? null : num4, (i13 & 32) != 0 ? null : num5, i12, (i13 & 128) != 0 ? null : list, (i13 & 256) != 0 ? null : remoteViews, remoteViews2, (i13 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? null : num6, (i13 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? null : bool, (i13 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? null : bundle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SuggestionViewSpec(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        int i11 = parcel.readInt();
        Class cls = Integer.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Integer num = value instanceof Integer ? (Integer) value : null;
        Object value2 = parcel.readValue(cls.getClassLoader());
        Integer num2 = value2 instanceof Integer ? (Integer) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Integer num3 = value3 instanceof Integer ? (Integer) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        Integer num4 = value4 instanceof Integer ? (Integer) value4 : null;
        Object value5 = parcel.readValue(cls.getClassLoader());
        Integer num5 = value5 instanceof Integer ? (Integer) value5 : null;
        int i12 = parcel.readInt();
        Serializable serializable = parcel.readSerializable();
        List list = serializable != null ? (List) serializable : null;
        RemoteViews remoteViews = (RemoteViews) parcel.readParcelable(RemoteViews.class.getClassLoader());
        Parcelable parcelable = parcel.readParcelable(RemoteViews.class.getClassLoader());
        if (parcelable != null) {
            RemoteViews remoteViews2 = (RemoteViews) parcelable;
            Object value6 = parcel.readValue(cls.getClassLoader());
            Integer num6 = value6 instanceof Integer ? (Integer) value6 : null;
            Object value7 = parcel.readValue(Boolean.TYPE.getClassLoader());
            this(i11, num, num2, num3, num4, num5, i12, list, remoteViews, remoteViews2, num6, value7 instanceof Boolean ? (Boolean) value7 : null, parcel.readBundle(Bundle.class.getClassLoader()));
            return;
        }
        throw new IllegalStateException("listItemView is null");
    }
}
