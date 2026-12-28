package com.samsung.android.app.sdk.deepsky.textextraction.languagepack;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo;", "", "languageInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$LanguageInfo;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$LanguageInfo;)V", "getLanguageInfo", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$LanguageInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LanguageInfo", "SupportLanguage", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ScsLanguageInfo {

    @InterfaceC0241b("translateSupportLanguageInfo")
    private final LanguageInfo languageInfo;

    @Keep
    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$LanguageInfo;", "", "supportLanguages", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$SupportLanguage;", "<init>", "(Ljava/util/List;)V", "getSupportLanguages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class LanguageInfo {

        @InterfaceC0241b("default")
        private final List<SupportLanguage> supportLanguages;

        public LanguageInfo(List<SupportLanguage> supportLanguages) {
            AbstractC6405j.m14278f(supportLanguages, "supportLanguages");
            this.supportLanguages = supportLanguages;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LanguageInfo copy$default(LanguageInfo languageInfo, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = languageInfo.supportLanguages;
            }
            return languageInfo.copy(list);
        }

        public final List<SupportLanguage> component1() {
            return this.supportLanguages;
        }

        public final LanguageInfo copy(List<SupportLanguage> supportLanguages) {
            AbstractC6405j.m14278f(supportLanguages, "supportLanguages");
            return new LanguageInfo(supportLanguages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LanguageInfo) && AbstractC6405j.m14274b(this.supportLanguages, ((LanguageInfo) other).supportLanguages);
        }

        public final List<SupportLanguage> getSupportLanguages() {
            return this.supportLanguages;
        }

        public int hashCode() {
            return this.supportLanguages.hashCode();
        }

        public String toString() {
            return AbstractC8471a.m17549j("LanguageInfo(supportLanguages=", ")", this.supportLanguages);
        }
    }

    @Keep
    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/ScsLanguageInfo$SupportLanguage;", "", "displayLangCode", "", "langPackCode", "onDeviceLangCode", "serverLangCode", "supportOnDevice", "", ScpmApiContract.Key.PACKAGE_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDisplayLangCode", "()Ljava/lang/String;", "getLangPackCode", "getOnDeviceLangCode", "getServerLangCode", "getSupportOnDevice", "()Z", "getPackageName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class SupportLanguage {

        @InterfaceC0241b("displayLangCode")
        private final String displayLangCode;

        @InterfaceC0241b("langpackCode")
        private final String langPackCode;

        @InterfaceC0241b("ondeviceLangCode")
        private final String onDeviceLangCode;

        @InterfaceC0241b(ScpmApiContract.Key.PACKAGE_NAME)
        private final String packageName;

        @InterfaceC0241b("serverLangCode")
        private final String serverLangCode;

        @InterfaceC0241b("supportOndevice")
        private final boolean supportOnDevice;

        public SupportLanguage(String displayLangCode, String langPackCode, String onDeviceLangCode, String serverLangCode, boolean z9, String packageName) {
            AbstractC6405j.m14278f(displayLangCode, "displayLangCode");
            AbstractC6405j.m14278f(langPackCode, "langPackCode");
            AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
            AbstractC6405j.m14278f(serverLangCode, "serverLangCode");
            AbstractC6405j.m14278f(packageName, "packageName");
            this.displayLangCode = displayLangCode;
            this.langPackCode = langPackCode;
            this.onDeviceLangCode = onDeviceLangCode;
            this.serverLangCode = serverLangCode;
            this.supportOnDevice = z9;
            this.packageName = packageName;
        }

        public static /* synthetic */ SupportLanguage copy$default(SupportLanguage supportLanguage, String str, String str2, String str3, String str4, boolean z9, String str5, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = supportLanguage.displayLangCode;
            }
            if ((i11 & 2) != 0) {
                str2 = supportLanguage.langPackCode;
            }
            if ((i11 & 4) != 0) {
                str3 = supportLanguage.onDeviceLangCode;
            }
            if ((i11 & 8) != 0) {
                str4 = supportLanguage.serverLangCode;
            }
            if ((i11 & 16) != 0) {
                z9 = supportLanguage.supportOnDevice;
            }
            if ((i11 & 32) != 0) {
                str5 = supportLanguage.packageName;
            }
            boolean z11 = z9;
            String str6 = str5;
            return supportLanguage.copy(str, str2, str3, str4, z11, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayLangCode() {
            return this.displayLangCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLangPackCode() {
            return this.langPackCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOnDeviceLangCode() {
            return this.onDeviceLangCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getServerLangCode() {
            return this.serverLangCode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getSupportOnDevice() {
            return this.supportOnDevice;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final SupportLanguage copy(String displayLangCode, String langPackCode, String onDeviceLangCode, String serverLangCode, boolean supportOnDevice, String packageName) {
            AbstractC6405j.m14278f(displayLangCode, "displayLangCode");
            AbstractC6405j.m14278f(langPackCode, "langPackCode");
            AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
            AbstractC6405j.m14278f(serverLangCode, "serverLangCode");
            AbstractC6405j.m14278f(packageName, "packageName");
            return new SupportLanguage(displayLangCode, langPackCode, onDeviceLangCode, serverLangCode, supportOnDevice, packageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SupportLanguage)) {
                return false;
            }
            SupportLanguage supportLanguage = (SupportLanguage) other;
            return AbstractC6405j.m14274b(this.displayLangCode, supportLanguage.displayLangCode) && AbstractC6405j.m14274b(this.langPackCode, supportLanguage.langPackCode) && AbstractC6405j.m14274b(this.onDeviceLangCode, supportLanguage.onDeviceLangCode) && AbstractC6405j.m14274b(this.serverLangCode, supportLanguage.serverLangCode) && this.supportOnDevice == supportLanguage.supportOnDevice && AbstractC6405j.m14274b(this.packageName, supportLanguage.packageName);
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

        public final String getServerLangCode() {
            return this.serverLangCode;
        }

        public final boolean getSupportOnDevice() {
            return this.supportOnDevice;
        }

        public int hashCode() {
            return this.packageName.hashCode() + AbstractC0073a.m151c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.displayLangCode.hashCode() * 31, 31, this.langPackCode), 31, this.onDeviceLangCode), 31, this.serverLangCode), 31, this.supportOnDevice);
        }

        public String toString() {
            String str = this.displayLangCode;
            String str2 = this.langPackCode;
            String str3 = this.onDeviceLangCode;
            String str4 = this.serverLangCode;
            boolean z9 = this.supportOnDevice;
            String str5 = this.packageName;
            StringBuilder sbM17555p = AbstractC8471a.m17555p("SupportLanguage(displayLangCode=", str, ", langPackCode=", str2, ", onDeviceLangCode=");
            AbstractC0073a.m146B(sbM17555p, str3, ", serverLangCode=", str4, ", supportOnDevice=");
            sbM17555p.append(z9);
            sbM17555p.append(", packageName=");
            sbM17555p.append(str5);
            sbM17555p.append(")");
            return sbM17555p.toString();
        }
    }

    public ScsLanguageInfo(LanguageInfo languageInfo) {
        AbstractC6405j.m14278f(languageInfo, "languageInfo");
        this.languageInfo = languageInfo;
    }

    public static /* synthetic */ ScsLanguageInfo copy$default(ScsLanguageInfo scsLanguageInfo, LanguageInfo languageInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            languageInfo = scsLanguageInfo.languageInfo;
        }
        return scsLanguageInfo.copy(languageInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LanguageInfo getLanguageInfo() {
        return this.languageInfo;
    }

    public final ScsLanguageInfo copy(LanguageInfo languageInfo) {
        AbstractC6405j.m14278f(languageInfo, "languageInfo");
        return new ScsLanguageInfo(languageInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScsLanguageInfo) && AbstractC6405j.m14274b(this.languageInfo, ((ScsLanguageInfo) other).languageInfo);
    }

    public final LanguageInfo getLanguageInfo() {
        return this.languageInfo;
    }

    public int hashCode() {
        return this.languageInfo.hashCode();
    }

    public String toString() {
        return "ScsLanguageInfo(languageInfo=" + this.languageInfo + ")";
    }
}
