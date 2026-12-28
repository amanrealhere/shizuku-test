package p489uw;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12674v1;

/* JADX INFO: renamed from: uw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10469b {

    /* JADX INFO: renamed from: a */
    public final C10470c f41880a;

    /* JADX INFO: renamed from: b */
    public final C10470c f41881b;

    /* JADX INFO: renamed from: c */
    public final boolean f41882c;

    public C10469b(C10470c packageFqName, C10470c relativeClassName, boolean z9) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        AbstractC6405j.m14278f(relativeClassName, "relativeClassName");
        this.f41880a = packageFqName;
        this.f41881b = relativeClassName;
        this.f41882c = z9;
        relativeClassName.f41884a.m19765c();
    }

    /* JADX INFO: renamed from: c */
    public static final String m19753c(C10470c c10470c) {
        String str = c10470c.f41884a.f41887a;
        return AbstractC12165o.m21673t(str, '/') ? AbstractC0073a.m155g('`', "`", str) : str;
    }

    /* JADX INFO: renamed from: a */
    public final C10470c m19754a() {
        C10470c c10470c = this.f41880a;
        boolean zM19765c = c10470c.f41884a.m19765c();
        C10470c c10470c2 = this.f41881b;
        if (zM19765c) {
            return c10470c2;
        }
        return new C10470c(c10470c.f41884a.f41887a + '.' + c10470c2.f41884a.f41887a);
    }

    /* JADX INFO: renamed from: b */
    public final String m19755b() {
        C10470c c10470c = this.f41880a;
        boolean zM19765c = c10470c.f41884a.m19765c();
        C10470c c10470c2 = this.f41881b;
        if (zM19765c) {
            return m19753c(c10470c2);
        }
        return AbstractC12172v.m21692m(c10470c.f41884a.f41887a, '.', '/') + "/" + m19753c(c10470c2);
    }

    /* JADX INFO: renamed from: d */
    public final C10469b m19756d(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return new C10469b(this.f41880a, this.f41881b.m19760a(name), this.f41882c);
    }

    /* JADX INFO: renamed from: e */
    public final C10469b m19757e() {
        C10470c c10470cM19761b = this.f41881b.m19761b();
        if (c10470cM19761b.f41884a.m19765c()) {
            return null;
        }
        return new C10469b(this.f41880a, c10470cM19761b, this.f41882c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10469b)) {
            return false;
        }
        C10469b c10469b = (C10469b) obj;
        return AbstractC6405j.m14274b(this.f41880a, c10469b.f41880a) && AbstractC6405j.m14274b(this.f41881b, c10469b.f41881b) && this.f41882c == c10469b.f41882c;
    }

    /* JADX INFO: renamed from: f */
    public final C10473f m19758f() {
        return this.f41881b.f41884a.m19768g();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m19759g() {
        return !this.f41881b.m19761b().f41884a.m19765c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f41882c) + ((this.f41881b.hashCode() + (this.f41880a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f41880a.f41884a.m19765c()) {
            return m19755b();
        }
        return "/" + m19755b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10469b(C10470c packageFqName, C10473f topLevelName) {
        this(packageFqName, AbstractC12674v1.m22197a(topLevelName), false);
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        AbstractC6405j.m14278f(topLevelName, "topLevelName");
        C10470c c10470c = C10470c.f41883c;
    }
}
