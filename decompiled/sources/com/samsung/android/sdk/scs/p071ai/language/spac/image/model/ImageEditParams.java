package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageEditParams {
    private final Map<String, Object> additional;
    private final List<ImageData> images;
    private final ImageData mask;
    private final String model;
    private final String prompt;
    private final String taskName;

    public static final class Builder {
        private ImageData mask;
        private String model;
        private String prompt;
        private String taskName;
        private final List<ImageData> images = new ArrayList();
        private final Map<String, Object> additional = new LinkedHashMap();

        public Builder addImage(ImageData imageData) {
            this.images.add(imageData);
            return this;
        }

        public Builder addImages(List<ImageData> list) {
            if (list != null) {
                this.images.addAll(list);
            }
            return this;
        }

        public Builder additionalParameters(Map<String, ?> map) {
            this.additional.clear();
            if (map != null) {
                this.additional.putAll(map);
            }
            return this;
        }

        public ImageEditParams build() {
            return new ImageEditParams(this, 0);
        }

        public Builder image(ImageData imageData) {
            this.images.clear();
            return addImage(imageData);
        }

        public Builder images(List<ImageData> list) {
            this.images.clear();
            return addImages(list);
        }

        public Builder mask(ImageData imageData) {
            this.mask = imageData;
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder prompt(String str) {
            this.prompt = str;
            return this;
        }

        public Builder putAdditionalParameter(String str, Object obj) {
            this.additional.put(str, obj);
            return this;
        }

        public Builder taskName(String str) {
            this.taskName = str;
            return this;
        }

        public Builder addImage(List<ImageData> list) {
            return addImages(list);
        }

        public Builder image(List<ImageData> list) {
            return images(list);
        }
    }

    public /* synthetic */ ImageEditParams(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Map<String, Object> additionalParameters() {
        return this.additional;
    }

    public List<ImageData> image() {
        return this.images;
    }

    public Optional<ImageData> mask() {
        return Optional.ofNullable(this.mask);
    }

    public Optional<String> model() {
        return Optional.ofNullable(this.model);
    }

    public String prompt() {
        return this.prompt;
    }

    public String taskName() {
        return this.taskName;
    }

    private ImageEditParams(Builder builder) {
        this.taskName = builder.taskName;
        this.model = builder.model;
        List<ImageData> list = SpacValues.list(builder.images);
        this.images = list;
        if (list.isEmpty()) {
            throw new IllegalStateException("image is required");
        }
        this.prompt = (String) SpacValues.required(builder.prompt, "prompt");
        this.mask = builder.mask;
        this.additional = SpacValues.map(builder.additional);
    }
}
