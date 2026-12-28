package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/AbstractCapsuleCreator;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AbstractCapsuleCreator {

    /* JADX INFO: renamed from: a */
    public final Context f10905a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f10906b;

    /* JADX INFO: renamed from: c */
    public final RectF f10907c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f10908d;

    /* JADX INFO: renamed from: e */
    public final Function1 f10909e;

    /* JADX INFO: renamed from: f */
    public final TextData f10910f;

    /* JADX INFO: renamed from: g */
    public final ScreenAiViewModel f10911g;

    /* JADX INFO: renamed from: h */
    public final TextExtractionViewModel f10912h;

    /* JADX INFO: renamed from: i */
    public final LoggerBase f10913i;

    public AbstractCapsuleCreator(Context context, Bitmap screenshot, RectF boundaryRect, ArrayList includedDataList, Function1 closingCallback, TextData textData, ScreenAiViewModel screenAiViewModel, TextExtractionViewModel textExtractionViewModel, ObjectCaptureViewModel objectCaptureViewModel, SelectedDataType selectedDataType, CapsuleUiViewModel capsuleUiViewModel) {
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(closingCallback, "closingCallback");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        this.f10905a = context;
        this.f10906b = screenshot;
        this.f10907c = boundaryRect;
        this.f10908d = includedDataList;
        this.f10909e = closingCallback;
        this.f10910f = textData;
        this.f10911g = screenAiViewModel;
        this.f10912h = textExtractionViewModel;
        Logger.f13199a.getClass();
        this.f10913i = Logger.Companion.m6513b("CapsuleCreator");
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m5737a() {
        Bitmap bitmap;
        ArrayList arrayList = this.f10908d;
        if (!arrayList.isEmpty() && (arrayList.get(0) instanceof ClippedImageEntity)) {
            Object obj = arrayList.get(0);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity");
            return ((ClippedImageEntity) obj).f16665b.getOutput().getObjBitmap();
        }
        TextExtractionViewModel textExtractionViewModel = this.f10912h;
        boolean z9 = textExtractionViewModel.f11889i2;
        LoggerBase loggerBase = this.f10913i;
        if (z9 && (bitmap = textExtractionViewModel.f11891k2) != null) {
            loggerBase.m6514d("mode is translation, and there is translate bitmap", new Object[0]);
            return bitmap;
        }
        Bitmap bitmap2 = this.f10906b;
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        StringBuilder sb2 = new StringBuilder("getTargetBitmap : ");
        RectF rectF = this.f10907c;
        sb2.append(rectF);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(width);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(height);
        loggerBase.mo6511c(sb2.toString(), new Object[0]);
        Rect rect = new Rect(AbstractC10177l0.m19436b(rectF));
        rect.sort();
        rect.left = Math.max(rect.left, 0);
        rect.top = Math.max(rect.top, 0);
        rect.right = Math.min(rect.right, bitmap2.getWidth());
        rect.bottom = Math.min(rect.bottom, bitmap2.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, rect.left, rect.top, rect.width(), rect.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
