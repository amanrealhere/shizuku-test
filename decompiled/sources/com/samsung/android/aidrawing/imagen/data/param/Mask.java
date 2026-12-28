package com.samsung.android.aidrawing.imagen.data.param;

import ad.InterfaceC0241b;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/param/Mask;", "", "image", "Lcom/samsung/android/aidrawing/imagen/data/param/Image;", "<init>", "(Lcom/samsung/android/aidrawing/imagen/data/param/Image;)V", "getImage", "()Lcom/samsung/android/aidrawing/imagen/data/param/Image;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Mask {

    @InterfaceC0241b("image")
    private final Image image;

    public Mask(Image image) {
        AbstractC6405j.m14278f(image, "image");
        this.image = image;
    }

    public static /* synthetic */ Mask copy$default(Mask mask, Image image, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            image = mask.image;
        }
        return mask.copy(image);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    public final Mask copy(Image image) {
        AbstractC6405j.m14278f(image, "image");
        return new Mask(image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Mask) && AbstractC6405j.m14274b(this.image, ((Mask) other).image);
    }

    public final Image getImage() {
        return this.image;
    }

    public int hashCode() {
        return this.image.hashCode();
    }

    public String toString() {
        return "Mask(image=" + this.image + ")";
    }
}
