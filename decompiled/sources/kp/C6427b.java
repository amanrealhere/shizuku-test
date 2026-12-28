package kp;

import p143f9.C4679l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: kp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6427b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f28172H;

    /* JADX INFO: renamed from: L */
    public long f28173L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f28174M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C4679l f28175Q;

    /* JADX INFO: renamed from: X */
    public int f28176X;

    /* JADX INFO: renamed from: e */
    public C4679l f28177e;

    /* JADX INFO: renamed from: f */
    public String f28178f;

    /* JADX INFO: renamed from: s */
    public String f28179s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6427b(C4679l c4679l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f28175Q = c4679l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f28174M = obj;
        this.f28176X |= Integer.MIN_VALUE;
        return this.f28175Q.m12158w(null, null, false, this);
    }
}
