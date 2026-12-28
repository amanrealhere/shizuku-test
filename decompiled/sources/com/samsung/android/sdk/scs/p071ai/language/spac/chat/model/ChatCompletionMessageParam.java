package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ChatCompletionMessageParam {

    public static final class Assistant extends Named {
        private final List<ChatCompletionMessageToolCall> toolCalls;

        public static final class Builder {
            private final List<ChatCompletionMessageToolCall> calls = new ArrayList();
            private Content content;
            private Map<String, ?> extra;
            private String name;

            public Builder addToolCall(ChatCompletionMessageToolCall chatCompletionMessageToolCall) {
                this.calls.add(chatCompletionMessageToolCall);
                return this;
            }

            public Assistant build() {
                return new Assistant(this, 0);
            }

            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }

            public Builder toolCalls(List<? extends ChatCompletionMessageToolCall> list) {
                this.calls.clear();
                if (list != null) {
                    this.calls.addAll(list);
                }
                return this;
            }

            public Builder content(String str) {
                return content(Content.ofText(str));
            }
        }

        public /* synthetic */ Assistant(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public Content content() {
            return this.content;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional extraFields() {
            return super.extraFields();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional name() {
            return super.name();
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam
        public ChatCompletionRole role() {
            return ChatCompletionRole.ASSISTANT;
        }

        public Optional<List<ChatCompletionMessageToolCall>> toolCalls() {
            return this.toolCalls.isEmpty() ? Optional.empty() : Optional.of(this.toolCalls);
        }

        private Assistant(Builder builder) {
            super(builder.content, builder.name, builder.extra);
            List<ChatCompletionMessageToolCall> list = SpacValues.list(builder.calls);
            this.toolCalls = list;
            if (this.content == null && list.isEmpty()) {
                throw new IllegalStateException("content or toolCalls is required");
            }
        }
    }

    public static abstract class Content {

        public static final class Parts extends Content {
            private final List<ChatCompletionContentPart> parts;

            public static final class Builder {
                private final List<ChatCompletionContentPart> parts = new ArrayList();

                public Builder addPart(ChatCompletionContentPart chatCompletionContentPart) {
                    this.parts.add(chatCompletionContentPart);
                    return this;
                }

                public Parts build() {
                    return new Parts(0, this.parts);
                }

                public Builder parts(List<? extends ChatCompletionContentPart> list) {
                    this.parts.clear();
                    if (list != null) {
                        this.parts.addAll(list);
                    }
                    return this;
                }
            }

            public /* synthetic */ Parts(int i11, List list) {
                this(list);
            }

            public static Builder builder() {
                return new Builder();
            }

            public List<ChatCompletionContentPart> parts() {
                return this.parts;
            }

            private Parts(List<? extends ChatCompletionContentPart> list) {
                this.parts = SpacValues.list(list);
            }
        }

        public static final class Text extends Content {
            private final String text;

            public static final class Builder {
                private String text;

                public Text build() {
                    return new Text(this.text, 0);
                }

                public Builder text(String str) {
                    this.text = str;
                    return this;
                }
            }

            public /* synthetic */ Text(String str, int i11) {
                this(str);
            }

            public static Builder builder() {
                return new Builder();
            }

            public String text() {
                return this.text;
            }

            private Text(String str) {
                this.text = (String) SpacValues.required(str, "text");
            }
        }

        public static Parts ofParts(List<? extends ChatCompletionContentPart> list) {
            return Parts.builder().parts(list).build();
        }

        public static Text ofText(String str) {
            return Text.builder().text(str).build();
        }
    }

    public static final class Developer extends Named {

        public static final class Builder {
            private Content content;
            private Map<String, ?> extra;
            private String name;

            public Developer build() {
                return new Developer(this, 0);
            }

            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }

            public Builder content(String str) {
                return content(Content.ofText(str));
            }
        }

        public /* synthetic */ Developer(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public Content content() {
            return super.content();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional extraFields() {
            return super.extraFields();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional name() {
            return super.name();
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam
        public ChatCompletionRole role() {
            return ChatCompletionRole.DEVELOPER;
        }

        private Developer(Builder builder) {
            super((Content) SpacValues.required(builder.content, "content"), builder.name, builder.extra);
        }
    }

    public static abstract class Named extends ChatCompletionMessageParam {
        final Content content;
        final Map<String, Object> extraFields;
        final String name;

        public Named(Content content, String str, Map<String, ?> map) {
            this.content = content;
            this.name = str;
            this.extraFields = SpacValues.map(map);
        }

        public Content content() {
            return this.content;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public Optional<String> name() {
            return Optional.ofNullable(this.name);
        }
    }

    public static final class System extends Named {

        public static final class Builder {
            private Content content;
            private Map<String, ?> extra;
            private String name;

            public System build() {
                return new System(this, 0);
            }

            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }

            public Builder content(String str) {
                return content(Content.ofText(str));
            }
        }

        public /* synthetic */ System(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public Content content() {
            return super.content();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional extraFields() {
            return super.extraFields();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional name() {
            return super.name();
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam
        public ChatCompletionRole role() {
            return ChatCompletionRole.SYSTEM;
        }

        private System(Builder builder) {
            super((Content) SpacValues.required(builder.content, "content"), builder.name, builder.extra);
        }
    }

    public static final class Tool extends ChatCompletionMessageParam {
        private final Content content;
        private final Map<String, Object> extraFields;
        private final String toolCallId;

        public static final class Builder {
            private Content content;
            private Map<String, ?> extra;

            /* JADX INFO: renamed from: id */
            private String f18410id;

            public Tool build() {
                return new Tool(this, 0);
            }

            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            public Builder contentAsJson(Object obj) {
                return content(new C13107k().m22577j(obj));
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder toolCallId(String str) {
                this.f18410id = str;
                return this;
            }

            public Builder content(String str) {
                return content(Content.ofText(str));
            }
        }

        public /* synthetic */ Tool(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Content content() {
            return this.content;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam
        public ChatCompletionRole role() {
            return ChatCompletionRole.TOOL;
        }

        public String toolCallId() {
            return this.toolCallId;
        }

        private Tool(Builder builder) {
            this.content = (Content) SpacValues.required(builder.content, "content");
            this.toolCallId = (String) SpacValues.required(builder.f18410id, "toolCallId");
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class User extends Named {

        public static final class Builder {
            private Content content;
            private Map<String, ?> extra;
            private String name;

            public User build() {
                return new User(this, 0);
            }

            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder name(String str) {
                this.name = str;
                return this;
            }

            public Builder content(String str) {
                return content(Content.ofText(str));
            }
        }

        public /* synthetic */ User(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public Content content() {
            return super.content();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional extraFields() {
            return super.extraFields();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.spac.chat.model.ChatCompletionMessageParam.Named
        public /* bridge */ /* synthetic */ Optional name() {
            return super.name();
        }

        @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam
        public ChatCompletionRole role() {
            return ChatCompletionRole.USER;
        }

        private User(Builder builder) {
            super((Content) SpacValues.required(builder.content, "content"), builder.name, builder.extra);
        }
    }

    public abstract ChatCompletionRole role();
}
