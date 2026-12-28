package com.samsung.android.app.smartcapture.solution.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/TranslationConfig;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TranslationConfig {

    /* JADX INFO: renamed from: a */
    public final int f16762a;

    /* JADX INFO: renamed from: b */
    public final float f16763b;

    public TranslationConfig(int i11, float f11) {
        this.f16762a = i11;
        this.f16763b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslationConfig)) {
            return false;
        }
        TranslationConfig translationConfig = (TranslationConfig) obj;
        return this.f16762a == translationConfig.f16762a && Float.compare(this.f16763b, translationConfig.f16763b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f16763b) + (Integer.hashCode(this.f16762a) * 31);
    }

    public final String toString() {
        return "TranslationConfig(minimumCharacterCount=" + this.f16762a + ", foreignLanguageRatioThreshold=" + this.f16763b + ")";
    }
}
