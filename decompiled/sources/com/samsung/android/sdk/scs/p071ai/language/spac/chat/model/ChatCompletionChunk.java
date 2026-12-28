package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.scs.p071ai.language.spac.completions.CompletionUsage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionChunk {
    private final List<Choice> choices;
    private final long created;
    private final Map<String, Object> extraFields;

    /* JADX INFO: renamed from: id */
    private final String f18404id;
    private final Metadata metadata;
    private final String model;
    private final String object;
    private final String systemFingerprint;
    private final Usage usage;

    public static final class Builder {
        private final List<Choice> choices = new ArrayList();
        private Long created;
        private Map<String, ?> extra;
        private String fingerprint;

        /* JADX INFO: renamed from: id */
        private String f18405id;
        private Metadata metadata;
        private String model;
        private String object;
        private Usage usage;

        public Builder addChoice(Choice choice) {
            this.choices.add(choice);
            return this;
        }

        public ChatCompletionChunk build() {
            return new ChatCompletionChunk(this, 0);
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

        public Builder extraFields(Map<String, ?> map) {
            this.extra = map;
            return this;
        }

        /* JADX INFO: renamed from: id */
        public Builder m9025id(String str) {
            this.f18405id = str;
            return this;
        }

        public Builder metadata(Metadata metadata) {
            this.metadata = metadata;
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

        public Builder systemFingerprint(String str) {
            this.fingerprint = str;
            return this;
        }

        public Builder usage(Usage usage) {
            this.usage = usage;
            return this;
        }
    }

    public static final class Choice {
        private final Delta delta;
        private final Map<String, Object> extraFields;
        private final String finishReason;
        private final int index;
        private final ChoiceLogprobs logprobs;

        public static final class Builder {
            private Delta delta;
            private Map<String, ?> extra;
            private String finish;
            private int index;
            private ChoiceLogprobs logprobs;

            public Choice build() {
                return new Choice(this, 0);
            }

            public Builder delta(Delta delta) {
                this.delta = delta;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder finishReason(String str) {
                this.finish = str;
                return this;
            }

            public Builder index(int i11) {
                this.index = i11;
                return this;
            }

            public Builder logprobs(ChoiceLogprobs choiceLogprobs) {
                this.logprobs = choiceLogprobs;
                return this;
            }
        }

        public /* synthetic */ Choice(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Delta delta() {
            return this.delta;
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

        public Optional<ChoiceLogprobs> logprobs() {
            return Optional.ofNullable(this.logprobs);
        }

        private Choice(Builder builder) {
            this.index = builder.index;
            this.delta = builder.delta == null ? Delta.builder().build() : builder.delta;
            this.finishReason = builder.finish;
            this.logprobs = builder.logprobs;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class ChoiceLogprobs {
        private final List<TokenLogprob> content;
        private final Map<String, Object> extraFields;
        private final List<TokenLogprob> refusal;

        public static final class Builder {
            private Map<String, ?> extra;
            private final List<TokenLogprob> content = new ArrayList();
            private final List<TokenLogprob> refusal = new ArrayList();

            public Builder addContent(TokenLogprob tokenLogprob) {
                this.content.add(tokenLogprob);
                return this;
            }

            public Builder addRefusal(TokenLogprob tokenLogprob) {
                this.refusal.add(tokenLogprob);
                return this;
            }

            public ChoiceLogprobs build() {
                return new ChoiceLogprobs(this, 0);
            }

            public Builder content(List<TokenLogprob> list) {
                this.content.clear();
                if (list != null) {
                    this.content.addAll(list);
                }
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder refusal(List<TokenLogprob> list) {
                this.refusal.clear();
                if (list != null) {
                    this.refusal.addAll(list);
                }
                return this;
            }
        }

        public /* synthetic */ ChoiceLogprobs(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public List<TokenLogprob> content() {
            return this.content;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public List<TokenLogprob> refusal() {
            return this.refusal;
        }

        private ChoiceLogprobs(Builder builder) {
            this.content = SpacValues.list(builder.content);
            this.refusal = SpacValues.list(builder.refusal);
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class Delta {
        private final String content;
        private final Map<String, Object> extraFields;
        private final String refusal;
        private final String role;
        private final List<ToolCall> toolCalls;

        public static final class Builder {
            private final List<ToolCall> calls = new ArrayList();
            private String content;
            private Map<String, ?> extra;
            private String refusal;
            private String role;

            public Builder addToolCall(ToolCall toolCall) {
                this.calls.add(toolCall);
                return this;
            }

            public Delta build() {
                return new Delta(this, 0);
            }

            public Builder content(String str) {
                this.content = str;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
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

            public Builder toolCalls(List<ToolCall> list) {
                this.calls.clear();
                if (list != null) {
                    this.calls.addAll(list);
                }
                return this;
            }
        }

        public static final class ToolCall {
            private final Map<String, Object> extraFields;
            private final Function function;

            /* JADX INFO: renamed from: id */
            private final String f18406id;
            private final int index;
            private final String type;

            public static final class Builder {
                private Map<String, ?> extra;
                private Function function;

                /* JADX INFO: renamed from: id */
                private String f18407id;
                private int index;
                private String type;

                public ToolCall build() {
                    return new ToolCall(this, 0);
                }

                public Builder extraFields(Map<String, ?> map) {
                    this.extra = map;
                    return this;
                }

                public Builder function(Function function) {
                    this.function = function;
                    return this;
                }

                /* JADX INFO: renamed from: id */
                public Builder m9045id(String str) {
                    this.f18407id = str;
                    return this;
                }

                public Builder index(int i11) {
                    this.index = i11;
                    return this;
                }

                public Builder type(String str) {
                    this.type = str;
                    return this;
                }
            }

            public static final class Function {
                private final String arguments;
                private final Map<String, Object> extraFields;
                private final String name;

                public static final class Builder {
                    private String arguments;
                    private Map<String, ?> extra;
                    private String name;

                    public Builder arguments(String str) {
                        this.arguments = str;
                        return this;
                    }

                    public Function build() {
                        return new Function(this, 0);
                    }

                    public Builder extraFields(Map<String, ?> map) {
                        this.extra = map;
                        return this;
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

                public Optional<String> arguments() {
                    return Optional.ofNullable(this.arguments);
                }

                public Optional<Map<String, Object>> extraFields() {
                    return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
                }

                public Optional<String> name() {
                    return Optional.ofNullable(this.name);
                }

                private Function(Builder builder) {
                    this.name = builder.name;
                    this.arguments = builder.arguments;
                    this.extraFields = SpacValues.map(builder.extra);
                }
            }

            public /* synthetic */ ToolCall(Builder builder, int i11) {
                this(builder);
            }

            public static Builder builder() {
                return new Builder();
            }

            public Optional<Map<String, Object>> extraFields() {
                return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
            }

            public Optional<Function> function() {
                return Optional.ofNullable(this.function);
            }

            /* JADX INFO: renamed from: id */
            public Optional<String> m9039id() {
                return Optional.ofNullable(this.f18406id);
            }

            public int index() {
                return this.index;
            }

            public Optional<String> type() {
                return Optional.ofNullable(this.type);
            }

            private ToolCall(Builder builder) {
                this.index = builder.index;
                this.f18406id = builder.f18407id;
                this.type = builder.type;
                this.function = builder.function;
                this.extraFields = SpacValues.map(builder.extra);
            }
        }

        public /* synthetic */ Delta(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<String> content() {
            return Optional.ofNullable(this.content);
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public Optional<String> refusal() {
            return Optional.ofNullable(this.refusal);
        }

        public Optional<String> role() {
            return Optional.ofNullable(this.role);
        }

        public Optional<List<ToolCall>> toolCalls() {
            return this.toolCalls.isEmpty() ? Optional.empty() : Optional.of(this.toolCalls);
        }

        private Delta(Builder builder) {
            this.role = builder.role;
            this.content = builder.content;
            this.refusal = builder.refusal;
            this.toolCalls = SpacValues.list(builder.calls);
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class Metadata {
        private final Map<String, Object> extraFields;
        private final String weightVersion;

        public static final class Builder {
            private Map<String, ?> extra;
            private String weight;

            public Metadata build() {
                return new Metadata(this, 0);
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder weightVersion(String str) {
                this.weight = str;
                return this;
            }
        }

        public /* synthetic */ Metadata(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public String weightVersion() {
            String str = this.weightVersion;
            return str == null ? "" : str;
        }

        private Metadata(Builder builder) {
            this.weightVersion = builder.weight;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class TokenLogprob {
        private final List<Integer> bytes;
        private final Map<String, Object> extraFields;
        private final double logprob;
        private final String token;
        private final List<TopLogprob> topLogprobs;

        public static final class Builder {
            private List<Integer> bytes;
            private Map<String, ?> extra;
            private double logprob;
            private String token;
            private List<TopLogprob> top;

            public TokenLogprob build() {
                return new TokenLogprob(this, 0);
            }

            public Builder bytes(List<Integer> list) {
                this.bytes = list;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder logprob(double d11) {
                this.logprob = d11;
                return this;
            }

            public Builder token(String str) {
                this.token = str;
                return this;
            }

            public Builder topLogprobs(List<TopLogprob> list) {
                this.top = list;
                return this;
            }
        }

        public /* synthetic */ TokenLogprob(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public List<Integer> bytes() {
            return this.bytes;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public double logprob() {
            return this.logprob;
        }

        public String token() {
            return this.token;
        }

        public List<TopLogprob> topLogprobs() {
            return this.topLogprobs;
        }

        private TokenLogprob(Builder builder) {
            this.token = (String) SpacValues.required(builder.token, ScpmApiContract.Key.TOKEN);
            this.logprob = builder.logprob;
            this.bytes = SpacValues.list(builder.bytes);
            this.topLogprobs = SpacValues.list(builder.top);
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class TopLogprob {
        private final List<Integer> bytes;
        private final Map<String, Object> extraFields;
        private final double logprob;
        private final String token;

        public static final class Builder {
            private List<Integer> bytes;
            private Map<String, ?> extra;
            private double logprob;
            private String token;

            public TopLogprob build() {
                return new TopLogprob(this, 0);
            }

            public Builder bytes(List<Integer> list) {
                this.bytes = list;
                return this;
            }

            public Builder extraFields(Map<String, ?> map) {
                this.extra = map;
                return this;
            }

            public Builder logprob(double d11) {
                this.logprob = d11;
                return this;
            }

            public Builder token(String str) {
                this.token = str;
                return this;
            }
        }

        public /* synthetic */ TopLogprob(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public List<Integer> bytes() {
            return this.bytes;
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public double logprob() {
            return this.logprob;
        }

        public String token() {
            return this.token;
        }

        private TopLogprob(Builder builder) {
            this.token = (String) SpacValues.required(builder.token, ScpmApiContract.Key.TOKEN);
            this.logprob = builder.logprob;
            this.bytes = SpacValues.list(builder.bytes);
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public static final class Usage {
        private final int completion;
        private final CompletionUsage.CompletionTokensDetails completionDetails;
        private final Map<String, Object> extraFields;
        private final int prompt;
        private final CompletionUsage.PromptTokensDetails promptDetails;
        private final int total;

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
            return this.completion;
        }

        public Optional<CompletionUsage.CompletionTokensDetails> completionTokensDetails() {
            return Optional.ofNullable(this.completionDetails);
        }

        public Optional<Map<String, Object>> extraFields() {
            return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
        }

        public int promptTokens() {
            return this.prompt;
        }

        public Optional<CompletionUsage.PromptTokensDetails> promptTokensDetails() {
            return Optional.ofNullable(this.promptDetails);
        }

        public int totalTokens() {
            return this.total;
        }

        private Usage(Builder builder) {
            this.prompt = builder.prompt == null ? 0 : builder.prompt.intValue();
            this.completion = builder.completion == null ? 0 : builder.completion.intValue();
            this.total = builder.total != null ? builder.total.intValue() : 0;
            this.promptDetails = builder.promptDetails;
            this.completionDetails = builder.completionDetails;
            this.extraFields = SpacValues.map(builder.extra);
        }
    }

    public /* synthetic */ ChatCompletionChunk(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static String value(String str) {
        return str == null ? "" : str;
    }

    public List<Choice> choices() {
        return this.choices;
    }

    public long created() {
        return this.created;
    }

    public Optional<Map<String, Object>> extraFields() {
        return this.extraFields.isEmpty() ? Optional.empty() : Optional.of(this.extraFields);
    }

    /* JADX INFO: renamed from: id */
    public String m9015id() {
        return this.f18404id;
    }

    public Optional<Metadata> metadata() {
        return Optional.ofNullable(this.metadata);
    }

    public String model() {
        return this.model;
    }

    public String object() {
        return this.object;
    }

    public Optional<String> systemFingerprint() {
        return Optional.ofNullable(this.systemFingerprint);
    }

    public Optional<Usage> usage() {
        return Optional.ofNullable(this.usage);
    }

    private ChatCompletionChunk(Builder builder) {
        this.f18404id = value(builder.f18405id);
        this.object = value(builder.object);
        this.model = value(builder.model);
        this.created = builder.created == null ? 0L : builder.created.longValue();
        this.choices = SpacValues.list(builder.choices);
        this.usage = builder.usage;
        this.systemFingerprint = builder.fingerprint;
        this.metadata = builder.metadata;
        this.extraFields = SpacValues.map(builder.extra);
    }
}
