package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import android.os.ParcelFileDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ImagesResponse implements AutoCloseable {
    private final String background;
    private final long created;
    private final List<Image> data;
    private final String outputFormat;
    private final String quality;
    private final String size;
    private final ImageUsage usage;

    public static final class Builder {
        private String background;
        private long created;
        private final List<Image> data = new ArrayList();
        private String format;
        private String quality;
        private String size;
        private ImageUsage usage;

        public Builder addData(Image image) {
            this.data.add(image);
            return this;
        }

        public Builder background(String str) {
            this.background = str;
            return this;
        }

        public ImagesResponse build() {
            return new ImagesResponse(this, 0);
        }

        public Builder created(long j11) {
            this.created = j11;
            return this;
        }

        public Builder data(List<Image> list) {
            this.data.clear();
            if (list != null) {
                this.data.addAll(list);
            }
            return this;
        }

        public Builder outputFormat(String str) {
            this.format = str;
            return this;
        }

        public Builder quality(String str) {
            this.quality = str;
            return this;
        }

        public Builder size(String str) {
            this.size = str;
            return this;
        }

        public Builder usage(ImageUsage imageUsage) {
            this.usage = imageUsage;
            return this;
        }
    }

    public /* synthetic */ ImagesResponse(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$close$0(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            parcelFileDescriptor.close();
        } catch (Exception unused) {
        }
    }

    public Optional<String> background() {
        return Optional.ofNullable(this.background);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Iterator<Image> it = this.data.iterator();
        while (it.hasNext()) {
            it.next().file().ifPresent(new C3029a(0));
        }
    }

    public long created() {
        return this.created;
    }

    public List<Image> data() {
        return this.data;
    }

    public Optional<String> outputFormat() {
        return Optional.ofNullable(this.outputFormat);
    }

    public Optional<String> quality() {
        return Optional.ofNullable(this.quality);
    }

    public Optional<String> size() {
        return Optional.ofNullable(this.size);
    }

    public Optional<ImageUsage> usage() {
        return Optional.ofNullable(this.usage);
    }

    private ImagesResponse(Builder builder) {
        this.created = builder.created;
        this.data = SpacValues.list(builder.data);
        this.background = builder.background;
        this.outputFormat = builder.format;
        this.quality = builder.quality;
        this.size = builder.size;
        this.usage = builder.usage;
    }
}
