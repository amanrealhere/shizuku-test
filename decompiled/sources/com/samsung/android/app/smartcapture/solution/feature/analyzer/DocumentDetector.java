package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineState;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.DocumentEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentDetectionType;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocDetector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p344og.C7879b;
import p425rk.C8952a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/DocumentDetector;", "Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/Analyzer;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DocumentDetector implements Analyzer {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f16426b = 0;

    /* JADX INFO: renamed from: a */
    public final C6866o f16427a = AbstractC11248pe.m20529b(new C7879b(17));

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/analyzer/DocumentDetector$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: Code duplicated, block: B:107:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac  */
    @Override // com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer
    /* JADX INFO: renamed from: b */
    public final Object mo7831b(Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, C8952a c8952a, Continuation continuation) {
        ArrayList arrayListM8083c;
        List listM15779i;
        Bitmap source = bitmap;
        Log.m6504d("DocumentDetector", "analyze");
        LoggerBase loggerBase = ((DocumentDewarper) this.f16427a.getValue()).f16999a;
        AbstractC6405j.m14278f(source, "source");
        if (DocumentDewarper.m8079b()) {
            Bitmap.Config config = source.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            boolean z9 = config != config2;
            if (z9) {
                source = source.copy(config2, true);
            }
            Bitmap bitmap2 = source;
            VexFwkDocDetector vexFwkDocDetector = new VexFwkDocDetector();
            try {
                vexFwkDocDetector.configure(VexFwkDocumentDetectionType.STILL_CAPTURE);
                long jCurrentTimeMillis = System.currentTimeMillis();
                AbstractC6405j.m14275c(bitmap2);
                VexFwkDocDetector.DetectResult detectResult = vexFwkDocDetector.detectDocument(bitmap2).get(2000L, TimeUnit.MILLISECONDS);
                VexFwkDocumentCorners corners = detectResult != null ? detectResult.getCorners() : null;
                loggerBase.mo6511c("document detection took " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, corners=" + (corners != null ? corners.size() : 0), new Object[0]);
                if (corners == null || corners.size() < 4) {
                    loggerBase.mo6511c("no document corners detected", new Object[0]);
                    try {
                        vexFwkDocDetector.close();
                    } catch (Throwable th2) {
                        AbstractC11267qe.m20541a(th2);
                    }
                    if (z9) {
                        try {
                            bitmap2.recycle();
                        } catch (Throwable th3) {
                            AbstractC11267qe.m20541a(th3);
                        }
                    }
                } else {
                    List<PointF> listM15755q0 = AbstractC7332o.m15755q0(corners, 4);
                    ArrayList<PointF> arrayList = new ArrayList(AbstractC7333p.m15774d(listM15755q0, 10));
                    for (PointF pointF : listM15755q0) {
                        arrayList.add(new PointF(pointF.x, pointF.y));
                    }
                    DocumentDewarper.Companion companion = DocumentDewarper.f16998b;
                    int width = bitmap2.getWidth();
                    int height = bitmap2.getHeight();
                    companion.getClass();
                    float f11 = width;
                    float f12 = height;
                    ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                    for (PointF pointF2 : arrayList) {
                        arrayList2.add(new PointF(AbstractC11346v1.m20595b(pointF2.x * f11, 0.0f, f11), AbstractC11346v1.m20595b(pointF2.y * f12, 0.0f, f12)));
                    }
                    arrayListM8083c = DocumentDewarper.Companion.m8083c(arrayList2);
                    if (arrayListM8083c == null) {
                        loggerBase.mo6511c("document corners are degenerate, ignoring: raw=" + arrayList + " px=" + arrayList2, new Object[0]);
                        try {
                            vexFwkDocDetector.close();
                        } catch (Throwable th4) {
                            AbstractC11267qe.m20541a(th4);
                        }
                        if (z9) {
                            bitmap2.recycle();
                        }
                    } else {
                        loggerBase.mo6511c("document detected, raw=" + arrayList + " px=" + arrayListM8083c, new Object[0]);
                        try {
                            vexFwkDocDetector.close();
                        } catch (Throwable th5) {
                            AbstractC11267qe.m20541a(th5);
                        }
                        if (z9) {
                            try {
                                bitmap2.recycle();
                            } catch (Throwable th6) {
                                AbstractC11267qe.m20541a(th6);
                            }
                        }
                    }
                }
            } catch (Throwable th7) {
                try {
                    loggerBase.mo6510b("document detection failed: " + th7.getMessage(), new Object[0]);
                    try {
                        vexFwkDocDetector.close();
                    } catch (Throwable th8) {
                        AbstractC11267qe.m20541a(th8);
                    }
                    if (z9) {
                        bitmap2.recycle();
                    }
                } catch (Throwable th9) {
                    try {
                        vexFwkDocDetector.close();
                    } catch (Throwable th10) {
                        AbstractC11267qe.m20541a(th10);
                    }
                    if (!z9) {
                        throw th9;
                    }
                    try {
                        bitmap2.recycle();
                        throw th9;
                    } catch (Throwable th11) {
                        AbstractC11267qe.m20541a(th11);
                        throw th9;
                    }
                }
            }
            if (arrayListM8083c == null) {
                listM15779i = C7339v.f30921a;
            } else {
                DocumentDewarper.f16998b.getClass();
                listM15779i = AbstractC7333p.m15779i(new DocumentEntity(DocumentDewarper.Companion.m8081a(arrayListM8083c), arrayListM8083c));
            }
            Log.m6504d("DocumentDetector", "finish analyze, documents=" + listM15779i.size());
            c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, listM15779i, null));
            return Unit.f28134a;
        }
        loggerBase.mo6509a("document detection unavailable on this device", new Object[0]);
        arrayListM8083c = null;
        if (arrayListM8083c == null) {
            listM15779i = C7339v.f30921a;
        } else {
            DocumentDewarper.f16998b.getClass();
            listM15779i = AbstractC7333p.m15779i(new DocumentEntity(DocumentDewarper.Companion.m8081a(arrayListM8083c), arrayListM8083c));
        }
        Log.m6504d("DocumentDetector", "finish analyze, documents=" + listM15779i.size());
        c8952a.invoke(new Snapshot(screenAiOption, PipelineState.END, listM15779i, null));
        return Unit.f28134a;
    }
}
