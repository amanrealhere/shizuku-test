package com.samsung.android.vexfwk.imagetranslation;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguageInfo;", "", "onDeviceLangCode", "", "langPackCode", "displayLangCode", "supportOnDevice", "", ScpmApiContract.Key.PACKAGE_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getOnDeviceLangCode", "()Ljava/lang/String;", "getLangPackCode", "getDisplayLangCode", "getSupportOnDevice", "()Z", "getPackageName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkLanguageInfo {
    private final String displayLangCode;
    private final String langPackCode;
    private final String onDeviceLangCode;
    private final String packageName;
    private final boolean supportOnDevice;

    public VexFwkLanguageInfo(String onDeviceLangCode, String langPackCode, String displayLangCode, boolean z9, String packageName) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
        AbstractC6405j.m14278f(langPackCode, "langPackCode");
        AbstractC6405j.m14278f(displayLangCode, "displayLangCode");
        AbstractC6405j.m14278f(packageName, "packageName");
        this.onDeviceLangCode = onDeviceLangCode;
        this.langPackCode = langPackCode;
        this.displayLangCode = displayLangCode;
        this.supportOnDevice = z9;
        this.packageName = packageName;
    }

    public static /* synthetic */ VexFwkLanguageInfo copy$default(VexFwkLanguageInfo vexFwkLanguageInfo, String str, String str2, String str3, boolean z9, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vexFwkLanguageInfo.onDeviceLangCode;
        }
        if ((i11 & 2) != 0) {
            str2 = vexFwkLanguageInfo.langPackCode;
        }
        if ((i11 & 4) != 0) {
            str3 = vexFwkLanguageInfo.displayLangCode;
        }
        if ((i11 & 8) != 0) {
            z9 = vexFwkLanguageInfo.supportOnDevice;
        }
        if ((i11 & 16) != 0) {
            str4 = vexFwkLanguageInfo.packageName;
        }
        String str5 = str4;
        String str6 = str3;
        return vexFwkLanguageInfo.copy(str, str2, str6, z9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOnDeviceLangCode() {
        return this.onDeviceLangCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLangPackCode() {
        return this.langPackCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayLangCode() {
        return this.displayLangCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportOnDevice() {
        return this.supportOnDevice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final VexFwkLanguageInfo copy(String onDeviceLangCode, String langPackCode, String displayLangCode, boolean supportOnDevice, String packageName) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
        AbstractC6405j.m14278f(langPackCode, "langPackCode");
        AbstractC6405j.m14278f(displayLangCode, "displayLangCode");
        AbstractC6405j.m14278f(packageName, "packageName");
        return new VexFwkLanguageInfo(onDeviceLangCode, langPackCode, displayLangCode, supportOnDevice, packageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkLanguageInfo)) {
            return false;
        }
        VexFwkLanguageInfo vexFwkLanguageInfo = (VexFwkLanguageInfo) other;
        return AbstractC6405j.m14274b(this.onDeviceLangCode, vexFwkLanguageInfo.onDeviceLangCode) && AbstractC6405j.m14274b(this.langPackCode, vexFwkLanguageInfo.langPackCode) && AbstractC6405j.m14274b(this.displayLangCode, vexFwkLanguageInfo.displayLangCode) && this.supportOnDevice == vexFwkLanguageInfo.supportOnDevice && AbstractC6405j.m14274b(this.packageName, vexFwkLanguageInfo.packageName);
    }

    public final String getDisplayLangCode() {
        return this.displayLangCode;
    }

    public final String getLangPackCode() {
        return this.langPackCode;
    }

    public final String getOnDeviceLangCode() {
        return this.onDeviceLangCode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getSupportOnDevice() {
        return this.supportOnDevice;
    }

    public int hashCode() {
        return this.packageName.hashCode() + AbstractC0073a.m151c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.onDeviceLangCode.hashCode() * 31, 31, this.langPackCode), 31, this.displayLangCode), 31, this.supportOnDevice);
    }

    public String toString() {
        String str = this.onDeviceLangCode;
        String str2 = this.langPackCode;
        String str3 = this.displayLangCode;
        boolean z9 = this.supportOnDevice;
        String str4 = this.packageName;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("VexFwkLanguageInfo(onDeviceLangCode=", str, ", langPackCode=", str2, ", displayLangCode=");
        sbM17555p.append(str3);
        sbM17555p.append(", supportOnDevice=");
        sbM17555p.append(z9);
        sbM17555p.append(", packageName=");
        return AbstractC0073a.m167s(sbM17555p, str4, ")");
    }
}
