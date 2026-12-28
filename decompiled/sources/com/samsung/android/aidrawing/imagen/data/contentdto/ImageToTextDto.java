package com.samsung.android.aidrawing.imagen.data.contentdto;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiConfig;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiContent;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiSafety;
import com.samsung.android.app.bixby2.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/contentdto/ImageToTextDto;", "", Constants.BixbyResponse.CONTENTS, "Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiContent;", "safetySettings", "Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiSafety;", "generationConfig", "Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiConfig;", "<init>", "(Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiContent;Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiSafety;Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiConfig;)V", "getContents", "()Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiContent;", "getSafetySettings", "()Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiSafety;", "getGenerationConfig", "()Lcom/samsung/android/aidrawing/imagen/data/param/gemini/GeminiConfig;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ImageToTextDto {

    @InterfaceC0241b(Constants.BixbyResponse.CONTENTS)
    private final GeminiContent contents;

    @InterfaceC0241b("generation_config")
    private final GeminiConfig generationConfig;

    @InterfaceC0241b("safety_settings")
    private final GeminiSafety safetySettings;

    public ImageToTextDto(GeminiContent contents, GeminiSafety safetySettings, GeminiConfig generationConfig) {
        AbstractC6405j.m14278f(contents, "contents");
        AbstractC6405j.m14278f(safetySettings, "safetySettings");
        AbstractC6405j.m14278f(generationConfig, "generationConfig");
        this.contents = contents;
        this.safetySettings = safetySettings;
        this.generationConfig = generationConfig;
    }

    public static /* synthetic */ ImageToTextDto copy$default(ImageToTextDto imageToTextDto, GeminiContent geminiContent, GeminiSafety geminiSafety, GeminiConfig geminiConfig, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            geminiContent = imageToTextDto.contents;
        }
        if ((i11 & 2) != 0) {
            geminiSafety = imageToTextDto.safetySettings;
        }
        if ((i11 & 4) != 0) {
            geminiConfig = imageToTextDto.generationConfig;
        }
        return imageToTextDto.copy(geminiContent, geminiSafety, geminiConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeminiContent getContents() {
        return this.contents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GeminiSafety getSafetySettings() {
        return this.safetySettings;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeminiConfig getGenerationConfig() {
        return this.generationConfig;
    }

    public final ImageToTextDto copy(GeminiContent contents, GeminiSafety safetySettings, GeminiConfig generationConfig) {
        AbstractC6405j.m14278f(contents, "contents");
        AbstractC6405j.m14278f(safetySettings, "safetySettings");
        AbstractC6405j.m14278f(generationConfig, "generationConfig");
        return new ImageToTextDto(contents, safetySettings, generationConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageToTextDto)) {
            return false;
        }
        ImageToTextDto imageToTextDto = (ImageToTextDto) other;
        return AbstractC6405j.m14274b(this.contents, imageToTextDto.contents) && AbstractC6405j.m14274b(this.safetySettings, imageToTextDto.safetySettings) && AbstractC6405j.m14274b(this.generationConfig, imageToTextDto.generationConfig);
    }

    public final GeminiContent getContents() {
        return this.contents;
    }

    public final GeminiConfig getGenerationConfig() {
        return this.generationConfig;
    }

    public final GeminiSafety getSafetySettings() {
        return this.safetySettings;
    }

    public int hashCode() {
        return this.generationConfig.hashCode() + ((this.safetySettings.hashCode() + (this.contents.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ImageToTextDto(contents=" + this.contents + ", safetySettings=" + this.safetySettings + ", generationConfig=" + this.generationConfig + ")";
    }
}
