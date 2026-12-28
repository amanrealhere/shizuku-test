package com.samsung.android.aidrawing.imagen.data.param.gemini;

import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiConfig;", "", "temperature", "", "topP", "", TextConst.KEY_PARAM_TOP_K, "candidateCount", "maxOutputTokens", "<init>", "(FIIII)V", "getTemperature", "()F", "getTopP", "()I", "getTopK", "getCandidateCount", "getMaxOutputTokens", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GeminiConfig {
    private final int candidateCount;
    private final int maxOutputTokens;
    private final float temperature;
    private final int topK;
    private final int topP;

    public GeminiConfig() {
        this(0.0f, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ GeminiConfig copy$default(GeminiConfig geminiConfig, float f11, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            f11 = geminiConfig.temperature;
        }
        if ((i15 & 2) != 0) {
            i11 = geminiConfig.topP;
        }
        if ((i15 & 4) != 0) {
            i12 = geminiConfig.topK;
        }
        if ((i15 & 8) != 0) {
            i13 = geminiConfig.candidateCount;
        }
        if ((i15 & 16) != 0) {
            i14 = geminiConfig.maxOutputTokens;
        }
        int i16 = i14;
        int i17 = i12;
        return geminiConfig.copy(f11, i11, i17, i13, i16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTopP() {
        return this.topP;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTopK() {
        return this.topK;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCandidateCount() {
        return this.candidateCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final GeminiConfig copy(float temperature, int topP, int topK, int candidateCount, int maxOutputTokens) {
        return new GeminiConfig(temperature, topP, topK, candidateCount, maxOutputTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeminiConfig)) {
            return false;
        }
        GeminiConfig geminiConfig = (GeminiConfig) other;
        return Float.compare(this.temperature, geminiConfig.temperature) == 0 && this.topP == geminiConfig.topP && this.topK == geminiConfig.topK && this.candidateCount == geminiConfig.candidateCount && this.maxOutputTokens == geminiConfig.maxOutputTokens;
    }

    public final int getCandidateCount() {
        return this.candidateCount;
    }

    public final int getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final int getTopK() {
        return this.topK;
    }

    public final int getTopP() {
        return this.topP;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxOutputTokens) + AbstractC2834b.m8485b(this.candidateCount, AbstractC2834b.m8485b(this.topK, AbstractC2834b.m8485b(this.topP, Float.hashCode(this.temperature) * 31, 31), 31), 31);
    }

    public String toString() {
        float f11 = this.temperature;
        int i11 = this.topP;
        int i12 = this.topK;
        int i13 = this.candidateCount;
        int i14 = this.maxOutputTokens;
        StringBuilder sb2 = new StringBuilder("GeminiConfig(temperature=");
        sb2.append(f11);
        sb2.append(", topP=");
        sb2.append(i11);
        sb2.append(", topK=");
        AbstractC6317a.m14178v(sb2, i12, ", candidateCount=", i13, ", maxOutputTokens=");
        return AbstractC6317a.m14169m(sb2, i14, ")");
    }

    public GeminiConfig(float f11, int i11, int i12, int i13, int i14) {
        this.temperature = f11;
        this.topP = i11;
        this.topK = i12;
        this.candidateCount = i13;
        this.maxOutputTokens = i14;
    }

    public /* synthetic */ GeminiConfig(float f11, int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0.4f : f11, (i15 & 2) != 0 ? 1 : i11, (i15 & 4) != 0 ? 32 : i12, (i15 & 8) != 0 ? 1 : i13, (i15 & 16) != 0 ? 512 : i14);
    }
}
