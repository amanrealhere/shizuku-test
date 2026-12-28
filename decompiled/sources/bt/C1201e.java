package bt;

import java.io.OutputStreamWriter;
import su.AbstractC9529c;

/* JADX INFO: renamed from: bt.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C1201e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f5100H;

    /* JADX INFO: renamed from: e */
    public OutputStreamWriter f5101e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f5102f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1202f f5103s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1201e(C1202f c1202f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f5103s = c1202f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f5102f = obj;
        this.f5100H |= Integer.MIN_VALUE;
        return C1202f.m2904a(this.f5103s, null, null, this);
    }
}
