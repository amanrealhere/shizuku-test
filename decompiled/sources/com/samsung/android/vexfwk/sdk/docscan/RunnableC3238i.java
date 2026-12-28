package com.samsung.android.vexfwk.sdk.docscan;

import kotlin.Pair;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3238i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18699a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkDocRefiner.VexFwkBatchRefineCallback f18700b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair f18701c;

    public /* synthetic */ RunnableC3238i(VexFwkDocRefiner.VexFwkBatchRefineCallback vexFwkBatchRefineCallback, Pair pair, int i11) {
        this.f18699a = i11;
        this.f18700b = vexFwkBatchRefineCallback;
        this.f18701c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18699a) {
            case 0:
                VexFwkDocRefiner.C32291.onRequestCompleted$lambda$3(this.f18700b, this.f18701c);
                break;
            default:
                VexFwkDocRefiner.C32291.onRequestProgressed$lambda$1$lambda$0(this.f18700b, this.f18701c);
                break;
        }
    }
}
