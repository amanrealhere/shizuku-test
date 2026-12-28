package cd;

import gd.C5130a;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1646g1 implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6605b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC13102g0 f6606c;

    public /* synthetic */ C1646g1(int i11, Object obj, AbstractC13102g0 abstractC13102g0) {
        this.f6604a = i11;
        this.f6605b = obj;
        this.f6606c = abstractC13102g0;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        switch (this.f6604a) {
            case 0:
                if (c5130a.getRawType() == ((Class) this.f6605b)) {
                    return this.f6606c;
                }
                return null;
            case 1:
                Class<?> rawType = c5130a.getRawType();
                if (((Class) this.f6605b).isAssignableFrom(rawType)) {
                    return new C1632c(this, rawType);
                }
                return null;
            default:
                if (c5130a.equals((C5130a) this.f6605b)) {
                    return this.f6606c;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f6604a) {
            case 0:
                return "Factory[type=" + ((Class) this.f6605b).getName() + ",adapter=" + this.f6606c + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.f6605b).getName() + ",adapter=" + this.f6606c + "]";
            default:
                return super.toString();
        }
    }
}
