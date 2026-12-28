package com.sec.spac.core.data.local;

import p115e8.C4206c;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C3400w extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19066e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4206c f19067f;

    /* JADX INFO: renamed from: s */
    public int f19068s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3400w(C4206c c4206c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19067f = c4206c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19066e = obj;
        this.f19068s |= Integer.MIN_VALUE;
        return this.f19067f.m11601G(this);
    }
}
