package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6413r;
import kotlinx.coroutines.CoroutineScope;
import p086d7.C3952j;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$analyzeAsStream$3$collectJob$1", m18691f = "ScreenAiViewModel.kt", m18692l = {341}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$analyzeAsStream$3$collectJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f10567H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ LinkedHashMap f10568L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiOption f10569M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C6413r f10570Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ Set f10571V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ LinkedHashSet f10572X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ LinkedHashMap f10573Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ LinkedHashMap f10574Z;

    /* JADX INFO: renamed from: e */
    public int f10575e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiViewModel f10576f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC4387j f10577s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$analyzeAsStream$3$collectJob$1$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    final class C22611<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ LinkedHashMap f10578H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ Set f10579L;

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ScreenAiViewModel f10580a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f10581b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f10582c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ScreenAiOption f10583d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C6413r f10584e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LinkedHashSet f10585f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ LinkedHashMap f10586s;

        public C22611(ScreenAiViewModel screenAiViewModel, int i11, LinkedHashMap linkedHashMap, ScreenAiOption screenAiOption, C6413r c6413r, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, Set set) {
            this.f10580a = screenAiViewModel;
            this.f10581b = i11;
            this.f10582c = linkedHashMap;
            this.f10583d = screenAiOption;
            this.f10584e = c6413r;
            this.f10585f = linkedHashSet;
            this.f10586s = linkedHashMap2;
            this.f10578H = linkedHashMap3;
            this.f10579L = set;
        }

        /* JADX WARN: Code duplicated, block: B:161:0x0580 A[Catch: all -> 0x0243, TryCatch #2 {all -> 0x0243, blocks: (B:196:0x0764, B:149:0x053f, B:151:0x0545, B:153:0x0557, B:155:0x056f, B:158:0x0576, B:159:0x057a, B:161:0x0580, B:162:0x05a4, B:164:0x05aa, B:165:0x05b6, B:171:0x05d8, B:175:0x065d, B:180:0x06a5, B:182:0x06e6, B:146:0x0529, B:148:0x052f, B:45:0x0218, B:46:0x0227, B:48:0x022d, B:50:0x023d, B:54:0x0247, B:131:0x0478, B:145:0x0501, B:185:0x06ff, B:187:0x0705, B:192:0x071f, B:201:0x0790), top: B:210:0x0218 }] */
        /* JADX WARN: Code duplicated, block: B:164:0x05aa A[Catch: all -> 0x0243, LOOP:2: B:162:0x05a4->B:164:0x05aa, LOOP_END, TryCatch #2 {all -> 0x0243, blocks: (B:196:0x0764, B:149:0x053f, B:151:0x0545, B:153:0x0557, B:155:0x056f, B:158:0x0576, B:159:0x057a, B:161:0x0580, B:162:0x05a4, B:164:0x05aa, B:165:0x05b6, B:171:0x05d8, B:175:0x065d, B:180:0x06a5, B:182:0x06e6, B:146:0x0529, B:148:0x052f, B:45:0x0218, B:46:0x0227, B:48:0x022d, B:50:0x023d, B:54:0x0247, B:131:0x0478, B:145:0x0501, B:185:0x06ff, B:187:0x0705, B:192:0x071f, B:201:0x0790), top: B:210:0x0218 }] */
        /* JADX WARN: Code duplicated, block: B:168:0x05be A[LOOP:1: B:159:0x057a->B:168:0x05be, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:230:0x05c9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:231:0x05bc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0019  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.Pair] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v41 */
        /* JADX WARN: Type inference failed for: r1v49 */
        /* JADX WARN: Type inference failed for: r1v64 */
        /* JADX WARN: Type inference failed for: r1v67 */
        /* JADX WARN: Type inference failed for: r1v71 */
        /* JADX WARN: Type inference failed for: r1v75 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r21v1 */
        /* JADX WARN: Type inference failed for: r21v2 */
        /* JADX WARN: Type inference failed for: r21v5 */
        /* JADX WARN: Type inference failed for: r2v31 */
        /* JADX WARN: Type inference failed for: r2v32 */
        /* JADX WARN: Type inference failed for: r2v33 */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* JADX WARN: Type inference failed for: r2v36, types: [int] */
        /* JADX WARN: Type inference failed for: r2v38 */
        /* JADX WARN: Type inference failed for: r2v39 */
        /* JADX WARN: Type inference failed for: r2v40 */
        /* JADX WARN: Type inference failed for: r2v42 */
        /* JADX WARN: Type inference failed for: r2v43 */
        /* JADX WARN: Type inference failed for: r2v44 */
        /* JADX WARN: Type inference failed for: r2v46 */
        /* JADX WARN: Type inference failed for: r2v47 */
        /* JADX WARN: Type inference failed for: r2v48 */
        /* JADX WARN: Type inference failed for: r2v55 */
        /* JADX WARN: Type inference failed for: r2v56 */
        /* JADX WARN: Type inference failed for: r2v57 */
        /* JADX WARN: Type inference failed for: r2v58 */
        /* JADX WARN: Type inference failed for: r2v59 */
        /* JADX WARN: Type inference failed for: r2v60 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0695 -> B:179:0x0698). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:161:0x0580
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object mo2071h(kotlin.Pair r29, kotlin.coroutines.Continuation r30) {
            /*
                Method dump skipped, instruction units count: 2006
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$analyzeAsStream$3$collectJob$1.C22611.mo2071h(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$analyzeAsStream$3$collectJob$1(ScreenAiViewModel screenAiViewModel, InterfaceC4387j interfaceC4387j, int i11, LinkedHashMap linkedHashMap, ScreenAiOption screenAiOption, C6413r c6413r, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, Set set, Continuation continuation) {
        super(2, continuation);
        this.f10576f = screenAiViewModel;
        this.f10577s = interfaceC4387j;
        this.f10567H = i11;
        this.f10568L = linkedHashMap;
        this.f10569M = screenAiOption;
        this.f10570Q = c6413r;
        this.f10572X = linkedHashSet;
        this.f10573Y = linkedHashMap2;
        this.f10574Z = linkedHashMap3;
        this.f10571V1 = set;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$analyzeAsStream$3$collectJob$1(this.f10576f, this.f10577s, this.f10567H, this.f10568L, this.f10569M, this.f10570Q, this.f10572X, this.f10573Y, this.f10574Z, this.f10571V1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$analyzeAsStream$3$collectJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10575e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            int i12 = ScreenAiViewModel.f10551h2;
            C3952j c3952j = new C3952j(new ScreenAiViewModel$withPrevious$1(this.f10577s, null));
            C22611 c22611 = new C22611(this.f10576f, this.f10567H, this.f10568L, this.f10569M, this.f10570Q, this.f10572X, this.f10573Y, this.f10574Z, this.f10571V1);
            this.f10575e = 1;
            if (c3952j.mo2086c(c22611, this) == enumC9174a) {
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
