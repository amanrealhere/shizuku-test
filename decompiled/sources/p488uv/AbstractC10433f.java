package p488uv;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p086d7.C3950h;
import p106dy.C4075x;
import p129ew.C4328o;
import p251jx.C6228u;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC7027z0;
import p295lx.InterfaceC7001m0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10433f extends AbstractC10449n implements InterfaceC9222r0 {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ KProperty[] f41703M = {AbstractC6416u.f28156a.mo14292g(new C6410o(AbstractC10433f.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: H */
    public List f41704H;

    /* JADX INFO: renamed from: L */
    public final C10431e f41705L;

    /* JADX INFO: renamed from: f */
    public final InterfaceC6456p f41706f;

    /* JADX INFO: renamed from: s */
    public final C4328o f41707s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10433f(InterfaceC6456p storageManager, InterfaceC9209l containingDeclaration, InterfaceC9542h interfaceC9542h, C10473f c10473f, C4328o visibilityImpl) {
        super(containingDeclaration, interfaceC9542h, c10473f, InterfaceC9216o0.f38079L0);
        AbstractC6405j.m14278f(storageManager, "storageManager");
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(visibilityImpl, "visibilityImpl");
        this.f41706f = storageManager;
        this.f41707s = visibilityImpl;
        ((C6452l) storageManager).m14337a(new C3950h(27, this));
        this.f41705L = new C10431e(this);
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return false;
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return AbstractC7027z0.m15228c(((C6228u) this).m14052b1(), new C4075x(22, this), null);
    }

    @Override // p488uv.AbstractC10449n
    /* JADX INFO: renamed from: Y0 */
    public final InterfaceC9211m mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo21F(this, obj);
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9203i mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        return this.f41707s;
    }

    @Override // p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return false;
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        List list = this.f41704H;
        if (list != null) {
            return list;
        }
        AbstractC6405j.m14283k("declaredTypeParametersImpl");
        throw null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        return this.f41705L;
    }

    @Override // p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public final String toString() {
        return "typealias " + getName().m19776b();
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this;
    }
}
