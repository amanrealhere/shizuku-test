package com.samsung.android.vexfwk.sdk.common;

import android.graphics.Bitmap;
import android.graphics.Path;
import com.samsung.android.vexfwk.imageenhancer.EnhanceType;
import com.samsung.android.vexfwk.imagestyletransfer.VexFwkImageStyleTransferStyles;
import com.samsung.android.vexfwk.sdk.depthmap.VexFwkDepthMapProcessor;
import com.samsung.android.vexfwk.sdk.focallength.VexFwkFocalLengthProcessor;
import com.samsung.android.vexfwk.sdk.imageenhancer.VexFwkImageEnhancer;
import com.samsung.android.vexfwk.sdk.imgstyletransfer.VexFwkImageStyleTransfer;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3225a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18676b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18677c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18678d;

    public /* synthetic */ C3225a(Object obj, Object obj2, Object obj3, int i11) {
        this.f18675a = i11;
        this.f18676b = obj;
        this.f18677c = obj2;
        this.f18678d = obj3;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f18675a) {
            case 0:
                return VexFwkSdkBase.configureWith$lambda$11(this.f18676b, (Function1) this.f18677c, (VexFwkSdkBase) this.f18678d);
            case 1:
                return VexFwkDepthMapProcessor.getDepthMap$lambda$2((VexFwkDepthMapProcessor) this.f18676b, (Bitmap) this.f18677c, (VexFwkDepthMapProcessor.DepthMapParam) this.f18678d);
            case 2:
                return VexFwkFocalLengthProcessor.getFocalLength$lambda$2((VexFwkFocalLengthProcessor) this.f18676b, (Bitmap) this.f18677c, (VexFwkFocalLengthProcessor.FocalLengthParam) this.f18678d);
            case 3:
                return VexFwkImageEnhancer.applyImageEnhancer$lambda$11((Bitmap) this.f18676b, (EnhanceType) this.f18677c, (VexFwkImageEnhancer) this.f18678d);
            case 4:
                return VexFwkImageStyleTransfer.applyStyleTransferImpl$lambda$9(this.f18676b, (VexFwkImageStyleTransferStyles.Companion.StyleTransferType) this.f18677c, (VexFwkImageStyleTransfer) this.f18678d);
            default:
                return VexFwkObjectExtractor.extractObjectWithContourPath$lambda$10((Bitmap) this.f18676b, (VexFwkObjectExtractor) this.f18677c, (Path) this.f18678d);
        }
    }
}
