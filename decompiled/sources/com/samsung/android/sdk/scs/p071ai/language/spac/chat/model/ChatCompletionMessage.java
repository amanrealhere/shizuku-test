package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionMessage {
    private final String content;
    private final String refusal;
    private final String role;
    private final List<ChatCompletionMessageToolCall> toolCalls;

    public static final class Builder {
        private final List<ChatCompletionMessageToolCall> calls = new ArrayList();
        private String content;
        private String refusal;
        private String role;

        public Builder addToolCall(ChatCompletionMessageToolCall chatCompletionMessageToolCall) {
            this.calls.add(chatCompletionMessageToolCall);
            return this;
        }

        public ChatCompletionMessage build() {
            return new ChatCompletionMessage(this, 0);
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder refusal(String str) {
            this.refusal = str;
            return this;
        }

        public Builder role(String str) {
            this.role = str;
            return this;
        }

        public Builder toolCalls(List<? extends ChatCompletionMessageToolCall> list) {
            this.calls.clear();
            if (list != null) {
                this.calls.addAll(list);
            }
            return this;
        }
    }

    public /* synthetic */ ChatCompletionMessage(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<String> content() {
        return Optional.ofNullable(this.content);
    }

    public Optional<String> refusal() {
        return Optional.ofNullable(this.refusal);
    }

    public String role() {
        return this.role;
    }

    public Optional<List<ChatCompletionMessageToolCall>> toolCalls() {
        return this.toolCalls.isEmpty() ? Optional.empty() : Optional.of(this.toolCalls);
    }

    private ChatCompletionMessage(Builder builder) {
        this.role = SpacValues.requiredText(builder.role, "role");
        this.content = builder.content;
        this.refusal = builder.refusal;
        this.toolCalls = SpacValues.list(builder.calls);
    }
}
