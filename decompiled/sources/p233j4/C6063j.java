package p233j4;

import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6063j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C6415t f27037H;

    /* JADX INFO: renamed from: L */
    public C6093y f27038L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f27039M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C6065k f27040Q;

    /* JADX INFO: renamed from: X */
    public int f27041X;

    /* JADX INFO: renamed from: e */
    public Object f27042e;

    /* JADX INFO: renamed from: f */
    public Object f27043f;

    /* JADX INFO: renamed from: s */
    public Object f27044s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6063j(C6065k c6065k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27040Q = c6065k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27039M = obj;
        this.f27041X |= Integer.MIN_VALUE;
        return this.f27040Q.m13862a(null, this);
    }
}
