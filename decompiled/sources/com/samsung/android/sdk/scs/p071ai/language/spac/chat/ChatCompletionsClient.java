package com.samsung.android.sdk.scs.p071ai.language.spac.chat;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletion;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionChunk;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionCreateParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask;

/* JADX INFO: loaded from: classes2.dex */
public interface ChatCompletionsClient {
    Task<ChatCompletion> create(ChatCompletionCreateParams chatCompletionCreateParams);

    SpacStreamingTask<ChatCompletionChunk> createStreaming(ChatCompletionCreateParams chatCompletionCreateParams);
}
