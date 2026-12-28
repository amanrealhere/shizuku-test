package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.Context;
import android.os.Bundle;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2938a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18284b;

    public /* synthetic */ C2938a(int i11, Object obj) {
        this.f18283a = i11;
        this.f18284b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i11 = this.f18283a;
        Object obj2 = this.f18284b;
        switch (i11) {
            case 0:
                return Environment.lambda$getSupportedLocalesFromCP$22((Context) obj2, (Bundle) obj);
            default:
                return Boolean.valueOf(((List) obj2).remove((Runnable) obj));
        }
    }
}
