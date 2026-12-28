package com.samsung.android.vexfwk.sdk.imagetranslator;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttV4ImageTranslationEngine;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttV4ImageTranslationEngine$renderTranslatedImage$1$1;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttV5ImageTranslationEngine;
import com.samsung.android.imagetranslation.LttEngineClient;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkOcrResult;
import com.samsung.android.vexfwk.param.VexFwkOcrResultV2;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p546xa.C11994p;
import p546xa.C12006v;

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetranslator.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3261e implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18722b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18723c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18724d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18725e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f18726f;

    public /* synthetic */ C3261e(LttV4ImageTranslationEngine lttV4ImageTranslationEngine, LttEngineClient lttEngineClient, String str, ImageTranslateListener imageTranslateListener, CountDownLatch countDownLatch) {
        this.f18721a = 1;
        this.f18723c = lttV4ImageTranslationEngine;
        this.f18724d = lttEngineClient;
        this.f18722b = str;
        this.f18725e = imageTranslateListener;
        this.f18726f = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18721a) {
            case 0:
                return VexFwkImageTranslator.translateImpl$lambda$16$lambda$8((String) this.f18722b, (String) this.f18723c, (VexFwkOcrResult) this.f18724d, (VexFwkOcrResultV2) this.f18725e, (VexFwkImageTranslator) this.f18726f, (VexFwkMetadataNative) obj);
            case 1:
                return LttV4ImageTranslationEngine$renderTranslatedImage$1$1.onRenderFailure$lambda$1((LttV4ImageTranslationEngine) this.f18723c, (LttEngineClient) this.f18724d, (String) this.f18722b, (ImageTranslateListener) this.f18725e, (CountDownLatch) this.f18726f, (Unit) obj);
            case 2:
                return LttV4ImageTranslationEngine$renderTranslatedImage$1$1.onRenderSuccess$lambda$0((LttV4ImageTranslationEngine) this.f18722b, (LttEngineClient) this.f18723c, (Bitmap) this.f18724d, (ImageTranslateListener) this.f18725e, (CountDownLatch) this.f18726f, (Unit) obj);
            case 3:
                return LttV5ImageTranslationEngine.C22101.onRenderSuccess$lambda$0((LttV5ImageTranslationEngine) this.f18722b, (LttEngineClient) this.f18723c, (Bitmap) this.f18724d, (ImageTranslateListener) this.f18725e, (CountDownLatch) this.f18726f, (Unit) obj);
            default:
                C12006v.m21425c((C12006v) this.f18722b, (C11994p) this.f18723c, (List) this.f18724d, (Rect) this.f18725e, (Rect) this.f18726f, (Rect) obj);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C3261e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i11) {
        this.f18721a = i11;
        this.f18722b = obj;
        this.f18723c = obj2;
        this.f18724d = obj3;
        this.f18725e = obj4;
        this.f18726f = obj5;
    }

    public /* synthetic */ C3261e(C12006v c12006v, C11994p c11994p, List list, boolean z9, Rect rect, Rect rect2) {
        this.f18721a = 4;
        this.f18722b = c12006v;
        this.f18723c = c11994p;
        this.f18724d = list;
        this.f18725e = rect;
        this.f18726f = rect2;
    }
}
