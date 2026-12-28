package com.samsung.android.app.smartcapture.solution.solutionadapter.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeType;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import com.samsung.android.app.smartcapture.solution.util.BitmapUtil;
import com.samsung.android.ocr.AbstractC2834b;
import cu.C3562a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p037bu.AbstractC1204b;
import p139f5.C4583h0;
import p156fu.C4888b;
import p156fu.C4889c;
import p234j5.C6099a;
import p248ju.AbstractC6197f;
import p477ud.C10373a;
import p484uq.C10397c;
import p522w9.AbstractC11267qe;
import p530wt.AbstractC11520f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/barcode/MlKitBarcodeExtractor;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MlKitBarcodeExtractor implements SolutionAdapter {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f16973b = 0;

    /* JADX INFO: renamed from: a */
    public final MlkitModelDownloadRequester f16974a = new MlkitModelDownloadRequester();

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/barcode/MlKitBarcodeExtractor$Companion;", "", "<init>", "()V", "TAG", "", "MAX_COUNT", "", "MARGIN_VALUE", "PADDING", "CONTRAST", "", "SCALE_UP_SIZE", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: c */
    public static Bitmap m8050c(Bitmap bitmap, int i11, int i12, int i13, int i14) {
        Bitmap bitmapCreateBitmap;
        Object objM20541a;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i11, i12, i13, i14);
            try {
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                th = th2;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            bitmapCreateBitmap = null;
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.m6502b("MlKitBarcodeExtractor", "failed to create bitmap " + thM14262a.getMessage());
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: d */
    public static C4888b m8051d(C10373a c10373a, int i11) {
        Bitmap bitmap = c10373a.f41544a;
        Integer numValueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
        Bitmap bitmap2 = c10373a.f41544a;
        Log.m6501a("MlKitBarcodeExtractor", "input image size:: width:: " + numValueOf + " height:: " + (bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null));
        return new C4888b(new C4583h0(i11, 3, c10373a));
    }

    /* JADX INFO: renamed from: e */
    public static List m8052e(int i11, Bitmap bitmap) {
        try {
            C4888b c4888bM8051d = m8051d(C10373a.m19629a(bitmap), i11);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            AbstractC11520f abstractC11520f = AbstractC6197f.f27539a;
            AbstractC1204b.m2909a(timeUnit, "unit is null");
            AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
            C4889c c4889c = new C4889c(new C4889c(c4888bM8051d, abstractC11520f), new C6099a(24, new C10397c(1)));
            C3562a c3562a = new C3562a(1);
            c4889c.m21997a(c3562a);
            Object objM10784a = c3562a.m10784a();
            AbstractC6405j.m14277e(objM10784a, "blockingGet(...)");
            return AbstractC7332o.m15762v0((Iterable) objM10784a);
        } catch (Throwable th2) {
            Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
            if (thM14262a == null) {
                return null;
            }
            Log.m6502b("MlKitBarcodeExtractor", "error in fetching barcode:: " + thM14262a.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Rect m8053f(Rect rect, float f11, float f12, boolean z9) {
        Object objM20541a;
        try {
            rect.top -= 100;
            rect.bottom -= 100;
            rect.left -= 100;
            rect.right -= 100;
            rect = m8054g(rect, f11, f12);
            if (z9) {
                int i11 = (int) (f12 / 2);
                rect.top += i11;
                rect.bottom += i11;
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.m6502b("MlKitBarcodeExtractor", thM14262a.getMessage());
        }
        return rect;
    }

    /* JADX INFO: renamed from: g */
    public static Rect m8054g(Rect rect, float f11, float f12) {
        float f13 = 1920;
        float f14 = f13 / f11;
        float f15 = f13 / f12;
        if (f14 < 1.0f || f15 < 1.0f) {
            Log.m6504d("MlKitBarcodeExtractor", "scaled ratio is within threshold " + f15 + " " + f14);
            return rect;
        }
        if (f14 >= f15) {
            f14 = f15;
        }
        rect.left = (int) (rect.left / f14);
        rect.right = (int) (rect.right / f14);
        rect.top = (int) (rect.top / f14);
        rect.bottom = (int) (rect.bottom / f14);
        Log.m6501a("MlKitBarcodeExtractor", "resized rect:: height:: " + rect.height() + " width:: " + rect.width());
        return rect;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0421  */
    /* JADX WARN: Code duplicated, block: B:124:0x0437  */
    /* JADX WARN: Code duplicated, block: B:127:0x043e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0489  */
    /* JADX WARN: Code duplicated, block: B:136:0x048c  */
    /* JADX WARN: Code duplicated, block: B:138:0x048f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0494  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0460 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ef A[LOOP:1: B:34:0x01e9->B:36:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x020d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0224  */
    /* JADX WARN: Code duplicated, block: B:42:0x0231  */
    /* JADX WARN: Code duplicated, block: B:43:0x0236  */
    /* JADX WARN: Code duplicated, block: B:45:0x0239  */
    /* JADX WARN: Code duplicated, block: B:46:0x023f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0242  */
    /* JADX WARN: Code duplicated, block: B:51:0x0251  */
    /* JADX WARN: Code duplicated, block: B:56:0x026a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0289 A[LOOP:3: B:57:0x0283->B:59:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x0364  */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x0421, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x01d0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x026a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x02cf, please report this as an issue */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Bitmap bitmapM8290a;
        C7339v c7339v;
        ArrayList<BarcodeEntity> arrayList;
        char c11;
        Bitmap bitmapM8050c;
        Bitmap bitmapM8290a2;
        List listM8052e;
        Bitmap bitmap2;
        LinkedHashSet linkedHashSet;
        int i11;
        LinkedHashSet linkedHashSet2;
        int i12;
        char c12;
        BarcodeEntity barcodeEntity;
        BarcodeEntity barcodeEntity2;
        Object objM20541a;
        Throwable thM14262a;
        Bitmap bitmapM8290a3;
        Object objM20541a2;
        List listM8052e2;
        BarcodeEntity barcodeEntity3;
        String str;
        ArrayList<BarcodeEntity> arrayList2;
        Bitmap bitmapM8292c;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        HashMap map = DeviceUtils.f12964a;
        boolean zM6379c = FeatureUtils.m6379c();
        C7339v c7339v2 = C7339v.f30921a;
        if (zM6379c) {
            Log.m6502b("MlKitBarcodeExtractor", "Unsupported Region(China)");
            return c7339v2;
        }
        BitmapUtil.f17630a.getClass();
        Bitmap bitmapM8292c2 = BitmapUtil.m8292c(1920, bitmap);
        if (bitmapM8292c2 == null || (bitmapM8290a = BitmapUtil.m8290a(bitmapM8292c2)) == null) {
            bitmapM8290a = bitmap;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        List listM8052e3 = m8052e(1, bitmapM8290a);
        if (listM8052e3 != null) {
            arrayList3.addAll(listM8052e3);
        }
        Log.m6501a("MlKitBarcodeExtractor", "barcode first attempt: " + arrayList3.size() + " time taken:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        BarcodeEntity barcodeEntity4 = (BarcodeEntity) AbstractC7332o.m15722J(arrayList3);
        if (barcodeEntity4 != null) {
            Rect rect = barcodeEntity4.f16647a;
            Log.m6501a("MlKitBarcodeExtractor", "start modify barcode");
            Log.m6501a("MlKitBarcodeExtractor", "before rect :: " + rect);
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, rect.bottom);
            rect2.left = rect2.left + (-150);
            rect2.top -= 150;
            rect2.right += 150;
            rect2.bottom += 150;
            c7339v = c7339v2;
            Rect rect3 = new Rect(Math.max(rect2.left, 0), Math.max(rect2.top, 0), Math.min(rect2.right, bitmapM8290a.getWidth()), Math.min(rect2.bottom, bitmapM8290a.getHeight()));
            float fMax = Math.max(rect3.width(), rect3.height()) / 2.0f;
            int iMax = (int) Math.max(rect3.centerX() - fMax, 0.0f);
            int iMin = (int) Math.min(rect3.centerX() + fMax, bitmapM8290a.getWidth());
            int iMax2 = (int) Math.max(rect3.centerY() - fMax, 0.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM8290a, iMax, iMax2, iMin - iMax, ((int) Math.min(rect3.centerY() + fMax, bitmapM8290a.getHeight())) - iMax2);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            Log.m6501a("MlKitBarcodeExtractor", "run square image region from first barcode location");
            List listM8052e4 = m8052e(1, bitmapCreateBitmap);
            bitmapCreateBitmap.recycle();
            if (listM8052e4 != null && !listM8052e4.isEmpty()) {
                Rect rect4 = ((BarcodeEntity) AbstractC7332o.m15720H(listM8052e4)).f16647a;
                int i13 = rect4.left + iMax;
                int i14 = rect4.top + iMax2;
                int i15 = rect4.right + iMax;
                int i16 = rect4.bottom + iMax2;
                StringBuilder sbM8502s = AbstractC2834b.m8502s("after rect :: ", " ", " ", i13, i14);
                sbM8502s.append(i15);
                sbM8502s.append(" ");
                sbM8502s.append(i16);
                Log.m6501a("MlKitBarcodeExtractor", sbM8502s.toString());
                rect.set(rect4.left + iMax, rect4.top + iMax2, rect4.right + iMax, rect4.bottom + iMax2);
                String str2 = ((BarcodeEntity) AbstractC7332o.m15720H(listM8052e4)).f16650d;
                AbstractC6405j.m14278f(str2, "<set-?>");
                barcodeEntity4.f16650d = str2;
                BarcodeType barcodeType = ((BarcodeEntity) AbstractC7332o.m15720H(listM8052e4)).f16651e;
                AbstractC6405j.m14278f(barcodeType, "<set-?>");
                barcodeEntity4.f16651e = barcodeType;
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList3) {
                if (((BarcodeEntity) obj).f16650d.length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Log.m6501a("MlKitBarcodeExtractor", "returning successful from first attempt:: " + arrayList.size());
                for (BarcodeEntity barcodeEntity5 : arrayList) {
                    Rect rectM8053f = m8053f(barcodeEntity5.f16647a, bitmap.getWidth(), bitmap.getHeight(), false);
                    AbstractC6405j.m14275c(rectM8053f);
                    barcodeEntity5.f16647a = rectM8053f;
                }
                return arrayList;
            }
            c11 = 2;
            bitmapM8050c = m8050c(bitmap, 0, bitmap.getHeight() / 4, bitmap.getWidth(), bitmap.getHeight() / 2);
            if (bitmapM8050c != null) {
                BitmapUtil.f17630a.getClass();
                bitmapM8292c = BitmapUtil.m8292c(1920, bitmapM8050c);
                if (bitmapM8292c != null) {
                    bitmapM8290a2 = BitmapUtil.m8290a(bitmapM8292c);
                } else {
                    bitmapM8290a2 = null;
                }
            } else {
                bitmapM8290a2 = null;
            }
            if (bitmapM8290a2 != null) {
                listM8052e = m8052e(1, bitmapM8290a2);
            } else {
                listM8052e = null;
            }
            if (listM8052e != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : listM8052e) {
                    if (((BarcodeEntity) obj2).f16650d.length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    Log.m6501a("MlKitBarcodeExtractor", "returning successful from second attempt:: " + arrayList2.size());
                    for (BarcodeEntity barcodeEntity6 : arrayList2) {
                        Rect rectM8053f2 = m8053f(barcodeEntity6.f16647a, bitmap.getWidth(), bitmap.getHeight() / 2, true);
                        AbstractC6405j.m14278f(rectM8053f2, "<set-?>");
                        barcodeEntity6.f16647a = rectM8053f2;
                    }
                    return arrayList2;
                }
            }
            if (arrayList3.isEmpty() || listM8052e == null) {
                bitmap2 = bitmapM8290a;
            } else {
                arrayList3.addAll(listM8052e);
                bitmap2 = bitmapM8290a2;
            }
            linkedHashSet = new LinkedHashSet();
            i11 = 0;
            for (Object obj3 : arrayList3) {
                i12 = i11 + 1;
                if (i11 >= 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                BarcodeEntity barcodeEntity7 = (BarcodeEntity) obj3;
                Log.m6501a("MlKitBarcodeExtractor", "testing:: " + barcodeEntity7.f16651e);
                if (bitmap2 == null && barcodeEntity7.f16650d.length() == 0) {
                    Rect rect5 = barcodeEntity7.f16647a;
                    try {
                        AbstractC6405j.m14275c(rect5);
                        int i17 = rect5.left - 100;
                        int i18 = rect5.top - 100;
                        barcodeEntity = null;
                        try {
                            try {
                                Rect rect6 = new Rect(Math.max(i17, 0), Math.max(i18, 0), Math.min(rect5.right + 100, bitmap2.getWidth()), Math.min(rect5.bottom + 100, bitmap2.getHeight()));
                                Bitmap bitmapM8050c2 = m8050c(bitmap2, rect6.left, rect6.top, rect6.width(), rect6.height());
                                Log.m6501a("MlKitBarcodeExtractor", "innerBarcode:: size:: " + i17 + " " + i18);
                                if (bitmapM8050c2 != null) {
                                    try {
                                        BitmapUtil.f17630a.getClass();
                                        Bitmap bitmapM8292c3 = BitmapUtil.m8292c(700, bitmapM8050c2);
                                        if (bitmapM8292c3 != null) {
                                            bitmapM8290a3 = BitmapUtil.m8290a(bitmapM8292c3);
                                        } else {
                                            bitmapM8290a3 = null;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        c12 = 2;
                                        objM20541a2 = AbstractC11267qe.m20541a(th);
                                        try {
                                            objM20541a = new Result(objM20541a2);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            objM20541a = AbstractC11267qe.m20541a(th);
                                        }
                                        thM14262a = Result.m14262a(objM20541a);
                                        if (thM14262a != null) {
                                            Log.m6502b("MlKitBarcodeExtractor", "error in fetching barcode:: " + thM14262a.getMessage());
                                        }
                                        barcodeEntity2 = barcodeEntity;
                                        if (barcodeEntity2 == null) {
                                        }
                                        c11 = c12;
                                        i11 = i12;
                                    }
                                } else {
                                    bitmapM8290a3 = null;
                                }
                                if (bitmapM8290a3 != null) {
                                    c12 = 2;
                                    try {
                                        listM8052e2 = m8052e(2, bitmapM8290a3);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        objM20541a2 = AbstractC11267qe.m20541a(th);
                                    }
                                } else {
                                    c12 = 2;
                                    listM8052e2 = null;
                                }
                                if (listM8052e2 != null && !listM8052e2.isEmpty()) {
                                    Rect rect7 = ((BarcodeEntity) AbstractC7332o.m15720H(listM8052e2)).f16647a;
                                    int i19 = rect7.left;
                                    int i21 = rect6.left;
                                    int i22 = rect7.top;
                                    int i23 = rect6.top;
                                    Log.m6501a("MlKitBarcodeExtractor", "innerBarcode after rect :: " + (i19 + i21) + " " + (i22 + i23) + " " + (rect7.right + i21) + " " + (rect7.bottom + i23));
                                    int i24 = rect7.left;
                                    int i25 = rect6.left;
                                    rect7.set(i24 + i25 + (-200), rect7.top + rect6.top + (-200), Math.min(rect7.right + i25, bitmap2.getWidth()) + (-200), Math.min(rect7.bottom + rect6.top, bitmap2.getHeight()) + (-200));
                                }
                                if (listM8052e2 == null || (barcodeEntity3 = (BarcodeEntity) AbstractC7332o.m15722J(listM8052e2)) == null || (str = barcodeEntity3.f16650d) == null || str.length() <= 0) {
                                    objM20541a2 = Unit.f28134a;
                                    objM20541a = new Result(objM20541a2);
                                    thM14262a = Result.m14262a(objM20541a);
                                    if (thM14262a != null) {
                                        Log.m6502b("MlKitBarcodeExtractor", "error in fetching barcode:: " + thM14262a.getMessage());
                                    }
                                } else {
                                    barcodeEntity2 = (BarcodeEntity) AbstractC7332o.m15722J(listM8052e2);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                c12 = 2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            c12 = c11;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        c12 = c11;
                        barcodeEntity = null;
                    }
                    if (barcodeEntity2 == null && barcodeEntity2.f16650d.length() > 0) {
                        Log.m6501a("MlKitBarcodeExtractor", "barcode inner barcode approach. total time taken:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        linkedHashSet.add(barcodeEntity2);
                    }
                    c11 = c12;
                    i11 = i12;
                } else {
                    c12 = c11;
                    barcodeEntity = null;
                }
                barcodeEntity2 = barcodeEntity;
                if (barcodeEntity2 == null) {
                }
                c11 = c12;
                i11 = i12;
            }
            Log.m6501a("MlKitBarcodeExtractor", "barcode final time taken:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (linkedHashSet.isEmpty()) {
                linkedHashSet2 = null;
            } else {
                linkedHashSet2 = linkedHashSet;
            }
            return linkedHashSet2 != null ? AbstractC7332o.m15762v0(linkedHashSet2) : c7339v;
        }
        c7339v = c7339v2;
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (((BarcodeEntity) obj).f16650d.length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Log.m6501a("MlKitBarcodeExtractor", "returning successful from first attempt:: " + arrayList.size());
            while (r2.hasNext()) {
                Rect rectM8053f3 = m8053f(barcodeEntity5.f16647a, bitmap.getWidth(), bitmap.getHeight(), false);
                AbstractC6405j.m14275c(rectM8053f3);
                barcodeEntity5.f16647a = rectM8053f3;
            }
            return arrayList;
        }
        c11 = 2;
        bitmapM8050c = m8050c(bitmap, 0, bitmap.getHeight() / 4, bitmap.getWidth(), bitmap.getHeight() / 2);
        if (bitmapM8050c != null) {
            BitmapUtil.f17630a.getClass();
            bitmapM8292c = BitmapUtil.m8292c(1920, bitmapM8050c);
            if (bitmapM8292c != null) {
                bitmapM8290a2 = BitmapUtil.m8290a(bitmapM8292c);
            } else {
                bitmapM8290a2 = null;
            }
        } else {
            bitmapM8290a2 = null;
        }
        if (bitmapM8290a2 != null) {
            listM8052e = m8052e(1, bitmapM8290a2);
        } else {
            listM8052e = null;
        }
        if (listM8052e != null) {
            arrayList2 = new ArrayList();
            while (r8.hasNext()) {
                if (((BarcodeEntity) obj2).f16650d.length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                Log.m6501a("MlKitBarcodeExtractor", "returning successful from second attempt:: " + arrayList2.size());
                while (r1.hasNext()) {
                    Rect rectM8053f4 = m8053f(barcodeEntity6.f16647a, bitmap.getWidth(), bitmap.getHeight() / 2, true);
                    AbstractC6405j.m14278f(rectM8053f4, "<set-?>");
                    barcodeEntity6.f16647a = rectM8053f4;
                }
                return arrayList2;
            }
        }
        if (arrayList3.isEmpty()) {
            bitmap2 = bitmapM8290a;
        } else {
            bitmap2 = bitmapM8290a;
        }
        linkedHashSet = new LinkedHashSet();
        i11 = 0;
        while (r6.hasNext()) {
            i12 = i11 + 1;
            if (i11 >= 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            BarcodeEntity barcodeEntity8 = (BarcodeEntity) obj3;
            Log.m6501a("MlKitBarcodeExtractor", "testing:: " + barcodeEntity8.f16651e);
            if (bitmap2 == null) {
                c12 = c11;
                barcodeEntity = null;
                barcodeEntity2 = barcodeEntity;
            } else {
                c12 = c11;
                barcodeEntity = null;
                barcodeEntity2 = barcodeEntity;
            }
            if (barcodeEntity2 == null) {
            }
            c11 = c12;
            i11 = i12;
        }
        Log.m6501a("MlKitBarcodeExtractor", "barcode final time taken:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (linkedHashSet.isEmpty()) {
            linkedHashSet2 = null;
        } else {
            linkedHashSet2 = linkedHashSet;
        }
        if (linkedHashSet2 != null) {
        }
    }
}
