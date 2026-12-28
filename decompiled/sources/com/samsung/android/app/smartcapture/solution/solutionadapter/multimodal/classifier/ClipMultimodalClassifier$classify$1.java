package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.SemanticImage;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SemanticClass;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipTextEncoder;
import com.samsung.android.app.smartcapture.solution.util.SimilarityUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7343z;
import my.C7414b;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11726g0;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/solution/model/MultimodalEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$classify$1", m18691f = "ClipMultimodalClassifier.kt", m18692l = {399}, m18693m = "invokeSuspend", m18694v = 1)
final class ClipMultimodalClassifier$classify$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public List f17181H;

    /* JADX INFO: renamed from: L */
    public ScreenAiContext f17182L;

    /* JADX INFO: renamed from: M */
    public Bitmap f17183M;

    /* JADX INFO: renamed from: Q */
    public int f17184Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ List f17185V1;

    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object f17186X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ ClipMultimodalClassifier f17187Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ Context f17188Z;

    /* JADX INFO: renamed from: e */
    public C7414b f17189e;

    /* JADX INFO: renamed from: f */
    public ClipMultimodalClassifier f17190f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ ScreenAiContext f17191h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ Bitmap f17192i2;

    /* JADX INFO: renamed from: s */
    public Context f17193s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipMultimodalClassifier$classify$1(ClipMultimodalClassifier clipMultimodalClassifier, Context context, List list, ScreenAiContext screenAiContext, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17187Y = clipMultimodalClassifier;
        this.f17188Z = context;
        this.f17185V1 = list;
        this.f17191h2 = screenAiContext;
        this.f17192i2 = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ClipMultimodalClassifier$classify$1 clipMultimodalClassifier$classify$1 = new ClipMultimodalClassifier$classify$1(this.f17187Y, this.f17188Z, this.f17185V1, this.f17191h2, this.f17192i2, continuation);
        clipMultimodalClassifier$classify$1.f17186X = obj;
        return clipMultimodalClassifier$classify$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClipMultimodalClassifier$classify$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0500  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [mu.v] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C7414b c7414b;
        ClipMultimodalClassifier clipMultimodalClassifier;
        Context context;
        List list;
        ScreenAiContext screenAiContext;
        Bitmap bitmap;
        Object obj2;
        Object arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        float[] fArrM8090d;
        Rect rect;
        MultimodalEntity multimodalEntity;
        OcrData ocrData;
        OcrData ocrData2;
        List<OcrData.BlockInfo> blockList;
        OcrData ocrData3;
        List<OcrData.BlockInfo> blockList2;
        OcrData ocrData4;
        List<OcrData.BlockInfo> blockList3;
        OcrData ocrData5;
        List<OcrData.BlockInfo> blockList4;
        CoroutineScope coroutineScope = (CoroutineScope) this.f17186X;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17184Q;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            c7414b = ClipMultimodalClassifier.f17174e;
            this.f17186X = coroutineScope;
            this.f17189e = c7414b;
            clipMultimodalClassifier = this.f17187Y;
            this.f17190f = clipMultimodalClassifier;
            context = this.f17188Z;
            this.f17193s = context;
            List list2 = this.f17185V1;
            this.f17181H = list2;
            ScreenAiContext screenAiContext2 = this.f17191h2;
            this.f17182L = screenAiContext2;
            Bitmap bitmap2 = this.f17192i2;
            this.f17183M = bitmap2;
            this.f17184Q = 1;
            if (c7414b.mo14314a(this) == enumC9174a) {
                return enumC9174a;
            }
            list = list2;
            screenAiContext = screenAiContext2;
            bitmap = bitmap2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = this.f17183M;
            screenAiContext = this.f17182L;
            List list3 = this.f17181H;
            context = this.f17193s;
            clipMultimodalClassifier = this.f17190f;
            C7414b c7414b2 = this.f17189e;
            AbstractC11267qe.m20542b(obj);
            c7414b = c7414b2;
            list = list3;
        }
        try {
            LoggerBase loggerBase = clipMultimodalClassifier.f17178b;
            loggerBase.mo6511c("classify", new Object[0]);
            ClipMultimodalClassifier.m8112d(clipMultimodalClassifier, context);
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof TextEntity) {
                    arrayList7.add(obj3);
                }
            }
            TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList7);
            if (textEntity != null && (ocrData5 = textEntity.f16755b) != null && (blockList4 = ocrData5.getBlockList()) != null) {
                for (OcrData.BlockInfo blockInfo : blockList4) {
                    OcrDataUtils.f13439a.getClass();
                    ArrayList arrayListM6709c = OcrDataUtils.m6709c(blockInfo);
                    ArrayList<OcrDataUtils.Sentence> arrayList8 = new ArrayList();
                    for (Object obj4 : arrayListM6709c) {
                        obj2 = null;
                        try {
                            if (((OcrDataUtils.Sentence) obj4).f13440a.length() > 2) {
                                arrayList8.add(obj4);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th));
                                if (thM14262a != null) {
                                    clipMultimodalClassifier.f17178b.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
                                }
                                arrayList = C7339v.f30921a;
                                return arrayList;
                            } finally {
                                c7414b.mo14315d(obj2);
                            }
                        }
                    }
                    for (OcrDataUtils.Sentence sentence : arrayList8) {
                        ArrayList arrayList9 = sentence.f13441b;
                        String str = sentence.f13440a;
                        ClipTextEncoder clipTextEncoder = ClipMultimodalClassifier.f17176g;
                        AbstractC6405j.m14275c(clipTextEncoder);
                        arrayList5.add(new SemanticText(arrayList9, str, clipTextEncoder.mo8094b(str)));
                    }
                }
            }
            obj2 = null;
            for (String str2 : ClipMultimodalClassifier.f17173d) {
                List listM15779i = AbstractC7333p.m15779i(new Rect());
                ClipTextEncoder clipTextEncoder2 = ClipMultimodalClassifier.f17176g;
                AbstractC6405j.m14275c(clipTextEncoder2);
                arrayList6.add(new SemanticText(listM15779i, str2, clipTextEncoder2.mo8094b(str2)));
            }
            ArrayList arrayList10 = new ArrayList();
            for (Object obj5 : list) {
                if (obj5 instanceof TextEntity) {
                    arrayList10.add(obj5);
                }
            }
            TextEntity textEntity2 = (TextEntity) AbstractC7332o.m15722J(arrayList10);
            if (textEntity2 == null || (ocrData4 = textEntity2.f16755b) == null || (blockList3 = ocrData4.getBlockList()) == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(AbstractC7333p.m15774d(blockList3, 10));
                Iterator<T> it = blockList3.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Double(((OcrData.BlockInfo) it.next()).getRect().top));
                }
            }
            AbstractC6405j.m14275c(arrayList2);
            ClipMultimodalClassifier.m8113e(arrayList2, true);
            ArrayList arrayList11 = new ArrayList();
            for (Object obj6 : list) {
                if (obj6 instanceof TextEntity) {
                    arrayList11.add(obj6);
                }
            }
            TextEntity textEntity3 = (TextEntity) AbstractC7332o.m15722J(arrayList11);
            if (textEntity3 == null || (ocrData3 = textEntity3.f16755b) == null || (blockList2 = ocrData3.getBlockList()) == null) {
                arrayList3 = null;
            } else {
                arrayList3 = new ArrayList(AbstractC7333p.m15774d(blockList2, 10));
                Iterator<T> it2 = blockList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new Double(((OcrData.BlockInfo) it2.next()).toString().length()));
                }
            }
            AbstractC6405j.m14275c(arrayList3);
            List listM8113e = ClipMultimodalClassifier.m8113e(arrayList3, true);
            ArrayList arrayList12 = new ArrayList();
            for (Object obj7 : list) {
                if (obj7 instanceof TextEntity) {
                    arrayList12.add(obj7);
                }
            }
            TextEntity textEntity4 = (TextEntity) AbstractC7332o.m15722J(arrayList12);
            if (textEntity4 == null || (ocrData2 = textEntity4.f16755b) == null || (blockList = ocrData2.getBlockList()) == null) {
                arrayList4 = null;
            } else {
                arrayList4 = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
                for (OcrData.BlockInfo blockInfo2 : blockList) {
                    arrayList4.add(new Double(blockInfo2.getRect().height() * blockInfo2.getRect().width()));
                }
            }
            AbstractC6405j.m14275c(arrayList4);
            ArrayList<Pair> arrayListM15715C0 = AbstractC7332o.m15715C0(listM8113e, ClipMultimodalClassifier.m8113e(arrayList4, false));
            ArrayList arrayList13 = new ArrayList(AbstractC7333p.m15774d(arrayListM15715C0, 10));
            for (Pair pair : arrayListM15715C0) {
                arrayList13.add(new Double(((((Number) pair.f28132b).doubleValue() * 1.5d) + ((Number) pair.f28131a).doubleValue()) / 2.5d));
            }
            ArrayList arrayList14 = new ArrayList();
            for (Object obj8 : list) {
                if (obj8 instanceof TextEntity) {
                    arrayList14.add(obj8);
                }
            }
            TextEntity textEntity5 = (TextEntity) AbstractC7332o.m15722J(arrayList14);
            List<OcrData.BlockInfo> blockList5 = (textEntity5 == null || (ocrData = textEntity5.f16755b) == null) ? null : ocrData.getBlockList();
            AbstractC6405j.m14275c(blockList5);
            Rect rect2 = blockList5.get(arrayList13.indexOf(new Double(AbstractC7332o.m15732T(arrayList13)))).getRect();
            loggerBase.mo6511c("start SemanticVectorEngine", new Object[0]);
            ArrayList arrayList15 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            int i12 = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                SemanticText semanticText = (SemanticText) next;
                float fM8303a = 0.0f;
                int i14 = 0;
                for (Object obj9 : arrayList5) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    SemanticText semanticText2 = (SemanticText) obj9;
                    if (i12 != i14) {
                        SimilarityUtil similarityUtil = SimilarityUtil.f17650a;
                        float[] fArr = semanticText.f16729c;
                        float[] fArr2 = semanticText2.f16729c;
                        similarityUtil.getClass();
                        fM8303a += SimilarityUtil.m8303a(fArr, fArr2);
                    }
                    it3 = it3;
                    i14 = i15;
                }
                Iterator it4 = it3;
                Iterator it5 = arrayList6.iterator();
                float fM8303a2 = fM8303a;
                int i16 = 0;
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    SimilarityUtil similarityUtil2 = SimilarityUtil.f17650a;
                    Iterator it6 = it5;
                    float[] fArr3 = semanticText.f16729c;
                    float[] fArr4 = ((SemanticText) next2).f16729c;
                    similarityUtil2.getClass();
                    fM8303a2 += SimilarityUtil.m8303a(fArr3, fArr4);
                    i16 = i17;
                    it5 = it6;
                }
                arrayList15.add(new Float(fM8303a2));
                RectUtils rectUtils = RectUtils.f13146a;
                List list4 = semanticText.f16727a;
                rectUtils.getClass();
                loggerBase.m6514d("similarity in " + RectUtils.m6482b(list4) + " -> " + fM8303a2, new Object[0]);
                i12 = i13;
                it3 = it4;
            }
            List listM15754p0 = AbstractC7332o.m15754p0(AbstractC7332o.m15713B0(arrayList15), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$classify$1$invokeSuspend$lambda$0$0$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj10, Object obj11) {
                    return AbstractC11726g0.m21021b((Float) ((C7343z) obj11).f30925b, (Float) ((C7343z) obj10).f30925b);
                }
            });
            ArrayList arrayList16 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
            Iterator it7 = listM15754p0.iterator();
            while (it7.hasNext()) {
                arrayList16.add(new Integer(((C7343z) it7.next()).f30924a));
            }
            AbstractC6405j.m14275c(rect2);
            Rect rectM8110b = ClipMultimodalClassifier.m8110b(clipMultimodalClassifier, arrayList5, arrayList16, rect2, (int) (((double) arrayList5.size()) * 0.5d));
            SemanticClass semanticClassM8111c = ClipMultimodalClassifier.m8111c(clipMultimodalClassifier, context);
            Rect rect3 = screenAiContext.f16478a;
            if (rect3 == null) {
                rect3 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            }
            ClipImageEncoder clipImageEncoder = ClipMultimodalClassifier.f17175f;
            if (clipImageEncoder == null || (fArrM8090d = clipImageEncoder.m8090d(bitmap)) == null) {
                fArrM8090d = new float[0];
            }
            SemanticImage semanticImage = new SemanticImage(rect3, fArrM8090d);
            ArrayList arrayList17 = new ArrayList();
            for (Map.Entry entry : semanticClassM8111c.getClass_embeddings().m8006a().entrySet()) {
                String str3 = (String) entry.getKey();
                List list5 = (List) entry.getValue();
                SimilarityUtil similarityUtil3 = SimilarityUtil.f17650a;
                float[] fArr5 = semanticImage.f16726b;
                float[] fArrM15758t0 = AbstractC7332o.m15758t0(list5);
                similarityUtil3.getClass();
                arrayList17.add(new Pair(str3, new Float(SimilarityUtil.m8303a(fArr5, fArrM15758t0))));
            }
            ArrayList<Pair> arrayListM15766x0 = AbstractC7332o.m15766x0(AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(arrayList17, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ClipMultimodalClassifier$classify$1$invokeSuspend$lambda$0$0$$inlined$sortedByDescending$2
                @Override // java.util.Comparator
                public final int compare(Object obj10, Object obj11) {
                    return AbstractC11726g0.m21021b((Float) ((Pair) obj11).f28132b, (Float) ((Pair) obj10).f28132b);
                }
            }), 3));
            arrayList = new ArrayList();
            for (Pair pair2 : arrayListM15766x0) {
                String str4 = (String) pair2.f28131a;
                float fFloatValue = ((Number) pair2.f28132b).floatValue();
                loggerBase.mo6511c("Clip Rect: " + rectM8110b + " classification: " + str4 + ", similarity: " + fFloatValue, new Object[0]);
                Float f11 = (Float) ClipMultimodalClassifier.f17172c.get(str4);
                if (fFloatValue <= (f11 != null ? f11.floatValue() : 0.0f) || AbstractC6405j.m14274b(str4, "Others")) {
                    rect = rectM8110b;
                    multimodalEntity = null;
                } else {
                    Classification.INSTANCE.getClass();
                    Classification classificationM7876a = Classification.Companion.m7876a(str4);
                    if (classificationM7876a != null) {
                        rect = rectM8110b;
                        multimodalEntity = new MultimodalEntity(rect, fFloatValue, classificationM7876a, false, null, null, 440);
                    } else {
                        rect = rectM8110b;
                        multimodalEntity = null;
                    }
                }
                if (multimodalEntity != null) {
                    arrayList.add(multimodalEntity);
                }
                rectM8110b = rect;
            }
        } catch (Throwable th3) {
            th = th3;
            obj2 = null;
        }
        return arrayList;
    }
}
