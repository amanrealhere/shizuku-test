package com.samsung.android.app.smartcapture.solution.solutionadapter.vision.vex;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.ObjectCategory;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.vexfwk.param.VexFwkOrientation;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorMode;
import com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/vex/VexObjectDetectionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class VexObjectDetectionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17625a;

    /* JADX INFO: renamed from: b */
    public VexFwkUnifiedDetector f17626b;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/vex/VexObjectDetectionAdapter$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/vex/VexObjectDetectionAdapter;", "instance", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/vision/vex/VexObjectDetectionAdapter;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public VexObjectDetectionAdapter() {
        Logger.f13199a.getClass();
        this.f17625a = Logger.Companion.m6513b("VexObjectDetectionAdapter");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public static ObjectCategory m8289c(String str) {
        switch (str.hashCode()) {
            case -2012764354:
                if (str.equals("wine_label")) {
                    return ObjectCategory.WINE_LABEL;
                }
                break;
            case -1271629221:
                if (str.equals("flower")) {
                    return ObjectCategory.FLOWER;
                }
                break;
            case -991716523:
                if (str.equals("person")) {
                    return ObjectCategory.PERSON;
                }
                break;
            case 110879:
                if (str.equals("pet")) {
                    return ObjectCategory.PET;
                }
                break;
            case 3148894:
                if (str.equals("food")) {
                    return ObjectCategory.FOOD;
                }
                break;
            case 3357441:
                if (str.equals("moon")) {
                    return ObjectCategory.MOON;
                }
                break;
            case 3649545:
                if (str.equals("wine")) {
                    return ObjectCategory.WINE;
                }
                break;
            case 95852696:
                if (str.equals("drink")) {
                    return ObjectCategory.DRINK;
                }
                break;
            case 106748167:
                if (str.equals("place")) {
                    return ObjectCategory.PLACE;
                }
                break;
            case 106748523:
                if (str.equals("plant")) {
                    return ObjectCategory.PLANT;
                }
                break;
            case 481671549:
                if (str.equals("pet_face")) {
                    return ObjectCategory.PET_FACE;
                }
                break;
            case 1228114934:
                if (str.equals("home_goods")) {
                    return ObjectCategory.HOME_GOOD;
                }
                break;
            case 1353969167:
                if (str.equals("fashion_goods")) {
                    return ObjectCategory.FASHION_GOOD;
                }
                break;
        }
        return ObjectCategory.OTHER;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        try {
            VexFwkUnifiedDetector vexFwkUnifiedDetector = this.f17626b;
            if (vexFwkUnifiedDetector != null) {
                vexFwkUnifiedDetector.close();
            }
        } catch (Exception e2) {
            Throwable cause = e2.getCause();
            e2.printStackTrace();
            this.f17625a.mo6510b("reason : " + cause + ArcCommonLog.TAG_COMMA + Unit.f28134a, new Object[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Object objM20541a;
        ListenableFuture listenableFutureDetect;
        VexFwkUnifiedDetector.Result result;
        List<VexFwkUnifiedDetector.TagInfo> tagInfos;
        ObjectEntity objectEntity;
        Object obj = C7339v.f30921a;
        LoggerBase loggerBase = this.f17625a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            VexFwkUnifiedDetector vexFwkUnifiedDetector = this.f17626b;
            objM20541a = null;
            if (vexFwkUnifiedDetector != null && (listenableFutureDetect = vexFwkUnifiedDetector.detect(bitmap, VexFwkOrientation.ORIENTATION_ROTATE_0)) != null && (result = (VexFwkUnifiedDetector.Result) listenableFutureDetect.get()) != null && (tagInfos = result.getTagInfos()) != null) {
                ArrayList arrayList = new ArrayList();
                for (VexFwkUnifiedDetector.TagInfo tagInfo : tagInfos) {
                    if (tagInfo instanceof VexFwkUnifiedDetector.TagInfo.Object) {
                        Rect rect = ((VexFwkUnifiedDetector.TagInfo.Object) tagInfo).getRect();
                        float score = ((VexFwkUnifiedDetector.TagInfo.Object) tagInfo).getScore();
                        ObjectCategory objectCategoryM8289c = m8289c(((VexFwkUnifiedDetector.TagInfo.Object) tagInfo).getTag());
                        objectEntity = new ObjectEntity(rect, score, objectCategoryM8289c, 8);
                        loggerBase.mo6511c(objectCategoryM8289c + " object is detected at " + rect, new Object[0]);
                    } else {
                        if (!(tagInfo instanceof VexFwkUnifiedDetector.TagInfo.Scene)) {
                            throw new C0436e0(7);
                        }
                        objectEntity = null;
                    }
                    if (objectEntity != null) {
                        arrayList.add(objectEntity);
                    }
                }
                objM20541a = arrayList;
            }
            if (objM20541a == null) {
                objM20541a = obj;
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        boolean z9 = objM20541a instanceof C6864m;
        if (!z9) {
            loggerBase.mo6511c(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "success! elapsed - ", " ms"), new Object[0]);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
        }
        if (!z9) {
            obj = objM20541a;
        }
        return (List) obj;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        LoggerBase loggerBase = this.f17625a;
        AbstractC6405j.m14278f(context, "context");
        try {
            VexFwkUnifiedDetector.Companion companion = VexFwkUnifiedDetector.INSTANCE;
            if (!companion.isAvailable()) {
                loggerBase.mo6510b("VexFwkUnifiedDetector is not available", new Object[0]);
            } else {
                if (companion.getSupportedModes().isEmpty()) {
                    loggerBase.mo6510b("VexFwkUnifiedDetector is not available", new Object[0]);
                    return;
                }
                VexFwkUnifiedDetector vexFwkUnifiedDetector = new VexFwkUnifiedDetector(context);
                vexFwkUnifiedDetector.configure(VexFwkUnifiedDetectorMode.OBJECT_DETECTION);
                this.f17626b = vexFwkUnifiedDetector;
            }
        } catch (Exception e2) {
            Throwable cause = e2.getCause();
            e2.printStackTrace();
            loggerBase.mo6510b("reason : " + cause + ArcCommonLog.TAG_COMMA + Unit.f28134a, new Object[0]);
        }
    }
}
