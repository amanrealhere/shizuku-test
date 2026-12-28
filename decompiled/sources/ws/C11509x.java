package ws;

import java.security.cert.Certificate;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C11509x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f44531H;

    /* JADX INFO: renamed from: L */
    public C11473f f44532L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f44533M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C11478h0 f44534Q;

    /* JADX INFO: renamed from: X */
    public int f44535X;

    /* JADX INFO: renamed from: e */
    public C11478h0 f44536e;

    /* JADX INFO: renamed from: f */
    public Object f44537f;

    /* JADX INFO: renamed from: s */
    public Certificate f44538s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11509x(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44534Q = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44533M = obj;
        this.f44535X |= Integer.MIN_VALUE;
        return this.f44534Q.m20708e(null, null, null, null, this);
    }
}
