package com.samsung.android.aidrawing.imagen.data.resultdto;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiCandidate;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiUsageData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/resultdto/GeminiResultDto;", "", "candidates", "", "Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiCandidate;", "usageMetadata", "Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiUsageData;", "<init>", "(Ljava/util/List;Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiUsageData;)V", "getCandidates", "()Ljava/util/List;", "getUsageMetadata", "()Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiUsageData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GeminiResultDto {

    @InterfaceC0241b("candidates")
    private final List<GeminiCandidate> candidates;

    @InterfaceC0241b("usageMetadata")
    private final GeminiUsageData usageMetadata;

    public GeminiResultDto(List<GeminiCandidate> candidates, GeminiUsageData usageMetadata) {
        AbstractC6405j.m14278f(candidates, "candidates");
        AbstractC6405j.m14278f(usageMetadata, "usageMetadata");
        this.candidates = candidates;
        this.usageMetadata = usageMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeminiResultDto copy$default(GeminiResultDto geminiResultDto, List list, GeminiUsageData geminiUsageData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = geminiResultDto.candidates;
        }
        if ((i11 & 2) != 0) {
            geminiUsageData = geminiResultDto.usageMetadata;
        }
        return geminiResultDto.copy(list, geminiUsageData);
    }

    public final List<GeminiCandidate> component1() {
        return this.candidates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeminiUsageData getUsageMetadata() {
        return this.usageMetadata;
    }

    public final GeminiResultDto copy(List<GeminiCandidate> candidates, GeminiUsageData usageMetadata) {
        AbstractC6405j.m14278f(candidates, "candidates");
        AbstractC6405j.m14278f(usageMetadata, "usageMetadata");
        return new GeminiResultDto(candidates, usageMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeminiResultDto)) {
            return false;
        }
        GeminiResultDto geminiResultDto = (GeminiResultDto) other;
        return AbstractC6405j.m14274b(this.candidates, geminiResultDto.candidates) && AbstractC6405j.m14274b(this.usageMetadata, geminiResultDto.usageMetadata);
    }

    public final List<GeminiCandidate> getCandidates() {
        return this.candidates;
    }

    public final GeminiUsageData getUsageMetadata() {
        return this.usageMetadata;
    }

    public int hashCode() {
        return this.usageMetadata.hashCode() + (this.candidates.hashCode() * 31);
    }

    public String toString() {
        return "GeminiResultDto(candidates=" + this.candidates + ", usageMetadata=" + this.usageMetadata + ")";
    }
}
