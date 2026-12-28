package cd;

import bd.AbstractC1112h;
import gd.C5130a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.InterfaceC13104h0;

/* JADX INFO: renamed from: cd.a */
/* JADX INFO: loaded from: classes.dex */
public class C1626a implements InterfaceC13104h0 {
    @Override // p610zc.InterfaceC13104h0
    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 mo2773a(C13107k c13107k, C5130a c5130a) {
        Type type = c5130a.getType();
        boolean z9 = type instanceof GenericArrayType;
        if (!z9 && (!(type instanceof Class) || !((Class) type).isArray())) {
            return null;
        }
        Type genericComponentType = z9 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
        return new C1629b(c13107k, c13107k.m22573f(C5130a.get(genericComponentType)), AbstractC1112h.m2781g(genericComponentType));
    }
}
