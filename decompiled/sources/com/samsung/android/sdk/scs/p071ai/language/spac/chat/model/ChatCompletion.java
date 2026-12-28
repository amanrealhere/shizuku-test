package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.scs.p071ai.language.spac.completions.CompletionUsage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletion {
    private final List<Choice> choices;
    private final long created;

    /* JADX INFO: renamed from: id */
    private final String f18402id;
    private final String model;
    private final String object;
    private final Usage usage;

    public static final class Builder {
        private final List<Choice> choices = new ArrayList();
        private Long created;

        /* JADX INFO: renamed from: id */
        private String f18403id;
        private String model;
        private String object;
        private Usage usage;

        public Builder addChoice(Choice choice) {
            this.choices.add(choice);
            return this;
        }

        public ChatCompletion build() {
            return new ChatCompletion(this, 0);
        }

        public Builder choices(List<Choice> list) {
            this.choices.clear();
            if (list != null) {
                this.choices.addAll(list);
            }
            return this;
        }

        public Builder created(Long l11) {
            this.created = l11;
            return this;
        }

        /* JADX INFO: renamed from: id */
        public Builder m8999id(String str) {
            this.f18403id = str;
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder object(String str) {
            this.object = str;
            return this;
        }

        public Builder usage(Usage usage) {
            this.usage = usage;
            return this;
        }
    }

    public static final class Choice {
        private final Map<String, Object> extraFields;
        private final String finishReason;
        private final int index;
        private final ChatCompletionChunk.ChoiceLogprobs logprobs;
        private final ChatCompletionMessage message;

        public static final class Builder {
            private Map<String, ?> extra;
            private String finishReason;
            private int index;
            private ChatCompletionChunk.ChoiceLogprobs logprobs;
            private ChatCompletionMessage message;

            public Choice build() {
                return new Choice(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder finishReason(String str) {
                this.finishReason = str;
                return this;
            }

            public Builder index(int i11) {
                this.index = i11;
                return this;
            }

            public Builder logprobs(ChatCompletionChunk.ChoiceLogprobs choiceLogprobs) {
                this.logprobs = choiceLogprobs;
                return this;
            }

            public Builder message(ChatCompletionMessage chatCompletionMessage) {
                this.message = chatCompletionMessage;
                return this;
            }
        }

        public /* synthetic */ Choice(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public Optional<String> finishReason() {
            return Optional.ofNullable(this.finishReason);
        }

        public int index() {
            return this.index;
        }

        public Optional<ChatCompletionChunk.ChoiceLogprobs> logprobs() {
            return Optional.ofNullable(this.logprobs);
        }

        public ChatCompletionMessage message() {
            return this.message;
        }

        private Choice(Builder builder) {
            this.index = builder.index;
            this.message = (ChatCompletionMessage) SpacValues.required(builder.message, Contract.MESSAGE);
            this.finishReason = builder.finishReason;
            this.logprobs = builder.logprobs;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class Usage {
        private final CompletionUsage.CompletionTokensDetails completionDetails;
        private final int completionTokens;
        private final Map<String, Object> extraFields;
        private final CompletionUsage.PromptTokensDetails promptDetails;
        private final int promptTokens;
        private final int totalTokens;

        public static final class Builder {
            private Integer completion;
            private CompletionUsage.CompletionTokensDetails completionDetails;
            private Map<String, ?> extra;
            private Integer prompt;
            private CompletionUsage.PromptTokensDetails promptDetails;
            private Integer total;

            public Usage build() {
                return new Usage(this, 0);
            }

            public Builder completionTokens(Integer num) {
                this.completion = num;
                return this;
            }

            public Builder completionTokensDetails(CompletionUsage.CompletionTokensDetails completionTokensDetails) {
                this.completionDetails = completionTokensDetails;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder promptTokens(Integer num) {
                this.prompt = num;
                return this;
            }

            public Builder promptTokensDetails(CompletionUsage.PromptTokensDetails promptTokensDetails) {
                this.promptDetails = promptTokensDetails;
                return this;
            }

            public Builder totalTokens(Integer num) {
                this.total = num;
                return this;
            }
        }

        public /* synthetic */ Usage(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public int completionTokens() {
            return this.completionTokens;
        }

        public Optional<CompletionUsage.CompletionTokensDetails> completionTokensDetails() {
            return Optional.ofNullable(this.completionDetails);
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public int promptTokens() {
            return this.promptTokens;
        }

        public Optional<CompletionUsage.PromptTokensDetails> promptTokensDetails() {
            return Optional.ofNullable(this.promptDetails);
        }

        public int totalTokens() {
            return this.totalTokens;
        }

        private Usage(Builder builder) {
            this.promptTokens = builder.prompt == null ? 0 : builder.prompt.intValue();
            this.completionTokens = builder.completion == null ? 0 : builder.completion.intValue();
            this.totalTokens = builder.total != null ? builder.total.intValue() : 0;
            this.promptDetails = builder.promptDetails;
            this.completionDetails = builder.completionDetails;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public /* synthetic */ ChatCompletion(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<Choice> choices() {
        return this.choices;
    }

    public long created() {
        return this.created;
    }

    /* JADX INFO: renamed from: id */
    public String m8992id() {
        return this.f18402id;
    }

    public String model() {
        return this.model;
    }

    public String object() {
        return this.object;
    }

    public Optional<Usage> usage() {
        return Optional.ofNullable(this.usage);
    }

    private ChatCompletion(Builder builder) {
        this.f18402id = (String) SpacValues.required(builder.f18403id, "id");
        this.object = (String) SpacValues.required(builder.object, "object");
        this.created = builder.created == null ? 0L : builder.created.longValue();
        this.model = (String) SpacValues.required(builder.model, "model");
        this.choices = SpacValues.list(builder.choices);
        this.usage = builder.usage;
    }
}
