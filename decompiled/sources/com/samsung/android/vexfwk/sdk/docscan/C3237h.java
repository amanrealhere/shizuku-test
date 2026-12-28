package com.samsung.android.vexfwk.sdk.docscan;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3237h implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18698a;

    public /* synthetic */ C3237h(int i11) {
        this.f18698a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VexFwkMetadataNative vexFwkMetadataNative = (VexFwkMetadataNative) obj;
        switch (this.f18698a) {
            case 0:
                return VexFwkDocEdgeSnap.C32281.AnonymousClass1.C132371.invokeSuspend$lambda$1(vexFwkMetadataNative);
            case 1:
                return VexFwkDocDewarper.configure$lambda$2$lambda$1$lambda$0(vexFwkMetadataNative);
            default:
                return VexFwkDocRefiner.configure$lambda$2$lambda$1$lambda$0(vexFwkMetadataNative);
        }
    }
}
