package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapCropper;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.SemanticImage;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipTextEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm.MiniLmTextEncoder;
import com.samsung.android.app.smartcapture.solution.util.DistanceUtil;
import com.samsung.android.app.smartcapture.solution.util.SimilarityUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p395qg.C8580i;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p534wx.C11561i;
import p534wx.C11568p;
import p534wx.InterfaceC11555c;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11726g0;
import p554xk.C12033a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/SemanticScreenEngine;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SemanticScreenEngine implements SolutionAdapter {

    /* JADX INFO: renamed from: e */
    public static final Companion f17007e = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final Configuration.ScreenAiEngineConfiguration f17008a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17009b;

    /* JADX INFO: renamed from: c */
    public TextEncoder f17010c;

    /* JADX INFO: renamed from: d */
    public ClipImageEncoder f17011d;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/SemanticScreenEngine$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "MINIMUM_IMAGE_RATIO", "F", "", "MAX_IMG_SIZE", "I", "MIN_TEXT_LENGTH", "MAX_IMAGE_TEXT_DISTANCE_RATIO", "IMAGE_TEXT_THRESHOLD", "TEXT_TEXT_THRESHOLD", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f17012a;

            static {
                int[] iArr = new int[Configuration.SmallVisionLanguageModel.values().length];
                try {
                    iArr[Configuration.SmallVisionLanguageModel.TINY_CLIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Configuration.SmallVisionLanguageModel.CLIP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Configuration.SmallVisionLanguageModel.TINYVIT_MINILM.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f17012a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public SemanticScreenEngine(Context context, Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration) {
        AbstractC6405j.m14278f(context, "context");
        this.f17008a = screenAiEngineConfiguration;
        Logger.f13199a.getClass();
        this.f17009b = Logger.Companion.m6513b("SemanticScreenEngine");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) throws Throwable {
        AbstractC6405j.m14278f(context, "context");
        ClipImageEncoder clipImageEncoder = this.f17011d;
        if (clipImageEncoder != null) {
            clipImageEncoder.m8089c();
        }
        TextEncoder textEncoder = this.f17010c;
        if (textEncoder != null) {
            textEncoder.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0392  */
    /* JADX WARN: Code duplicated, block: B:153:0x0398  */
    /* JADX WARN: Code duplicated, block: B:154:0x039b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x039d  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:166:0x03db  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:208:0x0535  */
    /* JADX WARN: Code duplicated, block: B:279:0x03de A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        ?? arrayList;
        ArrayList arrayList2;
        HeroEntity heroEntity;
        float fM8303a;
        Object next;
        ?? r20;
        ?? r21;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        double dSqrt;
        OcrData ocrData;
        TextEncoder textEncoder;
        Object next2;
        OcrData ocrData2;
        Integer numValueOf;
        List listMo8093a;
        Bitmap screenshot = bitmap;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        TextEntity textEntity = (TextEntity) AbstractC11564l.m20812e(AbstractC11564l.m20811d(AbstractC7332o.m15765x(collectedOnScreenEntityList), new Function1() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine$getSemanticTextExcludedRect$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(obj instanceof TextEntity);
            }
        }));
        C7339v c7339v = C7339v.f30921a;
        LoggerBase loggerBase = this.f17009b;
        int i17 = 0;
        if (textEntity == null || (ocrData2 = textEntity.f16755b) == null) {
            arrayList = c7339v;
        } else {
            ArrayList arrayList3 = new ArrayList();
            List<OcrData.BlockInfo> blockList = ocrData2.getBlockList();
            ArrayList<OcrData.BlockInfo> arrayList4 = new ArrayList();
            for (Object obj : blockList) {
                OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) obj;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : collectedOnScreenEntityList) {
                    if (obj2 instanceof BoundaryEntity) {
                        arrayList5.add(obj2);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    Iterator it = arrayList5.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!((BoundaryEntity) it.next()).f16660a.contains(blockInfo.getRect()));
                }
                arrayList4.add(obj);
            }
            for (OcrData.BlockInfo blockInfo2 : arrayList4) {
                OcrDataUtils.f13439a.getClass();
                ArrayList arrayListM6709c = OcrDataUtils.m6709c(blockInfo2);
                TextEncoder textEncoder2 = this.f17010c;
                if (textEncoder2 != null) {
                    ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(arrayListM6709c, 10));
                    Iterator it2 = arrayListM6709c.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(((OcrDataUtils.Sentence) it2.next()).f13440a);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj3 : arrayList6) {
                        if (((String) obj3).length() > 10) {
                            arrayList7.add(obj3);
                        }
                    }
                    listMo8093a = textEncoder2.mo8093a(arrayList7);
                } else {
                    listMo8093a = null;
                }
                if (listMo8093a != null) {
                    Iterator it3 = listMo8093a.iterator();
                    int i18 = 0;
                    while (it3.hasNext()) {
                        arrayList3.add(new SemanticText(((OcrDataUtils.Sentence) arrayListM6709c.get(i18)).f13441b, ((OcrDataUtils.Sentence) arrayListM6709c.get(i18)).f13440a, (float[]) it3.next()));
                        i18++;
                    }
                }
            }
            ArrayList arrayList8 = !arrayList3.isEmpty() ? arrayList3 : null;
            if (arrayList8 != null) {
                Iterator it4 = arrayList8.iterator();
                int length = 0;
                while (it4.hasNext()) {
                    length += ((SemanticText) it4.next()).f16728b.length();
                }
                numValueOf = Integer.valueOf(length / arrayList3.size());
            } else {
                numValueOf = null;
            }
            loggerBase.mo6511c("minSemanticTextLength: " + numValueOf, new Object[0]);
            int iIntValue = numValueOf != null ? numValueOf.intValue() : EnumC1814f0.EDITION_MAX_VALUE;
            arrayList = new ArrayList();
            for (Object obj4 : arrayList3) {
                if (((SemanticText) obj4).f16728b.length() >= iIntValue) {
                    arrayList.add(obj4);
                }
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ?? r11 = arrayList;
        if (zIsEmpty) {
            r11 = 0;
        }
        if (r11 == 0) {
            return c7339v;
        }
        TextEntity textEntity2 = (TextEntity) AbstractC11564l.m20812e(AbstractC11564l.m20811d(AbstractC7332o.m15765x(collectedOnScreenEntityList), new Function1() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine$getSemanticTextIncludedRect$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return Boolean.valueOf(obj5 instanceof TextEntity);
            }
        }));
        if (textEntity2 == null || (ocrData = textEntity2.f16755b) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (Rect rect : m8086c(screenshot, collectedOnScreenEntityList)) {
                List<OcrData.BlockInfo> blockList2 = ocrData.getBlockList();
                ArrayList<OcrData.BlockInfo> arrayList9 = new ArrayList();
                for (Object obj5 : blockList2) {
                    if (rect.contains(((OcrData.BlockInfo) obj5).getRect())) {
                        arrayList9.add(obj5);
                    }
                }
                int length2 = i17;
                OcrDataUtils.Sentence sentence = null;
                for (OcrData.BlockInfo blockInfo3 : arrayList9) {
                    OcrDataUtils.f13439a.getClass();
                    Iterator it5 = OcrDataUtils.m6709c(blockInfo3).iterator();
                    if (it5.hasNext()) {
                        next2 = it5.next();
                        if (it5.hasNext()) {
                            int length3 = ((OcrDataUtils.Sentence) next2).f13440a.length();
                            do {
                                Object next3 = it5.next();
                                int length4 = ((OcrDataUtils.Sentence) next3).f13440a.length();
                                if (length3 < length4) {
                                    length3 = length4;
                                    next2 = next3;
                                }
                            } while (it5.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    OcrDataUtils.Sentence sentence2 = (OcrDataUtils.Sentence) next2;
                    if (sentence2 != null) {
                        String str = sentence2.f13440a;
                        if (str.length() > length2) {
                            length2 = str.length();
                            sentence = sentence2;
                        }
                    }
                }
                if (sentence != null && (textEncoder = this.f17010c) != null) {
                    ArrayList arrayList10 = sentence.f13441b;
                    String str2 = sentence.f13440a;
                    arrayList2.add(new SemanticText(arrayList10, str2, textEncoder.mo8094b(str2)));
                }
                loggerBase.mo6511c("TextIncludedRect: " + (sentence != null ? sentence.f13441b : null), new Object[0]);
                i17 = 0;
            }
        }
        ArrayList arrayList11 = new ArrayList();
        for (Rect rect2 : m8086c(screenshot, collectedOnScreenEntityList)) {
            Bitmap bitmapM6440a = BitmapCropper.m6440a(screenshot, new RectF(rect2));
            ClipImageEncoder clipImageEncoder = this.f17011d;
            float[] fArrM8090d = clipImageEncoder != null ? clipImageEncoder.m8090d(bitmapM6440a) : null;
            loggerBase.mo6511c("image to embedding " + rect2 + " -> " + fArrM8090d, new Object[0]);
            if (fArrM8090d != null) {
                arrayList11.add(new SemanticImage(rect2, fArrM8090d));
            }
        }
        Iterator it6 = arrayList11.iterator();
        HeroEntity heroEntity2 = null;
        ?? r12 = r11;
        while (it6.hasNext()) {
            SemanticImage semanticImage = (SemanticImage) it6.next();
            double d11 = 2;
            double dSqrt2 = Math.sqrt(Math.pow(screenshot.getHeight(), d11) + Math.pow(screenshot.getWidth(), d11)) * ((double) 0.2f);
            loggerBase.m6514d("maxDistance: " + dSqrt2, new Object[0]);
            ArrayList<SemanticText> arrayList12 = new ArrayList();
            ?? r13 = r12;
            for (Object obj6 : r12) {
                Iterator it7 = it6;
                DistanceUtil distanceUtil = DistanceUtil.f17632a;
                Rect rect1 = semanticImage.f16725a;
                RectUtils rectUtils = RectUtils.f13146a;
                List list = ((SemanticText) obj6).f16727a;
                rectUtils.getClass();
                Rect rectM6482b = RectUtils.m6482b(list);
                distanceUtil.getClass();
                AbstractC6405j.m14278f(rect1, "rect1");
                int i19 = rect1.left;
                C7339v c7339v2 = c7339v;
                int i21 = rectM6482b.right;
                boolean z9 = true;
                double d12 = dSqrt2;
                boolean z11 = i19 <= i21 && rect1.right >= rectM6482b.left;
                int i22 = rect1.top;
                boolean z12 = z11;
                int i23 = rectM6482b.bottom;
                ArrayList arrayList13 = arrayList2;
                if (i22 <= i23) {
                    ?? r22 = r13;
                    r20 = r22;
                    r21 = r22;
                    if (rect1.bottom < rectM6482b.top) {
                    }
                    if (z12 || !z9) {
                        i11 = rect1.right;
                        i12 = rectM6482b.left;
                        if (i11 < i12) {
                            i13 = i12 - i11;
                        } else if (i19 > i21) {
                            i13 = i19 - i21;
                        } else {
                            i13 = 0;
                        }
                        i14 = rect1.bottom;
                        i15 = rectM6482b.top;
                        if (i14 < i15) {
                            i16 = i15 - i14;
                        } else if (i22 > i23) {
                            i16 = i22 - i23;
                        } else {
                            i16 = 0;
                        }
                        dSqrt = Math.sqrt(Math.pow(i16, d11) + Math.pow(i13, d11));
                    } else {
                        dSqrt = 0.0d;
                    }
                    loggerBase.m6514d("Image & Text -> Distance(" + dSqrt + ")", new Object[0]);
                    if (dSqrt < d12) {
                        arrayList12.add(obj6);
                    }
                    it6 = it7;
                    c7339v = c7339v2;
                    dSqrt2 = d12;
                    arrayList2 = arrayList13;
                    r13 = r21;
                } else {
                    r20 = r13;
                }
                z9 = false;
                r21 = r20;
                if (z12) {
                    i11 = rect1.right;
                    i12 = rectM6482b.left;
                    if (i11 < i12) {
                        i13 = i12 - i11;
                    } else if (i19 > i21) {
                        i13 = i19 - i21;
                    } else {
                        i13 = 0;
                    }
                    i14 = rect1.bottom;
                    i15 = rectM6482b.top;
                    if (i14 < i15) {
                        i16 = i15 - i14;
                    } else if (i22 > i23) {
                        i16 = i22 - i23;
                    } else {
                        i16 = 0;
                    }
                    dSqrt = Math.sqrt(Math.pow(i16, d11) + Math.pow(i13, d11));
                } else {
                    i11 = rect1.right;
                    i12 = rectM6482b.left;
                    if (i11 < i12) {
                        i13 = i12 - i11;
                    } else if (i19 > i21) {
                        i13 = i19 - i21;
                    } else {
                        i13 = 0;
                    }
                    i14 = rect1.bottom;
                    i15 = rectM6482b.top;
                    if (i14 < i15) {
                        i16 = i15 - i14;
                    } else if (i22 > i23) {
                        i16 = i22 - i23;
                    } else {
                        i16 = 0;
                    }
                    dSqrt = Math.sqrt(Math.pow(i16, d11) + Math.pow(i13, d11));
                }
                loggerBase.m6514d("Image & Text -> Distance(" + dSqrt + ")", new Object[0]);
                if (dSqrt < d12) {
                    arrayList12.add(obj6);
                }
                it6 = it7;
                c7339v = c7339v2;
                dSqrt2 = d12;
                arrayList2 = arrayList13;
                r13 = r21;
            }
            Iterator it8 = it6;
            C7339v c7339v3 = c7339v;
            ArrayList arrayList14 = arrayList2;
            ?? r23 = r13;
            float f11 = 0.0f;
            SemanticText semanticText = null;
            for (SemanticText semanticText2 : arrayList12) {
                SimilarityUtil similarityUtil = SimilarityUtil.f17650a;
                float[] fArr = semanticImage.f16726b;
                float[] fArr2 = semanticText2.f16729c;
                similarityUtil.getClass();
                float fM8303a2 = SimilarityUtil.m8303a(fArr, fArr2);
                loggerBase.mo6511c("Image <-> Text similarity:: " + fM8303a2, new Object[0]);
                if (arrayList14 != null) {
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj7 : arrayList14) {
                        Rect rect3 = semanticImage.f16725a;
                        RectUtils rectUtils2 = RectUtils.f13146a;
                        List list2 = ((SemanticText) obj7).f16727a;
                        rectUtils2.getClass();
                        if (rect3.contains(RectUtils.m6482b(list2))) {
                            arrayList15.add(obj7);
                        }
                    }
                    Iterator it9 = arrayList15.iterator();
                    if (it9.hasNext()) {
                        next = it9.next();
                        if (it9.hasNext()) {
                            int length5 = ((SemanticText) next).f16728b.length();
                            do {
                                Object next4 = it9.next();
                                int length6 = ((SemanticText) next4).f16728b.length();
                                if (length5 < length6) {
                                    next = next4;
                                    length5 = length6;
                                }
                            } while (it9.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    SemanticText semanticText3 = (SemanticText) next;
                    if (semanticText3 != null) {
                        SimilarityUtil similarityUtil2 = SimilarityUtil.f17650a;
                        float[] fArr3 = semanticText3.f16729c;
                        similarityUtil2.getClass();
                        fM8303a = SimilarityUtil.m8303a(fArr3, fArr2);
                        loggerBase.mo6511c("Text in Image <-> Text similarity:: " + fM8303a, new Object[0]);
                    } else {
                        fM8303a = 0.0f;
                    }
                } else {
                    fM8303a = 0.0f;
                }
                if (fM8303a > 0.85d) {
                    fM8303a2 += fM8303a * 0.1f;
                }
                if (fM8303a2 > f11) {
                    semanticText = new SemanticText(semanticText2.f16727a, semanticText2.f16728b, fArr2);
                    f11 = fM8303a2;
                }
            }
            if (semanticText == null) {
                heroEntity = null;
            } else {
                if (f11 <= 0.35f) {
                    semanticText = null;
                }
                if (semanticText != null) {
                    RectUtils rectUtils3 = RectUtils.f13146a;
                    List list3 = semanticText.f16727a;
                    rectUtils3.getClass();
                    Rect rectM6482b2 = RectUtils.m6482b(list3);
                    loggerBase.mo6511c(AbstractC6317a.m14164h(rectM6482b2, "Max Sim Image & Text -> "), new Object[0]);
                    DistanceUtil distanceUtil2 = DistanceUtil.f17632a;
                    Rect rect4 = semanticImage.f16725a;
                    distanceUtil2.getClass();
                    AbstractC6405j.m14278f(rect4, "rect1");
                    Rect rect5 = new Rect();
                    rect5.left = Math.min(rect4.left, rectM6482b2.left);
                    rect5.top = Math.min(rect4.top, rectM6482b2.top);
                    rect5.right = Math.max(rect4.right, rectM6482b2.right);
                    rect5.bottom = Math.max(rect4.bottom, rectM6482b2.bottom);
                    heroEntity = new HeroEntity(rect5, f11, null, semanticText, semanticImage);
                } else {
                    heroEntity = null;
                }
            }
            if (heroEntity != null) {
                if (heroEntity.f16678b <= (heroEntity2 != null ? heroEntity2.f16678b : 0.0f)) {
                    heroEntity = null;
                }
                if (heroEntity != null) {
                    heroEntity2 = heroEntity;
                }
            }
            it6 = it8;
            screenshot = bitmap;
            c7339v = c7339v3;
            arrayList2 = arrayList14;
            r12 = r23;
        }
        return heroEntity2 != null ? AbstractC7333p.m15779i(heroEntity2) : c7339v;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8086c(Bitmap bitmap, List list) {
        float width = bitmap.getWidth() * bitmap.getHeight() * 0.04f;
        this.f17009b.m6514d("MIN image threshold: " + width + " / 4.0 %", new Object[0]);
        InterfaceC11562j c11561i = new C11561i(1, AbstractC11564l.m20817j(AbstractC11564l.m20811d(AbstractC11564l.m20811d(AbstractC7332o.m15765x(list), new Function1() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine$getBoundaryResult$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(obj instanceof BoundaryEntity);
            }
        }), new C8580i(width, 3)), new C12033a(0)), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine$getBoundaryResult$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Rect rect = (Rect) obj2;
                Rect rect2 = (Rect) obj;
                return AbstractC11726g0.m21021b(Integer.valueOf(rect.height() * rect.width()), Integer.valueOf(rect2.height() * rect2.width()));
            }
        });
        InterfaceC11562j interfaceC11562jTake = c11561i instanceof InterfaceC11555c ? ((InterfaceC11555c) c11561i).take() : new C11568p(c11561i);
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC11562jTake.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        Object objM20541a;
        Configuration.ScreenAiEngineConfiguration screenAiEngineConfiguration = this.f17008a;
        AbstractC6405j.m14278f(context, "context");
        try {
            f17007e.getClass();
            Configuration.SmallVisionLanguageModel smallVisionLanguageModelM6895M0 = screenAiEngineConfiguration.m6895M0();
            int i11 = -1;
            int i12 = smallVisionLanguageModelM6895M0 == null ? -1 : Companion.WhenMappings.f17012a[smallVisionLanguageModelM6895M0.ordinal()];
            TextEncoder miniLmTextEncoder = null;
            this.f17011d = (i12 == 1 || i12 == 2) ? new ClipImageEncoder(context) : null;
            Configuration.SmallVisionLanguageModel smallVisionLanguageModelM6895M1 = screenAiEngineConfiguration.m6895M0();
            if (smallVisionLanguageModelM6895M1 != null) {
                i11 = Companion.WhenMappings.f17012a[smallVisionLanguageModelM6895M1.ordinal()];
            }
            if (i11 == 1 || i11 == 2) {
                ClipTextEncoder clipTextEncoder = new ClipTextEncoder(context);
                clipTextEncoder.m8095c();
                miniLmTextEncoder = clipTextEncoder;
            } else if (i11 == 3) {
                miniLmTextEncoder = new MiniLmTextEncoder(context);
            }
            this.f17010c = miniLmTextEncoder;
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f17009b.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
        }
    }
}
