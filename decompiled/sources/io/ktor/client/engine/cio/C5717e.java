package io.ktor.client.engine.cio;

import kotlin.jvm.functions.Function1;
import my.InterfaceC7416d;
import p004a3.C0076d;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5717e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public InterfaceC7416d f25913H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f25914L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0076d f25915M;

    /* JADX INFO: renamed from: Q */
    public int f25916Q;

    /* JADX INFO: renamed from: e */
    public C0076d f25917e;

    /* JADX INFO: renamed from: f */
    public Object f25918f;

    /* JADX INFO: renamed from: s */
    public Function1 f25919s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5717e(C0076d c0076d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25915M = c0076d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25914L = obj;
        this.f25916Q |= Integer.MIN_VALUE;
        return this.f25915M.m218l(null, null, this);
    }
}
