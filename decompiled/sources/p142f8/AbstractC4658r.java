package p142f8;

import java.util.ArrayList;
import p143f9.C4679l;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;
import p214i8.C5662a;
import p498v7.C10703i;
import p576y7.C12287l;

/* JADX INFO: renamed from: f8.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4658r {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22842a = C4679l.m12128I("k");

    /* JADX INFO: renamed from: a */
    public static ArrayList m12106a(AbstractC5092b abstractC5092b, C10703i c10703i, float f11, InterfaceC4647g0 interfaceC4647g0, boolean z9) {
        AbstractC5092b abstractC5092b2;
        C10703i c10703i2;
        float f12;
        InterfaceC4647g0 interfaceC4647g1;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (abstractC5092b.mo12565y() == EnumC5091a.STRING) {
            c10703i.m20026a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC5092b.mo12556d();
        while (abstractC5092b.mo12560l()) {
            if (abstractC5092b.mo12551F(f22842a) != 0) {
                abstractC5092b.mo12553L();
            } else if (abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY) {
                abstractC5092b.mo12555a();
                if (abstractC5092b.mo12565y() == EnumC5091a.NUMBER) {
                    AbstractC5092b abstractC5092b3 = abstractC5092b;
                    C10703i c10703i3 = c10703i;
                    float f13 = f11;
                    InterfaceC4647g0 interfaceC4647g2 = interfaceC4647g0;
                    boolean z12 = z9;
                    C5662a c5662aM12105b = AbstractC4657q.m12105b(abstractC5092b3, c10703i3, f13, interfaceC4647g2, false, z12);
                    abstractC5092b2 = abstractC5092b3;
                    c10703i2 = c10703i3;
                    f12 = f13;
                    interfaceC4647g1 = interfaceC4647g2;
                    z11 = z12;
                    arrayList.add(c5662aM12105b);
                } else {
                    abstractC5092b2 = abstractC5092b;
                    c10703i2 = c10703i;
                    f12 = f11;
                    interfaceC4647g1 = interfaceC4647g0;
                    z11 = z9;
                    while (abstractC5092b2.mo12560l()) {
                        arrayList.add(AbstractC4657q.m12105b(abstractC5092b2, c10703i2, f12, interfaceC4647g1, true, z11));
                    }
                }
                abstractC5092b2.mo12557e();
                abstractC5092b = abstractC5092b2;
                c10703i = c10703i2;
                f11 = f12;
                interfaceC4647g0 = interfaceC4647g1;
                z9 = z11;
            } else {
                AbstractC5092b abstractC5092b4 = abstractC5092b;
                arrayList.add(AbstractC4657q.m12105b(abstractC5092b4, c10703i, f11, interfaceC4647g0, false, z9));
                abstractC5092b = abstractC5092b4;
            }
        }
        abstractC5092b.mo12558h();
        m12107b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m12107b(ArrayList arrayList) {
        int i11;
        Object obj;
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            C5662a c5662a = (C5662a) arrayList.get(i12);
            i12++;
            C5662a c5662a2 = (C5662a) arrayList.get(i12);
            c5662a.f25776h = Float.valueOf(c5662a2.f25775g);
            if (c5662a.f25771c == null && (obj = c5662a2.f25770b) != null) {
                c5662a.f25771c = obj;
                if (c5662a instanceof C12287l) {
                    ((C12287l) c5662a).m21826d();
                }
            }
        }
        C5662a c5662a3 = (C5662a) arrayList.get(i11);
        if ((c5662a3.f25770b == null || c5662a3.f25771c == null) && arrayList.size() > 1) {
            arrayList.remove(c5662a3);
        }
    }
}
