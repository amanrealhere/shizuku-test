package androidx.room;

import p115e8.C4206c;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.room.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0684x extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f3318e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4206c f3319f;

    /* JADX INFO: renamed from: s */
    public int f3320s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0684x(C4206c c4206c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3319f = c4206c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3318e = obj;
        this.f3320s |= Integer.MIN_VALUE;
        return this.f3319f.m11605L(null, this);
    }
}
