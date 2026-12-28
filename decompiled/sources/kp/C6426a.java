package kp;

import p143f9.C4679l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: kp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6426a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f28168H;

    /* JADX INFO: renamed from: e */
    public String f28169e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f28170f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4679l f28171s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6426a(C4679l c4679l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f28171s = c4679l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f28170f = obj;
        this.f28168H |= Integer.MIN_VALUE;
        return this.f28171s.m12157v(null, null, this);
    }
}
