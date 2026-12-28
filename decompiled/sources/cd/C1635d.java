package cd;

import bd.AbstractC1112h;
import gd.C5130a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;
import p016an.C0275a;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1635d implements InterfaceC13104h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6586a;

    /* JADX INFO: renamed from: b */
    public final C0275a f6587b;

    public /* synthetic */ C1635d(C0275a c0275a, int i11) {
        this.f6586a = i11;
        this.f6587b = c0275a;
    }

    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Type[] actualTypeArguments;
        switch (this.f6586a) {
            case 0:
                Type type = c5130a.getType();
                Class rawType = c5130a.getRawType();
                if (!Collection.class.isAssignableFrom(rawType)) {
                    return null;
                }
                Type typeM2782h = AbstractC1112h.m2782h(type, rawType, Collection.class);
                Type type2 = typeM2782h instanceof ParameterizedType ? ((ParameterizedType) typeM2782h).getActualTypeArguments()[0] : Object.class;
                return new C1632c(0, this.f6587b.m586i(c5130a, false), new C1662m(c13107k, c13107k.m22573f(C5130a.get(type2)), type2, 2));
            default:
                Type type3 = c5130a.getType();
                Class rawType2 = c5130a.getRawType();
                if (!Map.class.isAssignableFrom(rawType2)) {
                    return null;
                }
                if (Properties.class.isAssignableFrom(rawType2)) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    Type typeM2782h2 = AbstractC1112h.m2782h(type3, rawType2, Map.class);
                    actualTypeArguments = typeM2782h2 instanceof ParameterizedType ? ((ParameterizedType) typeM2782h2).getActualTypeArguments() : new Type[]{Object.class, Object.class};
                }
                Type type4 = actualTypeArguments[0];
                Type type5 = actualTypeArguments[1];
                return new C1662m(this, new C1662m(c13107k, (type4 == Boolean.TYPE || type4 == Boolean.class) ? AbstractC1679r1.f6676c : c13107k.m22573f(C5130a.get(type4)), type4, 2), new C1662m(c13107k, c13107k.m22573f(C5130a.get(type5)), type5, 2), this.f6587b.m586i(c5130a, false));
        }
    }
}
