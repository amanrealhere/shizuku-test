package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.objectcapture.ObjectCaptureProvider;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/deepsky/DeepskyObjectCaptureAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeepskyObjectCaptureAdapter implements SolutionAdapter {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        if (ObjectCaptureProvider.getInstance(context).isObjectCaptureSupported()) {
            ObjectCaptureWrapper objectCaptureWrapper = new ObjectCaptureWrapper(context);
            objectCaptureWrapper.f17624a.init();
            ObjectResult objectResultCapture = objectCaptureWrapper.f17624a.capture(bitmap);
            objectCaptureWrapper.f17624a.release();
            Rect boundRect = objectResultCapture.getOutput().getBoundRect();
            if (objectResultCapture.getErrorCode() == 0 && boundRect.width() > 0 && boundRect.height() > 0) {
                return AbstractC7333p.m15779i(new ClippedImageEntity(boundRect, objectResultCapture));
            }
        }
        return C7339v.f30921a;
    }
}
