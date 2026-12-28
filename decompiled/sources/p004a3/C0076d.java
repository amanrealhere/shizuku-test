package p004a3;

import a10.C0009b;
import a30.AbstractC0084a;
import a50.AbstractC0117d;
import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Menu;
import androidx.core.graphics.drawable.IconCompat;
import androidx.fragment.app.C0509x0;
import androidx.lifecycle.AbstractServiceC0575z;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.RunnableC0519a1;
import aq.C0726b0;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.AbstractC1393v;
import c10.C1347f1;
import c10.C1372o;
import c10.C1375p;
import c10.C1378q;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.AbstractC1880k6;
import com.google.protobuf.AbstractC1987t5;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1878k4;
import com.google.protobuf.InterfaceC1784c6;
import com.google.protobuf.InterfaceC1988t6;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.pen.ocr.C2885a;
import cx.EnumC3577c;
import e10.InterfaceC4167a;
import et.C4297a;
import f10.AbstractC4525d;
import f10.C4522a;
import f10.C4523b;
import f10.InterfaceC4524c;
import f30.C4561e;
import g10.C5028m;
import g10.InterfaceC5017b;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.InterfaceC5238g;
import h00.InterfaceC5256p;
import h10.AbstractC5273b;
import h10.C5272a;
import i10.C5600b;
import io.ktor.client.engine.cio.C5717e;
import io.ktor.client.engine.cio.C5718f;
import io.ktor.client.engine.cio.C5720h;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6014q;
import j20.InterfaceC5995a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.net.ssl.SSLSocket;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6407l;
import kotlin.reflect.KProperty;
import l00.C6485f0;
import l00.C6489h0;
import md.AbstractC7250e;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7343z;
import my.AbstractC7421i;
import my.C7419g;
import my.C7420h;
import my.InterfaceC7416d;
import nc.AbstractC7526f;
import nc.C7521a;
import nc.C7522b;
import nc.C7527g;
import nc.C7536p;
import p003a2.C0069z0;
import p038bx.AbstractC1226e;
import p040c0.C1298q0;
import p041c1.C1326k;
import p042c2.C1433h0;
import p042c2.InterfaceC1464r1;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.EnumC1521g;
import p081d2.C3790r;
import p082d3.C3827b;
import p129ew.AbstractC4331r;
import p130ex.InterfaceC4354o;
import p137f3.C4543i;
import p139f5.BinderC4591l0;
import p139f5.C4580g;
import p139f5.C4593m0;
import p139f5.C4610v;
import p139f5.InterfaceC4584i;
import p139f5.InterfaceC4608u;
import p201hw.C5480a;
import p201hw.C5482c;
import p201hw.InterfaceC5484e;
import p228j.C5955o0;
import p232j3.AbstractC6031h;
import p232j3.C6027d;
import p232j3.C6030g;
import p240jc.C6128e;
import p250jw.AbstractC6202d;
import p250jw.C6199a;
import p250jw.C6201c;
import p250jw.C6204f;
import p250jw.C6207i;
import p250jw.EnumC6200b;
import p271kx.C6455o;
import p294lw.InterfaceC6970d;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.C7026z;
import p295lx.EnumC6981c1;
import p295lx.EnumC7023x0;
import p295lx.InterfaceC7001m0;
import p306m8.C7238b;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8047q;
import p358ov.C8044n;
import p358ov.C8045o;
import p358ov.EnumC8042l;
import p406qv.C8708d;
import p406qv.C8709e;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p450t0.C9629d;
import p474u9.AbstractC10163j8;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p508vs.C10795j;
import p508vs.C10801p;
import p508vs.C10802q;
import p508vs.C10803r;
import p508vs.InterfaceC10798m;
import p522w9.AbstractC11208nc;
import p522w9.AbstractC11246pc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11345v0;
import p534wx.C11557e;
import p545x9.AbstractC11723f9;
import p545x9.AbstractC11732g6;
import p564xv.AbstractC12106b0;
import p564xv.AbstractC12126s;
import p564xv.C12108c0;
import p564xv.C12112e0;
import p564xv.C12116i;
import p564xv.C12122o;
import p564xv.C12124q;
import p564xv.C12133z;
import p565xw.AbstractC12138e;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12343cb;
import p622zv.EnumC13187c;
import ru.EnumC9174a;
import su.AbstractC9529c;
import sv.C9541g;
import sv.C9543i;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;
import us.C10404d;
import x00.C11592b;

/* JADX INFO: renamed from: a3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0076d implements InterfaceC1784c6, InterfaceC4608u, InterfaceC5256p, InterfaceC5995a {

    /* JADX INFO: renamed from: e */
    public static C0076d f176e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f177a;

    /* JADX INFO: renamed from: b */
    public Object f178b;

    /* JADX INFO: renamed from: c */
    public Object f179c;

    /* JADX INFO: renamed from: d */
    public Object f180d;

    public /* synthetic */ C0076d(int i11, boolean z9) {
        this.f177a = i11;
    }

    /* JADX INFO: renamed from: C */
    public static int m192C(C0076d c0076d, int i11, int i12, byte[] bArr, int i13, int i14) {
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12 && i16 < i13) {
            byte b9 = bArr[i16];
            int i17 = b9 & 15;
            i16++;
            int i18 = (b9 & 255) >> 4;
            if (i14 == 2) {
                if (i17 < 15) {
                    ((int[]) c0076d.f178b)[i11 + i15] = 2 - (i17 - (((i17 * 205) >> 10) * 5));
                    i15++;
                }
                if (i18 < 15 && i15 < i12) {
                    ((int[]) c0076d.f178b)[i11 + i15] = 2 - (i18 - (((i18 * 205) >> 10) * 5));
                    i15++;
                }
            } else if (i14 == 4) {
                if (i17 < 9) {
                    ((int[]) c0076d.f178b)[i11 + i15] = 4 - i17;
                    i15++;
                }
                if (i18 < 9 && i15 < i12) {
                    ((int[]) c0076d.f178b)[i11 + i15] = 4 - i18;
                    i15++;
                }
            }
        }
        return i15;
    }

    /* JADX INFO: renamed from: D */
    public static int m193D(C0076d c0076d, int i11, int i12, byte[] bArr, int i13, int i14) {
        int[] iArr = (int[]) c0076d.f178b;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12 && i16 < i13) {
            byte b9 = bArr[i16];
            int i17 = b9 & 15;
            i16++;
            int i18 = (b9 & 255) >> 4;
            if (i14 == 2) {
                if (i17 < 15) {
                    iArr[i11 + i15] = 2 - (i17 - (((i17 * 205) >> 10) * 5));
                    i15++;
                }
                if (i18 < 15 && i15 < i12) {
                    iArr[i11 + i15] = 2 - (i18 - (((i18 * 205) >> 10) * 5));
                    i15++;
                }
            } else if (i14 == 4) {
                if (i17 < 9) {
                    iArr[i11 + i15] = 4 - i17;
                    i15++;
                }
                if (i18 < 9 && i15 < i12) {
                    iArr[i11 + i15] = 4 - i18;
                    i15++;
                }
            }
        }
        return i15;
    }

    /* JADX INFO: renamed from: E */
    public static int m194E(C0076d c0076d, int i11, int i12, byte[] bArr, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            int i16 = i15 + 3;
            if (i16 > i13) {
                break;
            }
            int i17 = (((bArr[i15 + 2] & 255) << 16) | ((bArr[i15 + 1] & 255) << 8) | (bArr[i15] & 255)) & 8388607;
            if (i17 < 8380417) {
                ((int[]) c0076d.f178b)[i11 + i14] = i17;
                i14++;
            }
            i15 = i16;
        }
        return i14;
    }

    /* JADX INFO: renamed from: F */
    public static int m195F(C0076d c0076d, int i11, int i12, byte[] bArr, int i13) {
        int[] iArr = (int[]) c0076d.f178b;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            int i16 = i15 + 3;
            if (i16 > i13) {
                break;
            }
            int i17 = (((bArr[i15 + 2] & 255) << 16) | ((bArr[i15 + 1] & 255) << 8) | (bArr[i15] & 255)) & 8388607;
            if (i17 < 8380417) {
                iArr[i11 + i14] = i17;
                i14++;
            }
            i15 = i16;
        }
        return i14;
    }

    /* JADX INFO: renamed from: h */
    public static BigInteger m196h(BigInteger bigInteger, byte[] bArr) {
        if (bigInteger.bitLength() >= bArr.length * 8) {
            return new BigInteger(1, bArr);
        }
        int iBitLength = bigInteger.bitLength() / 8;
        byte[] bArr2 = new byte[iBitLength];
        System.arraycopy(bArr, 0, bArr2, 0, iBitLength);
        return new BigInteger(1, bArr2);
    }

    /* JADX INFO: renamed from: r */
    public static Method m197r(Class cls, String str, Class[] clsArr) {
        if (cls != null) {
            try {
                if ((cls.getModifiers() & 1) == 0) {
                    return m197r(cls.getSuperclass(), str, clsArr);
                }
                Method method = cls.getMethod(str, clsArr);
                try {
                    if ((method.getModifiers() & 1) != 0) {
                        return method;
                    }
                } catch (NoSuchMethodException unused) {
                    return method;
                }
            } catch (NoSuchMethodException unused2) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m198A() {
        int i11;
        int[] iArr = (int[]) this.f178b;
        int i12 = 0;
        for (int i13 = 128; i13 > 0; i13 >>>= 1) {
            for (int i14 = 0; i14 < 256; i14 = i11 + i13) {
                i12++;
                int i15 = AbstractC5273b.f24485a[i12];
                i11 = i14;
                while (i11 < i14 + i13) {
                    int i16 = i11 + i13;
                    int iM12751b = AbstractC5273b.m12751b(((long) i15) * ((long) iArr[i16]));
                    iArr[i16] = iArr[i11] - iM12751b;
                    iArr[i11] = iArr[i11] + iM12751b;
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m199B(EnumC0553o enumC0553o) {
        RunnableC0519a1 runnableC0519a1 = (RunnableC0519a1) this.f180d;
        if (runnableC0519a1 != null) {
            runnableC0519a1.run();
        }
        RunnableC0519a1 runnableC0519a2 = new RunnableC0519a1((C0573y) this.f178b, enumC0553o);
        this.f180d = runnableC0519a2;
        ((Handler) this.f179c).postAtFrontOfQueue(runnableC0519a2);
    }

    /* JADX INFO: renamed from: G */
    public void m200G(C10795j address) {
        AbstractC6405j.m14278f(address, "address");
        Object obj = ((C4297a) this.f180d).f21561a.get(address);
        AbstractC6405j.m14275c(obj);
        ((C7419g) ((InterfaceC7416d) obj)).m15948e();
        ((C7420h) this.f179c).m15948e();
    }

    /* JADX INFO: renamed from: H */
    public void m201H(C1523i c1523i, int i11, int i12, int i13) {
        int i14 = c1523i.f6155b0;
        int i15 = c1523i.f6157c0;
        c1523i.f6155b0 = 0;
        c1523i.f6157c0 = 0;
        c1523i.m3377K(i12);
        c1523i.m3374H(i13);
        if (i14 < 0) {
            c1523i.f6155b0 = 0;
        } else {
            c1523i.f6155b0 = i14;
        }
        if (i15 < 0) {
            c1523i.f6157c0 = 0;
        } else {
            c1523i.f6157c0 = i15;
        }
        C1523i c1523i2 = (C1523i) this.f180d;
        c1523i2.f6207s0 = i11;
        c1523i2.m3404Q();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    /* JADX INFO: renamed from: I */
    public AbstractC6978b1 m202I(C12116i arrayType, C6199a c6199a, boolean z9) {
        EnumC8042l enumC8042lM10798f;
        C0726b0 c0726b0 = (C0726b0) this.f178b;
        C5480a c5480a = (C5480a) c0726b0.f3519b;
        AbstractC6405j.m14278f(arrayType, "arrayType");
        boolean z11 = c6199a.f27545d;
        AbstractC12106b0 abstractC12106b0 = arrayType.f46051b;
        C12133z c12133z = abstractC12106b0 instanceof C12133z ? (C12133z) abstractC12106b0 : null;
        if (c12133z != null) {
            Class cls = c12133z.f46068a;
            if (AbstractC6405j.m14274b(cls, Void.TYPE)) {
                enumC8042lM10798f = null;
            } else {
                enumC8042lM10798f = EnumC3577c.m10794b(cls.getName()).m10798f();
            }
        } else {
            enumC8042lM10798f = null;
        }
        C5482c c5482c = new C5482c(c0726b0, arrayType, true);
        if (enumC8042lM10798f == null) {
            AbstractC7022x abstractC7022xM203J = m203J(abstractC12106b0, AbstractC11208nc.m20503a(EnumC7023x0.COMMON, z11, null, 6));
            if (z11) {
                return c5480a.f25244o.mo16225e().m17088i(z9 ? EnumC6981c1.OUT_VARIANCE : EnumC6981c1.INVARIANT, abstractC7022xM203J, c5482c);
            }
            return AbstractC6979c.m15144f(c5480a.f25244o.mo16225e().m17088i(EnumC6981c1.INVARIANT, abstractC7022xM203J, c5482c), c5480a.f25244o.mo16225e().m17088i(EnumC6981c1.OUT_VARIANCE, abstractC7022xM203J, c5482c).mo14021u0(true));
        }
        AbstractC6977b0 abstractC6977b0M17096q = c5480a.f25244o.mo16225e().m17096q(enumC8042lM10798f);
        AbstractC7022x abstractC7022xM21031i = AbstractC11732g6.m21031i(abstractC6977b0M17096q, new C9543i(new InterfaceC9542h[]{abstractC6977b0M17096q.getAnnotations(), c5482c}));
        AbstractC6405j.m14276d(abstractC7022xM21031i, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC7022xM21031i;
        return z11 ? abstractC6977b0 : AbstractC6979c.m15144f(abstractC6977b0, abstractC6977b0.mo14021u0(true));
    }

    /* JADX INFO: renamed from: J */
    public AbstractC7022x m203J(InterfaceC6970d interfaceC6970d, C6199a c6199a) {
        AbstractC6977b0 abstractC6977b0M217k;
        C5480a c5480a = (C5480a) ((C0726b0) this.f178b).f3519b;
        if (interfaceC6970d instanceof C12133z) {
            Class cls = ((C12133z) interfaceC6970d).f46068a;
            EnumC8042l enumC8042lM10798f = AbstractC6405j.m14274b(cls, Void.TYPE) ? null : EnumC3577c.m10794b(cls.getName()).m10798f();
            return enumC8042lM10798f != null ? c5480a.f25244o.mo16225e().m17097s(enumC8042lM10798f) : c5480a.f25244o.mo16225e().m17100w();
        }
        boolean z9 = false;
        if (!(interfaceC6970d instanceof C12124q)) {
            if (interfaceC6970d instanceof C12116i) {
                return m202I((C12116i) interfaceC6970d, c6199a, false);
            }
            if (interfaceC6970d instanceof C12112e0) {
                AbstractC12106b0 abstractC12106b0M21547c = ((C12112e0) interfaceC6970d).m21547c();
                return abstractC12106b0M21547c != null ? m203J(abstractC12106b0M21547c, c6199a) : c5480a.f25244o.mo16225e().m17094o();
            }
            if (interfaceC6970d == null) {
                return c5480a.f25244o.mo16225e().m17094o();
            }
            throw new UnsupportedOperationException("Unsupported type: " + interfaceC6970d);
        }
        C12124q c12124q = (C12124q) interfaceC6970d;
        if (!c6199a.f27545d && c6199a.f27542a != EnumC7023x0.SUPERTYPE) {
            z9 = true;
        }
        Type type = c12124q.f46060a;
        boolean zM21556d = c12124q.m21556d();
        if (!zM21556d && !z9) {
            AbstractC6977b0 abstractC6977b0M217k2 = m217k(c12124q, c6199a, null);
            return abstractC6977b0M217k2 != null ? abstractC6977b0M217k2 : C7694l.m16251c(EnumC7693k.UNRESOLVED_JAVA_CLASS, type.toString());
        }
        AbstractC6977b0 abstractC6977b0M217k3 = m217k(c12124q, c6199a.m14009b(EnumC6200b.FLEXIBLE_LOWER_BOUND), null);
        if (abstractC6977b0M217k3 != null && (abstractC6977b0M217k = m217k(c12124q, c6199a.m14009b(EnumC6200b.FLEXIBLE_UPPER_BOUND), abstractC6977b0M217k3)) != null) {
            return zM21556d ? new C6207i(abstractC6977b0M217k3, abstractC6977b0M217k) : AbstractC6979c.m15144f(abstractC6977b0M217k3, abstractC6977b0M217k);
        }
        return C7694l.m16251c(EnumC7693k.UNRESOLVED_JAVA_CLASS, type.toString());
    }

    /* JADX INFO: renamed from: K */
    public void m204K(byte[] bArr, short s5) {
        int i11;
        C4561e c4561e = (C4561e) this.f180d;
        int i12 = ((C4543i) this.f179c).f22292d;
        if (i12 == 2) {
            c4561e.getClass();
            i11 = 1;
        } else {
            if (i12 != 4) {
                throw new RuntimeException("Wrong Dilithium Eta!");
            }
            c4561e.getClass();
            i11 = 2;
        }
        c4561e.getClass();
        C6489h0 c6489h0 = c4561e.f22456b;
        int i13 = i11 * 136;
        byte[] bArr2 = new byte[i13];
        c6489h0.reset();
        c6489h0.m14448k(0, bArr.length, bArr);
        c6489h0.m14448k(0, 2, new byte[]{(byte) s5, (byte) (s5 >> 8)});
        c6489h0.mo14405r(0, i13, bArr2);
        int iM192C = m192C(this, 0, 256, bArr2, i13, i12);
        while (iM192C < 256) {
            c6489h0.mo14405r(0, 136, bArr2);
            iM192C += m192C(this, iM192C, 256 - iM192C, bArr2, 136, i12);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m205L() {
        LinkedHashMap linkedHashMap = ((C1326k) this.f178b).f5461c;
        String str = (String) this.f179c;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((C0069z0) this.f180d);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        linkedHashMap.put(str, list);
    }

    /* JADX INFO: renamed from: M */
    public void m206M() {
        ArrayList arrayList = (ArrayList) this.f179c;
        if (arrayList.isEmpty()) {
            C9629d.m18757O("empty stack");
            throw null;
        }
        this.f180d = arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: N */
    public void m207N(C1523i c1523i) {
        ArrayList arrayList = (ArrayList) this.f178b;
        arrayList.clear();
        int size = c1523i.f6204p0.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1522h c1522h = (C1522h) c1523i.f6204p0.get(i11);
            EnumC1521g[] enumC1521gArr = c1522h.f6144S;
            EnumC1521g enumC1521g = enumC1521gArr[0];
            EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
            if (enumC1521g == enumC1521g2 || enumC1521gArr[1] == enumC1521g2) {
                arrayList.add(c1522h);
            }
        }
        c1523i.f6206r0.f20330b = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: a */
    public void mo208a(boolean z9, InterfaceC5238g interfaceC5238g) {
        Object obj;
        SecureRandom secureRandom;
        Object obj2;
        SecureRandom secureRandom2;
        switch (this.f177a) {
            case 16:
                SecureRandom secureRandomM12722b = null;
                if (z9) {
                    if (interfaceC5238g instanceof C1347f1) {
                        C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                        this.f179c = (C1375p) c1347f1.f5522b;
                        secureRandom = c1347f1.f5521a;
                    } else {
                        obj = (C1375p) interfaceC5238g;
                    }
                    AbstractC11246pc.m20525b(((C1372o) ((AbstractC0084a) this.f179c).f220b).f5585c);
                    ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                    if (z9 && !((InterfaceC5017b) this.f178b).mo2243b()) {
                        if (secureRandom == null) {
                            secureRandomM12722b = AbstractC5254o.m12722b();
                        } else {
                            secureRandomM12722b = secureRandom;
                        }
                    }
                    this.f180d = secureRandomM12722b;
                } else {
                    obj = (C1378q) interfaceC5238g;
                }
                this.f179c = obj;
                secureRandom = null;
                AbstractC11246pc.m20525b(((C1372o) ((AbstractC0084a) this.f179c).f220b).f5585c);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                if (z9) {
                    if (secureRandom == null) {
                        secureRandomM12722b = AbstractC5254o.m12722b();
                    } else {
                        secureRandomM12722b = secureRandom;
                    }
                }
                this.f180d = secureRandomM12722b;
                break;
            default:
                SecureRandom secureRandomM12722b2 = null;
                if (z9) {
                    if (interfaceC5238g instanceof C1347f1) {
                        C1347f1 c1347f2 = (C1347f1) interfaceC5238g;
                        this.f179c = (C1399x) c1347f2.f5522b;
                        secureRandom2 = c1347f2.f5521a;
                    } else {
                        obj2 = (C1399x) interfaceC5238g;
                    }
                    AbstractC11345v0.m20592a("ECDSA", (AbstractC1393v) this.f179c, z9);
                    AbstractC5254o.m12721a();
                    if (z9 && !((InterfaceC5017b) this.f178b).mo2243b()) {
                        if (secureRandom2 == null) {
                            secureRandomM12722b2 = AbstractC5254o.m12722b();
                        } else {
                            secureRandomM12722b2 = secureRandom2;
                        }
                    }
                    this.f180d = secureRandomM12722b2;
                } else {
                    obj2 = (C1402y) interfaceC5238g;
                }
                this.f179c = obj2;
                secureRandom2 = null;
                AbstractC11345v0.m20592a("ECDSA", (AbstractC1393v) this.f179c, z9);
                AbstractC5254o.m12721a();
                if (z9) {
                    if (secureRandom2 == null) {
                        secureRandomM12722b2 = AbstractC5254o.m12722b();
                    } else {
                        secureRandomM12722b2 = secureRandom2;
                    }
                }
                this.f180d = secureRandomM12722b2;
                break;
        }
    }

    @Override // com.google.protobuf.InterfaceC1784c6
    /* JADX INFO: renamed from: b */
    public C1878k4 mo209b(AbstractC1880k6 abstractC1880k6) {
        int iMo3888a = ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1880k6, (Method) this.f179c, new Object[0])).mo3888a();
        if (iMo3888a > 0) {
            return ((C1757a4) this.f178b).m3904m(iMo3888a);
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC1784c6
    /* JADX INFO: renamed from: c */
    public boolean mo210c(AbstractC1880k6 abstractC1880k6) {
        return ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1880k6, (Method) this.f179c, new Object[0])).mo3888a() != 0;
    }

    @Override // com.google.protobuf.InterfaceC1784c6
    /* JADX INFO: renamed from: d */
    public C1878k4 mo211d(AbstractC1987t5 abstractC1987t5) {
        int iMo3888a = ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1987t5, (Method) this.f180d, new Object[0])).mo3888a();
        if (iMo3888a > 0) {
            return ((C1757a4) this.f178b).m3904m(iMo3888a);
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC1784c6
    /* JADX INFO: renamed from: e */
    public boolean mo212e(AbstractC1987t5 abstractC1987t5) {
        return ((InterfaceC1988t6) AbstractC1880k6.m4216E(abstractC1987t5, (Method) this.f180d, new Object[0])).mo3888a() != 0;
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: f */
    public BigInteger[] mo213f(byte[] bArr) {
        switch (this.f177a) {
            case 16:
                C1372o c1372o = (C1372o) ((AbstractC0084a) this.f179c).f220b;
                BigInteger bigInteger = c1372o.f5584b;
                BigInteger bigIntegerM196h = m196h(bigInteger, bArr);
                BigInteger bigInteger2 = ((C1375p) ((AbstractC0084a) this.f179c)).f5589c;
                InterfaceC5017b interfaceC5017b = (InterfaceC5017b) this.f178b;
                if (interfaceC5017b.mo2243b()) {
                    interfaceC5017b.mo2264n(bigInteger, bigInteger2, bArr);
                } else {
                    interfaceC5017b.mo2260k(bigInteger, (SecureRandom) this.f180d);
                }
                BigInteger bigIntegerMo2241a = interfaceC5017b.mo2241a();
                BigInteger bigInteger3 = c1372o.f5583a;
                SecureRandom secureRandomM12722b = (SecureRandom) this.f180d;
                if (secureRandomM12722b == null) {
                    secureRandomM12722b = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal = AbstractC5254o.f24432a;
                }
                BigInteger bigIntegerMod = bigInteger3.modPow(bigIntegerMo2241a.add(AbstractC1062b.m2606d(7, secureRandomM12722b).add(BigInteger.valueOf(128L)).multiply(bigInteger)), c1372o.f5585c).mod(bigInteger);
                return new BigInteger[]{bigIntegerMod, AbstractC1062b.m2611i(bigInteger, bigIntegerMo2241a).multiply(bigIntegerM196h.add(bigInteger2.multiply(bigIntegerMod))).mod(bigInteger)};
            default:
                C1384s c1384s = ((AbstractC1393v) this.f179c).f5659b;
                BigInteger bigInteger4 = c1384s.f5643d;
                int iBitLength = bigInteger4.bitLength();
                int length = bArr.length * 8;
                BigInteger bigInteger5 = new BigInteger(1, bArr);
                if (iBitLength < length) {
                    bigInteger5 = bigInteger5.shiftRight(length - iBitLength);
                }
                BigInteger bigInteger6 = ((C1399x) ((AbstractC1393v) this.f179c)).f5673c;
                InterfaceC5017b interfaceC5017b2 = (InterfaceC5017b) this.f178b;
                if (interfaceC5017b2.mo2243b()) {
                    interfaceC5017b2.mo2264n(bigInteger4, bigInteger6, bArr);
                } else {
                    interfaceC5017b2.mo2260k(bigInteger4, (SecureRandom) this.f180d);
                }
                C6014q c6014q = new C6014q(0);
                while (true) {
                    BigInteger bigIntegerMo2241a2 = interfaceC5017b2.mo2241a();
                    AbstractC6013p abstractC6013pM13816p = c6014q.m13743w(c1384s.f5642c, bigIntegerMo2241a2).m13816p();
                    abstractC6013pM13816p.m13806b();
                    BigInteger bigIntegerMod2 = abstractC6013pM13816p.f26912b.mo13729L().mod(bigInteger4);
                    BigInteger bigInteger7 = InterfaceC5995a.f26859x0;
                    if (!bigIntegerMod2.equals(bigInteger7)) {
                        BigInteger bigIntegerMod3 = AbstractC1062b.m2611i(bigInteger4, bigIntegerMo2241a2).multiply(bigInteger5.add(bigInteger6.multiply(bigIntegerMod2))).mod(bigInteger4);
                        if (!bigIntegerMod3.equals(bigInteger7)) {
                            return new BigInteger[]{bigIntegerMod2, bigIntegerMod3};
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: g */
    public boolean mo214g(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        BigInteger bigInteger3;
        AbstractC5996a0 abstractC5996a0M13811j;
        switch (this.f177a) {
            case 16:
                C1372o c1372o = (C1372o) ((AbstractC0084a) this.f179c).f220b;
                BigInteger bigInteger4 = c1372o.f5584b;
                BigInteger bigIntegerM196h = m196h(bigInteger4, bArr);
                BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
                if (bigIntegerValueOf.compareTo(bigInteger) >= 0 || bigInteger4.compareTo(bigInteger) <= 0 || bigIntegerValueOf.compareTo(bigInteger2) >= 0 || bigInteger4.compareTo(bigInteger2) <= 0) {
                    return false;
                }
                BigInteger bigIntegerM2612j = AbstractC1062b.m2612j(bigInteger4, bigInteger2);
                BigInteger bigIntegerMod = bigIntegerM196h.multiply(bigIntegerM2612j).mod(bigInteger4);
                BigInteger bigIntegerMod2 = bigInteger.multiply(bigIntegerM2612j).mod(bigInteger4);
                BigInteger bigInteger5 = c1372o.f5585c;
                return c1372o.f5583a.modPow(bigIntegerMod, bigInteger5).multiply(((C1378q) ((AbstractC0084a) this.f179c)).f5599c.modPow(bigIntegerMod2, bigInteger5)).mod(bigInteger5).mod(bigInteger4).equals(bigInteger);
            default:
                C1384s c1384s = ((AbstractC1393v) this.f179c).f5659b;
                BigInteger bigInteger6 = c1384s.f5643d;
                int iBitLength = bigInteger6.bitLength();
                int length = bArr.length * 8;
                BigInteger bigInteger7 = new BigInteger(1, bArr);
                if (iBitLength < length) {
                    bigInteger7 = bigInteger7.shiftRight(length - iBitLength);
                }
                BigInteger bigInteger8 = InterfaceC5995a.f26860y0;
                if (bigInteger.compareTo(bigInteger8) >= 0 && bigInteger.compareTo(bigInteger6) < 0 && bigInteger2.compareTo(bigInteger8) >= 0 && bigInteger2.compareTo(bigInteger6) < 0) {
                    BigInteger bigIntegerM2612j2 = AbstractC1062b.m2612j(bigInteger6, bigInteger2);
                    AbstractC6013p abstractC6013pM13711J = AbstractC5996a0.m13711J(c1384s.f5642c, bigInteger7.multiply(bigIntegerM2612j2).mod(bigInteger6), ((C1402y) ((AbstractC1393v) this.f179c)).f5684c, bigInteger.multiply(bigIntegerM2612j2).mod(bigInteger6));
                    if (!abstractC6013pM13711J.m13813l()) {
                        AbstractC6005h abstractC6005h = abstractC6013pM13711J.f26911a;
                        if (abstractC6005h != null && (bigInteger3 = abstractC6005h.f26894e) != null && bigInteger3.compareTo(InterfaceC5995a.f26858C0) <= 0) {
                            int i11 = abstractC6005h.f26895f;
                            if (i11 == 1) {
                                abstractC5996a0M13811j = abstractC6013pM13711J.m13811j();
                            } else if (i11 == 2 || i11 == 3 || i11 == 4) {
                                abstractC5996a0M13811j = abstractC6013pM13711J.m13811j().mo13724F();
                            } else if (i11 == 6 || i11 == 7) {
                                abstractC5996a0M13811j = abstractC6013pM13711J.m13811j();
                            } else {
                                abstractC5996a0M13811j = null;
                            }
                            if (abstractC5996a0M13811j != null && !abstractC5996a0M13811j.mo13740t()) {
                                AbstractC5996a0 abstractC5996a0 = abstractC6013pM13711J.f26912b;
                                while (abstractC6005h.mo13749o(bigInteger)) {
                                    if (abstractC6005h.mo13760j(bigInteger).mo13744x(abstractC5996a0M13811j).equals(abstractC5996a0)) {
                                        return true;
                                    }
                                    bigInteger = bigInteger.add(bigInteger6);
                                }
                            }
                        }
                        AbstractC6013p abstractC6013pM13816p = abstractC6013pM13711J.m13816p();
                        abstractC6013pM13816p.m13806b();
                        return abstractC6013pM13816p.f26912b.mo13729L().mod(bigInteger6).equals(bigInteger);
                    }
                }
                return false;
        }
    }

    @Override // h00.InterfaceC5256p
    public BigInteger getOrder() {
        int i11 = this.f177a;
        Object obj = this.f179c;
        switch (i11) {
            case 16:
                return ((C1372o) ((AbstractC0084a) obj).f220b).f5584b;
            default:
                return ((AbstractC1393v) obj).f5659b.f5643d;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m215i(int i11, byte[] bArr) {
        int i12;
        int i13;
        int i14;
        int[] iArr = (int[]) this.f178b;
        ((C4561e) this.f180d).getClass();
        byte[] bArr2 = new byte[136];
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, i11, bArr);
        c6489h0.mo14405r(0, 136, bArr2);
        long j11 = 0;
        int i15 = 0;
        while (true) {
            i12 = 8;
            if (i15 >= 8) {
                break;
            }
            j11 |= ((long) (bArr2[i15] & 255)) << (i15 * 8);
            i15++;
        }
        for (int i16 = 0; i16 < 256; i16++) {
            iArr[i16] = 0;
        }
        int i17 = 256 - ((C5272a) this.f179c).f24475i;
        while (i17 < 256) {
            while (true) {
                if (i12 >= 136) {
                    c6489h0.mo14405r(0, 136, bArr2);
                    i12 = 0;
                }
                i13 = i12 + 1;
                i14 = bArr2[i12] & 255;
                if (i14 <= i17) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i17] = iArr[i14];
            iArr[i14] = (int) (1 - ((j11 & 1) * 2));
            j11 >>= 1;
            i17++;
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m216j() {
        ((ArrayList) this.f179c).clear();
        this.f180d = this.f178b;
        ((C1433h0) this.f178b).m3158N();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0211  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v20, types: [lx.m0] */
    /* JADX INFO: renamed from: k */
    public AbstractC6977b0 m217k(C12124q c12124q, C6199a c6199a, AbstractC6977b0 abstractC6977b0) {
        C6993i0 c6993i0M15135D;
        C0726b0 c0726b0;
        C6993i0 c6993i0;
        AbstractC6977b0 abstractC6977b1;
        InterfaceC7001m0 interfaceC7001m0Mo13451s;
        InterfaceC7001m0 interfaceC7001m0;
        Iterator it;
        List list;
        C0726b0 c0726b1;
        int i11;
        Object c6989g0;
        Object obj;
        List listM15762v0;
        C0076d c0076d;
        InterfaceC7001m0 interfaceC7001m1;
        C12124q c12124q2;
        AbstractC7007p0 abstractC7007p0M14010a;
        InterfaceC9196f interfaceC9196fM17867b;
        EnumC6981c1 enumC6981c1Mo18457G;
        C0076d c0076d2 = this;
        C12124q c12124q3 = c12124q;
        C6199a c6199a2 = c6199a;
        EnumC7023x0 enumC7023x0 = c6199a2.f27542a;
        EnumC6200b enumC6200b = c6199a2.f27543b;
        boolean z9 = c6199a2.f27545d;
        C0726b0 c0726b2 = (C0726b0) c0076d2.f178b;
        C5480a c5480a = (C5480a) c0726b2.f3519b;
        if (abstractC6977b0 == null || (c6993i0M15135D = abstractC6977b0.mo15167a0()) == null) {
            c6993i0M15135D = AbstractC6979c.m15135D(new C5482c(c0726b2, c12124q3, false));
        }
        AbstractC12126s abstractC12126s = c12124q3.f46061b;
        if (abstractC12126s == null) {
            c12124q3.getClass();
            throw new UnsupportedOperationException("Type not found: " + c12124q3.f46060a);
        }
        int i12 = 0;
        if (abstractC12126s instanceof C12122o) {
            C12122o c12122o = (C12122o) abstractC12126s;
            abstractC6977b1 = null;
            C10470c c10470cM21550c = c12122o.m21550c();
            if (c10470cM21550c == null) {
                throw new AssertionError("Class type should have a FQ name: " + abstractC12126s);
            }
            if (z9 && c10470cM21550c.equals(AbstractC6202d.f27553a)) {
                C8045o c8045o = c5480a.f25245p;
                C8044n c8044n = c8045o.f34028c;
                KProperty property = C8045o.f34025e[0];
                c8044n.getClass();
                c6993i0 = c6993i0M15135D;
                AbstractC6405j.m14278f(property, "property");
                C10473f c10473fM19773e = C10473f.m19773e(AbstractC11723f9.m21015a(property.getName()));
                c0726b0 = c0726b2;
                InterfaceC9203i interfaceC9203iMo11798e = ((InterfaceC4354o) c8045o.f34027b.getValue()).mo11798e(c10473fM19773e, EnumC13187c.FROM_REFLECTION);
                InterfaceC9196f interfaceC9196f = interfaceC9203iMo11798e instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo11798e : null;
                interfaceC9196fM17867b = interfaceC9196f == null ? c8045o.f34026a.m2235U(new C10469b(AbstractC8047q.f34096i, c10473fM19773e), AbstractC7333p.m15779i(1)) : interfaceC9196f;
            } else {
                c0726b0 = c0726b2;
                c6993i0 = c6993i0M15135D;
                interfaceC9196fM17867b = C8709e.m17867b(c10470cM21550c, c5480a.f25244o.mo16225e());
                if (interfaceC9196fM17867b == null) {
                    interfaceC9196fM17867b = null;
                } else {
                    String str = C8708d.f36538a;
                    C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9196fM17867b);
                    HashMap map = C8708d.f36548k;
                    if (map.containsKey(c10471dM21572g)) {
                        if (enumC6200b == EnumC6200b.FLEXIBLE_LOWER_BOUND || enumC7023x0 == EnumC7023x0.SUPERTYPE) {
                            interfaceC9196fM17867b = C8709e.m17866a(interfaceC9196fM17867b);
                        } else {
                            InterfaceC6970d interfaceC6970d = (InterfaceC6970d) AbstractC7332o.m15730R(c12124q3.m21555c());
                            C12112e0 c12112e0 = interfaceC6970d instanceof C12112e0 ? (C12112e0) interfaceC6970d : null;
                            if (c12112e0 != null && c12112e0.m21547c() != null) {
                                Type[] upperBounds = c12112e0.f46046a.getUpperBounds();
                                AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
                                if (AbstractC6405j.m14274b(AbstractC7329l.m15706w(upperBounds), Object.class)) {
                                    C10471d c10471dM21572g2 = AbstractC12138e.m21572g(interfaceC9196fM17867b);
                                    String str2 = C8708d.f36538a;
                                    C10470c c10470c = (C10470c) map.get(c10471dM21572g2);
                                    if (c10470c == null) {
                                        throw new IllegalArgumentException("Given class " + interfaceC9196fM17867b + " is not a read-only collection");
                                    }
                                    InterfaceC9196f interfaceC9196fM17089j = AbstractC1226e.m2944e(interfaceC9196fM17867b).m17089j(c10470c);
                                    AbstractC6405j.m14277e(interfaceC9196fM17089j, "getBuiltInClassByFqName(...)");
                                    List parameters = interfaceC9196fM17089j.mo13451s().getParameters();
                                    AbstractC6405j.m14277e(parameters, "getParameters(...)");
                                    InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) AbstractC7332o.m15730R(parameters);
                                    if (interfaceC9224s0 != null && (enumC6981c1Mo18457G = interfaceC9224s0.mo18457G()) != null && enumC6981c1Mo18457G != EnumC6981c1.OUT_VARIANCE) {
                                        interfaceC9196fM17867b = C8709e.m17866a(interfaceC9196fM17867b);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (interfaceC9196fM17867b == null) {
                C0009b c0009b = c5480a.f25240k;
                c0009b.getClass();
                C0009b c0009b2 = (C0009b) c0009b.f33b;
                if (c0009b2 == null) {
                    AbstractC6405j.m14283k("resolver");
                    throw null;
                }
                interfaceC9196fM17867b = c0009b2.m29N(c12122o);
            }
            if (interfaceC9196fM17867b == null || (interfaceC7001m0Mo13451s = interfaceC9196fM17867b.mo13451s()) == null) {
                c12124q3.getClass();
                throw new UnsupportedOperationException("Type not found: " + c12124q3.f46060a);
            }
        } else {
            c0726b0 = c0726b2;
            c6993i0 = c6993i0M15135D;
            abstractC6977b1 = null;
            if (!(abstractC12126s instanceof C12108c0)) {
                throw new IllegalStateException("Unknown classifier kind: " + abstractC12126s);
            }
            InterfaceC9224s0 interfaceC9224s0Mo12495b = ((InterfaceC5484e) c0076d2.f179c).mo12495b((C12108c0) abstractC12126s);
            interfaceC7001m0Mo13451s = interfaceC9224s0Mo12495b != null ? interfaceC9224s0Mo12495b.mo13451s() : null;
        }
        if (interfaceC7001m0Mo13451s == null) {
            return abstractC6977b1;
        }
        boolean z11 = (enumC6200b == EnumC6200b.FLEXIBLE_LOWER_BOUND || z9 || enumC7023x0 == EnumC7023x0.SUPERTYPE) ? false : true;
        if (AbstractC6405j.m14274b(abstractC6977b0 != null ? abstractC6977b0.mo15168i0() : abstractC6977b1, interfaceC7001m0Mo13451s) && !c12124q3.m21556d() && z11) {
            return abstractC6977b0.mo14021u0(true);
        }
        boolean z12 = true;
        if (!c12124q3.m21556d()) {
            if (c12124q3.m21555c().isEmpty()) {
                List parameters2 = interfaceC7001m0Mo13451s.getParameters();
                AbstractC6405j.m14277e(parameters2, "getParameters(...)");
                if (parameters2.isEmpty()) {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
        }
        List<InterfaceC9224s0> parameters3 = interfaceC7001m0Mo13451s.getParameters();
        AbstractC6405j.m14277e(parameters3, "getParameters(...)");
        if (z12) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters3, 10));
            for (InterfaceC9224s0 interfaceC9224s1 : parameters3) {
                if (AbstractC11732g6.m21029g(interfaceC9224s1, abstractC6977b1, c6199a2.f27546e)) {
                    abstractC7007p0M14010a = AbstractC7027z0.m15236k(interfaceC9224s1, c6199a2);
                    c12124q2 = c12124q3;
                    interfaceC7001m1 = interfaceC7001m0Mo13451s;
                    c0076d = c0076d2;
                } else {
                    InterfaceC7001m0 interfaceC7001m2 = interfaceC7001m0Mo13451s;
                    c0076d = c0076d2;
                    interfaceC7001m1 = interfaceC7001m2;
                    c12124q2 = c12124q3;
                    abstractC7007p0M14010a = C6204f.m14010a(interfaceC9224s1, C6199a.m14008a(c6199a, null, c12124q2.m21556d(), null, null, 59), (C6455o) c0076d.f180d, new C7026z(c5480a.f25230a, new C6201c(c0076d2, interfaceC9224s1, c6199a, interfaceC7001m2, c12124q3)));
                }
                arrayList.add(abstractC7007p0M14010a);
                c6199a2 = c6199a;
                c0076d2 = c0076d;
                c12124q3 = c12124q2;
                interfaceC7001m0Mo13451s = interfaceC7001m1;
                abstractC6977b1 = null;
            }
            interfaceC7001m0 = interfaceC7001m0Mo13451s;
            listM15762v0 = arrayList;
        } else {
            interfaceC7001m0 = interfaceC7001m0Mo13451s;
            if (parameters3.size() != c12124q3.m21555c().size()) {
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(parameters3, 10));
                for (InterfaceC9224s0 interfaceC9224s2 : parameters3) {
                    EnumC7693k enumC7693k = EnumC7693k.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
                    String strM19776b = interfaceC9224s2.getName().m19776b();
                    AbstractC6405j.m14277e(strM19776b, "asString(...)");
                    arrayList2.add(new C6989g0(C7694l.m16251c(enumC7693k, strM19776b)));
                }
                listM15762v0 = AbstractC7332o.m15762v0(arrayList2);
            } else {
                C7331n c7331nM15713B0 = AbstractC7332o.m15713B0(c12124q3.m21555c());
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(c7331nM15713B0, 10));
                Iterator it2 = c7331nM15713B0.iterator();
                while (true) {
                    C7311a0 c7311a0 = (C7311a0) it2;
                    if (c7311a0.f30896b.hasNext()) {
                        C7343z c7343z = (C7343z) c7311a0.next();
                        int i13 = c7343z.f30924a;
                        InterfaceC6970d interfaceC6970d2 = (InterfaceC6970d) c7343z.f30925b;
                        parameters3.size();
                        InterfaceC9224s0 interfaceC9224s3 = (InterfaceC9224s0) parameters3.get(i13);
                        C6199a c6199aM20503a = AbstractC11208nc.m20503a(EnumC7023x0.COMMON, i12, null, 7);
                        AbstractC6405j.m14275c(interfaceC9224s3);
                        if (interfaceC6970d2 instanceof C12112e0) {
                            C12112e0 c12112e1 = (C12112e0) interfaceC6970d2;
                            AbstractC12106b0 abstractC12106b0M21547c = c12112e1.m21547c();
                            Type[] upperBounds2 = c12112e1.f46046a.getUpperBounds();
                            AbstractC6405j.m14277e(upperBounds2, "getUpperBounds(...)");
                            EnumC6981c1 enumC6981c1 = !AbstractC6405j.m14274b(AbstractC7329l.m15706w(upperBounds2), Object.class) ? EnumC6981c1.OUT_VARIANCE : EnumC6981c1.IN_VARIANCE;
                            if (abstractC12106b0M21547c == null || !(interfaceC9224s3.mo18457G() == EnumC6981c1.INVARIANT || enumC6981c1 == interfaceC9224s3.mo18457G())) {
                                it = it2;
                                list = parameters3;
                                c0726b1 = c0726b0;
                                i11 = 0;
                                c6989g0 = AbstractC7027z0.m15236k(interfaceC9224s3, c6199aM20503a);
                            } else {
                                if (c12112e1.m21547c() == null) {
                                    throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
                                }
                                c0726b1 = c0726b0;
                                Iterator it3 = new C5482c(c0726b1, c12112e1, false).iterator();
                                while (true) {
                                    C11557e c11557e = (C11557e) it3;
                                    if (!c11557e.hasNext()) {
                                        it = it2;
                                        list = parameters3;
                                        obj = null;
                                        break;
                                    }
                                    Object next = c11557e.next();
                                    InterfaceC9536b interfaceC9536b = (InterfaceC9536b) next;
                                    C10470c[] c10470cArr = AbstractC4331r.f21628b;
                                    it = it2;
                                    int length = c10470cArr.length;
                                    list = parameters3;
                                    int i14 = 0;
                                    while (i14 < length) {
                                        int i15 = length;
                                        int i16 = i14;
                                        if (AbstractC6405j.m14274b(interfaceC9536b.mo12356a(), c10470cArr[i14])) {
                                            obj = next;
                                            break;
                                        }
                                        i14 = i16 + 1;
                                        length = i15;
                                    }
                                    it2 = it;
                                    parameters3 = list;
                                }
                                InterfaceC9536b interfaceC9536b2 = (InterfaceC9536b) obj;
                                i11 = 0;
                                AbstractC7022x abstractC7022xM203J = c0076d2.m203J(abstractC12106b0M21547c, AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, null, 7));
                                if (interfaceC9536b2 != null) {
                                    ArrayList arrayListM15743e0 = AbstractC7332o.m15743e0(abstractC7022xM203J.getAnnotations(), interfaceC9536b2);
                                    abstractC7022xM203J = AbstractC11732g6.m21031i(abstractC7022xM203J, arrayListM15743e0.isEmpty() ? C9541g.f39176a : new C9543i(i11, arrayListM15743e0));
                                }
                                c6989g0 = AbstractC11732g6.m21025c(abstractC7022xM203J, enumC6981c1, interfaceC9224s3);
                            }
                        } else {
                            it = it2;
                            list = parameters3;
                            c0726b1 = c0726b0;
                            i11 = 0;
                            c6989g0 = new C6989g0(c0076d2.m203J(interfaceC6970d2, c6199aM20503a), EnumC6981c1.INVARIANT);
                        }
                        arrayList3.add(c6989g0);
                        it2 = it;
                        parameters3 = list;
                        c0726b0 = c0726b1;
                        i12 = i11;
                    } else {
                        listM15762v0 = AbstractC7332o.m15762v0(arrayList3);
                    }
                }
            }
        }
        return AbstractC6979c.m15159u(listM15762v0, c6993i0, interfaceC7001m0, z11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0107, code lost:
    
        if (r12 == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, vs.j] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [a3.d] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [vs.j] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v9, types: [my.d] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [a3.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [a3.d] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r9v0, types: [a3.d] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v5, types: [a3.d] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m218l(C10795j c10795j, C5720h c5720h, AbstractC9529c abstractC9529c) throws Throwable {
        C5717e c5717e;
        ?? r5;
        Function1 function1;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        Function1 function2;
        if (abstractC9529c instanceof C5717e) {
            c5717e = (C5717e) abstractC9529c;
            int i11 = c5717e.f25916Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5717e.f25916Q = i11 - Integer.MIN_VALUE;
            } else {
                c5717e = new C5717e(this, abstractC9529c);
            }
        } else {
            c5717e = new C5717e(this, abstractC9529c);
        }
        Object objM21873a = c5717e.f25914L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5717e.f25916Q;
        try {
            try {
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objM21873a);
                    C7420h c7420h = (C7420h) this.f179c;
                    c5717e.f25917e = this;
                    c5717e.f25918f = c10795j;
                    c5717e.f25919s = c5720h;
                    c5717e.f25916Q = 1;
                    this = this;
                    r11 = c10795j;
                    function1 = c5720h;
                    if (c7420h.m15946b(c5717e) != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i12 != 1) {
                    if (i12 == 2) {
                        InterfaceC7416d interfaceC7416d = c5717e.f25913H;
                        Function1 function3 = c5717e.f25919s;
                        C10795j c10795j2 = (C10795j) c5717e.f25918f;
                        r5 = c5717e.f25917e;
                        try {
                            AbstractC11267qe.m20542b(objM21873a);
                            r15 = c10795j2;
                            function2 = function3;
                            r13 = r5;
                            r14 = interfaceC7416d;
                            C10404d c10404d = (C10404d) r13.f178b;
                            AbstractC7250e c10801p = new C10801p(new HashMap(new HashMap()));
                            HashMap map = new HashMap(c10801p.f30712a);
                            AbstractC7250e c10802q = new C10802q(map);
                            c10801p.mo15598a(c10801p);
                            c5717e.f25917e = r13;
                            c5717e.f25918f = r14;
                            c5717e.f25919s = null;
                            c5717e.f25913H = null;
                            c5717e.f25916Q = 3;
                            HashMap map2 = new HashMap(map);
                            AbstractC7250e c10802q2 = new C10802q(map2);
                            c10802q.mo15598a(c10802q);
                            C10803r c10803r = new C10803r(new HashMap(map2));
                            c10803r.f43104b = true;
                            c10803r.f43105c = -1;
                            c10803r.f43106d = Long.MAX_VALUE;
                            c10802q2.mo15598a(c10802q2);
                            function2.invoke(c10803r);
                            objM21873a = AbstractC12343cb.m21873a(c10404d, r15, c10803r, c5717e);
                            this = r14;
                            c10795j = r13;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C7420h) r5.f179c).m15948e();
                            throw th;
                        }
                    } else {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC7416d interfaceC7416d2 = (InterfaceC7416d) c5717e.f25918f;
                        C0076d c0076d = c5717e.f25917e;
                        AbstractC11267qe.m20542b(objM21873a);
                        this = interfaceC7416d2;
                        c10795j = c0076d;
                    }
                    return (InterfaceC10798m) objM21873a;
                }
                Function1 function4 = c5717e.f25919s;
                C10795j c10795j3 = (C10795j) c5717e.f25918f;
                C0076d c0076d2 = c5717e.f25917e;
                AbstractC11267qe.m20542b(objM21873a);
                r12 = c0076d2;
                r11 = c10795j3;
                function1 = function4;
                int i13 = 4;
                ?? r16 = (InterfaceC7416d) ((C4297a) r12.f180d).f21561a.computeIfAbsent(r11, new C2885a(i13, new C1298q0(new C5718f(0))));
                c5717e.f25917e = r12;
                c5717e.f25918f = r11;
                c5717e.f25919s = function1;
                c5717e.f25913H = r16;
                c5717e.f25916Q = 2;
                if (((C7419g) r16).m15946b(c5717e) != enumC9174a) {
                    ?? r17 = r11;
                    r13 = r12;
                    r14 = r16;
                    r15 = r17;
                    function2 = function1;
                    C10404d c10404d2 = (C10404d) r13.f178b;
                    AbstractC7250e c10801p2 = new C10801p(new HashMap(new HashMap()));
                    HashMap map3 = new HashMap(c10801p2.f30712a);
                    AbstractC7250e c10802q3 = new C10802q(map3);
                    c10801p2.mo15598a(c10801p2);
                    c5717e.f25917e = r13;
                    c5717e.f25918f = r14;
                    c5717e.f25919s = null;
                    c5717e.f25913H = null;
                    c5717e.f25916Q = 3;
                    HashMap map4 = new HashMap(map3);
                    AbstractC7250e c10802q4 = new C10802q(map4);
                    c10802q3.mo15598a(c10802q3);
                    C10803r c10803r2 = new C10803r(new HashMap(map4));
                    c10803r2.f43104b = true;
                    c10803r2.f43105c = -1;
                    c10803r2.f43106d = Long.MAX_VALUE;
                    c10802q4.mo15598a(c10802q4);
                    function2.invoke(c10803r2);
                    objM21873a = AbstractC12343cb.m21873a(c10404d2, r15, c10803r2, c5717e);
                    this = r14;
                    c10795j = r13;
                }
                return enumC9174a;
            } catch (Throwable th3) {
                r5 = r12;
                th = th3;
                ((C7420h) r5.f179c).m15948e();
                throw th;
            }
        } catch (Throwable th4) {
            try {
                ((C7419g) this).m15948e();
                throw th4;
            } catch (Throwable th5) {
                th = th5;
                r5 = c10795j;
                ((C7420h) r5.f179c).m15948e();
                throw th;
            }
        }
    }

    @Override // p139f5.InterfaceC4608u
    /* JADX INFO: renamed from: m */
    public void mo219m(InterfaceC4584i interfaceC4584i, int i11) {
        BinderC4591l0 binderC4591l0 = ((C4610v) this.f180d).f22696c;
        String str = (String) this.f178b;
        Bundle bundleM12030b = ((C4593m0) this.f179c).m12030b();
        C4580g c4580g = (C4580g) interfaceC4584i;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(binderC4591l0);
            parcelObtain.writeInt(i11);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(0);
            parcelObtain.writeInt(1);
            AbstractC10163j8.m19415a(parcelObtain, bundleM12030b);
            c4580g.f22557g.transact(4005, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m220n(Object obj) {
        ((ArrayList) this.f179c).add(this.f180d);
        this.f180d = obj;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC4524c m221o(InterfaceC4167a interfaceC4167a) {
        switch (this.f177a) {
            case 11:
                C11592b c11592b = (C11592b) this.f178b;
                byte[] bArr = (byte[]) this.f180d;
                byte[] bArr2 = (byte[]) this.f179c;
                C4522a c4522a = new C4522a();
                Hashtable hashtable = AbstractC4525d.f22197a;
                String strMo308b = c11592b.mo308b();
                if (256 > ((Integer) AbstractC4525d.f22197a.get(strMo308b.substring(0, strMo308b.indexOf("/")))).intValue()) {
                    throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
                }
                if (interfaceC4167a.mo11569c() < 256) {
                    throw new IllegalArgumentException("Not enough entropy for security strength required");
                }
                c4522a.f22182a = 256;
                c4522a.f22186e = interfaceC4167a;
                c4522a.f22187f = c11592b;
                byte[] bArrM2653n = AbstractC1064d.m2653n(c4522a.m11940d(), bArr2, bArr);
                int i11 = c11592b.f44851b;
                c4522a.f22184c = new byte[i11];
                byte[] bArr3 = new byte[i11];
                c4522a.f22185d = bArr3;
                Arrays.fill(bArr3, (byte) 1);
                c4522a.m11943g(bArrM2653n, (byte) 0);
                if (bArrM2653n != null) {
                    c4522a.m11943g(bArrM2653n, (byte) 1);
                }
                c4522a.f22183b = 1L;
                return c4522a;
            default:
                C6485f0 c6485f0 = (C6485f0) this.f178b;
                byte[] bArr4 = (byte[]) this.f180d;
                byte[] bArr5 = (byte[]) this.f179c;
                C4523b c4523b = new C4523b();
                if (256 > ((Integer) AbstractC4525d.f22197a.get("SHA-512")).intValue()) {
                    throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
                }
                if (interfaceC4167a.mo11569c() < 256) {
                    throw new IllegalArgumentException("Not enough entropy for security strength required");
                }
                c4523b.f22190a = c6485f0;
                c4523b.f22194e = interfaceC4167a;
                c4523b.f22195f = 256;
                int iIntValue = ((Integer) C4523b.f22189i.get("SHA-512")).intValue();
                c4523b.f22196g = iIntValue;
                byte[] bArrMo11568b = interfaceC4167a.mo11568b();
                if (bArrMo11568b.length < (256 + 7) / 8) {
                    throw new IllegalStateException("Insufficient entropy provided by entropy source");
                }
                byte[] bArrM11946a = AbstractC4525d.m11946a(c6485f0, AbstractC1064d.m2653n(bArrMo11568b, bArr5, bArr4), iIntValue);
                c4523b.f22191b = bArrM11946a;
                byte[] bArr6 = new byte[bArrM11946a.length + 1];
                System.arraycopy(bArrM11946a, 0, bArr6, 1, bArrM11946a.length);
                c4523b.f22192c = AbstractC4525d.m11946a(c6485f0, bArr6, iIntValue);
                c4523b.f22193d = 1L;
                return c4523b;
        }
    }

    /* JADX INFO: renamed from: p */
    public Object m222p() {
        return this.f180d;
    }

    /* JADX INFO: renamed from: q */
    public Method m223q(Class cls) {
        Class cls2;
        Method methodM197r = m197r(cls, (String) this.f179c, (Class[]) this.f180d);
        if (methodM197r == null || (cls2 = (Class) this.f178b) == null || cls2.isAssignableFrom(methodM197r.getReturnType())) {
            return methodM197r;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public Object m224s(SSLSocket sSLSocket, Object... objArr) {
        Method methodM223q = m223q(sSLSocket.getClass());
        if (methodM223q == null) {
            throw new AssertionError("Method " + ((String) this.f179c) + " not supported for object " + sSLSocket);
        }
        try {
            return methodM223q.invoke(sSLSocket, objArr);
        } catch (IllegalAccessException e2) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodM223q);
            assertionError.initCause(e2);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m225t(SSLSocket sSLSocket, Object... objArr) {
        try {
            Method methodM223q = m223q(sSLSocket.getClass());
            if (methodM223q == null) {
                return;
            }
            try {
                methodM223q.invoke(sSLSocket, objArr);
            } catch (IllegalAccessException unused) {
            }
        } catch (InvocationTargetException e2) {
            Throwable targetException = e2.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public String toString() {
        switch (this.f177a) {
            case 13:
                StringBuilder sb2 = new StringBuilder("[");
                int i11 = 0;
                while (true) {
                    int[] iArr = (int[]) this.f178b;
                    if (i11 >= iArr.length) {
                        sb2.append("]");
                        return sb2.toString();
                    }
                    sb2.append(iArr[i11]);
                    if (i11 != ((int[]) this.f178b).length - 1) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    i11++;
                }
                break;
            case 19:
                int[] iArr2 = (int[]) this.f178b;
                StringBuilder sb3 = new StringBuilder("[");
                for (int i12 = 0; i12 < iArr2.length; i12++) {
                    sb3.append(iArr2[i12]);
                    if (i12 != iArr2.length - 1) {
                        sb3.append(ArcCommonLog.TAG_COMMA);
                    }
                }
                sb3.append("]");
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public Object m226u(SSLSocket sSLSocket, Object... objArr) {
        try {
            return m224s(sSLSocket, objArr);
        } catch (InvocationTargetException e2) {
            Throwable targetException = e2.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m227v(int i11, C1522h c1522h, C4543i c4543i) {
        C3827b c3827b = (C3827b) this.f179c;
        EnumC1521g[] enumC1521gArr = c1522h.f6144S;
        int[] iArr = c1522h.f6186t;
        c3827b.f20317a = enumC1521gArr[0];
        c3827b.f20318b = enumC1521gArr[1];
        c3827b.f20319c = c1522h.m3390o();
        c3827b.f20320d = c1522h.m3386i();
        c3827b.f20325i = false;
        c3827b.f20326j = i11;
        EnumC1521g enumC1521g = c3827b.f20317a;
        EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
        boolean z9 = enumC1521g == enumC1521g2;
        boolean z11 = c3827b.f20318b == enumC1521g2;
        boolean z12 = z9 && c1522h.f6148W > 0.0f;
        boolean z13 = z11 && c1522h.f6148W > 0.0f;
        if (z12 && iArr[0] == 4) {
            c3827b.f20317a = EnumC1521g.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            c3827b.f20318b = EnumC1521g.FIXED;
        }
        c4543i.m11972b(c1522h, c3827b);
        c1522h.m3377K(c3827b.f20321e);
        c1522h.m3374H(c3827b.f20322f);
        c1522h.f6130E = c3827b.f20324h;
        int i12 = c3827b.f20323g;
        c1522h.f6153a0 = i12;
        c1522h.f6130E = i12 > 0;
        c3827b.f20326j = 0;
        return c3827b.f20325i;
    }

    /* JADX INFO: renamed from: w */
    public void m228w() {
        InterfaceC1464r1 interfaceC1464r1 = ((C1433h0) this.f178b).f5742L;
        if (interfaceC1464r1 != null) {
            ((C3790r) interfaceC1464r1).m11139q();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m229x(Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f179c).iterator();
        while (it.hasNext()) {
            ((C0509x0) it.next()).f2091a.m1325t(menu);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m230y(int i11, byte[] bArr) {
        switch (this.f177a) {
            case 13:
                byte[] bArr2 = new byte[8];
                int i12 = ((C4543i) this.f179c).f22292d;
                if (i12 != 2) {
                    if (i12 != 4) {
                        throw new RuntimeException("Eta needs to be 2 or 4!");
                    }
                    for (int i13 = 0; i13 < 128; i13++) {
                        int i14 = i13 * 2;
                        int[] iArr = (int[]) this.f178b;
                        byte b9 = (byte) (i12 - iArr[i14]);
                        bArr2[0] = b9;
                        byte b11 = (byte) (i12 - iArr[i14 + 1]);
                        bArr2[1] = b11;
                        bArr[i11 + i13] = (byte) ((b11 << 4) | b9);
                    }
                    return;
                }
                for (int i15 = 0; i15 < 32; i15++) {
                    int i16 = i15 * 8;
                    int[] iArr2 = (int[]) this.f178b;
                    byte b12 = (byte) (i12 - iArr2[i16]);
                    bArr2[0] = b12;
                    byte b13 = (byte) (i12 - iArr2[i16 + 1]);
                    bArr2[1] = b13;
                    byte b14 = (byte) (i12 - iArr2[i16 + 2]);
                    bArr2[2] = b14;
                    bArr2[3] = (byte) (i12 - iArr2[i16 + 3]);
                    bArr2[4] = (byte) (i12 - iArr2[i16 + 4]);
                    bArr2[5] = (byte) (i12 - iArr2[i16 + 5]);
                    bArr2[6] = (byte) (i12 - iArr2[i16 + 6]);
                    bArr2[7] = (byte) (i12 - iArr2[i16 + 7]);
                    int i17 = (i15 * 3) + i11;
                    bArr[i17] = (byte) ((b13 << 3) | b12 | (b14 << 6));
                    bArr[i17 + 1] = (byte) ((bArr2[2] >> 2) | (bArr2[3] << 1) | (bArr2[4] << 4) | (bArr2[5] << 7));
                    bArr[i17 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
                }
                return;
            default:
                int[] iArr3 = (int[]) this.f178b;
                int i18 = ((C5272a) this.f179c).f24474h;
                byte[] bArr3 = new byte[8];
                if (i18 != 2) {
                    if (i18 != 4) {
                        throw new RuntimeException("Eta needs to be 2 or 4!");
                    }
                    for (int i19 = 0; i19 < 128; i19++) {
                        int i21 = i19 * 2;
                        byte b15 = (byte) (i18 - iArr3[i21]);
                        bArr3[0] = b15;
                        byte b16 = (byte) (i18 - iArr3[i21 + 1]);
                        bArr3[1] = b16;
                        bArr[i11 + i19] = (byte) ((b16 << 4) | b15);
                    }
                    return;
                }
                for (int i22 = 0; i22 < 32; i22++) {
                    int i23 = i22 * 8;
                    byte b17 = (byte) (i18 - iArr3[i23]);
                    bArr3[0] = b17;
                    byte b18 = (byte) (i18 - iArr3[i23 + 1]);
                    bArr3[1] = b18;
                    byte b19 = (byte) (i18 - iArr3[i23 + 2]);
                    bArr3[2] = b19;
                    bArr3[3] = (byte) (i18 - iArr3[i23 + 3]);
                    bArr3[4] = (byte) (i18 - iArr3[i23 + 4]);
                    bArr3[5] = (byte) (i18 - iArr3[i23 + 5]);
                    bArr3[6] = (byte) (i18 - iArr3[i23 + 6]);
                    bArr3[7] = (byte) (i18 - iArr3[i23 + 7]);
                    int i24 = (i22 * 3) + i11;
                    bArr[i24] = (byte) (b17 | (b18 << 3) | (b19 << 6));
                    bArr[i24 + 1] = (byte) ((bArr3[2] >> 2) | (bArr3[3] << 1) | (bArr3[4] << 4) | (bArr3[5] << 7));
                    bArr[i24 + 2] = (byte) ((bArr3[5] >> 1) | (bArr3[6] << 2) | (bArr3[7] << 5));
                }
                return;
        }
    }

    /* JADX INFO: renamed from: z */
    public void m231z(int i11, byte[] bArr) {
        switch (this.f177a) {
            case 13:
                int i12 = ((C4543i) this.f179c).f22292d;
                int i13 = 0;
                if (i12 == 2) {
                    while (i13 < 32) {
                        int i14 = (i13 * 3) + i11;
                        int i15 = i13 * 8;
                        byte b9 = bArr[i14];
                        int[] iArr = (int[]) this.f178b;
                        iArr[i15] = b9 & 7;
                        int i16 = i15 + 1;
                        int i17 = b9 & 255;
                        iArr[i16] = (i17 >> 3) & 7;
                        int i18 = i15 + 2;
                        int i19 = bArr[i14 + 1] & 255;
                        iArr[i18] = (i17 >> 6) | ((i19 << 2) & 7);
                        int i21 = i15 + 3;
                        iArr[i21] = (i19 >> 1) & 7;
                        int i22 = i15 + 4;
                        iArr[i22] = (i19 >> 4) & 7;
                        int i23 = i15 + 5;
                        int i24 = bArr[i14 + 2] & 255;
                        iArr[i23] = (i19 >> 7) | ((i24 << 1) & 7);
                        int i25 = i15 + 6;
                        iArr[i25] = (i24 >> 2) & 7;
                        int i26 = i15 + 7;
                        iArr[i26] = (i24 >> 5) & 7;
                        iArr[i15] = i12 - iArr[i15];
                        iArr[i16] = i12 - iArr[i16];
                        iArr[i18] = i12 - iArr[i18];
                        iArr[i21] = i12 - iArr[i21];
                        iArr[i22] = i12 - iArr[i22];
                        iArr[i23] = i12 - iArr[i23];
                        iArr[i25] = i12 - iArr[i25];
                        iArr[i26] = i12 - iArr[i26];
                        i13++;
                    }
                } else if (i12 == 4) {
                    while (i13 < 128) {
                        int i27 = i13 * 2;
                        byte b11 = bArr[i11 + i13];
                        int[] iArr2 = (int[]) this.f178b;
                        iArr2[i27] = b11 & 15;
                        int i28 = i27 + 1;
                        iArr2[i28] = (b11 & 255) >> 4;
                        iArr2[i27] = i12 - iArr2[i27];
                        iArr2[i28] = i12 - iArr2[i28];
                        i13++;
                    }
                }
                break;
            default:
                int[] iArr3 = (int[]) this.f178b;
                int i29 = ((C5272a) this.f179c).f24474h;
                int i31 = 0;
                if (i29 == 2) {
                    while (i31 < 32) {
                        int i32 = (i31 * 3) + i11;
                        int i33 = i31 * 8;
                        byte b12 = bArr[i32];
                        iArr3[i33] = b12 & 7;
                        int i34 = i33 + 1;
                        int i35 = b12 & 255;
                        iArr3[i34] = (i35 >> 3) & 7;
                        int i36 = i33 + 2;
                        int i37 = bArr[i32 + 1] & 255;
                        iArr3[i36] = (i35 >> 6) | ((i37 << 2) & 7);
                        int i38 = i33 + 3;
                        iArr3[i38] = (i37 >> 1) & 7;
                        int i39 = i33 + 4;
                        iArr3[i39] = (i37 >> 4) & 7;
                        int i41 = i33 + 5;
                        int i42 = bArr[i32 + 2] & 255;
                        iArr3[i41] = (i37 >> 7) | ((i42 << 1) & 7);
                        int i43 = i33 + 6;
                        iArr3[i43] = (i42 >> 2) & 7;
                        int i44 = i33 + 7;
                        iArr3[i44] = (i42 >> 5) & 7;
                        iArr3[i33] = i29 - iArr3[i33];
                        iArr3[i34] = i29 - iArr3[i34];
                        iArr3[i36] = i29 - iArr3[i36];
                        iArr3[i38] = i29 - iArr3[i38];
                        iArr3[i39] = i29 - iArr3[i39];
                        iArr3[i41] = i29 - iArr3[i41];
                        iArr3[i43] = i29 - iArr3[i43];
                        iArr3[i44] = i29 - iArr3[i44];
                        i31++;
                    }
                } else if (i29 == 4) {
                    while (i31 < 128) {
                        int i45 = i31 * 2;
                        byte b13 = bArr[i11 + i31];
                        iArr3[i45] = b13 & 15;
                        int i46 = i45 + 1;
                        iArr3[i46] = (b13 & 255) >> 4;
                        iArr3[i45] = i29 - iArr3[i45];
                        iArr3[i46] = i29 - iArr3[i46];
                        i31++;
                    }
                }
                break;
        }
    }

    public /* synthetic */ C0076d(C0726b0 c0726b0, int i11) {
        this.f177a = i11;
        this.f178b = c0726b0;
    }

    public C0076d(C4543i c4543i) {
        this.f177a = 13;
        this.f178b = new int[256];
        this.f179c = c4543i;
        C4561e c4561e = (C4561e) c4543i.f22296h;
        this.f180d = c4561e;
        c4561e.getClass();
    }

    public C0076d(C5272a c5272a) {
        this.f177a = 19;
        this.f178b = new int[256];
        this.f179c = c5272a;
        C4561e c4561e = c5272a.f24484r;
        this.f180d = c4561e;
        c4561e.getClass();
    }

    public /* synthetic */ C0076d(Object obj, Object obj2, Object obj3, int i11) {
        this.f177a = i11;
        this.f178b = obj;
        this.f179c = obj2;
        this.f180d = obj3;
    }

    public C0076d(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f177a = 21;
        byte[] bArr2 = new byte[i11];
        this.f178b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        this.f179c = new C5600b[i12];
        int i17 = i11;
        for (int i18 = 0; i18 != i12; i18++) {
            byte[] bArr3 = new byte[i11];
            System.arraycopy(bArr, i17, bArr3, 0, i11);
            i17 += i11;
            byte[][] bArr4 = new byte[i13][];
            for (int i19 = 0; i19 != i13; i19++) {
                byte[] bArr5 = new byte[i11];
                bArr4[i19] = bArr5;
                System.arraycopy(bArr, i17, bArr5, 0, i11);
                i17 += i11;
            }
            ((C5600b[]) this.f179c)[i18] = new C5600b(bArr3, bArr4);
        }
        this.f180d = new C5600b[i14];
        for (int i21 = 0; i21 != i14; i21++) {
            int i22 = i16 * i11;
            byte[] bArr6 = new byte[i22];
            System.arraycopy(bArr, i17, bArr6, 0, i22);
            i17 += i22;
            byte[][] bArr7 = new byte[i15][];
            for (int i23 = 0; i23 != i15; i23++) {
                byte[] bArr8 = new byte[i11];
                bArr7[i23] = bArr8;
                System.arraycopy(bArr, i17, bArr8, 0, i11);
                i17 += i11;
            }
            ((C5600b[]) this.f180d)[i21] = new C5600b(bArr6, bArr7);
        }
        if (i17 != bArr.length) {
            throw new IllegalArgumentException("signature wrong length");
        }
    }

    public C0076d(C10404d c10404d, int i11) {
        this.f177a = 24;
        this.f178b = c10404d;
        int i12 = AbstractC7421i.f31053a;
        this.f179c = new C7420h(i11);
        this.f180d = new C4297a();
    }

    public C0076d(C6407l c6407l, AbstractC0117d protoSet, EnumEntries entries, ArrayList arrayList) {
        this.f177a = 3;
        AbstractC6405j.m14278f(protoSet, "protoSet");
        AbstractC6405j.m14278f(entries, "entries");
        this.f178b = c6407l;
        this.f179c = protoSet;
        this.f180d = entries;
    }

    public C0076d(AbstractServiceC0575z abstractServiceC0575z) {
        this.f177a = 1;
        this.f178b = new C0573y(abstractServiceC0575z);
        this.f179c = new Handler();
    }

    public C0076d(C0726b0 c0726b0, InterfaceC5484e typeParameterResolver) {
        this.f177a = 29;
        AbstractC6405j.m14278f(typeParameterResolver, "typeParameterResolver");
        this.f178b = c0726b0;
        this.f179c = typeParameterResolver;
        this.f180d = new C6455o(new C6204f());
    }

    public C0076d(C7238b c7238b) {
        this.f177a = 27;
        C7522b c7522b = (C7522b) c7238b.f30697b;
        int iM16049g = c7522b.m16049g();
        this.f178b = new C6128e[iM16049g];
        this.f179c = new C6128e[iM16049g];
        this.f180d = new C6128e[iM16049g];
        int length = c7522b.f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            C7521a c7521a = (C7521a) c7522b.m17672d(i11);
            C7527g c7527g = c7521a.f31413b;
            int i12 = c7521a.f31412a;
            ((C6128e[]) this.f178b)[i12] = new C6128e(((AbstractC7526f) c7527g.m17672d(0)).f31428b);
            C7536p c7536p = c7527g.m16055g().f31428b;
            ((C6128e[]) this.f179c)[i12] = new C6128e(c7536p);
            ((C6128e[]) this.f180d)[i12] = new C6128e(c7536p);
        }
    }

    public C0076d(C7238b c7238b, int[] iArr, C0076d c0076d) {
        this.f177a = 28;
        if (iArr == null) {
            throw new NullPointerException("order == null");
        }
        if (c0076d != null) {
            this.f178b = c7238b;
            this.f179c = iArr;
            this.f180d = c0076d;
            return;
        }
        throw new NullPointerException("addresses == null");
    }

    public C0076d(Runnable runnable) {
        this.f177a = 10;
        this.f179c = new CopyOnWriteArrayList();
        this.f180d = new HashMap();
        this.f178b = runnable;
    }

    public C0076d(int i11) {
        this.f177a = i11;
        switch (i11) {
            case 16:
                this.f178b = new C5028m();
                break;
            case 17:
                this.f178b = new C5028m();
                break;
            case 22:
                this.f178b = new String[5][];
                this.f179c = new int[5][];
                this.f180d = new int[5][];
                break;
            default:
                this.f178b = new LinkedHashSet();
                this.f179c = new LinkedHashMap();
                this.f180d = AbstractC12151a.f46090a;
                break;
        }
    }

    public C0076d(Context context, LocationManager locationManager) {
        this.f177a = 25;
        this.f180d = new C5955o0();
        this.f178b = context;
        this.f179c = locationManager;
    }

    public C0076d(C1523i c1523i) {
        this.f177a = 9;
        this.f178b = new ArrayList();
        this.f179c = new C3827b();
        this.f180d = c1523i;
    }

    public C0076d(C6030g c6030g) {
        Bundle bundle;
        int i11;
        Bundle bundle2;
        int i12;
        this.f177a = 26;
        new ArrayList();
        this.f180d = new Bundle();
        this.f179c = c6030g;
        Context context = c6030g.f26952a;
        ArrayList arrayList = c6030g.f26955d;
        Notification.Builder builder = new Notification.Builder(context, c6030g.f26967p);
        this.f178b = builder;
        Notification notification = c6030g.f26969r;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c6030g.f26956e).setContentText(c6030g.f26957f).setContentInfo(null).setContentIntent(c6030g.f26958g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        builder.setLargeIcon((Icon) null);
        builder.setSubText(null).setUsesChronometer(false).setPriority(c6030g.f26959h);
        for (C6027d c6027d : c6030g.f26953b) {
            if (c6027d.f26944b == null && (i12 = c6027d.f26947e) != 0) {
                c6027d.f26944b = IconCompat.m817a(i12);
            }
            IconCompat iconCompat = c6027d.f26944b;
            boolean z9 = c6027d.f26945c;
            Bundle bundle3 = c6027d.f26943a;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat != null ? iconCompat.m819c() : null, c6027d.f26948f, c6027d.f26949g);
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z9);
            builder2.setAllowGeneratedReplies(z9);
            bundle2.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            builder2.setContextual(false);
            builder2.setAuthenticationRequired(false);
            bundle2.putBoolean("android.support.action.showsUserInterface", c6027d.f26946d);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f178b).addAction(builder2.build());
        }
        Bundle bundle4 = c6030g.f26966o;
        if (bundle4 != null) {
            ((Bundle) this.f180d).putAll(bundle4);
        }
        ((Notification.Builder) this.f178b).setShowWhen(c6030g.f26960i);
        ((Notification.Builder) this.f178b).setLocalOnly(c6030g.f26963l);
        ((Notification.Builder) this.f178b).setGroup(c6030g.f26962k);
        ((Notification.Builder) this.f178b).setSortKey(null);
        ((Notification.Builder) this.f178b).setGroupSummary(false);
        ((Notification.Builder) this.f178b).setCategory(c6030g.f26965n);
        ((Notification.Builder) this.f178b).setColor(0);
        ((Notification.Builder) this.f178b).setVisibility(0);
        ((Notification.Builder) this.f178b).setPublicVersion(null);
        ((Notification.Builder) this.f178b).setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = c6030g.f26971t;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((Notification.Builder) this.f178b).addPerson((String) it.next());
            }
        }
        if (arrayList.size() > 0) {
            if (c6030g.f26966o == null) {
                c6030g.f26966o = new Bundle();
            }
            Bundle bundle5 = c6030g.f26966o.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                String string = Integer.toString(i13);
                C6027d c6027d2 = (C6027d) arrayList.get(i13);
                Bundle bundle8 = new Bundle();
                if (c6027d2.f26944b == null && (i11 = c6027d2.f26947e) != 0) {
                    c6027d2.f26944b = IconCompat.m817a(i11);
                }
                IconCompat iconCompat2 = c6027d2.f26944b;
                Bundle bundle9 = c6027d2.f26943a;
                bundle8.putInt("icon", iconCompat2 != null ? iconCompat2.m818b() : 0);
                bundle8.putCharSequence("title", c6027d2.f26948f);
                bundle8.putParcelable("actionIntent", c6027d2.f26949g);
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", c6027d2.f26945c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c6027d2.f26946d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (c6030g.f26966o == null) {
                c6030g.f26966o = new Bundle();
            }
            c6030g.f26966o.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f180d).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i14 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f178b).setExtras(c6030g.f26966o);
        ((Notification.Builder) this.f178b).setRemoteInputHistory(null);
        ((Notification.Builder) this.f178b).setBadgeIconType(0);
        ((Notification.Builder) this.f178b).setSettingsText(null);
        ((Notification.Builder) this.f178b).setShortcutId(null);
        ((Notification.Builder) this.f178b).setTimeoutAfter(0L);
        ((Notification.Builder) this.f178b).setGroupAlertBehavior(0);
        if (c6030g.f26964m) {
            ((Notification.Builder) this.f178b).setColorized(false);
        }
        if (!TextUtils.isEmpty(c6030g.f26967p)) {
            ((Notification.Builder) this.f178b).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it2 = c6030g.f26954c.iterator();
        if (!it2.hasNext()) {
            ((Notification.Builder) this.f178b).setAllowSystemGeneratedContextualActions(c6030g.f26968q);
            ((Notification.Builder) this.f178b).setBubbleMetadata(null);
            if (i14 >= 36) {
                AbstractC6031h.m13850a((Notification.Builder) this.f178b);
            }
            if (c6030g.f26970s) {
                ((C6030g) this.f179c).getClass();
                ((Notification.Builder) this.f178b).setVibrate(null);
                ((Notification.Builder) this.f178b).setSound(null);
                int i15 = notification.defaults & (-4);
                notification.defaults = i15;
                ((Notification.Builder) this.f178b).setDefaults(i15);
                if (TextUtils.isEmpty(((C6030g) this.f179c).f26962k)) {
                    ((Notification.Builder) this.f178b).setGroup("silent");
                }
                ((Notification.Builder) this.f178b).setGroupAlertBehavior(1);
                return;
            }
            return;
        }
        throw AbstractC2834b.m8490g(it2);
    }

    public C0076d(C4610v c4610v, String str, C4593m0 c4593m0) {
        this.f177a = 14;
        this.f180d = c4610v;
        this.f178b = str;
        this.f179c = c4593m0;
    }

    public C0076d(C1433h0 c1433h0) {
        this.f177a = 5;
        this.f178b = c1433h0;
        this.f179c = new ArrayList();
        this.f180d = c1433h0;
    }

    public C0076d(C1757a4 c1757a4, String str, Class cls, Class cls2) {
        this.f177a = 7;
        this.f178b = c1757a4;
        this.f179c = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str, "Case"), new Class[0]);
        this.f180d = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Case"), new Class[0]);
        AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i(ExtensionConst.VALUE_SCS_OP_CLEAR, str), new Class[0]);
    }
}
