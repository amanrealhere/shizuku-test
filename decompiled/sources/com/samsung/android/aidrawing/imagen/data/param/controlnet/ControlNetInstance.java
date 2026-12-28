package com.samsung.android.aidrawing.imagen.data.param.controlnet;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.aidrawing.imagen.data.param.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/controlnet/ControlNetInstance;", "", "prompt", "", "image", "Lcom/samsung/android/aidrawing/imagen/data/param/Image;", "<init>", "(Ljava/lang/String;Lcom/samsung/android/aidrawing/imagen/data/param/Image;)V", "getPrompt", "()Ljava/lang/String;", "getImage", "()Lcom/samsung/android/aidrawing/imagen/data/param/Image;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ControlNetInstance {

    @InterfaceC0241b("image")
    private final Image image;

    @InterfaceC0241b("prompt")
    private final String prompt;

    public ControlNetInstance(String prompt, Image image) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(image, "image");
        this.prompt = prompt;
        this.image = image;
    }

    public static /* synthetic */ ControlNetInstance copy$default(ControlNetInstance controlNetInstance, String str, Image image, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = controlNetInstance.prompt;
        }
        if ((i11 & 2) != 0) {
            image = controlNetInstance.image;
        }
        return controlNetInstance.copy(str, image);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    public final ControlNetInstance copy(String prompt, Image image) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(image, "image");
        return new ControlNetInstance(prompt, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControlNetInstance)) {
            return false;
        }
        ControlNetInstance controlNetInstance = (ControlNetInstance) other;
        return AbstractC6405j.m14274b(this.prompt, controlNetInstance.prompt) && AbstractC6405j.m14274b(this.image, controlNetInstance.image);
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public int hashCode() {
        return this.image.hashCode() + (this.prompt.hashCode() * 31);
    }

    public String toString() {
        return "ControlNetInstance(prompt=" + this.prompt + ", image=" + this.image + ")";
    }
}
