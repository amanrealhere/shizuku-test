package com.samsung.android.vexfwk.sdk.ocr;

import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkOcrProcessMode;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.ocr.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3273a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkOcrProcessMode f18743b;

    public /* synthetic */ C3273a(VexFwkOcrProcessMode vexFwkOcrProcessMode, int i11) {
        this.f18742a = i11;
        this.f18743b = vexFwkOcrProcessMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18742a;
        VexFwkOcrProcessMode vexFwkOcrProcessMode = this.f18743b;
        switch (i11) {
            case 0:
                return VexFwkImageOcr.configure$lambda$2$lambda$1(vexFwkOcrProcessMode, (VexFwkSessionConfigRequest.Builder) obj);
            case 1:
                return VexFwkImageOcr.configure$lambda$2(vexFwkOcrProcessMode, (VexFwkImageOcr) obj);
            default:
                return VexFwkImageOcr.configure$lambda$2$lambda$1$lambda$0(vexFwkOcrProcessMode, (VexFwkMetadataNative) obj);
        }
    }
}
