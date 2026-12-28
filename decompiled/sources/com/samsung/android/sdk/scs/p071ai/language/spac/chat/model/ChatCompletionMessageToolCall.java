package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ChatCompletionMessageToolCall {
    public static final String TYPE_FUNCTION = "function";

    public static final class Function extends ChatCompletionMessageToolCall {
        private final Map<String, Object> extraFields;
        private final FunctionCall function;

        /* JADX INFO: renamed from: id */
        private final String f18411id;

        public static final class Builder {
            private Map<String, ?> extraFields;
            private FunctionCall function;

            /* JADX INFO: renamed from: id */
            private String f18412id;

            public Function build() {
                return new Function(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extraFields = map;
                return this;
            }

            public Builder function(FunctionCall functionCall) {
                this.function = functionCall;
                return this;
            }

            /* JADX INFO: renamed from: id */
            public Builder m9113id(String str) {
                this.f18412id = str;
                return this;
            }
        }

        public /* synthetic */ Function(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public FunctionCall function() {
            return this.function;
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageToolCall
        /* JADX INFO: renamed from: id */
        public String mo9109id() {
            return this.f18411id;
        }

        private Function(Builder builder) {
            this.f18411id = (String) SpacValues.required(builder.f18412id, "id");
            this.function = (FunctionCall) SpacValues.required(builder.function, "function");
            this.extraFields = SpacValues.map(builder.extraFields);
        }
    }

    public static final class FunctionCall {
        private final String arguments;
        private final Map<String, Object> extraFields;
        private final String name;

        public static final class Builder {
            private String arguments;
            private Map<String, ?> extraFields;
            private String name;

            public Builder arguments(String str) {
                this.arguments = str;
                return this;
            }

            public FunctionCall build() {
                return new FunctionCall(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extraFields = map;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }
        }

        public /* synthetic */ FunctionCall(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public String arguments() {
            return this.arguments;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public String name() {
            return this.name;
        }

        private FunctionCall(Builder builder) {
            this.name = (String) SpacValues.required(builder.name, "name");
            this.arguments = (String) SpacValues.required(builder.arguments, "arguments");
            this.extraFields = SpacValues.map(builder.extraFields);
        }
    }

    public static ChatCompletionMessageToolCall ofFunction(String str, FunctionCall functionCall) {
        return Function.builder().m9113id(str).function(functionCall).build();
    }

    public final Function asFunction() {
        return (Function) this;
    }

    /* JADX INFO: renamed from: id */
    public abstract String mo9109id();

    public final boolean isFunction() {
        return this instanceof Function;
    }

    public final String type() {
        return "function";
    }
}
