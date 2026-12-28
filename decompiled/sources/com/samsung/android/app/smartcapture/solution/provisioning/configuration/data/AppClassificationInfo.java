package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationInfo;", "Landroid/os/Parcelable;", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "appName", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", ScpmApiContract.Key.PACKAGE_NAME, "blockedComponents", "d", "urlHost", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class AppClassificationInfo implements Parcelable {
    public static final Parcelable.Creator<AppClassificationInfo> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("appName")
    private final List<String> appName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b(ScpmApiContract.Key.PACKAGE_NAME)
    private final String packageName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("blockedComponents")
    private final List<String> blockedComponents;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("urlHost")
    private final String urlHost;

    /* JADX INFO: renamed from: e */
    public final String f16777e;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<AppClassificationInfo> {
        @Override // android.os.Parcelable.Creator
        public final AppClassificationInfo createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            return new AppClassificationInfo(parcel.readString(), parcel.readString(), parcel.readString(), arrayListCreateStringArrayList, parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final AppClassificationInfo[] newArray(int i11) {
            return new AppClassificationInfo[i11];
        }
    }

    public AppClassificationInfo(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.appName = arrayList;
        this.packageName = str;
        this.blockedComponents = arrayList2;
        this.urlHost = str2;
        this.f16777e = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getBlockedComponents() {
        return this.blockedComponents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrlHost() {
        return this.urlHost;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppClassificationInfo)) {
            return false;
        }
        AppClassificationInfo appClassificationInfo = (AppClassificationInfo) obj;
        return AbstractC6405j.m14274b(this.appName, appClassificationInfo.appName) && AbstractC6405j.m14274b(this.packageName, appClassificationInfo.packageName) && AbstractC6405j.m14274b(this.blockedComponents, appClassificationInfo.blockedComponents) && AbstractC6405j.m14274b(this.urlHost, appClassificationInfo.urlHost) && AbstractC6405j.m14274b(this.f16777e, appClassificationInfo.f16777e);
    }

    public final int hashCode() {
        List<String> list = this.appName;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.packageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.blockedComponents;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.urlHost;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f16777e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        List<String> list = this.appName;
        String str = this.packageName;
        List<String> list2 = this.blockedComponents;
        String str2 = this.urlHost;
        StringBuilder sb2 = new StringBuilder("AppClassificationInfo(appName=");
        sb2.append(list);
        sb2.append(", packageName=");
        sb2.append(str);
        sb2.append(", blockedComponents=");
        sb2.append(list2);
        sb2.append(", urlHost=");
        sb2.append(str2);
        sb2.append(", urlPath=");
        return AbstractC0073a.m167s(sb2, this.f16777e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeStringList(this.appName);
        dest.writeString(this.packageName);
        dest.writeStringList(this.blockedComponents);
        dest.writeString(this.urlHost);
        dest.writeString(this.f16777e);
    }
}
