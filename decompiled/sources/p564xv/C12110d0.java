package p564xv;

import java.lang.annotation.Annotation;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6968b;
import p489uw.C10470c;
import p489uw.C10473f;
import p578y9.AbstractC12506ld;

/* JADX INFO: renamed from: xv.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12110d0 extends AbstractC12126s implements InterfaceC6968b {

    /* JADX INFO: renamed from: a */
    public final AbstractC12106b0 f46041a;

    /* JADX INFO: renamed from: b */
    public final Annotation[] f46042b;

    /* JADX INFO: renamed from: c */
    public final String f46043c;

    /* JADX INFO: renamed from: d */
    public final boolean f46044d;

    public C12110d0(AbstractC12106b0 abstractC12106b0, Annotation[] reflectAnnotations, String str, boolean z9) {
        AbstractC6405j.m14278f(reflectAnnotations, "reflectAnnotations");
        this.f46041a = abstractC12106b0;
        this.f46042b = reflectAnnotations;
        this.f46043c = str;
        this.f46044d = z9;
    }

    @Override // p294lw.InterfaceC6968b
    /* JADX INFO: renamed from: a */
    public final C12111e mo15116a(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return AbstractC12506ld.m22021a(this.f46042b, fqName);
    }

    @Override // p294lw.InterfaceC6968b
    public final Collection getAnnotations() {
        return AbstractC12506ld.m22022b(this.f46042b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C12110d0.class.getName());
        sb2.append(": ");
        sb2.append(this.f46044d ? "vararg " : "");
        String str = this.f46043c;
        sb2.append(str != null ? C10473f.m19772d(str) : null);
        sb2.append(": ");
        sb2.append(this.f46041a);
        return sb2.toString();
    }
}
