package p199hs;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlin.jvm.internal.AbstractC6405j;
import p355os.C7978e;
import p355os.C7999w;
import p355os.InterfaceC7989m;
import rs.AbstractC9153e;
import rs.AbstractC9154f;

/* JADX INFO: renamed from: hs.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5461f extends AbstractC9153e {

    /* JADX INFO: renamed from: a */
    public final C5743c0 f25182a;

    /* JADX INFO: renamed from: b */
    public final C7978e f25183b;

    /* JADX INFO: renamed from: c */
    public final Long f25184c;

    /* JADX INFO: renamed from: d */
    public final C7999w f25185d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7989m f25186e;

    public C5461f(AbstractC9154f originalContent, C5743c0 c5743c0) {
        AbstractC6405j.m14278f(originalContent, "originalContent");
        this.f25182a = c5743c0;
        this.f25183b = originalContent.mo2900b();
        this.f25184c = originalContent.mo2899a();
        this.f25185d = originalContent.mo2902d();
        this.f25186e = originalContent.mo2901c();
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        return this.f25184c;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        return this.f25183b;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: c */
    public final InterfaceC7989m mo2901c() {
        return this.f25186e;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: d */
    public final C7999w mo2902d() {
        return this.f25185d;
    }

    @Override // rs.AbstractC9153e
    /* JADX INFO: renamed from: e */
    public final InterfaceC5753h0 mo2903e() {
        return this.f25182a;
    }
}
