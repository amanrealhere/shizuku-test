package p382q0;

import androidx.fragment.app.C0436e0;
import p273l0.AbstractC6473e;
import p273l0.C6470b;
import p273l0.C6472d;
import p299m1.AbstractC7044d0;
import p299m1.InterfaceC7052h0;
import p437s0.EnumC9374m;
import p450t0.C9620a2;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.t1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8445t1 {

    /* JADX INFO: renamed from: a */
    public static final C9620a2 f35826a = new C9620a2(C8384e0.f35528Q);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7052h0 m17524a(EnumC9374m enumC9374m, C9663o c9663o) {
        C8437r1 c8437r1 = (C8437r1) c9663o.m18866k(f35826a);
        switch (AbstractC8441s1.f35816a[enumC9374m.ordinal()]) {
            case 1:
                return c8437r1.f35796e;
            case 2:
                return m17525b(c8437r1.f35796e);
            case 3:
                return c8437r1.f35792a;
            case 4:
                return m17525b(c8437r1.f35792a);
            case 5:
                return AbstractC6473e.f28281a;
            case 6:
                return c8437r1.f35795d;
            case 7:
                float f11 = (float) 0.0d;
                return C6472d.m14375b(c8437r1.f35795d, new C6470b(f11), null, null, new C6470b(f11), 6);
            case 8:
                return m17525b(c8437r1.f35795d);
            case 9:
                return c8437r1.f35794c;
            case 10:
                return AbstractC7044d0.f30154a;
            case 11:
                return c8437r1.f35793b;
            default:
                throw new C0436e0(7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C6472d m17525b(C6472d c6472d) {
        float f11 = (float) 0.0d;
        return C6472d.m14375b(c6472d, null, null, new C6470b(f11), new C6470b(f11), 3);
    }
}
