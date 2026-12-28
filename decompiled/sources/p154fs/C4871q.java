package p154fs;

import java.util.Iterator;
import ls.AbstractC6835b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4871q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4872r f23268H;

    /* JADX INFO: renamed from: L */
    public int f23269L;

    /* JADX INFO: renamed from: e */
    public AbstractC6835b f23270e;

    /* JADX INFO: renamed from: f */
    public Iterator f23271f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f23272s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4871q(C4872r c4872r, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f23268H = c4872r;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23272s = obj;
        this.f23269L |= Integer.MIN_VALUE;
        return C4872r.m12339b(this.f23268H, null, this);
    }
}
