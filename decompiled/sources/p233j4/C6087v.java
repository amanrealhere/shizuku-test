package p233j4;

import java.io.Serializable;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.v */
/* JADX INFO: loaded from: classes.dex */
public final class C6087v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Serializable f27138H;

    /* JADX INFO: renamed from: L */
    public int f27139L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f27140M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C6093y f27141Q;

    /* JADX INFO: renamed from: X */
    public int f27142X;

    /* JADX INFO: renamed from: e */
    public boolean f27143e;

    /* JADX INFO: renamed from: f */
    public Object f27144f;

    /* JADX INFO: renamed from: s */
    public C6415t f27145s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6087v(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27141Q = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27140M = obj;
        this.f27142X |= Integer.MIN_VALUE;
        return C6093y.m13870g(this.f27141Q, false, this);
    }
}
