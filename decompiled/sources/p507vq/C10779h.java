package p507vq;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C10779h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Map f43006H;

    /* JADX INFO: renamed from: L */
    public String f43007L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f43008M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C10782k f43009Q;

    /* JADX INFO: renamed from: X */
    public int f43010X;

    /* JADX INFO: renamed from: e */
    public Function3 f43011e;

    /* JADX INFO: renamed from: f */
    public Map f43012f;

    /* JADX INFO: renamed from: s */
    public Iterator f43013s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10779h(C10782k c10782k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f43009Q = c10782k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43008M = obj;
        this.f43010X |= Integer.MIN_VALUE;
        return this.f43009Q.m20115f(null, null, this);
    }
}
