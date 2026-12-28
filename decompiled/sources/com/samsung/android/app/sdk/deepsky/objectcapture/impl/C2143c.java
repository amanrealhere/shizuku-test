package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.vexfwk.sdk.imgclipper.VexFwkImageClipper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.impl.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2143c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9902a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f9903b;

    public /* synthetic */ C2143c(Bitmap bitmap, int i11) {
        this.f9902a = i11;
        this.f9903b = bitmap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9902a) {
            case 0:
                return VexObjectCaptureImpl.capture$lambda$0(this.f9903b, (VexFwkImageClipper) obj);
            default:
                TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.setBitmap(this.f9903b, false);
                return Unit.f28134a;
        }
    }
}
