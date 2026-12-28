package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import android.os.ParcelFileDescriptor;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageData {
    private final String base64;
    private final ParcelFileDescriptor file;
    private final String mimeType;

    public static final class Builder {
        private String base64;
        private ParcelFileDescriptor file;
        private String mimeType;

        public ImageData build() {
            return new ImageData(this, 0);
        }

        public Builder bytesBase64Encoded(String str) {
            this.base64 = str;
            return this;
        }

        public Builder file(ParcelFileDescriptor parcelFileDescriptor, String str) {
            this.file = parcelFileDescriptor;
            this.mimeType = str;
            return this;
        }

        public Builder mimeType(String str) {
            this.mimeType = str;
            return this;
        }
    }

    public /* synthetic */ ImageData(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String bytesBase64Encoded() {
        return this.base64;
    }

    public Optional<ParcelFileDescriptor> file() {
        return Optional.ofNullable(this.file);
    }

    public String mimeType() {
        return this.mimeType;
    }

    private ImageData(Builder builder) {
        if (builder.base64 == null && builder.file == null) {
            throw new IllegalStateException("image data is required");
        }
        this.base64 = builder.base64;
        this.file = builder.file;
        this.mimeType = SpacValues.requiredText(builder.mimeType, "mimeType");
    }
}
