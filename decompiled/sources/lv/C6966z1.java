package lv;

import androidx.fragment.app.C0436e0;
import cz.C3604m;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.AbstractC6420y;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import p021ay.C0875c0;
import p086d7.C3950h;
import p224iv.EnumC5861y;
import p224iv.InterfaceC5858v;
import p257k3.AbstractC6317a;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p522w9.AbstractC11377we;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.z1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6966z1 implements InterfaceC5858v, InterfaceC6895e0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ KProperty[] f30043d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9224s0 f30044a;

    /* JADX INFO: renamed from: b */
    public final C6889c2 f30045b = AbstractC11377we.m20634a(null, new C3950h(18, this));

    /* JADX INFO: renamed from: c */
    public final C6889c2 f30046c;

    static {
        C6410o c6410o = new C6410o(C6966z1.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f30043d = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C6966z1.class, "container", "getContainer()Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", 0, c6417v)};
    }

    public C6966z1(InterfaceC6881a2 interfaceC6881a2, InterfaceC9224s0 interfaceC9224s0) {
        this.f30044a = interfaceC9224s0;
        this.f30046c = AbstractC11377we.m20634a(null, new C3604m(10, interfaceC6881a2, this, false));
    }

    /* JADX INFO: renamed from: c */
    public static C6891d0 m15113c(InterfaceC9196f interfaceC9196f) {
        Class clsM15094j = AbstractC6917j2.m15094j(interfaceC9196f);
        C6891d0 c6891d0 = (C6891d0) (clsM15094j != null ? AbstractC12670uf.m22195e(clsM15094j) : null);
        if (c6891d0 != null) {
            return c6891d0;
        }
        throw new C0875c0("Type parameter container is not resolved: " + interfaceC9196f.mo14041j());
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6881a2 m15114a() {
        KProperty kProperty = f30043d[1];
        Object objInvoke = this.f30046c.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (InterfaceC6881a2) objInvoke;
    }

    /* JADX INFO: renamed from: b */
    public final String m15115b() {
        String strM19776b = this.f30044a.getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return strM19776b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6966z1)) {
            return false;
        }
        C6966z1 c6966z1 = (C6966z1) obj;
        return m15114a().equals(c6966z1.m15114a()) && m15115b().equals(c6966z1.m15115b());
    }

    @Override // lv.InterfaceC6895e0
    public final InterfaceC9203i getDescriptor() {
        return this.f30044a;
    }

    public final int hashCode() {
        return m15115b().hashCode() + (m15114a().hashCode() * 31);
    }

    public final String toString() {
        EnumC5861y enumC5861y;
        StringBuilder sb2 = new StringBuilder();
        int i11 = AbstractC6963y1.f30039a[this.f30044a.mo18457G().ordinal()];
        if (i11 == 1) {
            enumC5861y = EnumC5861y.INVARIANT;
        } else if (i11 == 2) {
            enumC5861y = EnumC5861y.f26365IN;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            enumC5861y = EnumC5861y.OUT;
        }
        int i12 = AbstractC6420y.f28158a[enumC5861y.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                sb2.append("in ");
            } else {
                if (i12 != 3) {
                    throw new C0436e0(7);
                }
                sb2.append("out ");
            }
        }
        sb2.append(m15115b());
        return sb2.toString();
    }
}
