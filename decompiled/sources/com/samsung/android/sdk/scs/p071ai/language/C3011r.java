package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.r */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3011r implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18393a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18394b;

    public /* synthetic */ C3011r(int i11, Object obj) {
        this.f18393a = i11;
        this.f18394b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18393a;
        Object obj2 = this.f18394b;
        switch (i11) {
            case 0:
                ((Runnable) obj2).run();
                break;
            case 1:
                ((SpacStreamingTaskImpl.Callback) obj2).enqueue(obj);
                break;
            case 2:
                SpacStreamingTaskImpl.Callback.m8941b((Exception) obj2, (SpacStreamingTaskImpl.Callback) obj);
                break;
            case 3:
                SpacStreamingTaskImpl.Callback.m8941b(obj2, (SpacStreamingTaskImpl.Callback) obj);
                break;
            case 4:
                ((Corrector) obj2).lambda$release$1((LlmServiceObserver2) obj);
                break;
            case 5:
                ((EmojiAugmentor) obj2).lambda$release$1((LlmServiceObserver2) obj);
                break;
            case 6:
                ((Extractor) obj2).lambda$release$3((LlmServiceObserver2) obj);
                break;
            case 7:
                ((LlmClient) obj2).lambda$release$2((LlmServiceObserver2) obj);
                break;
            case 8:
                ((SmartCoverer) obj2).lambda$release$1((LlmServiceObserver2) obj);
                break;
            case 9:
                ((SmartReplyer) obj2).lambda$release$3((LlmServiceObserver2) obj);
                break;
            case 10:
                ((Suggester) obj2).lambda$release$5((LlmServiceObserver2) obj);
                break;
            case 11:
                ((SuggesterForExternal) obj2).lambda$release$0((LlmServiceObserver2) obj);
                break;
            case 12:
                ((Summarizer) obj2).lambda$release$3((LlmServiceObserver2) obj);
                break;
            case 13:
                ((ToneConverter) obj2).lambda$release$2((LlmServiceObserver2) obj);
                break;
            default:
                ((WritingComposer) obj2).lambda$release$2((LlmServiceObserver2) obj);
                break;
        }
    }
}
