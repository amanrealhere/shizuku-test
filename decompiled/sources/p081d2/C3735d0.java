package p081d2;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p042c2.C1433h0;
import p208i2.C5616m;
import p295lx.AbstractC7022x;
import p403qr.InterfaceC8662r1;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: d2.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3735d0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19958b;

    public /* synthetic */ C3735d0(int i11, Object obj) {
        this.f19957a = i11;
        this.f19958b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19957a) {
            case 0:
                int iCompare = ((Comparator) this.f19958b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return C1433h0.f5738A2.compare(((C5616m) obj).f25624c, ((C5616m) obj2).f25624c);
            case 1:
                int iCompare2 = ((C3735d0) this.f19958b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : AbstractC11726g0.m21021b(Integer.valueOf(((C5616m) obj).f25628g), Integer.valueOf(((C5616m) obj2).f25628g));
            case 2:
                AbstractC7022x abstractC7022x = (AbstractC7022x) obj;
                Function1 function1 = (Function1) this.f19958b;
                AbstractC6405j.m14275c(abstractC7022x);
                String string = function1.invoke(abstractC7022x).toString();
                AbstractC7022x abstractC7022x2 = (AbstractC7022x) obj2;
                AbstractC6405j.m14275c(abstractC7022x2);
                return AbstractC11726g0.m21021b(string, function1.invoke(abstractC7022x2).toString());
            default:
                InterfaceC8662r1 interfaceC8662r1 = (InterfaceC8662r1) this.f19958b;
                int iMo17770e = interfaceC8662r1.mo17770e(obj) - interfaceC8662r1.mo17770e(obj2);
                return iMo17770e != 0 ? iMo17770e : obj.getClass().getName().compareTo(obj2.getClass().getName());
        }
    }

    public C3735d0(Comparator comparator) {
        this.f19957a = 0;
        this.f19958b = comparator;
    }
}
