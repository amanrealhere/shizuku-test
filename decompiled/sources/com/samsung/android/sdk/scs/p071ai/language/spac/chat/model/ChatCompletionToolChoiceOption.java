package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionToolChoiceOption {
    private final ChatCompletionAllowedToolChoice allowed;
    private final Auto auto;
    private final ChatCompletionNamedToolChoiceCustom custom;
    private final ChatCompletionNamedToolChoice named;

    public static final class Auto {
        private final Mode mode;
        public static final Auto NONE = new Auto(Mode.NONE);
        public static final Auto AUTO = new Auto(Mode.AUTO);
        public static final Auto REQUIRED = new Auto(Mode.REQUIRED);

        public enum Mode {
            NONE,
            AUTO,
            REQUIRED
        }

        public Auto(Mode mode) {
            this.mode = mode;
        }

        public Mode mode() {
            return this.mode;
        }
    }

    private ChatCompletionToolChoiceOption(Auto auto, ChatCompletionAllowedToolChoice chatCompletionAllowedToolChoice, ChatCompletionNamedToolChoice chatCompletionNamedToolChoice, ChatCompletionNamedToolChoiceCustom chatCompletionNamedToolChoiceCustom) {
        this.auto = auto;
        this.allowed = chatCompletionAllowedToolChoice;
        this.named = chatCompletionNamedToolChoice;
        this.custom = chatCompletionNamedToolChoiceCustom;
    }

    public static ChatCompletionToolChoiceOption ofAllowedToolChoice(ChatCompletionAllowedToolChoice chatCompletionAllowedToolChoice) {
        return new ChatCompletionToolChoiceOption(null, chatCompletionAllowedToolChoice, null, null);
    }

    public static ChatCompletionToolChoiceOption ofAuto() {
        return ofAuto(Auto.AUTO);
    }

    public static ChatCompletionToolChoiceOption ofFunction(String str) {
        return ofNamedToolChoice(ChatCompletionNamedToolChoice.builder().function(ChatCompletionNamedToolChoice.Function.builder().name(str).build()).build());
    }

    public static ChatCompletionToolChoiceOption ofNamedToolChoice(ChatCompletionNamedToolChoice chatCompletionNamedToolChoice) {
        return new ChatCompletionToolChoiceOption(null, null, chatCompletionNamedToolChoice, null);
    }

    public static ChatCompletionToolChoiceOption ofNamedToolChoiceCustom(ChatCompletionNamedToolChoiceCustom chatCompletionNamedToolChoiceCustom) {
        return new ChatCompletionToolChoiceOption(null, null, null, chatCompletionNamedToolChoiceCustom);
    }

    public Optional<ChatCompletionAllowedToolChoice> allowedToolChoice() {
        return Optional.ofNullable(this.allowed);
    }

    public ChatCompletionAllowedToolChoice asAllowedToolChoice() {
        return allowedToolChoice().orElseThrow(new C2848a(1));
    }

    public Auto asAuto() {
        return auto().orElseThrow(new C2848a(1));
    }

    public ChatCompletionNamedToolChoice asNamedToolChoice() {
        return namedToolChoice().orElseThrow(new C2848a(1));
    }

    public ChatCompletionNamedToolChoiceCustom asNamedToolChoiceCustom() {
        return namedToolChoiceCustom().orElseThrow(new C2848a(1));
    }

    public Optional<Auto> auto() {
        return Optional.ofNullable(this.auto);
    }

    public boolean isAllowedToolChoice() {
        return this.allowed != null;
    }

    public boolean isAuto() {
        return this.auto != null;
    }

    public boolean isNamedToolChoice() {
        return this.named != null;
    }

    public boolean isNamedToolChoiceCustom() {
        return this.custom != null;
    }

    public Optional<ChatCompletionNamedToolChoice> namedToolChoice() {
        return Optional.ofNullable(this.named);
    }

    public Optional<ChatCompletionNamedToolChoiceCustom> namedToolChoiceCustom() {
        return Optional.ofNullable(this.custom);
    }

    public static ChatCompletionToolChoiceOption ofAuto(Auto auto) {
        return new ChatCompletionToolChoiceOption(auto, null, null, null);
    }
}
