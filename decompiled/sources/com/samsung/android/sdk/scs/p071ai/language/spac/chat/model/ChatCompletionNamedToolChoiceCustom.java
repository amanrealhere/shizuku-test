package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionNamedToolChoiceCustom {
    private final Custom custom;

    public static final class Builder {
        private Custom custom;

        public ChatCompletionNamedToolChoiceCustom build() {
            return new ChatCompletionNamedToolChoiceCustom(this, 0);
        }

        public Builder custom(Custom custom) {
            this.custom = custom;
            return this;
        }
    }

    public static final class Custom {
        private final String name;

        public static final class Builder {
            private String name;

            public Custom build() {
                return new Custom(this, 0);
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }
        }

        public /* synthetic */ Custom(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public String name() {
            return this.name;
        }

        public Builder toBuilder() {
            return builder().name(this.name);
        }

        private Custom(Builder builder) {
            this.name = (String) SpacValues.required(builder.name, "name");
        }
    }

    public /* synthetic */ ChatCompletionNamedToolChoiceCustom(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Custom custom() {
        return this.custom;
    }

    public Builder toBuilder() {
        return builder().custom(this.custom);
    }

    private ChatCompletionNamedToolChoiceCustom(Builder builder) {
        this.custom = (Custom) SpacValues.required(builder.custom, "custom");
    }
}
