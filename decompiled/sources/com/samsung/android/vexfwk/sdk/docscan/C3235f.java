package com.samsung.android.vexfwk.sdk.docscan;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV1;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3235f implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18695c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18696d;

    public /* synthetic */ C3235f(Object obj, Object obj2, Object obj3, int i11) {
        this.f18693a = i11;
        this.f18694b = obj;
        this.f18695c = obj2;
        this.f18696d = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18693a) {
            case 0:
                return VexFwkDocEdgeSnap.C32271.AnonymousClass1.C132361.invokeSuspend$lambda$0((int[]) this.f18694b, (VexFwkDocumentCorners) this.f18695c, (VexFwkDocumentCorners) this.f18696d, (VexFwkMetadataNative) obj);
            default:
                return VexFwkDocRefiner.batchRefineDocument$lambda$15((VexFwkDocumentRefinerProcessParam) this.f18694b, (VexFwkDocumentRefinerParamsExtV1) this.f18695c, (VexFwkDocumentRefinerParamsExtV2) this.f18696d, (VexFwkMetadataNative) obj);
        }
    }
}
