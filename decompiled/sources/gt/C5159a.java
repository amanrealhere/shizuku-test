package gt;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gt.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5159a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f24141H;

    /* JADX INFO: renamed from: e */
    public C5160b f24142e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f24143f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5160b f24144s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5159a(C5160b c5160b, Continuation continuation) {
        super(continuation);
        this.f24144s = c5160b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24143f = obj;
        this.f24141H |= Integer.MIN_VALUE;
        return this.f24144s.m12622f(this);
    }
}
