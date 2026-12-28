package com.samsung.android.sdk.scs.p071ai.language.spac.completions;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletionUsage {

    public static final class CompletionTokensDetails {
        private final Integer accepted;
        private final Integer audio;
        private final Map<String, Object> extraFields;
        private final Integer reasoning;
        private final Integer rejected;

        public static final class Builder {
            private Integer accepted;
            private Integer audio;
            private Map<String, ?> extra;
            private Integer reasoning;
            private Integer rejected;

            public Builder acceptedPredictionTokens(Integer num) {
                this.accepted = num;
                return this;
            }

            public Builder audioTokens(Integer num) {
                this.audio = num;
                return this;
            }

            public CompletionTokensDetails build() {
                return new CompletionTokensDetails(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder reasoningTokens(Integer num) {
                this.reasoning = num;
                return this;
            }

            public Builder rejectedPredictionTokens(Integer num) {
                this.rejected = num;
                return this;
            }
        }

        public /* synthetic */ CompletionTokensDetails(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Integer acceptedPredictionTokens() {
            return this.accepted;
        }

        public Integer audioTokens() {
            return this.audio;
        }

        public Map<String, Object> extraFields() {
            return this.extraFields;
        }

        public Integer reasoningTokens() {
            return this.reasoning;
        }

        public Integer rejectedPredictionTokens() {
            return this.rejected;
        }

        private CompletionTokensDetails(Builder builder) {
            this.reasoning = builder.reasoning;
            this.audio = builder.audio;
            this.accepted = builder.accepted;
            this.rejected = builder.rejected;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class PromptTokensDetails {
        private final Integer audioTokens;
        private final Integer cachedTokens;
        private final Map<String, Object> extraFields;

        public static final class Builder {
            private Integer audio;
            private Integer cached;
            private Map<String, ?> extra;

            public Builder audioTokens(Integer num) {
                this.audio = num;
                return this;
            }

            public PromptTokensDetails build() {
                return new PromptTokensDetails(this, 0);
            }

            public Builder cachedTokens(Integer num) {
                this.cached = num;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }
        }

        public /* synthetic */ PromptTokensDetails(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Integer audioTokens() {
            return this.audioTokens;
        }

        public Integer cachedTokens() {
            return this.cachedTokens;
        }

        public Map<String, Object> extraFields() {
            return this.extraFields;
        }

        private PromptTokensDetails(Builder builder) {
            this.cachedTokens = builder.cached;
            this.audioTokens = builder.audio;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    private CompletionUsage() {
    }
}
