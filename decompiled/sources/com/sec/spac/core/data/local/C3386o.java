package com.sec.spac.core.data.local;

import p004a3.C0080h;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3386o extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19024e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0080h f19025f;

    /* JADX INFO: renamed from: s */
    public int f19026s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3386o(C0080h c0080h, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19025f = c0080h;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19024e = obj;
        this.f19026s |= Integer.MIN_VALUE;
        return this.f19025f.m282q(this);
    }
}
