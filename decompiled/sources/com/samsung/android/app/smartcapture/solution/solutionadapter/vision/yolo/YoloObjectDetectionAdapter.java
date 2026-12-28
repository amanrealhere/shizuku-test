package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.yolo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.ai_select_object_detection.Yolov11Ncnn;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Vector;
import je.C6146a;
import je.C6147b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11726g0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/yolo/YoloObjectDetectionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class YoloObjectDetectionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17627a;

    /* JADX INFO: renamed from: b */
    public C6146a f17628b;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/yolo/YoloObjectDetectionAdapter$Companion;", "", "<init>", "()V", "TAG", "", "OBJECT_AREA_MINIMUM_RATIO", "", "OBJECT_AREA_MAXIMUM_RATIO", "DEFAULT_DETECTION_CONFIDENCE_THRESHOLD", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17629a;

        static {
            int[] iArr = new int[ObjectCategory.values().length];
            try {
                iArr[ObjectCategory.FOOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ObjectCategory.PLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ObjectCategory.PLANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17629a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public YoloObjectDetectionAdapter() {
        Logger.f13199a.getClass();
        this.f17627a = Logger.Companion.m6513b("YoloObjectDetectionAdapter");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x01c3  */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        ObjectCategory objectCategory;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6146a c6146a = this.f17628b;
        if (c6146a == null) {
            AbstractC6405j.m14283k("predictor");
            throw null;
        }
        Yolov11Ncnn yolov11Ncnn = (Yolov11Ncnn) c6146a.f27439b;
        Vector vector = (Vector) c6146a.f27440c;
        yolov11Ncnn.getClass();
        Log.i("YOLOPredictorNative", "Begin to run image.");
        float[] fArrForward = yolov11Ncnn.forward(yolov11Ncnn.f8361a, bitmap);
        ArrayList arrayList = new ArrayList();
        int i11 = (int) fArrForward[0];
        int i12 = 1;
        for (int i13 = 0; i13 < i11; i13++) {
            C6147b c6147b = new C6147b();
            float f11 = fArrForward[i12];
            float f12 = fArrForward[i12 + 1];
            float f13 = fArrForward[i12 + 2];
            float f14 = fArrForward[i12 + 3];
            float f15 = fArrForward[i12 + 4];
            float f16 = fArrForward[i12 + 5];
            c6147b.f27442b = ((String) vector.get((int) f15)).trim();
            c6147b.f27441a = new Rect((int) f11, (int) f12, (int) (f11 + f13), (int) (f12 + f14));
            c6147b.f27443c = f16;
            arrayList.add(c6147b);
            i12 += 6;
        }
        C6147b[] detectedObjects = (C6147b[]) arrayList.toArray(new C6147b[arrayList.size()]);
        LoggerBase loggerBase = this.f17627a;
        loggerBase.mo6511c(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "success! elapsed - ", " ms"), new Object[0]);
        float width = bitmap.getWidth() * bitmap.getHeight() * 0.01f;
        loggerBase.mo6511c("MIN threshold: " + width, new Object[0]);
        float width2 = ((float) (bitmap.getWidth() * bitmap.getHeight())) * 0.9f;
        loggerBase.mo6511c("MAX threshold: " + width2, new Object[0]);
        ArrayList arrayList2 = new ArrayList();
        AbstractC6405j.m14277e(detectedObjects, "detectedObjects");
        ArrayList<C6147b> arrayList3 = new ArrayList();
        for (C6147b c6147b2 : detectedObjects) {
            Rect rect = c6147b2.f27441a;
            AbstractC6405j.m14277e(rect, "getBox(...)");
            int iHeight = rect.height() * rect.width();
            loggerBase.m6514d(AbstractC8471a.m17545f(iHeight, "Object Area: "), new Object[0]);
            float f17 = iHeight;
            if (f17 > width && f17 < width2) {
                arrayList3.add(c6147b2);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
        for (C6147b c6147b3 : arrayList3) {
            loggerBase.mo6511c("category: " + c6147b3.f27442b + ", confidence: " + c6147b3.f27443c + ", boundingBox: " + c6147b3.f27441a, new Object[0]);
            Rect rect2 = new Rect(c6147b3.f27441a);
            float f18 = c6147b3.f27443c;
            String str = c6147b3.f27442b;
            AbstractC6405j.m14277e(str, "getLabel(...)");
            switch (str) {
                case "FOOD":
                    objectCategory = ObjectCategory.FOOD;
                    break;
                case "PLACE":
                    objectCategory = ObjectCategory.PLACE;
                    break;
                case "PLANT":
                    objectCategory = ObjectCategory.PLANT;
                    break;
                case "HOME_GOOD":
                    objectCategory = ObjectCategory.HOME_GOOD;
                    break;
                case "FASHION_GOOD":
                    objectCategory = ObjectCategory.FASHION_GOOD;
                    break;
                default:
                    objectCategory = ObjectCategory.OTHER;
                    break;
            }
            arrayList4.add(new ObjectEntity(rect2, f18, objectCategory, 8));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            ObjectEntity objectEntity = (ObjectEntity) obj;
            float f19 = objectEntity.f16701b;
            int i14 = WhenMappings.f17629a[objectEntity.f16702c.ordinal()];
            float f21 = 0.5f;
            if (i14 != 1 && i14 != 2 && i14 != 3) {
                f21 = 0.7f;
            }
            if (f19 >= f21) {
                arrayList5.add(obj);
            }
        }
        arrayList2.addAll(AbstractC7332o.m15754p0(arrayList5, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.vision.yolo.YoloObjectDetectionAdapter$analyze$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return AbstractC11726g0.m21021b(Float.valueOf(((ObjectEntity) obj3).f16701b), Float.valueOf(((ObjectEntity) obj2).f16701b));
            }
        }));
        return arrayList2;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        AbstractC6405j.m14278f(context, "context");
        if (C6146a.f27437d == null) {
            synchronized (C6146a.class) {
                try {
                    if (C6146a.f27437d == null) {
                        C6146a c6146a = new C6146a();
                        c6146a.f27439b = null;
                        c6146a.f27438a = false;
                        c6146a.f27440c = new Vector();
                        C6146a.f27437d = c6146a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6146a c6146a2 = C6146a.f27437d;
        synchronized (c6146a2) {
            if (!c6146a2.f27438a) {
                c6146a2.m13928h();
                boolean zM13927e = c6146a2.m13927e(context);
                if (zM13927e) {
                    c6146a2.f27438a = zM13927e;
                } else {
                    c6146a2.f27438a = false;
                }
            }
        }
        this.f17628b = c6146a2;
    }
}
