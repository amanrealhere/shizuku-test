package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageUsage {
    private final Long input;
    private final TokenUsageDetails inputDetails;
    private final Long output;
    private final TokenUsageDetails outputDetails;
    private final Long total;

    public static final class Builder {
        private Long input;
        private TokenUsageDetails inputDetails;
        private Long output;
        private TokenUsageDetails outputDetails;
        private Long total;

        public ImageUsage build() {
            return new ImageUsage(this, 0);
        }

        public Builder inputTokens(Long l11) {
            this.input = l11;
            return this;
        }

        public Builder inputTokensDetails(TokenUsageDetails tokenUsageDetails) {
            this.inputDetails = tokenUsageDetails;
            return this;
        }

        public Builder outputTokens(Long l11) {
            this.output = l11;
            return this;
        }

        public Builder outputTokensDetails(TokenUsageDetails tokenUsageDetails) {
            this.outputDetails = tokenUsageDetails;
            return this;
        }

        public Builder totalTokens(Long l11) {
            this.total = l11;
            return this;
        }
    }

    public static final class TokenUsageDetails {
        private final Long imageTokens;
        private final Long textTokens;

        public static final class Builder {
            private Long image;
            private Long text;

            public TokenUsageDetails build() {
                return new TokenUsageDetails(this, 0);
            }

            public Builder imageTokens(Long l11) {
                this.image = l11;
                return this;
            }

            public Builder textTokens(Long l11) {
                this.text = l11;
                return this;
            }
        }

        public /* synthetic */ TokenUsageDetails(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<Long> imageTokens() {
            return Optional.ofNullable(this.imageTokens);
        }

        public Optional<Long> textTokens() {
            return Optional.ofNullable(this.textTokens);
        }

        public Builder toBuilder() {
            return builder().imageTokens(this.imageTokens).textTokens(this.textTokens);
        }

        public TokenUsageDetails(Long l11, Long l12) {
            this.imageTokens = l11;
            this.textTokens = l12;
        }

        private TokenUsageDetails(Builder builder) {
            this(builder.image, builder.text);
        }
    }

    public /* synthetic */ ImageUsage(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<Long> inputTokens() {
        return Optional.ofNullable(this.input);
    }

    public Optional<TokenUsageDetails> inputTokensDetails() {
        return Optional.ofNullable(this.inputDetails);
    }

    public Optional<Long> outputTokens() {
        return Optional.ofNullable(this.output);
    }

    public Optional<TokenUsageDetails> outputTokensDetails() {
        return Optional.ofNullable(this.outputDetails);
    }

    public Optional<Long> totalTokens() {
        return Optional.ofNullable(this.total);
    }

    private ImageUsage(Builder builder) {
        this.input = builder.input;
        this.output = builder.output;
        this.total = builder.total;
        this.inputDetails = builder.inputDetails;
        this.outputDetails = builder.outputDetails;
    }
}
