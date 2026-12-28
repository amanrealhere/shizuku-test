package io.ktor.utils.p222io;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5740b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26027H;

    /* JADX INFO: renamed from: L */
    public int f26028L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26029e;

    /* JADX INFO: renamed from: f */
    public Function1 f26030f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26031s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5740b(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26027H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26031s = obj;
        this.f26028L |= Integer.MIN_VALUE;
        return this.f26027H.m13317j(0, null, this);
    }
}
