package com.samsung.android.aidrawing.imagen.data.param.gemini;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiUsageData;", "", "promptTokenCount", "", "candidatesTokenCount", "totalTokenCount", "<init>", "(III)V", "getPromptTokenCount", "()I", "getCandidatesTokenCount", "getTotalTokenCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GeminiUsageData {

    @InterfaceC0241b("candidatesTokenCount")
    private final int candidatesTokenCount;

    @InterfaceC0241b("promptTokenCount")
    private final int promptTokenCount;

    @InterfaceC0241b("totalTokenCount")
    private final int totalTokenCount;

    public GeminiUsageData(int i11, int i12, int i13) {
        this.promptTokenCount = i11;
        this.candidatesTokenCount = i12;
        this.totalTokenCount = i13;
    }

    public static /* synthetic */ GeminiUsageData copy$default(GeminiUsageData geminiUsageData, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = geminiUsageData.promptTokenCount;
        }
        if ((i14 & 2) != 0) {
            i12 = geminiUsageData.candidatesTokenCount;
        }
        if ((i14 & 4) != 0) {
            i13 = geminiUsageData.totalTokenCount;
        }
        return geminiUsageData.copy(i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPromptTokenCount() {
        return this.promptTokenCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCandidatesTokenCount() {
        return this.candidatesTokenCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalTokenCount() {
        return this.totalTokenCount;
    }

    public final GeminiUsageData copy(int promptTokenCount, int candidatesTokenCount, int totalTokenCount) {
        return new GeminiUsageData(promptTokenCount, candidatesTokenCount, totalTokenCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeminiUsageData)) {
            return false;
        }
        GeminiUsageData geminiUsageData = (GeminiUsageData) other;
        return this.promptTokenCount == geminiUsageData.promptTokenCount && this.candidatesTokenCount == geminiUsageData.candidatesTokenCount && this.totalTokenCount == geminiUsageData.totalTokenCount;
    }

    public final int getCandidatesTokenCount() {
        return this.candidatesTokenCount;
    }

    public final int getPromptTokenCount() {
        return this.promptTokenCount;
    }

    public final int getTotalTokenCount() {
        return this.totalTokenCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalTokenCount) + AbstractC2834b.m8485b(this.candidatesTokenCount, Integer.hashCode(this.promptTokenCount) * 31, 31);
    }

    public String toString() {
        int i11 = this.promptTokenCount;
        int i12 = this.candidatesTokenCount;
        return AbstractC6317a.m14169m(AbstractC2834b.m8502s("GeminiUsageData(promptTokenCount=", ", candidatesTokenCount=", ", totalTokenCount=", i11, i12), this.totalTokenCount, ")");
    }
}
