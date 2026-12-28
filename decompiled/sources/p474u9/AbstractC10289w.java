package p474u9;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p041c1.AbstractC1327l;
import p041c1.AbstractC1329n;
import p041c1.C1316a;
import p041c1.C1317b;
import p041c1.InterfaceC1325j;
import p041c1.InterfaceC1328m;
import p450t0.C9629d;
import p450t0.C9654l;
import p450t0.C9663o;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: u9.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10289w {
    /* JADX INFO: renamed from: a */
    public static final String m19552a(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* JADX INFO: renamed from: b */
    public static final Object m19553b(Object[] objArr, InterfaceC1328m interfaceC1328m, Function0 function0, C9663o c9663o, int i11, int i12) {
        Object[] objArr2;
        Object obj;
        Object objMo3041c;
        if ((i12 & 2) != 0) {
            interfaceC1328m = AbstractC1329n.f5463a;
        }
        InterfaceC1328m interfaceC1328m2 = interfaceC1328m;
        int i13 = c9663o.f39893P;
        AbstractC12524md.m22040a(36);
        String string = Integer.toString(i13, 36);
        AbstractC6405j.m14277e(string, "toString(this, checkRadix(radix))");
        AbstractC6405j.m14276d(interfaceC1328m2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        InterfaceC1325j interfaceC1325j = (InterfaceC1325j) c9663o.m18866k(AbstractC1327l.f5462a);
        Object objM18834G = c9663o.m18834G();
        Object obj2 = C9654l.f39858a;
        if (objM18834G == obj2) {
            Object objMo2212a = (interfaceC1325j == null || (objMo3041c = interfaceC1325j.mo3041c(string)) == null) ? null : interfaceC1328m2.mo2212a(objMo3041c);
            if (objMo2212a == null) {
                objMo2212a = function0.invoke();
            }
            objArr2 = objArr;
            Object c1317b = new C1317b(interfaceC1328m2, interfaceC1325j, string, objMo2212a, objArr2);
            c9663o.m18852Z(c1317b);
            objM18834G = c1317b;
        } else {
            objArr2 = objArr;
        }
        C1317b c1317b2 = (C1317b) objM18834G;
        Object objInvoke = Arrays.equals(objArr2, c1317b2.f5437e) ? c1317b2.f5436d : null;
        if (objInvoke == null) {
            objInvoke = function0.invoke();
        }
        boolean zM18863h = c9663o.m18863h(c1317b2) | c9663o.m18863h(interfaceC1328m2) | c9663o.m18863h(interfaceC1325j) | c9663o.m18861f(string) | c9663o.m18863h(objInvoke) | c9663o.m18863h(objArr2);
        Object objM18834G2 = c9663o.m18834G();
        if (zM18863h || objM18834G2 == obj2) {
            Object[] objArr3 = objArr2;
            obj = objInvoke;
            Object c1316a = new C1316a(c1317b2, interfaceC1328m2, interfaceC1325j, string, obj, objArr3);
            c9663o.m18852Z(c1316a);
            objM18834G2 = c1316a;
        } else {
            obj = objInvoke;
        }
        C9629d.m18764e((Function0) objM18834G2, c9663o);
        return obj;
    }
}
