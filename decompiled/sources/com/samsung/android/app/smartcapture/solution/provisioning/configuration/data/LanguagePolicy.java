package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LanguagePolicy;", "Landroid/os/Parcelable;", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "supportedLanguages", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class LanguagePolicy implements Parcelable {
    public static final Parcelable.Creator<LanguagePolicy> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("supportedLanguages")
    private final List<String> supportedLanguages;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<LanguagePolicy> {
        @Override // android.os.Parcelable.Creator
        public final LanguagePolicy createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new LanguagePolicy(parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final LanguagePolicy[] newArray(int i11) {
            return new LanguagePolicy[i11];
        }
    }

    public LanguagePolicy(ArrayList supportedLanguages) {
        AbstractC6405j.m14278f(supportedLanguages, "supportedLanguages");
        this.supportedLanguages = supportedLanguages;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getSupportedLanguages() {
        return this.supportedLanguages;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LanguagePolicy) && AbstractC6405j.m14274b(this.supportedLanguages, ((LanguagePolicy) obj).supportedLanguages);
    }

    public final int hashCode() {
        return this.supportedLanguages.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17549j("LanguagePolicy(supportedLanguages=", ")", this.supportedLanguages);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeStringList(this.supportedLanguages);
    }
}
