package com.samsung.android.app.smartcapture.baseutil.kotlin;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher$Chain", m18691f = "CoroutineSwitcher.kt", m18692l = {57, 58}, m18693m = "doTask", m18694v = 1)
final class CoroutineSwitcher$Chain$doTask$1<Return> extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f13154H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ CoroutineSwitcher.Chain f13155L;

    /* JADX INFO: renamed from: M */
    public int f13156M;

    /* JADX INFO: renamed from: e */
    public CoroutineContext f13157e;

    /* JADX INFO: renamed from: f */
    public AbstractC9534h f13158f;

    /* JADX INFO: renamed from: s */
    public C6415t f13159s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineSwitcher$Chain$doTask$1(CoroutineSwitcher.Chain chain, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f13155L = chain;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f13154H = obj;
        this.f13156M |= Integer.MIN_VALUE;
        return CoroutineSwitcher.Chain.m6488a(this.f13155L, null, null, this);
    }
}
