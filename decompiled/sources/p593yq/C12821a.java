package p593yq;

import java.util.Iterator;
import p035bp.C1187d;
import p403qr.C8642l;
import p559xq.C12077q;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12821a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Iterator f47411H;

    /* JADX INFO: renamed from: L */
    public String f47412L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f47413M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C12822b f47414Q;

    /* JADX INFO: renamed from: X */
    public int f47415X;

    /* JADX INFO: renamed from: e */
    public C12077q f47416e;

    /* JADX INFO: renamed from: f */
    public C8642l f47417f;

    /* JADX INFO: renamed from: s */
    public C1187d f47418s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12821a(C12822b c12822b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47414Q = c12822b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47413M = obj;
        this.f47415X |= Integer.MIN_VALUE;
        return this.f47414Q.m22307a(null, null, null, this);
    }
}
