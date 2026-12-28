package cd;

import bd.InterfaceC1119o;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Field;
import p119ed.AbstractC4227c;
import p193hd.C5412a;
import p610zc.C13111o;

/* JADX INFO: renamed from: cd.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1642f0 extends AbstractC1639e0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC1119o f6598b;

    public C1642f0(InterfaceC1119o interfaceC1119o, C1645g0 c1645g0) {
        super(c1645g0);
        this.f6598b = interfaceC1119o;
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: d */
    public final Object mo3482d() {
        return this.f6598b.mo571b();
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: e */
    public final Object mo3483e(Object obj) {
        return obj;
    }

    @Override // cd.AbstractC1639e0
    /* JADX INFO: renamed from: f */
    public final void mo3484f(Object obj, C5412a c5412a, C1636d0 c1636d0) throws IllegalAccessException {
        Field field = c1636d0.f6589b;
        Object objMo2771b = c1636d0.f6594g.mo2771b(c5412a);
        if (objMo2771b == null && c1636d0.f6595h) {
            return;
        }
        if (c1636d0.f6591d) {
            C1651i0.m3486b(obj, field);
        } else if (c1636d0.f6596i) {
            throw new C13111o(AbstractC2834b.m8492i("Cannot set value of 'static final' ", AbstractC4227c.m11703d(field, false)));
        }
        field.set(obj, objMo2771b);
    }
}
