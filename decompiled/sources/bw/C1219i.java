package bw;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import com.google.protobuf.AbstractC1880k6;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import cw.C3573j;
import cw.InterfaceC3574k;
import cz.C3604m;
import ec.AbstractC4224c;
import g10.C5031p;
import gn.C5142a;
import gn.C5143b;
import gn.C5144c;
import hn.C5429a;
import hn.C5430b;
import ie.C5674a;
import in.C5686a;
import in.C5687b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p010a9.C0178c;
import p010a9.C0179d;
import p038bx.AbstractC1226e;
import p077ct.C3552m;
import p115e8.C4208e;
import p124en.C4275b;
import p143f9.C4679l;
import p152fn.C4757a;
import p202hx.AbstractC5486a0;
import p202hx.AbstractC5494e0;
import p202hx.AbstractC5514y;
import p202hx.C5488b0;
import p202hx.C5490c0;
import p202hx.C5492d0;
import p202hx.C5500k;
import p202hx.C5502m;
import p251jx.C6208a;
import p251jx.C6229v;
import p257k3.AbstractC6317a;
import p271kx.C6450j;
import p271kx.C6455o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6984e;
import p295lx.C6987f0;
import p295lx.C6989g0;
import p295lx.C6990h;
import p295lx.C6993i0;
import p295lx.C6998l;
import p295lx.C7000m;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p306m8.C7238b;
import p319n8.C7514b;
import p327nv.AbstractC7661a;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p334o2.C7783n;
import p339o8.C7833a;
import p339o8.C7834b;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8047q;
import p370p8.C8193h;
import p370p8.C8194i;
import p370p8.C8195j;
import p370p8.C8196k;
import p370p8.C8197l;
import p370p8.C8199n;
import p370p8.EnumC8201p;
import p370p8.EnumC8205t;
import p370p8.EnumC8206u;
import p370p8.EnumC8208w;
import p378pv.AbstractC8284l;
import p378pv.C8280h;
import p389q8.C8540a;
import p389q8.C8541b;
import p389q8.C8544e;
import p403qr.C8617c2;
import p403qr.C8626f1;
import p418r8.C8916a;
import p418r8.C8921f;
import p418r8.EnumC8918c;
import p418r8.InterfaceC8923h;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10177l0;
import p488uv.AbstractC10433f;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p499v8.C10725d;
import p504vm.C10762a;
import p521w8.C10940b;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p522w9.AbstractC11168la;
import p522w9.AbstractC11187ma;
import p522w9.AbstractC11273r1;
import p522w9.AbstractC11400y1;
import p534wx.AbstractC11564l;
import p534wx.C11569q;
import p544x8.InterfaceC11652c;
import p545x9.AbstractC11722f8;
import p545x9.AbstractC11732g6;
import p545x9.AbstractC11738h0;
import p545x9.AbstractC11879s9;
import p577y8.InterfaceC12294a;
import p578y9.AbstractC12580pf;
import p609zb.C13075b;
import pw.C8330r0;
import pw.C8334t0;
import pw.C8344y0;
import pw.EnumC8328q0;
import q00.AbstractC8471a;
import rw.AbstractC9242d;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.C9537c;
import sv.C9541g;
import sv.C9543i;
import sv.InterfaceC9542h;
import t00.C9699a;
import zw.C13194f;
import zw.C13197i;
import zw.C13207s;
import zw.C13209u;

/* JADX INFO: renamed from: bw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C1219i implements InterfaceC7675n {

    /* JADX INFO: renamed from: H */
    public Object f5117H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5118a;

    /* JADX INFO: renamed from: b */
    public Object f5119b;

    /* JADX INFO: renamed from: c */
    public Object f5120c;

    /* JADX INFO: renamed from: d */
    public Object f5121d;

    /* JADX INFO: renamed from: e */
    public Object f5122e;

    /* JADX INFO: renamed from: f */
    public Object f5123f;

    /* JADX INFO: renamed from: s */
    public Object f5124s;

    public /* synthetic */ C1219i(int i11, boolean z9) {
        this.f5118a = i11;
    }

    /* JADX INFO: renamed from: A */
    public static final ArrayList m2910A(C8334t0 c8334t0, C1219i c1219i) {
        List list = c8334t0.f35262d;
        AbstractC6405j.m14277e(list, "getArgumentList(...)");
        C8334t0 c8334t0M21004h = AbstractC11722f8.m21004h(c8334t0, (C0178c) ((C5502m) c1219i.f5119b).f25311d);
        Iterable iterableM2910A = c8334t0M21004h != null ? m2910A(c8334t0M21004h, c1219i) : null;
        if (iterableM2910A == null) {
            iterableM2910A = C7339v.f30921a;
        }
        return AbstractC7332o.m15744f0(list, iterableM2910A);
    }

    /* JADX INFO: renamed from: B */
    public static C6993i0 m2911B(List list, InterfaceC9542h interfaceC9542h, InterfaceC7001m0 interfaceC7001m0, InterfaceC9209l interfaceC9209l) {
        C6993i0 c6993i0M14342m;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C6998l) it.next()).getClass();
            if (interfaceC9542h.isEmpty()) {
                C6993i0.f30074b.getClass();
                c6993i0M14342m = C6993i0.f30075c;
            } else {
                C6455o c6455o = C6993i0.f30074b;
                List listM15779i = AbstractC7333p.m15779i(new C6990h(interfaceC9542h));
                c6455o.getClass();
                c6993i0M14342m = C6455o.m14342m(listM15779i);
            }
            arrayList.add(c6993i0M14342m);
        }
        ArrayList arrayListM15776f = AbstractC7333p.m15776f(arrayList);
        C6993i0.f30074b.getClass();
        return C6455o.m14342m(arrayListM15776f);
    }

    /* JADX INFO: renamed from: D */
    public static final InterfaceC9196f m2912D(C1219i c1219i, C8334t0 c8334t0, int i11) {
        C5502m c5502m = (C5502m) c1219i.f5119b;
        C10469b c10469bM20675a = AbstractC11400y1.m20675a((InterfaceC9244f) c5502m.f25309b, i11);
        C11569q c11569qM20817j = AbstractC11564l.m20817j(AbstractC11564l.m20814g(c8334t0, new C5488b0(2, c1219i)), C5490c0.f25266b);
        ArrayList arrayList = new ArrayList();
        Iterator it = c11569qM20817j.iterator();
        while (true) {
            C3552m c3552m = (C3552m) it;
            if (!c3552m.hasNext()) {
                break;
            }
            arrayList.add(c3552m.next());
        }
        int iM20809b = AbstractC11564l.m20809b(AbstractC11564l.m20814g(c10469bM20675a, C5492d0.f25269b));
        while (arrayList.size() < iM20809b) {
            arrayList.add(0);
        }
        return ((C5500k) c5502m.f25308a).f25292l.m2235U(c10469bM20675a, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02de A[LOOP:2: B:25:0x0085->B:136:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x012f A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m2913a(ArrayList arrayList, boolean z9, float f11) {
        C4208e[] c4208eArr;
        int i11;
        float f12;
        float f13;
        int i12;
        boolean zM12161z;
        boolean z11;
        int size = arrayList.size();
        C4208e[] c4208eArr2 = new C4208e[size];
        boolean z12 = false;
        int i13 = 0;
        while (i13 < size) {
            C4208e[] c4208eArr3 = c4208eArr2;
            C4208e c4208e = new C4208e(18);
            c4208eArr3[i13] = c4208e;
            c4208e.m11649B();
            C5144c c5144c = (C5144c) arrayList.get(i13);
            if (z9) {
                z11 = false;
                ((float[]) c4208eArr3[i13].f21324b)[0] = c5144c.f24094a.x;
            } else {
                z11 = false;
                ((float[]) c4208eArr3[i13].f21324b)[0] = c5144c.f24094a.y;
            }
            i13++;
            z12 = z11;
            c4208eArr2 = c4208eArr3;
        }
        C4679l c4679l = new C4679l(20, false);
        c4679l.f22897b = new C5674a();
        C5674a c5674a = new C5674a();
        int i14 = 1;
        c5674a.f25802a = 1;
        c5674a.f25803b = size;
        c5674a.f25804c = 10;
        c5674a.f25805d = z12 ? 1 : 0;
        c5674a.f25807f = f11;
        c5674a.f25806e = 0.01f;
        c5674a.f25808g = z12;
        c5674a.f25809h = z12;
        c5674a.f25810i = z12 ? 1 : 0;
        if (size <= 0) {
            Log.e("ART2Net", "Invalid max cluster num in ART2Info");
        } else if (size <= 0) {
            Log.e("ART2Net", "Invalid max feature pattern num in ART2Info");
        } else {
            C5674a c5674a2 = (C5674a) c4679l.f22897b;
            if (c5674a2 == null) {
                Log.e("ART2Net", "ART2Net does not created");
            } else {
                c5674a2.m13203a();
            }
            c4679l.f22897b = c5674a;
            c4679l.f22898c = new C8626f1[size];
            int i15 = z12 ? 1 : 0;
            while (i15 < size) {
                C4208e[] c4208eArr4 = c4208eArr2;
                C8626f1[] c8626f1Arr = (C8626f1[]) c4679l.f22898c;
                C8626f1 c8626f1 = new C8626f1();
                c8626f1.f36354b = null;
                c8626f1.f36355c = null;
                c8626f1.f36353a = 0;
                c8626f1Arr[i15] = c8626f1;
                c8626f1.f36354b = new C4208e(18);
                c8626f1.f36355c = new C4208e(18);
                ((C4208e) c8626f1.f36354b).m11649B();
                ((C4208e) c8626f1.f36355c).m11649B();
                c8626f1.f36353a = 0;
                c8626f1.f36356d = new int[size];
                i15++;
                i14 = i14;
                c4208eArr2 = c4208eArr4;
                z12 = false;
            }
        }
        int i16 = z12 ? 1 : 0;
        int i17 = i16;
        while (true) {
            int i18 = -1;
            if (i16 >= c5674a.f25804c) {
                c4208eArr = c4208eArr2;
                i11 = i14;
                break;
            }
            C5674a c5674a3 = (C5674a) c4679l.f22897b;
            if (c5674a3 == null) {
                Log.e("ART2Net", "ART2Net does not created");
            } else {
                int i19 = c5674a3.f25810i;
                int i21 = z12 ? 1 : 0;
                while (i21 < i19) {
                    C4208e[] c4208eArr5 = c4208eArr2;
                    int i22 = i14;
                    int i23 = i18;
                    C8626f1 c8626f2 = ((C8626f1[]) c4679l.f22898c)[i21];
                    c8626f2.f36353a = 0;
                    C4208e c4208e2 = (C4208e) c8626f2.f36354b;
                    if (c4208e2 == null) {
                        Log.e("ART2Cluster", "Cluster does not created");
                    } else {
                        ((C4208e) c8626f2.f36355c).m11650C(c4208e2);
                    }
                    i21++;
                    i14 = i22;
                    i18 = i23;
                    c4208eArr2 = c4208eArr5;
                    z12 = false;
                }
            }
            int i24 = z12 ? 1 : 0;
            while (true) {
                if (i24 >= size) {
                    c4208eArr = c4208eArr2;
                    i11 = i14;
                    break;
                }
                C4208e c4208e3 = c4208eArr2[i24];
                i11 = i14;
                C5674a c5674a4 = (C5674a) c4679l.f22897b;
                if (c5674a4 == null) {
                    Log.e("ART2Net", "ART2Net does not created");
                } else {
                    if (c5674a4.f25810i == 0) {
                        zM12161z = c4679l.m12161z(c4208e3, i24);
                    } else {
                        C5142a c5142aM12156u = c4679l.m12156u(c4208e3);
                        if (c5142aM12156u != null) {
                            int i25 = c5142aM12156u.f24086a;
                            if (i25 == i18) {
                                c4208eArr = c4208eArr2;
                                zM12161z = false;
                            } else if (c5142aM12156u.f24087b < ((C5674a) c4679l.f22897b).f25807f) {
                                C8626f1 c8626f3 = ((C8626f1[]) c4679l.f22898c)[i25];
                                boolean z13 = false;
                                if (((C4208e) c8626f3.f36354b) == null) {
                                    Log.e("ART2Cluster", "Cluster does not created");
                                } else if (c4208e3 == null) {
                                    Log.e("ART2Cluster", "add feature is null");
                                } else {
                                    int i26 = C4208e.f21322c;
                                    int i27 = 0;
                                    while (true) {
                                        z13 = true;
                                        if (i27 >= i26) {
                                            break;
                                        }
                                        C4208e[] c4208eArr6 = c4208eArr2;
                                        float[] fArr = (float[]) ((C4208e) c8626f3.f36354b).f21324b;
                                        float f14 = fArr[i27];
                                        int i28 = c8626f3.f36353a;
                                        fArr[i27] = ((f14 * i28) + ((float[]) c4208e3.f21324b)[i27]) / (i28 + 1);
                                        i27++;
                                        c4208eArr2 = c4208eArr6;
                                        c8626f3 = c8626f3;
                                    }
                                    int[] iArr = (int[]) c8626f3.f36356d;
                                    int i29 = c8626f3.f36353a;
                                    iArr[i29] = i24;
                                    c8626f3.f36353a = i29 + 1;
                                }
                                zM12161z = z13;
                            } else {
                                c4208eArr = c4208eArr2;
                                zM12161z = c4679l.m12161z(c4208e3, i24);
                            }
                        }
                        if (!zM12161z) {
                            i17 = i11;
                            break;
                        }
                        i24++;
                        i14 = i11;
                        c4208eArr2 = c4208eArr;
                        z12 = false;
                        i18 = -1;
                    }
                    c4208eArr = c4208eArr2;
                    if (!zM12161z) {
                        i17 = i11;
                        break;
                    }
                    i24++;
                    i14 = i11;
                    c4208eArr2 = c4208eArr;
                    z12 = false;
                    i18 = -1;
                }
                c4208eArr = c4208eArr2;
                zM12161z = z12;
                if (!zM12161z) {
                    i17 = i11;
                    break;
                }
                i24++;
                i14 = i11;
                c4208eArr2 = c4208eArr;
                z12 = false;
                i18 = -1;
            }
            if (i17 != 0) {
                break;
            }
            if (c5674a.f25808g) {
                C5674a c5674a5 = (C5674a) c4679l.f22897b;
                if (c5674a5 == null) {
                    Log.e("ART2Net", "ART2Net does not created");
                } else {
                    int i31 = c5674a5.f25810i;
                    int i32 = 0;
                    int i33 = 0;
                    while (i32 < i31) {
                        if (((C8626f1[]) c4679l.f22898c)[i32].f36353a == 0) {
                            int i34 = i32 + 1;
                            while (true) {
                                if (i34 >= i31) {
                                    i12 = i31;
                                    break;
                                }
                                C8626f1[] c8626f1Arr2 = (C8626f1[]) c4679l.f22898c;
                                C8626f1 c8626f4 = c8626f1Arr2[i34];
                                i12 = i31;
                                if (c8626f4.f36353a != 0) {
                                    C8626f1 c8626f5 = c8626f1Arr2[i32];
                                    c8626f1Arr2[i32] = c8626f4;
                                    c8626f1Arr2[i34] = c8626f5;
                                    c8626f5.f36353a = 0;
                                    i33++;
                                    i32 = i34;
                                    break;
                                }
                                i34++;
                                i31 = i12;
                            }
                        } else {
                            i12 = i31;
                            i33++;
                        }
                        i32++;
                        i31 = i12;
                    }
                    ((C5674a) c4679l.f22897b).f25810i = i33;
                }
            }
            if (c5674a.f25809h) {
                C5674a c5674a6 = (C5674a) c4679l.f22897b;
                if (c5674a6 == null) {
                    Log.e("ART2Net", "ART2Net does not created");
                    f12 = -1.0f;
                } else {
                    int i35 = c5674a6.f25810i;
                    int i36 = c5674a6.f25802a;
                    float f15 = 0.0f;
                    for (int i37 = 0; i37 < i35; i37++) {
                        int i38 = 0;
                        while (i38 < i36) {
                            C8626f1 c8626f6 = ((C8626f1[]) c4679l.f22898c)[i37];
                            int i39 = i36;
                            if (((C4208e) c8626f6.f36354b) == null) {
                                Log.e("ART2Cluster", "Cluster does not created");
                                f13 = Float.MAX_VALUE;
                            } else {
                                int i41 = 0;
                                float fAbs = 0.0f;
                                for (int i42 = C4208e.f21322c; i41 < i42; i42 = i42) {
                                    fAbs = Math.abs(((float[]) ((C4208e) c8626f6.f36354b).f21324b)[i41] - ((float[]) ((C4208e) c8626f6.f36355c).f21324b)[i41]) + fAbs;
                                    i41++;
                                }
                                f13 = fAbs;
                            }
                            f15 += f13;
                            i38++;
                            i36 = i39;
                            i35 = i35;
                        }
                    }
                    f12 = f15 / i35;
                    ((C5674a) c4679l.f22897b).getClass();
                }
                if (f12 <= ((C5674a) c4679l.f22897b).f25806e) {
                    break;
                }
            }
            i16++;
            i14 = i11;
            c4208eArr2 = c4208eArr;
            z12 = false;
        }
        for (int i43 = 0; i43 < size; i43++) {
            C5142a c5142aM12156u2 = c4679l.m12156u(c4208eArr[i43]);
            if (c5142aM12156u2 == null || c5142aM12156u2.f24086a == -1) {
                return;
            }
            C5144c c5144c2 = (C5144c) arrayList.get(i43);
            if (z9) {
                c5144c2.f24094a.x = ((float[]) ((C4208e) ((C8626f1[]) c4679l.f22898c)[c5142aM12156u2.f24086a].f36354b).f21324b)[0];
            } else {
                c5144c2.f24094a.y = ((float[]) ((C4208e) ((C8626f1[]) c4679l.f22898c)[c5142aM12156u2.f24086a].f36354b).f21324b)[0];
            }
        }
        int i44 = i11;
        while (i44 < arrayList.size()) {
            PointF pointF = ((C5144c) arrayList.get(i44 - 1)).f24094a;
            PointF pointF2 = ((C5144c) arrayList.get(i44)).f24094a;
            if (pointF.x == pointF2.x && pointF.y == pointF2.y) {
                Log.i("SmartClipLibrary", "Remove Redundant Point");
                arrayList.remove(i44);
                i44--;
            }
            i11 = 1;
            i44++;
        }
        int size2 = arrayList.size();
        int i45 = i11;
        if (size2 > i45) {
            PointF pointF3 = ((C5144c) arrayList.get(0)).f24094a;
            int i46 = size2 - i45;
            PointF pointF4 = ((C5144c) arrayList.get(i46)).f24094a;
            if (pointF3.x == pointF4.x && pointF3.y == pointF4.y) {
                Log.i("SmartClipLibrary", "Remove Redundant Point(Last)");
                arrayList.remove(i46);
            }
        }
        C5674a c5674a7 = (C5674a) c4679l.f22897b;
        if (c5674a7 == null) {
            Log.e("ART2Net", "ART2Net does not created");
        } else {
            c5674a7.m13203a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m2914b(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i11, int i12, int i13) {
        if (AbstractC11168la.m20466c((PointF) arrayList2.get(i12), (PointF) arrayList2.get(i13), false) >= i11) {
            return i13;
        }
        if (((Float) arrayList3.get(i12)).floatValue() < ((Float) arrayList3.get(i13)).floatValue()) {
            arrayList.set(i12, -1);
            return i13;
        }
        arrayList.set(i13, -1);
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6977b0 m2915d(AbstractC6977b0 abstractC6977b0, AbstractC7022x abstractC7022x) {
        AbstractC8039i abstractC8039iM21027e = AbstractC11732g6.m21027e(abstractC6977b0);
        InterfaceC9542h annotations = abstractC6977b0.getAnnotations();
        AbstractC7022x abstractC7022xM21044f = AbstractC11738h0.m21044f(abstractC6977b0);
        List listM21042d = AbstractC11738h0.m21042d(abstractC6977b0);
        List listM15716D = AbstractC7332o.m15716D(AbstractC11738h0.m21045g(abstractC6977b0));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15716D, 10));
        Iterator it = listM15716D.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC7007p0) it.next()).mo15190b());
        }
        return AbstractC11738h0.m21040b(abstractC8039iM21027e, annotations, abstractC7022xM21044f, listM21042d, arrayList, abstractC7022x, true).mo14021u0(abstractC6977b0.mo15124k0());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e2 A[LOOP:5: B:61:0x00f5->B:101:0x01e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:102:0x01ec A[LOOP:6: B:26:0x005b->B:102:0x01ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x012d A[EDGE_INSN: B:116:0x012d->B:71:0x012d BREAK  A[LOOP:5: B:61:0x00f5->B:101:0x01e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0080 A[EDGE_INSN: B:119:0x0080->B:36:0x0080 BREAK  A[LOOP:6: B:26:0x005b->B:102:0x01ec], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[PHI: r15
      0x0072: PHI (r15v3 int) = (r15v2 int), (r15v5 int) binds: [B:35:0x007e, B:31:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX INFO: renamed from: e */
    public static ArrayList m2916e(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i11, float f11) {
        int size;
        int i12;
        int i13;
        int i14;
        int iFloatValue;
        int size2;
        int i15;
        int i16;
        int i17;
        int iFloatValue2;
        int i18 = i11;
        int i19 = 1;
        if (i18 < 1) {
            return null;
        }
        int size3 = arrayList.size();
        ArrayList arrayList4 = new ArrayList();
        int i21 = 0;
        int i22 = 0;
        while (i22 < size3) {
            if (((Integer) arrayList2.get(i22)).intValue() == i19) {
                PointF pointF = (PointF) arrayList.get(i22);
                arrayList4.add(new PointF(pointF.x, pointF.y));
            } else {
                if (i22 >= 0 && i22 < arrayList2.size() && (size = arrayList2.size()) > 0) {
                    int i23 = size - 1;
                    if (i18 <= i23) {
                        i23 = i18;
                    }
                    int i24 = i22 - i23;
                    int i25 = i21;
                    int i26 = i22;
                    int i27 = -1;
                    while (i26 >= i24) {
                        int i28 = i26 - 1;
                        if (i28 < 0) {
                            i28 = (i26 + size) - i19;
                            if (((Integer) arrayList2.get(i28)).intValue() == i19) {
                                break;
                            }
                            i27 = i28;
                            i14 = i27 + 1;
                            if (i14 >= size) {
                                iFloatValue = (int) (((Float) arrayList3.get(i21)).floatValue() + i25);
                            } else {
                                iFloatValue = (int) (((Float) arrayList3.get(i14)).floatValue() + i25);
                            }
                            i25 = iFloatValue;
                            if (i25 > f11) {
                                break;
                            }
                            i26--;
                            i18 = i11;
                            i21 = 0;
                        } else {
                            if (((Integer) arrayList2.get(i28)).intValue() == i19) {
                                break;
                            }
                            i27 = i28;
                            i14 = i27 + 1;
                            if (i14 >= size) {
                                iFloatValue = (int) (((Float) arrayList3.get(i21)).floatValue() + i25);
                            } else {
                                iFloatValue = (int) (((Float) arrayList3.get(i14)).floatValue() + i25);
                            }
                            i25 = iFloatValue;
                            if (i25 > f11) {
                                break;
                                break;
                            }
                            i26--;
                            i18 = i11;
                            i21 = 0;
                        }
                    }
                    i12 = -1;
                    i13 = i27 == -1 ? i22 : i27;
                } else {
                    i12 = -1;
                    i13 = -1;
                }
                if (i13 == i12) {
                    Log.w("SmartClipLibrary", "average[" + i22 + "] : 0 (preIndex==-1)");
                    PointF pointF2 = (PointF) arrayList.get(i22);
                    arrayList4.add(new PointF(pointF2.x, pointF2.y));
                } else {
                    if (i22 >= 0 && (size2 = arrayList2.size()) > 0) {
                        int i29 = size2 - 1;
                        if (i18 <= i29) {
                            i29 = i18;
                        }
                        int i31 = i29 + i22;
                        int i32 = i22 + 1;
                        int i33 = -1;
                        while (true) {
                            if (i32 > i31) {
                                i15 = i19;
                                break;
                            }
                            if (i32 >= size2) {
                                int i34 = i32 - size2;
                                i15 = 1;
                                if (((Integer) arrayList2.get(i34)).intValue() == 1) {
                                    break;
                                }
                                iFloatValue2 = (int) (((Float) arrayList3.get(i34)).floatValue() + i21);
                                i33 = i34;
                                i15 = 1;
                                i21 = iFloatValue2;
                                if (i21 > f11) {
                                    break;
                                }
                                i32++;
                                i19 = i15;
                                size2 = size2;
                            } else {
                                i15 = 1;
                                if (((Integer) arrayList2.get(i32)).intValue() == 1) {
                                    break;
                                }
                                iFloatValue2 = (int) (((Float) arrayList3.get(i32)).floatValue() + i21);
                                i33 = i32;
                                i21 = iFloatValue2;
                                if (i21 > f11) {
                                    break;
                                    break;
                                }
                                i32++;
                                i19 = i15;
                                size2 = size2;
                            }
                        }
                        i16 = -1;
                        i17 = i33 == -1 ? i22 : i33;
                    } else {
                        i15 = i19;
                        i16 = -1;
                        i17 = -1;
                    }
                    if (i17 == i16) {
                        Log.w("SmartClipLibrary", "average[" + i22 + "] : 0 (nextIndex==-1)");
                        PointF pointF3 = (PointF) arrayList.get(i22);
                        arrayList4.add(new PointF(pointF3.x, pointF3.y));
                    } else {
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        int i35 = 0;
                        if (i13 > i22) {
                            while (i13 < size3) {
                                PointF pointF4 = (PointF) arrayList.get(i13);
                                f12 += pointF4.x;
                                f13 += pointF4.y;
                                i35++;
                                i13++;
                            }
                            i13 = 0;
                        }
                        while (i13 < i22) {
                            PointF pointF5 = (PointF) arrayList.get(i13);
                            f12 += pointF5.x;
                            f13 += pointF5.y;
                            i35++;
                            i13++;
                        }
                        if (i17 < i22) {
                            for (int i36 = 0; i36 < i17; i36++) {
                                PointF pointF6 = (PointF) arrayList.get(i36);
                                f12 += pointF6.x;
                                f13 += pointF6.y;
                                i35++;
                            }
                            i17 = size3 - 1;
                        }
                        int i37 = i17;
                        for (int i38 = i22; i38 <= i37; i38++) {
                            if (i38 < size3) {
                                PointF pointF7 = (PointF) arrayList.get(i38);
                                f12 += pointF7.x;
                                f13 += pointF7.y;
                                i35++;
                            }
                        }
                        float f14 = i35;
                        arrayList4.add(new PointF(f12 / f14, f13 / f14));
                    }
                }
                i22++;
                i18 = i11;
                i19 = i15;
                i21 = 0;
            }
            i15 = i19;
            i22++;
            i18 = i11;
            i19 = i15;
            i21 = 0;
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: g */
    public static C4757a m2917g(int i11) {
        C4757a c4757a = new C4757a();
        c4757a.f23134a = 0;
        c4757a.f23136c = 3;
        c4757a.f23137d = 25.0f;
        c4757a.f23138e = true;
        c4757a.f23139f = true;
        c4757a.f23140g = false;
        c4757a.f23141h = 5;
        c4757a.f23135b = false;
        c4757a.f23142i = false;
        c4757a.f23143j = true;
        c4757a.f23144k = false;
        c4757a.f23145l = (int) 10.0f;
        c4757a.f23146m = (int) 80.0f;
        if (i11 == 0) {
            c4757a.f23134a = i11;
            c4757a.f23139f = true;
            return c4757a;
        }
        if (i11 == 1) {
            c4757a.f23134a = i11;
            c4757a.f23139f = true;
            c4757a.f23142i = true;
            c4757a.f23143j = true;
            return c4757a;
        }
        if (i11 == 2) {
            c4757a.f23134a = i11;
            c4757a.f23139f = true;
            c4757a.f23142i = true;
            c4757a.f23143j = false;
            c4757a.f23144k = false;
            c4757a.f23145l = 10;
            c4757a.f23146m = 80;
            return c4757a;
        }
        if (i11 == 3) {
            c4757a.f23134a = i11;
            c4757a.f23140g = true;
            c4757a.f23141h = 15;
            c4757a.f23135b = true;
            c4757a.f23139f = false;
            return c4757a;
        }
        if (i11 == 4) {
            c4757a.f23134a = i11;
            c4757a.f23140g = true;
            c4757a.f23141h = 15;
            c4757a.f23139f = false;
            return c4757a;
        }
        if (i11 != 5) {
            return null;
        }
        c4757a.f23134a = i11;
        c4757a.f23140g = false;
        c4757a.f23141h = 5;
        c4757a.f23139f = true;
        c4757a.f23142i = false;
        c4757a.f23143j = true;
        c4757a.f23144k = true;
        c4757a.f23145l = 50;
        c4757a.f23146m = 30;
        return c4757a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: j */
    public static ArrayList m2918j(ArrayList arrayList, ArrayList arrayList2, float f11, boolean z9, int i11) {
        int i12;
        C5142a c5142a;
        ?? r11;
        int size = arrayList2.size();
        C5142a c5142a2 = null;
        if (size > 0) {
            int size2 = arrayList.size();
            if (size != size2) {
                Log.e("SmartClipLibrary", "The size of result knee point is different");
                return null;
            }
            int i13 = 2;
            if (size2 >= 2) {
                ?? arrayList3 = new ArrayList();
                ?? r12 = 0;
                int i14 = 0;
                while (true) {
                    i12 = 1;
                    if (i14 >= size) {
                        break;
                    }
                    if (1 == ((Integer) arrayList2.get(i14)).intValue()) {
                        PointF pointF = (PointF) arrayList.get(i14);
                        C5144c c5144c = new C5144c();
                        c5144c.f24094a = new PointF(pointF.x, pointF.y);
                        c5144c.f24095b = true;
                        c5144c.f24099f = i14;
                        arrayList3.add(c5144c);
                    }
                    i14++;
                    c5142a2 = null;
                    i13 = 2;
                    r12 = 0;
                }
                if (arrayList3.size() == 0) {
                    PointF pointF2 = (PointF) arrayList.get(r12);
                    C5144c c5144c2 = new C5144c();
                    c5144c2.f24094a = new PointF(pointF2.x, pointF2.y);
                    c5144c2.f24095b = z9;
                    c5144c2.f24099f = r12;
                    arrayList3.add(c5144c2);
                    int i15 = size2 / i13;
                    PointF pointF3 = (PointF) arrayList.get(i15);
                    C5144c c5144c3 = new C5144c();
                    c5144c3.f24094a = new PointF(pointF3.x, pointF3.y);
                    c5144c3.f24095b = z9;
                    c5144c3.f24099f = i15;
                    arrayList3.add(c5144c3);
                    Log.w("SmartClipLibrary", "Knee point is 0, add 2 points(0," + i15 + ")");
                } else if (arrayList3.size() == 1) {
                    int i16 = ((C5144c) arrayList3.get(r12)).f24099f;
                    int i17 = (size2 / 2) + i16;
                    if (i17 >= size2) {
                        i17 -= size2;
                    }
                    PointF pointF4 = (PointF) arrayList.get(i17);
                    C5144c c5144c4 = new C5144c();
                    c5144c4.f24094a = new PointF(pointF4.x, pointF4.y);
                    c5144c4.f24095b = z9;
                    c5144c4.f24099f = i17;
                    arrayList3.add(c5144c4);
                    Log.w("SmartClipLibrary", "Knee point is 1(" + i16 + "), add another points(" + i17 + ")");
                }
                float f12 = i11 * i11;
                int size3 = arrayList3.size();
                ?? r13 = r12;
                while (r13 < size3) {
                    C5144c c5144c5 = (C5144c) arrayList3.get(r13 == true ? 1 : 0);
                    int i18 = (r13 == true ? 1 : 0) + 1;
                    C5144c c5144c6 = i18 >= size3 ? (C5144c) arrayList3.get(r12 == true ? 1 : 0) : (C5144c) arrayList3.get(i18);
                    int i19 = c5144c5.f24099f;
                    int i21 = c5144c6.f24099f;
                    int size4 = arrayList.size();
                    if ((i21 > i19 ? (i21 - i19) + i12 : ((size4 - i19) - i12) + i21) <= i13) {
                        c5142a = c5142a2;
                        r12 = r12 == true ? 1 : 0;
                    } else {
                        PointF pointF5 = (PointF) arrayList.get(i19);
                        PointF pointF6 = (PointF) arrayList.get(i21);
                        c5142a = new C5142a();
                        c5142a.f24087b = 0.0f;
                        c5142a.f24086a = -1;
                        if (i21 > i19) {
                            int i22 = i19 + 1;
                            ?? r14 = r12;
                            while (i22 < i21) {
                                float fM20465b = AbstractC11168la.m20465b(pointF5, pointF6, (PointF) arrayList.get(i22));
                                if (fM20465b > c5142a.f24087b) {
                                    c5142a.f24087b = fM20465b;
                                    c5142a.f24086a = i22;
                                }
                                i22++;
                                r14 = 0;
                            }
                            r11 = r14;
                        } else {
                            int i23 = i19 + 1;
                            while (i23 < size4) {
                                float fM20465b2 = AbstractC11168la.m20465b(pointF5, pointF6, (PointF) arrayList.get(i23));
                                if (fM20465b2 > c5142a.f24087b) {
                                    c5142a.f24087b = fM20465b2;
                                    c5142a.f24086a = i23;
                                }
                                i23++;
                                z9 = z9;
                            }
                            for (int i24 = 0; i24 < i21; i24++) {
                                float fM20465b3 = AbstractC11168la.m20465b(pointF5, pointF6, (PointF) arrayList.get(i24));
                                if (fM20465b3 > c5142a.f24087b) {
                                    c5142a.f24087b = fM20465b3;
                                    c5142a.f24086a = i24;
                                }
                            }
                            r11 = 0;
                        }
                        float fM20466c = AbstractC11168la.m20466c(pointF5, pointF6, r11);
                        float f13 = c5142a.f24087b;
                        r12 = r11;
                        if (f13 <= fM20466c * f11) {
                            r12 = r11;
                            if (f13 <= 50) {
                                c5142a = null;
                                r12 = r11;
                            }
                        }
                    }
                    if (c5142a != null) {
                        PointF pointF7 = (PointF) arrayList.get(c5142a.f24086a);
                        if (i11 > 0) {
                            if (AbstractC11168la.m20466c(pointF7, (PointF) arrayList.get(i19), true) < f12) {
                                Log.w("SmartClipLibrary", "Detected curve point is too close. Skip!");
                                boolean z11 = r12 == true ? 1 : 0;
                                i12 = 1;
                                r12 = z11 ? 1 : 0;
                                r13 = i18;
                                c5142a2 = null;
                                i13 = 2;
                            } else {
                                if (AbstractC11168la.m20466c(pointF7, (PointF) arrayList.get(i21), true) < f12) {
                                    Log.w("SmartClipLibrary", "Detected curve point is too close. Skip!");
                                }
                                c5142a2 = null;
                                i13 = 2;
                                i12 = 1;
                            }
                        }
                        C5144c c5144c7 = new C5144c();
                        c5144c7.f24095b = z9;
                        c5144c7.f24094a = new PointF(pointF7.x, pointF7.y);
                        c5144c7.f24099f = c5142a.f24086a;
                        arrayList3.add(i18, c5144c7);
                        size3 = arrayList3.size();
                        r13 = r13;
                        c5142a2 = null;
                        i13 = 2;
                        i12 = 1;
                    }
                    r13 = i18;
                    c5142a2 = null;
                    i13 = 2;
                    i12 = 1;
                }
                return arrayList3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m2919l(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z9 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C5144c c5144c = (C5144c) arrayList.get(i11);
            if (c5144c.f24096c) {
                return false;
            }
            if (!c5144c.f24095b) {
                z9 = true;
            }
        }
        return !z9;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m2920n(ArrayList arrayList, float f11) {
        int size;
        if (m2919l(arrayList) && (size = arrayList.size()) == 4) {
            int i11 = 0;
            while (i11 < size) {
                C5144c c5144c = (C5144c) arrayList.get(i11);
                C5144c c5144c2 = (C5144c) (i11 == size + (-1) ? arrayList.get(0) : arrayList.get(i11 + 1));
                PointF pointF = c5144c.f24094a;
                float f12 = pointF.x;
                PointF pointF2 = c5144c2.f24094a;
                float f13 = f12 - pointF2.x;
                float f14 = pointF.y - pointF2.y;
                if (Math.abs(f13) <= f11 || Math.abs(f14) <= f11) {
                    i11++;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static ArrayList m2921q(C5143b c5143b) {
        if (c5143b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C5144c c5144c = new C5144c();
        PointF pointF = c5143b.f24088a;
        c5144c.f24094a = new PointF(pointF.x, pointF.y);
        c5144c.f24095b = false;
        c5144c.f24096c = true;
        c5144c.f24097d = true;
        c5144c.f24098e = c5143b;
        c5144c.f24099f = -1;
        arrayList.add(c5144c);
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static Path m2922r(ArrayList arrayList, boolean z9) {
        Path path = new Path();
        int size = arrayList.size();
        if (size < 1) {
            return null;
        }
        int i11 = 0;
        if (!z9) {
            PointF pointF = (PointF) arrayList.get(0);
            path.moveTo(pointF.x, pointF.y);
            int i12 = 1;
            while (i12 < size) {
                PointF pointF2 = (PointF) arrayList.get(i12);
                float f11 = pointF.x;
                float f12 = pointF.y;
                path.quadTo(f11, f12, (pointF2.x + f11) / 2.0f, (pointF2.y + f12) / 2.0f);
                i12++;
                pointF = pointF2;
            }
            PointF pointF3 = (PointF) arrayList.get(size - 1);
            path.moveTo(pointF3.x, pointF3.y);
            path.close();
            return path;
        }
        PointF pointF4 = (PointF) arrayList.get(0);
        PointF pointF5 = (PointF) arrayList.get(size - 1);
        PointF pointF6 = new PointF((pointF4.x + pointF5.x) / 2.0f, (pointF4.y + pointF5.y) / 2.0f);
        path.moveTo(pointF6.x, pointF6.y);
        PointF pointF7 = pointF6;
        while (i11 < size) {
            PointF pointF8 = (PointF) arrayList.get(i11);
            float f13 = pointF7.x;
            float f14 = pointF7.y;
            path.quadTo(f13, f14, (pointF8.x + f13) / 2.0f, (pointF8.y + f14) / 2.0f);
            i11++;
            pointF7 = pointF8;
        }
        float f15 = pointF7.x;
        float f16 = pointF7.y;
        path.quadTo(f15, f16, (pointF6.x + f15) / 2.0f, (pointF6.y + f16) / 2.0f);
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: t */
    public static Path m2923t(int i11, ArrayList arrayList) {
        int size;
        float f11;
        ArrayList arrayList2 = arrayList;
        Path path = new Path();
        if (arrayList2 == null || (size = arrayList2.size()) < 1) {
            return null;
        }
        new PointF();
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        PointF pointF3 = new PointF();
        PointF pointF4 = new PointF();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            C5144c c5144c = (C5144c) arrayList2.get(i13);
            PointF pointF5 = c5144c.f24094a;
            C5144c c5144c2 = i13 == 0 ? (C5144c) arrayList2.get(size - 1) : (C5144c) arrayList2.get(i13 - 1);
            PointF pointF6 = c5144c2.f24094a;
            C5144c c5144c3 = i13 == size + (-1) ? (C5144c) arrayList2.get(i12) : (C5144c) arrayList2.get(i13 + 1);
            PointF pointF7 = c5144c3.f24094a;
            boolean z9 = c5144c.f24095b;
            if (z9 && i11 == 0) {
                if (i13 == 0) {
                    path.moveTo(pointF5.x, pointF5.y);
                }
                if (c5144c3.f24095b) {
                    path.lineTo(pointF7.x, pointF7.y);
                }
            } else {
                if (z9 && i11 > 0) {
                    float fM20466c = AbstractC11168la.m20466c(pointF5, pointF6, false);
                    float f12 = i11;
                    float f13 = f12 <= fM20466c / 2.0f ? f12 / fM20466c : 0.5f;
                    float f14 = 1.0f - f13;
                    pointF.x = (pointF5.x * f14) + (pointF6.x * f13);
                    pointF.y = (pointF5.y * f14) + (pointF6.y * f13);
                    float fM20466c2 = AbstractC11168la.m20466c(pointF5, pointF7, false);
                    f11 = f12 <= fM20466c2 / 2.0f ? f12 / fM20466c2 : 0.5f;
                    float f15 = 1.0f - f11;
                    pointF2.x = (pointF7.x * f11) + (pointF5.x * f15);
                    pointF2.y = (pointF7.y * f11) + (pointF5.y * f15);
                    if (i13 == 0) {
                        path.moveTo(pointF.x, pointF.y);
                    }
                    path.quadTo(pointF5.x, pointF5.y, pointF2.x, pointF2.y);
                    if (c5144c3.f24095b) {
                        float f16 = (pointF7.x * f15) + (pointF5.x * f11);
                        pointF4.x = f16;
                        float f17 = (pointF7.y * f15) + (pointF5.y * f11);
                        pointF4.y = f17;
                        path.lineTo(f16, f17);
                    }
                } else if (c5144c.f24097d) {
                    Path path2 = new Path();
                    C5143b c5143b = c5144c.f24098e;
                    c5143b.getClass();
                    RectF rectF = new RectF();
                    PointF pointF8 = c5143b.f24088a;
                    float f18 = pointF8.x;
                    float f19 = c5143b.f24089b;
                    rectF.left = f18 - f19;
                    rectF.right = f18 + f19;
                    float f21 = pointF8.y;
                    float f22 = c5143b.f24090c;
                    rectF.top = f21 - f22;
                    rectF.bottom = f21 + f22;
                    float f23 = c5143b.f24091d;
                    c5144c.f24098e.getClass();
                    path2.addArc(rectF, 0.0f, 360.0f);
                    Matrix matrix = new Matrix();
                    matrix.setRotate(-f23, pointF8.x, pointF8.y);
                    path2.transform(matrix);
                    path.addPath(path2);
                } else {
                    if (i13 == 0) {
                        if (c5144c2.f24095b && i11 == 0) {
                            pointF3.x = pointF6.x;
                            pointF3.y = pointF6.y;
                        } else if (!c5144c3.f24095b || i11 <= 0) {
                            pointF3.x = (pointF6.x + pointF5.x) / 2.0f;
                            pointF3.y = (pointF6.y + pointF5.y) / 2.0f;
                        } else {
                            float fM20466c3 = AbstractC11168la.m20466c(pointF5, pointF6, false);
                            float f24 = i11;
                            float f25 = f24 <= fM20466c3 / 2.0f ? f24 / fM20466c3 : 0.5f;
                            float f26 = 1.0f - f25;
                            pointF3.x = (pointF5.x * f25) + (pointF6.x * f26);
                            pointF3.y = (pointF5.y * f25) + (pointF6.y * f26);
                        }
                        path.moveTo(pointF3.x, pointF3.y);
                    }
                    boolean z11 = c5144c3.f24095b;
                    if (z11 && i11 == 0) {
                        pointF4.x = pointF7.x;
                        pointF4.y = pointF7.y;
                    } else if (!z11 || i11 <= 0) {
                        pointF4.x = (pointF5.x + pointF7.x) / 2.0f;
                        pointF4.y = (pointF5.y + pointF7.y) / 2.0f;
                    } else {
                        float fM20466c4 = AbstractC11168la.m20466c(pointF5, pointF7, false);
                        float f27 = i11;
                        f11 = f27 <= fM20466c4 / 2.0f ? f27 / fM20466c4 : 0.5f;
                        float f28 = 1.0f - f11;
                        pointF4.x = (pointF7.x * f28) + (pointF5.x * f11);
                        pointF4.y = (pointF7.y * f28) + (pointF5.y * f11);
                    }
                    path.quadTo(pointF5.x, pointF5.y, pointF4.x, pointF4.y);
                }
            }
            i13++;
            arrayList2 = arrayList;
            i12 = 0;
        }
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: C */
    public AbstractC7022x m2924C(C8334t0 proto) {
        C5502m c5502m = (C5502m) this.f5119b;
        AbstractC6405j.m14278f(proto, "proto");
        if ((proto.f35261c & 2) != 2) {
            return m2935z(proto, true);
        }
        String string = ((InterfaceC9244f) c5502m.f25309b).getString(proto.f35264f);
        AbstractC6977b0 abstractC6977b0M2935z = m2935z(proto, true);
        C8334t0 c8334t0M21002f = AbstractC11722f8.m21002f(proto, (C0178c) c5502m.f25311d);
        AbstractC6405j.m14275c(c8334t0M21002f);
        return ((C5500k) c5502m.f25308a).f25290j.mo13031d(proto, string, abstractC6977b0M2935z, m2935z(c8334t0M21002f, true));
    }

    /* JADX INFO: renamed from: E */
    public C1219i m2925E(List typeParameters) {
        AbstractC6405j.m14278f(typeParameters, "typeParameters");
        C1219i c1219i = new C1219i((InterfaceC9244f) this.f5119b, (C0178c) this.f5120c, (C9249k) this.f5121d, this, (List) this.f5123f);
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            C8344y0 c8344y0 = (C8344y0) it.next();
            ((LinkedHashMap) c1219i.f5117H).put(Integer.valueOf(c8344y0.f35345e), Integer.valueOf(c8344y0.f35344d));
        }
        return c1219i;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: M */
    public InterfaceC7676o mo422M(C10473f c10473f) {
        return new C0726b0((C10762a) this.f5119b, c10473f, this);
    }

    /* JADX INFO: renamed from: c */
    public C8617c2 m2926c() {
        AbstractC12580pf.m22117n("Missing required scheme.", ((String) this.f5119b) != null);
        if (((String) this.f5124s) == null) {
            AbstractC12580pf.m22117n("Cannot set port without host.", ((String) this.f5117H) == null);
            AbstractC12580pf.m22117n("Cannot set userInfo without host.", ((String) this.f5123f) == null);
        }
        return new C8617c2(this);
    }

    /* JADX INFO: renamed from: f */
    public C4757a m2927f(int i11) {
        if (i11 == 0) {
            if (((C4757a) this.f5120c) == null) {
                this.f5120c = m2917g(i11);
            }
            C4757a c4757a = (C4757a) this.f5120c;
            c4757a.f23134a = i11;
            return c4757a;
        }
        if (i11 == 1) {
            if (((C4757a) this.f5121d) == null) {
                this.f5121d = m2917g(i11);
            }
            C4757a c4757a2 = (C4757a) this.f5121d;
            c4757a2.f23134a = i11;
            return c4757a2;
        }
        if (i11 == 2) {
            if (((C4757a) this.f5122e) == null) {
                this.f5122e = m2917g(i11);
            }
            C4757a c4757a3 = (C4757a) this.f5122e;
            c4757a3.f23134a = i11;
            return c4757a3;
        }
        if (i11 == 3) {
            if (((C4757a) this.f5123f) == null) {
                this.f5123f = m2917g(i11);
            }
            C4757a c4757a4 = (C4757a) this.f5123f;
            c4757a4.f23134a = i11;
            return c4757a4;
        }
        if (i11 == 4) {
            if (((C4757a) this.f5124s) == null) {
                this.f5124s = m2917g(i11);
            }
            C4757a c4757a5 = (C4757a) this.f5124s;
            c4757a5.f23134a = i11;
            return c4757a5;
        }
        if (i11 != 5) {
            return null;
        }
        if (((C4757a) this.f5117H) == null) {
            this.f5117H = m2917g(i11);
        }
        C4757a c4757a6 = (C4757a) this.f5117H;
        c4757a6.f23134a = i11;
        return c4757a6;
    }

    /* JADX WARN: Code duplicated, block: B:207:0x0640  */
    /* JADX WARN: Code duplicated, block: B:211:0x066b  */
    /* JADX WARN: Code duplicated, block: B:218:0x067e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0687  */
    /* JADX WARN: Code duplicated, block: B:227:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:229:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:230:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:233:0x0713  */
    /* JADX WARN: Code duplicated, block: B:257:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:258:0x0801  */
    /* JADX WARN: Code duplicated, block: B:268:0x085d  */
    /* JADX WARN: Code duplicated, block: B:273:0x086b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0885  */
    /* JADX WARN: Code duplicated, block: B:277:0x088a  */
    /* JADX WARN: Code duplicated, block: B:281:0x0893  */
    /* JADX WARN: Code duplicated, block: B:285:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:287:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:289:0x08be  */
    /* JADX WARN: Code duplicated, block: B:290:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:297:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:300:0x0909  */
    /* JADX WARN: Code duplicated, block: B:432:0x0ba9  */
    /* JADX WARN: Code duplicated, block: B:433:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:435:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:442:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:446:0x0bd3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:447:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:448:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:453:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:454:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:456:0x0c68 A[LOOP:6: B:444:0x0bcf->B:456:0x0c68, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:477:0x0bd1 A[EDGE_INSN: B:477:0x0bd1->B:445:0x0bd1 BREAK  A[LOOP:6: B:444:0x0bcf->B:456:0x0c68], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x08aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x088b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x0887 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x069c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x069c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x0718 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [gn.b] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v147 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [gn.b] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v51, types: [gn.b] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v6, types: [gn.b] */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v65, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: h */
    public Path m2928h(C4757a c4757a) {
        boolean z9;
        float f11;
        float f12;
        boolean z11;
        boolean z12;
        boolean z13;
        ArrayList arrayList;
        Float f13;
        int i11;
        int i12;
        ArrayList arrayList2;
        Path path;
        float f14;
        ?? r5;
        float f15;
        int i13;
        C5143b c5143b;
        RectF rectFM20485a;
        ?? r11;
        int size;
        float f16;
        int i14;
        int i15;
        int i16;
        int i17;
        float f17;
        ?? r1;
        float fM20465b;
        int i18;
        float fM20466c;
        float f18;
        C5430b c5430b;
        double d11;
        double d12;
        ArrayList arrayList3;
        C5687b c5687b;
        int i19;
        double[][] dArr;
        double[][] dArr2;
        C5429a c5429a;
        int size2;
        C5430b c5430b2;
        int i21;
        ArrayList arrayList4;
        int size3;
        float f19;
        ArrayList arrayList5;
        int size4;
        PointF pointF;
        double dSqrt;
        boolean z14;
        ?? r12;
        int i22;
        ?? r13;
        int i23;
        ArrayList arrayList6;
        int i24;
        float f21;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        int i25;
        int i26;
        int i27;
        Float f22;
        int size5;
        int i28;
        int i29;
        float f23;
        int i31;
        int iFloatValue;
        int i32;
        int i33;
        int i34;
        int i35;
        Float fValueOf = Float.valueOf(0.0f);
        float f24 = 30;
        float f25 = c4757a.f23137d;
        int i36 = c4757a.f23136c;
        boolean z15 = c4757a.f23138e;
        int i37 = c4757a.f23134a;
        int i38 = c4757a.f23139f ? 20 : 0;
        boolean z16 = c4757a.f23135b;
        boolean z17 = c4757a.f23140g;
        float f26 = c4757a.f23141h / 100.0f;
        boolean z18 = c4757a.f23142i;
        boolean z19 = c4757a.f23143j;
        float f27 = 0.0f;
        boolean z21 = c4757a.f23144k;
        float f28 = c4757a.f23145l / 100.0f;
        float f29 = c4757a.f23146m / 100.0f;
        if (z15) {
            arrayList = (ArrayList) this.f5119b;
            ArrayList arrayList7 = new ArrayList();
            z9 = z21;
            int i39 = 0;
            while (i39 < arrayList.size()) {
                arrayList7.add(new PointF(((PointF) arrayList.get(i39)).x, ((PointF) arrayList.get(i39)).y));
                i39++;
                f25 = f25;
                f28 = f28;
            }
            if (arrayList.size() > 0 && arrayList7.size() > 2) {
                PointF pointF2 = (PointF) arrayList7.get(0);
                PointF pointF3 = (PointF) AbstractC2834b.m8491h(1, arrayList7);
                f11 = f25;
                PointF pointF4 = (PointF) arrayList7.get(0);
                f12 = f28;
                PointF pointF5 = (PointF) AbstractC2834b.m8491h(1, arrayList7);
                z11 = z16;
                float f31 = pointF4.x - pointF5.x;
                float f32 = f31 * f31;
                float f33 = pointF4.y - pointF5.y;
                z12 = z19;
                z13 = z18;
                if (((float) Math.sqrt((f33 * f33) + f32)) < f24) {
                    int size6 = arrayList7.size() - 1;
                    int i41 = 0;
                    while (true) {
                        if (i41 >= arrayList7.size()) {
                            i35 = 0;
                            break;
                        }
                        PointF pointF6 = (PointF) arrayList7.get(i41);
                        int i42 = i41;
                        float f34 = pointF4.x - pointF6.x;
                        float f35 = pointF4.y - pointF6.y;
                        if (((float) Math.sqrt((f35 * f35) + (f34 * f34))) > f24) {
                            int i43 = i42 - 1;
                            if (i43 >= 0) {
                                i35 = i43;
                                break;
                            }
                            i35 = 0;
                            break;
                        }
                        i41 = i42 + 1;
                    }
                    int size7 = arrayList7.size() - 1;
                    while (size7 >= 0) {
                        PointF pointF7 = (PointF) arrayList7.get(size7);
                        int i44 = size7;
                        float f36 = pointF5.x - pointF7.x;
                        float f37 = pointF5.y - pointF7.y;
                        if (((float) Math.sqrt((f37 * f37) + (f36 * f36))) > f24) {
                            size6 = i44 + 1;
                            if (size6 <= arrayList7.size() - 1) {
                                break;
                            }
                            size6 = arrayList7.size() - 1;
                            break;
                        }
                        size7 = i44 - 1;
                    }
                    if (i35 < size6) {
                        ArrayList arrayList8 = new ArrayList();
                        while (i35 <= size6) {
                            arrayList8.add((PointF) arrayList7.get(i35));
                            i35++;
                        }
                        arrayList = arrayList8;
                    } else {
                        arrayList = arrayList7;
                    }
                    if (arrayList.size() > 2) {
                        PointF pointF8 = (PointF) arrayList.get(0);
                        PointF pointF9 = (PointF) arrayList.get(1);
                        if (Math.abs(pointF8.x - pointF9.x) < Float.MIN_NORMAL) {
                            Math.abs(pointF8.y - pointF9.y);
                        }
                        float fM20467d = AbstractC11168la.m20467d(pointF8, pointF9);
                        PointF pointF10 = (PointF) AbstractC2834b.m8491h(2, arrayList);
                        PointF pointF11 = (PointF) AbstractC2834b.m8491h(1, arrayList);
                        if (Math.abs(pointF10.x - pointF11.x) < Float.MIN_NORMAL && Math.abs(pointF10.y - pointF11.y) < Float.MIN_NORMAL) {
                            fM20467d = 0.0f;
                        }
                        float fM20467d2 = AbstractC11168la.m20467d(pointF10, pointF11);
                        if (arrayList.size() != 0) {
                            float fTan = (float) Math.tan(Math.toRadians(fM20467d));
                            float fTan2 = (float) Math.tan(Math.toRadians(fM20467d2));
                            if (!Float.isNaN(fTan) && !Float.isNaN(fTan2)) {
                                float f38 = fTan - fTan2;
                                if (Math.abs(f38) > Float.MIN_NORMAL) {
                                    float f39 = ((PointF) arrayList.get(0)).y - (((PointF) arrayList.get(0)).x * fTan);
                                    float f41 = ((((PointF) AbstractC2834b.m8491h(1, arrayList)).y - (fTan2 * ((PointF) AbstractC2834b.m8491h(1, arrayList)).x)) - f39) / f38;
                                    float f42 = (fTan * f41) + f39;
                                    PointF pointF12 = new PointF((pointF2.x + pointF3.x) / 2.0f, (pointF2.y + pointF3.y) / 2.0f);
                                    float f43 = 1.5f * f24;
                                    float f44 = pointF12.x - f41;
                                    float f45 = pointF12.y - f42;
                                    if (((float) Math.sqrt((f45 * f45) + (f44 * f44))) < f43) {
                                        arrayList.add(0, new PointF(f41, f42));
                                        arrayList.add(new PointF(f41, f42));
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                arrayList = arrayList7;
                f11 = f25;
                f12 = f28;
                z11 = z16;
                z12 = z19;
                z13 = z18;
            }
        } else {
            z9 = z21;
            f11 = f25;
            f12 = f28;
            z11 = z16;
            z12 = z19;
            z13 = z18;
            arrayList = (ArrayList) this.f5119b;
        }
        ArrayList arrayList9 = arrayList;
        int i45 = 5;
        if (i37 == 1 || i37 == 2) {
            if (z12) {
                if (arrayList9 == null || arrayList9.size() == 0) {
                    f13 = fValueOf;
                    i11 = i36;
                    i12 = i37;
                    arrayList2 = arrayList9;
                    path = null;
                    r12 = 0;
                    f14 = 360.0f;
                } else {
                    if (arrayList9.size() < 5) {
                        f13 = fValueOf;
                        i11 = i36;
                        i12 = i37;
                        path = null;
                        c5430b = null;
                        f14 = 360.0f;
                    } else {
                        int size8 = arrayList9.size();
                        ArrayList arrayList10 = new ArrayList();
                        int i46 = 0;
                        PointF pointF13 = null;
                        while (i46 < size8) {
                            Float f46 = fValueOf;
                            int i47 = i36;
                            int i48 = i37;
                            ArrayList arrayList11 = arrayList9;
                            PointF pointF14 = (PointF) arrayList11.get(i46);
                            if (pointF13 == null || Math.abs(pointF13.y - pointF14.y) + Math.abs(pointF13.x - pointF14.x) > 20.0f) {
                                arrayList10.add(pointF14);
                                pointF13 = pointF14;
                            }
                            i46++;
                            arrayList9 = arrayList11;
                            i36 = i47;
                            i37 = i48;
                            fValueOf = f46;
                            i45 = 5;
                            f27 = 0.0f;
                        }
                        ArrayList arrayList12 = arrayList10.size() < i45 ? arrayList9 : arrayList10;
                        Log.w("EllipseRANSAC", "Point Space Normalization : " + arrayList9.size() + " => " + arrayList12.size());
                        i11 = i36;
                        path = null;
                        double d13 = (double) 10.0f;
                        i12 = i37;
                        f14 = 360.0f;
                        f13 = fValueOf;
                        double d14 = 1.0d;
                        int iLog = (int) ((Math.log(0.010000000000000009d) / Math.log(1.0d - Math.pow(0.5d, i45))) + 1.0d);
                        C5430b c5430b3 = null;
                        int i49 = 0;
                        float f47 = Float.MAX_VALUE;
                        while (true) {
                            if (i49 >= iLog) {
                                c5430b = c5430b3;
                                break;
                            }
                            if (i49 == 0) {
                                int size9 = arrayList12.size();
                                if (size9 < i45) {
                                    d11 = d14;
                                    arrayList3 = null;
                                } else {
                                    int i51 = z9 ? 4 : i45;
                                    d11 = d14;
                                    float f48 = size9 / i51;
                                    arrayList3 = new ArrayList();
                                    for (int i52 = 0; i52 < i51; i52++) {
                                        arrayList3.add((PointF) arrayList12.get((int) (i52 * f48)));
                                    }
                                    if (z9) {
                                        arrayList3.add((PointF) arrayList12.get(size9 - 1));
                                    }
                                }
                                d12 = d13;
                            } else {
                                d11 = d14;
                                int size10 = arrayList12.size();
                                if (size10 < 5) {
                                    arrayList3 = null;
                                } else {
                                    int i53 = z9 ? 3 : 5;
                                    ArrayList arrayList13 = new ArrayList();
                                    if (z9) {
                                        arrayList13.add((PointF) arrayList12.get(0));
                                        int i54 = 0;
                                        while (i54 < i53) {
                                            double d15 = d13;
                                            PointF pointF15 = (PointF) arrayList12.get(((int) (((double) (size10 - 2)) * Math.random())) + 1);
                                            if (!AbstractC11273r1.m20544a(arrayList13, pointF15)) {
                                                arrayList13.add(pointF15);
                                                i54++;
                                            }
                                            d13 = d15;
                                        }
                                        arrayList13.add((PointF) arrayList12.get(size10 - 1));
                                        arrayList3 = arrayList13;
                                    } else {
                                        d12 = d13;
                                        int i55 = 0;
                                        while (i55 < i53) {
                                            int i56 = iLog;
                                            ArrayList arrayList14 = arrayList9;
                                            int i57 = i53;
                                            PointF pointF16 = (PointF) arrayList12.get((int) (((double) size10) * Math.random()));
                                            if (!AbstractC11273r1.m20544a(arrayList13, pointF16)) {
                                                arrayList13.add(pointF16);
                                                i55++;
                                            }
                                            i53 = i57;
                                            arrayList9 = arrayList14;
                                            iLog = i56;
                                            f27 = 0.0f;
                                        }
                                        arrayList3 = arrayList13;
                                    }
                                }
                                d12 = d13;
                            }
                            if (arrayList3 == null) {
                                c5430b = null;
                                break;
                            }
                            ArrayList arrayList15 = arrayList9;
                            int size11 = arrayList3.size();
                            if (size11 != 5) {
                                i19 = iLog;
                            } else {
                                char c11 = 0;
                                Class cls = Double.TYPE;
                                double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, 5, 5);
                                double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, 5, 1);
                                int i58 = 0;
                                while (i58 < size11) {
                                    double[][] dArr5 = dArr4;
                                    int i59 = iLog;
                                    PointF pointF17 = (PointF) arrayList3.get(i58);
                                    double d16 = pointF17.x;
                                    int i60 = i58;
                                    double d17 = pointF17.y;
                                    double[] dArr6 = dArr3[i60];
                                    dArr6[0] = d16 * d17;
                                    dArr6[1] = d17 * d17;
                                    dArr6[2] = d16;
                                    dArr6[3] = d17;
                                    dArr6[4] = d11;
                                    dArr5[i60][0] = (-d16) * d16;
                                    i58 = i60 + 1;
                                    dArr4 = dArr5;
                                    iLog = i59;
                                    f27 = 0.0f;
                                    c11 = 0;
                                }
                                C5687b c5687b2 = new C5687b(dArr3);
                                int length = dArr4.length;
                                int length2 = dArr4[c11].length;
                                int i61 = 0;
                                while (i61 < length) {
                                    double[][] dArr7 = dArr4;
                                    int i62 = iLog;
                                    if (dArr7[i61].length != length2) {
                                        throw new IllegalArgumentException("All rows must have the same length.");
                                    }
                                    i61++;
                                    dArr4 = dArr7;
                                    iLog = i62;
                                    f27 = 0.0f;
                                }
                                C5686a c5686a = new C5686a(c5687b2);
                                if (length != c5686a.f25835b) {
                                    Log.e("Matrix:LUDecomposition", "Matrix row dimensions must agree.");
                                    c5687b = null;
                                    i19 = iLog;
                                } else {
                                    int i63 = 0;
                                    while (true) {
                                        int i64 = c5686a.f25836c;
                                        double[][] dArr8 = c5686a.f25834a;
                                        if (i63 >= i64) {
                                            int i65 = length2 - 1;
                                            int[] iArr = c5686a.f25837d;
                                            double[][] dArr9 = dArr4;
                                            c5687b = new C5687b(iArr.length, length2);
                                            i19 = iLog;
                                            int i66 = 0;
                                            while (true) {
                                                try {
                                                    int length3 = iArr.length;
                                                    dArr = dArr8;
                                                    dArr2 = c5687b.f25838a;
                                                    if (i66 >= length3) {
                                                        break;
                                                    }
                                                    for (int i67 = 0; i67 <= i65; i67++) {
                                                        dArr2[i66][i67] = dArr9[iArr[i66]][i67];
                                                    }
                                                    i66++;
                                                    dArr8 = dArr;
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw new ArrayIndexOutOfBoundsException("Submatrix indices");
                                                }
                                            }
                                            int i68 = 0;
                                            while (i68 < i64) {
                                                int i69 = i68 + 1;
                                                for (int i70 = i69; i70 < i64; i70++) {
                                                    for (int i71 = 0; i71 < length2; i71++) {
                                                        double[] dArr10 = dArr2[i70];
                                                        dArr10[i71] = dArr10[i71] - (dArr2[i68][i71] * dArr[i70][i68]);
                                                    }
                                                }
                                                i68 = i69;
                                            }
                                            for (int i72 = i64 - 1; i72 >= 0; i72--) {
                                                for (int i73 = 0; i73 < length2; i73++) {
                                                    double[] dArr11 = dArr2[i72];
                                                    dArr11[i73] = dArr11[i73] / dArr[i72][i72];
                                                }
                                                for (int i74 = 0; i74 < i72; i74++) {
                                                    for (int i75 = 0; i75 < length2; i75++) {
                                                        double[] dArr12 = dArr2[i74];
                                                        dArr12[i75] = dArr12[i75] - (dArr2[i72][i75] * dArr[i74][i72]);
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        double[][] dArr13 = dArr4;
                                        i19 = iLog;
                                        if (dArr8[i63][i63] == 0.0d) {
                                            Log.e("Matrix:LUDecomposition", "Matrix is singular.");
                                            c5687b = null;
                                            break;
                                        }
                                        i63++;
                                        dArr4 = dArr13;
                                        iLog = i19;
                                        f27 = 0.0f;
                                    }
                                }
                                if (c5687b == null) {
                                    Log.w("EllipseRANSAC", "Error to compute Ellipse Matrix");
                                } else {
                                    double dM13204a = c5687b.m13204a(1, 0);
                                    double d18 = dM13204a > d11 ? d11 / dM13204a : d11;
                                    c5429a = new C5429a();
                                    double d19 = d18;
                                    c5429a.f25131a = d19 * d11;
                                    c5429a.f25132b = c5687b.m13204a(0, 0) * d19;
                                    c5429a.f25133c = c5687b.m13204a(1, 0) * d19;
                                    c5429a.f25134d = c5687b.m13204a(2, 0) * d19;
                                    c5429a.f25135e = c5687b.m13204a(3, 0) * d19;
                                    c5429a.f25136f = c5687b.m13204a(4, 0) * d19;
                                    double dAtan2 = Math.atan2(c5429a.f25132b, c5429a.f25131a - c5429a.f25133c) / 2.0d;
                                    c5429a.f25141k = dAtan2;
                                    double dCos = Math.cos(dAtan2);
                                    double dSin = Math.sin(c5429a.f25141k);
                                    double d21 = c5429a.f25131a;
                                    double d22 = d21 * dCos * dCos;
                                    double d23 = c5429a.f25132b;
                                    double d24 = d23 * dCos * dSin;
                                    double d25 = c5429a.f25133c;
                                    double d26 = (d25 * dSin * dSin) + d24 + d22;
                                    double d27 = (d25 * dCos * dCos) + (((d21 * dSin) * dSin) - d24);
                                    double d28 = d25 * 2.0d;
                                    double d29 = c5429a.f25134d;
                                    double d31 = d28 * d29;
                                    double d32 = c5429a.f25135e;
                                    double d33 = (d23 * d23) - ((4.0d * d21) * d25);
                                    double d34 = (d31 - (d23 * d32)) / d33;
                                    c5429a.f25137g = d34;
                                    double d35 = (((2.0d * d21) * d32) - (d23 * d29)) / d33;
                                    c5429a.f25138h = d35;
                                    double d36 = (((d25 * d35) * d35) + (((d34 * d23) * d35) + ((d21 * d34) * d34))) - c5429a.f25136f;
                                    double d37 = d36 / d26;
                                    if (d37 > 0.0d) {
                                        double d38 = d36 / d27;
                                        if (d38 > 0.0d) {
                                            c5429a.f25139i = Math.sqrt(d37);
                                            c5429a.f25140j = Math.sqrt(d38);
                                        }
                                    }
                                    if (c5429a == null) {
                                        size2 = arrayList12.size();
                                        c5430b2 = new C5430b();
                                        c5430b2.f25143b = new ArrayList();
                                        c5430b2.f25142a = new ArrayList();
                                        c5430b2.f25144c = new ArrayList();
                                        c5430b2.f25145d = f27;
                                        c5430b2.f25146e = c5429a;
                                        i21 = 0;
                                        while (i21 < size2) {
                                            pointF = (PointF) arrayList12.get(i21);
                                            int i76 = size2;
                                            int i77 = i21;
                                            double d39 = pointF.x;
                                            double d41 = pointF.y;
                                            dSqrt = Math.sqrt(Math.abs((c5429a.f25135e * d41) + (c5429a.f25134d * d39) + (c5429a.f25133c * d41 * d41) + (c5429a.f25132b * d39 * d41) + (c5429a.f25131a * d39 * d39) + c5429a.f25136f));
                                            if (dSqrt < d12) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            float f49 = (float) dSqrt;
                                            c5430b2.f25142a.add(pointF);
                                            c5430b2.f25144c.add(Float.valueOf(f49));
                                            c5430b2.f25145d += f49;
                                            if (z14) {
                                                c5430b2.f25143b.add(pointF);
                                            }
                                            i21 = i77 + 1;
                                            size2 = i76;
                                        }
                                        arrayList4 = c5430b2.f25144c;
                                        if (arrayList4 == null && (size3 = arrayList4.size()) > 0) {
                                            f19 = c5430b2.f25145d / size3;
                                        } else {
                                            f19 = Float.MAX_VALUE;
                                        }
                                        if (f47 > f19) {
                                            c5430b2.f25143b.size();
                                            arrayList5 = c5430b2.f25144c;
                                            if (arrayList5 == null && (size4 = arrayList5.size()) > 0) {
                                                f47 = c5430b2.f25145d / size4;
                                            } else {
                                                f47 = Float.MAX_VALUE;
                                            }
                                            c5430b2.f25146e = c5429a;
                                            c5430b3 = c5430b2;
                                        }
                                    }
                                    i49++;
                                    arrayList9 = arrayList15;
                                    d14 = d11;
                                    d13 = d12;
                                    iLog = i19;
                                    i45 = 5;
                                    f27 = 0.0f;
                                }
                            }
                            c5429a = null;
                            if (c5429a == null) {
                                size2 = arrayList12.size();
                                c5430b2 = new C5430b();
                                c5430b2.f25143b = new ArrayList();
                                c5430b2.f25142a = new ArrayList();
                                c5430b2.f25144c = new ArrayList();
                                c5430b2.f25145d = f27;
                                c5430b2.f25146e = c5429a;
                                i21 = 0;
                                while (i21 < size2) {
                                    pointF = (PointF) arrayList12.get(i21);
                                    int i78 = size2;
                                    int i79 = i21;
                                    double d310 = pointF.x;
                                    double d42 = pointF.y;
                                    dSqrt = Math.sqrt(Math.abs((c5429a.f25135e * d42) + (c5429a.f25134d * d310) + (c5429a.f25133c * d42 * d42) + (c5429a.f25132b * d310 * d42) + (c5429a.f25131a * d310 * d310) + c5429a.f25136f));
                                    if (dSqrt < d12) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    float f410 = (float) dSqrt;
                                    c5430b2.f25142a.add(pointF);
                                    c5430b2.f25144c.add(Float.valueOf(f410));
                                    c5430b2.f25145d += f410;
                                    if (z14) {
                                        c5430b2.f25143b.add(pointF);
                                    }
                                    i21 = i79 + 1;
                                    size2 = i78;
                                }
                                arrayList4 = c5430b2.f25144c;
                                if (arrayList4 == null) {
                                    f19 = Float.MAX_VALUE;
                                } else {
                                    f19 = c5430b2.f25145d / size3;
                                }
                                if (f47 > f19) {
                                    c5430b2.f25143b.size();
                                    arrayList5 = c5430b2.f25144c;
                                    if (arrayList5 == null) {
                                        f47 = Float.MAX_VALUE;
                                    } else {
                                        f47 = c5430b2.f25145d / size4;
                                    }
                                    c5430b2.f25146e = c5429a;
                                    c5430b3 = c5430b2;
                                }
                            }
                            i49++;
                            arrayList9 = arrayList15;
                            d14 = d11;
                            d13 = d12;
                            iLog = i19;
                            i45 = 5;
                            f27 = 0.0f;
                        }
                    }
                    if (c5430b == null) {
                        r12 = path;
                        arrayList2 = arrayList9;
                    } else {
                        C5429a c5429a2 = c5430b.f25146e;
                        Log.i("EllipseLibrary", "Ellipse(RANSAC) Inlier num = " + c5430b.f25143b.size());
                        C5143b c5143b2 = new C5143b();
                        float f51 = (float) ((c5429a2.f25141k * 180.0d) / 3.141592653589793d);
                        c5143b2.m12607a((float) c5429a2.f25139i, (float) c5429a2.f25140j, new PointF((float) c5429a2.f25137g, (float) c5429a2.f25138h), f51 < f27 ? -f51 : f14 - f51, arrayList9);
                        arrayList2 = arrayList9;
                        r12 = c5143b2;
                    }
                }
                if (r12 != 0) {
                    float f52 = r12.f24092e;
                    float f53 = r12.f24093f;
                    if (f52 < f12 && f53 > f29) {
                        f15 = f52;
                        r5 = r12;
                    }
                }
                if (z13) {
                    if (arrayList2 == null && (size = arrayList2.size()) != 0) {
                        f16 = 0.0f;
                        i15 = 0;
                        i16 = 0;
                        for (i14 = 0; i14 < size; i14++) {
                            i18 = i14;
                            while (i18 < size - 1) {
                                i18++;
                                fM20466c = AbstractC11168la.m20466c((PointF) arrayList2.get(i14), (PointF) arrayList2.get(i18), false);
                                if (fM20466c > f16) {
                                    i15 = i14;
                                    i16 = i18;
                                    f16 = fM20466c;
                                }
                            }
                        }
                        f17 = 0.0f;
                        for (i17 = 0; i17 < size; i17++) {
                            fM20465b = AbstractC11168la.m20465b((PointF) arrayList2.get(i15), (PointF) arrayList2.get(i16), (PointF) arrayList2.get(i17));
                            if (fM20465b > f17) {
                                f17 = fM20465b;
                            }
                        }
                        C5143b c5143b3 = new C5143b();
                        float fM20467d3 = f14 - AbstractC11168la.m20467d((PointF) arrayList2.get(i15), (PointF) arrayList2.get(i16));
                        PointF pointF18 = (PointF) arrayList2.get(i15);
                        PointF pointF19 = (PointF) arrayList2.get(i16);
                        PointF pointF20 = new PointF();
                        pointF20.x = (pointF18.x + pointF19.x) / 2.0f;
                        pointF20.y = (pointF18.y + pointF19.y) / 2.0f;
                        c5143b3.m12607a(f16 / 2.0f, f17, pointF20, fM20467d3, arrayList2);
                        r1 = c5143b3;
                    } else {
                        r1 = path;
                    }
                    if (r1 != 0) {
                        f18 = r1.f24092e;
                        float f54 = r1.f24093f;
                        if (f18 < f15 && f54 > f29) {
                            r5 = r1;
                        }
                    }
                }
                if (r5 != 0) {
                    return m2923t(i38, m2921q(r5));
                }
                i13 = i12;
                if (i13 == 2) {
                    if (arrayList2 == null && arrayList2.size() != 0) {
                        c5143b = new C5143b();
                        rectFM20485a = AbstractC11187ma.m20485a(arrayList2);
                        if (rectFM20485a == null) {
                            r11 = path;
                        } else {
                            c5143b.m12607a(rectFM20485a.width() / 2.0f, rectFM20485a.height() / 2.0f, new PointF((rectFM20485a.right + rectFM20485a.left) / 2.0f, (rectFM20485a.top + rectFM20485a.bottom) / 2.0f), 0.0f, arrayList2);
                            r11 = c5143b;
                        }
                    } else {
                        r11 = path;
                    }
                    return m2923t(i38, m2921q(r11));
                }
                arrayList9 = arrayList2;
            } else {
                f13 = fValueOf;
                i11 = i36;
                i12 = i37;
                arrayList2 = arrayList9;
                path = null;
                f14 = 360.0f;
            }
            r5 = path;
            f15 = f12;
            if (z13) {
                if (arrayList2 == null) {
                    r1 = path;
                } else {
                    f16 = 0.0f;
                    i15 = 0;
                    i16 = 0;
                    while (i14 < size) {
                        i18 = i14;
                        while (i18 < size - 1) {
                            i18++;
                            fM20466c = AbstractC11168la.m20466c((PointF) arrayList2.get(i14), (PointF) arrayList2.get(i18), false);
                            if (fM20466c > f16) {
                                i15 = i14;
                                i16 = i18;
                                f16 = fM20466c;
                            }
                        }
                    }
                    f17 = 0.0f;
                    while (i17 < size) {
                        fM20465b = AbstractC11168la.m20465b((PointF) arrayList2.get(i15), (PointF) arrayList2.get(i16), (PointF) arrayList2.get(i17));
                        if (fM20465b > f17) {
                            f17 = fM20465b;
                        }
                    }
                    C5143b c5143b4 = new C5143b();
                    float fM20467d4 = f14 - AbstractC11168la.m20467d((PointF) arrayList2.get(i15), (PointF) arrayList2.get(i16));
                    PointF pointF110 = (PointF) arrayList2.get(i15);
                    PointF pointF111 = (PointF) arrayList2.get(i16);
                    PointF pointF21 = new PointF();
                    pointF21.x = (pointF110.x + pointF111.x) / 2.0f;
                    pointF21.y = (pointF110.y + pointF111.y) / 2.0f;
                    c5143b4.m12607a(f16 / 2.0f, f17, pointF21, fM20467d4, arrayList2);
                    r1 = c5143b4;
                }
                if (r1 != 0) {
                    f18 = r1.f24092e;
                    float f55 = r1.f24093f;
                    if (f18 < f15) {
                        r5 = r1;
                    }
                }
            }
            if (r5 != 0) {
                return m2923t(i38, m2921q(r5));
            }
            i13 = i12;
            if (i13 == 2) {
                if (arrayList2 == null) {
                    r11 = path;
                } else {
                    c5143b = new C5143b();
                    rectFM20485a = AbstractC11187ma.m20485a(arrayList2);
                    if (rectFM20485a == null) {
                        r11 = path;
                    } else {
                        c5143b.m12607a(rectFM20485a.width() / 2.0f, rectFM20485a.height() / 2.0f, new PointF((rectFM20485a.right + rectFM20485a.left) / 2.0f, (rectFM20485a.top + rectFM20485a.bottom) / 2.0f), 0.0f, arrayList2);
                        r11 = c5143b;
                    }
                }
                return m2923t(i38, m2921q(r11));
            }
            arrayList9 = arrayList2;
        } else {
            f13 = fValueOf;
            i11 = i36;
            i13 = i37;
            path = null;
        }
        int size12 = arrayList9.size();
        ArrayList arrayList16 = new ArrayList();
        int i80 = 0;
        float f56 = 0.0f;
        float f57 = 0.0f;
        while (i80 < size12) {
            int i81 = i13;
            float f58 = f24;
            ArrayList arrayList17 = arrayList9;
            float f59 = ((PointF) arrayList17.get(i80)).x;
            float f60 = ((PointF) arrayList17.get(i80)).y;
            if (i80 == 0) {
                int i82 = size12 - 1;
                float f61 = ((PointF) arrayList17.get(i82)).x;
                f57 = ((PointF) arrayList17.get(i82)).y;
                f56 = f61;
            }
            float f62 = f59 - f56;
            float f63 = f60 - f57;
            arrayList16.add(Float.valueOf((float) Math.sqrt((f63 * f63) + (f62 * f62))));
            i80++;
            f56 = f59;
            f57 = f60;
            arrayList9 = arrayList17;
            f24 = f58;
            i13 = i81;
        }
        int i83 = (int) f24;
        int size13 = arrayList9.size();
        ArrayList arrayList18 = new ArrayList();
        int i84 = 0;
        while (true) {
            i22 = -1;
            if (i84 >= size13) {
                break;
            }
            int i85 = i13;
            int i86 = i83;
            float f64 = f24;
            ArrayList arrayList19 = arrayList18;
            ArrayList arrayList20 = arrayList9;
            float f65 = i86;
            int size14 = arrayList16.size();
            if (size14 > 0 && i84 >= 0) {
                int i87 = size14 - 1;
                if (10 <= i87) {
                    i87 = 10;
                }
                int i88 = i84 - i87;
                int i89 = i84;
                int i90 = -1;
                int iFloatValue2 = 0;
                while (true) {
                    if (i89 >= i88) {
                        i90 = i89 - 1;
                        if (i90 < 0) {
                            i90 = (i89 + size14) - 1;
                        }
                        int i91 = i90 + 1;
                        if (i91 >= size14) {
                            iFloatValue2 = (int) (((Float) arrayList16.get(0)).floatValue() + iFloatValue2);
                            i27 = 0;
                        } else {
                            i27 = 0;
                            iFloatValue2 = (int) (((Float) arrayList16.get(i91)).floatValue() + iFloatValue2);
                        }
                        if (iFloatValue2 > f65) {
                            i25 = i90;
                            i26 = -1;
                            break;
                        }
                        i89--;
                        f65 = f65;
                    } else {
                        i25 = i90;
                        i26 = -1;
                    }
                }
                if (i25 == i26) {
                    f22 = f13;
                    arrayList19.add(f22);
                } else {
                    f22 = f13;
                    if (i84 < 0 && (size5 = arrayList16.size()) > 0) {
                        i28 = size5 - 1;
                        if (10 <= i28) {
                            i28 = 10;
                        }
                        i29 = i28 + i84;
                        f23 = f65;
                        iFloatValue = i27;
                        i32 = -1;
                        for (i31 = i84 + 1; i31 <= i29; i31 = i34 + 1) {
                            if (i31 >= size5) {
                                i32 = i31 - size5;
                                iFloatValue = (int) (((Float) arrayList16.get(i32)).floatValue() + iFloatValue);
                                i34 = i31;
                            } else {
                                iFloatValue = (int) (((Float) arrayList16.get(i31)).floatValue() + iFloatValue);
                                i32 = i31;
                                i34 = i32;
                            }
                            if (iFloatValue > f23) {
                                break;
                            }
                        }
                        i33 = -1;
                    } else {
                        i33 = -1;
                        i32 = -1;
                    }
                    if (i32 == i33) {
                        arrayList19.add(f22);
                    } else {
                        arrayList19.add(Float.valueOf((float) Math.abs(AbstractC11168la.m20464a(((PointF) arrayList20.get(i84)).x - ((PointF) arrayList20.get(i25)).x, ((PointF) arrayList20.get(i84)).y - ((PointF) arrayList20.get(i25)).y, ((PointF) arrayList20.get(i32)).x - ((PointF) arrayList20.get(i84)).x, ((PointF) arrayList20.get(i32)).y - ((PointF) arrayList20.get(i84)).y))));
                    }
                }
                i84++;
                arrayList18 = arrayList19;
                arrayList9 = arrayList20;
                f13 = f22;
                i83 = i86;
                f24 = f64;
                i13 = i85;
            } else {
                i26 = -1;
                i25 = -1;
            }
            i27 = 0;
            if (i25 == i26) {
                f22 = f13;
                arrayList19.add(f22);
            } else {
                f22 = f13;
                if (i84 < 0) {
                    i33 = -1;
                    i32 = -1;
                } else {
                    i28 = size5 - 1;
                    if (10 <= i28) {
                        i28 = 10;
                    }
                    i29 = i28 + i84;
                    f23 = f65;
                    iFloatValue = i27;
                    i32 = -1;
                    while (i31 <= i29) {
                        if (i31 >= size5) {
                            i32 = i31 - size5;
                            iFloatValue = (int) (((Float) arrayList16.get(i32)).floatValue() + iFloatValue);
                            i34 = i31;
                        } else {
                            iFloatValue = (int) (((Float) arrayList16.get(i31)).floatValue() + iFloatValue);
                            i32 = i31;
                            i34 = i32;
                        }
                        if (iFloatValue > f23) {
                            break;
                            break;
                        }
                    }
                    i33 = -1;
                }
                if (i32 == i33) {
                    arrayList19.add(f22);
                } else {
                    arrayList19.add(Float.valueOf((float) Math.abs(AbstractC11168la.m20464a(((PointF) arrayList20.get(i84)).x - ((PointF) arrayList20.get(i25)).x, ((PointF) arrayList20.get(i84)).y - ((PointF) arrayList20.get(i25)).y, ((PointF) arrayList20.get(i32)).x - ((PointF) arrayList20.get(i84)).x, ((PointF) arrayList20.get(i32)).y - ((PointF) arrayList20.get(i84)).y))));
                }
            }
            i84++;
            arrayList18 = arrayList19;
            arrayList9 = arrayList20;
            f13 = f22;
            i83 = i86;
            f24 = f64;
            i13 = i85;
        }
        int size15 = arrayList18.size();
        ArrayList arrayList21 = new ArrayList();
        int i92 = 0;
        float f66 = 0.0f;
        boolean z22 = false;
        boolean z23 = false;
        while (i92 < size15) {
            int i93 = i13;
            int i94 = i83;
            float f67 = f24;
            ArrayList arrayList22 = arrayList21;
            ArrayList arrayList23 = arrayList18;
            ArrayList arrayList24 = arrayList9;
            float fFloatValue4 = ((Float) arrayList23.get(i92)).floatValue();
            if (fFloatValue4 < f11) {
                arrayList22.add(0);
                i24 = size15;
            } else {
                if (i92 == 0) {
                    i24 = size15;
                    fFloatValue3 = ((Float) arrayList16.get(0)).floatValue() < ((float) i94) ? ((Float) arrayList23.get(i24 - 1)).floatValue() : 0.0f;
                    fFloatValue2 = ((Float) arrayList23.get(i92 + 1)).floatValue();
                } else {
                    i24 = size15;
                    int i95 = i24 - 1;
                    if (i92 == i95) {
                        f21 = f66;
                        fFloatValue = ((Float) arrayList16.get(0)).floatValue() < ((float) i94) ? ((Float) arrayList23.get(0)).floatValue() : ((Float) arrayList23.get(i95)).floatValue();
                    } else {
                        f21 = f66;
                        fFloatValue = ((Float) arrayList23.get(i92 + 1)).floatValue();
                    }
                    fFloatValue2 = fFloatValue;
                    fFloatValue3 = f21;
                }
                float f68 = fFloatValue4 - fFloatValue3;
                if (f68 > 0.0f) {
                    z22 = true;
                } else if (f68 < 0.0f) {
                    z22 = false;
                }
                float f69 = fFloatValue2 - fFloatValue4;
                if (f69 < 0.0f) {
                    z23 = true;
                } else if (f69 > 0.0f) {
                    z23 = false;
                }
                if (!z22) {
                    arrayList22.add(0);
                } else if (i92 == i24 - 1 || z23) {
                    arrayList22.add(1);
                } else {
                    arrayList22.add(0);
                }
            }
            i92++;
            arrayList18 = arrayList23;
            arrayList9 = arrayList24;
            arrayList21 = arrayList22;
            i83 = i94;
            f66 = fFloatValue4;
            f24 = f67;
            size15 = i24;
            i13 = i93;
            i22 = -1;
        }
        int size16 = arrayList21.size();
        int i96 = i22;
        ArrayList arrayList25 = arrayList9;
        int iM2914b = 0;
        int i97 = i96;
        while (iM2914b < size16) {
            int i98 = i83;
            int i99 = i96;
            int i100 = i11;
            ArrayList arrayList26 = arrayList21;
            int i101 = i97;
            if (((Integer) arrayList26.get(iM2914b)).intValue() != 1) {
                arrayList21 = arrayList26;
                i23 = iM2914b;
                arrayList6 = arrayList25;
                iM2914b = i99;
            } else if (i99 == i22) {
                arrayList21 = arrayList26;
                if (i101 == i22) {
                    i101 = iM2914b;
                    i23 = i101;
                } else {
                    i23 = iM2914b;
                }
                arrayList6 = arrayList25;
            } else {
                arrayList21 = arrayList26;
                i23 = iM2914b;
                ArrayList arrayList27 = arrayList25;
                iM2914b = m2914b(arrayList21, arrayList27, arrayList18, i98, i99, i23);
                arrayList6 = arrayList27;
            }
            int i102 = i23 + 1;
            i11 = i100;
            i97 = i101;
            i96 = iM2914b;
            iM2914b = i102;
            arrayList25 = arrayList6;
            i83 = i98;
        }
        if (i96 != i22) {
            m2914b(arrayList21, arrayList25, arrayList18, i83, i96, i97);
        }
        ArrayList arrayList28 = arrayList21;
        if (i13 == 0) {
            ArrayList arrayListM2916e = m2916e(arrayList25, arrayList28, arrayList16, i11, f24);
            if (arrayListM2916e != null) {
                arrayList25 = arrayListM2916e;
            }
            return m2922r(arrayList25, true);
        }
        ArrayList arrayListM2918j = m2918j(arrayList25, arrayList28, f26, z17, i38);
        if (arrayListM2918j == null) {
            return path;
        }
        if (z11) {
            m2913a(arrayListM2918j, true, f24);
            m2913a(arrayListM2918j, false, f24);
        }
        if (i13 == 1) {
            if (!m2920n(arrayListM2918j, f24)) {
                m2919l(arrayListM2918j);
            }
            return m2923t(i38, arrayListM2918j);
        }
        if (i13 != 3) {
            if (i13 != 4 && i13 != 5) {
                Log.e("SmartClipLibrary", "Undefined Style");
                return path;
            }
            return m2923t(i38, arrayListM2918j);
        }
        if (m2920n(arrayListM2918j, f24)) {
            return m2923t(i38, arrayListM2918j);
        }
        RectF rectFM20485a2 = AbstractC11187ma.m20485a(arrayList25);
        if (rectFM20485a2 == null) {
            r13 = path;
        } else {
            ArrayList arrayList29 = new ArrayList();
            PointF[] pointFArr = {new PointF(rectFM20485a2.left, rectFM20485a2.top), new PointF(rectFM20485a2.right, rectFM20485a2.top), new PointF(rectFM20485a2.right, rectFM20485a2.bottom), new PointF(rectFM20485a2.left, rectFM20485a2.bottom)};
            for (int i103 = 0; i103 < 4; i103++) {
                C5144c c5144c = new C5144c();
                c5144c.f24094a = pointFArr[i103];
                c5144c.f24095b = true;
                c5144c.f24096c = false;
                c5144c.f24097d = false;
                c5144c.f24099f = i22;
                arrayList29.add(c5144c);
            }
            r13 = arrayList29;
        }
        return m2923t(i38, r13);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: i */
    public List m2929i() {
        return AbstractC7332o.m15762v0(this.f5117H.values());
    }

    /* JADX INFO: renamed from: k */
    public Integer m2930k(int i11) {
        Integer num = (Integer) ((LinkedHashMap) this.f5117H).get(Integer.valueOf(i11));
        if (num != null) {
            return num;
        }
        C1219i c1219i = (C1219i) this.f5122e;
        if (c1219i != null) {
            return c1219i.m2930k(i11);
        }
        return null;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: m */
    public void mo440m() {
        C10762a c10762a = (C10762a) this.f5121d;
        C10469b c10469b = (C10469b) this.f5124s;
        HashMap arguments = (HashMap) this.f5120c;
        AbstractC6405j.m14278f(arguments, "arguments");
        boolean zM20091F = false;
        if (c10469b.equals(AbstractC7661a.f32108b)) {
            Object obj = arguments.get(C10473f.m19773e("value"));
            C13209u c13209u = obj instanceof C13209u ? (C13209u) obj : null;
            if (c13209u != null) {
                Object obj2 = c13209u.f48430a;
                C13207s c13207s = obj2 instanceof C13207s ? (C13207s) obj2 : null;
                if (c13207s != null) {
                    zM20091F = c10762a.m20091F(c13207s.f48439a.f48428a);
                }
            }
        }
        if (zM20091F || c10762a.m20091F(c10469b)) {
            return;
        }
        ((List) this.f5123f).add(new C9537c(((InterfaceC9196f) this.f5122e).mo14055n(), arguments, (InterfaceC9216o0) this.f5117H));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: o */
    public InterfaceC9224s0 m2931o(int i11) {
        InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) this.f5117H.get(Integer.valueOf(i11));
        if (interfaceC9224s0 != null) {
            return interfaceC9224s0;
        }
        C1219i c1219i = (C1219i) this.f5120c;
        if (c1219i != null) {
            return c1219i.m2931o(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void m2932p(C8541b c8541b, int i11) {
        Iterable iterable;
        C8916a c8916a;
        String str;
        C4275b c4275bM16473h;
        String str2;
        Integer numValueOf;
        C1219i c1219i;
        InterfaceC8923h interfaceC8923hM18187a = ((C8921f) this.f5120c).m18187a(c8541b.f36128a);
        C10945g c10945g = (C10945g) ((InterfaceC11652c) this.f5124s);
        Iterable iterable2 = (Iterable) c10945g.m20322h(new C9699a(11, this, c8541b, false));
        if (iterable2.iterator().hasNext()) {
            if (interfaceC8923hM18187a == null) {
                AbstractC11879s9.m21257a("Uploader", "Unknown backend for %s, deleting event batch for it...", c8541b);
                c8916a = new C8916a(EnumC8918c.FATAL_ERROR, -1L);
                iterable = iterable2;
            } else {
                ArrayList<C8540a> arrayList = new ArrayList();
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C10940b) it.next()).f43584c);
                }
                byte[] bArr = c8541b.f36129b;
                C7834b c7834b = (C7834b) interfaceC8923hM18187a;
                HashMap map = new HashMap();
                for (C8540a c8540a : arrayList) {
                    String str3 = c8540a.f36122a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(c8540a);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c8540a);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    C8540a c8540a2 = (C8540a) ((List) entry.getValue()).get(0);
                    EnumC8208w enumC8208w = EnumC8208w.DEFAULT;
                    long jMo12872a = c7834b.f32652f.mo12872a();
                    long jMo12872a2 = c7834b.f32651e.mo12872a();
                    C8195j c8195j = new C8195j(EnumC8201p.ANDROID_FIREBASE, new C8193h(Integer.valueOf(c8540a2.m17634b("sdk-version")), c8540a2.m17633a("model"), c8540a2.m17633a("hardware"), c8540a2.m17633a("device"), c8540a2.m17633a("product"), c8540a2.m17633a("os-uild"), c8540a2.m17633a(EternalContract.EXTRA_MANUFACTURER), c8540a2.m17633a("fingerprint"), c8540a2.m17633a("locale"), c8540a2.m17633a(TextConst.KEY_PARAM_COUNTRY), c8540a2.m17633a("mcc_mnc"), c8540a2.m17633a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (C8540a c8540a3 : (List) entry.getValue()) {
                        C8544e c8544e = c8540a3.f36124c;
                        C7514b c7514b = c8544e.f36136a;
                        byte[] bArr2 = c8544e.f36137b;
                        Iterable iterable3 = iterable2;
                        if (c7514b.equals(new C7514b("proto"))) {
                            c1219i = new C1219i(5, false);
                            c1219i.f5122e = bArr2;
                        } else {
                            if (c7514b.equals(new C7514b(OCRServiceConstant.KEY_PARAM_JSON))) {
                                String str4 = new String(bArr2, Charset.forName("UTF-8"));
                                C1219i c1219i2 = new C1219i(5, false);
                                c1219i2.f5123f = str4;
                                c1219i = c1219i2;
                            } else {
                                Log.w("TransportRuntime.".concat("CctTransportBackend"), "Received event of unsupported encoding " + c7514b + ". Skipping...");
                            }
                            iterable2 = iterable3;
                        }
                        c1219i.f5119b = Long.valueOf(c8540a3.f36125d);
                        c1219i.f5121d = Long.valueOf(c8540a3.f36126e);
                        String str5 = (String) c8540a3.f36127f.get("tz-offset");
                        c1219i.f5124s = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        c1219i.f5117H = new C8199n(EnumC8206u.m17306a(c8540a3.m17634b("net-type")), EnumC8205t.m17304a(c8540a3.m17634b("mobile-subtype")));
                        Integer num = c8540a3.f36123b;
                        if (num != null) {
                            c1219i.f5120c = num;
                        }
                        String strM19441g = ((Long) c1219i.f5119b) == null ? " eventTimeMs" : "";
                        if (((Long) c1219i.f5121d) == null) {
                            strM19441g = strM19441g.concat(" eventUptimeMs");
                        }
                        if (((Long) c1219i.f5124s) == null) {
                            strM19441g = AbstractC10177l0.m19441g(strM19441g, " timezoneOffsetSeconds");
                        }
                        if (!strM19441g.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strM19441g));
                        }
                        arrayList4.add(new C8196k(((Long) c1219i.f5119b).longValue(), (Integer) c1219i.f5120c, ((Long) c1219i.f5121d).longValue(), (byte[]) c1219i.f5122e, (String) c1219i.f5123f, ((Long) c1219i.f5124s).longValue(), (C8199n) c1219i.f5117H));
                        iterable2 = iterable3;
                    }
                    arrayList3.add(new C8197l(jMo12872a, jMo12872a2, c8195j, numValueOf, str2, arrayList4, enumC8208w));
                }
                iterable = iterable2;
                C8194i c8194i = new C8194i(arrayList3);
                URL urlM16564b = c7834b.f32650d;
                if (bArr != null) {
                    try {
                        C7833a c7833aM16563a = C7833a.m16563a(bArr);
                        str = c7833aM16563a.f32646b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = c7833aM16563a.f32645a;
                        if (str6 != null) {
                            urlM16564b = C7834b.m16564b(str6);
                        }
                    } catch (IllegalArgumentException unused2) {
                        c8916a = new C8916a(EnumC8918c.FATAL_ERROR, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    C7238b c7238b = new C7238b(urlM16564b, c8194i, str, 5);
                    C7783n c7783n = new C7783n(c7834b);
                    int i12 = 5;
                    do {
                        c4275bM16473h = c7783n.m16473h(c7238b);
                        URL url = (URL) c4275bM16473h.f21537c;
                        if (url != null) {
                            AbstractC11879s9.m21257a("CctTransportBackend", "Following redirect to: %s", url);
                            c7238b = new C7238b(url, (C8194i) c7238b.f30698c, (String) c7238b.f30699d, 5);
                        } else {
                            c7238b = null;
                        }
                        if (c7238b == null) {
                            break;
                        } else {
                            i12--;
                        }
                    } while (i12 >= 1);
                    int i13 = c4275bM16473h.f21536b;
                    c8916a = i13 == 200 ? new C8916a(EnumC8918c.f37116OK, c4275bM16473h.f21535a) : (i13 >= 500 || i13 == 404) ? new C8916a(EnumC8918c.TRANSIENT_ERROR, -1L) : new C8916a(EnumC8918c.FATAL_ERROR, -1L);
                } catch (IOException e2) {
                    Log.e("TransportRuntime.".concat("CctTransportBackend"), "Could not make request to the backend", e2);
                    c8916a = new C8916a(EnumC8918c.TRANSIENT_ERROR, -1L);
                }
            }
            c10945g.m20322h(new C5031p(this, c8916a, iterable, c8541b, i11));
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: s */
    public void mo446s(C10473f c10473f, C10469b c10469b, C10473f c10473f2) {
        ((HashMap) this.f5120c).put(c10473f, new C13197i(c10469b, c10473f2));
    }

    public String toString() {
        String str;
        switch (this.f5118a) {
            case 3:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) this.f5121d);
                C1219i c1219i = (C1219i) this.f5120c;
                if (c1219i == null) {
                    str = "";
                } else {
                    str = ". Child of " + ((String) c1219i.f5121d);
                }
                sb2.append(str);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m2933u(String str) {
        int i11;
        String strM14162f;
        int iIndexOf;
        if (str.startsWith("[") && str.endsWith("]") && (iIndexOf = str.indexOf(37)) > 0) {
            C8617c2.m17693e(AbstractC6317a.m14162f(1, iIndexOf, str), "scope", C8617c2.f36320k, null);
        }
        C13075b c13075b = AbstractC4224c.f21351a;
        if (str.startsWith("[") && str.endsWith("]")) {
            strM14162f = AbstractC6317a.m14162f(1, 1, str);
            i11 = 16;
        } else {
            i11 = 4;
            strM14162f = str;
        }
        byte[] bArrM11693b = AbstractC4224c.m11693b(strM14162f, null);
        if (((bArrM11693b == null || bArrM11693b.length != i11) ? null : AbstractC4224c.m11692a(null, bArrM11693b)) == null) {
            C8617c2.m17693e(str, "host", C8617c2.f36321l, null);
        }
        this.f5124s = str;
    }

    /* JADX INFO: renamed from: v */
    public void m2934v(String str) {
        if (!str.isEmpty()) {
            if (C8617c2.f36318i.get(str.charAt(0))) {
                for (int i11 = 0; i11 < str.length(); i11++) {
                    if (!C8617c2.f36319j.get(str.charAt(i11))) {
                        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid character in scheme at index "));
                    }
                }
                this.f5119b = str;
                return;
            }
        }
        throw new IllegalArgumentException("Scheme must start with an alphabetic char");
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: w */
    public void mo450w(C10473f c10473f, C13194f c13194f) {
        ((HashMap) this.f5120c).put(c10473f, new C13209u(new C13207s(c13194f)));
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: x */
    public InterfaceC7675n mo451x(C10469b c10469b, C10473f c10473f) {
        ArrayList arrayList = new ArrayList();
        return new C0179d(((C10762a) this.f5119b).m20092G(c10469b, InterfaceC9216o0.f38079L0, arrayList), this, c10473f, arrayList);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: y */
    public void mo452y(C10473f c10473f, Object obj) {
        ((HashMap) this.f5120c).put(c10473f, C10762a.m20088v((C10762a) this.f5119b, c10473f, obj));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:102:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:108:0x0307  */
    /* JADX WARN: Code duplicated, block: B:113:0x0312  */
    /* JADX WARN: Code duplicated, block: B:118:0x0326  */
    /* JADX WARN: Code duplicated, block: B:125:0x0343  */
    /* JADX WARN: Code duplicated, block: B:126:0x0348  */
    /* JADX WARN: Code duplicated, block: B:129:0x0354  */
    /* JADX WARN: Code duplicated, block: B:136:0x037c  */
    /* JADX WARN: Code duplicated, block: B:137:0x037f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0383  */
    /* JADX WARN: Code duplicated, block: B:140:0x0388  */
    /* JADX WARN: Code duplicated, block: B:143:0x0392  */
    /* JADX WARN: Code duplicated, block: B:144:0x0397  */
    /* JADX WARN: Code duplicated, block: B:146:0x039d  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:150:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x0144  */
    /* JADX WARN: Code duplicated, block: B:49:0x0171  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0196  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:69:0x01de  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c6  */
    /* JADX WARN: Instruction removed from duplicated block: B:153:0x03c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01c7, please report this as an issue */
    /* JADX INFO: renamed from: z */
    public AbstractC6977b0 m2935z(C8334t0 proto, boolean z9) {
        InterfaceC7001m0 interfaceC7001m0M16252d;
        InterfaceC9203i interfaceC9203iM2912D;
        Object next;
        C6993i0 c6993i0M2911B;
        ArrayList arrayList;
        int i11;
        List listM15762v0;
        AbstractC6977b0 abstractC6977b0M15159u;
        C7000m c7000mM15181p;
        boolean z11;
        int size;
        AbstractC6977b0 abstractC6977b0M15159u2;
        InterfaceC9203i interfaceC9203iMo13435f;
        AbstractC8284l abstractC8284lM21043e;
        AbstractC7007p0 abstractC7007p0;
        AbstractC7022x abstractC7022xMo15190b;
        InterfaceC9203i interfaceC9203iMo13435f2;
        C10470c c10470cM2946g;
        AbstractC7022x abstractC7022xMo15190b2;
        InterfaceC9184b interfaceC9184b;
        C10470c c10470cM2942c;
        int size2;
        C8334t0 c8334t0M20997a;
        int i12;
        C8330r0 c8330r0;
        InterfaceC9224s0 interfaceC9224s0;
        EnumC8328q0 enumC8328q0;
        int i13;
        EnumC6981c1 enumC6981c1;
        C8334t0 c8334t0M21010n;
        Object c6989g0;
        C5502m c5502m = (C5502m) this.f5119b;
        C0178c c0178c = (C0178c) c5502m.f25311d;
        C5500k c5500k = (C5500k) c5502m.f25308a;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        AbstractC6405j.m14278f(proto, "proto");
        if (proto.m17456q()) {
            if (AbstractC11400y1.m20675a((InterfaceC9244f) c5502m.f25309b, proto.f35253L).f41882c) {
                ((C5500k) c5502m.f25308a).f25287g.getClass();
            }
        } else if ((proto.f35261c & 128) == 128) {
            if (AbstractC11400y1.m20675a((InterfaceC9244f) c5502m.f25309b, proto.f35257X).f41882c) {
                ((C5500k) c5502m.f25308a).f25287g.getClass();
            }
        }
        boolean z12 = false;
        if (!proto.m17456q()) {
            int i14 = proto.f35261c;
            if ((i14 & 32) == 32) {
                interfaceC9203iM2912D = m2931o(proto.f35254M);
                if (interfaceC9203iM2912D == null) {
                    C7694l c7694l = C7694l.f32170a;
                    interfaceC7001m0M16252d = C7694l.m16252d(EnumC7693k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.f35254M), (String) this.f5122e);
                }
            } else if ((i14 & 64) == 64) {
                String string = ((InterfaceC9244f) c5502m.f25309b).getString(proto.f35255Q);
                Iterator it = m2929i().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC6405j.m14274b(((InterfaceC9224s0) next).getName().m19776b(), string));
                InterfaceC9224s0 interfaceC9224s1 = (InterfaceC9224s0) next;
                if (interfaceC9224s1 == null) {
                    C7694l c7694l2 = C7694l.f32170a;
                    interfaceC7001m0M16252d = C7694l.m16252d(EnumC7693k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, interfaceC9209l.toString());
                } else {
                    interfaceC9203iM2912D = interfaceC9224s1;
                }
            } else if ((i14 & 128) == 128) {
                interfaceC9203iM2912D = (InterfaceC9203i) ((C6450j) this.f5124s).invoke(Integer.valueOf(proto.f35257X));
                if (interfaceC9203iM2912D == null) {
                    interfaceC9203iM2912D = m2912D(this, proto, proto.f35257X);
                }
            } else {
                C7694l c7694l3 = C7694l.f32170a;
                interfaceC7001m0M16252d = C7694l.m16252d(EnumC7693k.UNKNOWN_TYPE, new String[0]);
            }
            boolean z13 = true;
            if (C7694l.m16254f(interfaceC7001m0M16252d.mo13435f())) {
                C7694l c7694l4 = C7694l.f32170a;
                EnumC7693k kind = EnumC7693k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {interfaceC7001m0M16252d.toString()};
                AbstractC6405j.m14278f(kind, "kind");
                return C7694l.m16253e(kind, C7339v.f30921a, interfaceC7001m0M16252d, (String[]) Arrays.copyOf(strArr, 1));
            }
            C6208a c6208a = new C6208a(c5500k.f25281a, new C3604m(5, this, proto, z12));
            c6993i0M2911B = m2911B(c5500k.f25298r, c6208a, interfaceC7001m0M16252d, interfaceC9209l);
            ArrayList arrayListM2910A = m2910A(proto, this);
            arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM2910A, 10));
            i11 = 0;
            for (Object obj : arrayListM2910A) {
                i12 = i11 + 1;
                if (i11 >= 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                c8330r0 = (C8330r0) obj;
                List parameters = interfaceC7001m0M16252d.getParameters();
                AbstractC6405j.m14277e(parameters, "getParameters(...)");
                interfaceC9224s0 = (InterfaceC9224s0) AbstractC7332o.m15723K(i11, parameters);
                enumC8328q0 = c8330r0.f35230c;
                if (enumC8328q0 == EnumC8328q0.STAR) {
                    AbstractC6405j.m14277e(enumC8328q0, "getProjection(...)");
                    i13 = AbstractC5514y.f25352d[enumC8328q0.ordinal()];
                    if (i13 != 1) {
                        enumC6981c1 = EnumC6981c1.IN_VARIANCE;
                    } else if (i13 != 2) {
                        enumC6981c1 = EnumC6981c1.OUT_VARIANCE;
                    } else {
                        if (i13 != 3) {
                            if (i13 != 4) {
                                throw new C0436e0(7);
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + enumC8328q0);
                        }
                        enumC6981c1 = EnumC6981c1.INVARIANT;
                    }
                    c8334t0M21010n = AbstractC11722f8.m21010n(c8330r0, c0178c);
                    if (c8334t0M21010n == null) {
                        c6989g0 = new C6989g0(C7694l.m16251c(EnumC7693k.NO_RECORDED_TYPE, c8330r0.toString()));
                    } else {
                        c6989g0 = new C6989g0(m2924C(c8334t0M21010n), enumC6981c1);
                    }
                } else if (interfaceC9224s0 == null) {
                    c6989g0 = new C6987f0(c5500k.f25282b.mo16225e());
                } else {
                    c6989g0 = new C6989g0(interfaceC9224s0);
                }
                arrayList.add(c6989g0);
                i11 = i12;
            }
            Object obj2 = null;
            listM15762v0 = AbstractC7332o.m15762v0(arrayList);
            InterfaceC9203i interfaceC9203iMo13435f3 = interfaceC7001m0M16252d.mo13435f();
            if (!z9 && (interfaceC9203iMo13435f3 instanceof InterfaceC9222r0)) {
                InterfaceC9222r0 interfaceC9222r0 = (InterfaceC9222r0) interfaceC9203iMo13435f3;
                C6984e c6984e = new C6984e();
                List parameters2 = ((AbstractC10433f) interfaceC9222r0).f41705L.getParameters();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((InterfaceC9224s0) it2.next()).mo16224a());
                }
                C0726b0 c0726b0 = new C0726b0(obj2, interfaceC9222r0, listM15762v0, AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList2, listM15762v0)), 19);
                C6993i0.f30074b.getClass();
                C6993i0 attributes = C6993i0.f30075c;
                AbstractC6405j.m14278f(attributes, "attributes");
                AbstractC6977b0 abstractC6977b0M15185i = c6984e.m15185i(c0726b0, attributes, false, 0, true);
                List list = c5500k.f25298r;
                ArrayList arrayListM15742d0 = AbstractC7332o.m15742d0(c6208a, abstractC6977b0M15185i.getAnnotations());
                C6993i0 c6993i0M2911B2 = m2911B(list, arrayListM15742d0.isEmpty() ? C9541g.f39176a : new C9543i(0, arrayListM15742d0), interfaceC7001m0M16252d, interfaceC9209l);
                if (!AbstractC7027z0.m15230e(abstractC6977b0M15185i) && !proto.f35263e) {
                    z13 = false;
                }
                abstractC6977b0M15159u = abstractC6977b0M15185i.mo14021u0(z13).mo14016A0(c6993i0M2911B2);
            } else if (AbstractC9242d.f38134a.mo337d(proto.f35266i2).booleanValue()) {
                z11 = proto.f35263e;
                size = interfaceC7001m0M16252d.getParameters().size() - listM15762v0.size();
                if (size == 0) {
                    abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, z11);
                    interfaceC9203iMo13435f = abstractC6977b0M15159u2.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f == null && (interfaceC9203iMo13435f instanceof InterfaceC9196f) && AbstractC8039i.m17074I(interfaceC9203iMo13435f)) {
                        abstractC8284lM21043e = AbstractC11738h0.m21043e(AbstractC1226e.m2947h(interfaceC9203iMo13435f));
                    } else {
                        abstractC8284lM21043e = null;
                    }
                    if (AbstractC6405j.m14274b(abstractC8284lM21043e, C8280h.f34857c) || (abstractC7007p0 = (AbstractC7007p0) AbstractC7332o.m15730R(AbstractC11738h0.m21045g(abstractC6977b0M15159u2))) == null || (abstractC7022xMo15190b = abstractC7007p0.mo15190b()) == null) {
                        abstractC6977b0M15159u2 = null;
                    } else {
                        interfaceC9203iMo13435f2 = abstractC7022xMo15190b.mo15168i0().mo13435f();
                        if (interfaceC9203iMo13435f2 != null) {
                            c10470cM2946g = AbstractC1226e.m2946g(interfaceC9203iMo13435f2);
                        } else {
                            c10470cM2946g = null;
                        }
                        if (abstractC7022xMo15190b.mo15166R().size() == 1 && (AbstractC6405j.m14274b(c10470cM2946g, AbstractC8047q.f34094g) || AbstractC6405j.m14274b(c10470cM2946g, AbstractC5494e0.f25270a))) {
                            abstractC7022xMo15190b2 = ((AbstractC7007p0) AbstractC7332o.m15749k0(abstractC7022xMo15190b.mo15166R())).mo15190b();
                            AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                            if (interfaceC9209l instanceof InterfaceC9184b) {
                                interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
                            } else {
                                interfaceC9184b = null;
                            }
                            if (interfaceC9184b != null) {
                                c10470cM2942c = AbstractC1226e.m2942c(interfaceC9184b);
                            } else {
                                c10470cM2942c = null;
                            }
                            if (AbstractC6405j.m14274b(c10470cM2942c, AbstractC5486a0.f25263a)) {
                                abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                            } else {
                                abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                            }
                        }
                    }
                } else if (size != 1 && (size2 = listM15762v0.size() - 1) >= 0) {
                    InterfaceC7001m0 interfaceC7001m0Mo13451s = interfaceC7001m0M16252d.mo15129e().m17099v(size2).mo13451s();
                    AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
                    abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0Mo13451s, z11);
                } else {
                    abstractC6977b0M15159u2 = null;
                }
                if (abstractC6977b0M15159u2 == null) {
                    C7694l c7694l5 = C7694l.f32170a;
                    abstractC6977b0M15159u = C7694l.m16253e(EnumC7693k.INCONSISTENT_SUSPEND_FUNCTION, listM15762v0, interfaceC7001m0M16252d, new String[0]);
                } else {
                    abstractC6977b0M15159u = abstractC6977b0M15159u2;
                }
            } else {
                abstractC6977b0M15159u = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, proto.f35263e);
                if (AbstractC9242d.f38135b.mo337d(proto.f35266i2).booleanValue()) {
                    c7000mM15181p = C6984e.m15181p(abstractC6977b0M15159u, true);
                    if (c7000mM15181p == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC6977b0M15159u + '\'').toString());
                    }
                    abstractC6977b0M15159u = c7000mM15181p;
                }
            }
            c8334t0M20997a = AbstractC11722f8.m20997a(proto, c0178c);
            if (c8334t0M20997a != null) {
                return AbstractC6979c.m15137G(abstractC6977b0M15159u, m2935z(c8334t0M20997a, false));
            }
            return abstractC6977b0M15159u;
        }
        interfaceC9203iM2912D = (InterfaceC9203i) ((C6450j) this.f5123f).invoke(Integer.valueOf(proto.f35253L));
        if (interfaceC9203iM2912D == null) {
            interfaceC9203iM2912D = m2912D(this, proto, proto.f35253L);
        }
        interfaceC7001m0M16252d = interfaceC9203iM2912D.mo13451s();
        AbstractC6405j.m14277e(interfaceC7001m0M16252d, "getTypeConstructor(...)");
        boolean z14 = true;
        if (C7694l.m16254f(interfaceC7001m0M16252d.mo13435f())) {
            C7694l c7694l6 = C7694l.f32170a;
            EnumC7693k kind2 = EnumC7693k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {interfaceC7001m0M16252d.toString()};
            AbstractC6405j.m14278f(kind2, "kind");
            return C7694l.m16253e(kind2, C7339v.f30921a, interfaceC7001m0M16252d, (String[]) Arrays.copyOf(strArr2, 1));
        }
        C6208a c6208a2 = new C6208a(c5500k.f25281a, new C3604m(5, this, proto, z12));
        c6993i0M2911B = m2911B(c5500k.f25298r, c6208a2, interfaceC7001m0M16252d, interfaceC9209l);
        ArrayList arrayListM2910A2 = m2910A(proto, this);
        arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM2910A2, 10));
        i11 = 0;
        while (r11.hasNext()) {
            i12 = i11 + 1;
            if (i11 >= 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            c8330r0 = (C8330r0) obj;
            List parameters3 = interfaceC7001m0M16252d.getParameters();
            AbstractC6405j.m14277e(parameters3, "getParameters(...)");
            interfaceC9224s0 = (InterfaceC9224s0) AbstractC7332o.m15723K(i11, parameters3);
            enumC8328q0 = c8330r0.f35230c;
            if (enumC8328q0 == EnumC8328q0.STAR) {
                AbstractC6405j.m14277e(enumC8328q0, "getProjection(...)");
                i13 = AbstractC5514y.f25352d[enumC8328q0.ordinal()];
                if (i13 != 1) {
                    enumC6981c1 = EnumC6981c1.IN_VARIANCE;
                } else if (i13 != 2) {
                    enumC6981c1 = EnumC6981c1.OUT_VARIANCE;
                } else {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            throw new C0436e0(7);
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + enumC8328q0);
                    }
                    enumC6981c1 = EnumC6981c1.INVARIANT;
                }
                c8334t0M21010n = AbstractC11722f8.m21010n(c8330r0, c0178c);
                if (c8334t0M21010n == null) {
                    c6989g0 = new C6989g0(C7694l.m16251c(EnumC7693k.NO_RECORDED_TYPE, c8330r0.toString()));
                } else {
                    c6989g0 = new C6989g0(m2924C(c8334t0M21010n), enumC6981c1);
                }
            } else if (interfaceC9224s0 == null) {
                c6989g0 = new C6987f0(c5500k.f25282b.mo16225e());
            } else {
                c6989g0 = new C6989g0(interfaceC9224s0);
            }
            arrayList.add(c6989g0);
            i11 = i12;
        }
        Object obj3 = null;
        listM15762v0 = AbstractC7332o.m15762v0(arrayList);
        InterfaceC9203i interfaceC9203iMo13435f4 = interfaceC7001m0M16252d.mo13435f();
        if (!z9) {
            if (AbstractC9242d.f38134a.mo337d(proto.f35266i2).booleanValue()) {
                z11 = proto.f35263e;
                size = interfaceC7001m0M16252d.getParameters().size() - listM15762v0.size();
                if (size == 0) {
                    abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, z11);
                    interfaceC9203iMo13435f = abstractC6977b0M15159u2.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f == null) {
                        abstractC8284lM21043e = null;
                    } else {
                        abstractC8284lM21043e = null;
                    }
                    if (AbstractC6405j.m14274b(abstractC8284lM21043e, C8280h.f34857c)) {
                        abstractC6977b0M15159u2 = null;
                    } else {
                        interfaceC9203iMo13435f2 = abstractC7022xMo15190b.mo15168i0().mo13435f();
                        if (interfaceC9203iMo13435f2 != null) {
                            c10470cM2946g = AbstractC1226e.m2946g(interfaceC9203iMo13435f2);
                        } else {
                            c10470cM2946g = null;
                        }
                        if (abstractC7022xMo15190b.mo15166R().size() == 1) {
                            abstractC7022xMo15190b2 = ((AbstractC7007p0) AbstractC7332o.m15749k0(abstractC7022xMo15190b.mo15166R())).mo15190b();
                            AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                            if (interfaceC9209l instanceof InterfaceC9184b) {
                                interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
                            } else {
                                interfaceC9184b = null;
                            }
                            if (interfaceC9184b != null) {
                                c10470cM2942c = AbstractC1226e.m2942c(interfaceC9184b);
                            } else {
                                c10470cM2942c = null;
                            }
                            if (AbstractC6405j.m14274b(c10470cM2942c, AbstractC5486a0.f25263a)) {
                                abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                            } else {
                                abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                            }
                        }
                    }
                } else if (size != 1) {
                    abstractC6977b0M15159u2 = null;
                } else {
                    InterfaceC7001m0 interfaceC7001m0Mo13451s2 = interfaceC7001m0M16252d.mo15129e().m17099v(size2).mo13451s();
                    AbstractC6405j.m14277e(interfaceC7001m0Mo13451s2, "getTypeConstructor(...)");
                    abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0Mo13451s2, z11);
                }
                if (abstractC6977b0M15159u2 == null) {
                    C7694l c7694l7 = C7694l.f32170a;
                    abstractC6977b0M15159u = C7694l.m16253e(EnumC7693k.INCONSISTENT_SUSPEND_FUNCTION, listM15762v0, interfaceC7001m0M16252d, new String[0]);
                } else {
                    abstractC6977b0M15159u = abstractC6977b0M15159u2;
                }
            } else {
                abstractC6977b0M15159u = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, proto.f35263e);
                if (AbstractC9242d.f38135b.mo337d(proto.f35266i2).booleanValue()) {
                    c7000mM15181p = C6984e.m15181p(abstractC6977b0M15159u, true);
                    if (c7000mM15181p == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC6977b0M15159u + '\'').toString());
                    }
                    abstractC6977b0M15159u = c7000mM15181p;
                }
            }
        } else if (AbstractC9242d.f38134a.mo337d(proto.f35266i2).booleanValue()) {
            z11 = proto.f35263e;
            size = interfaceC7001m0M16252d.getParameters().size() - listM15762v0.size();
            if (size == 0) {
                abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, z11);
                interfaceC9203iMo13435f = abstractC6977b0M15159u2.mo15168i0().mo13435f();
                if (interfaceC9203iMo13435f == null) {
                    abstractC8284lM21043e = null;
                } else {
                    abstractC8284lM21043e = null;
                }
                if (AbstractC6405j.m14274b(abstractC8284lM21043e, C8280h.f34857c)) {
                    abstractC6977b0M15159u2 = null;
                } else {
                    interfaceC9203iMo13435f2 = abstractC7022xMo15190b.mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f2 != null) {
                        c10470cM2946g = AbstractC1226e.m2946g(interfaceC9203iMo13435f2);
                    } else {
                        c10470cM2946g = null;
                    }
                    if (abstractC7022xMo15190b.mo15166R().size() == 1) {
                        abstractC7022xMo15190b2 = ((AbstractC7007p0) AbstractC7332o.m15749k0(abstractC7022xMo15190b.mo15166R())).mo15190b();
                        AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                        if (interfaceC9209l instanceof InterfaceC9184b) {
                            interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
                        } else {
                            interfaceC9184b = null;
                        }
                        if (interfaceC9184b != null) {
                            c10470cM2942c = AbstractC1226e.m2942c(interfaceC9184b);
                        } else {
                            c10470cM2942c = null;
                        }
                        if (AbstractC6405j.m14274b(c10470cM2942c, AbstractC5486a0.f25263a)) {
                            abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                        } else {
                            abstractC6977b0M15159u2 = m2915d(abstractC6977b0M15159u2, abstractC7022xMo15190b2);
                        }
                    }
                }
            } else if (size != 1) {
                abstractC6977b0M15159u2 = null;
            } else {
                InterfaceC7001m0 interfaceC7001m0Mo13451s3 = interfaceC7001m0M16252d.mo15129e().m17099v(size2).mo13451s();
                AbstractC6405j.m14277e(interfaceC7001m0Mo13451s3, "getTypeConstructor(...)");
                abstractC6977b0M15159u2 = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0Mo13451s3, z11);
            }
            if (abstractC6977b0M15159u2 == null) {
                C7694l c7694l8 = C7694l.f32170a;
                abstractC6977b0M15159u = C7694l.m16253e(EnumC7693k.INCONSISTENT_SUSPEND_FUNCTION, listM15762v0, interfaceC7001m0M16252d, new String[0]);
            } else {
                abstractC6977b0M15159u = abstractC6977b0M15159u2;
            }
        } else {
            abstractC6977b0M15159u = AbstractC6979c.m15159u(listM15762v0, c6993i0M2911B, interfaceC7001m0M16252d, proto.f35263e);
            if (AbstractC9242d.f38135b.mo337d(proto.f35266i2).booleanValue()) {
                c7000mM15181p = C6984e.m15181p(abstractC6977b0M15159u, true);
                if (c7000mM15181p == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC6977b0M15159u + '\'').toString());
                }
                abstractC6977b0M15159u = c7000mM15181p;
            }
        }
        c8334t0M20997a = AbstractC11722f8.m20997a(proto, c0178c);
        if (c8334t0M20997a != null) {
            return AbstractC6979c.m15137G(abstractC6977b0M15159u, m2935z(c8334t0M20997a, false));
        }
        return abstractC6977b0M15159u;
    }

    public C1219i(InterfaceC9244f strings, C0178c c0178c, C9249k c9249k, C1219i c1219i, List contextExtensions) {
        this.f5118a = 0;
        AbstractC6405j.m14278f(strings, "strings");
        AbstractC6405j.m14278f(contextExtensions, "contextExtensions");
        this.f5119b = strings;
        this.f5120c = c0178c;
        this.f5121d = c9249k;
        this.f5122e = c1219i;
        this.f5123f = contextExtensions;
        this.f5117H = new LinkedHashMap();
        InterfaceC3574k.f19404a.getClass();
        this.f5124s = C3573j.m10787a();
    }

    public C1219i(C5502m c5502m, C1219i c1219i, List typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        this.f5118a = 3;
        AbstractC6405j.m14278f(typeParameterProtos, "typeParameterProtos");
        AbstractC6405j.m14278f(debugName, "debugName");
        this.f5119b = c5502m;
        this.f5120c = c1219i;
        this.f5121d = debugName;
        this.f5122e = str;
        C5500k c5500k = (C5500k) c5502m.f25308a;
        this.f5123f = c5500k.f25281a.m14339c(new C5488b0(0, this));
        this.f5124s = c5500k.f25281a.m14339c(new C5488b0(1, this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = C7340w.f30922a;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                C8344y0 c8344y0 = (C8344y0) it.next();
                linkedHashMap.put(Integer.valueOf(c8344y0.f35344d), new C6229v((C5502m) this.f5119b, c8344y0, i11));
                i11++;
            }
        }
        this.f5117H = linkedHashMap;
    }

    public C1219i(Context context, C8921f c8921f, InterfaceC10941c interfaceC10941c, C10725d c10725d, Executor executor, InterfaceC11652c interfaceC11652c, InterfaceC12294a interfaceC12294a) {
        this.f5118a = 8;
        this.f5119b = context;
        this.f5120c = c8921f;
        this.f5121d = interfaceC10941c;
        this.f5122e = c10725d;
        this.f5123f = executor;
        this.f5124s = interfaceC11652c;
        this.f5117H = interfaceC12294a;
    }

    public C1219i(int i11) {
        this.f5118a = i11;
        switch (i11) {
            case 7:
                this.f5120c = "";
                break;
            default:
                this.f5119b = new ArrayList();
                this.f5120c = null;
                this.f5121d = null;
                this.f5122e = null;
                this.f5123f = null;
                this.f5124s = null;
                this.f5117H = null;
                break;
        }
    }

    public C1219i(C10762a c10762a, InterfaceC9196f interfaceC9196f, C10469b c10469b, List list, InterfaceC9216o0 interfaceC9216o0) {
        this.f5118a = 4;
        this.f5121d = c10762a;
        this.f5122e = interfaceC9196f;
        this.f5124s = c10469b;
        this.f5123f = list;
        this.f5117H = interfaceC9216o0;
        this.f5119b = c10762a;
        this.f5120c = new HashMap();
    }

    public C1219i(String str, Class cls, Class cls2, String str2, boolean z9, boolean z11) {
        this.f5118a = 1;
        Method methodM4215D = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8492i("get", str), new Class[0]);
        this.f5119b = methodM4215D;
        this.f5120c = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("get", str), new Class[0]);
        this.f5121d = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("set", str), new Class[]{methodM4215D.getReturnType()});
        this.f5122e = z11 ? AbstractC1880k6.m4215D(cls, AbstractC2834b.m8492i("has", str), new Class[0]) : null;
        this.f5123f = z11 ? AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("has", str), new Class[0]) : null;
        AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i(ExtensionConst.VALUE_SCS_OP_CLEAR, str), new Class[0]);
        this.f5124s = z9 ? AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str2, "Case"), new Class[0]) : null;
        this.f5117H = z9 ? AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str2, "Case"), new Class[0]) : null;
    }
}
