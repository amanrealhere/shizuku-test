package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapCropper;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.vex.VexObjectDetectionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.yolo.YoloObjectDetectionAdapter;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p395qg.C8576e;
import p425rk.C8952a;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/ObjectDetector;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectDetector implements Analyzer {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f16459d = 0;

    /* JADX INFO: renamed from: a */
    public final Context f16460a;

    /* JADX INFO: renamed from: b */
    public final Configuration.ScreenAiEngineConfiguration f16461b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f16462c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/ObjectDetector$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f16463a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16464b;

        static {
            int[] iArr = new int[ScreenAiSubFeature.values().length];
            try {
                iArr[ScreenAiSubFeature.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiSubFeature.FOOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16463a = iArr;
            int[] iArr2 = new int[Configuration.ObjectExtractionSolution.values().length];
            try {
                iArr2[Configuration.ObjectExtractionSolution.VEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Configuration.ObjectExtractionSolution.YOLO.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f16464b = iArr2;
        }
    }

    static {
        new Companion(0);
    }

    public ObjectDetector(Context context, SolutionConfig solutionConfig, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16460a = context;
        this.f16461b = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f16462c = Logger.Companion.m6513b("ObjectDetector");
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        List list2;
        int i11;
        int i12;
        List list3;
        int i13;
        int i14;
        Rect rect;
        boolean z9;
        ArrayList arrayList;
        Iterable iterable;
        ObjectDetector objectDetector = this;
        LoggerBase loggerBase = objectDetector.f16462c;
        loggerBase.mo6511c("analyze", new Object[0]);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof BarcodeEntity) {
                arrayList2.add(obj);
            }
        }
        int i15 = 10;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((BarcodeEntity) it.next()).f16647a);
        }
        Configuration.ObjectExtractionSolution objectExtractionSolutionM6893K0 = objectDetector.f16461b.m6893K0();
        int i16 = objectExtractionSolutionM6893K0 == null ? -1 : WhenMappings.f16464b[objectExtractionSolutionM6893K0.ordinal()];
        if (i16 != 1 && i16 != 2) {
            Rune.f13043a.getClass();
            objectExtractionSolutionM6893K0 = Rune.f13035W;
        }
        SolutionAdapter yoloObjectDetectionAdapter = WhenMappings.f16464b[objectExtractionSolutionM6893K0.ordinal()] == 2 ? new YoloObjectDetectionAdapter() : new VexObjectDetectionAdapter();
        Context context = objectDetector.f16460a;
        yoloObjectDetectionAdapter.initialize(context);
        List listMo8047b = yoloObjectDetectionAdapter.mo8047b(objectDetector.f16460a, bitmap, list, screenAiOption, screenAiContext);
        SolutionAdapter solutionAdapter = yoloObjectDetectionAdapter;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listMo8047b) {
            if (obj2 instanceof ObjectEntity) {
                arrayList4.add(obj2);
            }
        }
        if (solutionAdapter instanceof VexObjectDetectionAdapter) {
            screenAiOption = screenAiOption;
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (((ObjectEntity) obj3).f16702c == ObjectCategory.OTHER) {
                    arrayList5.add(obj3);
                }
            }
            List<ObjectEntity> listM15754p0 = AbstractC7332o.m15754p0(arrayList5, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.feature.analyzer.ObjectDetector$analyze$lambda$2$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj4, Object obj5) {
                    ObjectEntity objectEntity = (ObjectEntity) obj5;
                    ObjectEntity objectEntity2 = (ObjectEntity) obj4;
                    return AbstractC11726g0.m21021b(Integer.valueOf(objectEntity.f16700a.height() * objectEntity.f16700a.width()), Integer.valueOf(objectEntity2.f16700a.height() * objectEntity2.f16700a.width()));
                }
            });
            if (listM15754p0.isEmpty()) {
                iterable = C7339v.f30921a;
                arrayList = arrayList4;
            } else {
                loggerBase.mo6511c(AbstractC2834b.m8492i("OTHER ObjectEntity found: ", AbstractC7332o.m15727O(listM15754p0, null, null, null, new C8576e(20), 31)), new Object[0]);
                ArrayList arrayList6 = arrayList4;
                VexObjectDetectionAdapter vexObjectDetectionAdapter = new VexObjectDetectionAdapter();
                vexObjectDetectionAdapter.initialize(context);
                ArrayList arrayList7 = new ArrayList();
                for (ObjectEntity objectEntity : listM15754p0) {
                    ArrayList arrayList8 = arrayList6;
                    ArrayList arrayList9 = arrayList7;
                    List listMo8047b2 = vexObjectDetectionAdapter.mo8047b(objectDetector.f16460a, BitmapCropper.m6440a(bitmap, new RectF(objectEntity.f16700a)), list, screenAiOption, screenAiContext);
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj4 : listMo8047b2) {
                        if (obj4 instanceof ObjectEntity) {
                            arrayList10.add(obj4);
                        }
                    }
                    ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(arrayList10, i15));
                    for (Iterator it2 = arrayList10.iterator(); it2.hasNext(); it2 = it2) {
                        ObjectEntity objectEntity2 = (ObjectEntity) it2.next();
                        arrayList11.add(new ObjectEntity(objectEntity.f16700a, objectEntity2.f16701b, objectEntity2.f16702c, 8));
                    }
                    AbstractC7337t.m15788r(arrayList9, arrayList11);
                    objectDetector = this;
                    arrayList6 = arrayList8;
                    arrayList7 = arrayList9;
                    i15 = 10;
                }
                arrayList = arrayList6;
                vexObjectDetectionAdapter.mo8046a(context);
                iterable = arrayList7;
            }
            arrayList4 = AbstractC7332o.m15744f0(arrayList, iterable);
        }
        ArrayList arrayList12 = new ArrayList();
        for (Object obj5 : arrayList4) {
            ObjectEntity objectEntity3 = (ObjectEntity) obj5;
            if (objectEntity3.f16702c != ObjectCategory.OTHER) {
                if (!arrayList3.isEmpty()) {
                    Iterator it3 = arrayList3.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (!Rect.intersects((Rect) it3.next(), objectEntity3.f16700a));
                }
                arrayList12.add(obj5);
                break;
            }
        }
        ArrayList arrayList13 = new ArrayList();
        for (Object obj6 : arrayList12) {
            ObjectEntity objectEntity4 = (ObjectEntity) obj6;
            ArrayList arrayListM15740b0 = AbstractC7332o.m15740b0(arrayList12, objectEntity4);
            if (arrayListM15740b0.isEmpty()) {
                z9 = true;
                break;
            }
            Iterator it4 = arrayListM15740b0.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z9 = true;
                    break;
                }
                ObjectEntity objectEntity5 = (ObjectEntity) it4.next();
                if (objectEntity5.f16702c == objectEntity4.f16702c && objectEntity5.f16700a.contains(objectEntity4.f16700a)) {
                    z9 = false;
                    break;
                }
            }
            if (!z9) {
                loggerBase.mo6511c(objectEntity4.f16702c + " object at " + objectEntity4.f16700a + " is ignored", new Object[0]);
            }
            if (z9) {
                arrayList13.add(obj6);
            }
        }
        List listM15762v0 = AbstractC7332o.m15762v0(arrayList13);
        ArrayList arrayList14 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = listM15762v0.size();
        int i17 = 0;
        while (true) {
            ObjectEntity objectEntity6 = null;
            if (i17 >= size) {
                break;
            }
            if (linkedHashSet.contains(Integer.valueOf(i17))) {
                list2 = listM15762v0;
                i11 = size;
                i12 = i17;
            } else {
                ObjectEntity objectEntity7 = (ObjectEntity) listM15762v0.get(i17);
                int size2 = listM15762v0.size();
                int i18 = 0;
                while (i18 < size2) {
                    if (i17 == i18 || linkedHashSet.contains(Integer.valueOf(i18))) {
                        list3 = listM15762v0;
                        i13 = size;
                        i14 = i17;
                    } else {
                        ObjectEntity objectEntity8 = (ObjectEntity) listM15762v0.get(i18);
                        ObjectCategory objectCategory = objectEntity7.f16702c;
                        list3 = listM15762v0;
                        ObjectCategory objectCategory2 = objectEntity7.f16702c;
                        i13 = size;
                        Rect rect2 = objectEntity7.f16700a;
                        i14 = i17;
                        ObjectCategory objectCategory3 = objectEntity8.f16702c;
                        Rect rect3 = objectEntity8.f16700a;
                        if (objectCategory == objectCategory3 && Rect.intersects(rect2, rect3)) {
                            if (objectEntity6 == null || (rect = objectEntity6.f16700a) == null) {
                                rect = rect2;
                            }
                            rect.union(rect3);
                            ObjectEntity objectEntity9 = new ObjectEntity(rect, 0.0f, objectCategory2, 10);
                            loggerBase.mo6511c(objectCategory2 + " " + rect2 + " and " + rect3 + " are merged", new Object[0]);
                            linkedHashSet.add(Integer.valueOf(i18));
                            objectEntity6 = objectEntity9;
                        }
                        i18++;
                        listM15762v0 = list3;
                        size = i13;
                        size2 = size2;
                        i17 = i14;
                    }
                    i18++;
                    listM15762v0 = list3;
                    size = i13;
                    size2 = size2;
                    i17 = i14;
                }
                list2 = listM15762v0;
                i11 = size;
                i12 = i17;
                if (objectEntity6 != null) {
                    arrayList14.add(objectEntity6);
                    linkedHashSet.add(Integer.valueOf(i12));
                } else {
                    arrayList14.add(objectEntity7);
                    linkedHashSet.add(Integer.valueOf(i12));
                }
            }
            i17 = i12 + 1;
            listM15762v0 = list2;
            size = i11;
        }
        int i19 = WhenMappings.f16463a[screenAiOption.f16503b.ordinal()];
        if (i19 == 1 || i19 != 2) {
            c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, arrayList14, null));
        } else {
            c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, arrayList14, null));
        }
        solutionAdapter.mo8046a(context);
        return Unit.f28134a;
    }
}
