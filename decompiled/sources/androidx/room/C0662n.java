package androidx.room;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0662n extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f3237e;

    /* JADX INFO: renamed from: f */
    public int f3238f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0665o f3239s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0662n(C0665o c0665o, Continuation continuation) {
        super(continuation);
        this.f3239s = c0665o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3237e = obj;
        this.f3238f |= Integer.MIN_VALUE;
        return this.f3239s.mo2071h(null, this);
    }
}
