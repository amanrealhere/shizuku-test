package com.samsung.android.sdk.scs.p071ai.asr;

import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2948k implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18306b;

    public /* synthetic */ C2948k(int i11, Object obj) {
        this.f18305a = i11;
        this.f18306b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f18305a;
        Object obj2 = this.f18306b;
        switch (i11) {
            case 0:
                ((RemoteServiceExecutor) obj2).deInitWhenIdle((Runnable) obj);
                break;
            default:
                ((ArrayList) obj2).add((String) obj);
                break;
        }
    }
}
