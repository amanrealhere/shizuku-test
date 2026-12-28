package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TransportRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", SearchIndexablesContract.RawData.COLUMN_KEYWORDS, "", "Ljava/util/List;", "c", "()Ljava/util/List;", "regexps", "dateRegex", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TransportRule implements Parcelable {
    public static final Parcelable.Creator<TransportRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b(SearchIndexablesContract.RawData.COLUMN_KEYWORDS)
    private final String keywords;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("regexps")
    private final List<String> regexps;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("dateRegex")
    private final String dateRegex;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<TransportRule> {
        @Override // android.os.Parcelable.Creator
        public final TransportRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new TransportRule(parcel.readString(), parcel.createStringArrayList(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final TransportRule[] newArray(int i11) {
            return new TransportRule[i11];
        }
    }

    public TransportRule(String str, ArrayList arrayList, String str2) {
        this.keywords = str;
        this.regexps = arrayList;
        this.dateRegex = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDateRegex() {
        return this.dateRegex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getRegexps() {
        return this.regexps;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransportRule)) {
            return false;
        }
        TransportRule transportRule = (TransportRule) obj;
        return AbstractC6405j.m14274b(this.keywords, transportRule.keywords) && AbstractC6405j.m14274b(this.regexps, transportRule.regexps) && AbstractC6405j.m14274b(this.dateRegex, transportRule.dateRegex);
    }

    public final int hashCode() {
        String str = this.keywords;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.regexps;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.dateRegex;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.keywords;
        List<String> list = this.regexps;
        String str2 = this.dateRegex;
        StringBuilder sb2 = new StringBuilder("TransportRule(keywords=");
        sb2.append(str);
        sb2.append(", regexps=");
        sb2.append(list);
        sb2.append(", dateRegex=");
        return AbstractC0073a.m167s(sb2, str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.keywords);
        dest.writeStringList(this.regexps);
        dest.writeString(this.dateRegex);
    }
}
