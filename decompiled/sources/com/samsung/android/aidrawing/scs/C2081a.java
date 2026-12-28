package com.samsung.android.aidrawing.scs;

import android.graphics.Bitmap;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorResult;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p252jy.ExecutorC6236e;

/* JADX INFO: renamed from: com.samsung.android.aidrawing.scs.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2081a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServerLogger f9448a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScsService f9449b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f9450c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f9451d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f9452e;

    public /* synthetic */ C2081a(ServerLogger serverLogger, ScsService scsService, long j11, String str, String str2) {
        this.f9448a = serverLogger;
        this.f9449b = scsService;
        this.f9450c = j11;
        this.f9451d = str;
        this.f9452e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList parcelableArrayList;
        Task task = (Task) obj;
        ServerLogger serverLogger = this.f9448a;
        serverLogger.m4966a();
        boolean zIsSuccessful = task.isSuccessful();
        ScsService scsService = this.f9449b;
        if (zIsSuccessful) {
            ImageEditorResult imageEditorResult = (ImageEditorResult) task.getResult();
            if (imageEditorResult != null && (parcelableArrayList = imageEditorResult.getBundle().getParcelableArrayList(ImageEditorConst.KEY_PARAM_OUTPUT_BITMAP_LIST, Bitmap.class)) != null) {
                serverLogger.m4966a();
                if (parcelableArrayList.isEmpty()) {
                    ScsService.m5021a(scsService);
                    scsService.f9415b.m4852c("failed!!! : resultBitmaps is empty", new Object[0]);
                } else {
                    ArrayList arrayList = new ArrayList();
                    BitmapProcessingUtil bitmapProcessingUtil = BitmapProcessingUtil.f9315a;
                    DrawingActivity drawingActivity = scsService.f9414a;
                    Object obj2 = parcelableArrayList.get(0);
                    AbstractC6405j.m14277e(obj2, "get(...)");
                    bitmapProcessingUtil.getClass();
                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ScsService$sketchToImageForTest$1$1$task$1$1$1$1(parcelableArrayList, arrayList, this.f9450c, scsService, BitmapProcessingUtil.m4980g(drawingActivity, (Bitmap) obj2), this.f9451d, this.f9452e, null), 3);
                }
            }
        } else {
            ScsService.m5021a(scsService);
            ScsService.m5022b(scsService, task.getException());
        }
        return Unit.f28134a;
    }
}
