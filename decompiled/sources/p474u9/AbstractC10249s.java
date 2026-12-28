package p474u9;

import androidx.fragment.app.C0436e0;
import aw.AbstractC0837m0;
import aw.C0803a0;
import aw.C0806b0;
import aw.C0809c0;
import aw.C0812d0;
import aw.C0818f0;
import aw.C0821g0;
import aw.C0824h0;
import aw.C0827i0;
import aw.C0830j0;
import aw.C0833k0;
import aw.C0835l0;
import aw.C0848s;
import aw.C0850t;
import aw.C0852u;
import aw.C0854v;
import aw.C0856w;
import aw.C0858x;
import aw.C0860y;
import aw.C0862z;
import bw.AbstractC1220j;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import pw.C8299e;
import pw.C8302f;
import pw.C8308h;
import pw.EnumC8296d;
import rw.AbstractC9242d;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: u9.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10249s {
    /* JADX INFO: renamed from: a */
    public static final String m19521a(InterfaceC9244f interfaceC9244f, int i11) {
        AbstractC6405j.m14278f(interfaceC9244f, "<this>");
        String strMo18489a = interfaceC9244f.mo18489a(i11);
        return interfaceC9244f.mo18490b(i11) ? AbstractC2834b.m8492i(".", strMo18489a) : strMo18489a;
    }

    /* JADX INFO: renamed from: b */
    public static final C0848s m19522b(C8308h c8308h, InterfaceC9244f strings) {
        AbstractC6405j.m14278f(c8308h, "<this>");
        AbstractC6405j.m14278f(strings, "strings");
        String strM19521a = m19521a(strings, c8308h.f35032c);
        List<C8302f> list = c8308h.f35033d;
        AbstractC6405j.m14277e(list, "getArgumentList(...)");
        ArrayList arrayList = new ArrayList();
        for (C8302f c8302f : list) {
            C8299e c8299e = c8302f.f34987d;
            AbstractC6405j.m14277e(c8299e, "getValue(...)");
            AbstractC0837m0 abstractC0837m0M19523c = m19523c(c8299e, strings);
            Pair pair = abstractC0837m0M19523c != null ? new Pair(strings.getString(c8302f.f34986c), abstractC0837m0M19523c) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new C0848s(strM19521a, AbstractC7313b0.m15645l(arrayList));
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0837m0 m19523c(C8299e c8299e, InterfaceC9244f strings) {
        AbstractC6405j.m14278f(c8299e, "<this>");
        AbstractC6405j.m14278f(strings, "strings");
        if (AbstractC9242d.f38133P.mo337d(c8299e.f34967Y).booleanValue()) {
            EnumC8296d enumC8296d = c8299e.f34971c;
            int i11 = enumC8296d != null ? AbstractC1220j.f5125a[enumC8296d.ordinal()] : -1;
            if (i11 == 1) {
                return new C0827i0((byte) c8299e.f34972d);
            }
            if (i11 == 2) {
                return new C0835l0((short) c8299e.f34972d);
            }
            if (i11 == 3) {
                return new C0830j0((int) c8299e.f34972d);
            }
            if (i11 == 4) {
                return new C0833k0(c8299e.f34972d);
            }
            throw new IllegalStateException(("Cannot read value of unsigned type: " + c8299e.f34971c).toString());
        }
        EnumC8296d enumC8296d2 = c8299e.f34971c;
        switch (enumC8296d2 != null ? AbstractC1220j.f5125a[enumC8296d2.ordinal()] : -1) {
            case -1:
                return null;
            case 0:
            default:
                throw new C0436e0(7);
            case 1:
                return new C0858x((byte) c8299e.f34972d);
            case 2:
                return new C0821g0((short) c8299e.f34972d);
            case 3:
                return new C0809c0((int) c8299e.f34972d);
            case 4:
                return new C0818f0(c8299e.f34972d);
            case 5:
                return new C0860y((char) c8299e.f34972d);
            case 6:
                return new C0806b0(c8299e.f34973e);
            case 7:
                return new C0862z(c8299e.f34974f);
            case 8:
                return new C0856w(c8299e.f34972d != 0);
            case 9:
                return new C0824h0(strings.getString(c8299e.f34975s));
            case 10:
                String strM19521a = m19521a(strings, c8299e.f34961H);
                int i12 = c8299e.f34966X;
                return i12 == 0 ? new C0812d0(strM19521a) : new C0852u(strM19521a, i12);
            case 11:
                return new C0803a0(m19521a(strings, c8299e.f34961H), strings.getString(c8299e.f34962L));
            case 12:
                C8308h c8308h = c8299e.f34963M;
                AbstractC6405j.m14277e(c8308h, "getAnnotation(...)");
                return new C0850t(m19522b(c8308h, strings));
            case 13:
                List<C8299e> list = c8299e.f34964Q;
                AbstractC6405j.m14277e(list, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList();
                for (C8299e c8299e2 : list) {
                    AbstractC6405j.m14275c(c8299e2);
                    AbstractC0837m0 abstractC0837m0M19523c = m19523c(c8299e2, strings);
                    if (abstractC0837m0M19523c != null) {
                        arrayList.add(abstractC0837m0M19523c);
                    }
                }
                return new C0854v(arrayList);
        }
    }
}
