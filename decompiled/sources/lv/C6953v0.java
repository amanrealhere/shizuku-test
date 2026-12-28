package lv;

import bz.C1234h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import p130ex.InterfaceC4354o;
import p359ow.EnumC8053b;
import p532wv.C11524b;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: lv.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6953v0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30008a = 0;

    /* JADX INFO: renamed from: b */
    public final C6959x0 f30009b;

    /* JADX INFO: renamed from: c */
    public final C6956w0 f30010c;

    public C6953v0(C6956w0 c6956w0, C6959x0 c6959x0) {
        this.f30010c = c6956w0;
        this.f30009b = c6959x0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        switch (this.f30008a) {
            case 0:
                C6889c2 c6889c2 = this.f30010c.f30018c;
                KProperty kProperty = C6956w0.f30017g[0];
                C11524b c11524b = (C11524b) c6889c2.invoke();
                if (c11524b != null) {
                    C1234h c1234h = c11524b.f44557b;
                    str = (String) c1234h.f5168h;
                    if (((EnumC8053b) c1234h.f5163c) != EnumC8053b.MULTIFILE_CLASS_PART) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                return this.f30009b.f30026b.getClassLoader().loadClass(AbstractC12172v.m21692m(str, '/', '.'));
            default:
                C6889c2 c6889c3 = this.f30010c.f30019d;
                KProperty kProperty2 = C6956w0.f30017g[1];
                Object objInvoke = c6889c3.invoke();
                AbstractC6405j.m14277e(objInvoke, "getValue(...)");
                return this.f30009b.m15081s((InterfaceC4354o) objInvoke, EnumC6903g0.DECLARED);
        }
    }

    public C6953v0(C6959x0 c6959x0, C6956w0 c6956w0) {
        this.f30009b = c6959x0;
        this.f30010c = c6956w0;
    }
}
