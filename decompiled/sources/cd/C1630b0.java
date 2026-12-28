package cd;

import bd.C1118n;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.EnumC13098e0;

/* JADX INFO: renamed from: cd.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1630b0 extends AbstractC13102g0 {

    /* JADX INFO: renamed from: c */
    public static final C1690x f6580c = new C1690x(1, EnumC13098e0.DOUBLE);

    /* JADX INFO: renamed from: a */
    public final C13107k f6581a;

    /* JADX INFO: renamed from: b */
    public final EnumC13098e0 f6582b;

    public C1630b0(C13107k c13107k, EnumC13098e0 enumC13098e0) {
        this.f6581a = c13107k;
        this.f6582b = enumC13098e0;
    }

    /* JADX INFO: renamed from: e */
    public static Serializable m3479e(C5412a c5412a, EnumC5413b enumC5413b) throws IOException {
        int i11 = AbstractC1627a0.f6576a[enumC5413b.ordinal()];
        if (i11 == 1) {
            c5412a.mo3506a();
            return new ArrayList();
        }
        if (i11 != 2) {
            return null;
        }
        c5412a.mo3508d();
        return new C1118n(true);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        EnumC5413b enumC5413bMo3509g0 = c5412a.mo3509g0();
        Object objM3479e = m3479e(c5412a, enumC5413bMo3509g0);
        if (objM3479e == null) {
            return m3480d(c5412a, enumC5413bMo3509g0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c5412a.mo3522y()) {
                String strMo3504T = objM3479e instanceof Map ? c5412a.mo3504T() : null;
                EnumC5413b enumC5413bMo3509g1 = c5412a.mo3509g0();
                Serializable serializableM3479e = m3479e(c5412a, enumC5413bMo3509g1);
                boolean z9 = serializableM3479e != null;
                if (serializableM3479e == null) {
                    serializableM3479e = m3480d(c5412a, enumC5413bMo3509g1);
                }
                if (objM3479e instanceof List) {
                    ((List) objM3479e).add(serializableM3479e);
                } else {
                    ((Map) objM3479e).put(strMo3504T, serializableM3479e);
                }
                if (z9) {
                    arrayDeque.addLast(objM3479e);
                    objM3479e = serializableM3479e;
                }
            } else {
                if (objM3479e instanceof List) {
                    c5412a.mo3510j();
                } else {
                    c5412a.mo3511l();
                }
                if (arrayDeque.isEmpty()) {
                    return objM3479e;
                }
                objM3479e = arrayDeque.removeLast();
            }
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        if (obj == null) {
            c5414c.mo3536t();
            return;
        }
        AbstractC13102g0 abstractC13102g0M22574g = this.f6581a.m22574g(obj.getClass());
        if (!(abstractC13102g0M22574g instanceof C1630b0)) {
            abstractC13102g0M22574g.mo2772c(c5414c, obj);
        } else {
            c5414c.mo3532e();
            c5414c.mo3534l();
        }
    }

    /* JADX INFO: renamed from: d */
    public final Serializable m3480d(C5412a c5412a, EnumC5413b enumC5413b) throws IOException {
        int i11 = AbstractC1627a0.f6576a[enumC5413b.ordinal()];
        if (i11 == 3) {
            return c5412a.mo3507a0();
        }
        if (i11 == 4) {
            return this.f6582b.mo22563a(c5412a);
        }
        if (i11 == 5) {
            return Boolean.valueOf(c5412a.mo3500J());
        }
        if (i11 == 6) {
            c5412a.mo3505W();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC5413b);
    }
}
