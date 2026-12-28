package com.samsung.android.vexfwk.imagetranslation;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/VexFwkAvailableLanguage;", "", "lang", "", "downloadRequired", "", "<init>", "(Ljava/lang/String;Z)V", "getLang", "()Ljava/lang/String;", "getDownloadRequired", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkAvailableLanguage {
    private final boolean downloadRequired;
    private final String lang;

    public VexFwkAvailableLanguage(String lang, boolean z9) {
        AbstractC6405j.m14278f(lang, "lang");
        this.lang = lang;
        this.downloadRequired = z9;
    }

    public static /* synthetic */ VexFwkAvailableLanguage copy$default(VexFwkAvailableLanguage vexFwkAvailableLanguage, String str, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vexFwkAvailableLanguage.lang;
        }
        if ((i11 & 2) != 0) {
            z9 = vexFwkAvailableLanguage.downloadRequired;
        }
        return vexFwkAvailableLanguage.copy(str, z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDownloadRequired() {
        return this.downloadRequired;
    }

    public final VexFwkAvailableLanguage copy(String lang, boolean downloadRequired) {
        AbstractC6405j.m14278f(lang, "lang");
        return new VexFwkAvailableLanguage(lang, downloadRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkAvailableLanguage)) {
            return false;
        }
        VexFwkAvailableLanguage vexFwkAvailableLanguage = (VexFwkAvailableLanguage) other;
        return AbstractC6405j.m14274b(this.lang, vexFwkAvailableLanguage.lang) && this.downloadRequired == vexFwkAvailableLanguage.downloadRequired;
    }

    public final boolean getDownloadRequired() {
        return this.downloadRequired;
    }

    public final String getLang() {
        return this.lang;
    }

    public int hashCode() {
        return Boolean.hashCode(this.downloadRequired) + (this.lang.hashCode() * 31);
    }

    public String toString() {
        return "VexFwkAvailableLanguage(lang=" + this.lang + ", downloadRequired=" + this.downloadRequired + ")";
    }
}
