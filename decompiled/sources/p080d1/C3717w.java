package p080d1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p023b0.C0960d;
import p042c2.InterfaceC1467s1;
import p20.C8114d;
import p450t0.C9618a0;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.C9696z;
import p450t0.InterfaceC9689w1;
import p492v0.C10629d;
import p492v0.C10631f;
import p600z.C12954u;
import p600z.C12957x;
import p600z.C12958y;

/* JADX INFO: renamed from: d1.w */
/* JADX INFO: loaded from: classes.dex */
public final class C3717w {

    /* JADX INFO: renamed from: a */
    public final Function1 f19877a;

    /* JADX INFO: renamed from: b */
    public Object f19878b;

    /* JADX INFO: renamed from: c */
    public C12954u f19879c;

    /* JADX INFO: renamed from: j */
    public int f19886j;

    /* JADX INFO: renamed from: d */
    public int f19880d = -1;

    /* JADX INFO: renamed from: e */
    public final C8114d f19881e = new C8114d(15);

    /* JADX INFO: renamed from: f */
    public final C12957x f19882f = new C12957x();

    /* JADX INFO: renamed from: g */
    public final C12958y f19883g = new C12958y();

    /* JADX INFO: renamed from: h */
    public final C10629d f19884h = new C10629d(new C9618a0[16]);

    /* JADX INFO: renamed from: i */
    public final C3716v f19885i = new C3716v(0, this);

    /* JADX INFO: renamed from: k */
    public final C8114d f19887k = new C8114d(15);

    /* JADX INFO: renamed from: l */
    public final HashMap f19888l = new HashMap();

    public C3717w(Function1 function1) {
        this.f19877a = function1;
    }

    /* JADX INFO: renamed from: a */
    public final void m10998a(InterfaceC1467s1 interfaceC1467s1, C0960d c0960d, Function0 function0) {
        boolean z9;
        int i11;
        int i12;
        Object obj = this.f19878b;
        C12954u c12954u = this.f19879c;
        int i13 = this.f19880d;
        this.f19878b = interfaceC1467s1;
        this.f19879c = (C12954u) this.f19882f.m22490e(interfaceC1467s1);
        if (this.f19880d == -1) {
            this.f19880d = AbstractC3709o.m10970k().mo10943d();
        }
        C3716v c3716v = this.f19885i;
        C10629d c10629dM18783x = C9629d.m18783x();
        boolean z11 = true;
        try {
            c10629dM18783x.m19930b(c3716v);
            AbstractC3715u.m10993e(c0960d, function0);
            c10629dM18783x.m19942o(c10629dM18783x.f42457c - 1);
            Object obj2 = this.f19878b;
            AbstractC6405j.m14275c(obj2);
            int i14 = this.f19880d;
            C12954u c12954u2 = this.f19879c;
            if (c12954u2 != null) {
                long[] jArr = c12954u2.f47907a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j11 = jArr[i15];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8;
                            int i17 = 8 - ((~(i15 - length)) >>> 31);
                            z9 = z11;
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j11 & 255) < 128) {
                                    int i19 = (i15 << 3) + i18;
                                    i12 = i16;
                                    Object obj3 = c12954u2.f47908b[i19];
                                    i11 = i18;
                                    boolean z12 = c12954u2.f47909c[i19] != i14 ? z9 : false;
                                    if (z12) {
                                        m11001d(obj2, obj3);
                                    }
                                    if (z12) {
                                        c12954u2.m22478e(i19);
                                    }
                                } else {
                                    i11 = i18;
                                    i12 = i16;
                                }
                                j11 >>= i12;
                                i18 = i11 + 1;
                                i16 = i12;
                            }
                            if (i17 != i16) {
                                break;
                            }
                        } else {
                            z9 = z11;
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        z11 = z9;
                    }
                }
            }
            this.f19878b = obj;
            this.f19879c = c12954u;
            this.f19880d = i13;
        } catch (Throwable th2) {
            c10629dM18783x.m19942o(c10629dM18783x.f42457c - 1);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0288 A[DONT_INVERT, PHI: r13
      0x0288: PHI (r13v32 boolean) = (r13v31 boolean), (r13v33 boolean) binds: [B:107:0x0260, B:115:0x0286] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x028a A[LOOP:6: B:106:0x0256->B:117:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x04c1 A[DONT_INVERT, PHI: r13
      0x04c1: PHI (r13v11 boolean) = (r13v10 boolean), (r13v12 boolean) binds: [B:208:0x0499, B:216:0x04bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04c3 A[LOOP:20: B:207:0x048f->B:218:0x04c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:239:0x0524 A[DONT_INVERT, PHI: r13
      0x0524: PHI (r13v5 boolean) = (r13v4 boolean), (r13v6 boolean) binds: [B:230:0x04fc, B:238:0x0522] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x0526 A[LOOP:18: B:229:0x04f2->B:240:0x0526, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:295:0x0169 A[EDGE_INSN: B:295:0x0169->B:62:0x0169 BREAK  A[LOOP:4: B:46:0x0108->B:58:0x0144], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0291 A[EDGE_INSN: B:300:0x0291->B:119:0x0291 BREAK  A[LOOP:6: B:106:0x0256->B:117:0x028a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0237 A[EDGE_INSN: B:305:0x0237->B:99:0x0237 BREAK  A[LOOP:8: B:84:0x01ed->B:95:0x0221], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x052d A[EDGE_INSN: B:319:0x052d->B:242:0x052d BREAK  A[LOOP:18: B:229:0x04f2->B:240:0x0526], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x04d5 A[EDGE_INSN: B:330:0x04d5->B:222:0x04d5 BREAK  A[LOOP:20: B:207:0x048f->B:218:0x04c3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0142 A[DONT_INVERT, PHI: r33
      0x0142: PHI (r33v17 boolean) = (r33v16 boolean), (r33v18 boolean) binds: [B:47:0x0116, B:56:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0144 A[LOOP:4: B:46:0x0108->B:58:0x0144, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:94:0x021f A[DONT_INVERT, PHI: r13
      0x021f: PHI (r13v41 boolean) = (r13v40 boolean), (r13v42 boolean) binds: [B:85:0x01f7, B:93:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0221 A[LOOP:8: B:84:0x01ed->B:95:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x022d  */
    /* JADX INFO: renamed from: b */
    public final boolean m10999b(Set set) {
        char c11;
        long j11;
        boolean z9;
        Iterator it;
        String str;
        C8114d c8114d;
        Object objM22490e;
        Object[] objArr;
        Iterator it2;
        int i11;
        String str2;
        C8114d c8114d2;
        long j12;
        long[] jArr;
        C10629d c10629d;
        Object[] objArr2;
        int i12;
        C12954u c12954u;
        long[] jArr2;
        C9664o0 c9664o0;
        Object[] objArr3;
        long[] jArr3;
        C9664o0 c9664o1;
        Object[] objArr4;
        int i13;
        int i14;
        int i15;
        long j13;
        Object obj;
        Object objM22490e2;
        Object obj2;
        int i16;
        int i17;
        long j14;
        int i18;
        C9664o0 c9664o2 = C9664o0.f39924f;
        boolean z11 = set instanceof C10631f;
        String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        C10629d c10629d2 = this.f19884h;
        C8114d c8114d3 = this.f19887k;
        HashMap map = this.f19888l;
        C8114d c8114d4 = this.f19881e;
        C12958y c12958y = this.f19883g;
        if (z11) {
            C12958y c12958y2 = ((C10631f) set).f42468a;
            Object[] objArr5 = c12958y2.f47928b;
            long[] jArr4 = c12958y2.f47927a;
            c11 = 7;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i19 = 0;
                z9 = false;
                j11 = -9187201950435737472L;
                while (true) {
                    int i21 = 8;
                    long j15 = jArr4[i19];
                    int i22 = i19;
                    if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i23 = 8 - ((~(i22 - length)) >>> 31);
                        int i24 = 0;
                        while (i24 < i23) {
                            if ((j15 & 255) < 128) {
                                jArr3 = jArr4;
                                Object obj3 = objArr5[(i22 << 3) + i24];
                                c9664o1 = c9664o2;
                                if (obj3 instanceof AbstractC3690a0) {
                                    objArr4 = objArr5;
                                    if (!((AbstractC3690a0) obj3).m10916b(2)) {
                                    }
                                    i24 = i15 + 1;
                                    i21 = 8;
                                    c9664o2 = c9664o1;
                                    objArr5 = objArr4;
                                    length = i13;
                                    i23 = i14;
                                    j15 = j13 >> 8;
                                    jArr4 = jArr3;
                                } else {
                                    objArr4 = objArr5;
                                }
                                if (!((C12957x) c8114d3.f34309b).m22487b(obj3) || (objM22490e2 = ((C12957x) c8114d3.f34309b).m22490e(obj3)) == null) {
                                    obj = obj3;
                                    i13 = length;
                                    i14 = i23;
                                    i15 = i24;
                                    j13 = j15;
                                } else if (objM22490e2 instanceof C12958y) {
                                    C12958y c12958y3 = (C12958y) objM22490e2;
                                    Object[] objArr6 = c12958y3.f47928b;
                                    long[] jArr5 = c12958y3.f47927a;
                                    int length2 = jArr5.length - 2;
                                    if (length2 >= 0) {
                                        i15 = i24;
                                        boolean z12 = z9;
                                        int i25 = 0;
                                        while (true) {
                                            long j16 = jArr5[i25];
                                            j13 = j15;
                                            if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i26 = 8 - ((~(i25 - length2)) >>> 31);
                                                int i27 = 0;
                                                while (i27 < i26) {
                                                    if ((j16 & 255) < 128) {
                                                        j14 = j16;
                                                        C9618a0 c9618a0 = (C9618a0) objArr6[(i25 << 3) + i27];
                                                        AbstractC6405j.m14276d(c9618a0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                        Object obj4 = map.get(c9618a0);
                                                        i18 = i27;
                                                        InterfaceC9689w1 interfaceC9689w1 = c9618a0.f39743c;
                                                        if (interfaceC9689w1 == null) {
                                                            interfaceC9689w1 = c9664o1;
                                                        }
                                                        if (interfaceC9689w1.mo18883a(c9618a0.m18738g().f40023f, obj4)) {
                                                            obj2 = obj3;
                                                            i16 = length;
                                                            i17 = i23;
                                                            c10629d2.m19930b(c9618a0);
                                                        } else {
                                                            Object objM22490e3 = ((C12957x) c8114d4.f34309b).m22490e(c9618a0);
                                                            if (objM22490e3 == null) {
                                                                obj2 = obj3;
                                                                i16 = length;
                                                                i17 = i23;
                                                            } else if (objM22490e3 instanceof C12958y) {
                                                                C12958y c12958y4 = (C12958y) objM22490e3;
                                                                Object[] objArr7 = c12958y4.f47928b;
                                                                long[] jArr6 = c12958y4.f47927a;
                                                                int length3 = jArr6.length - 2;
                                                                if (length3 >= 0) {
                                                                    i16 = length;
                                                                    i17 = i23;
                                                                    int i28 = 0;
                                                                    while (true) {
                                                                        long j17 = jArr6[i28];
                                                                        long[] jArr7 = jArr6;
                                                                        obj2 = obj3;
                                                                        if ((((~j17) << 7) & j17 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i28 != length3) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i28++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i21 = 8;
                                                                        } else {
                                                                            int i29 = 8 - ((~(i28 - length3)) >>> 31);
                                                                            for (int i31 = 0; i31 < i29; i31++) {
                                                                                if ((j17 & 255) < 128) {
                                                                                    c12958y.m22495a(objArr7[(i28 << 3) + i31]);
                                                                                    z12 = true;
                                                                                }
                                                                                j17 >>= i21;
                                                                            }
                                                                            if (i29 != i21) {
                                                                                break;
                                                                            }
                                                                            if (i28 != length3) {
                                                                                break;
                                                                            }
                                                                            i28++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i21 = 8;
                                                                        }
                                                                    }
                                                                } else {
                                                                    obj2 = obj3;
                                                                    i16 = length;
                                                                    i17 = i23;
                                                                }
                                                            } else {
                                                                obj2 = obj3;
                                                                i16 = length;
                                                                i17 = i23;
                                                                c12958y.m22495a(objM22490e3);
                                                                z12 = true;
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = obj3;
                                                        i16 = length;
                                                        i17 = i23;
                                                        j14 = j16;
                                                        i18 = i27;
                                                    }
                                                    j16 = j14 >> 8;
                                                    i27 = i18 + 1;
                                                    i21 = 8;
                                                    length = i16;
                                                    i23 = i17;
                                                    obj3 = obj2;
                                                }
                                                obj = obj3;
                                                i13 = length;
                                                i14 = i23;
                                                if (i26 != i21) {
                                                    break;
                                                }
                                            } else {
                                                obj = obj3;
                                                i13 = length;
                                                i14 = i23;
                                            }
                                            if (i25 == length2) {
                                                break;
                                            }
                                            i25++;
                                            i21 = 8;
                                            j15 = j13;
                                            length = i13;
                                            i23 = i14;
                                            obj3 = obj;
                                        }
                                        z9 = z12;
                                    } else {
                                        obj = obj3;
                                        i13 = length;
                                        i14 = i23;
                                        i15 = i24;
                                        j13 = j15;
                                    }
                                } else {
                                    obj = obj3;
                                    i13 = length;
                                    i14 = i23;
                                    i15 = i24;
                                    j13 = j15;
                                    C9618a0 c9618a1 = (C9618a0) objM22490e2;
                                    Object obj5 = map.get(c9618a1);
                                    InterfaceC9689w1 interfaceC9689w2 = c9618a1.f39743c;
                                    if (interfaceC9689w2 == null) {
                                        interfaceC9689w2 = c9664o1;
                                    }
                                    if (interfaceC9689w2.mo18883a(c9618a1.m18738g().f40023f, obj5)) {
                                        c10629d2.m19930b(c9618a1);
                                    } else {
                                        Object objM22490e4 = ((C12957x) c8114d4.f34309b).m22490e(c9618a1);
                                        if (objM22490e4 != null) {
                                            if (objM22490e4 instanceof C12958y) {
                                                C12958y c12958y5 = (C12958y) objM22490e4;
                                                Object[] objArr8 = c12958y5.f47928b;
                                                long[] jArr8 = c12958y5.f47927a;
                                                int length4 = jArr8.length - 2;
                                                if (length4 >= 0) {
                                                    int i32 = 0;
                                                    while (true) {
                                                        long j18 = jArr8[i32];
                                                        if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                            if (i32 != length4) {
                                                                break;
                                                                break;
                                                            }
                                                            i32++;
                                                        } else {
                                                            int i33 = 8 - ((~(i32 - length4)) >>> 31);
                                                            for (int i34 = 0; i34 < i33; i34++) {
                                                                if ((j18 & 255) < 128) {
                                                                    c12958y.m22495a(objArr8[(i32 << 3) + i34]);
                                                                    z9 = true;
                                                                }
                                                                j18 >>= 8;
                                                            }
                                                            if (i33 != 8) {
                                                                break;
                                                            }
                                                            if (i32 != length4) {
                                                                break;
                                                            }
                                                            i32++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                c12958y.m22495a(objM22490e4);
                                                z9 = true;
                                            }
                                        }
                                    }
                                }
                                Object objM22490e5 = ((C12957x) c8114d4.f34309b).m22490e(obj);
                                if (objM22490e5 != null) {
                                    if (objM22490e5 instanceof C12958y) {
                                        C12958y c12958y6 = (C12958y) objM22490e5;
                                        Object[] objArr9 = c12958y6.f47928b;
                                        long[] jArr9 = c12958y6.f47927a;
                                        int length5 = jArr9.length - 2;
                                        if (length5 >= 0) {
                                            int i35 = 0;
                                            while (true) {
                                                long j19 = jArr9[i35];
                                                if ((((~j19) << 7) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i35 != length5) {
                                                        break;
                                                        break;
                                                    }
                                                    i35++;
                                                } else {
                                                    int i36 = 8 - ((~(i35 - length5)) >>> 31);
                                                    for (int i37 = 0; i37 < i36; i37++) {
                                                        if ((j19 & 255) < 128) {
                                                            c12958y.m22495a(objArr9[(i35 << 3) + i37]);
                                                            z9 = true;
                                                        }
                                                        j19 >>= 8;
                                                    }
                                                    if (i36 != 8) {
                                                        break;
                                                    }
                                                    if (i35 != length5) {
                                                        break;
                                                    }
                                                    i35++;
                                                }
                                            }
                                        }
                                    } else {
                                        c12958y.m22495a(objM22490e5);
                                        z9 = true;
                                    }
                                }
                                i24 = i15 + 1;
                                i21 = 8;
                                c9664o2 = c9664o1;
                                objArr5 = objArr4;
                                length = i13;
                                i23 = i14;
                                j15 = j13 >> 8;
                                jArr4 = jArr3;
                            } else {
                                jArr3 = jArr4;
                                c9664o1 = c9664o2;
                                objArr4 = objArr5;
                            }
                            i13 = length;
                            i14 = i23;
                            i15 = i24;
                            j13 = j15;
                            i24 = i15 + 1;
                            i21 = 8;
                            c9664o2 = c9664o1;
                            objArr5 = objArr4;
                            length = i13;
                            i23 = i14;
                            j15 = j13 >> 8;
                            jArr4 = jArr3;
                        }
                        jArr2 = jArr4;
                        c9664o0 = c9664o2;
                        objArr3 = objArr5;
                        int i38 = length;
                        if (i23 != i21) {
                            break;
                        }
                        length = i38;
                    } else {
                        jArr2 = jArr4;
                        c9664o0 = c9664o2;
                        objArr3 = objArr5;
                    }
                    if (i22 == length) {
                        break;
                    }
                    i19 = i22 + 1;
                    c9664o2 = c9664o0;
                    jArr4 = jArr2;
                    objArr5 = objArr3;
                }
            } else {
                j11 = -9187201950435737472L;
                z9 = false;
            }
        } else {
            c11 = 7;
            j11 = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z9 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof AbstractC3690a0) || ((AbstractC3690a0) next).m10916b(2)) {
                    if (!((C12957x) c8114d3.f34309b).m22487b(next) || (objM22490e = ((C12957x) c8114d3.f34309b).m22490e(next)) == null) {
                        it = it3;
                        str = str3;
                        c8114d = c8114d3;
                    } else if (objM22490e instanceof C12958y) {
                        C12958y c12958y7 = (C12958y) objM22490e;
                        Object[] objArr10 = c12958y7.f47928b;
                        long[] jArr10 = c12958y7.f47927a;
                        int length6 = jArr10.length - 2;
                        if (length6 >= 0) {
                            int i39 = 0;
                            while (true) {
                                long j21 = jArr10[i39];
                                long[] jArr11 = jArr10;
                                Object[] objArr11 = objArr10;
                                if ((((~j21) << 7) & j21 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i41 = 8 - ((~(i39 - length6)) >>> 31);
                                    int i42 = 0;
                                    while (i42 < i41) {
                                        if ((j21 & 255) < 128) {
                                            it2 = it3;
                                            C9618a0 c9618a2 = (C9618a0) objArr11[(i39 << 3) + i42];
                                            AbstractC6405j.m14276d(c9618a2, str3);
                                            i11 = i42;
                                            Object obj6 = map.get(c9618a2);
                                            str2 = str3;
                                            InterfaceC9689w1 interfaceC9689w3 = c9618a2.f39743c;
                                            if (interfaceC9689w3 == null) {
                                                interfaceC9689w3 = c9664o2;
                                            }
                                            c8114d2 = c8114d3;
                                            if (interfaceC9689w3.mo18883a(c9618a2.m18738g().f40023f, obj6)) {
                                                j12 = j21;
                                                c10629d2.m19930b(c9618a2);
                                            } else {
                                                Object objM22490e6 = ((C12957x) c8114d4.f34309b).m22490e(c9618a2);
                                                if (objM22490e6 != null) {
                                                    if (objM22490e6 instanceof C12958y) {
                                                        C12958y c12958y8 = (C12958y) objM22490e6;
                                                        Object[] objArr12 = c12958y8.f47928b;
                                                        long[] jArr12 = c12958y8.f47927a;
                                                        int length7 = jArr12.length - 2;
                                                        if (length7 >= 0) {
                                                            boolean z13 = z9;
                                                            int i43 = 0;
                                                            while (true) {
                                                                long j22 = jArr12[i43];
                                                                j12 = j21;
                                                                if ((((~j22) << 7) & j22 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i44 = 8 - ((~(i43 - length7)) >>> 31);
                                                                    int i45 = 0;
                                                                    while (i45 < i44) {
                                                                        if ((j22 & 255) < 128) {
                                                                            c12958y.m22495a(objArr12[(i43 << 3) + i45]);
                                                                            z13 = true;
                                                                        }
                                                                        j22 >>= 8;
                                                                        i45++;
                                                                        jArr12 = jArr12;
                                                                    }
                                                                    jArr = jArr12;
                                                                    if (i44 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr = jArr12;
                                                                }
                                                                if (i43 == length7) {
                                                                    break;
                                                                }
                                                                i43++;
                                                                j21 = j12;
                                                                jArr12 = jArr;
                                                            }
                                                            z9 = z13;
                                                        }
                                                    } else {
                                                        j12 = j21;
                                                        c12958y.m22495a(objM22490e6);
                                                        z9 = true;
                                                    }
                                                }
                                            }
                                            j21 = j12 >> 8;
                                            str3 = str2;
                                            c8114d3 = c8114d2;
                                            objArr11 = objArr11;
                                            i42 = i11 + 1;
                                            it3 = it2;
                                        } else {
                                            it2 = it3;
                                            i11 = i42;
                                            str2 = str3;
                                            c8114d2 = c8114d3;
                                        }
                                        j12 = j21;
                                        j21 = j12 >> 8;
                                        str3 = str2;
                                        c8114d3 = c8114d2;
                                        objArr11 = objArr11;
                                        i42 = i11 + 1;
                                        it3 = it2;
                                    }
                                    it = it3;
                                    str = str3;
                                    c8114d = c8114d3;
                                    objArr = objArr11;
                                    if (i41 != 8) {
                                        break;
                                    }
                                } else {
                                    it = it3;
                                    str = str3;
                                    c8114d = c8114d3;
                                    objArr = objArr11;
                                }
                                if (i39 == length6) {
                                    break;
                                }
                                i39++;
                                it3 = it;
                                jArr10 = jArr11;
                                str3 = str;
                                c8114d3 = c8114d;
                                objArr10 = objArr;
                            }
                        } else {
                            it = it3;
                            str = str3;
                            c8114d = c8114d3;
                        }
                    } else {
                        it = it3;
                        str = str3;
                        c8114d = c8114d3;
                        C9618a0 c9618a3 = (C9618a0) objM22490e;
                        Object obj7 = map.get(c9618a3);
                        InterfaceC9689w1 interfaceC9689w4 = c9618a3.f39743c;
                        if (interfaceC9689w4 == null) {
                            interfaceC9689w4 = c9664o2;
                        }
                        if (interfaceC9689w4.mo18883a(c9618a3.m18738g().f40023f, obj7)) {
                            c10629d2.m19930b(c9618a3);
                        } else {
                            Object objM22490e7 = ((C12957x) c8114d4.f34309b).m22490e(c9618a3);
                            if (objM22490e7 != null) {
                                if (objM22490e7 instanceof C12958y) {
                                    C12958y c12958y9 = (C12958y) objM22490e7;
                                    Object[] objArr13 = c12958y9.f47928b;
                                    long[] jArr13 = c12958y9.f47927a;
                                    int length8 = jArr13.length - 2;
                                    if (length8 >= 0) {
                                        int i46 = 0;
                                        while (true) {
                                            long j23 = jArr13[i46];
                                            if ((((~j23) << 7) & j23 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i46 != length8) {
                                                    break;
                                                    break;
                                                }
                                                i46++;
                                            } else {
                                                int i47 = 8 - ((~(i46 - length8)) >>> 31);
                                                for (int i48 = 0; i48 < i47; i48++) {
                                                    if ((j23 & 255) < 128) {
                                                        c12958y.m22495a(objArr13[(i46 << 3) + i48]);
                                                        z9 = true;
                                                    }
                                                    j23 >>= 8;
                                                }
                                                if (i47 != 8) {
                                                    break;
                                                }
                                                if (i46 != length8) {
                                                    break;
                                                }
                                                i46++;
                                            }
                                        }
                                    }
                                } else {
                                    c12958y.m22495a(objM22490e7);
                                    z9 = true;
                                }
                            }
                        }
                    }
                    Object objM22490e8 = ((C12957x) c8114d4.f34309b).m22490e(next);
                    if (objM22490e8 != null) {
                        if (objM22490e8 instanceof C12958y) {
                            C12958y c12958y10 = (C12958y) objM22490e8;
                            Object[] objArr14 = c12958y10.f47928b;
                            long[] jArr14 = c12958y10.f47927a;
                            int length9 = jArr14.length - 2;
                            if (length9 >= 0) {
                                int i49 = 0;
                                while (true) {
                                    long j24 = jArr14[i49];
                                    if ((((~j24) << 7) & j24 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i49 != length9) {
                                            break;
                                            break;
                                        }
                                        i49++;
                                    } else {
                                        int i51 = 8 - ((~(i49 - length9)) >>> 31);
                                        for (int i52 = 0; i52 < i51; i52++) {
                                            if ((j24 & 255) < 128) {
                                                c12958y.m22495a(objArr14[(i49 << 3) + i52]);
                                                z9 = true;
                                            }
                                            j24 >>= 8;
                                        }
                                        if (i51 != 8) {
                                            break;
                                        }
                                        if (i49 != length9) {
                                            break;
                                        }
                                        i49++;
                                    }
                                }
                            }
                        } else {
                            c12958y.m22495a(objM22490e8);
                            z9 = true;
                        }
                    }
                } else {
                    it = it3;
                    str = str3;
                    c8114d = c8114d3;
                }
                it3 = it;
                str3 = str;
                c8114d3 = c8114d;
            }
        }
        if (c10629d2.m19940m()) {
            int i53 = c10629d2.f42457c;
            if (i53 > 0) {
                Object[] objArr15 = c10629d2.f42455a;
                int i54 = 0;
                while (true) {
                    C9618a0 c9618a4 = (C9618a0) objArr15[i54];
                    int iMo10943d = AbstractC3709o.m10970k().mo10943d();
                    Object objM22490e9 = ((C12957x) c8114d4.f34309b).m22490e(c9618a4);
                    if (objM22490e9 != null) {
                        boolean z14 = objM22490e9 instanceof C12958y;
                        C12957x c12957x = this.f19882f;
                        if (z14) {
                            C12958y c12958y11 = (C12958y) objM22490e9;
                            Object[] objArr16 = c12958y11.f47928b;
                            long[] jArr15 = c12958y11.f47927a;
                            int length10 = jArr15.length - 2;
                            if (length10 >= 0) {
                                int i55 = 0;
                                while (true) {
                                    long j25 = jArr15[i55];
                                    objArr2 = objArr15;
                                    i12 = i54;
                                    if ((((~j25) << c11) & j25 & j11) != j11) {
                                        int i56 = 8 - ((~(i55 - length10)) >>> 31);
                                        int i57 = 0;
                                        while (i57 < i56) {
                                            if ((j25 & 255) < 128) {
                                                Object obj8 = objArr16[(i55 << 3) + i57];
                                                C12954u c12954u2 = (C12954u) c12957x.m22490e(obj8);
                                                if (c12954u2 == null) {
                                                    c12954u = new C12954u();
                                                    c12957x.m22494i(obj8, c12954u);
                                                } else {
                                                    c12954u = c12954u2;
                                                }
                                                m11000c(c9618a4, iMo10943d, obj8, c12954u);
                                            }
                                            j25 >>= 8;
                                            i57++;
                                            c10629d2 = c10629d2;
                                        }
                                        c10629d = c10629d2;
                                        if (i56 != 8) {
                                            break;
                                        }
                                    } else {
                                        c10629d = c10629d2;
                                    }
                                    if (i55 == length10) {
                                        break;
                                    }
                                    i55++;
                                    i54 = i12;
                                    objArr15 = objArr2;
                                    c10629d2 = c10629d;
                                }
                            } else {
                                objArr2 = objArr15;
                                i12 = i54;
                                c10629d = c10629d2;
                            }
                        } else {
                            objArr2 = objArr15;
                            i12 = i54;
                            c10629d = c10629d2;
                            C12954u c12954u3 = (C12954u) c12957x.m22490e(objM22490e9);
                            if (c12954u3 == null) {
                                c12954u3 = new C12954u();
                                c12957x.m22494i(objM22490e9, c12954u3);
                            }
                            m11000c(c9618a4, iMo10943d, objM22490e9, c12954u3);
                        }
                    } else {
                        objArr2 = objArr15;
                        i12 = i54;
                        c10629d = c10629d2;
                    }
                    int i58 = i12 + 1;
                    if (i58 >= i53) {
                        break;
                    }
                    i54 = i58;
                    objArr15 = objArr2;
                    c10629d2 = c10629d;
                }
            } else {
                c10629d = c10629d2;
            }
            c10629d.m19935h();
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final void m11000c(Object obj, int i11, Object obj2, C12954u c12954u) {
        int i12;
        if (this.f19886j > 0) {
            return;
        }
        int iM22475b = c12954u.m22475b(obj);
        if (iM22475b < 0) {
            iM22475b = ~iM22475b;
            i12 = -1;
        } else {
            i12 = c12954u.f47909c[iM22475b];
        }
        c12954u.f47908b[iM22475b] = obj;
        c12954u.f47909c[iM22475b] = i11;
        if ((obj instanceof C9618a0) && i12 != i11) {
            C9696z c9696zM18738g = ((C9618a0) obj).m18738g();
            this.f19888l.put(obj, c9696zM18738g.f40023f);
            C12954u c12954u2 = c9696zM18738g.f40022e;
            C8114d c8114d = this.f19887k;
            c8114d.m17203t(obj);
            Object[] objArr = c12954u2.f47908b;
            long[] jArr = c12954u2.f47907a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j11 = jArr[i13];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i13 != length) {
                            break;
                            break;
                        }
                        i13++;
                    } else {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        for (int i15 = 0; i15 < i14; i15++) {
                            if ((j11 & 255) < 128) {
                                InterfaceC3720z interfaceC3720z = (InterfaceC3720z) objArr[(i13 << 3) + i15];
                                if (interfaceC3720z instanceof AbstractC3690a0) {
                                    ((AbstractC3690a0) interfaceC3720z).m10917c(2);
                                }
                                c8114d.m17198o(interfaceC3720z, obj);
                            }
                            j11 >>= 8;
                        }
                        if (i14 != 8) {
                            break;
                        } else if (i13 != length) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
        }
        if (i12 == -1) {
            if (obj instanceof AbstractC3690a0) {
                ((AbstractC3690a0) obj).m10917c(2);
            }
            this.f19881e.m17198o(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11001d(Object obj, Object obj2) {
        C8114d c8114d = this.f19881e;
        c8114d.m17202s(obj2, obj);
        if (!(obj2 instanceof C9618a0) || ((C12957x) c8114d.f34309b).m22487b(obj2)) {
            return;
        }
        this.f19887k.m17203t(obj2);
        this.f19888l.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[LOOP:2: B:16:0x0066->B:28:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0 A[EDGE_INSN: B:48:0x00b0->B:30:0x00b0 BREAK  A[LOOP:2: B:16:0x0066->B:28:0x00a1], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m11002e() {
        long[] jArr;
        long[] jArr2;
        long j11;
        char c11;
        long j12;
        int i11;
        boolean z9;
        C12957x c12957x = this.f19882f;
        long[] jArr3 = c12957x.f47921a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j13 = jArr3[i12];
            char c12 = 7;
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((j13 & 255) < 128) {
                        int i16 = (i12 << 3) + i15;
                        c11 = c12;
                        Object obj = c12957x.f47922b[i16];
                        j12 = j14;
                        C12954u c12954u = (C12954u) c12957x.f47923c[i16];
                        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        boolean zMo3096l = ((InterfaceC1467s1) obj).mo3096l();
                        if (zMo3096l) {
                            jArr2 = jArr3;
                            j11 = j13;
                            z9 = zMo3096l;
                        } else {
                            Object[] objArr = c12954u.f47908b;
                            int[] iArr = c12954u.f47909c;
                            long[] jArr4 = c12954u.f47907a;
                            int i17 = i13;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j11 = j13;
                                int i18 = 0;
                                while (true) {
                                    long j15 = jArr4[i18];
                                    long[] jArr5 = jArr4;
                                    z9 = zMo3096l;
                                    if ((((~j15) << c11) & j15 & j12) == j12) {
                                        if (i18 != length2) {
                                            break;
                                            break;
                                        }
                                        i18++;
                                        zMo3096l = z9;
                                        jArr4 = jArr5;
                                        i17 = 8;
                                    } else {
                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                        for (int i21 = 0; i21 < i19; i21++) {
                                            if ((j15 & 255) < 128) {
                                                int i22 = (i18 << 3) + i21;
                                                Object obj2 = objArr[i22];
                                                int i23 = iArr[i22];
                                                m11001d(obj, obj2);
                                            }
                                            j15 >>= i17;
                                        }
                                        if (i19 != i17) {
                                            break;
                                        }
                                        if (i18 != length2) {
                                            break;
                                        }
                                        i18++;
                                        zMo3096l = z9;
                                        jArr4 = jArr5;
                                        i17 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j11 = j13;
                                z9 = zMo3096l;
                            }
                        }
                        if (!z9) {
                            c12957x.m22493h(i16);
                        }
                        i11 = 8;
                    } else {
                        jArr2 = jArr3;
                        j11 = j13;
                        c11 = c12;
                        j12 = j14;
                        i11 = i13;
                    }
                    i15++;
                    i13 = i11;
                    j13 = j11 >> i11;
                    c12 = c11;
                    j14 = j12;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i14 != i13) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            jArr3 = jArr;
        }
    }
}
