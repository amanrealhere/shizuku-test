package androidx.fragment.app;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.InterfaceC0537g1;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import md.C7247b;
import p004a3.AbstractC0073a;
import p039c.C1248j;
import p039c.C1264z;
import p039c.InterfaceC1237b;
import p039c.InterfaceC1238b0;
import p044c4.InterfaceC1530a;
import p083d4.InterfaceC3876g;
import p085d6.C3939e;
import p085d6.InterfaceC3941g;
import p133f.C4451h;
import p133f.InterfaceC4452i;
import p232j3.C6026c;
import p232j3.C6034k;
import p232j3.InterfaceC6032i;
import p232j3.InterfaceC6033j;
import p257k3.InterfaceC6319c;
import p257k3.InterfaceC6320d;
import p454t4.AbstractC9718d;
import p474u9.AbstractC10177l0;
import p499v8.C10725d;
import p541x4.C11611a;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: androidx.fragment.app.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0441f1 {

    /* JADX INFO: renamed from: A */
    public final C0512y0 f1854A;

    /* JADX INFO: renamed from: B */
    public final C7247b f1855B;

    /* JADX INFO: renamed from: C */
    public C4451h f1856C;

    /* JADX INFO: renamed from: D */
    public C4451h f1857D;

    /* JADX INFO: renamed from: E */
    public C4451h f1858E;

    /* JADX INFO: renamed from: F */
    public ArrayDeque f1859F;

    /* JADX INFO: renamed from: G */
    public boolean f1860G;

    /* JADX INFO: renamed from: H */
    public boolean f1861H;

    /* JADX INFO: renamed from: I */
    public boolean f1862I;

    /* JADX INFO: renamed from: J */
    public boolean f1863J;

    /* JADX INFO: renamed from: K */
    public boolean f1864K;

    /* JADX INFO: renamed from: L */
    public ArrayList f1865L;

    /* JADX INFO: renamed from: M */
    public ArrayList f1866M;

    /* JADX INFO: renamed from: N */
    public ArrayList f1867N;

    /* JADX INFO: renamed from: O */
    public C0457j1 f1868O;

    /* JADX INFO: renamed from: P */
    public final RunnableC0483q f1869P;

    /* JADX INFO: renamed from: b */
    public boolean f1871b;

    /* JADX INFO: renamed from: e */
    public ArrayList f1874e;

    /* JADX INFO: renamed from: g */
    public C1264z f1876g;

    /* JADX INFO: renamed from: n */
    public final ArrayList f1883n;

    /* JADX INFO: renamed from: o */
    public final C0496t0 f1884o;

    /* JADX INFO: renamed from: p */
    public final CopyOnWriteArrayList f1885p;

    /* JADX INFO: renamed from: q */
    public final C0500u0 f1886q;

    /* JADX INFO: renamed from: r */
    public final C0500u0 f1887r;

    /* JADX INFO: renamed from: s */
    public final C0500u0 f1888s;

    /* JADX INFO: renamed from: t */
    public final C0500u0 f1889t;

    /* JADX INFO: renamed from: u */
    public final C0509x0 f1890u;

    /* JADX INFO: renamed from: v */
    public int f1891v;

    /* JADX INFO: renamed from: w */
    public AbstractC0484q0 f1892w;

    /* JADX INFO: renamed from: x */
    public AbstractC0476o0 f1893x;

    /* JADX INFO: renamed from: y */
    public Fragment f1894y;

    /* JADX INFO: renamed from: z */
    public Fragment f1895z;

    /* JADX INFO: renamed from: a */
    public final ArrayList f1870a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final C0481p1 f1872c = new C0481p1();

    /* JADX INFO: renamed from: d */
    public ArrayList f1873d = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final LayoutInflaterFactory2C0492s0 f1875f = new LayoutInflaterFactory2C0492s0(this);

    /* JADX INFO: renamed from: h */
    public C0419a f1877h = null;

    /* JADX INFO: renamed from: i */
    public boolean f1878i = false;

    /* JADX INFO: renamed from: j */
    public final C0506w0 f1879j = new C0506w0(this);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f1880k = new AtomicInteger();

    /* JADX INFO: renamed from: l */
    public final Map f1881l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m */
    public final Map f1882m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.u0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.u0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.fragment.app.u0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.fragment.app.u0] */
    public AbstractC0441f1() {
        Collections.synchronizedMap(new HashMap());
        this.f1883n = new ArrayList();
        this.f1884o = new C0496t0(this);
        this.f1885p = new CopyOnWriteArrayList();
        final int i11 = 0;
        this.f1886q = new InterfaceC1530a(this) { // from class: androidx.fragment.app.u0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC0441f1 f2076b;

            {
                this.f2076b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0441f1 abstractC0441f1 = this.f2076b;
                        if (abstractC0441f1.m1288L()) {
                            abstractC0441f1.m1314i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0441f1 abstractC0441f2 = this.f2076b;
                        if (abstractC0441f2.m1288L() && num.intValue() == 80) {
                            abstractC0441f2.m1318m(false);
                            break;
                        }
                        break;
                    case 2:
                        C6026c c6026c = (C6026c) obj;
                        AbstractC0441f1 abstractC0441f3 = this.f2076b;
                        if (abstractC0441f3.m1288L()) {
                            abstractC0441f3.m1319n(c6026c.f26942a, false);
                        }
                        break;
                    default:
                        C6034k c6034k = (C6034k) obj;
                        AbstractC0441f1 abstractC0441f4 = this.f2076b;
                        if (abstractC0441f4.m1288L()) {
                            abstractC0441f4.m1324s(c6034k.f26972a, false);
                        }
                        break;
                }
            }
        };
        final int i12 = 1;
        this.f1887r = new InterfaceC1530a(this) { // from class: androidx.fragment.app.u0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC0441f1 f2076b;

            {
                this.f2076b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0441f1 abstractC0441f1 = this.f2076b;
                        if (abstractC0441f1.m1288L()) {
                            abstractC0441f1.m1314i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0441f1 abstractC0441f2 = this.f2076b;
                        if (abstractC0441f2.m1288L() && num.intValue() == 80) {
                            abstractC0441f2.m1318m(false);
                            break;
                        }
                        break;
                    case 2:
                        C6026c c6026c = (C6026c) obj;
                        AbstractC0441f1 abstractC0441f3 = this.f2076b;
                        if (abstractC0441f3.m1288L()) {
                            abstractC0441f3.m1319n(c6026c.f26942a, false);
                        }
                        break;
                    default:
                        C6034k c6034k = (C6034k) obj;
                        AbstractC0441f1 abstractC0441f4 = this.f2076b;
                        if (abstractC0441f4.m1288L()) {
                            abstractC0441f4.m1324s(c6034k.f26972a, false);
                        }
                        break;
                }
            }
        };
        final int i13 = 2;
        this.f1888s = new InterfaceC1530a(this) { // from class: androidx.fragment.app.u0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC0441f1 f2076b;

            {
                this.f2076b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0441f1 abstractC0441f1 = this.f2076b;
                        if (abstractC0441f1.m1288L()) {
                            abstractC0441f1.m1314i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0441f1 abstractC0441f2 = this.f2076b;
                        if (abstractC0441f2.m1288L() && num.intValue() == 80) {
                            abstractC0441f2.m1318m(false);
                            break;
                        }
                        break;
                    case 2:
                        C6026c c6026c = (C6026c) obj;
                        AbstractC0441f1 abstractC0441f3 = this.f2076b;
                        if (abstractC0441f3.m1288L()) {
                            abstractC0441f3.m1319n(c6026c.f26942a, false);
                        }
                        break;
                    default:
                        C6034k c6034k = (C6034k) obj;
                        AbstractC0441f1 abstractC0441f4 = this.f2076b;
                        if (abstractC0441f4.m1288L()) {
                            abstractC0441f4.m1324s(c6034k.f26972a, false);
                        }
                        break;
                }
            }
        };
        final int i14 = 3;
        this.f1889t = new InterfaceC1530a(this) { // from class: androidx.fragment.app.u0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC0441f1 f2076b;

            {
                this.f2076b = this;
            }

            @Override // p044c4.InterfaceC1530a
            public final void accept(Object obj) {
                switch (i14) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        AbstractC0441f1 abstractC0441f1 = this.f2076b;
                        if (abstractC0441f1.m1288L()) {
                            abstractC0441f1.m1314i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        AbstractC0441f1 abstractC0441f2 = this.f2076b;
                        if (abstractC0441f2.m1288L() && num.intValue() == 80) {
                            abstractC0441f2.m1318m(false);
                            break;
                        }
                        break;
                    case 2:
                        C6026c c6026c = (C6026c) obj;
                        AbstractC0441f1 abstractC0441f3 = this.f2076b;
                        if (abstractC0441f3.m1288L()) {
                            abstractC0441f3.m1319n(c6026c.f26942a, false);
                        }
                        break;
                    default:
                        C6034k c6034k = (C6034k) obj;
                        AbstractC0441f1 abstractC0441f4 = this.f2076b;
                        if (abstractC0441f4.m1288L()) {
                            abstractC0441f4.m1324s(c6034k.f26972a, false);
                        }
                        break;
                }
            }
        };
        this.f1890u = new C0509x0(this);
        this.f1891v = -1;
        this.f1854A = new C0512y0(this);
        this.f1855B = new C7247b(1);
        this.f1859F = new ArrayDeque();
        this.f1869P = new RunnableC0483q(2, this);
    }

    /* JADX INFO: renamed from: E */
    public static HashSet m1275E(C0419a c0419a) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < c0419a.f1777a.size(); i11++) {
            Fragment fragment = ((C0485q1) c0419a.f1777a.get(i11)).f2050b;
            if (fragment != null && c0419a.f1783g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m1276J(int i11) {
        return Log.isLoggable("FragmentManager", i11);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m1277K(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        boolean zM1277K = false;
        for (Fragment fragment2 : fragment.mChildFragmentManager.f1872c.m1424e()) {
            if (fragment2 != null) {
                zM1277K = m1277K(fragment2);
            }
            if (zM1277K) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m1278M(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0441f1 abstractC0441f1 = fragment.mFragmentManager;
        return fragment.equals(abstractC0441f1.f1895z) && m1278M(abstractC0441f1.f1894y);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m1279b0(Fragment fragment) {
        if (m1276J(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x022c A[PHI: r15
      0x022c: PHI (r15v15 int) = (r15v14 int), (r15v17 int) binds: [B:101:0x0219, B:105:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX INFO: renamed from: A */
    public final void m1280A(ArrayList arrayList, ArrayList arrayList2, int i11, int i12) {
        Object objPrevious;
        ArrayList arrayList3;
        boolean z9;
        int i13;
        boolean z11;
        boolean z12;
        int i14;
        int i15 = i11;
        C0481p1 c0481p1 = this.f1872c;
        ArrayList arrayList4 = this.f1883n;
        boolean z13 = ((C0419a) arrayList.get(i15)).f1792p;
        ArrayList arrayList5 = this.f1867N;
        if (arrayList5 == null) {
            this.f1867N = new ArrayList();
        } else {
            arrayList5.clear();
        }
        this.f1867N.addAll(c0481p1.m1425f());
        Fragment fragment = this.f1895z;
        int i16 = i15;
        boolean z14 = false;
        while (i16 < i12) {
            C0419a c0419a = (C0419a) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                arrayList3 = arrayList4;
                z9 = z13;
                i13 = i16;
                z11 = z14;
                int i17 = 1;
                ArrayList arrayList6 = this.f1867N;
                ArrayList arrayList7 = c0419a.f1777a;
                int size = arrayList7.size() - 1;
                while (size >= 0) {
                    C0485q1 c0485q1 = (C0485q1) arrayList7.get(size);
                    int i18 = c0485q1.f2049a;
                    if (i18 != i17) {
                        if (i18 != 3) {
                            switch (i18) {
                                case 6:
                                    arrayList6.add(c0485q1.f2050b);
                                    break;
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = c0485q1.f2050b;
                                    break;
                                case 10:
                                    c0485q1.f2057i = c0485q1.f2056h;
                                    break;
                            }
                        } else {
                            arrayList6.add(c0485q1.f2050b);
                        }
                        size--;
                        i17 = 1;
                    }
                    arrayList6.remove(c0485q1.f2050b);
                    size--;
                    i17 = 1;
                }
            } else {
                ArrayList arrayList8 = this.f1867N;
                ArrayList arrayList9 = c0419a.f1777a;
                int i19 = 0;
                while (i19 < arrayList9.size()) {
                    C0485q1 c0485q2 = (C0485q1) arrayList9.get(i19);
                    boolean z15 = z13;
                    int i21 = c0485q2.f2049a;
                    int i22 = i16;
                    int i23 = 1;
                    if (i21 != 1) {
                        z12 = z14;
                        if (i21 != 2) {
                            if (i21 == 3 || i21 == 6) {
                                arrayList8.remove(c0485q2.f2050b);
                                Fragment fragment2 = c0485q2.f2050b;
                                if (fragment2 == fragment) {
                                    arrayList9.add(i19, new C0485q1(fragment2, 9));
                                    i19++;
                                    fragment = null;
                                }
                            } else if (i21 == 7) {
                                i23 = 1;
                            } else if (i21 == 8) {
                                arrayList9.add(i19, new C0485q1(9, fragment, 0));
                                c0485q2.f2051c = true;
                                i19++;
                                fragment = c0485q2.f2050b;
                            }
                            i23 = 1;
                        } else {
                            Fragment fragment3 = c0485q2.f2050b;
                            int i24 = fragment3.mContainerId;
                            int size2 = arrayList8.size() - 1;
                            boolean z16 = false;
                            while (size2 >= 0) {
                                int i25 = size2;
                                Fragment fragment4 = (Fragment) arrayList8.get(size2);
                                ArrayList arrayList10 = arrayList4;
                                if (fragment4.mContainerId != i24) {
                                    i24 = i24;
                                } else if (fragment4 == fragment3) {
                                    i24 = i24;
                                    z16 = true;
                                } else {
                                    if (fragment4 == fragment) {
                                        arrayList9.add(i19, new C0485q1(9, fragment4, 0));
                                        i19++;
                                        i14 = 0;
                                        fragment = null;
                                    } else {
                                        i14 = 0;
                                    }
                                    C0485q1 c0485q3 = new C0485q1(3, fragment4, i14);
                                    c0485q3.f2052d = c0485q2.f2052d;
                                    c0485q3.f2054f = c0485q2.f2054f;
                                    c0485q3.f2053e = c0485q2.f2053e;
                                    c0485q3.f2055g = c0485q2.f2055g;
                                    arrayList9.add(i19, c0485q3);
                                    arrayList8.remove(fragment4);
                                    i19++;
                                    fragment = fragment;
                                }
                                size2 = i25 - 1;
                                i24 = i24;
                                arrayList4 = arrayList10;
                            }
                            arrayList4 = arrayList4;
                            i23 = 1;
                            if (z16) {
                                arrayList9.remove(i19);
                                i19--;
                            } else {
                                c0485q2.f2049a = 1;
                                c0485q2.f2051c = true;
                                arrayList8.add(fragment3);
                            }
                        }
                        i19 += i23;
                        z13 = z15;
                        i16 = i22;
                        z14 = z12;
                        arrayList4 = arrayList4;
                    } else {
                        z12 = z14;
                    }
                    arrayList4 = arrayList4;
                    arrayList8.add(c0485q2.f2050b);
                    i19 += i23;
                    z13 = z15;
                    i16 = i22;
                    z14 = z12;
                    arrayList4 = arrayList4;
                }
                arrayList3 = arrayList4;
                z9 = z13;
                i13 = i16;
                z11 = z14;
            }
            z14 = z11 || c0419a.f1783g;
            i16 = i13 + 1;
            z13 = z9;
            arrayList4 = arrayList3;
        }
        ArrayList arrayList11 = arrayList4;
        boolean z17 = z13;
        boolean z18 = z14;
        this.f1867N.clear();
        if (!z17 && this.f1891v >= 1) {
            for (int i26 = i15; i26 < i12; i26++) {
                Iterator it = ((C0419a) arrayList.get(i26)).f1777a.iterator();
                while (it.hasNext()) {
                    Fragment fragment5 = ((C0485q1) it.next()).f2050b;
                    if (fragment5 != null && fragment5.mFragmentManager != null) {
                        c0481p1.m1426g(m1312g(fragment5));
                    }
                }
            }
        }
        String str = "Unknown cmd: ";
        int i27 = i15;
        while (i27 < i12) {
            C0419a c0419a2 = (C0419a) arrayList.get(i27);
            if (((Boolean) arrayList2.get(i27)).booleanValue()) {
                c0419a2.m1251c(-1);
                AbstractC0441f1 abstractC0441f1 = c0419a2.f1794r;
                ArrayList arrayList12 = c0419a2.f1777a;
                boolean z19 = true;
                for (int size3 = arrayList12.size() - 1; size3 >= 0; size3--) {
                    C0485q1 c0485q4 = (C0485q1) arrayList12.get(size3);
                    Fragment fragment6 = c0485q4.f2050b;
                    if (fragment6 != null) {
                        fragment6.mBeingSaved = false;
                        fragment6.setPopDirection(z19);
                        int i28 = c0419a2.f1782f;
                        int i29 = 8194;
                        int i31 = 4097;
                        if (i28 != 4097) {
                            if (i28 != 8194) {
                                i29 = 4100;
                                if (i28 != 8197) {
                                    i31 = 4099;
                                    if (i28 != 4099) {
                                        i29 = i28 != 4100 ? 0 : 8197;
                                    } else {
                                        i29 = i31;
                                    }
                                }
                            } else {
                                i29 = i31;
                            }
                        }
                        fragment6.setNextTransition(i29);
                        fragment6.setSharedElementNames(c0419a2.f1791o, c0419a2.f1790n);
                    }
                    switch (c0485q4.f2049a) {
                        case 1:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            z19 = true;
                            abstractC0441f1.m1299X(fragment6, true);
                            abstractC0441f1.m1294S(fragment6);
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + c0485q4.f2049a);
                        case 3:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            abstractC0441f1.m1302a(fragment6);
                            z19 = true;
                            break;
                        case 4:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            abstractC0441f1.getClass();
                            m1279b0(fragment6);
                            z19 = true;
                            break;
                        case 5:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            abstractC0441f1.m1299X(fragment6, true);
                            abstractC0441f1.m1287I(fragment6);
                            z19 = true;
                            break;
                        case 6:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            abstractC0441f1.m1305c(fragment6);
                            z19 = true;
                            break;
                        case 7:
                            fragment6.setAnimations(c0485q4.f2052d, c0485q4.f2053e, c0485q4.f2054f, c0485q4.f2055g);
                            abstractC0441f1.m1299X(fragment6, true);
                            abstractC0441f1.m1313h(fragment6);
                            z19 = true;
                            break;
                        case 8:
                            abstractC0441f1.m1301Z(null);
                            z19 = true;
                            break;
                        case 9:
                            abstractC0441f1.m1301Z(fragment6);
                            z19 = true;
                            break;
                        case 10:
                            abstractC0441f1.m1300Y(fragment6, c0485q4.f2056h);
                            z19 = true;
                            break;
                    }
                }
            } else {
                c0419a2.m1251c(1);
                AbstractC0441f1 abstractC0441f2 = c0419a2.f1794r;
                ArrayList arrayList13 = c0419a2.f1777a;
                int size4 = arrayList13.size();
                int i32 = 0;
                while (i32 < size4) {
                    C0485q1 c0485q5 = (C0485q1) arrayList13.get(i32);
                    Fragment fragment7 = c0485q5.f2050b;
                    if (fragment7 != null) {
                        fragment7.mBeingSaved = false;
                        fragment7.setPopDirection(false);
                        fragment7.setNextTransition(c0419a2.f1782f);
                        fragment7.setSharedElementNames(c0419a2.f1790n, c0419a2.f1791o);
                    }
                    switch (c0485q5.f2049a) {
                        case 1:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1299X(fragment7, false);
                            abstractC0441f2.m1302a(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 2:
                        default:
                            throw new IllegalArgumentException(str + c0485q5.f2049a);
                        case 3:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1294S(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 4:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1287I(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 5:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1299X(fragment7, false);
                            m1279b0(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 6:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1313h(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 7:
                            fragment7.setAnimations(c0485q5.f2052d, c0485q5.f2053e, c0485q5.f2054f, c0485q5.f2055g);
                            abstractC0441f2.m1299X(fragment7, false);
                            abstractC0441f2.m1305c(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 8:
                            abstractC0441f2.m1301Z(fragment7);
                            i32++;
                            str = str;
                            break;
                        case 9:
                            abstractC0441f2.m1301Z(null);
                            i32++;
                            str = str;
                            break;
                        case 10:
                            c0485q5.f2056h = fragment7.mMaxState;
                            abstractC0441f2.m1300Y(fragment7, c0485q5.f2057i);
                            i32++;
                            str = str;
                            break;
                    }
                }
            }
            i27++;
            str = str;
        }
        boolean zBooleanValue = ((Boolean) arrayList2.get(i12 - 1)).booleanValue();
        if (z18 && !arrayList11.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(m1275E((C0419a) it2.next()));
            }
            if (this.f1877h == null) {
                Iterator it3 = arrayList11.iterator();
                while (it3.hasNext()) {
                    if (it3.next() != null) {
                        throw new ClassCastException();
                    }
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        throw null;
                    }
                }
                Iterator it5 = arrayList11.iterator();
                while (it5.hasNext()) {
                    if (it5.next() != null) {
                        throw new ClassCastException();
                    }
                    Iterator it6 = linkedHashSet.iterator();
                    if (it6.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i33 = i15; i33 < i12; i33++) {
            C0419a c0419a3 = (C0419a) arrayList.get(i33);
            if (zBooleanValue) {
                for (int size5 = c0419a3.f1777a.size() - 1; size5 >= 0; size5--) {
                    Fragment fragment8 = ((C0485q1) c0419a3.f1777a.get(size5)).f2050b;
                    if (fragment8 != null) {
                        m1312g(fragment8).m1399k();
                    }
                }
            } else {
                Iterator it7 = c0419a3.f1777a.iterator();
                while (it7.hasNext()) {
                    Fragment fragment9 = ((C0485q1) it7.next()).f2050b;
                    if (fragment9 != null) {
                        m1312g(fragment9).m1399k();
                    }
                }
            }
        }
        m1289N(this.f1891v, true);
        for (C0479p c0479p : m1311f(arrayList, i15, i12)) {
            c0479p.f2031e = zBooleanValue;
            synchronized (c0479p.f2028b) {
                try {
                    c0479p.m1418m();
                    ArrayList arrayList14 = c0479p.f2028b;
                    ListIterator listIterator = arrayList14.listIterator(arrayList14.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            objPrevious = listIterator.previous();
                            C0470m2 c0470m2 = (C0470m2) objPrevious;
                            C0478o2 c0478o2 = EnumC0486q2.Companion;
                            View mView = c0470m2.f1987c.mView;
                            AbstractC6405j.m14277e(mView, "mView");
                            c0478o2.getClass();
                            EnumC0486q2 enumC0486q2M1404a = C0478o2.m1404a(mView);
                            EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
                            EnumC0486q2 enumC0486q3 = EnumC0486q2.VISIBLE;
                            if (enumC0486q2 != enumC0486q3 || enumC0486q2M1404a == enumC0486q3) {
                            }
                        } else {
                            objPrevious = null;
                        }
                    }
                    C0470m2 c0470m3 = (C0470m2) objPrevious;
                    Fragment fragment10 = c0470m3 != null ? c0470m3.f1987c : null;
                    c0479p.f2032f = fragment10 != null ? fragment10.isPostponed() : false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c0479p.m1413e();
        }
        while (i15 < i12) {
            C0419a c0419a4 = (C0419a) arrayList.get(i15);
            if (((Boolean) arrayList2.get(i15)).booleanValue() && c0419a4.f1796t >= 0) {
                c0419a4.f1796t = -1;
            }
            if (c0419a4.f1793q != null) {
                for (int i34 = 0; i34 < c0419a4.f1793q.size(); i34++) {
                    ((Runnable) c0419a4.f1793q.get(i34)).run();
                }
                c0419a4.f1793q = null;
            }
            i15++;
        }
        if (!z18 || arrayList11.size() <= 0) {
            return;
        }
        arrayList11.get(0).getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: B */
    public final Fragment m1281B(int i11) {
        C0481p1 c0481p1 = this.f1872c;
        ArrayList arrayList = c0481p1.f2037a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i11) {
                return fragment;
            }
        }
        for (C0477o1 c0477o1 : c0481p1.f2038b.values()) {
            if (c0477o1 != null) {
                Fragment fragment2 = c0477o1.f2024c;
                if (fragment2.mFragmentId == i11) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final Fragment m1282C(String str) {
        C0481p1 c0481p1 = this.f1872c;
        ArrayList arrayList = c0481p1.f2037a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (C0477o1 c0477o1 : c0481p1.f2038b.values()) {
            if (c0477o1 != null) {
                Fragment fragment2 = c0477o1.f2024c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final void m1283D() {
        for (C0479p c0479p : m1309e()) {
            if (c0479p.f2032f) {
                if (m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0479p.f2032f = false;
                c0479p.m1413e();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final ViewGroup m1284F(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.f1893x.mo1353h()) {
            return null;
        }
        View viewMo1352g = this.f1893x.mo1352g(fragment.mContainerId);
        if (viewMo1352g instanceof ViewGroup) {
            return (ViewGroup) viewMo1352g;
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final C0512y0 m1285G() {
        Fragment fragment = this.f1894y;
        return fragment != null ? fragment.mFragmentManager.m1285G() : this.f1854A;
    }

    /* JADX INFO: renamed from: H */
    public final C7247b m1286H() {
        Fragment fragment = this.f1894y;
        return fragment != null ? fragment.mFragmentManager.m1286H() : this.f1855B;
    }

    /* JADX INFO: renamed from: I */
    public final void m1287I(Fragment fragment) {
        if (m1276J(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m1303a0(fragment);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m1288L() {
        Fragment fragment = this.f1894y;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f1894y.getParentFragmentManager().m1288L();
    }

    /* JADX INFO: renamed from: N */
    public final void m1289N(int i11, boolean z9) {
        AbstractC0484q0 abstractC0484q0;
        if (this.f1892w == null && i11 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z9 || i11 != this.f1891v) {
            this.f1891v = i11;
            C0481p1 c0481p1 = this.f1872c;
            HashMap map = c0481p1.f2038b;
            Iterator it = c0481p1.f2037a.iterator();
            while (it.hasNext()) {
                C0477o1 c0477o1 = (C0477o1) map.get(((Fragment) it.next()).mWho);
                if (c0477o1 != null) {
                    c0477o1.m1399k();
                }
            }
            c0481p1.f2041e = map.size();
            for (C0477o1 c0477o2 : map.values()) {
                if (c0477o2 != null) {
                    c0477o2.m1399k();
                    Fragment fragment = c0477o2.f2024c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !c0481p1.f2039c.containsKey(fragment.mWho)) {
                            c0481p1.m1428i(c0477o2.m1402n(), fragment.mWho);
                        }
                        c0481p1.m1427h(c0477o2);
                    }
                }
                if (c0481p1.f2041e != map.size()) {
                    Log.d("FragmentManager", c0481p1 + "[enhanced for loop] expected Active size is " + c0481p1.f2041e + ", but " + map.size());
                }
            }
            m1306c0();
            if (this.f1860G && (abstractC0484q0 = this.f1892w) != null && this.f1891v == 7) {
                ((C0460k0) abstractC0484q0).f1946e.invalidateOptionsMenu();
                this.f1860G = false;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m1290O() {
        if (this.f1892w == null) {
            return;
        }
        this.f1861H = false;
        this.f1862I = false;
        this.f1868O.f1933s = false;
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m1291P() {
        return m1292Q(-1, 0);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m1292Q(int i11, int i12) {
        m1331z(false);
        m1330y(true);
        Fragment fragment = this.f1895z;
        if (fragment != null && i11 < 0 && fragment.getChildFragmentManager().m1291P()) {
            return true;
        }
        boolean zM1293R = m1293R(this.f1865L, this.f1866M, i11, i12);
        if (zM1293R) {
            this.f1871b = true;
            try {
                m1295T(this.f1865L, this.f1866M);
                m1307d();
            } catch (Throwable th2) {
                m1307d();
                throw th2;
            }
        }
        m1310e0();
        if (this.f1864K) {
            this.f1864K = false;
            m1306c0();
        }
        this.f1872c.f2038b.values().removeAll(Collections.singleton(null));
        return zM1293R;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m1293R(ArrayList arrayList, ArrayList arrayList2, int i11, int i12) {
        boolean z9 = (i12 & 1) != 0;
        int size = -1;
        if (!this.f1873d.isEmpty()) {
            if (i11 < 0) {
                size = z9 ? 0 : this.f1873d.size() - 1;
            } else {
                int size2 = this.f1873d.size() - 1;
                while (size2 >= 0) {
                    C0419a c0419a = (C0419a) this.f1873d.get(size2);
                    if (i11 >= 0 && i11 == c0419a.f1796t) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z9) {
                    size = size2;
                    while (size > 0) {
                        C0419a c0419a2 = (C0419a) this.f1873d.get(size - 1);
                        if (i11 < 0 || i11 != c0419a2.f1796t) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f1873d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f1873d.size() - 1; size3 >= size; size3--) {
            arrayList.add((C0419a) this.f1873d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final void m1294S(Fragment fragment) {
        if (m1276J(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        C0481p1 c0481p1 = this.f1872c;
        synchronized (c0481p1.f2037a) {
            c0481p1.f2037a.remove(fragment);
        }
        fragment.mAdded = false;
        if (m1277K(fragment)) {
            this.f1860G = true;
        }
        fragment.mRemoving = true;
        m1303a0(fragment);
    }

    /* JADX INFO: renamed from: T */
    public final void m1295T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            if (!((C0419a) arrayList.get(i11)).f1792p) {
                if (i12 != i11) {
                    m1280A(arrayList, arrayList2, i12, i11);
                }
                i12 = i11 + 1;
                if (((Boolean) arrayList2.get(i11)).booleanValue()) {
                    while (i12 < size && ((Boolean) arrayList2.get(i12)).booleanValue() && !((C0419a) arrayList.get(i12)).f1792p) {
                        i12++;
                    }
                }
                m1280A(arrayList, arrayList2, i11, i12);
                i11 = i12 - 1;
            }
            i11++;
        }
        if (i12 != size) {
            m1280A(arrayList, arrayList2, i12, size);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m1296U(Bundle bundle) {
        C0496t0 c0496t0;
        int i11;
        boolean z9;
        int i12;
        C0477o1 c0477o1;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f1892w.f2046b.getClassLoader());
                this.f1882m.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f1892w.f2046b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        C0481p1 c0481p1 = this.f1872c;
        HashMap map2 = c0481p1.f2039c;
        HashMap map3 = c0481p1.f2038b;
        map2.clear();
        map2.putAll(map);
        C0449h1 c0449h1 = (C0449h1) bundle.getParcelable("state");
        if (c0449h1 == null) {
            return;
        }
        map3.clear();
        Log.d("FragmentManager", c0481p1 + " clear Active Fragments: " + map3 + ", mActive size: " + map3.size());
        Iterator it = c0449h1.f1909a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c0496t0 = this.f1884o;
            i11 = 2;
            if (!zHasNext) {
                break;
            }
            Bundle bundleM1428i = c0481p1.m1428i(null, (String) it.next());
            if (bundleM1428i != null) {
                Fragment fragment = (Fragment) this.f1868O.f1928b.get(((C0465l1) bundleM1428i.getParcelable("state")).f1968b);
                if (fragment != null) {
                    if (m1276J(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    c0477o1 = new C0477o1(c0496t0, c0481p1, fragment, bundleM1428i);
                } else {
                    c0477o1 = new C0477o1(this.f1884o, this.f1872c, this.f1892w.f2046b.getClassLoader(), m1285G(), bundleM1428i);
                }
                Fragment fragment2 = c0477o1.f2024c;
                fragment2.mSavedFragmentState = bundleM1428i;
                fragment2.mFragmentManager = this;
                if (m1276J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                c0477o1.m1400l(this.f1892w.f2046b.getClassLoader());
                c0481p1.m1426g(c0477o1);
                c0477o1.f2026e = this.f1891v;
            }
        }
        C0457j1 c0457j1 = this.f1868O;
        c0457j1.getClass();
        Iterator it2 = new ArrayList(c0457j1.f1928b.values()).iterator();
        while (true) {
            z9 = true;
            if (!it2.hasNext()) {
                break;
            }
            Fragment fragment3 = (Fragment) it2.next();
            if (map3.get(fragment3.mWho) == null) {
                if (m1276J(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + c0449h1.f1909a);
                }
                this.f1868O.m1343i(fragment3);
                fragment3.mFragmentManager = this;
                C0477o1 c0477o2 = new C0477o1(c0496t0, c0481p1, fragment3);
                c0477o2.f2026e = 1;
                c0477o2.m1399k();
                fragment3.mRemoving = true;
                c0477o2.m1399k();
            }
        }
        ArrayList<String> arrayList = c0449h1.f1910b;
        c0481p1.f2037a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment fragmentM1421b = c0481p1.m1421b(str3);
                if (fragmentM1421b == null) {
                    throw new IllegalStateException(AbstractC2834b.m8493j("No instantiated fragment for (", str3, ")"));
                }
                if (m1276J(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + fragmentM1421b);
                }
                c0481p1.m1420a(fragmentM1421b);
            }
        }
        if (c0449h1.f1911c != null) {
            this.f1873d = new ArrayList(c0449h1.f1911c.length);
            int i13 = 0;
            while (true) {
                C0423b[] c0423bArr = c0449h1.f1911c;
                if (i13 >= c0423bArr.length) {
                    break;
                }
                C0423b c0423b = c0423bArr[i13];
                ArrayList arrayList2 = c0423b.f1810b;
                C0419a c0419a = new C0419a(this);
                int[] iArr = c0423b.f1809a;
                int i14 = 0;
                int i15 = 0;
                while (i14 < iArr.length) {
                    C0485q1 c0485q1 = new C0485q1();
                    int i16 = i14 + 1;
                    int i17 = i11;
                    c0485q1.f2049a = iArr[i14];
                    if (m1276J(i17)) {
                        Log.v("FragmentManager", "Instantiate " + c0419a + " op #" + i15 + " base fragment #" + iArr[i16]);
                    }
                    c0485q1.f2056h = EnumC0555p.values()[c0423b.f1811c[i15]];
                    c0485q1.f2057i = EnumC0555p.values()[c0423b.f1812d[i15]];
                    int i18 = i14 + 2;
                    c0485q1.f2051c = iArr[i16] != 0 ? z9 : false;
                    int i19 = iArr[i18];
                    c0485q1.f2052d = i19;
                    int i21 = iArr[i14 + 3];
                    c0485q1.f2053e = i21;
                    int i22 = i14 + 5;
                    int i23 = iArr[i14 + 4];
                    c0485q1.f2054f = i23;
                    i14 += 6;
                    int[] iArr2 = iArr;
                    int i24 = iArr2[i22];
                    c0485q1.f2055g = i24;
                    c0419a.f1778b = i19;
                    c0419a.f1779c = i21;
                    c0419a.f1780d = i23;
                    c0419a.f1781e = i24;
                    c0419a.m1250b(c0485q1);
                    i15++;
                    i11 = i17;
                    iArr = iArr2;
                    z9 = true;
                }
                int i25 = i11;
                c0419a.f1782f = c0423b.f1813e;
                c0419a.f1785i = c0423b.f1814f;
                c0419a.f1783g = true;
                c0419a.f1786j = c0423b.f1802H;
                c0419a.f1787k = c0423b.f1803L;
                c0419a.f1788l = c0423b.f1804M;
                c0419a.f1789m = c0423b.f1805Q;
                c0419a.f1790n = c0423b.f1806X;
                c0419a.f1791o = c0423b.f1807Y;
                c0419a.f1792p = c0423b.f1808Z;
                c0419a.f1796t = c0423b.f1815s;
                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                    String str4 = (String) arrayList2.get(i26);
                    if (str4 != null) {
                        ((C0485q1) c0419a.f1777a.get(i26)).f2050b = c0481p1.m1421b(str4);
                    }
                }
                c0419a.m1251c(1);
                if (m1276J(i25)) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i13, "restoreAllState: back stack #", " (index ");
                    sbM19444j.append(c0419a.f1796t);
                    sbM19444j.append("): ");
                    sbM19444j.append(c0419a);
                    Log.v("FragmentManager", sbM19444j.toString());
                    PrintWriter printWriter = new PrintWriter(new C0422a2(0));
                    c0419a.m1256h("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1873d.add(c0419a);
                i13++;
                i11 = i25;
                z9 = true;
            }
            i12 = 0;
        } else {
            i12 = 0;
            this.f1873d = new ArrayList();
        }
        this.f1880k.set(c0449h1.f1912d);
        String str5 = c0449h1.f1913e;
        if (str5 != null) {
            Fragment fragmentM1421b2 = c0481p1.m1421b(str5);
            this.f1895z = fragmentM1421b2;
            m1323r(fragmentM1421b2);
        }
        ArrayList arrayList3 = c0449h1.f1914f;
        if (arrayList3 != null) {
            for (int i27 = i12; i27 < arrayList3.size(); i27++) {
                this.f1881l.put((String) arrayList3.get(i27), (C0427c) c0449h1.f1915s.get(i27));
            }
        }
        this.f1859F = new ArrayDeque(c0449h1.f1908H);
    }

    /* JADX INFO: renamed from: V */
    public final Bundle m1297V() {
        ArrayList arrayList;
        C0423b[] c0423bArr;
        Bundle bundle = new Bundle();
        m1283D();
        m1328w();
        m1331z(true);
        this.f1861H = true;
        this.f1868O.f1933s = true;
        C0481p1 c0481p1 = this.f1872c;
        c0481p1.getClass();
        HashMap map = c0481p1.f2038b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (C0477o1 c0477o1 : map.values()) {
            if (c0477o1 != null) {
                Fragment fragment = c0477o1.f2024c;
                c0481p1.m1428i(c0477o1.m1402n(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (m1276J(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.f1872c.f2039c;
        if (!map2.isEmpty()) {
            C0481p1 c0481p2 = this.f1872c;
            synchronized (c0481p2.f2037a) {
                try {
                    if (c0481p2.f2037a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c0481p2.f2037a.size());
                        for (Fragment fragment2 : c0481p2.f2037a) {
                            arrayList.add(fragment2.mWho);
                            if (m1276J(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int size = this.f1873d.size();
            if (size > 0) {
                c0423bArr = new C0423b[size];
                for (int i11 = 0; i11 < size; i11++) {
                    c0423bArr[i11] = new C0423b((C0419a) this.f1873d.get(i11));
                    if (m1276J(2)) {
                        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "saveAllState: adding back stack #", ": ");
                        sbM19444j.append(this.f1873d.get(i11));
                        Log.v("FragmentManager", sbM19444j.toString());
                    }
                }
            } else {
                c0423bArr = null;
            }
            C0449h1 c0449h1 = new C0449h1();
            c0449h1.f1913e = null;
            ArrayList arrayList3 = new ArrayList();
            c0449h1.f1914f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            c0449h1.f1915s = arrayList4;
            c0449h1.f1909a = arrayList2;
            c0449h1.f1910b = arrayList;
            c0449h1.f1911c = c0423bArr;
            c0449h1.f1912d = this.f1880k.get();
            Fragment fragment3 = this.f1895z;
            if (fragment3 != null) {
                c0449h1.f1913e = fragment3.mWho;
            }
            arrayList3.addAll(this.f1881l.keySet());
            arrayList4.addAll(this.f1881l.values());
            c0449h1.f1908H = new ArrayList(this.f1859F);
            bundle.putParcelable("state", c0449h1);
            for (String str : this.f1882m.keySet()) {
                bundle.putBundle(AbstractC2834b.m8492i("result_", str), (Bundle) this.f1882m.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(AbstractC2834b.m8492i("fragment_", str2), (Bundle) map2.get(str2));
            }
        } else if (m1276J(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: W */
    public final void m1298W() {
        synchronized (this.f1870a) {
            try {
                if (this.f1870a.size() == 1) {
                    this.f1892w.f2047c.removeCallbacks(this.f1869P);
                    this.f1892w.f2047c.post(this.f1869P);
                    m1310e0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m1299X(Fragment fragment, boolean z9) {
        ViewGroup viewGroupM1284F = m1284F(fragment);
        if (viewGroupM1284F == null || !(viewGroupM1284F instanceof C0480p0)) {
            return;
        }
        ((C0480p0) viewGroupM1284F).setDrawDisappearingViewsLast(!z9);
    }

    /* JADX INFO: renamed from: Y */
    public final void m1300Y(Fragment fragment, EnumC0555p enumC0555p) {
        if (fragment.equals(this.f1872c.m1421b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = enumC0555p;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: Z */
    public final void m1301Z(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f1872c.m1421b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f1895z;
        this.f1895z = fragment;
        m1323r(fragment2);
        m1323r(this.f1895z);
    }

    /* JADX INFO: renamed from: a */
    public final C0477o1 m1302a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            AbstractC9718d.m18998c(fragment, str);
        }
        if (m1276J(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        C0477o1 c0477o1M1312g = m1312g(fragment);
        fragment.mFragmentManager = this;
        C0481p1 c0481p1 = this.f1872c;
        c0481p1.m1426g(c0477o1M1312g);
        if (!fragment.mDetached) {
            c0481p1.m1420a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m1277K(fragment)) {
                this.f1860G = true;
            }
        }
        return c0477o1M1312g;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m1303a0(Fragment fragment) {
        ViewGroup viewGroupM1284F = m1284F(fragment);
        if (viewGroupM1284F != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupM1284F.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupM1284F.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupM1284F.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m1304b(AbstractC0484q0 abstractC0484q0, AbstractC0476o0 abstractC0476o0, Fragment fragment) {
        if (this.f1892w != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1892w = abstractC0484q0;
        this.f1893x = abstractC0476o0;
        this.f1894y = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f1885p;
        if (fragment != null) {
            copyOnWriteArrayList.add(new C0515z0(fragment));
        } else if (abstractC0484q0 instanceof InterfaceC0461k1) {
            copyOnWriteArrayList.add((InterfaceC0461k1) abstractC0484q0);
        }
        if (this.f1894y != null) {
            m1310e0();
        }
        if (abstractC0484q0 instanceof InterfaceC1238b0) {
            InterfaceC1238b0 interfaceC1238b0 = (InterfaceC1238b0) abstractC0484q0;
            C1264z onBackPressedDispatcher = interfaceC1238b0.getOnBackPressedDispatcher();
            this.f1876g = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = interfaceC1238b0;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.m2988a(lifecycleOwner, this.f1879j);
        }
        if (fragment != null) {
            C0457j1 c0457j1 = fragment.mFragmentManager.f1868O;
            HashMap map = c0457j1.f1929c;
            C0457j1 c0457j2 = (C0457j1) map.get(fragment.mWho);
            if (c0457j2 == null) {
                c0457j2 = new C0457j1(c0457j1.f1931e);
                map.put(fragment.mWho, c0457j2);
            }
            this.f1868O = c0457j2;
        } else if (abstractC0484q0 instanceof InterfaceC0537g1) {
            C0534f1 store = ((InterfaceC0537g1) abstractC0484q0).getViewModelStore();
            AbstractC6405j.m14278f(store, "store");
            C11611a defaultCreationExtras = C11611a.f44980b;
            AbstractC6405j.m14278f(defaultCreationExtras, "defaultCreationExtras");
            C10725d c10725d = new C10725d(store, C0457j1.f1927H, defaultCreationExtras);
            KClass kClassM22195e = AbstractC12670uf.m22195e(C0457j1.class);
            String strMo14266i = kClassM22195e.mo14266i();
            if (strMo14266i == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f1868O = (C0457j1) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e);
        } else {
            this.f1868O = new C0457j1(false);
        }
        C0457j1 c0457j3 = this.f1868O;
        c0457j3.f1933s = this.f1861H || this.f1862I;
        this.f1872c.f2040d = c0457j3;
        Object obj = this.f1892w;
        if ((obj instanceof InterfaceC3941g) && fragment == null) {
            C3939e savedStateRegistry = ((InterfaceC3941g) obj).getSavedStateRegistry();
            savedStateRegistry.m11372c("android:support:fragments", new C0448h0(1, this));
            Bundle bundleM11370a = savedStateRegistry.m11370a("android:support:fragments");
            if (bundleM11370a != null) {
                m1296U(bundleM11370a);
            }
        }
        Object obj2 = this.f1892w;
        if (obj2 instanceof InterfaceC4452i) {
            C1248j c1248jMo1349c = ((InterfaceC4452i) obj2).mo1349c();
            String strM8492i = AbstractC2834b.m8492i("FragmentManager:", fragment != null ? AbstractC0073a.m167s(new StringBuilder(), fragment.mWho, ":") : "");
            this.f1856C = c1248jMo1349c.m2974d(AbstractC10177l0.m19441g(strM8492i, "StartActivityForResult"), new C0421a1(2), new C0503v0(this, 1));
            this.f1857D = c1248jMo1349c.m2974d(AbstractC10177l0.m19441g(strM8492i, "StartIntentSenderForResult"), new C0421a1(0), new C0503v0(this, 2));
            this.f1858E = c1248jMo1349c.m2974d(AbstractC10177l0.m19441g(strM8492i, "RequestPermissions"), new C0421a1(1), new C0503v0(this, 0));
        }
        Object obj3 = this.f1892w;
        if (obj3 instanceof InterfaceC6319c) {
            ((InterfaceC6319c) obj3).mo1348b(this.f1886q);
        }
        Object obj4 = this.f1892w;
        if (obj4 instanceof InterfaceC6320d) {
            ((InterfaceC6320d) obj4).mo1356l(this.f1887r);
        }
        Object obj5 = this.f1892w;
        if (obj5 instanceof InterfaceC6032i) {
            ((InterfaceC6032i) obj5).mo1357n(this.f1888s);
        }
        Object obj6 = this.f1892w;
        if (obj6 instanceof InterfaceC6033j) {
            ((InterfaceC6033j) obj6).mo1354i(this.f1889t);
        }
        Object obj7 = this.f1892w;
        if ((obj7 instanceof InterfaceC3876g) && fragment == null) {
            ((InterfaceC3876g) obj7).mo715f(this.f1890u);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1305c(Fragment fragment) {
        if (m1276J(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f1872c.m1420a(fragment);
            if (m1276J(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (m1277K(fragment)) {
                this.f1860G = true;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m1306c0() {
        for (C0477o1 c0477o1 : this.f1872c.m1423d()) {
            Fragment fragment = c0477o1.f2024c;
            if (fragment.mDeferStart) {
                if (this.f1871b) {
                    this.f1864K = true;
                } else {
                    fragment.mDeferStart = false;
                    c0477o1.m1399k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1307d() {
        this.f1871b = false;
        this.f1866M.clear();
        this.f1865L.clear();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m1308d0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C0422a2(0));
        AbstractC0484q0 abstractC0484q0 = this.f1892w;
        if (abstractC0484q0 == null) {
            try {
                m1327v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw illegalStateException;
            }
        }
        try {
            ((C0460k0) abstractC0484q0).f1946e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    /* JADX INFO: renamed from: e */
    public final HashSet m1309e() {
        C0479p c0479p;
        HashSet hashSet = new HashSet();
        Iterator it = this.f1872c.m1423d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C0477o1) it.next()).f2024c.mContainer;
            if (viewGroup != null) {
                C7247b factory = m1286H();
                AbstractC6405j.m14278f(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0479p) {
                    c0479p = (C0479p) tag;
                } else {
                    c0479p = new C0479p(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0479p);
                }
                hashSet.add(c0479p);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.h] */
    /* JADX INFO: renamed from: e0 */
    public final void m1310e0() {
        synchronized (this.f1870a) {
            try {
                if (!this.f1870a.isEmpty()) {
                    C0506w0 c0506w0 = this.f1879j;
                    c0506w0.f5230a = true;
                    ?? r5 = c0506w0.f5232c;
                    if (r5 != 0) {
                        r5.invoke();
                    }
                    if (m1276J(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z9 = this.f1873d.size() + (this.f1877h != null ? 1 : 0) > 0 && m1278M(this.f1894y);
                if (m1276J(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z9);
                }
                C0506w0 c0506w1 = this.f1879j;
                c0506w1.f5230a = z9;
                ?? r11 = c0506w1.f5232c;
                if (r11 != 0) {
                    r11.invoke();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final HashSet m1311f(ArrayList arrayList, int i11, int i12) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i11 < i12) {
            Iterator it = ((C0419a) arrayList.get(i11)).f1777a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C0485q1) it.next()).f2050b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(C0479p.m1407j(viewGroup, this));
                }
            }
            i11++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public final C0477o1 m1312g(Fragment fragment) {
        String str = fragment.mWho;
        C0481p1 c0481p1 = this.f1872c;
        C0477o1 c0477o1 = (C0477o1) c0481p1.f2038b.get(str);
        if (c0477o1 != null) {
            return c0477o1;
        }
        C0477o1 c0477o2 = new C0477o1(this.f1884o, c0481p1, fragment);
        c0477o2.m1400l(this.f1892w.f2046b.getClassLoader());
        c0477o2.f2026e = this.f1891v;
        return c0477o2;
    }

    /* JADX INFO: renamed from: h */
    public final void m1313h(Fragment fragment) {
        if (m1276J(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (m1276J(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            C0481p1 c0481p1 = this.f1872c;
            synchronized (c0481p1.f2037a) {
                c0481p1.f2037a.remove(fragment);
            }
            fragment.mAdded = false;
            if (m1277K(fragment)) {
                this.f1860G = true;
            }
            m1303a0(fragment);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1314i(boolean z9, Configuration configuration) {
        if (z9 && (this.f1892w instanceof InterfaceC6319c)) {
            m1308d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z9) {
                    fragment.mChildFragmentManager.m1314i(true, configuration);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1315j(MenuItem menuItem) {
        if (this.f1891v < 1) {
            return false;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m1316k(Menu menu, MenuInflater menuInflater) {
        if (this.f1891v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z9 = false;
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z9 = true;
            }
        }
        if (this.f1874e != null) {
            for (int i11 = 0; i11 < this.f1874e.size(); i11++) {
                Fragment fragment2 = (Fragment) this.f1874e.get(i11);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1874e = arrayList;
        return z9;
    }

    /* JADX INFO: renamed from: l */
    public final void m1317l() {
        boolean zIsChangingConfigurations = true;
        this.f1863J = true;
        m1331z(true);
        m1328w();
        AbstractC0484q0 abstractC0484q0 = this.f1892w;
        boolean z9 = abstractC0484q0 instanceof InterfaceC0537g1;
        C0481p1 c0481p1 = this.f1872c;
        if (z9) {
            zIsChangingConfigurations = c0481p1.f2040d.f1932f;
        } else {
            AbstractActivityC0464l0 abstractActivityC0464l0 = abstractC0484q0.f2046b;
            if (abstractActivityC0464l0 != null) {
                zIsChangingConfigurations = true ^ abstractActivityC0464l0.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.f1881l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0427c) it.next()).f1819a.iterator();
                while (it2.hasNext()) {
                    c0481p1.f2040d.m1341g((String) it2.next(), false);
                }
            }
        }
        m1326u(-1);
        Object obj = this.f1892w;
        if (obj instanceof InterfaceC6320d) {
            ((InterfaceC6320d) obj).mo1347a(this.f1887r);
        }
        Object obj2 = this.f1892w;
        if (obj2 instanceof InterfaceC6319c) {
            ((InterfaceC6319c) obj2).mo1358o(this.f1886q);
        }
        Object obj3 = this.f1892w;
        if (obj3 instanceof InterfaceC6032i) {
            ((InterfaceC6032i) obj3).mo1350d(this.f1888s);
        }
        Object obj4 = this.f1892w;
        if (obj4 instanceof InterfaceC6033j) {
            ((InterfaceC6033j) obj4).mo1355k(this.f1889t);
        }
        Object obj5 = this.f1892w;
        if ((obj5 instanceof InterfaceC3876g) && this.f1894y == null) {
            ((InterfaceC3876g) obj5).mo720m(this.f1890u);
        }
        this.f1892w = null;
        this.f1893x = null;
        this.f1894y = null;
        if (this.f1876g != null) {
            Iterator it3 = this.f1879j.f5231b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC1237b) it3.next()).cancel();
            }
            this.f1876g = null;
        }
        C4451h c4451h = this.f1856C;
        if (c4451h != null) {
            c4451h.m11866b();
            this.f1857D.m11866b();
            this.f1858E.m11866b();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1318m(boolean z9) {
        if (z9 && (this.f1892w instanceof InterfaceC6320d)) {
            m1308d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z9) {
                    fragment.mChildFragmentManager.m1318m(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1319n(boolean z9, boolean z11) {
        if (z11 && (this.f1892w instanceof InterfaceC6032i)) {
            m1308d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z9);
                if (z11) {
                    fragment.mChildFragmentManager.m1319n(z9, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1320o() {
        for (Fragment fragment : this.f1872c.m1424e()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.m1320o();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1321p(MenuItem menuItem) {
        if (this.f1891v < 1) {
            return false;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m1322q(Menu menu) {
        if (this.f1891v < 1) {
            return;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m1323r(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f1872c.m1421b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1324s(boolean z9, boolean z11) {
        if (z11 && (this.f1892w instanceof InterfaceC6033j)) {
            m1308d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z9);
                if (z11) {
                    fragment.mChildFragmentManager.m1324s(z9, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1325t(Menu menu) {
        boolean z9 = false;
        if (this.f1891v < 1) {
            return false;
        }
        for (Fragment fragment : this.f1872c.m1425f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z9 = true;
            }
        }
        return z9;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f1894y;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f1894y)));
            sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        } else {
            AbstractC0484q0 abstractC0484q0 = this.f1892w;
            if (abstractC0484q0 != null) {
                sb2.append(abstractC0484q0.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f1892w)));
                sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m1326u(int i11) {
        try {
            this.f1871b = true;
            for (C0477o1 c0477o1 : this.f1872c.f2038b.values()) {
                if (c0477o1 != null) {
                    c0477o1.f2026e = i11;
                }
            }
            m1289N(i11, false);
            Iterator it = m1309e().iterator();
            while (it.hasNext()) {
                ((C0479p) it.next()).m1416i();
            }
            this.f1871b = false;
            m1331z(true);
        } catch (Throwable th2) {
            this.f1871b = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m1327v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM19441g = AbstractC10177l0.m19441g(str, "    ");
        C0481p1 c0481p1 = this.f1872c;
        ArrayList arrayList = c0481p1.f2037a;
        String strM19441g2 = AbstractC10177l0.m19441g(str, "    ");
        HashMap map = c0481p1.f2038b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0477o1 c0477o1 : map.values()) {
                printWriter.print(str);
                if (c0477o1 != null) {
                    Fragment fragment = c0477o1.f2024c;
                    printWriter.println(fragment);
                    fragment.dump(strM19441g2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i11 = 0; i11 < size2; i11++) {
                Fragment fragment2 = (Fragment) arrayList.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.f1874e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i12 = 0; i12 < size; i12++) {
                Fragment fragment3 = (Fragment) this.f1874e.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.f1873d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i13 = 0; i13 < size3; i13++) {
                C0419a c0419a = (C0419a) this.f1873d.get(i13);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i13);
                printWriter.print(": ");
                printWriter.println(c0419a.toString());
                c0419a.m1256h(strM19441g, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1880k.get());
        synchronized (this.f1870a) {
            try {
                int size4 = this.f1870a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i14 = 0; i14 < size4; i14++) {
                        Object obj = (InterfaceC0429c1) this.f1870a.get(i14);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i14);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1892w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1893x);
        if (this.f1894y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1894y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1891v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1861H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1862I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f1863J);
        if (this.f1860G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1860G);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1328w() {
        Iterator it = m1309e().iterator();
        while (it.hasNext()) {
            ((C0479p) it.next()).m1416i();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m1329x(InterfaceC0429c1 interfaceC0429c1, boolean z9) {
        if (!z9) {
            if (this.f1892w == null) {
                if (!this.f1863J) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f1861H || this.f1862I) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1870a) {
            try {
                if (this.f1892w == null) {
                    if (!z9) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f1870a.add(interfaceC0429c1);
                    m1298W();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m1330y(boolean z9) {
        if (this.f1871b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1892w == null) {
            if (!this.f1863J) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1892w.f2047c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z9 && (this.f1861H || this.f1862I)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1865L == null) {
            this.f1865L = new ArrayList();
            this.f1866M = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m1331z(boolean z9) {
        boolean zMo1249a;
        C0419a c0419a;
        m1330y(z9);
        if (!this.f1878i && (c0419a = this.f1877h) != null) {
            c0419a.f1795s = false;
            c0419a.m1252d();
            if (m1276J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f1877h + " as part of execPendingActions for actions " + this.f1870a);
            }
            this.f1877h.m1254f(false, false);
            this.f1870a.add(0, this.f1877h);
            Iterator it = this.f1877h.f1777a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C0485q1) it.next()).f2050b;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.f1877h = null;
        }
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = this.f1865L;
            ArrayList arrayList2 = this.f1866M;
            synchronized (this.f1870a) {
                if (this.f1870a.isEmpty()) {
                    zMo1249a = false;
                } else {
                    try {
                        int size = this.f1870a.size();
                        zMo1249a = false;
                        for (int i11 = 0; i11 < size; i11++) {
                            zMo1249a |= ((InterfaceC0429c1) this.f1870a.get(i11)).mo1249a(arrayList, arrayList2);
                        }
                        this.f1870a.clear();
                        this.f1892w.f2047c.removeCallbacks(this.f1869P);
                    } catch (Throwable th2) {
                        this.f1870a.clear();
                        this.f1892w.f2047c.removeCallbacks(this.f1869P);
                        throw th2;
                    }
                }
            }
            if (!zMo1249a) {
                break;
            }
            z11 = true;
            this.f1871b = true;
            try {
                m1295T(this.f1865L, this.f1866M);
                m1307d();
            } catch (Throwable th3) {
                m1307d();
                throw th3;
            }
        }
        m1310e0();
        if (this.f1864K) {
            this.f1864K = false;
            m1306c0();
        }
        this.f1872c.f2038b.values().removeAll(Collections.singleton(null));
        return z11;
    }
}
