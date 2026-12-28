package p432rv;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p086d7.C3950h;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p488uv.AbstractC10425b;

/* JADX INFO: renamed from: rv.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9214n0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC10425b f38076a;

    /* JADX INFO: renamed from: b */
    public final Function1 f38077b;

    /* JADX INFO: renamed from: c */
    public final C6449i f38078c;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty[] f38075e = {AbstractC6416u.f28156a.mo14292g(new C6410o(C9214n0.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: d */
    public static final C9218p0 f38074d = new C9218p0(5);

    public C9214n0(AbstractC10425b abstractC10425b, InterfaceC6456p interfaceC6456p, Function1 function1) {
        this.f38076a = abstractC10425b;
        this.f38077b = function1;
        C3950h c3950h = new C3950h(25, this);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f38078c = new C6449i(c6452l, c3950h);
    }
}
