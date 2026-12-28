package p169g6;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: g6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5082e extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final EnumC5083f f23907a;

    /* JADX INFO: renamed from: b */
    public final Throwable f23908b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5082e(EnumC5083f callbackName, Throwable th2) {
        super(th2);
        AbstractC6405j.m14278f(callbackName, "callbackName");
        this.f23907a = callbackName;
        this.f23908b = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f23908b;
    }
}
