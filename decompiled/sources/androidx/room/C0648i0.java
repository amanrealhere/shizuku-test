package androidx.room;

import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.p017ui.focus.C0298a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fo.C4819u0;
import fo.C4827x0;
import fo.C4829y0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6403h;
import p004a3.C0080h;
import p039c.C1264z;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p136f2.AbstractC4529d;
import p136f2.AbstractC4530e;
import p255k1.AbstractC6258e;
import p255k1.C6259f;
import p255k1.C6274u;
import p255k1.EnumC6272s;
import p255k1.InterfaceC6256c;
import p255k1.InterfaceC6267n;
import p492v0.C10629d;
import p578y9.AbstractC12687ve;
import p600z.C12958y;

/* JADX INFO: renamed from: androidx.room.i0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0648i0 extends AbstractC6403h implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3187a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0648i0(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, i12, cls, obj, str, str2);
        this.f3187a = i13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        long j11;
        long j12;
        char c11;
        C12958y c12958y;
        C12958y c12958y2;
        Object[] objArr;
        long[] jArr;
        C12958y c12958y3;
        long j13;
        long[] jArr2;
        Object[] objArr2;
        EnumC6272s enumC6272sM14123w0;
        boolean z9;
        Object[] objArr3;
        long[] jArr3;
        long j14;
        Object[] objArr4;
        long[] jArr4;
        Object[] objArr5;
        long[] jArr5;
        int i11;
        char c12;
        long j15;
        C12958y c12958y4;
        C10629d c10629d;
        Object[] objArr6;
        long[] jArr6;
        int i12;
        switch (this.f3187a) {
            case 0:
                RoomDatabase.access$onClosed((RoomDatabase) this.receiver);
                return Unit.f28134a;
            case 1:
                return Boolean.valueOf(((C4819u0) this.receiver).m12272A());
            case 2:
                return Integer.valueOf(((C4819u0) this.receiver).m12277w());
            case 3:
                return Boolean.valueOf(((C4819u0) this.receiver).m12280z());
            case 4:
                return Integer.valueOf(((C4819u0) this.receiver).m12275t());
            case 5:
                return Boolean.valueOf(((C4819u0) this.receiver).m12279y());
            case 6:
                return Integer.valueOf(((C4819u0) this.receiver).m12274s());
            case 7:
                return Boolean.valueOf(((C4819u0) this.receiver).m12273B());
            case 8:
                return Integer.valueOf(((C4819u0) this.receiver).m12278x());
            case 9:
                return Boolean.valueOf(((C4827x0) this.receiver).m12287w());
            case 10:
                return Integer.valueOf(((C4827x0) this.receiver).m12284s());
            case 11:
                return Boolean.valueOf(((C4827x0) this.receiver).m12288x());
            case 12:
                return Integer.valueOf(((C4827x0) this.receiver).m12285t());
            case 13:
                return Boolean.valueOf(((C4829y0) this.receiver).m12291B());
            case 14:
                return Integer.valueOf(((C4829y0) this.receiver).m12297w());
            case 15:
                return Boolean.valueOf(((C4829y0) this.receiver).m12300z());
            case 16:
                return Integer.valueOf(((C4829y0) this.receiver).m12294s());
            case 17:
                return Boolean.valueOf(((C4829y0) this.receiver).m12293D());
            case 18:
                return Integer.valueOf(((C4829y0) this.receiver).m12299y());
            case 19:
                ((C1264z) this.receiver).m2992e();
                return Unit.f28134a;
            case 20:
                ((C1264z) this.receiver).m2992e();
                return Unit.f28134a;
            case 21:
                View view = (View) this.receiver;
                AbstractC4530e.m11956a(view, 1);
                ContentCaptureSession contentCaptureSessionM11955a = AbstractC4529d.m11955a(view);
                if (contentCaptureSessionM11955a == null) {
                    return null;
                }
                return new C0080h(24, contentCaptureSessionM11955a, view);
            case 22:
                C3790r c3790r = (C3790r) this.receiver;
                if (c3790r.isFocused() || c3790r.hasFocus()) {
                    c3790r.clearFocus();
                }
                return Unit.f28134a;
            case 23:
                return ((C3790r) this.receiver).m11140r();
            case 24:
                C6259f c6259f = (C6259f) this.receiver;
                C12958y c12958y5 = c6259f.f27708d;
                C12958y c12958y6 = c6259f.f27710f;
                C12958y c12958y7 = c6259f.f27707c;
                C12958y c12958y8 = c6259f.f27709e;
                Object[] objArr7 = c12958y8.f47928b;
                long[] jArr7 = c12958y8.f47927a;
                int length = jArr7.length - 2;
                long j16 = -9187201950435737472L;
                if (length >= 0) {
                    int i13 = 0;
                    char c13 = 7;
                    j12 = 255;
                    while (true) {
                        long j17 = jArr7[i13];
                        if ((((~j17) << c13) & j17 & j16) != j16) {
                            int i14 = 8 - ((~(i13 - length)) >>> 31);
                            int i15 = 0;
                            while (i15 < i14) {
                                if ((j17 & 255) < 128) {
                                    c12 = c13;
                                    AbstractC4518k abstractC4518k = (AbstractC4518k) ((InterfaceC6267n) objArr7[(i13 << 3) + i15]);
                                    j15 = j16;
                                    AbstractC4518k abstractC4518kM3121f = abstractC4518k.f22174a;
                                    c12958y4 = c12958y8;
                                    if (abstractC4518kM3121f.f22173Y) {
                                        C10629d c10629d2 = null;
                                        while (abstractC4518kM3121f != null) {
                                            C10629d c10629d3 = c10629d2;
                                            if (abstractC4518kM3121f instanceof C6274u) {
                                                c12958y7.m22495a((C6274u) abstractC4518kM3121f);
                                            } else {
                                                if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                                    AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1;
                                                    objArr6 = objArr7;
                                                    int i16 = 0;
                                                    while (abstractC4518k2 != null) {
                                                        long[] jArr8 = jArr7;
                                                        if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                                            i15 = i15;
                                                        } else {
                                                            i16++;
                                                            if (i16 == 1) {
                                                                abstractC4518kM3121f = abstractC4518k2;
                                                                i15 = i15;
                                                            } else {
                                                                C10629d c10629d4 = c10629d3 == null ? new C10629d(new AbstractC4518k[16]) : c10629d3;
                                                                if (abstractC4518kM3121f != null) {
                                                                    c10629d4.m19930b(abstractC4518kM3121f);
                                                                    abstractC4518kM3121f = null;
                                                                }
                                                                c10629d4.m19930b(abstractC4518k2);
                                                                c10629d3 = c10629d4;
                                                                i16 = i16;
                                                            }
                                                        }
                                                        abstractC4518k2 = abstractC4518k2.f22179f;
                                                        jArr7 = jArr8;
                                                        i15 = i15;
                                                    }
                                                    jArr6 = jArr7;
                                                    i12 = i15;
                                                    if (i16 == 1) {
                                                        c10629d2 = c10629d3;
                                                    }
                                                    objArr7 = objArr6;
                                                    jArr7 = jArr6;
                                                    i15 = i12;
                                                }
                                                c10629d2 = c10629d3;
                                                abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                                                objArr7 = objArr6;
                                                jArr7 = jArr6;
                                                i15 = i12;
                                            }
                                            objArr6 = objArr7;
                                            jArr6 = jArr7;
                                            i12 = i15;
                                            c10629d2 = c10629d3;
                                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                                            objArr7 = objArr6;
                                            jArr7 = jArr6;
                                            i15 = i12;
                                        }
                                        objArr5 = objArr7;
                                        jArr5 = jArr7;
                                        i11 = i15;
                                        AbstractC4518k abstractC4518k3 = abstractC4518k.f22174a;
                                        if (!abstractC4518k3.f22173Y) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C10629d c10629d5 = new C10629d(new AbstractC4518k[16]);
                                        AbstractC4518k abstractC4518k4 = abstractC4518k3.f22179f;
                                        if (abstractC4518k4 == null) {
                                            AbstractC1426f.m3117b(c10629d5, abstractC4518k3);
                                        } else {
                                            c10629d5.m19930b(abstractC4518k4);
                                        }
                                        while (c10629d5.m19940m()) {
                                            AbstractC4518k abstractC4518kM3121f2 = (AbstractC4518k) c10629d5.m19942o(c10629d5.f42457c - 1);
                                            if ((abstractC4518kM3121f2.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                                AbstractC1426f.m3117b(c10629d5, abstractC4518kM3121f2);
                                            } else {
                                                while (abstractC4518kM3121f2 != null) {
                                                    if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                        C10629d c10629d6 = null;
                                                        while (abstractC4518kM3121f2 != null) {
                                                            if (abstractC4518kM3121f2 instanceof C6274u) {
                                                                c12958y7.m22495a((C6274u) abstractC4518kM3121f2);
                                                            } else {
                                                                if ((abstractC4518kM3121f2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                                                    AbstractC4518k abstractC4518k5 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1;
                                                                    int i17 = 0;
                                                                    while (abstractC4518k5 != null) {
                                                                        if ((abstractC4518k5.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                                            i17++;
                                                                            if (i17 == 1) {
                                                                                c10629d5 = c10629d5;
                                                                                abstractC4518kM3121f2 = abstractC4518k5;
                                                                            } else {
                                                                                if (c10629d6 == null) {
                                                                                    c10629d6 = new C10629d(new AbstractC4518k[16]);
                                                                                }
                                                                                if (abstractC4518kM3121f2 != null) {
                                                                                    c10629d6.m19930b(abstractC4518kM3121f2);
                                                                                    abstractC4518kM3121f2 = null;
                                                                                }
                                                                                c10629d6.m19930b(abstractC4518k5);
                                                                            }
                                                                        } else {
                                                                            c10629d5 = c10629d5;
                                                                        }
                                                                        abstractC4518k5 = abstractC4518k5.f22179f;
                                                                        c10629d5 = c10629d5;
                                                                    }
                                                                    c10629d = c10629d5;
                                                                    if (i17 == 1) {
                                                                    }
                                                                    c10629d5 = c10629d;
                                                                }
                                                                abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d6);
                                                                c10629d5 = c10629d;
                                                            }
                                                            c10629d = c10629d5;
                                                            abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d6);
                                                            c10629d5 = c10629d;
                                                        }
                                                    }
                                                    abstractC4518kM3121f2 = abstractC4518kM3121f2.f22179f;
                                                }
                                            }
                                        }
                                    } else {
                                        objArr5 = objArr7;
                                        jArr5 = jArr7;
                                        i11 = i15;
                                    }
                                } else {
                                    objArr5 = objArr7;
                                    jArr5 = jArr7;
                                    i11 = i15;
                                    c12 = c13;
                                    j15 = j16;
                                    c12958y4 = c12958y8;
                                }
                                j17 >>= 8;
                                i15 = i11 + 1;
                                c12958y8 = c12958y4;
                                c13 = c12;
                                j16 = j15;
                                objArr7 = objArr5;
                                jArr7 = jArr5;
                                break;
                            }
                            objArr4 = objArr7;
                            jArr4 = jArr7;
                            c11 = c13;
                            j11 = j16;
                            c12958y = c12958y8;
                            if (i14 == 8) {
                            }
                        } else {
                            objArr4 = objArr7;
                            jArr4 = jArr7;
                            c11 = c13;
                            j11 = j16;
                            c12958y = c12958y8;
                        }
                        if (i13 != length) {
                            i13++;
                            c12958y8 = c12958y;
                            c13 = c11;
                            j16 = j11;
                            objArr7 = objArr4;
                            jArr7 = jArr4;
                        }
                    }
                } else {
                    j11 = -9187201950435737472L;
                    j12 = 255;
                    c11 = 7;
                    c12958y = c12958y8;
                }
                c12958y.m22496b();
                Object[] objArr8 = c12958y5.f47928b;
                long[] jArr9 = c12958y5.f47927a;
                int length2 = jArr9.length - 2;
                if (length2 >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j18 = jArr9[i18];
                        if ((((~j18) << c11) & j18 & j11) != j11) {
                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                            int i21 = 0;
                            while (i21 < i19) {
                                if ((j18 & j12) < 128) {
                                    InterfaceC6256c interfaceC6256c = (InterfaceC6256c) objArr8[(i18 << 3) + i21];
                                    AbstractC4518k abstractC4518k6 = (AbstractC4518k) interfaceC6256c;
                                    AbstractC4518k abstractC4518kM3121f3 = abstractC4518k6.f22174a;
                                    c12958y3 = c12958y5;
                                    if (abstractC4518kM3121f3.f22173Y) {
                                        boolean z11 = true;
                                        C6274u c6274u = null;
                                        C10629d c10629d7 = null;
                                        boolean z12 = false;
                                        while (abstractC4518kM3121f3 != null) {
                                            boolean z13 = z11;
                                            if (abstractC4518kM3121f3 instanceof C6274u) {
                                                C6274u c6274u2 = (C6274u) abstractC4518kM3121f3;
                                                if (c6274u != null) {
                                                    z12 = true;
                                                }
                                                if (c12958y7.m22497c(c6274u2)) {
                                                    c12958y6.m22495a(c6274u2);
                                                    z11 = false;
                                                } else {
                                                    z11 = z13;
                                                }
                                                objArr3 = objArr8;
                                                jArr3 = jArr9;
                                                j14 = j18;
                                                c6274u = c6274u2;
                                            } else {
                                                if ((abstractC4518kM3121f3.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0 || !(abstractC4518kM3121f3 instanceof AbstractC1450n)) {
                                                    objArr3 = objArr8;
                                                    jArr3 = jArr9;
                                                    j14 = j18;
                                                } else {
                                                    AbstractC4518k abstractC4518k7 = ((AbstractC1450n) abstractC4518kM3121f3).f5839V1;
                                                    objArr3 = objArr8;
                                                    int i22 = 0;
                                                    while (abstractC4518k7 != null) {
                                                        long[] jArr10 = jArr9;
                                                        if ((abstractC4518k7.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                                            j18 = j18;
                                                        } else {
                                                            i22++;
                                                            if (i22 == 1) {
                                                                abstractC4518kM3121f3 = abstractC4518k7;
                                                                j18 = j18;
                                                            } else {
                                                                C10629d c10629d8 = c10629d7 == null ? new C10629d(new AbstractC4518k[16]) : c10629d7;
                                                                if (abstractC4518kM3121f3 != null) {
                                                                    c10629d8.m19930b(abstractC4518kM3121f3);
                                                                    abstractC4518kM3121f3 = null;
                                                                }
                                                                c10629d8.m19930b(abstractC4518k7);
                                                                c10629d7 = c10629d8;
                                                                i22 = i22;
                                                            }
                                                        }
                                                        abstractC4518k7 = abstractC4518k7.f22179f;
                                                        jArr9 = jArr10;
                                                        j18 = j18;
                                                    }
                                                    jArr3 = jArr9;
                                                    j14 = j18;
                                                    if (i22 == 1) {
                                                        z11 = z13;
                                                    }
                                                    objArr8 = objArr3;
                                                    jArr9 = jArr3;
                                                    j18 = j14;
                                                }
                                                z11 = z13;
                                            }
                                            abstractC4518kM3121f3 = AbstractC1426f.m3121f(c10629d7);
                                            objArr8 = objArr3;
                                            jArr9 = jArr3;
                                            j18 = j14;
                                        }
                                        boolean z14 = z11;
                                        objArr2 = objArr8;
                                        jArr2 = jArr9;
                                        j13 = j18;
                                        AbstractC4518k abstractC4518k8 = abstractC4518k6.f22174a;
                                        if (!abstractC4518k8.f22173Y) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        C10629d c10629d9 = new C10629d(new AbstractC4518k[16]);
                                        AbstractC4518k abstractC4518k9 = abstractC4518k8.f22179f;
                                        if (abstractC4518k9 == null) {
                                            AbstractC1426f.m3117b(c10629d9, abstractC4518k8);
                                        } else {
                                            c10629d9.m19930b(abstractC4518k9);
                                        }
                                        boolean z15 = z14;
                                        while (c10629d9.m19940m()) {
                                            AbstractC4518k abstractC4518kM3121f4 = (AbstractC4518k) c10629d9.m19942o(c10629d9.f42457c - 1);
                                            if ((abstractC4518kM3121f4.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                                AbstractC1426f.m3117b(c10629d9, abstractC4518kM3121f4);
                                            } else {
                                                while (true) {
                                                    if (abstractC4518kM3121f4 != null) {
                                                        if ((abstractC4518kM3121f4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                            C10629d c10629d10 = null;
                                                            while (abstractC4518kM3121f4 != null) {
                                                                if (abstractC4518kM3121f4 instanceof C6274u) {
                                                                    C6274u c6274u3 = (C6274u) abstractC4518kM3121f4;
                                                                    if (c6274u != null) {
                                                                        z12 = true;
                                                                    }
                                                                    if (c12958y7.m22497c(c6274u3)) {
                                                                        c12958y6.m22495a(c6274u3);
                                                                        z15 = false;
                                                                    }
                                                                    c6274u = c6274u3;
                                                                } else if ((abstractC4518kM3121f4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0 || !(abstractC4518kM3121f4 instanceof AbstractC1450n)) {
                                                                    z9 = z15;
                                                                    z15 = z9;
                                                                } else {
                                                                    AbstractC4518k abstractC4518k10 = ((AbstractC1450n) abstractC4518kM3121f4).f5839V1;
                                                                    int i23 = 0;
                                                                    while (abstractC4518k10 != null) {
                                                                        if ((abstractC4518k10.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                                            i23++;
                                                                            if (i23 == 1) {
                                                                                abstractC4518kM3121f4 = abstractC4518k10;
                                                                            } else {
                                                                                if (c10629d10 == null) {
                                                                                    c10629d10 = new C10629d(new AbstractC4518k[16]);
                                                                                }
                                                                                if (abstractC4518kM3121f4 != null) {
                                                                                    c10629d10.m19930b(abstractC4518kM3121f4);
                                                                                    abstractC4518kM3121f4 = null;
                                                                                }
                                                                                c10629d10.m19930b(abstractC4518k10);
                                                                            }
                                                                            abstractC4518k10 = abstractC4518k10.f22179f;
                                                                            z15 = z15;
                                                                        }
                                                                        abstractC4518k10 = abstractC4518k10.f22179f;
                                                                        z15 = z15;
                                                                    }
                                                                    z9 = z15;
                                                                    if (i23 == 1) {
                                                                        z15 = z9;
                                                                    } else {
                                                                        z15 = z9;
                                                                    }
                                                                }
                                                                abstractC4518kM3121f4 = AbstractC1426f.m3121f(c10629d10);
                                                            }
                                                        }
                                                        abstractC4518kM3121f4 = abstractC4518kM3121f4.f22179f;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (z15) {
                                            if (z12) {
                                                enumC6272sM14123w0 = AbstractC6258e.m14104o(interfaceC6256c);
                                            } else if (c6274u == null || (enumC6272sM14123w0 = c6274u.m14123w0()) == null) {
                                                enumC6272sM14123w0 = EnumC6272s.Inactive;
                                            }
                                            interfaceC6256c.mo3089a0(enumC6272sM14123w0);
                                        }
                                    } else {
                                        interfaceC6256c.mo3089a0(EnumC6272s.Inactive);
                                    }
                                    i21++;
                                    j18 = j13 >> 8;
                                    c12958y5 = c12958y3;
                                    objArr8 = objArr2;
                                    jArr9 = jArr2;
                                } else {
                                    c12958y3 = c12958y5;
                                }
                                objArr2 = objArr8;
                                jArr2 = jArr9;
                                j13 = j18;
                                i21++;
                                j18 = j13 >> 8;
                                c12958y5 = c12958y3;
                                objArr8 = objArr2;
                                jArr9 = jArr2;
                            }
                            c12958y2 = c12958y5;
                            objArr = objArr8;
                            jArr = jArr9;
                            if (i19 == 8) {
                            }
                        } else {
                            c12958y2 = c12958y5;
                            objArr = objArr8;
                            jArr = jArr9;
                        }
                        if (i18 != length2) {
                            i18++;
                            c12958y5 = c12958y2;
                            objArr8 = objArr;
                            jArr9 = jArr;
                        }
                    }
                } else {
                    c12958y2 = c12958y5;
                }
                c12958y2.m22496b();
                Object[] objArr9 = c12958y7.f47928b;
                long[] jArr11 = c12958y7.f47927a;
                int length3 = jArr11.length - 2;
                if (length3 >= 0) {
                    int i24 = 0;
                    while (true) {
                        long j19 = jArr11[i24];
                        if ((((~j19) << c11) & j19 & j11) != j11) {
                            int i25 = 8 - ((~(i24 - length3)) >>> 31);
                            for (int i26 = 0; i26 < i25; i26++) {
                                if ((j19 & j12) < 128) {
                                    C6274u c6274u4 = (C6274u) objArr9[(i24 << 3) + i26];
                                    if (c6274u4.f22173Y) {
                                        EnumC6272s enumC6272sM14123w1 = c6274u4.m14123w0();
                                        c6274u4.m14124z0();
                                        if (enumC6272sM14123w1 != c6274u4.m14123w0() || c12958y6.m22497c(c6274u4)) {
                                            AbstractC6258e.m14079A(c6274u4);
                                        }
                                    }
                                }
                                j19 >>= 8;
                            }
                            if (i25 == 8) {
                            }
                        }
                        if (i24 != length3) {
                            i24++;
                        }
                    }
                }
                c12958y7.m22496b();
                c12958y6.m22496b();
                c6259f.f27706b.invoke();
                if (!c12958y.m22501g()) {
                    AbstractC12687ve.m22203b("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c12958y2.m22501g()) {
                    AbstractC12687ve.m22203b("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c12958y7.m22501g()) {
                    return Unit.f28134a;
                }
                AbstractC12687ve.m22203b("Unprocessed FocusTarget nodes");
                throw null;
            default:
                C0298a c0298a = (C0298a) this.receiver;
                if (c0298a.f1402d.m14123w0() == EnumC6272s.Inactive) {
                    c0298a.f1400b.invoke();
                }
                return Unit.f28134a;
        }
    }
}
