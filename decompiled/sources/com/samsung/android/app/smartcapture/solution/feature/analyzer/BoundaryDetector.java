package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerAiModel;
import com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerBasicModel;
import com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p425rk.C8952a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BoundaryDetector;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoundaryDetector implements Analyzer {

    /* JADX INFO: renamed from: a */
    public final Context f16423a;

    /* JADX INFO: renamed from: b */
    public final Configuration.ScreenAiEngineConfiguration f16424b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/BoundaryDetector$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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
        public static final /* synthetic */ int[] f16425a;

        static {
            int[] iArr = new int[ScreenAiSubFeature.values().length];
            try {
                iArr[ScreenAiSubFeature.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenAiSubFeature.BOUNDARY_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16425a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public BoundaryDetector(Context context, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f16423a = context;
        this.f16424b = screenAiEngineConfiguration;
    }

    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        ArrayList arrayList;
        Log.m6504d("BoundaryDetector", "analyze");
        ScreenAiSubFeature screenAiSubFeature = screenAiOption.f16503b;
        AbstractC6405j.m14278f(screenAiSubFeature, "screenAiSubFeature");
        int i11 = WhenMappings.f16425a[screenAiSubFeature.ordinal()];
        SerModel serAiModel = (i11 == 1 || i11 != 2) ? new SerAiModel() : new SerBasicModel();
        SerModel serModel = serAiModel;
        TraceUtils.m6516a("boundaryDetectModelInit");
        serModel.mo8057g(this.f16423a);
        TraceUtils.m6517b("boundaryDetectModelInit");
        TraceUtils.m6516a("boundaryDetectModelGetResult");
        List listMo8047b = serModel.mo8047b(this.f16423a, bitmap, list, screenAiOption, screenAiContext);
        TraceUtils.m6517b("boundaryDetectModelGetResult");
        serModel.mo8055d();
        Log.m6504d("BoundaryDetector", "finish analyze");
        if (this.f16424b.m6897n0()) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listMo8047b, 10));
            Iterator it = listMo8047b.iterator();
            while (it.hasNext()) {
                arrayList2.add(((OnScreenEntity) it.next()).getF16738a());
            }
            arrayList = new ArrayList();
            for (Object obj : listMo8047b) {
                Rect f16738a = ((OnScreenEntity) obj).getF16738a();
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Rect rect = (Rect) it2.next();
                            if (f16738a.contains(rect) && f16738a.hashCode() != rect.hashCode()) {
                                break;
                            }
                        }
                    }
                }
                arrayList.add(obj);
            }
        } else {
            arrayList = new ArrayList();
            for (Object obj2 : listMo8047b) {
                OnScreenEntity onScreenEntity = (OnScreenEntity) obj2;
                Rect rect2 = screenAiContext.f16478a;
                if (rect2 != null ? rect2.contains(onScreenEntity.getF16738a()) : true) {
                    arrayList.add(obj2);
                }
            }
        }
        c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, arrayList, null));
        return Unit.f28134a;
    }
}
