package com.samsung.android.aidrawing.imagen.data.param;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/GenerationParams;", "", "sampleCount", "", "sampleImageStyle", "", "<init>", "(ILjava/lang/String;)V", "getSampleCount", "()I", "getSampleImageStyle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GenerationParams {

    @InterfaceC0241b("sampleCount")
    private final int sampleCount;

    @InterfaceC0241b("sampleImageStyle")
    private final String sampleImageStyle;

    public GenerationParams(int i11, String sampleImageStyle) {
        AbstractC6405j.m14278f(sampleImageStyle, "sampleImageStyle");
        this.sampleCount = i11;
        this.sampleImageStyle = sampleImageStyle;
    }

    public static /* synthetic */ GenerationParams copy$default(GenerationParams generationParams, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = generationParams.sampleCount;
        }
        if ((i12 & 2) != 0) {
            str = generationParams.sampleImageStyle;
        }
        return generationParams.copy(i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSampleCount() {
        return this.sampleCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSampleImageStyle() {
        return this.sampleImageStyle;
    }

    public final GenerationParams copy(int sampleCount, String sampleImageStyle) {
        AbstractC6405j.m14278f(sampleImageStyle, "sampleImageStyle");
        return new GenerationParams(sampleCount, sampleImageStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerationParams)) {
            return false;
        }
        GenerationParams generationParams = (GenerationParams) other;
        return this.sampleCount == generationParams.sampleCount && AbstractC6405j.m14274b(this.sampleImageStyle, generationParams.sampleImageStyle);
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public final String getSampleImageStyle() {
        return this.sampleImageStyle;
    }

    public int hashCode() {
        return this.sampleImageStyle.hashCode() + (Integer.hashCode(this.sampleCount) * 31);
    }

    public String toString() {
        return "GenerationParams(sampleCount=" + this.sampleCount + ", sampleImageStyle=" + this.sampleImageStyle + ")";
    }

    public /* synthetic */ GenerationParams(int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? "" : str);
    }
}
