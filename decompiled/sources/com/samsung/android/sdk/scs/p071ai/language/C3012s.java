package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.s */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3012s implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18395a;

    public /* synthetic */ C3012s(int i11) {
        this.f18395a = i11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18395a) {
            case 0:
                ((SpacStreamingTaskImpl.Dispatcher) obj).dispatch();
                break;
            case 1:
                SpacStreamingTaskImpl.Callback.m8941b(null, (SpacStreamingTaskImpl.Callback) obj);
                break;
            default:
                SpacClient.lambda$request$3((Task) obj);
                break;
        }
    }
}
