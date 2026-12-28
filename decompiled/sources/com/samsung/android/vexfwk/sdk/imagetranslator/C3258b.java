package com.samsung.android.vexfwk.sdk.imagetranslator;

import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3258b implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VexFwkImageTranslator f18717c;

    public /* synthetic */ C3258b(String str, VexFwkImageTranslator vexFwkImageTranslator, int i11) {
        this.f18715a = i11;
        this.f18716b = str;
        this.f18717c = vexFwkImageTranslator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18715a) {
            case 0:
                return VexFwkImageTranslator.getAvailableSourceLanguageTo$lambda$47(this.f18716b, this.f18717c);
            default:
                return VexFwkImageTranslator.getAvailableTargetLanguageFrom$lambda$38(this.f18716b, this.f18717c);
        }
    }
}
