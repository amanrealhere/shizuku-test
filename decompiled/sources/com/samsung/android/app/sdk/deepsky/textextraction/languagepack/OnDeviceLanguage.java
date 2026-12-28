package com.samsung.android.app.sdk.deepsky.textextraction.languagepack;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\b\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001b\u0010\r¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "", "", "code", "langPackCode", "displayLangCode", "name", "", "isDownloadable", ScpmApiContract.Key.PACKAGE_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getLangPackCode", "getDisplayLangCode", "getName", "Z", "()Z", "getPackageName", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class OnDeviceLanguage {
    private final String code;
    private final String displayLangCode;
    private final boolean isDownloadable;
    private final String langPackCode;
    private final String name;
    private final String packageName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: EN */
    private static final OnDeviceLanguage f9934EN = new OnDeviceLanguage("en", "", "en", null, false, null, 40, null);
    private static final OnDeviceLanguage AUTO = new OnDeviceLanguage("Auto", "", "auto", null, false, null, 40, null);

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage$Companion;", "", "<init>", "()V", "EN", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "getEN", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "AUTO", "getAUTO", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OnDeviceLanguage getAUTO() {
            return OnDeviceLanguage.AUTO;
        }

        public final OnDeviceLanguage getEN() {
            return OnDeviceLanguage.f9934EN;
        }

        private Companion() {
        }
    }

    public OnDeviceLanguage(String code, String langPackCode, String displayLangCode, String name, boolean z9, String packageName) {
        AbstractC6405j.m14278f(code, "code");
        AbstractC6405j.m14278f(langPackCode, "langPackCode");
        AbstractC6405j.m14278f(displayLangCode, "displayLangCode");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(packageName, "packageName");
        this.code = code;
        this.langPackCode = langPackCode;
        this.displayLangCode = displayLangCode;
        this.name = name;
        this.isDownloadable = z9;
        this.packageName = packageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDeviceLanguage)) {
            return false;
        }
        OnDeviceLanguage onDeviceLanguage = (OnDeviceLanguage) other;
        return AbstractC6405j.m14274b(this.code, onDeviceLanguage.code) && AbstractC6405j.m14274b(this.langPackCode, onDeviceLanguage.langPackCode) && AbstractC6405j.m14274b(this.displayLangCode, onDeviceLanguage.displayLangCode) && AbstractC6405j.m14274b(this.name, onDeviceLanguage.name) && this.isDownloadable == onDeviceLanguage.isDownloadable && AbstractC6405j.m14274b(this.packageName, onDeviceLanguage.packageName);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDisplayLangCode() {
        return this.displayLangCode;
    }

    public final String getLangPackCode() {
        return this.langPackCode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return this.packageName.hashCode() + AbstractC0073a.m151c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.code.hashCode() * 31, 31, this.langPackCode), 31, this.displayLangCode), 31, this.name), 31, this.isDownloadable);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.langPackCode;
        String str3 = this.displayLangCode;
        String str4 = this.name;
        boolean z9 = this.isDownloadable;
        String str5 = this.packageName;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("OnDeviceLanguage(code=", str, ", langPackCode=", str2, ", displayLangCode=");
        AbstractC0073a.m146B(sbM17555p, str3, ", name=", str4, ", isDownloadable=");
        sbM17555p.append(z9);
        sbM17555p.append(", packageName=");
        sbM17555p.append(str5);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OnDeviceLanguage(String str, String str2, String str3, String str4, boolean z9, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i11 & 4) != 0 ? str2 : str3;
        if ((i11 & 8) != 0) {
            str4 = str.toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(str4, "toUpperCase(...)");
        }
        if ((i11 & 16) != 0) {
            z9 = str2.length() > 0;
        }
        this(str, str2, str3, str4, z9, (i11 & 32) != 0 ? "" : str5);
    }
}
