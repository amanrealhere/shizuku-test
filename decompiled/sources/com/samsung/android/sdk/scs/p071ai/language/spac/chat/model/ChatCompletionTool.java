package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ChatCompletionTool {
    public static final String TYPE_FUNCTION = "function";

    public static final class Function extends ChatCompletionTool {
        private final Map<String, Object> extraFields;
        private final FunctionDefinition function;

        public static final class Builder {
            private Map<String, ?> extraFields;
            private FunctionDefinition function;

            public Function build() {
                return new Function(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extraFields = map;
                return this;
            }

            public Builder function(FunctionDefinition functionDefinition) {
                this.function = functionDefinition;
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

        public FunctionDefinition function() {
            return this.function;
        }

        private Function(Builder builder) {
            this.function = (FunctionDefinition) SpacValues.required(builder.function, "function");
            this.extraFields = SpacValues.map(builder.extraFields);
        }
    }

    public static ChatCompletionTool ofFunction(FunctionDefinition functionDefinition) {
        return Function.builder().function(functionDefinition).build();
    }

    public final Function asFunction() {
        return (Function) this;
    }

    public final boolean isFunction() {
        return this instanceof Function;
    }

    public final String type() {
        return "function";
    }
}
