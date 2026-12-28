package p267ks;

import as.C0770b;
import kotlin.coroutines.CoroutineContext;
import p077ct.C3548i;
import p355os.C7983g0;
import p355os.C7991o;
import p355os.C7997u;
import p355os.InterfaceC7989m;

/* JADX INFO: renamed from: ks.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6428a implements InterfaceC6429b {

    /* JADX INFO: renamed from: a */
    public final C0770b f28180a;

    /* JADX INFO: renamed from: b */
    public final C7997u f28181b;

    /* JADX INFO: renamed from: c */
    public final C7983g0 f28182c;

    /* JADX INFO: renamed from: d */
    public final C7991o f28183d;

    /* JADX INFO: renamed from: e */
    public final C3548i f28184e;

    public C6428a(C0770b c0770b, C6432e c6432e) {
        this.f28180a = c0770b;
        this.f28181b = c6432e.f28193b;
        this.f28182c = c6432e.f28192a;
        this.f28183d = c6432e.f28194c;
        this.f28184e = c6432e.f28197f;
    }

    @Override // p267ks.InterfaceC6429b
    /* JADX INFO: renamed from: D */
    public final C7997u mo2300D() {
        return this.f28181b;
    }

    @Override // p355os.InterfaceC7995s
    /* JADX INFO: renamed from: a */
    public final InterfaceC7989m mo2301a() {
        return this.f28183d;
    }

    @Override // p267ks.InterfaceC6429b, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f28180a.mo1514d();
    }

    @Override // p267ks.InterfaceC6429b
    public final C3548i getAttributes() {
        return this.f28184e;
    }

    @Override // p267ks.InterfaceC6429b
    /* JADX INFO: renamed from: s */
    public final C7983g0 mo2302s() {
        return this.f28182c;
    }
}
