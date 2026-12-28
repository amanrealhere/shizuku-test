package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class FunctionDefinition {
    private final String description;
    private final Map<String, Object> extraFields;
    private final String name;
    private final Map<String, Object> parameters;
    private final Boolean strict;

    public static final class Builder {
        private String description;
        private Map<String, ?> extraFields;
        private String name;
        private Map<String, ?> parameters;
        private Boolean strict;

        public FunctionDefinition build() {
            return new FunctionDefinition(this, 0);
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder extraFields(Map<String, ?> map) {
            this.extraFields = map;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder parameters(Map<String, ?> map) {
            this.parameters = map;
            return this;
        }

        public Builder strict(Boolean bool) {
            this.strict = bool;
            return this;
        }
    }

    public /* synthetic */ FunctionDefinition(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<String> description() {
        return Optional.ofNullable(this.description);
    }

    public Optional<Map<String, Object>> extraFields() {
        return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
    }

    public String name() {
        return this.name;
    }

    public Optional<Map<String, Object>> parameters() {
        return this.parameters.isEmpty() ? Optional.empty() : Optional.of(this.parameters);
    }

    public Optional<Boolean> strict() {
        return Optional.ofNullable(this.strict);
    }

    private FunctionDefinition(Builder builder) {
        this.name = (String) SpacValues.required(builder.name, "name");
        this.description = builder.description;
        this.parameters = SpacValues.map(builder.parameters);
        this.strict = builder.strict;
        this.extraFields = SpacValues.map(builder.extraFields);
    }
}
