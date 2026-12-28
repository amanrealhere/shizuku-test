package com.sec.spac.core.data.local;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource", m18691f = "TufLocalDataSource.kt", m18692l = {172}, m18693m = "persistTarget")
final class TufLocalDataSource$persistTarget$1 extends AbstractC9529c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$persistTarget$1(C3298b c3298b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m10058g(null, null, null, this);
    }
}
