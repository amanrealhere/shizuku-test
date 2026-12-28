package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p086d7.C3952j;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1", m18691f = "DeepskyTextExtractor.kt", m18692l = {111}, m18693m = "invokeSuspend", m18694v = 1)
final class DeepskyTextExtractor$analyze$2$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Context f17577H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ OcrData f17578L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ArrayList f17579M;

    /* JADX INFO: renamed from: e */
    public int f17580e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ArrayList f17581f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ DeepskyTextExtractor f17582s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1$1 */
    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "ocrBlock", "Ley/j;", "", "Lcom/samsung/android/app/smartcapture/solution/model/NamedTextEntity;", "<anonymous>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;)Ley/j;"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1$1", m18691f = "DeepskyTextExtractor.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C27271 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ OcrData f17583H;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f17584e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ DeepskyTextExtractor f17585f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Context f17586s;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Ley/k;", "", "Lcom/samsung/android/app/smartcapture/solution/model/NamedTextEntity;", "", "<anonymous>", "(Ley/k;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1$1$1", m18691f = "DeepskyTextExtractor.kt", m18692l = {OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC}, m18693m = "invokeSuspend", m18694v = 1)
        final class AnonymousClass1 extends AbstractC9534h implements Function2 {

            /* JADX INFO: renamed from: H */
            public final /* synthetic */ Context f17587H;

            /* JADX INFO: renamed from: L */
            public final /* synthetic */ OcrData f17588L;

            /* JADX INFO: renamed from: M */
            public final /* synthetic */ OcrData.BlockInfo f17589M;

            /* JADX INFO: renamed from: e */
            public int f17590e;

            /* JADX INFO: renamed from: f */
            public /* synthetic */ Object f17591f;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ DeepskyTextExtractor f17592s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DeepskyTextExtractor deepskyTextExtractor, Context context, OcrData ocrData, OcrData.BlockInfo blockInfo, Continuation continuation) {
                super(2, continuation);
                this.f17592s = deepskyTextExtractor;
                this.f17587H = context;
                this.f17588L = ocrData;
                this.f17589M = blockInfo;
            }

            @Override // su.AbstractC9527a
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f17592s, this.f17587H, this.f17588L, this.f17589M, continuation);
                anonymousClass1.f17591f = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [ey.k] */
            /* JADX WARN: Type inference failed for: r5v10 */
            /* JADX WARN: Type inference failed for: r5v3, types: [mu.v] */
            /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v6 */
            /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                int i11;
                ?? arrayList;
                TextData textDataExtractEntityData;
                EntityData entityData;
                int i12;
                NamedTextEntity namedTextEntity;
                int i13;
                int i14;
                PointF end;
                Object next;
                Object next2;
                ?? r1 = (InterfaceC4390k) this.f17591f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f17590e;
                int i16 = 1;
                if (i15 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    LoggerBase loggerBase = this.f17592s.f17576a;
                    int i17 = 0;
                    loggerBase.mo6511c("extractEntityData", new Object[0]);
                    Recognizer recognizerM8257a = DeepskyTextExtractor.Companion.m8257a(DeepskyTextExtractor.f17572b, this.f17587H);
                    if (recognizerM8257a == null || (textDataExtractEntityData = recognizerM8257a.extractEntityData(new OcrData(null, AbstractC7333p.m15779i(this.f17589M), null, null, 13, null))) == null || (entityData = textDataExtractEntityData.getEntityData()) == null) {
                        i11 = 1;
                        arrayList = C7339v.f30921a;
                    } else {
                        Iterator it = entityData.getEntityList().iterator();
                        while (it.hasNext()) {
                            for (EntityData.UnderlineInfo underline : ((EntityData.EntityInfo) it.next()).getUnderlineList()) {
                                AbstractC6405j.m14278f(underline, "underline");
                                OcrData ocrData = this.f17588L;
                                AbstractC6405j.m14278f(ocrData, "ocrData");
                                PointF start = underline.getStart();
                                if (start == null || (end = underline.getEnd()) == null || start.y == end.y) {
                                    i13 = i16;
                                    i14 = i17;
                                } else {
                                    i13 = i16;
                                    i14 = i17;
                                    Rect rect = new Rect((int) Math.min(start.x, end.x), (int) Math.min(start.y, end.y), (int) Math.max(start.x, end.x), (int) Math.max(start.y, end.y));
                                    List<OcrData.BlockInfo> blockList = ocrData.getBlockList();
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = blockList.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC7337t.m15788r(arrayList2, AbstractC7332o.m15762v0(((OcrData.BlockInfo) it2.next()).getLineList()));
                                    }
                                    Iterator it3 = arrayList2.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it3.next();
                                    } while (!((OcrData.LineInfo) next).getRect().contains(rect));
                                    OcrData.LineInfo lineInfo = (OcrData.LineInfo) next;
                                    if (lineInfo == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj2 : arrayList2) {
                                            OcrData.LineInfo lineInfo2 = (OcrData.LineInfo) obj2;
                                            if (lineInfo2.getRect().left < rect.right && rect.left < lineInfo2.getRect().right) {
                                                arrayList3.add(obj2);
                                            }
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj3 : arrayList3) {
                                            OcrData.LineInfo lineInfo3 = (OcrData.LineInfo) obj3;
                                            if (Math.abs(lineInfo3.getRect().bottom - rect.bottom) <= lineInfo3.getRect().height()) {
                                                arrayList4.add(obj3);
                                            }
                                        }
                                        Iterator it4 = arrayList4.iterator();
                                        if (it4.hasNext()) {
                                            next2 = it4.next();
                                            if (it4.hasNext()) {
                                                int iAbs = Math.abs(((OcrData.LineInfo) next2).getRect().bottom - rect.bottom);
                                                do {
                                                    Object next3 = it4.next();
                                                    int iAbs2 = Math.abs(((OcrData.LineInfo) next3).getRect().bottom - rect.bottom);
                                                    if (iAbs > iAbs2) {
                                                        next2 = next3;
                                                        iAbs = iAbs2;
                                                    }
                                                } while (it4.hasNext());
                                            }
                                        } else {
                                            next2 = null;
                                        }
                                        lineInfo = (OcrData.LineInfo) next2;
                                    }
                                    if (lineInfo != null && !lineInfo.getIsCurved() && lineInfo.getPoly().length >= 4 && Math.max(Math.abs(lineInfo.getPoly()[i14].y - lineInfo.getPoly()[i13].y), Math.abs(lineInfo.getPoly()[3].y - lineInfo.getPoly()[2].y)) <= lineInfo.getRect().height() * 0.25f) {
                                        float fMin = Math.min(Math.max(start.y, end.y), lineInfo.getRect().bottom);
                                        start.y = fMin;
                                        end.y = fMin;
                                    }
                                }
                                i16 = i13;
                                i17 = i14;
                            }
                        }
                        i11 = i16;
                        int i18 = i17;
                        List<EntityData.EntityInfo> entityList = entityData.getEntityList();
                        arrayList = new ArrayList();
                        for (EntityData.EntityInfo entityInfo : entityList) {
                            if (entityInfo.getRectList().isEmpty()) {
                                i12 = i18;
                                loggerBase.mo6511c(AbstractC2834b.m8493j("entityType: ", entityInfo.getType(), " - skip, empty rect"), new Object[i12]);
                                namedTextEntity = null;
                            } else {
                                i12 = i18;
                                loggerBase.mo6511c(AbstractC2834b.m8492i("entityType: ", entityInfo.getType()), new Object[i12]);
                                Iterator it5 = entityInfo.getRectList().iterator();
                                if (!it5.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i19 = ((Rect) it5.next()).left;
                                while (it5.hasNext()) {
                                    int i21 = ((Rect) it5.next()).left;
                                    if (i19 > i21) {
                                        i19 = i21;
                                    }
                                }
                                Iterator it6 = entityInfo.getRectList().iterator();
                                if (!it6.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i22 = ((Rect) it6.next()).top;
                                while (it6.hasNext()) {
                                    int i23 = ((Rect) it6.next()).top;
                                    if (i22 > i23) {
                                        i22 = i23;
                                    }
                                }
                                Iterator it7 = entityInfo.getRectList().iterator();
                                if (!it7.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i24 = ((Rect) it7.next()).right;
                                while (it7.hasNext()) {
                                    int i25 = ((Rect) it7.next()).right;
                                    if (i24 < i25) {
                                        i24 = i25;
                                    }
                                }
                                Iterator it8 = entityInfo.getRectList().iterator();
                                if (!it8.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i26 = ((Rect) it8.next()).bottom;
                                while (it8.hasNext()) {
                                    int i27 = ((Rect) it8.next()).bottom;
                                    if (i26 < i27) {
                                        i26 = i27;
                                    }
                                }
                                namedTextEntity = new NamedTextEntity(new Rect(i19, i22, i24, i26), entityInfo.getScore(), entityInfo);
                            }
                            if (namedTextEntity != null) {
                                arrayList.add(namedTextEntity);
                            }
                            i18 = i12;
                        }
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    ?? r5 = arrayList;
                    if (zIsEmpty) {
                        r5 = 0;
                    }
                    if (r5 != 0) {
                        this.f17591f = null;
                        this.f17590e = i11;
                        if (r1.mo2071h(r5, this) == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27271(DeepskyTextExtractor deepskyTextExtractor, Context context, OcrData ocrData, Continuation continuation) {
            super(2, continuation);
            this.f17585f = deepskyTextExtractor;
            this.f17586s = context;
            this.f17583H = ocrData;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C27271 c27271 = new C27271(this.f17585f, this.f17586s, this.f17583H, continuation);
            c27271.f17584e = obj;
            return c27271;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C27271) create((OcrData.BlockInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) this.f17584e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            return new C3952j(new AnonymousClass1(this.f17585f, this.f17586s, this.f17583H, blockInfo, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepskyTextExtractor$analyze$2$1(ArrayList arrayList, DeepskyTextExtractor deepskyTextExtractor, Context context, OcrData ocrData, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.f17581f = arrayList;
        this.f17582s = deepskyTextExtractor;
        this.f17577H = context;
        this.f17578L = ocrData;
        this.f17579M = arrayList2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeepskyTextExtractor$analyze$2$1(this.f17581f, this.f17582s, this.f17577H, this.f17578L, this.f17579M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepskyTextExtractor$analyze$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17580e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ArrayList arrayList = this.f17581f;
            InterfaceC4387j interfaceC4387jM11850q = AbstractC4374e1.m11850q(new C3952j(1, arrayList), arrayList.size(), new C27271(this.f17582s, this.f17577H, this.f17578L, null));
            final ArrayList arrayList2 = this.f17579M;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor$analyze$2$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) {
                    arrayList2.addAll((List) obj2);
                    return Unit.f28134a;
                }
            };
            this.f17580e = 1;
            if (interfaceC4387jM11850q.mo2086c(interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
