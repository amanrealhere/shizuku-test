package com.samsung.android.vexfwk.imagetranslation;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "", "languagePackCode", "", "<init>", "(Ljava/lang/String;)V", "getLanguagePackCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkLanguagePackInfo {
    private final String languagePackCode;

    public VexFwkLanguagePackInfo(String languagePackCode) {
        AbstractC6405j.m14278f(languagePackCode, "languagePackCode");
        this.languagePackCode = languagePackCode;
    }

    public static /* synthetic */ VexFwkLanguagePackInfo copy$default(VexFwkLanguagePackInfo vexFwkLanguagePackInfo, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vexFwkLanguagePackInfo.languagePackCode;
        }
        return vexFwkLanguagePackInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguagePackCode() {
        return this.languagePackCode;
    }

    public final VexFwkLanguagePackInfo copy(String languagePackCode) {
        AbstractC6405j.m14278f(languagePackCode, "languagePackCode");
        return new VexFwkLanguagePackInfo(languagePackCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VexFwkLanguagePackInfo) && AbstractC6405j.m14274b(this.languagePackCode, ((VexFwkLanguagePackInfo) other).languagePackCode);
    }

    public final String getLanguagePackCode() {
        return this.languagePackCode;
    }

    public int hashCode() {
        return this.languagePackCode.hashCode();
    }

    public String toString() {
        return AbstractC2834b.m8493j("VexFwkLanguagePackInfo(languagePackCode=", this.languagePackCode, ")");
    }
}
