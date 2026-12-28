package com.samsung.android.vexfwk.sdk.imagetranslator;

import android.graphics.Bitmap;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3265i implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18735b;

    public /* synthetic */ C3265i(int i11, Object obj) {
        this.f18734a = i11;
        this.f18735b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18734a;
        Object obj2 = this.f18735b;
        switch (i11) {
            case 0:
                return VexFwkImageTranslatorV2.C32531.AnonymousClass1.C132441.invokeSuspend$lambda$0((String) obj2, (VexFwkMetadataNative) obj);
            case 1:
                return VexFwkImageTranslatorV2.C32541.AnonymousClass1.C132451.invokeSuspend$lambda$0((String) obj2, (VexFwkMetadataNative) obj);
            case 2:
                return VexFwkImageTranslatorV2.C32551.AnonymousClass1.C132461.invokeSuspend$lambda$0((String) obj2, (VexFwkMetadataNative) obj);
            case 3:
                return VexFwkImageTranslator.getAvailableSourceLanguageTo$lambda$47$lambda$39((String) obj2, (VexFwkMetadataNative) obj);
            case 4:
                return VexFwkImageTranslator.getAvailableTargetLanguageFrom$lambda$38$lambda$30((String) obj2, (VexFwkMetadataNative) obj);
            default:
                return VexFwkImageTranslatorV2.C32561.AnonymousClass1.C132471.invokeSuspend$lambda$5((Bitmap) obj2, (VexFwkSessionRequest.BufferSetter) obj);
        }
    }
}
