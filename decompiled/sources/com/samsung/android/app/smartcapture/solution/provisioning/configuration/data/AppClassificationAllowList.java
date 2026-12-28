package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0003\u0010\u000fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\b\u0010\u000f¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationAllowList;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "b", "d", "version", "", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationInfo;", "c", "Ljava/util/List;", "()Ljava/util/List;", "shopping", "location", "e", "membership", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class AppClassificationAllowList implements Parcelable {
    public static final Parcelable.Creator<AppClassificationAllowList> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("version")
    private final String version;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("shopping")
    private final List<AppClassificationInfo> shopping;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("location")
    private final List<AppClassificationInfo> location;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("membership")
    private final List<AppClassificationInfo> membership;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<AppClassificationAllowList> {
        @Override // android.os.Parcelable.Creator
        public final AppClassificationAllowList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            AbstractC6405j.m14278f(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int iM17542c = 0;
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                int iM17542c2 = 0;
                while (iM17542c2 != i11) {
                    iM17542c2 = AbstractC8471a.m17542c(AppClassificationInfo.CREATOR, parcel, arrayList, iM17542c2, 1);
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i12 = parcel.readInt();
                arrayList2 = new ArrayList(i12);
                int iM17542c3 = 0;
                while (iM17542c3 != i12) {
                    iM17542c3 = AbstractC8471a.m17542c(AppClassificationInfo.CREATOR, parcel, arrayList2, iM17542c3, 1);
                }
            }
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                arrayList3 = new ArrayList(i13);
                while (iM17542c != i13) {
                    iM17542c = AbstractC8471a.m17542c(AppClassificationInfo.CREATOR, parcel, arrayList3, iM17542c, 1);
                }
            }
            return new AppClassificationAllowList(string, string2, arrayList, arrayList2, arrayList3);
        }

        @Override // android.os.Parcelable.Creator
        public final AppClassificationAllowList[] newArray(int i11) {
            return new AppClassificationAllowList[i11];
        }
    }

    public AppClassificationAllowList(String id2, String version, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(version, "version");
        this.id = id2;
        this.version = version;
        this.shopping = arrayList;
        this.location = arrayList2;
        this.membership = arrayList3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getMembership() {
        return this.membership;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getShopping() {
        return this.shopping;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppClassificationAllowList)) {
            return false;
        }
        AppClassificationAllowList appClassificationAllowList = (AppClassificationAllowList) obj;
        return AbstractC6405j.m14274b(this.id, appClassificationAllowList.id) && AbstractC6405j.m14274b(this.version, appClassificationAllowList.version) && AbstractC6405j.m14274b(this.shopping, appClassificationAllowList.shopping) && AbstractC6405j.m14274b(this.location, appClassificationAllowList.location) && AbstractC6405j.m14274b(this.membership, appClassificationAllowList.membership);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.id.hashCode() * 31, 31, this.version);
        List<AppClassificationInfo> list = this.shopping;
        int iHashCode = (iM14159c + (list == null ? 0 : list.hashCode())) * 31;
        List<AppClassificationInfo> list2 = this.location;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AppClassificationInfo> list3 = this.membership;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.version;
        List<AppClassificationInfo> list = this.shopping;
        List<AppClassificationInfo> list2 = this.location;
        List<AppClassificationInfo> list3 = this.membership;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("AppClassificationAllowList(id=", str, ", version=", str2, ", shopping=");
        sbM17555p.append(list);
        sbM17555p.append(", location=");
        sbM17555p.append(list2);
        sbM17555p.append(", membership=");
        sbM17555p.append(list3);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.version);
        List<AppClassificationInfo> list = this.shopping;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AppClassificationInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i11);
            }
        }
        List<AppClassificationInfo> list2 = this.location;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AppClassificationInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i11);
            }
        }
        List<AppClassificationInfo> list3 = this.membership;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<AppClassificationInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, i11);
        }
    }
}
