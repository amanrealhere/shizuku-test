package p154fs;

import kotlin.Unit;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C4870p extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f23265e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4872r f23266f;

    /* JADX INFO: renamed from: s */
    public int f23267s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4870p(C4872r c4872r, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f23266f = c4872r;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23265e = obj;
        this.f23267s |= Integer.MIN_VALUE;
        C4872r.m12338a(this.f23266f, null, null, this);
        return Unit.f28134a;
    }
}
