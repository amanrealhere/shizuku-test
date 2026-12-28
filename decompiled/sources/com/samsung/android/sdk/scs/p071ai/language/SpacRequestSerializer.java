package com.samsung.android.sdk.scs.p071ai.language;

import android.os.ParcelFileDescriptor;
import androidx.fragment.app.C0422a2;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.completions.ChatCompletionStreamOptions;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionAllowedTools;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionContentPart;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionCreateParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageParam;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageToolCall;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionTool;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionToolChoiceOption;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.FunctionDefinition;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacComputeOptions;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageData;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageEditParams;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p610zc.C13107k;
import p610zc.C13109m;
import p610zc.C13111o;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes2.dex */
final class SpacRequestSerializer {
    private static final C13107k GSON = new C13107k();
    private static final int INLINE_MEDIA_BYTES = 65536;

    public static final class AttachmentCollector {
        private final ArrayList<ParcelFileDescriptor> owned;
        private final LinkedHashMap<String, ParcelFileDescriptor> values;

        public /* synthetic */ AttachmentCollector(int i11) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String add(ParcelFileDescriptor parcelFileDescriptor) {
            String str = "attachment-" + this.values.size();
            this.values.put(str, parcelFileDescriptor);
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String addString(String str) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            try {
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                this.owned.add(parcelFileDescriptorArrCreatePipe[0]);
                String strAdd = add(parcelFileDescriptorArrCreatePipe[0]);
                Thread thread = new Thread(new RunnableC3010q(0, parcelFileDescriptorArrCreatePipe, bytes), "SCS-SPAC-media");
                thread.setDaemon(true);
                thread.start();
                return strAdd;
            } catch (IOException e2) {
                throw new IllegalArgumentException("Unable to transport media string", e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void closeOwned() {
            Iterator<ParcelFileDescriptor> it = this.owned.iterator();
            while (it.hasNext()) {
                try {
                    it.next().close();
                } catch (IOException unused) {
                }
            }
            this.owned.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$addString$0(ParcelFileDescriptor[] parcelFileDescriptorArr, byte[] bArr) {
            try {
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArr[1]);
                try {
                    autoCloseOutputStream.write(bArr);
                    autoCloseOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        autoCloseOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SpacRequestPayload payload(C13113q c13113q) {
            C13107k c13107k = SpacRequestSerializer.GSON;
            c13107k.getClass();
            StringBuilder sb2 = new StringBuilder();
            try {
                c13107k.m22578k(c13113q, c13107k.m22576i(new C0422a2(sb2)));
                return new SpacRequestPayload(sb2.toString(), this.values, this.owned);
            } catch (IOException e2) {
                throw new C13111o(e2);
            }
        }

        private AttachmentCollector() {
            this.values = new LinkedHashMap<>();
            this.owned = new ArrayList<>();
        }
    }

    private SpacRequestSerializer() {
    }

    private static void addMediaString(C13113q c13113q, String str, String str2, AttachmentCollector attachmentCollector) {
        if (str2.getBytes(StandardCharsets.UTF_8).length > 65536) {
            c13113q.m22593y("stringAttachmentId", attachmentCollector.addString(str2));
        } else {
            c13113q.m22593y(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$10(C13113q c13113q, List list) {
        C13109m c13109m = new C13109m();
        list.forEach(new C3007n(c13109m, 1));
        c13113q.m22590v("tools", c13109m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$11(C13113q c13113q, ChatCompletionToolChoiceOption chatCompletionToolChoiceOption) {
        c13113q.m22590v("toolChoice", serializeTypedToolChoice(chatCompletionToolChoiceOption));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$13(C13113q c13113q, ChatCompletionStreamOptions chatCompletionStreamOptions) {
        C13113q c13113q2 = new C13113q();
        if (chatCompletionStreamOptions.includeUsage() != null) {
            c13113q2.m22592x("includeUsage", chatCompletionStreamOptions.includeUsage());
        }
        c13113q.m22590v("streamOptions", c13113q2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$14(C13113q c13113q, SpacComputeOptions spacComputeOptions) {
        C13113q c13113q2 = new C13113q();
        c13113q2.m22592x("allowComputeNodeAffinity", Boolean.valueOf(spacComputeOptions.allowComputeNodeAffinity()));
        c13113q.m22590v("computeOptions", c13113q2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$15(C13109m c13109m, AttachmentCollector attachmentCollector, ImageData imageData) {
        c13109m.m22584v(serializeImageData(imageData, attachmentCollector));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$16(C13113q c13113q, AttachmentCollector attachmentCollector, ImageData imageData) {
        c13113q.m22590v(ImageConst.PARAM_MODE_WALLPAPER_MASK, serializeImageData(imageData, attachmentCollector));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$4(C13113q c13113q, List list) {
        c13113q.m22590v("stop", GSON.m22580m(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$8(C13113q c13113q, Map map) {
        c13113q.m22590v("additionalParameters", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$9(C13109m c13109m, ChatCompletionTool chatCompletionTool) {
        c13109m.m22584v(serializeTypedTool(chatCompletionTool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeToolCalls$31(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeToolCalls$32(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$18(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$20(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$22(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$24(C13113q c13113q, List list) {
        c13113q.m22590v("toolCalls", serializeToolCalls(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$25(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$26(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedMessage$27(C13109m c13109m, AttachmentCollector attachmentCollector, ChatCompletionContentPart chatCompletionContentPart) {
        c13109m.m22584v(serializeTypedContent(chatCompletionContentPart, attachmentCollector));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedTool$34(C13113q c13113q, Map map) {
        c13113q.m22590v("parameters", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedTool$36(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedTool$37(C13113q c13113q, Map map) {
        c13113q.m22590v("extraFields", GSON.m22580m(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serializeTypedToolChoice$38(C13109m c13109m, ChatCompletionAllowedTools.Tool tool) {
        c13109m.m22584v(GSON.m22580m(tool.additionalProperties()));
    }

    public static SpacRequestPayload serialize(ChatCompletionCreateParams chatCompletionCreateParams) {
        AttachmentCollector attachmentCollector = new AttachmentCollector(0);
        try {
            C13113q c13113q = new C13113q();
            c13113q.m22593y("operation", typedChatOperation(chatCompletionCreateParams));
            if (chatCompletionCreateParams.model() != null) {
                c13113q.m22593y("model", chatCompletionCreateParams.model());
            }
            C13109m c13109m = new C13109m();
            Iterator<ChatCompletionMessageParam> it = chatCompletionCreateParams.messages().iterator();
            while (it.hasNext()) {
                c13109m.m22584v(serializeTypedMessage(it.next(), attachmentCollector));
            }
            c13113q.m22590v("messages", c13109m);
            chatCompletionCreateParams.maxTokens().ifPresent(new C3006m(c13113q, 11));
            chatCompletionCreateParams.temperature().ifPresent(new C3006m(c13113q, 16));
            chatCompletionCreateParams.topP().ifPresent(new C3006m(c13113q, 17));
            chatCompletionCreateParams.m9070n().ifPresent(new C3006m(c13113q, 18));
            chatCompletionCreateParams.stop().ifPresent(new C3006m(c13113q, 19));
            chatCompletionCreateParams.presencePenalty().ifPresent(new C3006m(c13113q, 21));
            chatCompletionCreateParams.frequencyPenalty().ifPresent(new C3006m(c13113q, 22));
            chatCompletionCreateParams.user().ifPresent(new C3006m(c13113q, 23));
            chatCompletionCreateParams.additionalParameters().ifPresent(new C3006m(c13113q, 24));
            chatCompletionCreateParams.tools().ifPresent(new C3006m(c13113q, 25));
            chatCompletionCreateParams.toolChoice().ifPresent(new C3006m(c13113q, 12));
            chatCompletionCreateParams.parallelToolCalls().ifPresent(new C3006m(c13113q, 13));
            chatCompletionCreateParams.streamOptions().ifPresent(new C3006m(c13113q, 14));
            chatCompletionCreateParams.spacComputeOptions().ifPresent(new C3006m(c13113q, 15));
            return attachmentCollector.payload(c13113q);
        } catch (RuntimeException e2) {
            attachmentCollector.closeOwned();
            throw e2;
        }
    }

    private static C13113q serializeImageData(ImageData imageData, AttachmentCollector attachmentCollector) {
        C13113q c13113q = new C13113q();
        c13113q.m22593y("mimeType", imageData.mimeType());
        if (imageData.file().isPresent()) {
            c13113q.m22593y("attachmentId", attachmentCollector.add(imageData.file().get()));
            return c13113q;
        }
        addMediaString(c13113q, "bytesBase64Encoded", imageData.bytesBase64Encoded(), attachmentCollector);
        return c13113q;
    }

    private static C13109m serializeToolCalls(List<ChatCompletionMessageToolCall> list) {
        C13109m c13109m = new C13109m();
        Iterator<ChatCompletionMessageToolCall> it = list.iterator();
        while (it.hasNext()) {
            ChatCompletionMessageToolCall.Function functionAsFunction = it.next().asFunction();
            C13113q c13113q = new C13113q();
            c13113q.m22593y("id", functionAsFunction.mo9109id());
            c13113q.m22593y("type", "function");
            C13113q c13113q2 = new C13113q();
            c13113q2.m22593y("name", functionAsFunction.function().name());
            c13113q2.m22593y("arguments", functionAsFunction.function().arguments());
            functionAsFunction.function().extraFields().ifPresent(new C3006m(c13113q2, 26));
            functionAsFunction.extraFields().ifPresent(new C3006m(c13113q, 27));
            c13113q.m22590v("function", c13113q2);
            c13109m.m22584v(c13113q);
        }
        return c13109m;
    }

    private static C13113q serializeTypedContent(ChatCompletionContentPart chatCompletionContentPart, AttachmentCollector attachmentCollector) {
        C13113q c13113q = new C13113q();
        if (chatCompletionContentPart instanceof ChatCompletionContentPart.Text) {
            c13113q.m22593y("type", "text");
            c13113q.m22593y("text", ((ChatCompletionContentPart.Text) chatCompletionContentPart).text());
            return c13113q;
        }
        if (chatCompletionContentPart instanceof ChatCompletionContentPart.ImageUrl) {
            ChatCompletionContentPart.ImageUrl imageUrl = (ChatCompletionContentPart.ImageUrl) chatCompletionContentPart;
            c13113q.m22593y("type", "image");
            if (imageUrl.file().isPresent()) {
                c13113q.m22593y("attachmentId", attachmentCollector.add(imageUrl.file().get()));
                c13113q.m22593y("mimeType", imageUrl.mimeType().orElse("image/jpeg"));
            } else {
                addMediaString(c13113q, "url", imageUrl.url(), attachmentCollector);
            }
            imageUrl.detail().ifPresent(new C3009p(c13113q, 0));
            return c13113q;
        }
        if (chatCompletionContentPart instanceof ChatCompletionContentPart.VideoUrl) {
            ChatCompletionContentPart.VideoUrl videoUrl = (ChatCompletionContentPart.VideoUrl) chatCompletionContentPart;
            c13113q.m22593y("type", "video");
            if (videoUrl.file().isPresent()) {
                c13113q.m22593y("attachmentId", attachmentCollector.add(videoUrl.file().get()));
                c13113q.m22593y("mimeType", videoUrl.mimeType().orElse("video/mp4"));
            } else {
                addMediaString(c13113q, "url", videoUrl.url(), attachmentCollector);
            }
            videoUrl.detail().ifPresent(new C3009p(c13113q, 1));
            return c13113q;
        }
        if (!(chatCompletionContentPart instanceof ChatCompletionContentPart.InputAudio)) {
            throw new IllegalArgumentException("Unsupported content part");
        }
        ChatCompletionContentPart.InputAudio inputAudio = (ChatCompletionContentPart.InputAudio) chatCompletionContentPart;
        c13113q.m22593y("type", "audio");
        if (inputAudio.file().isPresent()) {
            c13113q.m22593y("attachmentId", attachmentCollector.add(inputAudio.file().get()));
        } else {
            addMediaString(c13113q, "data", inputAudio.data(), attachmentCollector);
        }
        inputAudio.format().ifPresent(new C3009p(c13113q, 2));
        return c13113q;
    }

    private static C13113q serializeTypedMessage(ChatCompletionMessageParam chatCompletionMessageParam, AttachmentCollector attachmentCollector) {
        ChatCompletionMessageParam.Content content;
        C13113q c13113q = new C13113q();
        c13113q.m22593y("role", chatCompletionMessageParam.role().asString());
        if (chatCompletionMessageParam instanceof ChatCompletionMessageParam.Developer) {
            ChatCompletionMessageParam.Developer developer = (ChatCompletionMessageParam.Developer) chatCompletionMessageParam;
            content = developer.content();
            developer.name().ifPresent(new C3009p(c13113q, 3));
            developer.extraFields().ifPresent(new C3006m(c13113q, 1));
        } else if (chatCompletionMessageParam instanceof ChatCompletionMessageParam.System) {
            ChatCompletionMessageParam.System system = (ChatCompletionMessageParam.System) chatCompletionMessageParam;
            content = system.content();
            system.name().ifPresent(new C3006m(c13113q, 2));
            system.extraFields().ifPresent(new C3006m(c13113q, 3));
        } else if (chatCompletionMessageParam instanceof ChatCompletionMessageParam.User) {
            ChatCompletionMessageParam.User user = (ChatCompletionMessageParam.User) chatCompletionMessageParam;
            content = user.content();
            user.name().ifPresent(new C3006m(c13113q, 4));
            user.extraFields().ifPresent(new C3006m(c13113q, 5));
        } else if (chatCompletionMessageParam instanceof ChatCompletionMessageParam.Assistant) {
            ChatCompletionMessageParam.Assistant assistant = (ChatCompletionMessageParam.Assistant) chatCompletionMessageParam;
            content = assistant.content();
            assistant.name().ifPresent(new C3006m(c13113q, 6));
            assistant.toolCalls().ifPresent(new C3006m(c13113q, 7));
            assistant.extraFields().ifPresent(new C3006m(c13113q, 8));
        } else if (chatCompletionMessageParam instanceof ChatCompletionMessageParam.Tool) {
            ChatCompletionMessageParam.Tool tool = (ChatCompletionMessageParam.Tool) chatCompletionMessageParam;
            content = tool.content();
            c13113q.m22593y("toolCallId", tool.toolCallId());
            tool.extraFields().ifPresent(new C3006m(c13113q, 9));
        } else {
            content = null;
        }
        if (content instanceof ChatCompletionMessageParam.Content.Text) {
            c13113q.m22593y("content", ((ChatCompletionMessageParam.Content.Text) content).text());
            return c13113q;
        }
        if (content instanceof ChatCompletionMessageParam.Content.Parts) {
            C13109m c13109m = new C13109m();
            ((ChatCompletionMessageParam.Content.Parts) content).parts().forEach(new C3008o(c13109m, attachmentCollector, 1));
            c13113q.m22590v("content", c13109m);
        }
        return c13113q;
    }

    private static C13113q serializeTypedTool(ChatCompletionTool chatCompletionTool) {
        ChatCompletionTool.Function functionAsFunction = chatCompletionTool.asFunction();
        FunctionDefinition functionDefinitionFunction = functionAsFunction.function();
        C13113q c13113q = new C13113q();
        c13113q.m22593y("name", functionDefinitionFunction.name());
        functionDefinitionFunction.description().ifPresent(new C3006m(c13113q, 0));
        functionDefinitionFunction.parameters().ifPresent(new C3006m(c13113q, 10));
        functionDefinitionFunction.strict().ifPresent(new C3006m(c13113q, 20));
        functionDefinitionFunction.extraFields().ifPresent(new C3006m(c13113q, 28));
        C13113q c13113q2 = new C13113q();
        c13113q2.m22593y("type", "function");
        c13113q2.m22590v("function", c13113q);
        functionAsFunction.extraFields().ifPresent(new C3006m(c13113q2, 29));
        return c13113q2;
    }

    private static JsonElement serializeTypedToolChoice(ChatCompletionToolChoiceOption chatCompletionToolChoiceOption) {
        if (chatCompletionToolChoiceOption.isAuto()) {
            return GSON.m22580m(chatCompletionToolChoiceOption.asAuto().mode().name().toLowerCase());
        }
        C13113q c13113q = new C13113q();
        if (chatCompletionToolChoiceOption.isNamedToolChoice()) {
            c13113q.m22593y("type", "function");
            C13113q c13113q2 = new C13113q();
            c13113q2.m22593y("name", chatCompletionToolChoiceOption.asNamedToolChoice().function().name());
            c13113q.m22590v("function", c13113q2);
            return c13113q;
        }
        if (chatCompletionToolChoiceOption.isNamedToolChoiceCustom()) {
            c13113q.m22593y("type", "custom");
            C13113q c13113q3 = new C13113q();
            c13113q3.m22593y("name", chatCompletionToolChoiceOption.asNamedToolChoiceCustom().custom().name());
            c13113q.m22590v("custom", c13113q3);
            return c13113q;
        }
        if (!chatCompletionToolChoiceOption.isAllowedToolChoice()) {
            throw new IllegalArgumentException("Unsupported tool choice");
        }
        c13113q.m22593y("type", "allowed_tools");
        ChatCompletionAllowedTools chatCompletionAllowedToolsAllowedTools = chatCompletionToolChoiceOption.asAllowedToolChoice().allowedTools();
        C13113q c13113q4 = new C13113q();
        c13113q4.m22593y("mode", chatCompletionAllowedToolsAllowedTools.mode().name().toLowerCase());
        C13109m c13109m = new C13109m();
        chatCompletionAllowedToolsAllowedTools.tools().forEach(new C3007n(c13109m, 0));
        c13113q4.m22590v("tools", c13109m);
        c13113q.m22590v("allowedTools", c13113q4);
        return c13113q;
    }

    private static String typedChatOperation(ChatCompletionCreateParams chatCompletionCreateParams) {
        for (ChatCompletionMessageParam chatCompletionMessageParam : chatCompletionCreateParams.messages()) {
            ChatCompletionMessageParam.Content content = chatCompletionMessageParam instanceof ChatCompletionMessageParam.User ? ((ChatCompletionMessageParam.User) chatCompletionMessageParam).content() : null;
            if (content instanceof ChatCompletionMessageParam.Content.Parts) {
                for (ChatCompletionContentPart chatCompletionContentPart : ((ChatCompletionMessageParam.Content.Parts) content).parts()) {
                    if (chatCompletionContentPart instanceof ChatCompletionContentPart.ImageUrl) {
                        return "chat.image";
                    }
                    if (chatCompletionContentPart instanceof ChatCompletionContentPart.VideoUrl) {
                        return "chat.video";
                    }
                    if (chatCompletionContentPart instanceof ChatCompletionContentPart.InputAudio) {
                        return "chat.audio";
                    }
                }
            }
        }
        return "chat.text";
    }

    public static SpacRequestPayload serialize(ImageEditParams imageEditParams) {
        AttachmentCollector attachmentCollector = new AttachmentCollector(0);
        try {
            C13113q c13113q = new C13113q();
            String strOrElse = imageEditParams.model().orElse(null);
            c13113q.m22593y("operation", "image.edit");
            if (strOrElse != null) {
                c13113q.m22593y("model", strOrElse);
            }
            c13113q.m22593y("prompt", imageEditParams.prompt());
            C13109m c13109m = new C13109m();
            imageEditParams.image().forEach(new C3008o(c13109m, attachmentCollector, 0));
            c13113q.m22590v("images", c13109m);
            imageEditParams.mask().ifPresent(new C3008o(c13113q, attachmentCollector, 2));
            if (!imageEditParams.additionalParameters().isEmpty()) {
                c13113q.m22590v("additionalParameters", GSON.m22580m(imageEditParams.additionalParameters()));
            }
            return attachmentCollector.payload(c13113q);
        } catch (RuntimeException e2) {
            attachmentCollector.closeOwned();
            throw e2;
        }
    }
}
