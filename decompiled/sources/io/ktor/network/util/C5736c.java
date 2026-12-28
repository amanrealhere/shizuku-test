package io.ktor.network.util;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0915p1;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.network.util.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5736c {

    /* JADX INFO: renamed from: a */
    public final long f26012a;

    /* JADX INFO: renamed from: b */
    public final Function0 f26013b;

    /* JADX INFO: renamed from: c */
    public final CoroutineScope f26014c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9534h f26015d;

    /* JADX INFO: renamed from: e */
    public final C0915p1 f26016e;
    volatile /* synthetic */ int isStarted;
    volatile /* synthetic */ long lastActivityTime;

    /* JADX WARN: Multi-variable type inference failed */
    public C5736c(String str, long j11, Function0 function0, CoroutineScope scope, Function1 function1) {
        AbstractC6405j.m14278f(scope, "scope");
        this.f26012a = j11;
        this.f26013b = function0;
        this.f26014c = scope;
        this.f26015d = (AbstractC9534h) function1;
        this.lastActivityTime = 0L;
        this.isStarted = 0;
        this.f26016e = j11 != Long.MAX_VALUE ? AbstractC0878d0.m2345C(scope, scope.mo1514d().mo2091j(new C0868a0("Timeout ".concat(str))), null, new C5735b(this, null), 2) : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m13267a() {
        this.lastActivityTime = ((Number) this.f26013b.invoke()).longValue();
        this.isStarted = 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m13268b() {
        this.isStarted = 0;
    }
}
