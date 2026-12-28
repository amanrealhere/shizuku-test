package p081d2;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.C0436e0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import p003a2.AbstractC0015b1;
import p003a2.InterfaceC0052r;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1433h0;
import p042c2.InterfaceC1447m;
import p080d1.InterfaceC3710p;
import p135f1.AbstractC4518k;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5617n;
import p208i2.C5619p;
import p208i2.C5622s;
import p256k2.C6312z;
import p274l1.AbstractC6516a;
import p274l1.C6517b;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7044d0;
import p299m1.C7051h;
import p299m1.C7072x;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7042c0;
import p450t0.C9664o0;
import p494v2.EnumC10649j;
import p522w9.AbstractC11149ka;
import p600z.AbstractC12943j;
import p600z.C12949p;

/* JADX INFO: renamed from: d2.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3763k0 implements InterfaceC3817y1 {

    /* JADX INFO: renamed from: a */
    public static final Class[] f20050a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: b */
    public static final C6519d f20051b = new C6519d(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX INFO: renamed from: f */
    public static final boolean m11088f(C5616m c5616m) {
        return !c5616m.m13132i().f25615a.containsKey(C5619p.f25656i);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m11089g(C5616m c5616m) {
        return c5616m.f25624c.f5757j2 == EnumC10649j.Rtl;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m11090h(Object obj) {
        if (obj instanceof InterfaceC3710p) {
            InterfaceC3710p interfaceC3710p = (InterfaceC3710p) obj;
            if (interfaceC3710p.mo10983a() == C9664o0.f39921c || interfaceC3710p.mo10983a() == C9664o0.f39924f || interfaceC3710p.mo10983a() == C9664o0.f39922d) {
                Object value = interfaceC3710p.getValue();
                if (value == null) {
                    return true;
                }
                return m11090h(value);
            }
        } else {
            if ((obj instanceof InterfaceC6856e) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i11 = 0; i11 < 7; i11++) {
                if (f20050a[i11].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final C12949p m11091i(C5617n c5617n) {
        C5616m c5616mM13139a = c5617n.m13139a();
        C12949p c12949p = AbstractC12943j.f47865a;
        C12949p c12949p2 = new C12949p();
        C1433h0 c1433h0 = c5616mM13139a.f25624c;
        if (c1433h0.m3151F() && c1433h0.m3150E()) {
            C6519d c6519dM13129e = c5616mM13139a.m13129e();
            m11092j(new Region(Math.round(c6519dM13129e.f28598a), Math.round(c6519dM13129e.f28599b), Math.round(c6519dM13129e.f28600c), Math.round(c6519dM13129e.f28601d)), c5616mM13139a, c12949p2, c5616mM13139a, new Region());
        }
        return c12949p2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d3 A[EDGE_INSN: B:43:0x00d3->B:46:0x00e9 BREAK  A[LOOP:1: B:40:0x00c8->B:44:0x00d6]] */
    /* JADX INFO: renamed from: j */
    public static final void m11092j(Region region, C5616m c5616m, C12949p c12949p, C5616m c5616m2, Region region2) {
        C6519d c6519d;
        C1433h0 c1433h0;
        InterfaceC1447m interfaceC1447mM20440b;
        int i11 = c5616m.f25628g;
        C1433h0 c1433h1 = c5616m2.f25624c;
        int i12 = c5616m2.f25628g;
        boolean z9 = (c1433h1.m3151F() && c1433h1.m3150E()) ? false : true;
        if (!region.isEmpty() || i12 == i11) {
            if (!z9 || c5616m2.f25626e) {
                InterfaceC1447m interfaceC1447m = c5616m2.f25622a;
                C5612i c5612i = c5616m2.f25625d;
                if (c5612i.f25616b && (interfaceC1447mM20440b = AbstractC11149ka.m20440b(c1433h1)) != null) {
                    interfaceC1447m = interfaceC1447mM20440b;
                }
                AbstractC4518k abstractC4518k = ((AbstractC4518k) interfaceC1447m).f22174a;
                Object obj = c5612i.f25615a.get(AbstractC5611h.f25590b);
                if (obj == null) {
                    obj = null;
                }
                boolean z11 = obj != null;
                if (!abstractC4518k.f22174a.f22173Y) {
                    c6519d = C6519d.f28597e;
                    break;
                }
                if (z11) {
                    AbstractC1440j1 abstractC1440j1M3135t = AbstractC1426f.m3135t(abstractC4518k, 8);
                    if (!abstractC1440j1M3135t.mo3073B0().f22173Y) {
                        c6519d = C6519d.f28597e;
                        break;
                    }
                    InterfaceC0052r interfaceC0052rM62f = AbstractC0015b1.m62f(abstractC1440j1M3135t);
                    C6517b c6517b = abstractC1440j1M3135t.f5824q2;
                    if (c6517b == null) {
                        c6517b = new C6517b();
                        c6517b.f28592a = 0.0f;
                        c6517b.f28593b = 0.0f;
                        c6517b.f28594c = 0.0f;
                        c6517b.f28595d = 0.0f;
                        abstractC1440j1M3135t.f5824q2 = c6517b;
                    }
                    long jM3241r0 = abstractC1440j1M3135t.m3241r0(abstractC1440j1M3135t.m3210A0());
                    c6517b.f28592a = -C6521f.m14539d(jM3241r0);
                    c6517b.f28593b = -C6521f.m14537b(jM3241r0);
                    c6517b.f28594c = C6521f.m14539d(jM3241r0) + abstractC1440j1M3135t.m132W();
                    c6517b.f28595d = C6521f.m14537b(jM3241r0) + ((int) (abstractC1440j1M3135t.f106c & SeslTokenColorPrimitives.basic_token_gray_white));
                    while (true) {
                        if (abstractC1440j1M3135t == interfaceC0052rM62f) {
                            c6519d = new C6519d(c6517b.f28592a, c6517b.f28593b, c6517b.f28594c, c6517b.f28595d);
                            break;
                        }
                        abstractC1440j1M3135t.m3224Q0(c6517b, false, true);
                        if (c6517b.m14518b()) {
                            c6519d = C6519d.f28597e;
                            break;
                        } else {
                            abstractC1440j1M3135t = abstractC1440j1M3135t.f5814Z;
                            AbstractC6405j.m14275c(abstractC1440j1M3135t);
                        }
                    }
                } else {
                    AbstractC1440j1 abstractC1440j1M3135t2 = AbstractC1426f.m3135t(abstractC4518k, 8);
                    c6519d = AbstractC0015b1.m62f(abstractC1440j1M3135t2).mo86f(abstractC1440j1M3135t2, true);
                }
                int iRound = Math.round(c6519d.f28598a);
                int iRound2 = Math.round(c6519d.f28599b);
                int iRound3 = Math.round(c6519d.f28600c);
                int iRound4 = Math.round(c6519d.f28601d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i12 == i11) {
                    i12 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c5616m2.f25626e) {
                        C5616m c5616mM13133j = c5616m2.m13133j();
                        C6519d c6519dM13129e = (c5616mM13133j == null || (c1433h0 = c5616mM13133j.f25624c) == null || !c1433h0.m3151F()) ? f20051b : c5616mM13133j.m13129e();
                        c12949p.m22456g(i12, new C3804u1(c5616m2, new Rect(Math.round(c6519dM13129e.f28598a), Math.round(c6519dM13129e.f28599b), Math.round(c6519dM13129e.f28600c), Math.round(c6519dM13129e.f28601d))));
                        return;
                    } else {
                        if (i12 == -1) {
                            c12949p.m22456g(i12, new C3804u1(c5616m2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c12949p.m22456g(i12, new C3804u1(c5616m2, region2.getBounds()));
                List listM13124h = C5616m.m13124h(c5616m2, 4);
                for (int size = listM13124h.size() - 1; -1 < size; size--) {
                    m11092j(region, c5616m, c12949p, (C5616m) listM13124h.get(size), region2);
                }
                if (m11095m(c5616m2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final C6312z m11093k(C5612i c5612i) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        Object obj = c5612i.f25615a.get(AbstractC5611h.f25589a);
        if (obj == null) {
            obj = null;
        }
        C5604a c5604a = (C5604a) obj;
        if (c5604a == null || (function1 = (Function1) c5604a.f25577b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (C6312z) arrayList.get(0);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m11094l(float[] fArr, float[] fArr2) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = fArr[3];
        float f15 = fArr[4];
        float f16 = fArr[5];
        float f17 = fArr[6];
        float f18 = fArr[7];
        float f19 = fArr[8];
        float f21 = fArr[9];
        float f22 = fArr[10];
        float f23 = fArr[11];
        float f24 = fArr[12];
        float f25 = fArr[13];
        float f26 = fArr[14];
        float f27 = fArr[15];
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f11 * f17) - (f13 * f15);
        float f31 = (f11 * f18) - (f14 * f15);
        float f32 = (f12 * f17) - (f13 * f16);
        float f33 = (f12 * f18) - (f14 * f16);
        float f34 = (f13 * f18) - (f14 * f17);
        float f35 = (f19 * f25) - (f21 * f24);
        float f36 = (f19 * f26) - (f22 * f24);
        float f37 = (f19 * f27) - (f23 * f24);
        float f38 = (f21 * f26) - (f22 * f25);
        float f39 = (f21 * f27) - (f23 * f25);
        float f41 = (f22 * f27) - (f23 * f26);
        float f42 = (f34 * f35) + (((f32 * f37) + ((f31 * f38) + ((f28 * f41) - (f29 * f39)))) - (f33 * f36));
        if (f42 == 0.0f) {
            return false;
        }
        float f43 = 1.0f / f42;
        fArr2[0] = ((f18 * f38) + ((f16 * f41) - (f17 * f39))) * f43;
        fArr2[1] = (((f13 * f39) + ((-f12) * f41)) - (f14 * f38)) * f43;
        fArr2[2] = ((f27 * f32) + ((f25 * f34) - (f26 * f33))) * f43;
        fArr2[3] = (((f22 * f33) + ((-f21) * f34)) - (f23 * f32)) * f43;
        float f44 = -f15;
        fArr2[4] = (((f17 * f37) + (f44 * f41)) - (f18 * f36)) * f43;
        fArr2[5] = ((f14 * f36) + ((f41 * f11) - (f13 * f37))) * f43;
        float f45 = -f24;
        fArr2[6] = (((f26 * f31) + (f45 * f34)) - (f27 * f29)) * f43;
        fArr2[7] = ((f23 * f29) + ((f34 * f19) - (f22 * f31))) * f43;
        fArr2[8] = ((f18 * f35) + ((f15 * f39) - (f16 * f37))) * f43;
        fArr2[9] = (((f37 * f12) + ((-f11) * f39)) - (f14 * f35)) * f43;
        fArr2[10] = ((f27 * f28) + ((f24 * f33) - (f25 * f31))) * f43;
        fArr2[11] = (((f31 * f21) + ((-f19) * f33)) - (f23 * f28)) * f43;
        fArr2[12] = (((f16 * f36) + (f44 * f38)) - (f17 * f35)) * f43;
        fArr2[13] = ((f13 * f35) + ((f11 * f38) - (f12 * f36))) * f43;
        fArr2[14] = (((f25 * f29) + (f45 * f32)) - (f26 * f28)) * f43;
        fArr2[15] = ((f22 * f28) + ((f19 * f32) - (f21 * f29))) * f43;
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m11095m(C5616m c5616m) {
        if (!m11098p(c5616m)) {
            return false;
        }
        C5612i c5612i = c5616m.f25625d;
        if (c5612i.f25616b) {
            return true;
        }
        Set setKeySet = c5612i.f25615a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (((C5622s) it.next()).f25678c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m11096n(AbstractC7038a0 abstractC7038a0, float f11, float f12) {
        if (abstractC7038a0 instanceof C7073y) {
            C6519d c6519d = ((C7073y) abstractC7038a0).f30221a;
            return c6519d.f28598a <= f11 && f11 < c6519d.f28600c && c6519d.f28599b <= f12 && f12 < c6519d.f28601d;
        }
        if (!(abstractC7038a0 instanceof C7074z)) {
            if (abstractC7038a0 instanceof C7072x) {
                return m11097o(((C7072x) abstractC7038a0).f30220a, f11, f12);
            }
            throw new C0436e0(7);
        }
        C6520e c6520e = ((C7074z) abstractC7038a0).f30222a;
        float f13 = c6520e.f28602a;
        long j11 = c6520e.f28607f;
        long j12 = c6520e.f28609h;
        long j13 = c6520e.f28608g;
        float f14 = c6520e.f28605d;
        float f15 = c6520e.f28603b;
        float f16 = c6520e.f28604c;
        long j14 = c6520e.f28606e;
        if (f11 < f13 || f11 >= f16 || f12 < f15 || f12 >= f14) {
            return false;
        }
        if (AbstractC6516a.m14514b(j11) + AbstractC6516a.m14514b(j14) <= c6520e.m14535b()) {
            if (AbstractC6516a.m14514b(j13) + AbstractC6516a.m14514b(j12) <= c6520e.m14535b()) {
                if (AbstractC6516a.m14515c(j12) + AbstractC6516a.m14515c(j14) <= c6520e.m14534a()) {
                    if (AbstractC6516a.m14515c(j13) + AbstractC6516a.m14515c(j11) <= c6520e.m14534a()) {
                        float fM14514b = AbstractC6516a.m14514b(j14) + f13;
                        float fM14515c = AbstractC6516a.m14515c(j14) + f15;
                        float fM14514b2 = f16 - AbstractC6516a.m14514b(j11);
                        float fM14515c2 = AbstractC6516a.m14515c(j11) + f15;
                        float fM14514b3 = f16 - AbstractC6516a.m14514b(j13);
                        float fM14515c3 = f14 - AbstractC6516a.m14515c(j13);
                        float fM14515c4 = f14 - AbstractC6516a.m14515c(j12);
                        float fM14514b4 = AbstractC6516a.m14514b(j12) + f13;
                        if (f11 < fM14514b && f12 < fM14515c) {
                            return m11099q(f11, f12, c6520e.f28606e, fM14514b, fM14515c);
                        }
                        if (f11 < fM14514b4 && f12 > fM14515c4) {
                            return m11099q(f11, f12, c6520e.f28609h, fM14514b4, fM14515c4);
                        }
                        if (f11 > fM14514b2 && f12 < fM14515c2) {
                            return m11099q(f11, f12, c6520e.f28607f, fM14514b2, fM14515c2);
                        }
                        if (f11 <= fM14514b3 || f12 <= fM14515c3) {
                            return true;
                        }
                        return m11099q(f11, f12, c6520e.f28608g, fM14514b3, fM14515c3);
                    }
                }
            }
        }
        C7051h c7051hM15267f = AbstractC7044d0.m15267f();
        InterfaceC7042c0.m15260b(c7051hM15267f, c6520e);
        return m11097o(c7051hM15267f, f11, f12);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m11097o(InterfaceC7042c0 interfaceC7042c0, float f11, float f12) {
        C6519d c6519d = new C6519d(f11 - 0.005f, f12 - 0.005f, f11 + 0.005f, f12 + 0.005f);
        C7051h c7051hM15267f = AbstractC7044d0.m15267f();
        InterfaceC7042c0.m15259a(c7051hM15267f, c6519d);
        C7051h c7051hM15267f2 = AbstractC7044d0.m15267f();
        c7051hM15267f2.m15292c(interfaceC7042c0, c7051hM15267f, 1);
        boolean zIsEmpty = c7051hM15267f2.f30180a.isEmpty();
        c7051hM15267f2.m15293d();
        c7051hM15267f.m15293d();
        return !zIsEmpty;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m11098p(C5616m c5616m) {
        AbstractC1440j1 abstractC1440j1M13127c = c5616m.m13127c();
        if (!(abstractC1440j1M13127c != null ? abstractC1440j1M13127c.m3217I0() : false)) {
            if (!c5616m.f25625d.f25615a.containsKey(C5619p.f25660m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m11099q(float f11, float f12, long j11, float f13, float f14) {
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float fM14514b = AbstractC6516a.m14514b(j11);
        float fM14515c = AbstractC6516a.m14515c(j11);
        return ((f16 * f16) / (fM14515c * fM14515c)) + ((f15 * f15) / (fM14514b * fM14514b)) <= 1.0f;
    }

    /* JADX INFO: renamed from: r */
    public static final void m11100r(C3816y0 c3816y0, int i11) {
        Object next;
        Iterator<T> it = c3816y0.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C1433h0) ((Map.Entry) next).getKey()).f5750b != i11);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && entry.getValue() != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: s */
    public static final String m11101s(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* JADX INFO: renamed from: t */
    public static final String m11102t(int i11) {
        if (i11 == 0) {
            return "android.widget.Button";
        }
        if (i11 == 1) {
            return "android.widget.CheckBox";
        }
        if (i11 == 3) {
            return "android.widget.RadioButton";
        }
        if (i11 == 5) {
            return "android.widget.ImageView";
        }
        if (i11 == 6) {
            return "android.widget.Spinner";
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static void m11103u(View view) {
        try {
            if (!C3733c2.f19936n2) {
                C3733c2.f19936n2 = true;
                C3733c2.f19934l2 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                C3733c2.f19935m2 = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                Method method = C3733c2.f19934l2;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = C3733c2.f19935m2;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = C3733c2.f19935m2;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = C3733c2.f19934l2;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            C3733c2.f19937o2 = true;
        }
    }
}
