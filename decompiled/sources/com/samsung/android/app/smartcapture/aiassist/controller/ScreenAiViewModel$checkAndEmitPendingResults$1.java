package com.samsung.android.app.smartcapture.aiassist.controller;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel", m18691f = "ScreenAiViewModel.kt", m18692l = {448}, m18693m = "checkAndEmitPendingResults", m18694v = 1)
final class ScreenAiViewModel$checkAndEmitPendingResults$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public ScreenAiOption f10617H;

    /* JADX INFO: renamed from: L */
    public int f10618L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f10619M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScreenAiViewModel f10620Q;

    /* JADX INFO: renamed from: X */
    public int f10621X;

    /* JADX INFO: renamed from: e */
    public Set f10622e;

    /* JADX INFO: renamed from: f */
    public Map f10623f;

    /* JADX INFO: renamed from: s */
    public Iterator f10624s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$checkAndEmitPendingResults$1(ScreenAiViewModel screenAiViewModel, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f10620Q = screenAiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f10619M = obj;
        this.f10621X |= Integer.MIN_VALUE;
        return ScreenAiViewModel.m5632g(this.f10620Q, null, null, this);
    }
}
