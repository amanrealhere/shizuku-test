package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.spac.chat.completions.ChatCompletionStreamOptions;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionToolChoiceOption;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacComputeOptions;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import p610zc.C13113q;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.m */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3006m implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13113q f18382b;

    public /* synthetic */ C3006m(C13113q c13113q, int i11) {
        this.f18381a = i11;
        this.f18382b = c13113q;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18381a;
        C13113q c13113q = this.f18382b;
        switch (i11) {
            case 0:
                c13113q.m22593y("description", (String) obj);
                break;
            case 1:
                SpacRequestSerializer.lambda$serializeTypedMessage$18(c13113q, (Map) obj);
                break;
            case 2:
                c13113q.m22593y("name", (String) obj);
                break;
            case 3:
                SpacRequestSerializer.lambda$serializeTypedMessage$20(c13113q, (Map) obj);
                break;
            case 4:
                c13113q.m22593y("name", (String) obj);
                break;
            case 5:
                SpacRequestSerializer.lambda$serializeTypedMessage$22(c13113q, (Map) obj);
                break;
            case 6:
                c13113q.m22593y("name", (String) obj);
                break;
            case 7:
                SpacRequestSerializer.lambda$serializeTypedMessage$24(c13113q, (List) obj);
                break;
            case 8:
                SpacRequestSerializer.lambda$serializeTypedMessage$25(c13113q, (Map) obj);
                break;
            case 9:
                SpacRequestSerializer.lambda$serializeTypedMessage$26(c13113q, (Map) obj);
                break;
            case 10:
                SpacRequestSerializer.lambda$serializeTypedTool$34(c13113q, (Map) obj);
                break;
            case 11:
                c13113q.m22591w((Integer) obj, "maxTokens");
                break;
            case 12:
                SpacRequestSerializer.lambda$serialize$11(c13113q, (ChatCompletionToolChoiceOption) obj);
                break;
            case 13:
                c13113q.m22592x("parallelToolCalls", (Boolean) obj);
                break;
            case 14:
                SpacRequestSerializer.lambda$serialize$13(c13113q, (ChatCompletionStreamOptions) obj);
                break;
            case 15:
                SpacRequestSerializer.lambda$serialize$14(c13113q, (SpacComputeOptions) obj);
                break;
            case 16:
                c13113q.m22591w((Double) obj, "temperature");
                break;
            case 17:
                c13113q.m22591w((Double) obj, "topP");
                break;
            case 18:
                c13113q.m22591w((Integer) obj, "n");
                break;
            case 19:
                SpacRequestSerializer.lambda$serialize$4(c13113q, (List) obj);
                break;
            case 20:
                c13113q.m22592x("strict", (Boolean) obj);
                break;
            case 21:
                c13113q.m22591w((Double) obj, "presencePenalty");
                break;
            case 22:
                c13113q.m22591w((Double) obj, "frequencyPenalty");
                break;
            case 23:
                c13113q.m22593y("user", (String) obj);
                break;
            case 24:
                SpacRequestSerializer.lambda$serialize$8(c13113q, (Map) obj);
                break;
            case 25:
                SpacRequestSerializer.lambda$serialize$10(c13113q, (List) obj);
                break;
            case 26:
                SpacRequestSerializer.lambda$serializeToolCalls$31(c13113q, (Map) obj);
                break;
            case 27:
                SpacRequestSerializer.lambda$serializeToolCalls$32(c13113q, (Map) obj);
                break;
            case 28:
                SpacRequestSerializer.lambda$serializeTypedTool$36(c13113q, (Map) obj);
                break;
            default:
                SpacRequestSerializer.lambda$serializeTypedTool$37(c13113q, (Map) obj);
                break;
        }
    }
}
