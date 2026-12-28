package com.samsung.android.sdk.scs.p071ai.extension.lts;

import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.extension.lts.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2985b implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18343a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LongTextSummarizer f18344b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CompletableFuture f18345c;

    public /* synthetic */ C2985b(LongTextSummarizer longTextSummarizer, CompletableFuture completableFuture, int i11) {
        this.f18343a = i11;
        this.f18344b = longTextSummarizer;
        this.f18345c = completableFuture;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f18343a) {
            case 0:
                this.f18344b.lambda$process$0(this.f18345c, task);
                break;
            case 1:
                this.f18344b.lambda$process$1(this.f18345c, task);
                break;
            default:
                this.f18344b.lambda$summarize$4(this.f18345c, task);
                break;
        }
    }
}
