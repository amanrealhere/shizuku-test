package p158fw;

import aq.C0726b0;
import cz.C3604m;
import gw.InterfaceC5197h;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import mu.C7340w;
import p201hw.C5480a;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p294lw.InterfaceC6967a;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import p522w9.AbstractC11190md;
import p564xv.C12111e;

/* JADX INFO: renamed from: fw.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4896b implements InterfaceC5197h {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty[] f23331e = {AbstractC6416u.f28156a.mo14292g(new C6410o(C4896b.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a */
    public final C10470c f23332a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9216o0 f23333b;

    /* JADX INFO: renamed from: c */
    public final C6449i f23334c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6967a f23335d;

    public C4896b(C0726b0 c11, C12111e c12111e, C10470c fqName) {
        AbstractC6405j.m14278f(c11, "c");
        C5480a c5480a = (C5480a) c11.f3519b;
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f23332a = fqName;
        this.f23333b = c12111e != null ? c5480a.f25239j.m20734b(c12111e) : InterfaceC9216o0.f38079L0;
        InterfaceC6456p interfaceC6456p = c5480a.f25230a;
        C3604m c3604m = new C3604m(1, c11, this, false);
        C6452l c6452l = (C6452l) interfaceC6456p;
        c6452l.getClass();
        this.f23334c = new C6449i(c6452l, c3604m);
        this.f23335d = c12111e != null ? (InterfaceC6967a) AbstractC7332o.m15721I(c12111e.m21546b()) : null;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: a */
    public final C10470c mo12356a() {
        return this.f23332a;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public Map mo12357b() {
        return C7340w.f30922a;
    }

    @Override // sv.InterfaceC9536b
    public final AbstractC7022x getType() {
        return (AbstractC6977b0) AbstractC11190md.m20489a(this.f23334c, f23331e[0]);
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo12358o() {
        return this.f23333b;
    }
}
