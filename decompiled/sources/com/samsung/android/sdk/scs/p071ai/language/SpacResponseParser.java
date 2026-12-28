package com.samsung.android.sdk.scs.p071ai.language;

import android.os.ParcelFileDescriptor;
import com.google.gson.JsonElement;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletion;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionChunk;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessage;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionMessageToolCall;
import com.samsung.android.sdk.scs.p071ai.language.spac.completions.CompletionUsage;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.Image;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageUsage;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImagesResponse;
import gd.C5130a;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p578y9.AbstractC12634sf;
import p610zc.C13107k;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes2.dex */
final class SpacResponseParser {
    private static final C13107k GSON = new C13107k();

    private SpacResponseParser() {
    }

    private static C13109m array(C13113q c13113q, String... strArr) {
        for (String str : strArr) {
            if (c13113q.f48318a.containsKey(str)) {
                JsonElement jsonElementM22587A = c13113q.m22587A(str);
                jsonElementM22587A.getClass();
                if (jsonElementM22587A instanceof C13109m) {
                    return c13113q.m22588B(str);
                }
            }
        }
        return new C13109m();
    }

    public static ChatCompletion chat(SpacResult spacResult) {
        C13113q c13113qObject = object(spacResult.getResponseJson());
        ChatCompletion.Builder builderModel = ChatCompletion.builder().m8999id(string(c13113qObject, "id", "")).object(string(c13113qObject, "object", "chat.completion")).created(Long.valueOf(number(c13113qObject, "created", 0L))).model(string(c13113qObject, "model", ""));
        Iterator it = array(c13113qObject, "choices").f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            ChatCompletion.Choice.Builder builderExtraFields = ChatCompletion.Choice.builder().index(integer(c13113qM3825q, "index", 0)).message(message(c13113qM3825q.m22589C(Contract.MESSAGE))).finishReason(nullableString(c13113qM3825q, "finishReason", "finish_reason")).extraFields(extra(c13113qM3825q, "index", Contract.MESSAGE, "finishReason", "finish_reason", "logprobs"));
            C13113q c13113qChild = child(c13113qM3825q, "logprobs");
            if (c13113qChild != null) {
                builderExtraFields.logprobs(logprobs(c13113qChild));
            }
            builderModel.addChoice(builderExtraFields.build());
        }
        if (c13113qObject.f48318a.containsKey("usage")) {
            JsonElement jsonElementM22587A = c13113qObject.m22587A("usage");
            jsonElementM22587A.getClass();
            if (jsonElementM22587A instanceof C13113q) {
                builderModel.usage(completionUsage(c13113qObject.m22589C("usage")));
            }
        }
        return builderModel.build();
    }

    private static C13113q child(C13113q c13113q, String... strArr) {
        for (String str : strArr) {
            if (c13113q.f48318a.containsKey(str)) {
                JsonElement jsonElementM22587A = c13113q.m22587A(str);
                jsonElementM22587A.getClass();
                if (jsonElementM22587A instanceof C13113q) {
                    return c13113q.m22589C(str);
                }
            }
        }
        return null;
    }

    public static ChatCompletionChunk chunk(SpacResult spacResult) {
        C13113q c13113qObject = object(spacResult.getResponseJson());
        ChatCompletionChunk.Builder builderExtraFields = ChatCompletionChunk.builder().m9025id(string(c13113qObject, "id", "")).object(string(c13113qObject, "object", "chat.completion.chunk")).created(Long.valueOf(number(c13113qObject, "created", 0L))).model(string(c13113qObject, "model", "")).systemFingerprint(nullableString(c13113qObject, "systemFingerprint", "system_fingerprint")).extraFields(extra(c13113qObject, "id", "object", "created", "model", "choices", "usage", "systemFingerprint", "system_fingerprint", "metadata"));
        Iterator it = array(c13113qObject, "choices").f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            ChatCompletionChunk.Choice.Builder builderExtraFields2 = ChatCompletionChunk.Choice.builder().index(integer(c13113qM3825q, "index", 0)).delta(delta(c13113qM3825q.m22589C("delta"))).finishReason(nullableString(c13113qM3825q, "finishReason", "finish_reason")).extraFields(extra(c13113qM3825q, "index", "delta", "finishReason", "finish_reason", "logprobs"));
            C13113q c13113qChild = child(c13113qM3825q, "logprobs");
            if (c13113qChild != null) {
                builderExtraFields2.logprobs(logprobs(c13113qChild));
            }
            builderExtraFields.addChoice(builderExtraFields2.build());
        }
        if (c13113qObject.f48318a.containsKey("usage")) {
            JsonElement jsonElementM22587A = c13113qObject.m22587A("usage");
            jsonElementM22587A.getClass();
            if (jsonElementM22587A instanceof C13113q) {
                builderExtraFields.usage(chunkUsage(c13113qObject.m22589C("usage")));
            }
        }
        if (c13113qObject.f48318a.containsKey("metadata")) {
            JsonElement jsonElementM22587A2 = c13113qObject.m22587A("metadata");
            jsonElementM22587A2.getClass();
            if (jsonElementM22587A2 instanceof C13113q) {
                C13113q c13113qM22589C = c13113qObject.m22589C("metadata");
                builderExtraFields.metadata(ChatCompletionChunk.Metadata.builder().weightVersion(string(c13113qM22589C, "weightVersion", string(c13113qM22589C, "weight_version", ""))).extraFields(extra(c13113qM22589C, "weightVersion", "weight_version")).build());
            }
        }
        return builderExtraFields.build();
    }

    private static ChatCompletionChunk.Usage chunkUsage(C13113q c13113q) {
        ChatCompletionChunk.Usage.Builder builder = ChatCompletionChunk.Usage.builder().promptTokens(Integer.valueOf(integer(c13113q, "promptTokens", integer(c13113q, "prompt_tokens", 0)))).completionTokens(Integer.valueOf(integer(c13113q, "completionTokens", integer(c13113q, "completion_tokens", 0)))).totalTokens(Integer.valueOf(integer(c13113q, "totalTokens", integer(c13113q, "total_tokens", 0))));
        C13113q c13113qChild = child(c13113q, "promptTokensDetails", "prompt_tokens_details");
        if (c13113qChild != null) {
            builder.promptTokensDetails(CompletionUsage.PromptTokensDetails.builder().cachedTokens(integerObject(c13113qChild, "cachedTokens", "cached_tokens")).audioTokens(integerObject(c13113qChild, "audioTokens", "audio_tokens")).extraFields(extra(c13113qChild, "cachedTokens", "cached_tokens", "audioTokens", "audio_tokens")).build());
        }
        C13113q c13113qChild2 = child(c13113q, "completionTokensDetails", "completion_tokens_details");
        if (c13113qChild2 != null) {
            builder.completionTokensDetails(completionDetails(c13113qChild2));
        }
        builder.extraFields(extra(c13113q, "promptTokens", "prompt_tokens", "completionTokens", "completion_tokens", "totalTokens", "total_tokens", "promptTokensDetails", "prompt_tokens_details", "completionTokensDetails", "completion_tokens_details"));
        return builder.build();
    }

    private static CompletionUsage.CompletionTokensDetails completionDetails(C13113q c13113q) {
        return CompletionUsage.CompletionTokensDetails.builder().reasoningTokens(integerObject(c13113q, "reasoningTokens", "reasoning_tokens")).audioTokens(integerObject(c13113q, "audioTokens", "audio_tokens")).acceptedPredictionTokens(integerObject(c13113q, "acceptedPredictionTokens", "accepted_prediction_tokens")).rejectedPredictionTokens(integerObject(c13113q, "rejectedPredictionTokens", "rejected_prediction_tokens")).extraFields(extra(c13113q, "reasoningTokens", "reasoning_tokens", "audioTokens", "audio_tokens", "acceptedPredictionTokens", "accepted_prediction_tokens", "rejectedPredictionTokens", "rejected_prediction_tokens")).build();
    }

    private static ChatCompletion.Usage completionUsage(C13113q c13113q) {
        ChatCompletion.Usage.Builder builderExtraFields = ChatCompletion.Usage.builder().promptTokens(Integer.valueOf(integer(c13113q, "promptTokens", integer(c13113q, "prompt_tokens", 0)))).completionTokens(Integer.valueOf(integer(c13113q, "completionTokens", integer(c13113q, "completion_tokens", 0)))).totalTokens(Integer.valueOf(integer(c13113q, "totalTokens", integer(c13113q, "total_tokens", 0)))).extraFields(extra(c13113q, "promptTokens", "prompt_tokens", "completionTokens", "completion_tokens", "totalTokens", "total_tokens", "promptTokensDetails", "prompt_tokens_details", "completionTokensDetails", "completion_tokens_details"));
        C13113q c13113qChild = child(c13113q, "promptTokensDetails", "prompt_tokens_details");
        C13113q c13113qChild2 = child(c13113q, "completionTokensDetails", "completion_tokens_details");
        if (c13113qChild != null) {
            builderExtraFields.promptTokensDetails(promptDetails(c13113qChild));
        }
        if (c13113qChild2 != null) {
            builderExtraFields.completionTokensDetails(completionDetails(c13113qChild2));
        }
        return builderExtraFields.build();
    }

    private static ChatCompletionChunk.Delta delta(C13113q c13113q) {
        if (c13113q == null) {
            c13113q = new C13113q();
        }
        ChatCompletionChunk.Delta.Builder builderRefusal = ChatCompletionChunk.Delta.builder().role(nullableString(c13113q, "role")).content(nullableString(c13113q, "content")).refusal(nullableString(c13113q, "refusal"));
        Iterator it = array(c13113q, "toolCalls", "tool_calls").f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            C13113q c13113qM22589C = c13113qM3825q.f48318a.containsKey("function") ? c13113qM3825q.m22589C("function") : new C13113q();
            builderRefusal.addToolCall(ChatCompletionChunk.Delta.ToolCall.builder().index(integer(c13113qM3825q, "index", 0)).m9045id(nullableString(c13113qM3825q, "id")).type(nullableString(c13113qM3825q, "type")).function(ChatCompletionChunk.Delta.ToolCall.Function.builder().name(nullableString(c13113qM22589C, "name")).arguments(nullableString(c13113qM22589C, "arguments")).extraFields(extra(c13113qM22589C, "name", "arguments")).build()).extraFields(extra(c13113qM3825q, "index", "id", "type", "function")).build());
        }
        return builderRefusal.build();
    }

    private static double doubleValue(C13113q c13113q, String str, double d11) {
        if (c13113q.f48318a.containsKey(str)) {
            JsonElement jsonElementM22587A = c13113q.m22587A(str);
            jsonElementM22587A.getClass();
            if (!(jsonElementM22587A instanceof C13112p)) {
                return c13113q.m22587A(str).mo3821j();
            }
        }
        return d11;
    }

    private static Map<String, Object> extra(C13113q c13113q, String... strArr) {
        C13113q c13113qMo3818e = c13113q.mo3818e();
        for (String str : strArr) {
        }
        C13107k c13107k = GSON;
        c13107k.getClass();
        Map<String, Object> map = (Map) c13107k.m22568a(c13113qMo3818e, C5130a.get(Map.class));
        return map == null ? Collections.EMPTY_MAP : map;
    }

    private static ImageUsage.TokenUsageDetails imageTokenDetails(C13113q c13113q) {
        return ImageUsage.TokenUsageDetails.builder().imageTokens(longObject(c13113q, "imageTokens", "image_tokens")).textTokens(longObject(c13113q, "textTokens", "text_tokens")).build();
    }

    private static ImageUsage imageUsage(C13113q c13113q) {
        ImageUsage.Builder builder = ImageUsage.builder().inputTokens(longObject(c13113q, "inputTokens", "input_tokens")).outputTokens(longObject(c13113q, "outputTokens", "output_tokens")).totalTokens(longObject(c13113q, "totalTokens", "total_tokens"));
        C13113q c13113qChild = child(c13113q, "inputTokensDetails", "input_tokens_details");
        C13113q c13113qChild2 = child(c13113q, "outputTokensDetails", "output_tokens_details");
        if (c13113qChild != null) {
            builder.inputTokensDetails(imageTokenDetails(c13113qChild));
        }
        if (c13113qChild2 != null) {
            builder.outputTokensDetails(imageTokenDetails(c13113qChild2));
        }
        return builder.build();
    }

    public static ImagesResponse images(SpacResult spacResult) {
        C13113q c13113qObject = object(spacResult.getResponseJson());
        ImagesResponse.Builder size = ImagesResponse.builder().created(number(c13113qObject, "created", 0L)).background(nullableString(c13113qObject, ActionHandler.ACTION_BACKGROUND)).outputFormat(nullableString(c13113qObject, "outputFormat", IParameterKey.DST_FMT)).quality(nullableString(c13113qObject, "quality")).size(nullableString(c13113qObject, CaptureRoutineContract.Tool.PARAM_SIZE));
        Iterator it = array(c13113qObject, "data").f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            Image.Builder builderRevisedPrompt = Image.builder().url(nullableString(c13113qM3825q, "url")).b64Json(nullableString(c13113qM3825q, "b64Json", "b64_json")).revisedPrompt(nullableString(c13113qM3825q, "revisedPrompt", "revised_prompt"));
            String strNullableString = nullableString(c13113qM3825q, "attachmentId");
            if (strNullableString != null && spacResult.getAttachments().containsKey(strNullableString)) {
                try {
                    builderRevisedPrompt.file(ParcelFileDescriptor.dup(spacResult.getAttachments().get(strNullableString).getFileDescriptor()));
                } catch (IOException e2) {
                    throw new IllegalArgumentException("Unable to duplicate image result", e2);
                }
            }
            size.addData(builderRevisedPrompt.build());
        }
        C13113q c13113qChild = child(c13113qObject, "usage");
        if (c13113qChild != null) {
            size.usage(imageUsage(c13113qChild));
        }
        return size.build();
    }

    private static int integer(C13113q c13113q, String str, int i11) {
        if (c13113q.f48318a.containsKey(str)) {
            JsonElement jsonElementM22587A = c13113q.m22587A(str);
            jsonElementM22587A.getClass();
            if (!(jsonElementM22587A instanceof C13112p)) {
                return c13113q.m22587A(str).mo3823l();
            }
        }
        return i11;
    }

    private static Integer integerObject(C13113q c13113q, String... strArr) {
        for (String str : strArr) {
            if (c13113q.f48318a.containsKey(str)) {
                JsonElement jsonElementM22587A = c13113q.m22587A(str);
                jsonElementM22587A.getClass();
                if (!(jsonElementM22587A instanceof C13112p)) {
                    return Integer.valueOf(c13113q.m22587A(str).mo3823l());
                }
            }
        }
        return null;
    }

    private static ChatCompletionChunk.ChoiceLogprobs logprobs(C13113q c13113q) {
        ChatCompletionChunk.ChoiceLogprobs.Builder builderExtraFields = ChatCompletionChunk.ChoiceLogprobs.builder().extraFields(extra(c13113q, "content", "refusal"));
        Iterator it = array(c13113q, "content").f48316a.iterator();
        while (it.hasNext()) {
            builderExtraFields.addContent(tokenLogprob(((JsonElement) it.next()).m3825q()));
        }
        Iterator it2 = array(c13113q, "refusal").f48316a.iterator();
        while (it2.hasNext()) {
            builderExtraFields.addRefusal(tokenLogprob(((JsonElement) it2.next()).m3825q()));
        }
        return builderExtraFields.build();
    }

    private static Long longObject(C13113q c13113q, String... strArr) {
        for (String str : strArr) {
            if (c13113q.f48318a.containsKey(str)) {
                JsonElement jsonElementM22587A = c13113q.m22587A(str);
                jsonElementM22587A.getClass();
                if (!(jsonElementM22587A instanceof C13112p)) {
                    return Long.valueOf(c13113q.m22587A(str).mo3827s());
                }
            }
        }
        return null;
    }

    private static ChatCompletionMessage message(C13113q c13113q) {
        if (c13113q == null) {
            c13113q = new C13113q();
        }
        ChatCompletionMessage.Builder builderRefusal = ChatCompletionMessage.builder().role(string(c13113q, "role", "assistant")).content(nullableString(c13113q, "content")).refusal(nullableString(c13113q, "refusal"));
        Iterator<ChatCompletionMessageToolCall> it = toolCalls(array(c13113q, "toolCalls", "tool_calls")).iterator();
        while (it.hasNext()) {
            builderRefusal.addToolCall(it.next());
        }
        return builderRefusal.build();
    }

    private static String nullableString(C13113q c13113q, String... strArr) {
        for (String str : strArr) {
            if (c13113q.f48318a.containsKey(str)) {
                JsonElement jsonElementM22587A = c13113q.m22587A(str);
                jsonElementM22587A.getClass();
                if (!(jsonElementM22587A instanceof C13112p)) {
                    return c13113q.m22587A(str).mo3828t();
                }
            }
        }
        return null;
    }

    private static long number(C13113q c13113q, String str, long j11) {
        if (c13113q.f48318a.containsKey(str)) {
            JsonElement jsonElementM22587A = c13113q.m22587A(str);
            jsonElementM22587A.getClass();
            if (!(jsonElementM22587A instanceof C13112p)) {
                return c13113q.m22587A(str).mo3827s();
            }
        }
        return j11;
    }

    private static C13113q object(String str) {
        JsonElement jsonElementM22163c = AbstractC12634sf.m22163c(str);
        if (jsonElementM22163c instanceof C13113q) {
            return jsonElementM22163c.m3825q();
        }
        throw new IllegalArgumentException("Invalid SPAC response");
    }

    private static CompletionUsage.PromptTokensDetails promptDetails(C13113q c13113q) {
        return CompletionUsage.PromptTokensDetails.builder().cachedTokens(integerObject(c13113q, "cachedTokens", "cached_tokens")).audioTokens(integerObject(c13113q, "audioTokens", "audio_tokens")).extraFields(extra(c13113q, "cachedTokens", "cached_tokens", "audioTokens", "audio_tokens")).build();
    }

    private static String string(C13113q c13113q, String str, String str2) {
        String strNullableString = nullableString(c13113q, str);
        return strNullableString == null ? str2 : strNullableString;
    }

    private static ChatCompletionChunk.TokenLogprob tokenLogprob(C13113q c13113q) {
        ChatCompletionChunk.TokenLogprob.Builder builderLogprob = ChatCompletionChunk.TokenLogprob.builder().token(string(c13113q, ScpmApiContract.Key.TOKEN, "")).logprob(doubleValue(c13113q, "logprob", 0.0d));
        C13107k c13107k = GSON;
        C13109m c13109mArray = array(c13113q, "bytes");
        Type type = new C5130a<List<Integer>>() { // from class: com.samsung.android.sdk.scs.ai.language.SpacResponseParser.1
        }.getType();
        c13107k.getClass();
        ChatCompletionChunk.TokenLogprob.Builder builderExtraFields = builderLogprob.bytes((List) c13107k.m22568a(c13109mArray, C5130a.get(type))).extraFields(extra(c13113q, ScpmApiContract.Key.TOKEN, "logprob", "bytes", "topLogprobs", "top_logprobs"));
        ArrayList arrayList = new ArrayList();
        Iterator it = array(c13113q, "topLogprobs", "top_logprobs").f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            ChatCompletionChunk.TopLogprob.Builder builderLogprob2 = ChatCompletionChunk.TopLogprob.builder().token(string(c13113qM3825q, ScpmApiContract.Key.TOKEN, "")).logprob(doubleValue(c13113qM3825q, "logprob", 0.0d));
            C13107k c13107k2 = GSON;
            C13109m c13109mArray2 = array(c13113qM3825q, "bytes");
            Type type2 = new C5130a<List<Integer>>() { // from class: com.samsung.android.sdk.scs.ai.language.SpacResponseParser.2
            }.getType();
            c13107k2.getClass();
            arrayList.add(builderLogprob2.bytes((List) c13107k2.m22568a(c13109mArray2, C5130a.get(type2))).extraFields(extra(c13113qM3825q, ScpmApiContract.Key.TOKEN, "logprob", "bytes")).build());
        }
        return builderExtraFields.topLogprobs(arrayList).build();
    }

    private static List<ChatCompletionMessageToolCall> toolCalls(C13109m c13109m) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c13109m.f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            C13113q c13113qM22589C = c13113qM3825q.m22589C("function");
            if (c13113qM22589C != null) {
                ChatCompletionMessageToolCall.FunctionCall functionCallBuild = ChatCompletionMessageToolCall.FunctionCall.builder().name(string(c13113qM22589C, "name", "")).arguments(string(c13113qM22589C, "arguments", "")).extraFields(extra(c13113qM22589C, "name", "arguments")).build();
                if (functionCallBuild.name().isEmpty()) {
                    throw new IllegalStateException("name is required");
                }
                ChatCompletionMessageToolCall.Function functionBuild = ChatCompletionMessageToolCall.Function.builder().m9113id(string(c13113qM3825q, "id", "")).function(functionCallBuild).extraFields(extra(c13113qM3825q, "id", "type", "function")).build();
                if (functionBuild.mo9109id().isEmpty()) {
                    throw new IllegalStateException("id is required");
                }
                arrayList.add(functionBuild);
            }
        }
        return arrayList;
    }
}
