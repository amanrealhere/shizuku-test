package ac;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import bw.C1219i;
import c10.C1391u0;
import co.AbstractC1708a;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.imagetranslation.common.Config;
import g50.AbstractC5074d;
import g50.C5071a;
import h00.C5231c0;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import h00.InterfaceC5263v;
import io.grpc.okhttp.internal.EnumC5706l;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6023z;
import j20.InterfaceC6018u;
import j20.InterfaceC6019v;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.security.cert.PKIXBuilderParameters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import org.xmlpull.v1.XmlPullParserException;
import p088d9.C3973c;
import p143f9.C4679l;
import p180h0.C5206f;
import p192hc.C5395b;
import p200hv.C5479h;
import p206i0.C5554f;
import p206i0.C5558h;
import p206i0.InterfaceC5579t;
import p209i3.AbstractC5624a;
import p276l3.AbstractC6550b;
import p276l3.AbstractC6551c;
import p276l3.C6556h;
import p389q8.C8541b;
import p463ty.C9914m;
import p474u9.AbstractC10177l0;
import p474u9.C10108e8;
import p475ub.C10360u;
import p475ub.C10361v;
import p475ub.InterfaceC10364y;
import p476uc.C10367b;
import p476uc.InterfaceC10369d;
import p492v0.C10629d;
import p499v8.C10725d;
import p504vm.C10762a;
import p513vy.EnumC10856c0;
import p522w9.AbstractC10971b2;
import p522w9.C10967ah;
import p522w9.C11114ic;
import p522w9.C11234p0;
import p522w9.C11253q0;
import p522w9.C11272r0;
import p522w9.C11342uf;
import p524wc.C11439d;
import p524wc.C11440e;
import p544x8.InterfaceC11651b;
import p546xa.C11991n0;
import p578y9.AbstractC12580pf;
import p578y9.C12386f0;
import p578y9.C12404g0;
import p578y9.C12422h0;
import p578y9.C12472jf;
import p578y9.C12545ng;
import p578y9.C12702wb;
import p600z.AbstractC12930b0;
import p600z.C12954u;
import p609zb.C13075b;
import p609zb.C13077d;
import py.C8358k;
import py.InterfaceC8354g;
import y10.C12242o;

/* JADX INFO: renamed from: ac.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0222h implements InterfaceC5579t, InterfaceC6018u, InterfaceC5261t, InterfaceC10364y, InterfaceC11651b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f675a;

    /* JADX INFO: renamed from: b */
    public int f676b;

    /* JADX INFO: renamed from: c */
    public Object f677c;

    /* JADX INFO: renamed from: d */
    public Object f678d;

    public C0222h(byte b9, int i11) {
        this.f675a = i11;
        switch (i11) {
            case 5:
                this.f677c = new C10629d(new C5558h[16]);
                break;
            case 11:
                this.f678d = ByteBuffer.allocate(4);
                break;
            case 14:
                this.f677c = new Object[8];
                this.f676b = 0;
                break;
            default:
                this.f677c = new WeakHashMap();
                this.f678d = new BigInteger[8];
                this.f676b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m526a(int i11, byte[] bArr) {
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
    }

    /* JADX INFO: renamed from: i */
    public static C0222h m527i(Resources resources, int i11, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f11;
        float f12;
        int i12;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i11);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        int i13 = 9;
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListM14611b = AbstractC6551c.m14611b(resources, xml, attributeSetAsAttributeSet, theme);
                return new C0222h(obj, colorStateListM14611b, colorStateListM14611b.getDefaultColor(), i13);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayM14604g = AbstractC6550b.m14604g(resources, theme, attributeSetAsAttributeSet, AbstractC5624a.f25685e);
        float f13 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayM14604g.getFloat(8, 0.0f) : 0.0f;
        float f14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayM14604g.getFloat(9, 0.0f) : 0.0f;
        float f15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayM14604g.getFloat(10, 0.0f) : 0.0f;
        float f16 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayM14604g.getFloat(11, 0.0f) : 0.0f;
        float f17 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayM14604g.getFloat(3, 0.0f) : 0.0f;
        float f18 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayM14604g.getFloat(4, 0.0f) : 0.0f;
        int i14 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayM14604g.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayM14604g.getColor(0, 0) : 0;
        boolean z9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayM14604g.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayM14604g.getColor(1, 0) : 0;
        int i15 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayM14604g.getInt(6, 0) : 0;
        float f19 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayM14604g.getFloat(5, 0.0f) : 0.0f;
        typedArrayM14604g.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f21 = f19;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f11 = f14;
            if (next2 == 1) {
                f12 = f15;
                break;
            }
            int depth2 = xml.getDepth();
            f12 = f15;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayM14604g2 = AbstractC6550b.m14604g(resources, theme, attributeSetAsAttributeSet, AbstractC5624a.f25686f);
                boolean zHasValue = typedArrayM14604g2.hasValue(0);
                boolean zHasValue2 = typedArrayM14604g2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayM14604g2.getColor(0, 0);
                float f22 = typedArrayM14604g2.getFloat(1, 0.0f);
                typedArrayM14604g2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f22));
            }
            f14 = f11;
            f15 = f12;
        }
        C6556h c6556h = arrayList2.size() > 0 ? new C6556h(arrayList2, arrayList) : null;
        if (c6556h == null) {
            c6556h = z9 ? new C6556h(color, color2, color3) : new C6556h(color, color3);
        }
        if (i14 == 1) {
            i12 = 0;
            if (f21 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr = c6556h.f28698a;
            float[] fArr = c6556h.f28699b;
            if (i15 != 1) {
                tileMode = i15 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f17, f18, f21, iArr, fArr, tileMode);
        } else if (i14 != 2) {
            int[] iArr2 = c6556h.f28698a;
            float[] fArr2 = c6556h.f28699b;
            if (i15 != 1) {
                tileMode2 = i15 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            i12 = 0;
            radialGradient = new LinearGradient(f13, f11, f12, f16, iArr2, fArr2, tileMode2);
        } else {
            i12 = 0;
            radialGradient = new SweepGradient(f17, f18, c6556h.f28698a, c6556h.f28699b);
        }
        return new C0222h(radialGradient, null, i12, 9);
    }

    /* JADX INFO: renamed from: j */
    public static void m528j(C0222h c0222h, C5071a c5071a) {
        int length = ((int[]) c0222h.f678d).length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            ((int[]) c0222h.f678d)[i12] = i11;
            AbstractC5074d.m12542f(c0222h.f676b, (int[]) c0222h.f677c, i11, c5071a);
            i11 += Config.MAX_UPSCALE_LENGTH;
        }
    }

    /* JADX INFO: renamed from: q */
    public static C0222h m529q(String str) {
        AbstractC12580pf.m22108e(!str.isEmpty(), "The separator may not be the empty string.");
        if (str.length() != 1) {
            return new C0222h(new C11991n0(2, str));
        }
        return new C0222h(new C11991n0(3, new C13075b(str.charAt(0))));
    }

    /* JADX INFO: renamed from: r */
    public static C0222h m530r(String str) throws ProtocolException {
        EnumC5706l enumC5706l;
        int i11;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i11 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                enumC5706l = EnumC5706l.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                enumC5706l = EnumC5706l.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            enumC5706l = EnumC5706l.HTTP_1_0;
            i11 = 4;
        }
        int i12 = i11 + 3;
        if (str.length() < i12) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i13 = Integer.parseInt(str.substring(i11, i12));
            if (str.length() <= i12) {
                strSubstring = "";
            } else {
                if (str.charAt(i12) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i11 + 4);
            }
            return new C0222h(enumC5706l, i13, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m531b(BigInteger bigInteger) {
        ((WeakHashMap) this.f677c).put(bigInteger, Boolean.TRUE);
        BigInteger[] bigIntegerArr = (BigInteger[]) this.f678d;
        int i11 = this.f676b;
        bigIntegerArr[i11] = bigInteger;
        this.f676b = (i11 + 1) % bigIntegerArr.length;
    }

    @Override // p475ub.InterfaceC10364y
    /* JADX INFO: renamed from: c */
    public void mo532c(OutputStream outputStream) throws IOException {
        Logger logger = (Logger) this.f678d;
        Level level = Level.CONFIG;
        C10361v c10361v = new C10361v(outputStream, logger, this.f676b);
        C10360u c10360u = c10361v.f41537a;
        try {
            ((InterfaceC10364y) this.f677c).mo532c(c10361v);
            c10360u.close();
            outputStream.flush();
        } catch (Throwable th2) {
            c10360u.close();
            throw th2;
        }
    }

    @Override // p206i0.InterfaceC5579t
    /* JADX INFO: renamed from: d */
    public int mo533d(Object obj) {
        C12954u c12954u = (C12954u) this.f678d;
        int iM22476c = c12954u.m22476c(obj);
        if (iM22476c >= 0) {
            return c12954u.f47909c[iM22476c];
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public C0236v m534e(boolean z9) {
        C0221g c0221g;
        C0221g c0221g2;
        if (z9 && (c0221g2 = (C0221g) this.f678d) != null) {
            throw c0221g2.m525a();
        }
        C0236v c0236vM557b = C0236v.m557b(this.f676b, (Object[]) this.f677c, this);
        if (!z9 || (c0221g = (C0221g) this.f678d) == null) {
            return c0236vM557b;
        }
        throw c0221g.m525a();
    }

    @Override // p544x8.InterfaceC11651b
    public Object execute() {
        C1219i c1219i = (C1219i) this.f677c;
        ((C10725d) c1219i.f5122e).m20065g((C8541b) this.f678d, this.f676b + 1, false);
        return null;
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: f */
    public void mo535f(InterfaceC5262u interfaceC5262u) {
        if (!(interfaceC5262u instanceof C1391u0)) {
            throw new IllegalArgumentException("MGF parameters required for MGF1Generator");
        }
        this.f678d = ((C1391u0) interfaceC5262u).f5657a;
    }

    /* JADX INFO: renamed from: g */
    public void m536g(int i11) {
        if (i11 < 0 || i11 >= this.f676b) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Index ", ", size ");
            sbM19444j.append(this.f676b);
            throw new IndexOutOfBoundsException(sbM19444j.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: h */
    public int mo537h(int i11, byte[] bArr) {
        int i12 = this.f676b;
        ?? r1 = this.f677c;
        if (bArr.length - i11 < 0) {
            throw new C5231c0("output buffer too small");
        }
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[4];
        r1.reset();
        int i13 = 0;
        if (i11 > i12) {
            do {
                m526a(i13, bArr3);
                byte[] bArr4 = (byte[]) this.f678d;
                r1.mo11227e(0, bArr4.length, bArr4);
                r1.mo11227e(0, 4, bArr3);
                r1.mo11225c(0, bArr2);
                System.arraycopy(bArr2, 0, bArr, i13 * i12, i12);
                i13++;
            } while (i13 < i11 / i12);
        }
        int i14 = i12 * i13;
        if (i14 < i11) {
            m526a(i13, bArr3);
            byte[] bArr5 = (byte[]) this.f678d;
            r1.mo11227e(0, bArr5.length, bArr5);
            r1.mo11227e(0, 4, bArr3);
            r1.mo11225c(0, bArr2);
            System.arraycopy(bArr2, 0, bArr, i14, i11 - i14);
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0103 A[PHI: r14
      0x0103: PHI (r14v6 j20.p) = (r14v4 j20.p), (r14v9 j20.p), (r14v9 j20.p), (r14v9 j20.p), (r14v9 j20.p) binds: [B:44:0x00a7, B:46:0x00b3, B:48:0x00bf, B:50:0x00cb, B:56:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        AbstractC6013p abstractC6013pMo13793y;
        AbstractC6013p[] abstractC6013pArr;
        AbstractC6013p[] abstractC6013pArr2;
        int length;
        int i11;
        AbstractC6013p abstractC6013pMo13758e;
        int i12;
        AbstractC6013p[] abstractC6013pArr3;
        AbstractC6013p[] abstractC6013pArr4;
        AbstractC5996a0 abstractC5996a0M13811j = null;
        C6023z c6023z = interfaceC6019v instanceof C6023z ? (C6023z) interfaceC6019v : null;
        int iMax = Math.max(2, Math.min(16, this.f676b));
        int i13 = 1 << (iMax - 2);
        if (c6023z != null && c6023z.f26940f >= Math.max(c6023z.f26936b, iMax) && (abstractC6013pArr3 = c6023z.f26937c) != null && abstractC6013pArr3.length >= i13 && (abstractC6013pArr4 = c6023z.f26938d) != null && abstractC6013pArr4.length >= i13) {
            int i14 = c6023z.f26935a;
            if (i14 > 0) {
                c6023z.f26935a = i14 - 1;
            }
            return c6023z;
        }
        C6023z c6023z2 = new C6023z();
        if (c6023z != null) {
            int i15 = c6023z.f26935a;
            if (i15 > 0) {
                i15--;
                c6023z.f26935a = i15;
            }
            c6023z2.f26935a = i15;
            c6023z2.f26936b = c6023z.f26936b;
            abstractC6013pArr = c6023z.f26937c;
            abstractC6013pArr2 = c6023z.f26938d;
            abstractC6013pMo13793y = c6023z.f26939e;
        } else {
            abstractC6013pMo13793y = null;
            abstractC6013pArr = null;
            abstractC6013pArr2 = null;
        }
        int iMin = Math.min(16, Math.max(c6023z2.f26936b, iMax));
        int i16 = 1 << (iMin - 2);
        int i17 = 0;
        if (abstractC6013pArr == null) {
            abstractC6013pArr = AbstractC5996a0.f26865e;
            length = 0;
        } else {
            length = abstractC6013pArr.length;
        }
        if (length < i16) {
            AbstractC6013p[] abstractC6013pArr5 = new AbstractC6013p[i16];
            System.arraycopy(abstractC6013pArr, 0, abstractC6013pArr5, 0, abstractC6013pArr.length);
            if (i16 == 1) {
                abstractC6013pArr5[0] = ((AbstractC6013p) this.f677c).m13816p();
            } else {
                if (length == 0) {
                    abstractC6013pArr5[0] = (AbstractC6013p) this.f677c;
                    i11 = 1;
                } else {
                    i11 = length;
                }
                if (i16 == 2) {
                    abstractC6013pArr5[1] = ((AbstractC6013p) this.f677c).mo13804w();
                } else {
                    AbstractC6013p abstractC6013pMo13783a = abstractC6013pArr5[i11 - 1];
                    if (abstractC6013pMo13793y == null) {
                        abstractC6013pMo13793y = abstractC6013pArr5[0].mo13793y();
                        if (abstractC6013pMo13793y.m13813l() || !AbstractC5996a0.m13720r(((AbstractC6005h) this.f678d).f26890a) || ((AbstractC6005h) this.f678d).mo13761l() < 64 || !((i12 = ((AbstractC6005h) this.f678d).f26895f) == 2 || i12 == 3 || i12 == 4)) {
                            abstractC6013pMo13758e = abstractC6013pMo13793y;
                        } else {
                            abstractC5996a0M13811j = abstractC6013pMo13793y.m13811j();
                            abstractC6013pMo13758e = ((AbstractC6005h) this.f678d).mo13758e(abstractC6013pMo13793y.f26912b, abstractC6013pMo13793y.mo13786i());
                            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0M13811j.mo13724F();
                            abstractC6013pMo13783a = abstractC6013pMo13783a.mo13790t(abstractC5996a0Mo13724F).mo13791u(abstractC5996a0Mo13724F.mo13744x(abstractC5996a0M13811j));
                            if (length == 0) {
                                abstractC6013pArr5[0] = abstractC6013pMo13783a;
                            }
                        }
                    } else {
                        abstractC6013pMo13758e = abstractC6013pMo13793y;
                    }
                    while (i11 < i16) {
                        abstractC6013pMo13783a = abstractC6013pMo13783a.mo13783a(abstractC6013pMo13758e);
                        abstractC6013pArr5[i11] = abstractC6013pMo13783a;
                        i11++;
                    }
                }
                ((AbstractC6005h) this.f678d).m13768p(abstractC6013pArr5, length, i16 - length, abstractC5996a0M13811j);
            }
            abstractC6013pArr = abstractC6013pArr5;
        }
        if (abstractC6013pArr2 == null) {
            abstractC6013pArr2 = new AbstractC6013p[i16];
        } else {
            int length2 = abstractC6013pArr2.length;
            if (length2 < i16) {
                AbstractC6013p[] abstractC6013pArr6 = new AbstractC6013p[i16];
                System.arraycopy(abstractC6013pArr2, 0, abstractC6013pArr6, 0, abstractC6013pArr2.length);
                i17 = length2;
                abstractC6013pArr2 = abstractC6013pArr6;
            } else {
                i17 = length2;
            }
        }
        while (i17 < i16) {
            abstractC6013pArr2[i17] = abstractC6013pArr[i17].mo13787o();
            i17++;
        }
        c6023z2.f26937c = abstractC6013pArr;
        c6023z2.f26938d = abstractC6013pArr2;
        c6023z2.f26939e = abstractC6013pMo13793y;
        c6023z2.f26940f = iMin;
        return c6023z2;
    }

    /* JADX INFO: renamed from: l */
    public void m539l(int i11) {
        byte[] bArr = (byte[]) this.f677c;
        if (i11 > bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            this.f677c = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    /* JADX INFO: renamed from: m */
    public C5558h m540m(int i11) {
        m536g(i11);
        C5558h c5558h = (C5558h) this.f678d;
        if (c5558h != null) {
            int i12 = c5558h.f25460a;
            if (i11 < c5558h.f25461b + i12 && i12 <= i11) {
                return c5558h;
            }
        }
        C10629d c10629d = (C10629d) this.f677c;
        C5558h c5558h2 = (C5558h) c10629d.f42455a[AbstractC10971b2.m20338a(i11, c10629d)];
        this.f678d = c5558h2;
        return c5558h2;
    }

    /* JADX INFO: renamed from: n */
    public String m541n() {
        if (((String) this.f678d) == null) {
            int i11 = this.f676b;
            if (i11 < 2) {
                this.f678d = "UTF-8";
            } else {
                byte[] bArr = (byte[]) this.f677c;
                byte b9 = bArr[0];
                if (b9 == 0) {
                    if (i11 < 4 || bArr[1] != 0) {
                        this.f678d = "UTF-16BE";
                    } else if ((bArr[2] & 255) == 254 && (bArr[3] & 255) == 255) {
                        this.f678d = "UTF-32BE";
                    } else {
                        this.f678d = "UTF-32";
                    }
                } else if ((b9 & 255) < 128) {
                    if (bArr[1] != 0) {
                        this.f678d = "UTF-8";
                    } else if (i11 < 4 || bArr[2] != 0) {
                        this.f678d = "UTF-16LE";
                    } else {
                        this.f678d = "UTF-32LE";
                    }
                } else if ((b9 & 255) == 239) {
                    this.f678d = "UTF-8";
                } else if ((b9 & 255) != 254 && i11 >= 4 && bArr[2] == 0) {
                    this.f678d = "UTF-32";
                } else {
                    this.f678d = "UTF-16";
                }
            }
        }
        return (String) this.f678d;
    }

    /* JADX INFO: renamed from: o */
    public String m542o() {
        StringBuilder sb2 = new StringBuilder("$");
        int i11 = this.f676b + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = ((Object[]) this.f677c)[i12];
            if (obj instanceof InterfaceC8354g) {
                InterfaceC8354g interfaceC8354g = (InterfaceC8354g) obj;
                if (!AbstractC6405j.m14274b(interfaceC8354g.mo17472f(), C8358k.f35408c)) {
                    int i13 = ((int[]) this.f678d)[i12];
                    if (i13 >= 0) {
                        sb2.append(".");
                        sb2.append(interfaceC8354g.mo17477k(i13));
                    }
                } else if (((int[]) this.f678d)[i12] != -1) {
                    sb2.append("[");
                    sb2.append(((int[]) this.f678d)[i12]);
                    sb2.append("]");
                }
            } else if (obj != C9914m.f40587a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: p */
    public boolean m543p() {
        ColorStateList colorStateList;
        return ((Shader) this.f677c) == null && (colorStateList = (ColorStateList) this.f678d) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: s */
    public void m544s(Object obj, Object obj2) {
        int i11 = (this.f676b + 1) * 2;
        Object[] objArr = (Object[]) this.f677c;
        if (i11 > objArr.length) {
            this.f677c = Arrays.copyOf(objArr, C0218d.m512d(objArr.length, i11));
        }
        AbstractC1708a.m3537a(obj, obj2);
        Object[] objArr2 = (Object[]) this.f677c;
        int i12 = this.f676b;
        int i13 = i12 * 2;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f676b = i12 + 1;
    }

    /* JADX INFO: renamed from: t */
    public void m545t(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.f676b) * 2;
            Object[] objArr = (Object[]) this.f677c;
            if (size > objArr.length) {
                this.f677c = Arrays.copyOf(objArr, C0218d.m512d(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m544s(entry.getKey(), entry.getValue());
        }
    }

    public String toString() {
        switch (this.f675a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                if (((EnumC10856c0) this.f677c) == EnumC10856c0.HTTP_1_0) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(this.f676b);
                sb2.append(' ');
                sb2.append((String) this.f678d);
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            case 7:
                String str = (String) this.f678d;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(((EnumC5706l) this.f677c) == EnumC5706l.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb3.append(' ');
                sb3.append(this.f676b);
                if (str != null) {
                    sb3.append(' ');
                    sb3.append(str);
                }
                return sb3.toString();
            case 15:
                return m542o();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m546u(String str, C3973c c3973c) {
        int i11 = this.f676b + 1;
        Object[] objArr = (Object[]) this.f677c;
        int length = objArr.length;
        int i12 = i11 + i11;
        if (i12 > length) {
            if (i12 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i13 = length + (length >> 1) + 1;
            if (i13 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i12 - 1);
                i13 = iHighestOneBit + iHighestOneBit;
            }
            if (i13 < 0) {
                i13 = EnumC1814f0.EDITION_MAX_VALUE;
            }
            this.f677c = Arrays.copyOf(objArr, i13);
        }
        Object[] objArr2 = (Object[]) this.f677c;
        int i14 = this.f676b;
        int i15 = i14 + i14;
        objArr2[i15] = str;
        objArr2[i15 + 1] = c3973c;
        this.f676b = i14 + 1;
    }

    /* JADX INFO: renamed from: v */
    public byte[] m547v() {
        C12545ng c12545ng = C12545ng.f46865c;
        C10762a c10762a = (C10762a) this.f677c;
        ((C10108e8) this.f678d).f41166h = false;
        C10108e8 c10108e8 = (C10108e8) this.f678d;
        c10108e8.f41164f = Boolean.FALSE;
        c10762a.f42934b = new C12472jf(c10108e8);
        try {
            C12545ng.m22074b();
            C12702wb c12702wb = new C12702wb(c10762a);
            C12422h0 c12422h0 = new C12422h0();
            c12422h0.f46713a = new HashMap();
            c12422h0.f46714b = new HashMap();
            c12422h0.f46715c = C12422h0.f46712d;
            c12545ng.m22075a(c12422h0);
            HashMap map = new HashMap((HashMap) c12422h0.f46713a);
            HashMap map2 = new HashMap((HashMap) c12422h0.f46714b);
            C12386f0 c12386f0 = (C12386f0) c12422h0.f46715c;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C12404g0 c12404g0 = new C12404g0(byteArrayOutputStream, map, map2, c12386f0);
                InterfaceC10369d interfaceC10369d = (InterfaceC10369d) map.get(C12702wb.class);
                if (interfaceC10369d == null) {
                    throw new C10367b("No encoder for ".concat(String.valueOf(C12702wb.class)));
                }
                interfaceC10369d.mo17302a(c12702wb, c12404g0);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e2) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
        }
    }

    /* JADX INFO: renamed from: w */
    public byte[] m548w(int i11) {
        C10762a c10762a = (C10762a) this.f677c;
        ((C10108e8) this.f678d).f41166h = Boolean.valueOf(1 == (i11 ^ 1));
        C10108e8 c10108e8 = (C10108e8) this.f678d;
        c10108e8.f41164f = Boolean.FALSE;
        c10762a.f42934b = new C11342uf(c10108e8);
        try {
            C10967ah.m20330b();
            C10967ah c10967ah = C10967ah.f43615c;
            if (i11 == 0) {
                C11114ic c11114ic = new C11114ic(c10762a);
                C11439d c11439d = new C11439d();
                c10967ah.m20331a(c11439d);
                c11439d.f44350d = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    C11440e c11440e = new C11440e(stringWriter, c11439d.f44347a, c11439d.f44348b, c11439d.f44349c, c11439d.f44350d);
                    c11440e.m20695e(c11114ic);
                    c11440e.m20697g();
                    c11440e.f44352b.flush();
                } catch (IOException unused) {
                }
                return stringWriter.toString().getBytes("utf-8");
            }
            C11114ic c11114ic2 = new C11114ic(c10762a);
            C11272r0 c11272r0 = new C11272r0();
            c11272r0.f44138a = new HashMap();
            c11272r0.f44139b = new HashMap();
            c11272r0.f44140c = C11272r0.f44137d;
            c10967ah.m20331a(c11272r0);
            HashMap map = new HashMap((HashMap) c11272r0.f44138a);
            HashMap map2 = new HashMap((HashMap) c11272r0.f44139b);
            C11234p0 c11234p0 = (C11234p0) c11272r0.f44140c;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C11253q0 c11253q0 = new C11253q0(byteArrayOutputStream, map, map2, c11234p0);
                InterfaceC10369d interfaceC10369d = (InterfaceC10369d) map.get(C11114ic.class);
                if (interfaceC10369d == null) {
                    throw new C10367b("No encoder for ".concat(String.valueOf(C11114ic.class)));
                }
                interfaceC10369d.mo17302a(c11114ic2, c11253q0);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused2) {
            }
        } catch (UnsupportedEncodingException e2) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
        }
    }

    public /* synthetic */ C0222h(char c11, int i11) {
        this.f675a = i11;
    }

    public C0222h(int i11, AbstractC6013p abstractC6013p, AbstractC6005h abstractC6005h) {
        this.f675a = 8;
        this.f676b = i11;
        this.f677c = abstractC6013p;
        this.f678d = abstractC6005h;
    }

    public C0222h(InterfaceC5263v interfaceC5263v) {
        this.f675a = 12;
        this.f677c = interfaceC5263v;
        this.f676b = interfaceC5263v.mo11228i();
    }

    public /* synthetic */ C0222h(Object obj, Object obj2, int i11, int i12) {
        this.f675a = i12;
        this.f677c = obj;
        this.f678d = obj2;
        this.f676b = i11;
    }

    public C0222h(PKIXBuilderParameters pKIXBuilderParameters) {
        this.f675a = 19;
        this.f676b = 5;
        this.f678d = new HashSet();
        this.f677c = new C12242o(new C5395b(pKIXBuilderParameters));
        this.f676b = pKIXBuilderParameters.getMaxPathLength();
    }

    public C0222h(C12242o c12242o) {
        this.f675a = 19;
        this.f676b = 5;
        this.f678d = new HashSet();
        this.f677c = c12242o;
    }

    public C0222h(C10762a c10762a, int i11) {
        this.f675a = 18;
        this.f678d = new C10108e8();
        this.f677c = c10762a;
        C10967ah.m20330b();
        this.f676b = i11;
    }

    public C0222h(C10762a c10762a, int i11, byte b9) {
        this.f675a = 20;
        this.f678d = new C10108e8();
        this.f677c = c10762a;
        C12545ng.m22074b();
        this.f676b = i11;
    }

    public C0222h(EnumC5706l enumC5706l, int i11, String str) {
        this.f675a = 7;
        this.f677c = enumC5706l;
        this.f676b = i11;
        this.f678d = str;
    }

    public C0222h(EnumC10856c0 protocol, int i11, String str) {
        this.f675a = 1;
        AbstractC6405j.m14278f(protocol, "protocol");
        this.f677c = protocol;
        this.f676b = i11;
        this.f678d = str;
    }

    public C0222h(InterfaceC10364y interfaceC10364y, Logger logger, int i11) {
        this.f675a = 16;
        Level level = Level.CONFIG;
        this.f677c = interfaceC10364y;
        this.f678d = logger;
        this.f676b = i11;
    }

    public C0222h(C5479h c5479h, C5206f c5206f) {
        this.f675a = 6;
        C0222h c0222h = c5206f.f24299a;
        int i11 = c5479h.f25222a;
        if (i11 >= 0) {
            int iMin = Math.min(c5479h.f25223b, c0222h.f676b - 1);
            if (iMin < i11) {
                C12954u c12954u = AbstractC12930b0.f47841a;
                AbstractC6405j.m14276d(c12954u, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                this.f678d = c12954u;
                this.f677c = new Object[0];
                this.f676b = 0;
                return;
            }
            int i12 = (iMin - i11) + 1;
            this.f677c = new Object[i12];
            this.f676b = i11;
            C12954u c12954u2 = new C12954u(i12);
            C10629d c10629d = (C10629d) c0222h.f677c;
            c0222h.m536g(i11);
            c0222h.m536g(iMin);
            if (iMin >= i11) {
                int iM20338a = AbstractC10971b2.m20338a(i11, c10629d);
                int i13 = ((C5558h) c10629d.f42455a[iM20338a]).f25460a;
                while (i13 <= iMin) {
                    C5558h c5558h = (C5558h) c10629d.f42455a[iM20338a];
                    C4679l c4679l = c5558h.f25462c;
                    int i14 = c5558h.f25460a;
                    int iMax = Math.max(i11, i14);
                    int iMin2 = Math.min(iMin, (i14 + c5558h.f25461b) - 1);
                    if (iMax <= iMin2) {
                        while (true) {
                            C5554f c5554f = new C5554f(iMax);
                            c12954u2.m22479f(iMax, c5554f);
                            ((Object[]) this.f677c)[iMax - this.f676b] = c5554f;
                            iMax = iMax != iMin2 ? iMax + 1 : iMax;
                        }
                    }
                    i13 += c5558h.f25461b;
                    iM20338a++;
                }
                this.f678d = c12954u2;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i11 + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first");
    }

    public C0222h(C11991n0 c11991n0) {
        this.f675a = 21;
        this.f678d = c11991n0;
        this.f677c = C13077d.f48250b;
        this.f676b = EnumC1814f0.EDITION_MAX_VALUE;
    }

    public C0222h(int i11) {
        this.f675a = 0;
        this.f677c = new Object[i11 * 2];
        this.f676b = 0;
    }
}
