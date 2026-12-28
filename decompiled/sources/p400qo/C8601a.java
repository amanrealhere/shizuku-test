package p400qo;

import java.util.List;
import p557xo.C12050n;
import su.AbstractC9529c;

/* JADX INFO: renamed from: qo.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8601a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f36271H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C8603c f36272L;

    /* JADX INFO: renamed from: M */
    public int f36273M;

    /* JADX INFO: renamed from: e */
    public Object f36274e;

    /* JADX INFO: renamed from: f */
    public C12050n f36275f;

    /* JADX INFO: renamed from: s */
    public List f36276s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8601a(C8603c c8603c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f36272L = c8603c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f36271H = obj;
        this.f36273M |= Integer.MIN_VALUE;
        return this.f36272L.m17680b(null, this);
    }
}
