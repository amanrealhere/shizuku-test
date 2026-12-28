package p406qv;

import cz.C3604m;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import mu.AbstractC7325h0;
import mu.C7341x;
import p271kx.C6449i;
import p271kx.C6452l;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p432rv.InterfaceC9196f;
import p488uv.C10443k;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import tv.InterfaceC9890c;

/* JADX INFO: renamed from: qv.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8711g implements InterfaceC9890c {

    /* JADX INFO: renamed from: g */
    public static final C10473f f36558g;

    /* JADX INFO: renamed from: h */
    public static final C10469b f36559h;

    /* JADX INFO: renamed from: a */
    public final C10467z f36560a;

    /* JADX INFO: renamed from: b */
    public final Function1 f36561b = C8710f.f36553b;

    /* JADX INFO: renamed from: c */
    public final C6449i f36562c;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty[] f36556e = {AbstractC6416u.f28156a.mo14292g(new C6410o(C8711g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d */
    public static final C8709e f36555d = new C8709e();

    /* JADX INFO: renamed from: f */
    public static final C10470c f36557f = AbstractC8047q.f34099l;

    static {
        C10471d c10471d = AbstractC8046p.f34059c;
        f36558g = c10471d.m19768g();
        C10470c c10470cM19770i = c10471d.m19770i();
        f36559h = new C10469b(c10470cM19770i.m19761b(), c10470cM19770i.f41884a.m19768g());
    }

    public C8711g(C6452l c6452l, C10467z c10467z) {
        this.f36560a = c10467z;
        this.f36562c = new C6449i(c6452l, new C3604m(14, this, c6452l, false));
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: a */
    public final Collection mo17370a(C10470c packageFqName) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        if (!packageFqName.equals(f36557f)) {
            return C7341x.f30923a;
        }
        return AbstractC7325h0.m15659g((C10443k) AbstractC11190md.m20489a(this.f36562c, f36556e[0]));
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: b */
    public final InterfaceC9196f mo17371b(C10469b classId) {
        AbstractC6405j.m14278f(classId, "classId");
        if (!classId.equals(f36559h)) {
            return null;
        }
        return (C10443k) AbstractC11190md.m20489a(this.f36562c, f36556e[0]);
    }

    @Override // tv.InterfaceC9890c
    /* JADX INFO: renamed from: c */
    public final boolean mo17372c(C10470c packageFqName, C10473f name) {
        AbstractC6405j.m14278f(packageFqName, "packageFqName");
        AbstractC6405j.m14278f(name, "name");
        return name.equals(f36558g) && packageFqName.equals(f36557f);
    }
}
