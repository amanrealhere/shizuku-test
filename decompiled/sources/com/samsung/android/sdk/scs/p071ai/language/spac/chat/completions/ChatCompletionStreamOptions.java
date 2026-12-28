package com.samsung.android.sdk.scs.p071ai.language.spac.chat.completions;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionStreamOptions {
    private final Boolean includeUsage;

    public static final class Builder {
        private Boolean value;

        public ChatCompletionStreamOptions build() {
            return new ChatCompletionStreamOptions(this.value, 0);
        }

        public Builder includeUsage(Boolean bool) {
            this.value = bool;
            return this;
        }
    }

    public /* synthetic */ ChatCompletionStreamOptions(Boolean bool, int i11) {
        this(bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean includeUsage() {
        return this.includeUsage;
    }

    public Builder toBuilder() {
        return new Builder().includeUsage(this.includeUsage);
    }

    private ChatCompletionStreamOptions(Boolean bool) {
        this.includeUsage = bool;
    }
}
