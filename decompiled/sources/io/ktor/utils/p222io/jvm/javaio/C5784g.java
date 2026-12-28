package io.ktor.utils.p222io.jvm.javaio;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5784g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26175H;

    /* JADX INFO: renamed from: e */
    public C5785h f26176e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f26177f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5785h f26178s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5784g(C5785h c5785h, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26178s = c5785h;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26177f = obj;
        this.f26175H |= Integer.MIN_VALUE;
        return this.f26178s.mo13374b(this);
    }
}
