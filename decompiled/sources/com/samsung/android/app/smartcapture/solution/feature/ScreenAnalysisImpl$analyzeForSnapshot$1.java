package com.samsung.android.app.smartcapture.solution.feature;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/solution/feature/option/ScreenAiOption;", "Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Snapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl$analyzeForSnapshot$1", m18691f = "ScreenAnalysisImpl.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAnalysisImpl$analyzeForSnapshot$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public ScreenAiOption f16401H;

    /* JADX INFO: renamed from: L */
    public Map f16402L;

    /* JADX INFO: renamed from: M */
    public Object f16403M;

    /* JADX INFO: renamed from: Q */
    public int f16404Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ LinkedHashMap f16405V1;

    /* JADX INFO: renamed from: X */
    public int f16406X;

    /* JADX INFO: renamed from: Y */
    public int f16407Y;

    /* JADX INFO: renamed from: Z */
    public int f16408Z;

    /* JADX INFO: renamed from: e */
    public ScreenAnalysisImpl f16409e;

    /* JADX INFO: renamed from: f */
    public Map f16410f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ ScreenAnalysisImpl f16411h2;

    /* JADX INFO: renamed from: s */
    public Iterator f16412s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAnalysisImpl$analyzeForSnapshot$1(LinkedHashMap linkedHashMap, ScreenAnalysisImpl screenAnalysisImpl, Continuation continuation) {
        super(2, continuation);
        this.f16405V1 = linkedHashMap;
        this.f16411h2 = screenAnalysisImpl;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAnalysisImpl$analyzeForSnapshot$1(this.f16405V1, this.f16411h2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAnalysisImpl$analyzeForSnapshot$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0088 -> B:20:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl$analyzeForSnapshot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
