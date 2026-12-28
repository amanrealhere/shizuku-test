package p493v1;

import p306m8.C7238b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: v1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10635b extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f42491e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7238b f42492f;

    /* JADX INFO: renamed from: s */
    public int f42493s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10635b(C7238b c7238b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42492f = c7238b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42491e = obj;
        this.f42493s |= Integer.MIN_VALUE;
        return this.f42492f.m15561n(0L, this);
    }
}
