package com.samsung.android.vexfwk.sdk.imagetranslator;

import androidx.core.util.Supplier;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersion;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3257a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18714a;

    public /* synthetic */ C3257a(int i11) {
        this.f18714a = i11;
    }

    @Override // androidx.core.util.Supplier
    public final Object get() {
        switch (this.f18714a) {
            case 0:
                return VexFwkImageOcrResultVersion.RESULT_V1;
            default:
                return VexFwkImageTranslator.isAvailableSize$lambda$58$lambda$56();
        }
    }
}
