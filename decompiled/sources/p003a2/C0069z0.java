package p003a2;

import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.InterfaceC0537g1;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.AbstractC6419x;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import mu.C7340w;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p025b2.C0984d;
import p025b2.C0988h;
import p040c0.C1311x;
import p041c1.C1317b;
import p041c1.InterfaceC1325j;
import p041c1.InterfaceC1328m;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.C1416c;
import p042c2.C1433h0;
import p042c2.C1436i0;
import p042c2.C1454o0;
import p042c2.C1460q0;
import p042c2.C1466s0;
import p042c2.EnumC1427f0;
import p076cs.AbstractC3531e;
import p079d0.C3629b0;
import p079d0.C3669s;
import p080d1.C3717w;
import p080d1.C3718x;
import p081d2.AbstractC3740e1;
import p108e0.C4155w0;
import p135f1.AbstractC4518k;
import p154fs.C4872r;
import p206i0.C5563j0;
import p254k0.C6252e;
import p255k1.AbstractC6258e;
import p255k1.C6263j;
import p255k1.C6274u;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7048f0;
import p306m8.C7238b;
import p311n0.C7435g;
import p359ow.C8056e;
import p363p0.C8075a;
import p363p0.C8076b;
import p365p2.C8107c;
import p382q0.C8418m2;
import p450t0.C9619a1;
import p450t0.C9627c1;
import p450t0.C9652k0;
import p450t0.C9653k1;
import p450t0.C9655l0;
import p450t0.C9676s0;
import p450t0.EnumC9644h1;
import p452t2.C9709b;
import p455t6.C9758k;
import p474u9.AbstractC10265t5;
import p492v0.C10626a;
import p492v0.C10629d;
import p493v1.C10638e;
import p494v2.InterfaceC10641b;
import p600z.C12957x;
import p600z.C12958y;
import tm.C9809a;

/* JADX INFO: renamed from: a2.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0069z0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f147b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f148c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0069z0(int i11, Object obj) {
        super(0);
        this.f147b = i11;
        this.f148c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0298 A[Catch: all -> 0x02ad, LOOP:3: B:98:0x0254->B:109:0x0298, LOOP_END, TryCatch #2 {all -> 0x02ad, blocks: (B:92:0x0239, B:94:0x023f, B:95:0x0242, B:98:0x0254, B:100:0x0269, B:102:0x0275, B:104:0x027f, B:106:0x028d, B:111:0x029f, B:109:0x0298), top: B:299:0x0239, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x029f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object, t0.l0] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.Object[]] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean zM14098i;
        Boolean boolM14080B;
        Object[] objArr;
        InterfaceC0898k interfaceC0898kM18815t;
        switch (this.f147b) {
            case 0:
                C0023e0 c0023e0M79a = ((C0024e1) this.f148c).m79a();
                C1433h0 c1433h0 = c0023e0M79a.f64a;
                if (c0023e0M79a.f63Z != ((C10626a) c1433h0.m3181q()).f42449a.f42457c) {
                    Iterator it = c0023e0M79a.f69f.entrySet().iterator();
                    while (it.hasNext()) {
                        ((C0060v) ((Map.Entry) it.next()).getValue()).f120d = true;
                    }
                    if (!c1433h0.f5764q2.f5912d) {
                        C1433h0.m3144T(c1433h0, false, 7);
                    }
                }
                return Unit.f28134a;
            case 1:
                return AbstractC0568v0.m1522g((InterfaceC0537g1) this.f148c);
            case 2:
                C0984d c0984d = (C0984d) this.f148c;
                C10629d c10629d = c0984d.f4119c;
                C10629d c10629d2 = c0984d.f4118b;
                C10629d c10629d3 = c0984d.f4121e;
                int i11 = 0;
                c0984d.f4122f = false;
                HashSet hashSet = new HashSet();
                C10629d c10629d4 = c0984d.f4120d;
                int i12 = c10629d4.f42457c;
                if (i12 > 0) {
                    Object[] objArr2 = c10629d4.f42455a;
                    int i13 = 0;
                    do {
                        C1433h0 c1433h1 = (C1433h0) objArr2[i13];
                        C0988h c0988h = (C0988h) c10629d3.f42455a[i13];
                        AbstractC4518k abstractC4518k = (AbstractC4518k) c1433h1.f5763p2.f389f;
                        if (abstractC4518k.f22173Y) {
                            C0984d.m2535b(abstractC4518k, c0988h, hashSet);
                        }
                        i13++;
                    } while (i13 < i12);
                }
                c10629d4.m19935h();
                c10629d3.m19935h();
                int i14 = c10629d2.f42457c;
                if (i14 > 0) {
                    Object[] objArr3 = c10629d2.f42455a;
                    do {
                        C1416c c1416c = (C1416c) objArr3[i11];
                        C0988h c0988h2 = (C0988h) c10629d.f42455a[i11];
                        if (c1416c.f22173Y) {
                            C0984d.m2535b(c1416c, c0988h2, hashSet);
                        }
                        i11++;
                    } while (i11 < i14);
                }
                c10629d2.m19935h();
                c10629d.m19935h();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C1416c) it2.next()).m3103x0();
                }
                return Unit.f28134a;
            case 3:
                C1317b c1317b = (C1317b) this.f148c;
                InterfaceC1328m interfaceC1328m = c1317b.f5433a;
                Object obj = c1317b.f5436d;
                if (obj != null) {
                    return interfaceC1328m.mo2213b(c1317b, obj);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 4:
                C1466s0 c1466s0 = ((C1433h0) this.f148c).f5764q2;
                c1466s0.f5926r.f5887n2 = true;
                C1454o0 c1454o0 = c1466s0.f5927s;
                if (c1454o0 != null) {
                    c1454o0.f5856k2 = true;
                }
                return Unit.f28134a;
            case 5:
                C1460q0 c1460q0 = (C1460q0) this.f148c;
                C1466s0 c1466s1 = c1460q0.f5898x2;
                C1433h0 c1433h2 = c1466s1.f5909a;
                int i15 = 0;
                c1466s1.f5919k = 0;
                C10629d c10629dM3187w = c1466s1.f5909a.m3187w();
                int i16 = c10629dM3187w.f42457c;
                if (i16 > 0) {
                    Object[] objArr4 = c10629dM3187w.f42455a;
                    int i17 = 0;
                    do {
                        C1460q0 c1460q1 = ((C1433h0) objArr4[i17]).f5764q2.f5926r;
                        c1460q1.f5892s = c1460q1.f5872H;
                        c1460q1.f5872H = EnumC1814f0.EDITION_MAX_VALUE;
                        c1460q1.f5884k2 = false;
                        if (c1460q1.f5875Q == EnumC1427f0.InLayoutBlock) {
                            c1460q1.f5875Q = EnumC1427f0.NotUsed;
                        }
                        i17++;
                    } while (i17 < i16);
                }
                C10629d c10629dM3187w2 = c1433h2.m3187w();
                int i18 = c10629dM3187w2.f42457c;
                if (i18 > 0) {
                    Object[] objArr5 = c10629dM3187w2.f42455a;
                    int i19 = 0;
                    do {
                        ((C1433h0) objArr5[i19]).f5764q2.f5926r.f5885l2.f5789d = false;
                        i19++;
                    } while (i19 < i18);
                }
                c1460q0.mo3070g().mo3235k0().mo102b();
                C10629d c10629dM3187w3 = c1433h2.m3187w();
                int i21 = c10629dM3187w3.f42457c;
                if (i21 > 0) {
                    Object[] objArr6 = c10629dM3187w3.f42455a;
                    int i22 = 0;
                    do {
                        C1433h0 c1433h3 = (C1433h0) objArr6[i22];
                        if (c1433h3.f5764q2.f5926r.f5892s != c1433h3.m3185u()) {
                            c1433h2.m3156K();
                            c1433h2.m3190z();
                            if (c1433h3.m3185u() == Integer.MAX_VALUE) {
                                c1433h3.f5764q2.f5926r.m3277g0();
                            }
                        }
                        i22++;
                    } while (i22 < i21);
                }
                C10629d c10629dM3187w4 = c1433h2.m3187w();
                int i23 = c10629dM3187w4.f42457c;
                if (i23 > 0) {
                    Object[] objArr7 = c10629dM3187w4.f42455a;
                    do {
                        C1436i0 c1436i0 = ((C1433h0) objArr7[i15]).f5764q2.f5926r.f5885l2;
                        c1436i0.f5790e = c1436i0.f5789d;
                        i15++;
                    } while (i15 < i23);
                }
                return Unit.f28134a;
            case 6:
                C1466s0 c1466s2 = (C1466s0) this.f148c;
                c1466s2.m3295a().mo94z(c1466s2.f5928t);
                return Unit.f28134a;
            case 7:
                ?? r1 = (Function1) this.f148c;
                C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                r1.invoke(c7048f0);
                c7048f0.f30172h2 = c7048f0.f30161Q.mo10897a(c7048f0.f30164Y, c7048f0.f30162V1, c7048f0.f30165Z);
                return Unit.f28134a;
            case 8:
                CoroutineContext coroutineContextM19535a = AbstractC10265t5.m19535a(null);
                AbstractC3531e abstractC3531e = (AbstractC3531e) this.f148c;
                return coroutineContextM19535a.mo2091j(abstractC3531e.f19321b).mo2091j(new C0868a0(abstractC3531e.f19320a.concat("-context")));
            case 9:
                ((C3669s) this.f148c).f19724l2.invoke();
                return Boolean.TRUE;
            case 10:
                C3629b0 c3629b0 = (C3629b0) this.f148c;
                C6263j c6263j = C6263j.f27718f;
                AbstractC4518k abstractC4518kM3121f = c3629b0.f22174a;
                C10629d c10629d5 = null;
                while (true) {
                    zM14098i = false;
                    int i24 = 0;
                    zM14098i = false;
                    zM14098i = false;
                    if (abstractC4518kM3121f == null) {
                        AbstractC4518k abstractC4518k2 = c3629b0.f22174a;
                        if (!abstractC4518k2.f22173Y) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C10629d c10629d6 = new C10629d(new AbstractC4518k[16]);
                        AbstractC4518k abstractC4518k3 = abstractC4518k2.f22179f;
                        if (abstractC4518k3 == null) {
                            AbstractC1426f.m3117b(c10629d6, abstractC4518k2);
                        } else {
                            c10629d6.m19930b(abstractC4518k3);
                        }
                        while (c10629d6.m19940m()) {
                            AbstractC4518k abstractC4518kM3121f2 = (AbstractC4518k) c10629d6.m19942o(c10629d6.f42457c - 1);
                            if ((abstractC4518kM3121f2.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                AbstractC1426f.m3117b(c10629d6, abstractC4518kM3121f2);
                            } else {
                                while (true) {
                                    if (abstractC4518kM3121f2 == null) {
                                        continue;
                                    } else if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        C10629d c10629d7 = null;
                                        while (true) {
                                            if (abstractC4518kM3121f2 == null) {
                                                continue;
                                            } else if (abstractC4518kM3121f2 instanceof C6274u) {
                                                C6274u c6274u = (C6274u) abstractC4518kM3121f2;
                                                if (c6274u.m14122v0().f27720a) {
                                                    boolM14080B = AbstractC6258e.m14080B(c6274u);
                                                    if (boolM14080B != null) {
                                                    }
                                                } else {
                                                    zM14098i = AbstractC6258e.m14098i(c6274u, 7, c6263j);
                                                }
                                            } else {
                                                if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                                    int i25 = 0;
                                                    for (AbstractC4518k abstractC4518k4 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k4 != null; abstractC4518k4 = abstractC4518k4.f22179f) {
                                                        if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                            i25++;
                                                            if (i25 == 1) {
                                                                abstractC4518kM3121f2 = abstractC4518k4;
                                                            } else {
                                                                if (c10629d7 == null) {
                                                                    c10629d7 = new C10629d(new AbstractC4518k[16]);
                                                                }
                                                                if (abstractC4518kM3121f2 != null) {
                                                                    c10629d7.m19930b(abstractC4518kM3121f2);
                                                                    abstractC4518kM3121f2 = null;
                                                                }
                                                                c10629d7.m19930b(abstractC4518k4);
                                                            }
                                                        }
                                                    }
                                                    if (i25 == 1) {
                                                    }
                                                }
                                                abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d7);
                                            }
                                        }
                                    } else {
                                        abstractC4518kM3121f2 = abstractC4518kM3121f2.f22179f;
                                    }
                                }
                            }
                        }
                    } else if (abstractC4518kM3121f instanceof C6274u) {
                        C6274u c6274u2 = (C6274u) abstractC4518kM3121f;
                        if (c6274u2.m14122v0().f27720a) {
                            boolM14080B = AbstractC6258e.m14080B(c6274u2);
                            if (boolM14080B != null) {
                            }
                        } else {
                            zM14098i = AbstractC6258e.m14098i(c6274u2, 7, c6263j);
                        }
                    } else {
                        if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                            for (AbstractC4518k abstractC4518k5 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k5 != null; abstractC4518k5 = abstractC4518k5.f22179f) {
                                if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                    i24++;
                                    if (i24 == 1) {
                                        abstractC4518kM3121f = abstractC4518k5;
                                    } else {
                                        if (c10629d5 == null) {
                                            c10629d5 = new C10629d(new AbstractC4518k[16]);
                                        }
                                        if (abstractC4518kM3121f != null) {
                                            c10629d5.m19930b(abstractC4518kM3121f);
                                            abstractC4518kM3121f = null;
                                        }
                                        c10629d5.m19930b(abstractC4518k5);
                                    }
                                }
                            }
                            if (i24 == 1) {
                            }
                        }
                        abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d5);
                    }
                    return Boolean.valueOf(zM14098i);
                }
                zM14098i = boolM14080B.booleanValue();
                return Boolean.valueOf(zM14098i);
            case 11:
                break;
            case 12:
                C4155w0 c4155w0 = (C4155w0) this.f148c;
                c4155w0.f21216t2.f21132a = new C1311x(new C9809a((InterfaceC10641b) AbstractC1426f.m3124i(c4155w0, AbstractC3740e1.f20008f)));
                return Unit.f28134a;
            case 13:
                return Boolean.valueOf(((C4872r) this.f148c).f23277c);
            case 14:
                return new C5563j0((InterfaceC1325j) this.f148c, C7340w.f30922a);
            case 15:
                C6252e c6252e = (C6252e) this.f148c;
                c6252e.f27700z2.invoke(Boolean.valueOf(!c6252e.f27699y2));
                return Unit.f28134a;
            case 16:
                C7435g c7435g = (C7435g) this.f148c;
                c7435g.f31115p2 = null;
                AbstractC1426f.m3131p(c7435g);
                AbstractC1426f.m3130o(c7435g);
                AbstractC1426f.m3129n(c7435g);
                return Boolean.TRUE;
            case 17:
                C9619a1 c9619a1 = ((C8075a) this.f148c).f34145M;
                c9619a1.setValue(Boolean.valueOf(!((Boolean) c9619a1.getValue()).booleanValue()));
                return Unit.f28134a;
            case 18:
                AbstractC1426f.m3129n((C8076b) this.f148c);
                return Unit.f28134a;
            case 19:
                Object systemService = ((C8107c) this.f148c).f34291a.getContext().getSystemService("input_method");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 20:
                return new BaseInputConnection(((C8107c) this.f148c).f34291a, false);
            case 21:
                ((Boolean) ((C8418m2) this.f148c).f35705i.getValue()).booleanValue();
                return Unit.f28134a;
            case 22:
                throw null;
            case 23:
                C8056e c8056e = (C8056e) this.f148c;
                Class<?> clsLoadClass = ((ClassLoader) c8056e.f34116b).loadClass("androidx.window.extensions.WindowExtensionsProvider");
                AbstractC6405j.m14277e(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                Method getWindowExtensionsMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = ((ClassLoader) c8056e.f34116b).loadClass("androidx.window.extensions.WindowExtensions");
                AbstractC6405j.m14277e(clsLoadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                AbstractC6405j.m14277e(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                return Boolean.valueOf(getWindowExtensionsMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(getWindowExtensionsMethod.getModifiers()));
            case 24:
                ArrayList arrayList = ((C9627c1) this.f148c).f39758a;
                C12957x c12957x = new C12957x(arrayList.size());
                int size = arrayList.size();
                for (int i26 = 0; i26 < size; i26++) {
                    ?? M15782l = (C9655l0) arrayList.get(i26);
                    Object obj2 = M15782l.f39860b;
                    int i27 = M15782l.f39859a;
                    Object c9652k0 = obj2 != null ? new C9652k0(Integer.valueOf(i27), M15782l.f39860b) : Integer.valueOf(i27);
                    int iM22489d = c12957x.m22489d(c9652k0);
                    boolean z9 = iM22489d < 0;
                    Object obj3 = z9 ? null : c12957x.f47923c[iM22489d];
                    if (obj3 != null) {
                        if (AbstractC6419x.m14303h(obj3)) {
                            List listM14297b = AbstractC6419x.m14297b(obj3);
                            listM14297b.add(M15782l);
                            M15782l = listM14297b;
                        } else {
                            M15782l = AbstractC7333p.m15782l(obj3, M15782l);
                        }
                    }
                    if (z9) {
                        int i28 = ~iM22489d;
                        c12957x.f47922b[i28] = c9652k0;
                        c12957x.f47923c[i28] = M15782l;
                    } else {
                        c12957x.f47923c[iM22489d] = M15782l;
                    }
                }
                return new C9676s0(c12957x);
            case 25:
                C9653k1 c9653k1 = (C9653k1) this.f148c;
                synchronized (c9653k1.f39838b) {
                    interfaceC0898kM18815t = c9653k1.m18815t();
                    if (((EnumC9644h1) c9653k1.f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) <= 0) {
                        throw AbstractC0878d0.m2359a("Recomposer shutdown; frame clock awaiter will never resume", c9653k1.f39840d);
                    }
                }
                if (interfaceC0898kM18815t != null) {
                    ((C0904m) interfaceC0898kM18815t).resumeWith(Unit.f28134a);
                }
                return Unit.f28134a;
            case 26:
                C9619a1 c9619a2 = ((C9709b) this.f148c).f40078b;
                if (((C6521f) c9619a2.getValue()).f28610a == 9205357640488583168L || C6521f.m14540e(((C6521f) c9619a2.getValue()).f28610a)) {
                    return null;
                }
                long j11 = ((C6521f) c9619a2.getValue()).f28610a;
                throw null;
            case 27:
                C9758k c9758k = (C9758k) this.f148c;
                return BigInteger.valueOf(c9758k.f40126a).shiftLeft(32).or(BigInteger.valueOf(c9758k.f40127b)).shiftLeft(32).or(BigInteger.valueOf(c9758k.f40128c));
            case 28:
                return (CoroutineScope) ((C7238b) this.f148c).f30699d;
            default:
                return ((C10638e) this.f148c).m19953v0();
        }
        do {
            C3718x c3718x = (C3718x) this.f148c;
            synchronized (c3718x.f19894f) {
                try {
                    if (!c3718x.f19891c) {
                        c3718x.f19891c = true;
                        try {
                            C10629d c10629d8 = c3718x.f19894f;
                            int i29 = c10629d8.f42457c;
                            if (i29 > 0) {
                                Object[] objArr8 = c10629d8.f42455a;
                                int i31 = 0;
                                while (true) {
                                    C3717w c3717w = (C3717w) objArr8[i31];
                                    C12958y c12958y = c3717w.f19883g;
                                    Function1 function1 = c3717w.f19877a;
                                    Object[] objArr9 = c12958y.f47928b;
                                    long[] jArr = c12958y.f47927a;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        int i32 = 0;
                                        while (true) {
                                            long j12 = jArr[i32];
                                            objArr = objArr8;
                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i33 = 8;
                                                int i34 = 8 - ((~(i32 - length)) >>> 31);
                                                int i35 = 0;
                                                while (i35 < i34) {
                                                    if ((j12 & 255) < 128) {
                                                        function1.invoke(objArr9[(i32 << 3) + i35]);
                                                    }
                                                    j12 >>= i33;
                                                    i35++;
                                                    i33 = i33;
                                                }
                                                if (i34 == i33) {
                                                    if (i32 != length) {
                                                        i32++;
                                                        objArr8 = objArr;
                                                    }
                                                }
                                            } else if (i32 != length) {
                                                i32++;
                                                objArr8 = objArr;
                                            }
                                        }
                                    } else {
                                        objArr = objArr8;
                                    }
                                    c12958y.m22496b();
                                    i31++;
                                    if (i31 < i29) {
                                        objArr8 = objArr;
                                    }
                                }
                            }
                            c3718x.f19891c = false;
                        } catch (Throwable th2) {
                            c3718x.f19891c = false;
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } while (C3718x.m11003a((C3718x) this.f148c));
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0069z0(AbstractC7044d0 abstractC7044d0, long j11) {
        super(0);
        this.f147b = 22;
        this.f148c = abstractC7044d0;
    }
}
