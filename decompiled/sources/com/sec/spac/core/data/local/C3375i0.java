package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3375i0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f18977e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8642l f18978f;

    /* JADX INFO: renamed from: s */
    public int f18979s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3375i0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18978f = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18977e = obj;
        this.f18979s |= Integer.MIN_VALUE;
        return this.f18978f.m17788H(this);
    }
}
