package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2997d implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18358a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppInfo f18359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f18360c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18361d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18362e;

    public /* synthetic */ C2997d(Object obj, AppInfo appInfo, Object obj2, Map map, int i11) {
        this.f18358a = i11;
        this.f18361d = obj;
        this.f18359b = appInfo;
        this.f18362e = obj2;
        this.f18360c = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Throwable {
        switch (this.f18358a) {
            case 0:
                ((LlmClient) this.f18361d).lambda$request$0(this.f18359b, (ServiceRequestBundle) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 1:
                ((Classifier) this.f18361d).lambda$classify$0(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 2:
                ((Configuration) this.f18361d).lambda$prewarmLlm$1(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 3:
                ((EmojiAugmentor) this.f18361d).lambda$emojiAugment$0(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 4:
                ((SmartCoverer) this.f18361d).lambda$smartCover$0(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 5:
                ((SmartReplyer) this.f18361d).lambda$smartReply$0(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 6:
                ((Suggester) this.f18361d).lambda$suggestion$4(this.f18359b, (SuggestionRequestParams) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 7:
                ((Suggester) this.f18361d).lambda$suggestion$0(this.f18359b, (String) this.f18362e, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 8:
                ((Suggester) this.f18361d).lambda$suggestion$2((SuggestionInputParams) this.f18362e, this.f18359b, this.f18360c, (LlmServiceObserver2) obj);
                break;
            case 9:
                ((WritingComposer) this.f18361d).lambda$compose$0((WritingComposerInputParams) this.f18362e, this.f18359b, this.f18360c, (LlmServiceObserver2) obj);
                break;
            default:
                ((WritingComposer) this.f18361d).lambda$compose$1((WritingComposerMultiInputParams) this.f18362e, this.f18359b, this.f18360c, (LlmServiceObserver2) obj);
                break;
        }
    }

    public /* synthetic */ C2997d(Object obj, Object obj2, AppInfo appInfo, Map map, int i11) {
        this.f18358a = i11;
        this.f18361d = obj;
        this.f18362e = obj2;
        this.f18359b = appInfo;
        this.f18360c = map;
    }
}
