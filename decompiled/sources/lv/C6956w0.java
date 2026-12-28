package lv;

import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import lu.EnumC6861j;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11377we;

/* JADX INFO: renamed from: lv.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6956w0 extends AbstractC6899f0 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ KProperty[] f30017g;

    /* JADX INFO: renamed from: c */
    public final C6889c2 f30018c;

    /* JADX INFO: renamed from: d */
    public final C6889c2 f30019d;

    /* JADX INFO: renamed from: e */
    public final Object f30020e;

    /* JADX INFO: renamed from: f */
    public final Object f30021f;

    static {
        C6410o c6410o = new C6410o(C6956w0.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f30017g = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C6956w0.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, c6417v), AbstractC6317a.m14161e(C6956w0.class, "members", "getMembers()Ljava/util/Collection;", 0, c6417v)};
    }

    public C6956w0(C6959x0 c6959x0) {
        super(c6959x0);
        this.f30018c = AbstractC11377we.m20634a(null, new C6947t0(c6959x0, 1));
        this.f30019d = AbstractC11377we.m20634a(null, new C6950u0(this, 0));
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.f30020e = AbstractC11248pe.m20528a(enumC6861j, new C6953v0(this, c6959x0));
        this.f30021f = AbstractC11248pe.m20528a(enumC6861j, new C6950u0(this, 1));
        AbstractC11377we.m20634a(null, new C6953v0(c6959x0, this));
    }
}
