package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: loaded from: classes2.dex */
public enum ChatCompletionRole {
    DEVELOPER("developer"),
    SYSTEM("system"),
    USER("user"),
    ASSISTANT("assistant"),
    TOOL("tool");

    private final String value;

    ChatCompletionRole(String str) {
        this.value = str;
    }

    public static ChatCompletionRole fromValue(String str) {
        for (ChatCompletionRole chatCompletionRole : values()) {
            if (chatCompletionRole.value.equals(str)) {
                return chatCompletionRole;
            }
        }
        throw new IllegalArgumentException(AbstractC2834b.m8492i("Unknown chat completion role: ", str));
    }

    public String asString() {
        return this.value;
    }

    public String value() {
        return this.value;
    }
}
