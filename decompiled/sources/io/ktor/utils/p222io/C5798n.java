package io.ktor.utils.p222io;

import kotlin.jvm.internal.C6414s;
import lt.C6845c;
import mt.C7308b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5798n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C6845c f26216H;

    /* JADX INFO: renamed from: L */
    public C7308b f26217L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f26218M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C5743c0 f26219Q;

    /* JADX INFO: renamed from: X */
    public int f26220X;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26221e;

    /* JADX INFO: renamed from: f */
    public C6845c f26222f;

    /* JADX INFO: renamed from: s */
    public C6414s f26223s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5798n(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26219Q = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26218M = obj;
        this.f26220X |= Integer.MIN_VALUE;
        return this.f26219Q.m13293Q(0L, this);
    }
}
