package com.samsung.android.imagetranslation;

import android.graphics.Bitmap;
import com.samsung.android.imagetranslation.data.MaskResponse;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2745b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LttEngine.C27421 f17837b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f17838c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17839d;

    public /* synthetic */ RunnableC2745b(LttEngine.C27421 c27421, int i11, Object obj, int i12) {
        this.f17836a = i12;
        this.f17837b = c27421;
        this.f17838c = i11;
        this.f17839d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17836a) {
            case 0:
                this.f17837b.lambda$onRenderSuccess$0(this.f17838c, (Bitmap) this.f17839d);
                break;
            case 1:
                this.f17837b.lambda$onInpaintingSuccess$2(this.f17838c, (InpainterResult) this.f17839d);
                break;
            default:
                this.f17837b.lambda$onMaskAvailable$3(this.f17838c, (MaskResponse) this.f17839d);
                break;
        }
    }
}
