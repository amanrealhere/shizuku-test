package io.ktor.utils.p222io;

import java.io.Serializable;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5746e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C5743c0 f26068H;

    /* JADX INFO: renamed from: L */
    public C6415t f26069L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f26070M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C5743c0 f26071Q;

    /* JADX INFO: renamed from: X */
    public int f26072X;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26073e;

    /* JADX INFO: renamed from: f */
    public Serializable f26074f;

    /* JADX INFO: renamed from: s */
    public C6415t f26075s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5746e(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26071Q = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26070M = obj;
        this.f26072X |= Integer.MIN_VALUE;
        return C5743c0.m13276x(this.f26071Q, null, this);
    }
}
