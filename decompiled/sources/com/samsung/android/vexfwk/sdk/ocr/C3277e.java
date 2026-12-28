package com.samsung.android.vexfwk.sdk.ocr;

import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3277e implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18755a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18756b;

    public /* synthetic */ C3277e(int i11, Object obj) {
        this.f18755a = i11;
        this.f18756b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18755a;
        Object obj2 = this.f18756b;
        VexFwkSessionRequest.BufferSetter bufferSetter = (VexFwkSessionRequest.BufferSetter) obj;
        switch (i11) {
            case 0:
                return VexFwkImageOcrV2.C32711.AnonymousClass1.C132491.invokeSuspend$lambda$0(obj2, bufferSetter);
            default:
                return VexFwkImageOcrV2.C32721.AnonymousClass1.C132501.invokeSuspend$lambda$0(obj2, bufferSetter);
        }
    }
}
