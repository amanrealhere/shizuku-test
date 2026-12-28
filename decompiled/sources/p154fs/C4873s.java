package p154fs;

import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import p077ct.C3548i;
import p267ks.C6431d;
import p267ks.InterfaceC6429b;
import p355os.C7983g0;
import p355os.C7991o;
import p355os.C7997u;
import p355os.InterfaceC7989m;

/* JADX INFO: renamed from: fs.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C4873s implements InterfaceC6429b {

    /* JADX INFO: renamed from: a */
    public final C7997u f23278a;

    /* JADX INFO: renamed from: b */
    public final C7983g0 f23279b;

    /* JADX INFO: renamed from: c */
    public final C3548i f23280c;

    /* JADX INFO: renamed from: d */
    public final C7991o f23281d;

    public C4873s(C6431d c6431d) {
        this.f23278a = c6431d.f28187b;
        this.f23279b = c6431d.f28186a.m17046b();
        this.f23280c = c6431d.f28191f;
        this.f23281d = new C7991o((Map) c6431d.f28188c.f4851b);
    }

    @Override // p267ks.InterfaceC6429b
    /* JADX INFO: renamed from: D */
    public final C7997u mo2300D() {
        return this.f23278a;
    }

    @Override // p355os.InterfaceC7995s
    /* JADX INFO: renamed from: a */
    public final InterfaceC7989m mo2301a() {
        return this.f23281d;
    }

    @Override // p267ks.InterfaceC6429b, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        throw new IllegalStateException("Call is not initialized");
    }

    @Override // p267ks.InterfaceC6429b
    public final C3548i getAttributes() {
        return this.f23280c;
    }

    @Override // p267ks.InterfaceC6429b
    /* JADX INFO: renamed from: s */
    public final C7983g0 mo2302s() {
        return this.f23279b;
    }
}
