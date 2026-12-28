package gs;

import java.util.Iterator;
import java.util.List;
import p267ks.C6431d;
import p355os.C7978e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gs.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5152d extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public List f24119H;

    /* JADX INFO: renamed from: L */
    public Iterator f24120L;

    /* JADX INFO: renamed from: M */
    public C5149a f24121M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f24122Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C5155g f24123X;

    /* JADX INFO: renamed from: Y */
    public int f24124Y;

    /* JADX INFO: renamed from: e */
    public C6431d f24125e;

    /* JADX INFO: renamed from: f */
    public Object f24126f;

    /* JADX INFO: renamed from: s */
    public C7978e f24127s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5152d(C5155g c5155g, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24123X = c5155g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24122Q = obj;
        this.f24124Y |= Integer.MIN_VALUE;
        return this.f24123X.m12616a(null, null, this);
    }
}
