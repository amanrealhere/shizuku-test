package com.samsung.android.vexfwk.sdk.imagetranslator;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.h */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3264h implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18733a;

    public /* synthetic */ C3264h(int i11) {
        this.f18733a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18733a) {
            case 0:
                return VexFwkImageTranslatorV2.C32521.AnonymousClass1.C132431.invokeSuspend$lambda$0((VexFwkMetadataNative) obj);
            case 1:
                return VexFwkImageTranslator.configure$lambda$2$lambda$1((VexFwkSessionConfigRequest.Builder) obj);
            case 2:
                return VexFwkImageTranslator.getAvailableLanguages$lambda$55$lambda$48((VexFwkMetadataNative) obj);
            case 3:
                return VexFwkImageTranslator.configure$lambda$2((VexFwkImageTranslator) obj);
            case 4:
                return VexFwkImageTranslator.showInstallPopupAsync$lambda$26$lambda$20(ExtensionConst.VALUE_SCS_OP_TRANSLATE, (VexFwkMetadataNative) obj);
            default:
                return VexFwkImageTranslator.configure$lambda$2$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
        }
    }
}
