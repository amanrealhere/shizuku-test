package is;

import as.C0770b;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import ls.AbstractC6835b;
import p155ft.C4882b;
import p355os.C7998v;
import p355os.C7999w;
import p355os.InterfaceC7989m;

/* JADX INFO: renamed from: is.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5828b extends AbstractC6835b {

    /* JADX INFO: renamed from: a */
    public final C5827a f26345a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5753h0 f26346b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6835b f26347c;

    /* JADX INFO: renamed from: d */
    public final CoroutineContext f26348d;

    public C5828b(C5827a c5827a, InterfaceC5753h0 content, AbstractC6835b abstractC6835b) {
        AbstractC6405j.m14278f(content, "content");
        this.f26345a = c5827a;
        this.f26346b = content;
        this.f26347c = abstractC6835b;
        this.f26348d = abstractC6835b.mo1514d();
    }

    @Override // p355os.InterfaceC7995s
    /* JADX INFO: renamed from: a */
    public final InterfaceC7989m mo2301a() {
        return this.f26347c.mo2301a();
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: b */
    public final C0770b mo2303b() {
        return this.f26345a;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: c */
    public final InterfaceC5753h0 mo2304c() {
        return this.f26346b;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f26348d;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: e */
    public final C4882b mo2305e() {
        return this.f26347c.mo2305e();
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: f */
    public final C4882b mo2306f() {
        return this.f26347c.mo2306f();
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: g */
    public final C7999w mo2307g() {
        return this.f26347c.mo2307g();
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: h */
    public final C7998v mo2308h() {
        return this.f26347c.mo2308h();
    }
}
