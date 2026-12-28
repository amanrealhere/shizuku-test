package lv;

import java.lang.reflect.Method;
import java.util.Comparator;
import p129ew.C4328o;
import p224iv.InterfaceC5850n;
import p432rv.AbstractC9217p;
import p545x9.AbstractC11726g0;
import p566xx.C12163m;

/* JADX INFO: renamed from: lv.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6906h implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29917a;

    public /* synthetic */ C6906h(int i11) {
        this.f29917a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f29917a) {
            case 0:
                return AbstractC11726g0.m21021b(((Method) obj).getName(), ((Method) obj2).getName());
            case 1:
                return AbstractC11726g0.m21021b(((C6880a1) ((InterfaceC5850n) obj)).getName(), ((C6880a1) ((InterfaceC5850n) obj2)).getName());
            default:
                C12163m c12163m = AbstractC6911i0.f29922a;
                Integer numM18466b = AbstractC9217p.m18466b((C4328o) obj, (C4328o) obj2);
                if (numM18466b != null) {
                    return numM18466b.intValue();
                }
                return 0;
        }
    }
}
