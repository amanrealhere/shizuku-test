package com.samsung.android.vexfwk.sdk.docscan;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3239j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18702a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkDocRefiner.VexFwkBatchRefineCallback f18703b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Exception f18704c;

    public /* synthetic */ RunnableC3239j(VexFwkDocRefiner.VexFwkBatchRefineCallback vexFwkBatchRefineCallback, Exception exc, int i11) {
        this.f18702a = i11;
        this.f18703b = vexFwkBatchRefineCallback;
        this.f18704c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18702a) {
            case 0:
                VexFwkDocRefiner.C32291.onRequestCompleted$lambda$4(this.f18703b, this.f18704c);
                break;
            default:
                VexFwkDocRefiner.C32291.onRequestProgressed$lambda$2(this.f18703b, this.f18704c);
                break;
        }
    }
}
