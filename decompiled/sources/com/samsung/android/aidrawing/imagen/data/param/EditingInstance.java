package com.samsung.android.aidrawing.imagen.data.param;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/EditingInstance;", "", "prompt", "", "image", "Lcom/samsung/android/aidrawing/imagen/data/param/Image;", ImageConst.PARAM_MODE_WALLPAPER_MASK, "Lcom/samsung/android/aidrawing/imagen/data/param/Mask;", "<init>", "(Ljava/lang/String;Lcom/samsung/android/aidrawing/imagen/data/param/Image;Lcom/samsung/android/aidrawing/imagen/data/param/Mask;)V", "getPrompt", "()Ljava/lang/String;", "getImage", "()Lcom/samsung/android/aidrawing/imagen/data/param/Image;", "getMask", "()Lcom/samsung/android/aidrawing/imagen/data/param/Mask;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EditingInstance {

    @InterfaceC0241b("image")
    private final Image image;

    @InterfaceC0241b(ImageConst.PARAM_MODE_WALLPAPER_MASK)
    private final Mask mask;

    @InterfaceC0241b("prompt")
    private final String prompt;

    public EditingInstance(String prompt, Image image, Mask mask) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(mask, "mask");
        this.prompt = prompt;
        this.image = image;
        this.mask = mask;
    }

    public static /* synthetic */ EditingInstance copy$default(EditingInstance editingInstance, String str, Image image, Mask mask, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = editingInstance.prompt;
        }
        if ((i11 & 2) != 0) {
            image = editingInstance.image;
        }
        if ((i11 & 4) != 0) {
            mask = editingInstance.mask;
        }
        return editingInstance.copy(str, image, mask);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Mask getMask() {
        return this.mask;
    }

    public final EditingInstance copy(String prompt, Image image, Mask mask) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(mask, "mask");
        return new EditingInstance(prompt, image, mask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditingInstance)) {
            return false;
        }
        EditingInstance editingInstance = (EditingInstance) other;
        return AbstractC6405j.m14274b(this.prompt, editingInstance.prompt) && AbstractC6405j.m14274b(this.image, editingInstance.image) && AbstractC6405j.m14274b(this.mask, editingInstance.mask);
    }

    public final Image getImage() {
        return this.image;
    }

    public final Mask getMask() {
        return this.mask;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public int hashCode() {
        return this.mask.hashCode() + ((this.image.hashCode() + (this.prompt.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "EditingInstance(prompt=" + this.prompt + ", image=" + this.image + ", mask=" + this.mask + ")";
    }
}
