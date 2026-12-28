package com.samsung.android.app.smartcapture.solution.solutionadapter.document;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.vexfwk.docscan.VexFwkDocDewarpModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocDetector;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocDewarper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/document/DocumentDewarper;", "", "<init>", "()V", "Result", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DocumentDewarper {

    /* JADX INFO: renamed from: b */
    public static final Companion f16998b = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final LoggerBase f16999a;

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/document/DocumentDewarper$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "AI_MODE", "I", "", "TIMEOUT_MS", "J", "", "MIN_AREA_PX", "F", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static Rect m8081a(List list) {
            if (list.isEmpty()) {
                return new Rect();
            }
            Iterator it = list.iterator();
            float f11 = -3.4028235E38f;
            float f12 = Float.MAX_VALUE;
            float f13 = Float.MAX_VALUE;
            float f14 = -3.4028235E38f;
            while (it.hasNext()) {
                PointF pointF = (PointF) it.next();
                float f15 = pointF.x;
                if (f15 < f12) {
                    f12 = f15;
                }
                float f16 = pointF.y;
                if (f16 < f13) {
                    f13 = f16;
                }
                if (f15 > f11) {
                    f11 = f15;
                }
                if (f16 > f14) {
                    f14 = f16;
                }
            }
            return new Rect((int) f12, (int) f13, (int) f11, (int) f14);
        }

        /* JADX INFO: renamed from: b */
        public static Rect m8082b(Matrix matrix, Rect r5) {
            AbstractC6405j.m14278f(r5, "r");
            float f11 = r5.left;
            float f12 = r5.top;
            float f13 = r5.right;
            float f14 = r5.bottom;
            float[] fArr = {f11, f12, f13, f12, f13, f14, f11, f14};
            matrix.mapPoints(fArr);
            float fMin = fArr[0];
            float[] fArr2 = {fArr[2], fArr[4], fArr[6]};
            for (int i11 = 0; i11 < 3; i11++) {
                fMin = Math.min(fMin, fArr2[i11]);
            }
            float fMin2 = fArr[1];
            float[] fArr3 = {fArr[3], fArr[5], fArr[7]};
            for (int i12 = 0; i12 < 3; i12++) {
                fMin2 = Math.min(fMin2, fArr3[i12]);
            }
            return new Rect((int) fMin, (int) fMin2, (int) AbstractC11726g0.m21022c(fArr[0], fArr[2], fArr[4], fArr[6]), (int) AbstractC11726g0.m21022c(fArr[1], fArr[3], fArr[5], fArr[7]));
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0044 A[LOOP:1: B:17:0x003e->B:19:0x0044, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x005c A[LOOP:2: B:21:0x0056->B:23:0x005c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:26:0x007d  */
        /* JADX WARN: Code duplicated, block: B:27:0x007f  */
        /* JADX WARN: Code duplicated, block: B:30:0x0088  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[LOOP:3: B:39:0x00d7->B:40:0x00d9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ef A[LOOP:4: B:42:0x00ed->B:43:0x00ef, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:46:0x011d A[RETURN] */
        /* JADX INFO: renamed from: c */
        public static ArrayList m8083c(List list) {
            Iterator it;
            double d11;
            double d12;
            Iterator it2;
            List listM15754p0;
            C5478g it3;
            Object next;
            float f11;
            Object next2;
            float f12;
            Integer num;
            int iIntValue;
            ArrayList arrayList;
            int i11;
            int i12;
            int size;
            float f13;
            if (list.size() >= 4) {
                List<PointF> listM15755q0 = AbstractC7332o.m15755q0(list, 4);
                if (listM15755q0.isEmpty()) {
                    it = listM15755q0.iterator();
                    d11 = 0.0d;
                    d12 = 0.0d;
                    while (it.hasNext()) {
                        d12 += (double) ((PointF) it.next()).x;
                    }
                    final double d13 = d12 / 4.0d;
                    it2 = listM15755q0.iterator();
                    while (it2.hasNext()) {
                        d11 += (double) ((PointF) it2.next()).y;
                    }
                    final double d14 = d11 / 4.0d;
                    listM15754p0 = AbstractC7332o.m15754p0(listM15755q0, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper$Companion$sortCornersClockwise$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            PointF pointF = (PointF) obj;
                            double d15 = pointF.y;
                            double d16 = d14;
                            double d17 = pointF.x;
                            double d18 = d13;
                            PointF pointF2 = (PointF) obj2;
                            return AbstractC11726g0.m21021b(Double.valueOf(Math.atan2(d15 - d16, d17 - d18)), Double.valueOf(Math.atan2(((double) pointF2.y) - d16, ((double) pointF2.x) - d18)));
                        }
                    });
                    it3 = AbstractC7333p.m15777g(listM15754p0).iterator();
                    if (it3.f25227c) {
                        next = it3.next();
                        if (it3.f25227c) {
                            int iIntValue2 = ((Number) next).intValue();
                            f11 = ((PointF) listM15754p0.get(iIntValue2)).x + ((PointF) listM15754p0.get(iIntValue2)).y;
                            do {
                                next2 = it3.next();
                                int iIntValue3 = ((Number) next2).intValue();
                                f12 = ((PointF) listM15754p0.get(iIntValue3)).x + ((PointF) listM15754p0.get(iIntValue3)).y;
                                if (Float.compare(f11, f12) > 0) {
                                    next = next2;
                                    f11 = f12;
                                }
                            } while (it3.f25227c);
                        }
                    } else {
                        next = null;
                    }
                    num = (Integer) next;
                    if (num != null) {
                        iIntValue = num.intValue();
                        arrayList = new ArrayList(4);
                        i11 = 0;
                        for (i12 = 0; i12 < 4; i12++) {
                            arrayList.add((PointF) listM15754p0.get((iIntValue + i12) % 4));
                        }
                        size = arrayList.size();
                        f13 = 0.0f;
                        while (i11 < size) {
                            PointF pointF = (PointF) arrayList.get(i11);
                            i11++;
                            PointF pointF2 = (PointF) arrayList.get(i11 % arrayList.size());
                            f13 += (pointF.x * pointF2.y) - (pointF2.x * pointF.y);
                        }
                        if (Math.abs(f13) / 2.0f >= 1.0f) {
                            return arrayList;
                        }
                    }
                } else {
                    for (PointF pointF3 : listM15755q0) {
                        if (Float.isNaN(pointF3.x) || Float.isNaN(pointF3.y)) {
                        }
                    }
                    it = listM15755q0.iterator();
                    d11 = 0.0d;
                    d12 = 0.0d;
                    while (it.hasNext()) {
                        d12 += (double) ((PointF) it.next()).x;
                    }
                    final double d15 = d12 / 4.0d;
                    it2 = listM15755q0.iterator();
                    while (it2.hasNext()) {
                        d11 += (double) ((PointF) it2.next()).y;
                    }
                    final double d16 = d11 / 4.0d;
                    listM15754p0 = AbstractC7332o.m15754p0(listM15755q0, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper$Companion$sortCornersClockwise$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            PointF pointF4 = (PointF) obj;
                            double d17 = pointF4.y;
                            double d18 = d16;
                            double d19 = pointF4.x;
                            double d110 = d15;
                            PointF pointF5 = (PointF) obj2;
                            return AbstractC11726g0.m21021b(Double.valueOf(Math.atan2(d17 - d18, d19 - d110)), Double.valueOf(Math.atan2(((double) pointF5.y) - d18, ((double) pointF5.x) - d110)));
                        }
                    });
                    it3 = AbstractC7333p.m15777g(listM15754p0).iterator();
                    if (it3.f25227c) {
                        next = null;
                    } else {
                        next = it3.next();
                        if (it3.f25227c) {
                            int iIntValue4 = ((Number) next).intValue();
                            f11 = ((PointF) listM15754p0.get(iIntValue4)).x + ((PointF) listM15754p0.get(iIntValue4)).y;
                            do {
                                next2 = it3.next();
                                int iIntValue5 = ((Number) next2).intValue();
                                f12 = ((PointF) listM15754p0.get(iIntValue5)).x + ((PointF) listM15754p0.get(iIntValue5)).y;
                                if (Float.compare(f11, f12) > 0) {
                                    next = next2;
                                    f11 = f12;
                                }
                            } while (it3.f25227c);
                        }
                    }
                    num = (Integer) next;
                    if (num != null) {
                        iIntValue = num.intValue();
                        arrayList = new ArrayList(4);
                        i11 = 0;
                        while (i12 < 4) {
                            arrayList.add((PointF) listM15754p0.get((iIntValue + i12) % 4));
                        }
                        size = arrayList.size();
                        f13 = 0.0f;
                        while (i11 < size) {
                            PointF pointF4 = (PointF) arrayList.get(i11);
                            i11++;
                            PointF pointF5 = (PointF) arrayList.get(i11 % arrayList.size());
                            f13 += (pointF4.x * pointF5.y) - (pointF5.x * pointF4.y);
                        }
                        if (Math.abs(f13) / 2.0f >= 1.0f) {
                            return arrayList;
                        }
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/document/DocumentDewarper$Result;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Result {

        /* JADX INFO: renamed from: a */
        public final Bitmap f17002a;

        /* JADX INFO: renamed from: b */
        public final Matrix f17003b;

        public Result(Bitmap bitmap, Matrix matrix) {
            this.f17002a = bitmap;
            this.f17003b = matrix;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return AbstractC6405j.m14274b(this.f17002a, result.f17002a) && AbstractC6405j.m14274b(this.f17003b, result.f17003b);
        }

        public final int hashCode() {
            return this.f17003b.hashCode() + (this.f17002a.hashCode() * 31);
        }

        public final String toString() {
            return "Result(bitmap=" + this.f17002a + ", toOriginal=" + this.f17003b + ")";
        }
    }

    public DocumentDewarper() {
        Logger.f13199a.getClass();
        this.f16999a = Logger.Companion.m6513b("DocumentDewarper");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8079b() {
        Object objM20541a;
        try {
            objM20541a = Boolean.valueOf(VexFwkDocDetector.INSTANCE.isAvailable() && VexFwkDocDewarper.INSTANCE.isAvailable());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0103 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r16
      0x0103: PHI (r16v2 ??) = (r16v3 ??), (r16v5 ??) binds: [B:68:0x0233, B:43:0x0101] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [com.samsung.android.app.smartcapture.solution.solutionadapter.document.DocumentDewarper$Result] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX INFO: renamed from: a */
    public final Result m8080a(Bitmap source, List list) {
        ?? r16;
        boolean z9;
        AbstractC6405j.m14278f(source, "source");
        f16998b.getClass();
        ArrayList arrayListM8083c = Companion.m8083c(list);
        TimeUnit timeUnit = null;
        LoggerBase loggerBase = this.f16999a;
        if (arrayListM8083c == null) {
            loggerBase.mo6511c("dewarp skipped: need 4 corners enclosing an area, got " + list, new Object[0]);
            return null;
        }
        if (!m8079b()) {
            loggerBase.mo6509a("dewarp unavailable on this device", new Object[0]);
            return null;
        }
        Bitmap.Config config = source.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        boolean z11 = config != config2;
        Bitmap bitmapCopy = z11 ? source.copy(config2, true) : source;
        VexFwkDocDewarper vexFwkDocDewarper = new VexFwkDocDewarper();
        try {
            vexFwkDocDewarper.configure();
            VexFwkDocDewarpModes.Companion.DewarpMode dewarpModeFromIntToDewarpMode = VexFwkDocDewarpModes.INSTANCE.fromIntToDewarpMode(2);
            if (dewarpModeFromIntToDewarpMode != null) {
                r16 = 0;
                try {
                    float width = bitmapCopy.getWidth();
                    float height = bitmapCopy.getHeight();
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM8083c, 10));
                    Iterator it = arrayListM8083c.iterator();
                    while (it.hasNext()) {
                        PointF pointF = (PointF) it.next();
                        float f11 = height;
                        z9 = z11;
                        Iterator it2 = it;
                        try {
                            arrayList.add(new PointF(AbstractC11346v1.m20595b(pointF.x / width, 0.0f, 1.0f), AbstractC11346v1.m20595b(pointF.y / f11, 0.0f, 1.0f)));
                            height = f11;
                            z11 = z9;
                            it = it2;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                loggerBase.mo6510b("dewarp failed: " + th.getMessage(), new Object[0]);
                                return r16;
                            } finally {
                                try {
                                    vexFwkDocDewarper.close();
                                } catch (Throwable th3) {
                                    AbstractC11267qe.m20541a(th3);
                                }
                                if (z9) {
                                    try {
                                        bitmapCopy.recycle();
                                    } catch (Throwable th4) {
                                        AbstractC11267qe.m20541a(th4);
                                    }
                                }
                            }
                        }
                    }
                    z9 = z11;
                    CompletableFuture<Bitmap> completableFutureDewarpDocument = vexFwkDocDewarper.dewarpDocument(bitmapCopy, new VexFwkDocumentCorners((PointF[]) arrayList.toArray(new PointF[0])), dewarpModeFromIntToDewarpMode);
                    timeUnit = TimeUnit.MILLISECONDS;
                    Bitmap bitmap = completableFutureDewarpDocument.get(2000L, timeUnit);
                    if (bitmap == null) {
                        try {
                            vexFwkDocDewarper.close();
                        } catch (Throwable th5) {
                            AbstractC11267qe.m20541a(th5);
                        }
                        if (z9) {
                        }
                        return r16;
                    }
                    float width2 = bitmap.getWidth();
                    float height2 = bitmap.getHeight();
                    float[] fArr = {0.0f, 0.0f, width2, 0.0f, width2, height2, 0.0f, height2};
                    float[] fArr2 = {((PointF) arrayListM8083c.get(0)).x, ((PointF) arrayListM8083c.get(0)).y, ((PointF) arrayListM8083c.get(1)).x, ((PointF) arrayListM8083c.get(1)).y, ((PointF) arrayListM8083c.get(2)).x, ((PointF) arrayListM8083c.get(2)).y, ((PointF) arrayListM8083c.get(3)).x, ((PointF) arrayListM8083c.get(3)).y};
                    Matrix matrix = new Matrix();
                    matrix.setPolyToPoly(fArr, 0, fArr2, 0, 4);
                    loggerBase.mo6511c("dewarped " + source.getWidth() + "x" + source.getHeight() + " -> " + bitmap.getWidth() + "x" + bitmap.getHeight(), new Object[0]);
                    Result result = new Result(bitmap, matrix);
                    try {
                        vexFwkDocDewarper.close();
                    } catch (Throwable th6) {
                        AbstractC11267qe.m20541a(th6);
                    }
                    if (z9) {
                        try {
                            bitmapCopy.recycle();
                        } catch (Throwable th7) {
                            AbstractC11267qe.m20541a(th7);
                        }
                    }
                    return result;
                } catch (Throwable th8) {
                    th = th8;
                    z9 = z11;
                    loggerBase.mo6510b("dewarp failed: " + th.getMessage(), new Object[0]);
                    return r16;
                }
            }
            loggerBase.mo6510b("invalid dewarp mode 2", new Object[0]);
            vexFwkDocDewarper.close();
            if (z11) {
                bitmapCopy.recycle();
                return null;
            }
            r16 = 0;
        } catch (Throwable th9) {
            th = th9;
            r16 = timeUnit;
        }
        return r16;
    }
}
