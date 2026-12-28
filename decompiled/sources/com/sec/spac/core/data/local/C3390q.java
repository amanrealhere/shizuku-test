package com.sec.spac.core.data.local;

import p004a3.C0080h;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C3390q extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19037e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0080h f19038f;

    /* JADX INFO: renamed from: s */
    public int f19039s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3390q(C0080h c0080h, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19038f = c0080h;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19037e = obj;
        this.f19039s |= Integer.MIN_VALUE;
        return this.f19038f.m286v(this);
    }
}
