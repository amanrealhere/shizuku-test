package com.bumptech.glide.load;

import p237j8.AbstractC6116a;

/* JADX INFO: loaded from: classes.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    UNKNOWN(false);

    private final boolean hasAlpha;

    ImageHeaderParser$ImageType(boolean z9) {
        this.hasAlpha = z9;
    }

    public boolean hasAlpha() {
        return this.hasAlpha;
    }

    public boolean isWebp() {
        int i11 = AbstractC6116a.f27224a[ordinal()];
        return i11 == 1 || i11 == 2 || i11 == 3;
    }
}
