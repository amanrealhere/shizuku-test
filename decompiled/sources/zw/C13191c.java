package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.EnumC8042l;
import p432rv.InterfaceC9182a0;

/* JADX INFO: renamed from: zw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C13191c extends AbstractC13195g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48427b = 1;

    public /* synthetic */ C13191c(Object obj) {
        super(obj);
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        switch (this.f48427b) {
            case 0:
                AbstractC6405j.m14278f(module, "module");
                AbstractC8039i abstractC8039iMo16225e = module.mo16225e();
                abstractC8039iMo16225e.getClass();
                return abstractC8039iMo16225e.m17097s(EnumC8042l.BOOLEAN);
            case 1:
                AbstractC6405j.m14278f(module, "module");
                AbstractC8039i abstractC8039iMo16225e2 = module.mo16225e();
                abstractC8039iMo16225e2.getClass();
                return abstractC8039iMo16225e2.m17097s(EnumC8042l.DOUBLE);
            default:
                AbstractC6405j.m14278f(module, "module");
                AbstractC8039i abstractC8039iMo16225e3 = module.mo16225e();
                abstractC8039iMo16225e3.getClass();
                return abstractC8039iMo16225e3.m17097s(EnumC8042l.FLOAT);
        }
    }

    @Override // zw.AbstractC13195g
    public String toString() {
        switch (this.f48427b) {
            case 1:
                return ((Number) this.f48430a).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) this.f48430a).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public C13191c(double d11) {
        super(Double.valueOf(d11));
    }

    public C13191c(float f11) {
        super(Float.valueOf(f11));
    }
}
