package cd;

import gd.C5130a;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1649h1 implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Class f6614a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Class f6615b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC13102g0 f6616c;

    public C1649h1(Class cls, Class cls2, AbstractC13102g0 abstractC13102g0) {
        this.f6614a = cls;
        this.f6615b = cls2;
        this.f6616c = abstractC13102g0;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Class rawType = c5130a.getRawType();
        if (rawType == this.f6614a || rawType == this.f6615b) {
            return this.f6616c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f6615b.getName() + "+" + this.f6614a.getName() + ",adapter=" + this.f6616c + "]";
    }
}
