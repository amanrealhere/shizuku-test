package p108e0;

import kotlin.jvm.functions.Function0;
import lu.InterfaceC6856e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4137o1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public float f21143H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f21144L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4143q1 f21145M;

    /* JADX INFO: renamed from: Q */
    public int f21146Q;

    /* JADX INFO: renamed from: e */
    public C4143q1 f21147e;

    /* JADX INFO: renamed from: f */
    public InterfaceC6856e f21148f;

    /* JADX INFO: renamed from: s */
    public Function0 f21149s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4137o1(C4143q1 c4143q1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21145M = c4143q1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21144L = obj;
        this.f21146Q |= Integer.MIN_VALUE;
        return this.f21145M.m11564a(null, null, this);
    }
}
