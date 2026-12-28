package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionAllowedToolChoice {
    private final ChatCompletionAllowedTools allowedTools;

    public static final class Builder {
        private ChatCompletionAllowedTools allowedTools;

        public Builder allowedTools(ChatCompletionAllowedTools chatCompletionAllowedTools) {
            this.allowedTools = chatCompletionAllowedTools;
            return this;
        }

        public ChatCompletionAllowedToolChoice build() {
            return new ChatCompletionAllowedToolChoice(this, 0);
        }
    }

    public /* synthetic */ ChatCompletionAllowedToolChoice(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public ChatCompletionAllowedTools allowedTools() {
        return this.allowedTools;
    }

    public Builder toBuilder() {
        return builder().allowedTools(this.allowedTools);
    }

    private ChatCompletionAllowedToolChoice(Builder builder) {
        this.allowedTools = (ChatCompletionAllowedTools) SpacValues.required(builder.allowedTools, "allowedTools");
    }
}
