package com.samsung.android.vexfwk.sdk.imagetagger;

import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3248c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18711a;

    public /* synthetic */ C3248c(int i11) {
        this.f18711a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18711a) {
            case 0:
                return VexFwkImageTagger.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            default:
                return VexFwkImageTagger.configure$lambda$1((VexFwkImageTagger) obj);
        }
    }
}
