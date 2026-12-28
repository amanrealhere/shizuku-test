package com.samsung.android.app.sdk.deepsky.textextraction.util;

import com.samsung.android.lib.episode.EpisodeConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher$Chain", m18691f = "SingleThreadCoroutineSwitcher.kt", m18692l = {35, EpisodeConstant.B_VERSION_CODE}, m18693m = "doTask")
public final class SingleThreadCoroutineSwitcher$Chain$doTask$1<Return> extends AbstractC9529c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SingleThreadCoroutineSwitcher.Chain<Param> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleThreadCoroutineSwitcher$Chain$doTask$1(SingleThreadCoroutineSwitcher.Chain<? extends Param> chain, Continuation<? super SingleThreadCoroutineSwitcher$Chain$doTask$1> continuation) {
        super(continuation);
        this.this$0 = chain;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doTask(null, null, this);
    }
}
