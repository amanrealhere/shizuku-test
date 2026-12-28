package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionNamedToolChoice {
    private final Function function;

    public static final class Builder {
        private Function function;

        public ChatCompletionNamedToolChoice build() {
            return new ChatCompletionNamedToolChoice(this, 0);
        }

        public Builder function(Function function) {
            this.function = function;
            return this;
        }
    }

    public static final class Function {
        private final String name;

        public static final class Builder {
            private String name;

            public Function build() {
                return new Function(this, 0);
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }
        }

        public /* synthetic */ Function(Builder builder, int i11) {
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

        private Function(Builder builder) {
            this.name = (String) SpacValues.required(builder.name, "name");
        }
    }

    public /* synthetic */ ChatCompletionNamedToolChoice(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Function function() {
        return this.function;
    }

    public Builder toBuilder() {
        return builder().function(this.function);
    }

    private ChatCompletionNamedToolChoice(Builder builder) {
        this.function = (Function) SpacValues.required(builder.function, "function");
    }
}
