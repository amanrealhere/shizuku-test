package com.samsung.android.vexfwk.sdk.imagetranslator;

import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3259c implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18718a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VexFwkImageTranslator f18719b;

    public /* synthetic */ C3259c(VexFwkImageTranslator vexFwkImageTranslator, int i11) {
        this.f18718a = i11;
        this.f18719b = vexFwkImageTranslator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f18718a;
        VexFwkImageTranslator vexFwkImageTranslator = this.f18719b;
        switch (i11) {
            case 0:
                return VexFwkImageTranslator.showInstallPopupAsync$lambda$26(vexFwkImageTranslator);
            default:
                return VexFwkImageTranslator.getAvailableLanguages$lambda$55(vexFwkImageTranslator);
        }
    }
}
