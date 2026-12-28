package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0003\u0010\u0015\"\u0004\b\u0013\u0010\u0016¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ScreenClassificationConfig;", "Landroid/os/Parcelable;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LanguagePolicy;", "a", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LanguagePolicy;", "b", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LanguagePolicy;", "languagePolicy", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/NShotPolicy;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/NShotPolicy;", "c", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/NShotPolicy;", "nShotPolicy", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CloudProvisioning;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CloudProvisioning;", "getCloudProvisioning", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CloudProvisioning;", "cloudProvisioning", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRules;", "d", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRules;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRules;", "(Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRules;)V", "classificationRules", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenClassificationConfig implements Parcelable {
    public static final Parcelable.Creator<ScreenClassificationConfig> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("languagePolicy")
    private final LanguagePolicy languagePolicy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("nShotPolicy")
    private final NShotPolicy nShotPolicy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("cloudProvisioning")
    private final CloudProvisioning cloudProvisioning;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("classificationRules")
    private ClassificationRules classificationRules;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ScreenClassificationConfig> {
        @Override // android.os.Parcelable.Creator
        public final ScreenClassificationConfig createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ScreenClassificationConfig(LanguagePolicy.CREATOR.createFromParcel(parcel), NShotPolicy.CREATOR.createFromParcel(parcel), CloudProvisioning.CREATOR.createFromParcel(parcel), ClassificationRules.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final ScreenClassificationConfig[] newArray(int i11) {
            return new ScreenClassificationConfig[i11];
        }
    }

    public ScreenClassificationConfig(LanguagePolicy languagePolicy, NShotPolicy nShotPolicy, CloudProvisioning cloudProvisioning, ClassificationRules classificationRules) {
        AbstractC6405j.m14278f(languagePolicy, "languagePolicy");
        AbstractC6405j.m14278f(nShotPolicy, "nShotPolicy");
        AbstractC6405j.m14278f(cloudProvisioning, "cloudProvisioning");
        AbstractC6405j.m14278f(classificationRules, "classificationRules");
        this.languagePolicy = languagePolicy;
        this.nShotPolicy = nShotPolicy;
        this.cloudProvisioning = cloudProvisioning;
        this.classificationRules = classificationRules;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ClassificationRules getClassificationRules() {
        return this.classificationRules;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LanguagePolicy getLanguagePolicy() {
        return this.languagePolicy;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final NShotPolicy getNShotPolicy() {
        return this.nShotPolicy;
    }

    /* JADX INFO: renamed from: d */
    public final void m8004d(ClassificationRules classificationRules) {
        this.classificationRules = classificationRules;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenClassificationConfig)) {
            return false;
        }
        ScreenClassificationConfig screenClassificationConfig = (ScreenClassificationConfig) obj;
        return AbstractC6405j.m14274b(this.languagePolicy, screenClassificationConfig.languagePolicy) && AbstractC6405j.m14274b(this.nShotPolicy, screenClassificationConfig.nShotPolicy) && AbstractC6405j.m14274b(this.cloudProvisioning, screenClassificationConfig.cloudProvisioning) && AbstractC6405j.m14274b(this.classificationRules, screenClassificationConfig.classificationRules);
    }

    public final int hashCode() {
        return this.classificationRules.hashCode() + ((this.cloudProvisioning.hashCode() + ((this.nShotPolicy.hashCode() + (this.languagePolicy.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ScreenClassificationConfig(languagePolicy=" + this.languagePolicy + ", nShotPolicy=" + this.nShotPolicy + ", cloudProvisioning=" + this.cloudProvisioning + ", classificationRules=" + this.classificationRules + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        this.languagePolicy.writeToParcel(dest, i11);
        this.nShotPolicy.writeToParcel(dest, i11);
        this.cloudProvisioning.writeToParcel(dest, i11);
        this.classificationRules.writeToParcel(dest, i11);
    }
}
