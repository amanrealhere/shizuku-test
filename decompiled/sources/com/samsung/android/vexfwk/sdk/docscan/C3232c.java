package com.samsung.android.vexfwk.sdk.docscan;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkDocumentDetectionType;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3232c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18684a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18685b;

    public /* synthetic */ C3232c(int i11, Object obj) {
        this.f18684a = i11;
        this.f18685b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18684a;
        Object obj2 = this.f18685b;
        switch (i11) {
            case 0:
                return VexFwkDocDetector.configure$lambda$3$lambda$2$lambda$1((VexFwkDocumentDetectionType) obj2, (VexFwkMetadataNative) obj);
            case 1:
                return VexFwkDocDetector.configure$lambda$3$lambda$2((VexFwkDocumentDetectionType) obj2, (VexFwkSessionConfigRequest.Builder) obj);
            case 2:
                return VexFwkDocDetector.configure$lambda$3((VexFwkDocumentDetectionType) obj2, (VexFwkDocDetector) obj);
            default:
                return VexFwkDocEdgeSnap.C32281.AnonymousClass1.C132371.invokeSuspend$lambda$0(obj2, (VexFwkSessionRequest.BufferSetter) obj);
        }
    }
}
