package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRules;", "Landroid/os/Parcelable;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationAllowList;", "a", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationAllowList;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/AppClassificationAllowList;", "appAllowList", "", "", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRule;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "languageSpecificRule", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ClassificationRules implements Parcelable {
    public static final Parcelable.Creator<ClassificationRules> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("appAllowList")
    private final AppClassificationAllowList appAllowList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("languageSpecificRule")
    private final Map<String, ClassificationRule> languageSpecificRule;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ClassificationRules> {
        @Override // android.os.Parcelable.Creator
        public final ClassificationRules createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            AppClassificationAllowList appClassificationAllowListCreateFromParcel = parcel.readInt() == 0 ? null : AppClassificationAllowList.CREATOR.createFromParcel(parcel);
            int i11 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                linkedHashMap.put(parcel.readString(), parcel.readInt() == 0 ? null : ClassificationRule.CREATOR.createFromParcel(parcel));
            }
            return new ClassificationRules(appClassificationAllowListCreateFromParcel, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final ClassificationRules[] newArray(int i11) {
            return new ClassificationRules[i11];
        }
    }

    public ClassificationRules(AppClassificationAllowList appClassificationAllowList, LinkedHashMap linkedHashMap) {
        this.appAllowList = appClassificationAllowList;
        this.languageSpecificRule = linkedHashMap;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AppClassificationAllowList getAppAllowList() {
        return this.appAllowList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getLanguageSpecificRule() {
        return this.languageSpecificRule;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassificationRules)) {
            return false;
        }
        ClassificationRules classificationRules = (ClassificationRules) obj;
        return AbstractC6405j.m14274b(this.appAllowList, classificationRules.appAllowList) && AbstractC6405j.m14274b(this.languageSpecificRule, classificationRules.languageSpecificRule);
    }

    public final int hashCode() {
        AppClassificationAllowList appClassificationAllowList = this.appAllowList;
        return this.languageSpecificRule.hashCode() + ((appClassificationAllowList == null ? 0 : appClassificationAllowList.hashCode()) * 31);
    }

    public final String toString() {
        return "ClassificationRules(appAllowList=" + this.appAllowList + ", languageSpecificRule=" + this.languageSpecificRule + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        AppClassificationAllowList appClassificationAllowList = this.appAllowList;
        if (appClassificationAllowList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            appClassificationAllowList.writeToParcel(dest, i11);
        }
        Map<String, ClassificationRule> map = this.languageSpecificRule;
        dest.writeInt(map.size());
        for (Map.Entry<String, ClassificationRule> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            ClassificationRule value = entry.getValue();
            if (value == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                value.writeToParcel(dest, i11);
            }
        }
    }
}
