package p493v1;

import p306m8.C7238b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10634a extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f42488e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7238b f42489f;

    /* JADX INFO: renamed from: s */
    public int f42490s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10634a(C7238b c7238b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42489f = c7238b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42488e = obj;
        this.f42490s |= Integer.MIN_VALUE;
        return this.f42489f.m15560m(0L, 0L, this);
    }
}
