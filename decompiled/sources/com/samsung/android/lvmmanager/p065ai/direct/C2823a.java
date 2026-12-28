package com.samsung.android.lvmmanager.p065ai.direct;

import io.grpc.Metadata;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: com.samsung.android.lvmmanager.ai.direct.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2823a implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Metadata f17899b;

    public /* synthetic */ C2823a(Metadata metadata, int i11) {
        this.f17898a = i11;
        this.f17899b = metadata;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f17898a;
        String str = (String) obj;
        String str2 = (String) obj2;
        Metadata metadata = this.f17899b;
        switch (i11) {
            case 0:
                LvmClientInterceptor.lambda$getRduInterceptor$1(metadata, str, str2);
                break;
            default:
                LvmClientInterceptor.lambda$getInterceptor$0(metadata, str, str2);
                break;
        }
    }
}
