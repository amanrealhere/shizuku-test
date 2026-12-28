package com.sec.spac.core.data.local;

import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3381l0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19001H;

    /* JADX INFO: renamed from: e */
    public SpacTransparencyReportLogModel f19002e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19003f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f19004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3381l0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19004s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19003f = obj;
        this.f19001H |= Integer.MIN_VALUE;
        return this.f19004s.m17805x(null, this);
    }
}
