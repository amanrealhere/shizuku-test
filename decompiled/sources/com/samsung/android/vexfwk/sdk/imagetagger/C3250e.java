package com.samsung.android.vexfwk.sdk.imagetagger;

import androidx.core.util.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3250e implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18713a;

    public /* synthetic */ C3250e(int i11) {
        this.f18713a = i11;
    }

    @Override // androidx.core.util.Supplier
    public final Object get() {
        switch (this.f18713a) {
            case 0:
                return VexFwkImageTaggerV2.C32451.AnonymousClass2.invokeSuspend$lambda$1();
            default:
                return VexFwkImageTagger.m9879xb25478a7();
        }
    }
}
