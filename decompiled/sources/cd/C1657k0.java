package cd;

import gd.C5130a;
import java.util.Objects;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;
import p610zc.InterfaceC13110n;
import p610zc.InterfaceC13116t;

/* JADX INFO: renamed from: cd.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1657k0 implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final C5130a f6629a;

    /* JADX INFO: renamed from: b */
    public final boolean f6630b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13116t f6631c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13110n f6632d;

    public C1657k0(Object obj, C5130a c5130a, boolean z9) {
        InterfaceC13116t interfaceC13116t = obj instanceof InterfaceC13116t ? (InterfaceC13116t) obj : null;
        this.f6631c = interfaceC13116t;
        InterfaceC13110n interfaceC13110n = obj instanceof InterfaceC13110n ? (InterfaceC13110n) obj : null;
        this.f6632d = interfaceC13110n;
        if (interfaceC13116t != null || interfaceC13110n != null) {
            this.f6629a = c5130a;
            this.f6630b = z9;
        } else {
            Objects.requireNonNull(obj);
            throw new IllegalArgumentException("Type adapter " + obj.getClass().getName() + " must implement JsonSerializer or JsonDeserializer");
        }
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        C5130a c5130a2 = this.f6629a;
        if (c5130a2 == null) {
            c5130a.getRawType();
            throw null;
        }
        if (!c5130a2.equals(c5130a) && (!this.f6630b || c5130a2.getType() != c5130a.getRawType())) {
            return null;
        }
        return new C1660l0(this.f6631c, this.f6632d, c13107k, c5130a, this, true);
    }
}
