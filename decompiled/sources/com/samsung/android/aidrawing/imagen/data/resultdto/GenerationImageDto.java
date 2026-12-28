package com.samsung.android.aidrawing.imagen.data.resultdto;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.aidrawing.imagen.data.param.Prediction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/resultdto/GenerationImageDto;", "", "predictions", "", "Lcom/samsung/android/aidrawing/imagen/data/param/Prediction;", "<init>", "(Ljava/util/List;)V", "getPredictions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GenerationImageDto {

    @InterfaceC0241b("predictions")
    private final List<Prediction> predictions;

    public GenerationImageDto(List<Prediction> predictions) {
        AbstractC6405j.m14278f(predictions, "predictions");
        this.predictions = predictions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerationImageDto copy$default(GenerationImageDto generationImageDto, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = generationImageDto.predictions;
        }
        return generationImageDto.copy(list);
    }

    public final List<Prediction> component1() {
        return this.predictions;
    }

    public final GenerationImageDto copy(List<Prediction> predictions) {
        AbstractC6405j.m14278f(predictions, "predictions");
        return new GenerationImageDto(predictions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GenerationImageDto) && AbstractC6405j.m14274b(this.predictions, ((GenerationImageDto) other).predictions);
    }

    public final List<Prediction> getPredictions() {
        return this.predictions;
    }

    public int hashCode() {
        return this.predictions.hashCode();
    }

    public String toString() {
        return AbstractC8471a.m17549j("GenerationImageDto(predictions=", ")", this.predictions);
    }
}
