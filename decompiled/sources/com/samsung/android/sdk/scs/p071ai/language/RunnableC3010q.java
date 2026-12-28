package com.samsung.android.sdk.scs.p071ai.language;

import android.os.ParcelFileDescriptor;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.q */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3010q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18390a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18391b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18392c;

    public /* synthetic */ RunnableC3010q(int i11, Object obj, Object obj2) {
        this.f18390a = i11;
        this.f18391b = obj;
        this.f18392c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18390a) {
            case 0:
                SpacRequestSerializer.AttachmentCollector.lambda$addString$0((ParcelFileDescriptor[]) this.f18391b, (byte[]) this.f18392c);
                break;
            default:
                ((SpacStreamingTaskImpl.Callback) this.f18391b).lambda$enqueue$0(this.f18392c);
                break;
        }
    }
}
