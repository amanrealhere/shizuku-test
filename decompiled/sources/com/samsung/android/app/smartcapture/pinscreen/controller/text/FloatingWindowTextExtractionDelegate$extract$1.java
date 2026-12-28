package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.ocr.MOCRLang;
import cy.C3583d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {MOCRLang.UKRAINIAN, 68, 78, 97, 105, 128}, m18693m = "invokeSuspend", m18694v = 1)
final class FloatingWindowTextExtractionDelegate$extract$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public ScreenAiOption f13685H;

    /* JADX INFO: renamed from: L */
    public ScreenAiOption f13686L;

    /* JADX INFO: renamed from: M */
    public ScreenAiOption f13687M;

    /* JADX INFO: renamed from: Q */
    public TextExtractionHelper$executeTextExtractionAsyncTask$1 f13688Q;

    /* JADX INFO: renamed from: V1 */
    public int f13689V1;

    /* JADX INFO: renamed from: X */
    public Bitmap f13690X;

    /* JADX INFO: renamed from: Y */
    public long f13691Y;

    /* JADX INFO: renamed from: Z */
    public int f13692Z;

    /* JADX INFO: renamed from: e */
    public Ref$BooleanRef f13693e;

    /* JADX INFO: renamed from: f */
    public Ref$BooleanRef f13694f;

    /* JADX INFO: renamed from: h2 */
    public /* synthetic */ Object f13695h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ FloatingWindowTextExtractionDelegate f13696i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ ScreenAiOption f13697j2;

    /* JADX INFO: renamed from: k2 */
    public final /* synthetic */ ScreenAiOption f13698k2;

    /* JADX INFO: renamed from: l2 */
    public final /* synthetic */ ScreenAiOption f13699l2;

    /* JADX INFO: renamed from: m2 */
    public final /* synthetic */ TextExtractionHelper$executeTextExtractionAsyncTask$1 f13700m2;

    /* JADX INFO: renamed from: s */
    public FloatingWindowTextExtractionDelegate f13701s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$3 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$3", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23693 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref$BooleanRef f13714e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ TextExtractionHelper$executeTextExtractionAsyncTask$1 f13715f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23693(Ref$BooleanRef ref$BooleanRef, TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1, Continuation continuation) {
            super(2, continuation);
            this.f13714e = ref$BooleanRef;
            this.f13715f = textExtractionHelper$executeTextExtractionAsyncTask$1;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23693(this.f13714e, this.f13715f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C23693 c23693 = (C23693) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c23693.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f13714e.f28135a = true;
            this.f13715f.m6985a();
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingWindowTextExtractionDelegate$extract$1(FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate, ScreenAiOption screenAiOption, ScreenAiOption screenAiOption2, ScreenAiOption screenAiOption3, TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1, Continuation continuation) {
        super(2, continuation);
        this.f13696i2 = floatingWindowTextExtractionDelegate;
        this.f13697j2 = screenAiOption;
        this.f13698k2 = screenAiOption2;
        this.f13699l2 = screenAiOption3;
        this.f13700m2 = textExtractionHelper$executeTextExtractionAsyncTask$1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        FloatingWindowTextExtractionDelegate$extract$1 floatingWindowTextExtractionDelegate$extract$1 = new FloatingWindowTextExtractionDelegate$extract$1(this.f13696i2, this.f13697j2, this.f13698k2, this.f13699l2, this.f13700m2, continuation);
        floatingWindowTextExtractionDelegate$extract$1.f13695h2 = obj;
        return floatingWindowTextExtractionDelegate$extract$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingWindowTextExtractionDelegate$extract$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b7 A[Catch: Exception -> 0x023a, CancellationException -> 0x034c, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x034c, blocks: (B:21:0x0081, B:13:0x0059, B:81:0x0218, B:24:0x009b, B:41:0x0122, B:42:0x012a, B:45:0x0140, B:47:0x0148, B:49:0x014e, B:51:0x0156, B:52:0x0165, B:54:0x016b, B:59:0x0188, B:61:0x0190, B:63:0x01a4, B:64:0x01ac, B:66:0x01bc, B:73:0x01c9, B:75:0x01dc, B:77:0x01f0, B:94:0x0251, B:99:0x0283, B:102:0x02b7, B:29:0x00c7, B:31:0x00d1, B:33:0x00e5, B:35:0x00f0, B:37:0x00f5, B:112:0x02ff, B:116:0x0307), top: B:136:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x031f  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        ?? r5;
        ?? r11;
        Unit unit2;
        Ref$BooleanRef ref$BooleanRef;
        ?? r12;
        long jCurrentTimeMillis;
        Bitmap bitmap;
        ScreenAiOption screenAiOption;
        ScreenAiOption screenAiOption2;
        String str;
        Ref$BooleanRef ref$BooleanRef2;
        TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1;
        ?? r13;
        int i11;
        Ref$BooleanRef ref$BooleanRef3;
        ScreenAiOption screenAiOption3;
        Unit unit3;
        ?? r14;
        C3583d c3583d;
        FloatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1 floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1;
        OnScreenEntity onScreenEntity;
        OcrData ocrData;
        boolean z9;
        Ref$BooleanRef ref$BooleanRef4;
        Ref$BooleanRef ref$BooleanRef5;
        long j11;
        Unit unit4;
        ?? r15;
        CoroutineScope coroutineScope = (CoroutineScope) this.f13695h2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f13689V1;
        TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$2 = this.f13700m2;
        Unit unit5 = Unit.f28134a;
        try {
            try {
                switch (i12) {
                    case 0:
                        AbstractC11267qe.m20542b(obj);
                        ref$BooleanRef = new Ref$BooleanRef();
                        Ref$BooleanRef ref$BooleanRef6 = new Ref$BooleanRef();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate = this.f13696i2;
                        bitmap = floatingWindowTextExtractionDelegate.f13684f;
                        try {
                            if (bitmap == null) {
                                Log.m6504d("FloatingWindowTextExtractionDelegate", "bitmap is null");
                                return unit5;
                            }
                            ScreenAiOption screenAiOption4 = this.f13697j2;
                            screenAiOption = this.f13698k2;
                            screenAiOption2 = this.f13699l2;
                            if (!ScreenAnalysis.m7824a((ScreenAnalysis) floatingWindowTextExtractionDelegate.f13683e.getValue(), bitmap, screenAiOption4)) {
                                Log.m6504d("FloatingWindowTextExtractionDelegate", "Texts were not detected on the image");
                                return unit5;
                            }
                            Log.m6504d("FloatingWindowTextExtractionDelegate", "Texts were detected on the image");
                            C6237f c6237f = AbstractC0899k0.f3948a;
                            C3583d c3583d2 = AbstractC5528m.f25392a;
                            Unit unit6 = unit5;
                            try {
                                str = "FloatingWindowTextExtractionDelegate";
                                try {
                                    FloatingWindowTextExtractionDelegate$extract$1$1$1 floatingWindowTextExtractionDelegate$extract$1$1$1 = new FloatingWindowTextExtractionDelegate$extract$1$1$1(ref$BooleanRef, textExtractionHelper$executeTextExtractionAsyncTask$2, null);
                                    this.f13695h2 = coroutineScope;
                                    this.f13693e = ref$BooleanRef;
                                    this.f13694f = ref$BooleanRef6;
                                    this.f13701s = floatingWindowTextExtractionDelegate;
                                    this.f13685H = screenAiOption4;
                                    this.f13686L = screenAiOption;
                                    this.f13687M = screenAiOption2;
                                    this.f13688Q = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                    this.f13690X = bitmap;
                                    this.f13691Y = jCurrentTimeMillis;
                                    this.f13692Z = 0;
                                    this.f13689V1 = 1;
                                    if (AbstractC0878d0.m2355M(c3583d2, floatingWindowTextExtractionDelegate$extract$1$1$1, this) != enumC9174a) {
                                        ref$BooleanRef2 = ref$BooleanRef6;
                                        textExtractionHelper$executeTextExtractionAsyncTask$1 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                        r13 = floatingWindowTextExtractionDelegate;
                                        i11 = 0;
                                        ref$BooleanRef3 = ref$BooleanRef;
                                        screenAiOption3 = screenAiOption4;
                                        unit3 = unit6;
                                        try {
                                            try {
                                                LinkedHashMap linkedHashMapM7826c = ((ScreenAnalysisImpl) ((ScreenAnalysis) r13.f13683e.getValue())).m7826c(bitmap, AbstractC7329l.m15683Q(new ScreenAiOption[]{screenAiOption3, screenAiOption}), new ScreenAiContext(0));
                                                r14 = (List) linkedHashMapM7826c.get(screenAiOption3);
                                                try {
                                                    if (r14 != 0 || (onScreenEntity = (OnScreenEntity) AbstractC7332o.m15722J(r14)) == null || (ocrData = ((TextEntity) onScreenEntity).f16755b) == null) {
                                                        textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                                        String str2 = str;
                                                        Ref$BooleanRef ref$BooleanRef7 = ref$BooleanRef2;
                                                        Log.m6504d(str2, "OcrResultWithEntity failed");
                                                        c3583d = AbstractC5528m.f25392a;
                                                        floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1 = new FloatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1(ref$BooleanRef7, textExtractionHelper$executeTextExtractionAsyncTask$1, null);
                                                        this.f13695h2 = null;
                                                        this.f13693e = ref$BooleanRef3;
                                                        this.f13694f = ref$BooleanRef7;
                                                        this.f13701s = null;
                                                        this.f13685H = null;
                                                        this.f13686L = null;
                                                        this.f13687M = null;
                                                        this.f13688Q = null;
                                                        this.f13690X = null;
                                                        this.f13691Y = jCurrentTimeMillis;
                                                        this.f13692Z = i11;
                                                        this.f13689V1 = 2;
                                                        r14 = ref$BooleanRef7;
                                                        r13 = str2;
                                                        if (AbstractC0878d0.m2355M(c3583d, floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1, this) != enumC9174a) {
                                                            return unit3;
                                                        }
                                                    } else {
                                                        List<OnScreenEntity> list = (List) linkedHashMapM7826c.get(screenAiOption);
                                                        if (list != null) {
                                                            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                                                            for (OnScreenEntity onScreenEntity2 : list) {
                                                                try {
                                                                    AbstractC6405j.m14276d(onScreenEntity2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.NamedTextEntity");
                                                                    arrayList.add(((NamedTextEntity) onScreenEntity2).f16697c);
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                                                    ref$BooleanRef = ref$BooleanRef3;
                                                                    r11 = str;
                                                                    r12 = ref$BooleanRef2;
                                                                    unit2 = unit3;
                                                                    AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                    if (ref$BooleanRef.f28135a) {
                                                                        return unit2;
                                                                    }
                                                                    return unit2;
                                                                }
                                                            }
                                                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                                            try {
                                                                TextData textData = new TextData(ocrData, new EntityData(arrayList, null, 2, null));
                                                                if (textData.getOcrData().getBlockList().isEmpty()) {
                                                                    String str3 = str;
                                                                    Ref$BooleanRef ref$BooleanRef8 = ref$BooleanRef2;
                                                                    TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$3 = textExtractionHelper$executeTextExtractionAsyncTask$1;
                                                                    Log.m6504d(str3, "OcrData block list size is 0");
                                                                    C3583d c3583d3 = AbstractC5528m.f25392a;
                                                                    FloatingWindowTextExtractionDelegate$extract$1$1$3 floatingWindowTextExtractionDelegate$extract$1$1$3 = new FloatingWindowTextExtractionDelegate$extract$1$1$3(ref$BooleanRef8, textExtractionHelper$executeTextExtractionAsyncTask$3, null);
                                                                    this.f13695h2 = null;
                                                                    this.f13693e = ref$BooleanRef3;
                                                                    this.f13694f = ref$BooleanRef8;
                                                                    this.f13701s = null;
                                                                    this.f13685H = null;
                                                                    this.f13686L = null;
                                                                    this.f13687M = null;
                                                                    this.f13688Q = null;
                                                                    this.f13690X = null;
                                                                    this.f13691Y = jCurrentTimeMillis;
                                                                    this.f13692Z = i11;
                                                                    this.f13689V1 = 5;
                                                                    if (AbstractC0878d0.m2355M(c3583d3, floatingWindowTextExtractionDelegate$extract$1$1$3, this) != enumC9174a) {
                                                                        return unit3;
                                                                    }
                                                                    r14 = ref$BooleanRef8;
                                                                    r13 = str3;
                                                                } else {
                                                                    try {
                                                                        List list2 = (List) ((ScreenAnalysisImpl) ((ScreenAnalysis) r13.f13683e.getValue())).m7826c(bitmap, AbstractC7325h0.m15659g(screenAiOption2), new ScreenAiContext(0)).get(screenAiOption2);
                                                                        if (list2 != null) {
                                                                            try {
                                                                                z9 = list2.isEmpty() ^ true;
                                                                            } catch (Exception e11) {
                                                                                e = e11;
                                                                                ref$BooleanRef = ref$BooleanRef3;
                                                                                r11 = str;
                                                                                r12 = ref$BooleanRef2;
                                                                                unit2 = unit3;
                                                                                AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                                if (ref$BooleanRef.f28135a) {
                                                                                    return unit2;
                                                                                }
                                                                                return unit2;
                                                                            }
                                                                        }
                                                                        r13 = str;
                                                                        try {
                                                                            Log.m6504d(r13, "QR exist: " + z9);
                                                                            C3583d c3583d4 = AbstractC5528m.f25392a;
                                                                            FloatingWindowTextExtractionDelegate$extract$1$1$2 floatingWindowTextExtractionDelegate$extract$1$1$2 = new FloatingWindowTextExtractionDelegate$extract$1$1$2(ref$BooleanRef2, textExtractionHelper$executeTextExtractionAsyncTask$1, textData, z9, null);
                                                                            Ref$BooleanRef ref$BooleanRef9 = ref$BooleanRef2;
                                                                            this.f13695h2 = coroutineScope;
                                                                            this.f13693e = ref$BooleanRef3;
                                                                            this.f13694f = ref$BooleanRef9;
                                                                            this.f13701s = null;
                                                                            this.f13685H = null;
                                                                            this.f13686L = null;
                                                                            this.f13687M = null;
                                                                            this.f13688Q = null;
                                                                            this.f13690X = null;
                                                                            this.f13691Y = jCurrentTimeMillis;
                                                                            this.f13692Z = i11;
                                                                            this.f13689V1 = 4;
                                                                            r14 = ref$BooleanRef9;
                                                                            r13 = r13;
                                                                            if (AbstractC0878d0.m2355M(c3583d4, floatingWindowTextExtractionDelegate$extract$1$1$2, this) != enumC9174a) {
                                                                                ref$BooleanRef4 = ref$BooleanRef9;
                                                                                ref$BooleanRef5 = ref$BooleanRef3;
                                                                                j11 = jCurrentTimeMillis;
                                                                                r15 = r13;
                                                                                unit4 = unit3;
                                                                                try {
                                                                                    Log.m6504d(r15, "[ScreenShot][Latency] FullExtraction: " + (System.currentTimeMillis() - j11) + " ms");
                                                                                    return unit4;
                                                                                } catch (Exception e12) {
                                                                                    e = e12;
                                                                                    ref$BooleanRef = ref$BooleanRef5;
                                                                                    r12 = ref$BooleanRef4;
                                                                                    r11 = r15;
                                                                                    unit2 = unit4;
                                                                                    AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                                    if (ref$BooleanRef.f28135a) {
                                                                                        return unit2;
                                                                                    }
                                                                                    return unit2;
                                                                                }
                                                                            }
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            r14 = ref$BooleanRef2;
                                                                            r12 = r14;
                                                                            ref$BooleanRef = ref$BooleanRef3;
                                                                            r11 = r13;
                                                                            unit2 = unit3;
                                                                            AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                            if (ref$BooleanRef.f28135a) {
                                                                                return unit2;
                                                                            }
                                                                            return unit2;
                                                                        }
                                                                    } catch (Exception e14) {
                                                                        e = e14;
                                                                        r13 = str;
                                                                        r14 = ref$BooleanRef2;
                                                                        r12 = r14;
                                                                        ref$BooleanRef = ref$BooleanRef3;
                                                                        r11 = r13;
                                                                        unit2 = unit3;
                                                                        AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                        if (ref$BooleanRef.f28135a) {
                                                                            return unit2;
                                                                        }
                                                                        return unit2;
                                                                    }
                                                                }
                                                            } catch (Exception e15) {
                                                                e = e15;
                                                                r13 = str;
                                                                r14 = ref$BooleanRef2;
                                                                r12 = r14;
                                                                ref$BooleanRef = ref$BooleanRef3;
                                                                r11 = r13;
                                                                unit2 = unit3;
                                                                AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                                if (ref$BooleanRef.f28135a) {
                                                                    return unit2;
                                                                }
                                                                return unit2;
                                                            }
                                                        } else {
                                                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                                            String str4 = str;
                                                            Ref$BooleanRef ref$BooleanRef10 = ref$BooleanRef2;
                                                            Log.m6504d(str4, "OcrResultWithEntity failed");
                                                            C3583d c3583d5 = AbstractC5528m.f25392a;
                                                            C2368x2c504c48 c2368x2c504c48 = new C2368x2c504c48(ref$BooleanRef10, textExtractionHelper$executeTextExtractionAsyncTask$1, null);
                                                            this.f13695h2 = null;
                                                            this.f13693e = ref$BooleanRef3;
                                                            this.f13694f = ref$BooleanRef10;
                                                            this.f13701s = null;
                                                            this.f13685H = null;
                                                            this.f13686L = null;
                                                            this.f13687M = null;
                                                            this.f13688Q = null;
                                                            this.f13690X = null;
                                                            this.f13691Y = jCurrentTimeMillis;
                                                            this.f13692Z = i11;
                                                            this.f13689V1 = 3;
                                                            if (AbstractC0878d0.m2355M(c3583d5, c2368x2c504c48, this) != enumC9174a) {
                                                                return unit3;
                                                            }
                                                            r14 = ref$BooleanRef10;
                                                            r13 = str4;
                                                        }
                                                    }
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    r12 = r14;
                                                    ref$BooleanRef = ref$BooleanRef3;
                                                    r11 = r13;
                                                    unit2 = unit3;
                                                    AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                                    if (ref$BooleanRef.f28135a) {
                                                        return unit2;
                                                    }
                                                    return unit2;
                                                }
                                            } catch (Exception e17) {
                                                e = e17;
                                                textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                            }
                                        } catch (Exception e18) {
                                            e = e18;
                                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                        }
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                    r11 = str;
                                    r12 = ref$BooleanRef6;
                                    unit2 = unit6;
                                    AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                    if (ref$BooleanRef.f28135a) {
                                        return unit2;
                                    }
                                    return unit2;
                                }
                            } catch (Exception e21) {
                                e = e21;
                                r5 = ref$BooleanRef6;
                                unit = unit6;
                                r11 = "FloatingWindowTextExtractionDelegate";
                                r12 = r5;
                                unit2 = unit;
                                AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                                if (ref$BooleanRef.f28135a) {
                                    return unit2;
                                }
                                return unit2;
                            }
                        } catch (Exception e22) {
                            e = e22;
                            r12 = ref$BooleanRef6;
                            r11 = unit5;
                        }
                        break;
                    case 1:
                        int i13 = this.f13692Z;
                        long j12 = this.f13691Y;
                        bitmap = this.f13690X;
                        TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$4 = this.f13688Q;
                        screenAiOption2 = this.f13687M;
                        screenAiOption = this.f13686L;
                        screenAiOption3 = this.f13685H;
                        FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate2 = this.f13701s;
                        Ref$BooleanRef ref$BooleanRef11 = this.f13694f;
                        Ref$BooleanRef ref$BooleanRef12 = this.f13693e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            ref$BooleanRef3 = ref$BooleanRef12;
                            i11 = i13;
                            unit3 = unit5;
                            r13 = floatingWindowTextExtractionDelegate2;
                            str = "FloatingWindowTextExtractionDelegate";
                            ref$BooleanRef2 = ref$BooleanRef11;
                            jCurrentTimeMillis = j12;
                            textExtractionHelper$executeTextExtractionAsyncTask$1 = textExtractionHelper$executeTextExtractionAsyncTask$4;
                            LinkedHashMap linkedHashMapM7826c2 = ((ScreenAnalysisImpl) ((ScreenAnalysis) r13.f13683e.getValue())).m7826c(bitmap, AbstractC7329l.m15683Q(new ScreenAiOption[]{screenAiOption3, screenAiOption}), new ScreenAiContext(0));
                            r14 = (List) linkedHashMapM7826c2.get(screenAiOption3);
                            if (r14 != 0) {
                                textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                String str5 = str;
                                Ref$BooleanRef ref$BooleanRef13 = ref$BooleanRef2;
                                Log.m6504d(str5, "OcrResultWithEntity failed");
                                c3583d = AbstractC5528m.f25392a;
                                floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1 = new FloatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1(ref$BooleanRef13, textExtractionHelper$executeTextExtractionAsyncTask$1, null);
                                this.f13695h2 = null;
                                this.f13693e = ref$BooleanRef3;
                                this.f13694f = ref$BooleanRef13;
                                this.f13701s = null;
                                this.f13685H = null;
                                this.f13686L = null;
                                this.f13687M = null;
                                this.f13688Q = null;
                                this.f13690X = null;
                                this.f13691Y = jCurrentTimeMillis;
                                this.f13692Z = i11;
                                this.f13689V1 = 2;
                                r14 = ref$BooleanRef13;
                                r13 = str5;
                                if (AbstractC0878d0.m2355M(c3583d, floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1, this) != enumC9174a) {
                                    return unit3;
                                }
                            } else {
                                textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                                String str6 = str;
                                Ref$BooleanRef ref$BooleanRef14 = ref$BooleanRef2;
                                Log.m6504d(str6, "OcrResultWithEntity failed");
                                c3583d = AbstractC5528m.f25392a;
                                floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1 = new FloatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1(ref$BooleanRef14, textExtractionHelper$executeTextExtractionAsyncTask$1, null);
                                this.f13695h2 = null;
                                this.f13693e = ref$BooleanRef3;
                                this.f13694f = ref$BooleanRef14;
                                this.f13701s = null;
                                this.f13685H = null;
                                this.f13686L = null;
                                this.f13687M = null;
                                this.f13688Q = null;
                                this.f13690X = null;
                                this.f13691Y = jCurrentTimeMillis;
                                this.f13692Z = i11;
                                this.f13689V1 = 2;
                                r14 = ref$BooleanRef14;
                                r13 = str6;
                                if (AbstractC0878d0.m2355M(c3583d, floatingWindowTextExtractionDelegate$extract$1$1$ocrData$2$1, this) != enumC9174a) {
                                    return unit3;
                                }
                            }
                        } catch (Exception e23) {
                            e = e23;
                            ref$BooleanRef = ref$BooleanRef12;
                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                            unit2 = unit5;
                            r11 = "FloatingWindowTextExtractionDelegate";
                            r12 = ref$BooleanRef11;
                            AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                            if (ref$BooleanRef.f28135a || r12.f28135a) {
                                return unit2;
                            }
                            C6237f c6237f2 = AbstractC0899k0.f3948a;
                            C3583d c3583d6 = AbstractC5528m.f25392a;
                            C23693 c23693 = new C23693(r12, textExtractionHelper$executeTextExtractionAsyncTask$2, null);
                            this.f13695h2 = null;
                            this.f13693e = null;
                            this.f13694f = null;
                            this.f13701s = null;
                            this.f13685H = null;
                            this.f13686L = null;
                            this.f13687M = null;
                            this.f13688Q = null;
                            this.f13690X = null;
                            this.f13689V1 = 6;
                            return AbstractC0878d0.m2355M(c3583d6, c23693, this) == enumC9174a ? enumC9174a : unit2;
                        }
                        break;
                    case 2:
                        Ref$BooleanRef ref$BooleanRef15 = this.f13694f;
                        Ref$BooleanRef ref$BooleanRef16 = this.f13693e;
                        AbstractC11267qe.m20542b(obj);
                        return unit5;
                    case 3:
                        Ref$BooleanRef ref$BooleanRef17 = this.f13694f;
                        Ref$BooleanRef ref$BooleanRef18 = this.f13693e;
                        AbstractC11267qe.m20542b(obj);
                        return unit5;
                    case 4:
                        j11 = this.f13691Y;
                        ref$BooleanRef4 = this.f13694f;
                        ref$BooleanRef5 = this.f13693e;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                            unit4 = unit5;
                            r15 = "FloatingWindowTextExtractionDelegate";
                            ref$BooleanRef4 = ref$BooleanRef4;
                            Log.m6504d(r15, "[ScreenShot][Latency] FullExtraction: " + (System.currentTimeMillis() - j11) + " ms");
                            return unit4;
                        } catch (Exception e24) {
                            e = e24;
                            textExtractionHelper$executeTextExtractionAsyncTask$2 = textExtractionHelper$executeTextExtractionAsyncTask$2;
                            unit4 = unit5;
                            r15 = "FloatingWindowTextExtractionDelegate";
                            ref$BooleanRef = ref$BooleanRef5;
                            r12 = ref$BooleanRef4;
                            r11 = r15;
                            unit2 = unit4;
                            AbstractC0073a.m148D("ScreenAnalysis failed: ", e.getMessage(), r11);
                            if (ref$BooleanRef.f28135a) {
                                return unit2;
                            }
                            return unit2;
                        }
                    case 5:
                        Ref$BooleanRef ref$BooleanRef19 = this.f13694f;
                        Ref$BooleanRef ref$BooleanRef110 = this.f13693e;
                        AbstractC11267qe.m20542b(obj);
                        return unit5;
                    case 6:
                        AbstractC11267qe.m20542b(obj);
                        return unit5;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e25) {
                e = e25;
                unit = unit5;
                r5 = i12;
            }
        } catch (CancellationException e26) {
            throw e26;
        }
    }
}
