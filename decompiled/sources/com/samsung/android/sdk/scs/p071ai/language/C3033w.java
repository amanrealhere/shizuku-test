package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.w */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3033w implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Summarizer f18423b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppInfo f18424c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18425d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SummarizeLevel f18426e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SummarizeSubTask f18427f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map f18428g;

    public /* synthetic */ C3033w(Summarizer summarizer, AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask, Map map, int i11) {
        this.f18422a = i11;
        this.f18423b = summarizer;
        this.f18424c = appInfo;
        this.f18425d = str;
        this.f18426e = summarizeLevel;
        this.f18427f = summarizeSubTask;
        this.f18428g = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18422a) {
            case 0:
                this.f18423b.lambda$getTokenCount$2(this.f18424c, this.f18425d, this.f18426e, this.f18427f, this.f18428g, (LlmServiceObserver2) obj);
                break;
            default:
                this.f18423b.lambda$summarize$0(this.f18424c, this.f18425d, this.f18426e, this.f18427f, this.f18428g, (LlmServiceObserver2) obj);
                break;
        }
    }
}
