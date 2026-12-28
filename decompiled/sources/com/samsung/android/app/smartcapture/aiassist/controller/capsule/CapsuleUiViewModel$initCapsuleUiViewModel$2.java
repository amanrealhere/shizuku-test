package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
final /* synthetic */ class CapsuleUiViewModel$initCapsuleUiViewModel$2 extends AbstractC6403h implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleUiViewModel capsuleUiViewModel = (CapsuleUiViewModel) this.receiver;
        int i11 = CapsuleUiViewModel.f10813V1;
        CropBoundaryHolder cropBoundaryHolder = capsuleUiViewModel.f10816M;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        if (cropBoundaryHolder.f11653b.isEmpty()) {
            Bitmap bitmap = capsuleUiViewModel.f10814H;
            if (bitmap != null) {
                return bitmap;
            }
            AbstractC6405j.m14283k("screenshot");
            throw null;
        }
        CommonUtil commonUtil = CommonUtil.f12429a;
        Bitmap bitmap2 = capsuleUiViewModel.f10814H;
        if (bitmap2 == null) {
            AbstractC6405j.m14283k("screenshot");
            throw null;
        }
        CropBoundaryHolder cropBoundaryHolder2 = capsuleUiViewModel.f10816M;
        if (cropBoundaryHolder2 == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF = cropBoundaryHolder2.f11653b;
        commonUtil.getClass();
        Bitmap bitmapM6082c = CommonUtil.m6082c(bitmap2, rectF);
        if (bitmapM6082c != null) {
            return bitmapM6082c;
        }
        Bitmap bitmap3 = capsuleUiViewModel.f10814H;
        if (bitmap3 != null) {
            return bitmap3;
        }
        AbstractC6405j.m14283k("screenshot");
        throw null;
    }
}
