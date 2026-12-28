package p230j1;

import a10.C0009b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: j1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5979c implements InterfaceC10641b {

    /* JADX INFO: renamed from: a */
    public InterfaceC5977a f26821a;

    /* JADX INFO: renamed from: b */
    public C0009b f26822b;

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f26821a.mo3090b().mo117J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final C0009b m13682a(Function1 function1) {
        C0009b c0009b = new C0009b(20, false);
        c0009b.f33b = (AbstractC6406k) function1;
        this.f26822b = c0009b;
        return c0009b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f26821a.mo3090b().mo122b();
    }
}
