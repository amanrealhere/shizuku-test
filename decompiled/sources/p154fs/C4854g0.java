package p154fs;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p267ks.C6431d;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4854g0 implements InterfaceC4868n0 {

    /* JADX INFO: renamed from: a */
    public final Function3 f23230a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4868n0 f23231b;

    public C4854g0(Function3 interceptor, InterfaceC4868n0 interfaceC4868n0) {
        AbstractC6405j.m14278f(interceptor, "interceptor");
        this.f23230a = interceptor;
        this.f23231b = interfaceC4868n0;
    }

    @Override // p154fs.InterfaceC4868n0
    /* JADX INFO: renamed from: a */
    public final Object mo12332a(C6431d c6431d, AbstractC9529c abstractC9529c) {
        return this.f23230a.invoke(this.f23231b, c6431d, abstractC9529c);
    }
}
