package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatCompletionsClient;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.l */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3005l implements ChatClient, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18380b;

    public /* synthetic */ C3005l(int i11, Object obj) {
        this.f18379a = i11;
        this.f18380b = obj;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatClient
    public ChatCompletionsClient completions() {
        return SpacClientFacades.lambda$chat$0((ChatCompletionsClient) this.f18380b);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i11 = this.f18379a;
        Object obj = this.f18380b;
        switch (i11) {
            case 1:
                ((Corrector) obj).lambda$release$2(task);
                break;
            case 2:
                ((EmojiAugmentor) obj).lambda$release$2(task);
                break;
            case 3:
                ((Extractor) obj).lambda$release$4(task);
                break;
            case 4:
                ((LlmClient) obj).lambda$release$3(task);
                break;
            case 5:
                ((SmartCoverer) obj).lambda$release$2(task);
                break;
            case 6:
                ((SmartReplyer) obj).lambda$release$4(task);
                break;
            case 7:
                ((Suggester) obj).lambda$release$6(task);
                break;
            case 8:
                ((SuggesterForExternal) obj).lambda$release$1(task);
                break;
            case 9:
                ((Summarizer) obj).lambda$release$4(task);
                break;
            case 10:
                ((ToneConverter) obj).lambda$release$3(task);
                break;
            default:
                ((WritingComposer) obj).lambda$release$3(task);
                break;
        }
    }
}
