package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$analyzeAsStream$3$collectJob$1$1", m18691f = "ScreenAiViewModel.kt", m18692l = {564, 364, 366, 388, 390, 416, 418}, m18693m = "emit", m18694v = 1)
final class ScreenAiViewModel$analyzeAsStream$3$collectJob$1$1$emit$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public ScreenAiViewModel f10587H;

    /* JADX INFO: renamed from: L */
    public Object f10588L;

    /* JADX INFO: renamed from: M */
    public Object f10589M;

    /* JADX INFO: renamed from: Q */
    public Object f10590Q;

    /* JADX INFO: renamed from: V1 */
    public Set f10591V1;

    /* JADX INFO: renamed from: X */
    public Object f10592X;

    /* JADX INFO: renamed from: Y */
    public LinkedHashMap f10593Y;

    /* JADX INFO: renamed from: Z */
    public LinkedHashMap f10594Z;

    /* JADX INFO: renamed from: e */
    public Snapshot f10595e;

    /* JADX INFO: renamed from: f */
    public Snapshot f10596f;

    /* JADX INFO: renamed from: h2 */
    public Iterator f10597h2;

    /* JADX INFO: renamed from: i2 */
    public ScreenAiOption f10598i2;

    /* JADX INFO: renamed from: j2 */
    public int f10599j2;

    /* JADX INFO: renamed from: k2 */
    public int f10600k2;

    /* JADX INFO: renamed from: l2 */
    public int f10601l2;

    /* JADX INFO: renamed from: m2 */
    public int f10602m2;

    /* JADX INFO: renamed from: n2 */
    public int f10603n2;

    /* JADX INFO: renamed from: o2 */
    public int f10604o2;

    /* JADX INFO: renamed from: p2 */
    public int f10605p2;

    /* JADX INFO: renamed from: q2 */
    public /* synthetic */ Object f10606q2;

    /* JADX INFO: renamed from: r2 */
    public final /* synthetic */ ScreenAiViewModel$analyzeAsStream$3$collectJob$1.C22611 f10607r2;

    /* JADX INFO: renamed from: s */
    public Mutex f10608s;

    /* JADX INFO: renamed from: s2 */
    public int f10609s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$analyzeAsStream$3$collectJob$1$1$emit$1(ScreenAiViewModel$analyzeAsStream$3$collectJob$1.C22611 c22611, Continuation continuation) {
        super(continuation);
        this.f10607r2 = c22611;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f10606q2 = obj;
        this.f10609s2 |= Integer.MIN_VALUE;
        return this.f10607r2.mo2071h(null, this);
    }
}
