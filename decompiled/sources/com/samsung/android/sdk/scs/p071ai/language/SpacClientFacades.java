package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatCompletionsClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletion;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionChunk;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionCreateParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.ImageClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageEditParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImagesResponse;

/* JADX INFO: loaded from: classes2.dex */
final class SpacClientFacades {
    private SpacClientFacades() {
    }

    public static ChatClient chat(final SpacClient spacClient) {
        return new C3005l(0, new ChatCompletionsClient() { // from class: com.samsung.android.sdk.scs.ai.language.SpacClientFacades.1
            @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatCompletionsClient
            public Task<ChatCompletion> create(ChatCompletionCreateParams chatCompletionCreateParams) {
                return spacClient.createChat(chatCompletionCreateParams);
            }

            @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatCompletionsClient
            public SpacStreamingTask<ChatCompletionChunk> createStreaming(ChatCompletionCreateParams chatCompletionCreateParams) {
                return spacClient.createStreamingChat(chatCompletionCreateParams);
            }
        });
    }

    public static ImageClient image(final SpacClient spacClient) {
        return new ImageClient() { // from class: com.samsung.android.sdk.scs.ai.language.SpacClientFacades.2
            @Override // com.samsung.android.sdk.scs.p071ai.language.spac.image.ImageClient
            public Task<ImagesResponse> edit(ImageEditParams imageEditParams) {
                return spacClient.editImage(imageEditParams);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ChatCompletionsClient lambda$chat$0(ChatCompletionsClient chatCompletionsClient) {
        return chatCompletionsClient;
    }
}
