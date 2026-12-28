package p367p5;

import ac.C0222h;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.recyclerview.widget.C0586c;
import androidx.recyclerview.widget.C0612p;
import bw.C1219i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p005a4.RunnableC0089a;
import p359ow.C8055d;
import p389q8.C8541b;
import p499v8.C10725d;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p544x8.C11650a;
import p544x8.InterfaceC11652c;

/* JADX INFO: renamed from: p5.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8127c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34379a = 0;

    /* JADX INFO: renamed from: b */
    public final int f34380b;

    /* JADX INFO: renamed from: c */
    public final Object f34381c;

    /* JADX INFO: renamed from: d */
    public final Object f34382d;

    /* JADX INFO: renamed from: e */
    public final Object f34383e;

    public RunnableC8127c(C1219i c1219i, C8541b c8541b, int i11, Runnable runnable) {
        this.f34381c = c1219i;
        this.f34382d = c8541b;
        this.f34380b = i11;
        this.f34383e = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x0168  */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:69:0x018d  */
    @Override // java.lang.Runnable
    public final void run() {
        int i11;
        C8137h c8137h;
        int i12;
        C8135g c8135g;
        C8131e c8131e;
        int i13;
        int i14;
        C8137h c8137h2;
        C8137h c8137h3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        switch (this.f34379a) {
            case 0:
                C8055d c8055d = new C8055d(this);
                int iM17121B = c8055d.m17121B();
                int iM17144q = c8055d.m17144q();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                C8135g c8135g2 = new C8135g();
                int i31 = 0;
                c8135g2.f34400a = 0;
                c8135g2.f34401b = iM17121B;
                c8135g2.f34402c = 0;
                c8135g2.f34403d = iM17144q;
                arrayList2.add(c8135g2);
                int i32 = iM17121B + iM17144q;
                int i33 = 1;
                int i34 = (((i32 + 1) / 2) * 2) + 1;
                int[] iArr = new int[i34];
                int i35 = i34 / 2;
                int[] iArr2 = new int[i34];
                ArrayList arrayList3 = new ArrayList();
                while (!arrayList2.isEmpty()) {
                    C8135g c8135g3 = (C8135g) arrayList2.remove(arrayList2.size() - i33);
                    if (c8135g3.m17264b() < i33 || c8135g3.m17263a() < i33) {
                        i11 = i35;
                        c8137h = null;
                    } else {
                        int iM17263a = ((c8135g3.m17263a() + c8135g3.m17264b()) + i33) / 2;
                        int i36 = i33 + i35;
                        iArr[i36] = c8135g3.f34400a;
                        iArr2[i36] = c8135g3.f34401b;
                        int i37 = i31;
                        while (true) {
                            if (i37 < iM17263a) {
                                int i38 = Math.abs(c8135g3.m17264b() - c8135g3.m17263a()) % 2 == i33 ? i33 : i31;
                                int iM17264b = c8135g3.m17264b() - c8135g3.m17263a();
                                int i39 = -i37;
                                int i41 = i39;
                                while (true) {
                                    if (i41 <= i37) {
                                        if (i41 != i39) {
                                            if (i41 != i37) {
                                                i19 = i41;
                                                if (iArr[i41 + 1 + i35] > iArr[(i41 - 1) + i35]) {
                                                }
                                                i11 = i35;
                                                i23 = ((i22 - c8135g3.f34400a) + c8135g3.f34402c) - i19;
                                                if (i37 == 0 && i22 == i21) {
                                                    i24 = i23 - 1;
                                                } else {
                                                    i24 = i23;
                                                }
                                                int i42 = iM17263a;
                                                i25 = i23;
                                                i26 = i22;
                                                i14 = i42;
                                                i27 = i38;
                                                while (i26 < c8135g3.f34401b && i25 < c8135g3.f34403d && c8055d.m17135f(i26, i25)) {
                                                    i26++;
                                                    i25++;
                                                }
                                                iArr[i19 + i11] = i26;
                                                if (i27 != 0) {
                                                    i29 = iM17264b - i19;
                                                    i28 = iM17264b;
                                                    if (i29 >= i39 + 1 && i29 <= i37 - 1 && iArr2[i29 + i11] <= i26) {
                                                        c8137h2 = new C8137h();
                                                        c8137h2.f34405a = i21;
                                                        c8137h2.f34406b = i24;
                                                        c8137h2.f34407c = i26;
                                                        c8137h2.f34408d = i25;
                                                        i13 = 0;
                                                        c8137h2.f34409e = false;
                                                    }
                                                } else {
                                                    i28 = iM17264b;
                                                }
                                                i31 = 0;
                                                i41 = i19 + 2;
                                                i35 = i11;
                                                iM17263a = i14;
                                                i38 = i27;
                                                iM17264b = i28;
                                            } else {
                                                i19 = i41;
                                            }
                                            i21 = iArr[(i19 - 1) + i35];
                                            i22 = i21 + 1;
                                            i11 = i35;
                                            i23 = ((i22 - c8135g3.f34400a) + c8135g3.f34402c) - i19;
                                            if (i37 == 0) {
                                                i24 = i23;
                                            } else {
                                                i24 = i23;
                                            }
                                            int i43 = iM17263a;
                                            i25 = i23;
                                            i26 = i22;
                                            i14 = i43;
                                            i27 = i38;
                                            while (i26 < c8135g3.f34401b) {
                                                i26++;
                                                i25++;
                                            }
                                            iArr[i19 + i11] = i26;
                                            if (i27 != 0) {
                                                i29 = iM17264b - i19;
                                                i28 = iM17264b;
                                                if (i29 >= i39 + 1) {
                                                    c8137h2 = new C8137h();
                                                    c8137h2.f34405a = i21;
                                                    c8137h2.f34406b = i24;
                                                    c8137h2.f34407c = i26;
                                                    c8137h2.f34408d = i25;
                                                    i13 = 0;
                                                    c8137h2.f34409e = false;
                                                }
                                            } else {
                                                i28 = iM17264b;
                                            }
                                            i31 = 0;
                                            i41 = i19 + 2;
                                            i35 = i11;
                                            iM17263a = i14;
                                            i38 = i27;
                                            iM17264b = i28;
                                        } else {
                                            i19 = i41;
                                        }
                                        i21 = iArr[i19 + 1 + i35];
                                        i22 = i21;
                                        i11 = i35;
                                        i23 = ((i22 - c8135g3.f34400a) + c8135g3.f34402c) - i19;
                                        if (i37 == 0) {
                                            i24 = i23;
                                        } else {
                                            i24 = i23;
                                        }
                                        int i44 = iM17263a;
                                        i25 = i23;
                                        i26 = i22;
                                        i14 = i44;
                                        i27 = i38;
                                        while (i26 < c8135g3.f34401b) {
                                            i26++;
                                            i25++;
                                        }
                                        iArr[i19 + i11] = i26;
                                        if (i27 != 0) {
                                            i29 = iM17264b - i19;
                                            i28 = iM17264b;
                                            if (i29 >= i39 + 1) {
                                                c8137h2 = new C8137h();
                                                c8137h2.f34405a = i21;
                                                c8137h2.f34406b = i24;
                                                c8137h2.f34407c = i26;
                                                c8137h2.f34408d = i25;
                                                i13 = 0;
                                                c8137h2.f34409e = false;
                                            }
                                        } else {
                                            i28 = iM17264b;
                                        }
                                        i31 = 0;
                                        i41 = i19 + 2;
                                        i35 = i11;
                                        iM17263a = i14;
                                        i38 = i27;
                                        iM17264b = i28;
                                    } else {
                                        i13 = i31;
                                        i11 = i35;
                                        i14 = iM17263a;
                                        c8137h2 = null;
                                    }
                                }
                                if (c8137h2 != null) {
                                    c8137h = c8137h2;
                                } else {
                                    int i45 = (c8135g3.m17264b() - c8135g3.m17263a()) % 2 == 0 ? 1 : i13;
                                    int iM17264b2 = c8135g3.m17264b() - c8135g3.m17263a();
                                    int i46 = i39;
                                    while (true) {
                                        if (i46 <= i37) {
                                            if (i46 == i39 || (i46 != i37 && iArr2[i46 + 1 + i11] < iArr2[(i46 - 1) + i11])) {
                                                i15 = iArr2[i46 + 1 + i11];
                                                i16 = i15;
                                            } else {
                                                i15 = iArr2[(i46 - 1) + i11];
                                                i16 = i15 - 1;
                                            }
                                            int i47 = c8135g3.f34403d - ((c8135g3.f34401b - i16) - i46);
                                            if (i37 != 0 && i16 == i15) {
                                                i47++;
                                            }
                                            int i48 = i45;
                                            int i49 = i16;
                                            int i51 = i47;
                                            int i52 = iM17264b2;
                                            while (true) {
                                                if (i49 <= c8135g3.f34400a || i51 <= c8135g3.f34402c) {
                                                    i17 = i46;
                                                } else {
                                                    i17 = i46;
                                                    if (c8055d.m17135f(i49 - 1, i51 - 1)) {
                                                        i49--;
                                                        i51--;
                                                        i46 = i17;
                                                    }
                                                }
                                            }
                                            iArr2[i17 + i11] = i49;
                                            if (i48 == 0 || (i18 = i52 - i17) < i39 || i18 > i37 || iArr[i18 + i11] < i49) {
                                                i46 = i17 + 2;
                                                i45 = i48;
                                                iM17264b2 = i52;
                                            } else {
                                                c8137h3 = new C8137h();
                                                c8137h3.f34405a = i49;
                                                c8137h3.f34406b = i51;
                                                c8137h3.f34407c = i15;
                                                c8137h3.f34408d = i47;
                                                c8137h3.f34409e = true;
                                            }
                                        } else {
                                            c8137h3 = null;
                                        }
                                    }
                                    if (c8137h3 != null) {
                                        c8137h = c8137h3;
                                    } else {
                                        i37++;
                                        i35 = i11;
                                        iM17263a = i14;
                                        i33 = 1;
                                        i31 = 0;
                                    }
                                }
                            } else {
                                i11 = i35;
                                c8137h = null;
                            }
                        }
                    }
                    if (c8137h != null) {
                        if (c8137h.m17265a() > 0) {
                            int i53 = c8137h.f34408d;
                            int i54 = c8137h.f34406b;
                            int i55 = i53 - i54;
                            int i56 = c8137h.f34407c;
                            int i57 = c8137h.f34405a;
                            int i58 = i56 - i57;
                            if (i55 == i58) {
                                c8131e = new C8131e(i57, i54, i58);
                            } else if (c8137h.f34409e) {
                                c8131e = new C8131e(i57, i54, c8137h.m17265a());
                            } else {
                                c8131e = i55 > i58 ? new C8131e(i57, i54 + 1, c8137h.m17265a()) : new C8131e(i57 + 1, i54, c8137h.m17265a());
                            }
                            arrayList.add(c8131e);
                        }
                        if (arrayList3.isEmpty()) {
                            c8135g = new C8135g();
                            i12 = 1;
                        } else {
                            i12 = 1;
                            c8135g = (C8135g) arrayList3.remove(arrayList3.size() - 1);
                        }
                        c8135g.f34400a = c8135g3.f34400a;
                        c8135g.f34402c = c8135g3.f34402c;
                        c8135g.f34401b = c8137h.f34405a;
                        c8135g.f34403d = c8137h.f34406b;
                        arrayList2.add(c8135g);
                        c8135g3.f34401b = c8135g3.f34401b;
                        c8135g3.f34403d = c8135g3.f34403d;
                        c8135g3.f34400a = c8137h.f34407c;
                        c8135g3.f34402c = c8137h.f34408d;
                        arrayList2.add(c8135g3);
                    } else {
                        i12 = 1;
                        arrayList3.add(c8135g3);
                    }
                    i33 = i12;
                    i35 = i11;
                    i31 = 0;
                }
                Collections.sort(arrayList, AbstractC8125b.f34378c);
                ((C0586c) this.f34383e).f2918c.execute(new RunnableC0089a(24, this, new C0612p(c8055d, arrayList, iArr, iArr2), false));
                return;
            default:
                C1219i c1219i = (C1219i) this.f34381c;
                InterfaceC11652c interfaceC11652c = (InterfaceC11652c) c1219i.f5124s;
                C8541b c8541b = (C8541b) this.f34382d;
                int i59 = this.f34380b;
                Runnable runnable = (Runnable) this.f34383e;
                try {
                    try {
                        InterfaceC10941c interfaceC10941c = (InterfaceC10941c) c1219i.f5121d;
                        interfaceC10941c.getClass();
                        ((C10945g) interfaceC11652c).m20322h(new C8055d(interfaceC10941c));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) c1219i.f5119b).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((C10945g) interfaceC11652c).m20322h(new C0222h(c1219i, c8541b, i59, 17));
                        } else {
                            c1219i.m2932p(c8541b, i59);
                        }
                        break;
                    } catch (C11650a unused) {
                        ((C10725d) c1219i.f5122e).m20065g(c8541b, i59 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public RunnableC8127c(C0586c c0586c, List list, List list2, int i11) {
        this.f34383e = c0586c;
        this.f34381c = list;
        this.f34382d = list2;
        this.f34380b = i11;
    }
}
