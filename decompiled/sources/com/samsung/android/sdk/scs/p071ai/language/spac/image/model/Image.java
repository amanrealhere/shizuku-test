package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import android.os.ParcelFileDescriptor;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class Image {
    private final String b64Json;
    private final ParcelFileDescriptor file;
    private final String revisedPrompt;
    private final String url;

    public static final class Builder {
        private String b64;
        private ParcelFileDescriptor file;
        private String prompt;
        private String url;

        public Builder b64Json(String str) {
            this.b64 = str;
            return this;
        }

        public Image build() {
            return new Image(this, 0);
        }

        public Builder file(ParcelFileDescriptor parcelFileDescriptor) {
            this.file = parcelFileDescriptor;
            return this;
        }

        public Builder revisedPrompt(String str) {
            this.prompt = str;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }
    }

    public /* synthetic */ Image(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<String> b64Json() {
        return Optional.ofNullable(this.b64Json);
    }

    public Optional<ParcelFileDescriptor> file() {
        return Optional.ofNullable(this.file);
    }

    public Optional<String> revisedPrompt() {
        return Optional.ofNullable(this.revisedPrompt);
    }

    public Optional<String> url() {
        return Optional.ofNullable(this.url);
    }

    private Image(Builder builder) {
        this.url = builder.url;
        this.b64Json = builder.b64;
        this.revisedPrompt = builder.prompt;
        this.file = builder.file;
    }
}
