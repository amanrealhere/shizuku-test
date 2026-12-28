package com.sec.spac.core.data.local;

import p115e8.C4206c;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C3399v extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19063e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4206c f19064f;

    /* JADX INFO: renamed from: s */
    public int f19065s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3399v(C4206c c4206c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19064f = c4206c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19063e = obj;
        this.f19065s |= Integer.MIN_VALUE;
        return this.f19064f.m11598D(this);
    }
}
