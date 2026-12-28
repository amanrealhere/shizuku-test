package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.sdk.scs.p071ai.language.spac.chat.completions.ChatCompletionStreamOptions;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacComputeOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionCreateParams {
    private final Map<String, Object> additionalParameters;
    private final SpacComputeOptions computeOptions;
    private final Double frequencyPenalty;
    private final Integer maxTokens;
    private final List<ChatCompletionMessageParam> messages;
    private final String model;

    /* JADX INFO: renamed from: n */
    private final Integer f18408n;
    private final Boolean parallelToolCalls;
    private final Double presencePenalty;
    private final List<String> stop;
    private final ChatCompletionStreamOptions streamOptions;
    private final String taskName;
    private final Double temperature;
    private final ChatCompletionToolChoiceOption toolChoice;
    private final List<ChatCompletionTool> tools;
    private final Double topP;
    private final String user;

    public static final class Builder {
        private Map<String, ?> additional;
        private SpacComputeOptions computeOptions;
        private Double frequencyPenalty;
        private Integer maxTokens;
        private String model;

        /* JADX INFO: renamed from: n */
        private Integer f18409n;
        private Boolean parallelToolCalls;
        private Double presencePenalty;
        private List<String> stop;
        private ChatCompletionStreamOptions streamOptions;
        private String taskName;
        private Double temperature;
        private ChatCompletionToolChoiceOption toolChoice;
        private Double topP;
        private String user;
        private final List<ChatCompletionMessageParam> messages = new ArrayList();
        private final List<ChatCompletionTool> tools = new ArrayList();

        public Builder addAssistantMessage(String str) {
            return addMessage(ChatCompletionMessageParam.Assistant.builder().content(str).build());
        }

        public Builder addAssistantMessageOfToolCalls(List<? extends ChatCompletionMessageToolCall> list, String str) {
            ChatCompletionMessageParam.Assistant.Builder builder = ChatCompletionMessageParam.Assistant.builder().toolCalls(list);
            if (str != null) {
                builder.content(str);
            }
            return addMessage(builder.build());
        }

        public Builder addDeveloperMessage(String str) {
            return addMessage(ChatCompletionMessageParam.Developer.builder().content(str).build());
        }

        public Builder addMessage(ChatCompletionMessageParam chatCompletionMessageParam) {
            this.messages.add(chatCompletionMessageParam);
            return this;
        }

        public Builder addSystemMessage(String str) {
            return addMessage(ChatCompletionMessageParam.System.builder().content(str).build());
        }

        public Builder addTool(ChatCompletionTool chatCompletionTool) {
            this.tools.add(chatCompletionTool);
            return this;
        }

        public Builder addToolMessage(String str, String str2) {
            return addMessage(ChatCompletionMessageParam.Tool.builder().content(str2).toolCallId(str).build());
        }

        public Builder addUserMessage(String str) {
            return addMessage(ChatCompletionMessageParam.User.builder().content(str).build());
        }

        public Builder addUserMessageOfArrayOfContentParts(List<? extends ChatCompletionContentPart> list) {
            return addUserMessage(ChatCompletionMessageParam.Content.ofParts(list));
        }

        public Builder additionalParameters(Map<String, ?> map) {
            this.additional = map;
            return this;
        }

        public ChatCompletionCreateParams build() {
            return new ChatCompletionCreateParams(this, 0);
        }

        public Builder frequencyPenalty(Double d11) {
            this.frequencyPenalty = d11;
            return this;
        }

        public Builder maxTokens(Integer num) {
            this.maxTokens = num;
            return this;
        }

        public Builder messages(List<? extends ChatCompletionMessageParam> list) {
            this.messages.clear();
            if (list != null) {
                this.messages.addAll(list);
            }
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder parallelToolCalls(Boolean bool) {
            this.parallelToolCalls = bool;
            return this;
        }

        public Builder presencePenalty(Double d11) {
            this.presencePenalty = d11;
            return this;
        }

        public Builder spacComputeOptions(SpacComputeOptions spacComputeOptions) {
            this.computeOptions = spacComputeOptions;
            return this;
        }

        public Builder stop(List<String> list) {
            this.stop = list;
            return this;
        }

        public Builder streamOptions(ChatCompletionStreamOptions chatCompletionStreamOptions) {
            this.streamOptions = chatCompletionStreamOptions;
            return this;
        }

        public Builder taskName(String str) {
            this.taskName = str;
            return this;
        }

        public Builder temperature(Double d11) {
            this.temperature = d11;
            return this;
        }

        public Builder toolChoice(ChatCompletionToolChoiceOption chatCompletionToolChoiceOption) {
            this.toolChoice = chatCompletionToolChoiceOption;
            return this;
        }

        public Builder tools(List<? extends ChatCompletionTool> list) {
            this.tools.clear();
            if (list != null) {
                this.tools.addAll(list);
            }
            return this;
        }

        public Builder topP(Double d11) {
            this.topP = d11;
            return this;
        }

        public Builder user(String str) {
            this.user = str;
            return this;
        }

        public Builder addMessage(ChatCompletionMessageParam.Developer developer) {
            return addMessage((ChatCompletionMessageParam) developer);
        }

        public Builder addTool(FunctionDefinition functionDefinition) {
            return addTool(ChatCompletionTool.ofFunction(functionDefinition));
        }

        /* JADX INFO: renamed from: n */
        public Builder m9088n(Integer num) {
            this.f18409n = num;
            return this;
        }

        public Builder addMessage(ChatCompletionMessageParam.System system) {
            return addMessage((ChatCompletionMessageParam) system);
        }

        public Builder addMessage(ChatCompletionMessageParam.User user) {
            return addMessage((ChatCompletionMessageParam) user);
        }

        public Builder addMessage(ChatCompletionMessageParam.Assistant assistant) {
            return addMessage((ChatCompletionMessageParam) assistant);
        }

        public Builder addUserMessage(ChatCompletionMessageParam.Content content) {
            return addMessage(ChatCompletionMessageParam.User.builder().content(content).build());
        }

        public Builder addMessage(ChatCompletionMessageParam.Tool tool) {
            return addMessage((ChatCompletionMessageParam) tool);
        }
    }

    public /* synthetic */ ChatCompletionCreateParams(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Optional<Map<String, Object>> additionalParameters() {
        return this.additionalParameters.isEmpty() ? Optional.empty() : Optional.of(this.additionalParameters);
    }

    public Optional<Double> frequencyPenalty() {
        return Optional.ofNullable(this.frequencyPenalty);
    }

    public Optional<Integer> maxTokens() {
        return Optional.ofNullable(this.maxTokens);
    }

    public List<ChatCompletionMessageParam> messages() {
        return this.messages;
    }

    public String model() {
        return this.model;
    }

    /* JADX INFO: renamed from: n */
    public Optional<Integer> m9070n() {
        return Optional.ofNullable(this.f18408n);
    }

    public Optional<Boolean> parallelToolCalls() {
        return Optional.ofNullable(this.parallelToolCalls);
    }

    public Optional<Double> presencePenalty() {
        return Optional.ofNullable(this.presencePenalty);
    }

    public Optional<SpacComputeOptions> spacComputeOptions() {
        return Optional.ofNullable(this.computeOptions);
    }

    public Optional<List<String>> stop() {
        return this.stop.isEmpty() ? Optional.empty() : Optional.of(this.stop);
    }

    public Optional<ChatCompletionStreamOptions> streamOptions() {
        return Optional.ofNullable(this.streamOptions);
    }

    public String taskName() {
        return this.taskName;
    }

    public Optional<Double> temperature() {
        return Optional.ofNullable(this.temperature);
    }

    public Optional<ChatCompletionToolChoiceOption> toolChoice() {
        return Optional.ofNullable(this.toolChoice);
    }

    public Optional<List<ChatCompletionTool>> tools() {
        return this.tools.isEmpty() ? Optional.empty() : Optional.of(this.tools);
    }

    public Optional<Double> topP() {
        return Optional.ofNullable(this.topP);
    }

    public Optional<String> user() {
        return Optional.ofNullable(this.user);
    }

    private ChatCompletionCreateParams(Builder builder) {
        this.taskName = builder.taskName;
        this.model = builder.model;
        List<ChatCompletionMessageParam> list = SpacValues.list(builder.messages);
        this.messages = list;
        if (list.isEmpty()) {
            throw new IllegalStateException("messages is required");
        }
        this.maxTokens = builder.maxTokens;
        this.temperature = builder.temperature;
        this.topP = builder.topP;
        this.f18408n = builder.f18409n;
        this.stop = SpacValues.list(builder.stop);
        this.presencePenalty = builder.presencePenalty;
        this.frequencyPenalty = builder.frequencyPenalty;
        this.user = builder.user;
        this.additionalParameters = SpacValues.map(builder.additional);
        this.tools = SpacValues.list(builder.tools);
        this.toolChoice = builder.toolChoice;
        this.parallelToolCalls = builder.parallelToolCalls;
        this.streamOptions = builder.streamOptions;
        this.computeOptions = builder.computeOptions;
    }
}
