package as;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5751g0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlin.coroutines.CoroutineContext;
import ls.AbstractC6835b;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p155ft.C4882b;
import p267ks.C6434g;
import p355os.C7998v;
import p355os.C7999w;
import p355os.InterfaceC7989m;
import p522w9.AbstractC11263qa;

/* JADX INFO: renamed from: as.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0775g extends AbstractC6835b {

    /* JADX INFO: renamed from: H */
    public final C0770b f3750H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC5753h0 f3751L;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3752a = 1;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f3753b;

    /* JADX INFO: renamed from: c */
    public final C7999w f3754c;

    /* JADX INFO: renamed from: d */
    public final C7998v f3755d;

    /* JADX INFO: renamed from: e */
    public final C4882b f3756e;

    /* JADX INFO: renamed from: f */
    public final C4882b f3757f;

    /* JADX INFO: renamed from: s */
    public final InterfaceC7989m f3758s;

    public C0775g(C0770b c0770b, C6434g c6434g) {
        this.f3750H = c0770b;
        this.f3753b = c6434g.f28216f;
        this.f3754c = c6434g.f28211a;
        this.f3755d = c6434g.f28214d;
        this.f3756e = c6434g.f28212b;
        this.f3757f = c6434g.f28217g;
        Object obj = c6434g.f28215e;
        InterfaceC5753h0 interfaceC5753h0 = obj instanceof InterfaceC5753h0 ? (InterfaceC5753h0) obj : null;
        if (interfaceC5753h0 == null) {
            InterfaceC5753h0.f26096a.getClass();
            interfaceC5753h0 = (InterfaceC5753h0) C5751g0.f26090b.getValue();
        }
        this.f3751L = interfaceC5753h0;
        this.f3758s = c6434g.f28213c;
    }

    @Override // p355os.InterfaceC7995s
    /* JADX INFO: renamed from: a */
    public final InterfaceC7989m mo2301a() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3758s;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: b */
    public final C0770b mo2303b() {
        switch (this.f3752a) {
            case 0:
                return (C0773e) this.f3750H;
            default:
                return this.f3750H;
        }
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: c */
    public final InterfaceC5753h0 mo2304c() {
        switch (this.f3752a) {
            case 0:
                return (C5743c0) this.f3751L;
            default:
                return this.f3751L;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3753b;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: e */
    public final C4882b mo2305e() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3756e;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: f */
    public final C4882b mo2306f() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3757f;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: g */
    public final C7999w mo2307g() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3754c;
    }

    @Override // ls.AbstractC6835b
    /* JADX INFO: renamed from: h */
    public final C7998v mo2308h() {
        switch (this.f3752a) {
            case 0:
                break;
        }
        return this.f3755d;
    }

    public C0775g(C0773e c0773e, byte[] bArr, AbstractC6835b abstractC6835b) {
        this.f3750H = c0773e;
        C0873b1 c0873b1M2362d = AbstractC0878d0.m2362d();
        this.f3754c = abstractC6835b.mo2307g();
        this.f3755d = abstractC6835b.mo2308h();
        this.f3756e = abstractC6835b.mo2305e();
        this.f3757f = abstractC6835b.mo2306f();
        this.f3758s = abstractC6835b.mo2301a();
        this.f3753b = abstractC6835b.mo1514d().mo2091j(c0873b1M2362d);
        this.f3751L = AbstractC11263qa.m20539a(bArr);
    }
}
