package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\b\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SolutionConfig;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "b", "c", "version", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TextExtractionConfig;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TextExtractionConfig;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TextExtractionConfig;", "textExtractionConfig", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ScreenClassificationConfig;", "d", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ScreenClassificationConfig;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ScreenClassificationConfig;", "screenClassificationConfig", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SolutionConfig implements Parcelable {
    public static final Parcelable.Creator<SolutionConfig> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("version")
    private final String version;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("textExtractionConfig")
    private final TextExtractionConfig textExtractionConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("screenClassificationConfig")
    private final ScreenClassificationConfig screenClassificationConfig;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<SolutionConfig> {
        @Override // android.os.Parcelable.Creator
        public final SolutionConfig createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SolutionConfig(parcel.readString(), parcel.readString(), TextExtractionConfig.CREATOR.createFromParcel(parcel), ScreenClassificationConfig.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final SolutionConfig[] newArray(int i11) {
            return new SolutionConfig[i11];
        }
    }

    public SolutionConfig(String id2, String version, TextExtractionConfig textExtractionConfig, ScreenClassificationConfig screenClassificationConfig) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(textExtractionConfig, "textExtractionConfig");
        AbstractC6405j.m14278f(screenClassificationConfig, "screenClassificationConfig");
        this.id = id2;
        this.version = version;
        this.textExtractionConfig = textExtractionConfig;
        this.screenClassificationConfig = screenClassificationConfig;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ScreenClassificationConfig getScreenClassificationConfig() {
        return this.screenClassificationConfig;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextExtractionConfig getTextExtractionConfig() {
        return this.textExtractionConfig;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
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
        if (!(obj instanceof SolutionConfig)) {
            return false;
        }
        SolutionConfig solutionConfig = (SolutionConfig) obj;
        return AbstractC6405j.m14274b(this.id, solutionConfig.id) && AbstractC6405j.m14274b(this.version, solutionConfig.version) && AbstractC6405j.m14274b(this.textExtractionConfig, solutionConfig.textExtractionConfig) && AbstractC6405j.m14274b(this.screenClassificationConfig, solutionConfig.screenClassificationConfig);
    }

    public final int hashCode() {
        return this.screenClassificationConfig.hashCode() + ((this.textExtractionConfig.hashCode() + AbstractC6317a.m14159c(this.id.hashCode() * 31, 31, this.version)) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.version;
        TextExtractionConfig textExtractionConfig = this.textExtractionConfig;
        ScreenClassificationConfig screenClassificationConfig = this.screenClassificationConfig;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SolutionConfig(id=", str, ", version=", str2, ", textExtractionConfig=");
        sbM17555p.append(textExtractionConfig);
        sbM17555p.append(", screenClassificationConfig=");
        sbM17555p.append(screenClassificationConfig);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.version);
        this.textExtractionConfig.writeToParcel(dest, i11);
        this.screenClassificationConfig.writeToParcel(dest, i11);
    }
}
