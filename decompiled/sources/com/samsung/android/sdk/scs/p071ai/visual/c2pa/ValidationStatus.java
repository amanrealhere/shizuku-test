package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/ValidationStatus;", "", "code", "", "url", "explanation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getUrl", "getExplanation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ValidationStatus {
    private final String code;
    private final String explanation;
    private final String url;

    public ValidationStatus(String str, String str2, String str3) {
        this.code = str;
        this.url = str2;
        this.explanation = str3;
    }

    public static /* synthetic */ ValidationStatus copy$default(ValidationStatus validationStatus, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = validationStatus.code;
        }
        if ((i11 & 2) != 0) {
            str2 = validationStatus.url;
        }
        if ((i11 & 4) != 0) {
            str3 = validationStatus.explanation;
        }
        return validationStatus.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public final ValidationStatus copy(String code, String url, String explanation) {
        return new ValidationStatus(code, url, explanation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationStatus)) {
            return false;
        }
        ValidationStatus validationStatus = (ValidationStatus) other;
        return AbstractC6405j.m14274b(this.code, validationStatus.code) && AbstractC6405j.m14274b(this.url, validationStatus.url) && AbstractC6405j.m14274b(this.explanation, validationStatus.explanation);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getExplanation() {
        return this.explanation;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.explanation;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.url;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("ValidationStatus(code=", str, ", url=", str2, ", explanation="), this.explanation, ")");
    }
}
