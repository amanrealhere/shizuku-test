package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p299m1.C7050g0;
import p299m1.C7064p;
import p333o1.AbstractC7764c;
import p334o2.AbstractC7786q;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p384q2.C8493b;
import p412r0.AbstractC8814d;
import p467u2.C10000a;
import p467u2.C10002c;
import p467u2.C10004e;
import p467u2.C10006g;
import p467u2.C10007h;
import p467u2.C10008i;
import p467u2.C10009j;
import p467u2.C10011l;
import p467u2.C10012m;
import p467u2.C10013n;
import p467u2.InterfaceC10010k;
import p494v2.C10651l;
import p578y9.AbstractC12511m0;

/* JADX INFO: renamed from: k2.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6286c0 {

    /* JADX INFO: renamed from: d */
    public static final C6286c0 f27780d = new C6286c0(0, null, 0, 0, CustomCodeBase.CUSTOM_CODE_VALUE_MASK);

    /* JADX INFO: renamed from: a */
    public final C6309w f27781a;

    /* JADX INFO: renamed from: b */
    public final C6299m f27782b;

    /* JADX INFO: renamed from: c */
    public final C6302p f27783c;

    public C6286c0(C6309w c6309w, C6299m c6299m, C6302p c6302p) {
        this.f27781a = c6309w;
        this.f27782b = c6299m;
        this.f27783c = c6302p;
    }

    /* JADX INFO: renamed from: a */
    public static C6286c0 m14126a(C6286c0 c6286c0, long j11, C7780k c7780k, AbstractC7786q abstractC7786q, long j12, long j13, C10004e c10004e, int i11) {
        InterfaceC10010k c10002c;
        long jMo19279a = c6286c0.f27781a.f27886a.mo19279a();
        long j14 = (i11 & 2) != 0 ? c6286c0.f27781a.f27887b : j11;
        C7780k c7780k2 = (i11 & 4) != 0 ? c6286c0.f27781a.f27888c : c7780k;
        C6309w c6309w = c6286c0.f27781a;
        C7778i c7778i = c6309w.f27889d;
        C7779j c7779j = c6309w.f27890e;
        AbstractC7786q abstractC7786q2 = (i11 & 32) != 0 ? c6309w.f27891f : abstractC7786q;
        String str = c6309w.f27892g;
        long j15 = (i11 & 128) != 0 ? c6309w.f27893h : j12;
        C10000a c10000a = c6309w.f27894i;
        C10011l c10011l = c6309w.f27895j;
        C8493b c8493b = c6309w.f27896k;
        long j16 = c6309w.f27897l;
        C10007h c10007h = c6309w.f27898m;
        C7050g0 c7050g0 = c6309w.f27899n;
        AbstractC7764c abstractC7764c = c6309w.f27900o;
        C6299m c6299m = c6286c0.f27782b;
        int i12 = c6299m.f27804a;
        int i13 = c6299m.f27805b;
        long j17 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? c6299m.f27806c : j13;
        C10012m c10012m = c6299m.f27807d;
        C6302p c6302p = (i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? c6286c0.f27783c : AbstractC8814d.f36759a;
        C10004e c10004e2 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? c6299m.f27809f : c10004e;
        int i14 = c6299m.f27810g;
        int i15 = c6299m.f27811h;
        C10013n c10013n = c6299m.f27812i;
        if (C7064p.m15307c(jMo19279a, c6309w.f27886a.mo19279a())) {
            c10002c = c6309w.f27886a;
        } else {
            c10002c = jMo19279a != 16 ? new C10002c(jMo19279a) : C10009j.f40945a;
        }
        return new C6286c0(new C6309w(c10002c, j14, c7780k2, c7778i, c7779j, abstractC7786q2, str, j15, c10000a, c10011l, c8493b, j16, c10007h, c7050g0, abstractC7764c), new C6299m(i12, i13, j17, c10012m, c6302p != null ? c6302p.f27815a : null, c10004e2, i14, i15, c10013n), c6302p);
    }

    /* JADX INFO: renamed from: d */
    public static C6286c0 m14127d(C6286c0 c6286c0, long j11, long j12, long j13, int i11, long j14, int i12) {
        long j15 = (i12 & 2) != 0 ? C10651l.f42531c : j12;
        long j16 = (i12 & 128) != 0 ? C10651l.f42531c : j13;
        long j17 = C7064p.f30210g;
        int i13 = (32768 & i12) != 0 ? Integer.MIN_VALUE : i11;
        long j18 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? C10651l.f42531c : j14;
        C6309w c6309wM14139a = AbstractC6310x.m14139a(c6286c0.f27781a, j11, null, Float.NaN, j15, null, null, null, null, null, j16, null, null, null, j17, null, null, null);
        C6299m c6299mM14134a = AbstractC6300n.m14134a(c6286c0.f27782b, i13, Integer.MIN_VALUE, j18, null, null, null, 0, Integer.MIN_VALUE, null);
        return (c6286c0.f27781a == c6309wM14139a && c6286c0.f27782b == c6299mM14134a) ? c6286c0 : new C6286c0(c6309wM14139a, c6299mM14134a);
    }

    /* JADX INFO: renamed from: b */
    public final long m14128b() {
        return this.f27781a.f27886a.mo19279a();
    }

    /* JADX INFO: renamed from: c */
    public final C6286c0 m14129c(C6286c0 c6286c0) {
        return (c6286c0 == null || c6286c0.equals(f27780d)) ? this : new C6286c0(this.f27781a.m14138c(c6286c0.f27781a), this.f27782b.m14133a(c6286c0.f27782b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6286c0)) {
            return false;
        }
        C6286c0 c6286c0 = (C6286c0) obj;
        return AbstractC6405j.m14274b(this.f27781a, c6286c0.f27781a) && AbstractC6405j.m14274b(this.f27782b, c6286c0.f27782b) && AbstractC6405j.m14274b(this.f27783c, c6286c0.f27783c);
    }

    public final int hashCode() {
        int iHashCode = (this.f27782b.hashCode() + (this.f27781a.hashCode() * 31)) * 31;
        C6302p c6302p = this.f27783c;
        return iHashCode + (c6302p != null ? c6302p.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) C7064p.m15313i(m14128b()));
        sb2.append(", brush=");
        C6309w c6309w = this.f27781a;
        sb2.append(c6309w.f27886a.mo19280b());
        sb2.append(", alpha=");
        sb2.append(c6309w.f27886a.mo19281c());
        sb2.append(", fontSize=");
        sb2.append((Object) C10651l.m19982d(c6309w.f27887b));
        sb2.append(", fontWeight=");
        sb2.append(c6309w.f27888c);
        sb2.append(", fontStyle=");
        sb2.append(c6309w.f27889d);
        sb2.append(", fontSynthesis=");
        sb2.append(c6309w.f27890e);
        sb2.append(", fontFamily=");
        sb2.append(c6309w.f27891f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(c6309w.f27892g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) C10651l.m19982d(c6309w.f27893h));
        sb2.append(", baselineShift=");
        sb2.append(c6309w.f27894i);
        sb2.append(", textGeometricTransform=");
        sb2.append(c6309w.f27895j);
        sb2.append(", localeList=");
        sb2.append(c6309w.f27896k);
        sb2.append(", background=");
        AbstractC2834b.m8507x(c6309w.f27897l, ", textDecoration=", sb2);
        sb2.append(c6309w.f27898m);
        sb2.append(", shadow=");
        sb2.append(c6309w.f27899n);
        sb2.append(", drawStyle=");
        sb2.append(c6309w.f27900o);
        sb2.append(", textAlign=");
        C6299m c6299m = this.f27782b;
        sb2.append((Object) C10006g.m19283a(c6299m.f27804a));
        sb2.append(", textDirection=");
        sb2.append((Object) C10008i.m19284a(c6299m.f27805b));
        sb2.append(", lineHeight=");
        sb2.append((Object) C10651l.m19982d(c6299m.f27806c));
        sb2.append(", textIndent=");
        sb2.append(c6299m.f27807d);
        sb2.append(", platformStyle=");
        sb2.append(this.f27783c);
        sb2.append(", lineHeightStyle=");
        sb2.append(c6299m.f27809f);
        sb2.append(", lineBreak=");
        sb2.append((Object) AbstractC12511m0.m22027a(c6299m.f27810g));
        sb2.append(", hyphens=");
        int i11 = c6299m.f27811h;
        if (i11 == 1) {
            str = "Hyphens.None";
        } else if (i11 == 2) {
            str = "Hyphens.Auto";
        } else {
            str = i11 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", textMotion=");
        sb2.append(c6299m.f27812i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6286c0(C6309w c6309w, C6299m c6299m) {
        c6309w.getClass();
        C6301o c6301o = c6299m.f27808e;
        this(c6309w, c6299m, c6301o == null ? null : new C6302p(c6301o));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6286c0(long j11, C7780k c7780k, long j12, long j13, int i11) {
        long j14 = C7064p.f30210g;
        this(new C6309w(j14, (i11 & 2) != 0 ? C10651l.f42531c : j11, (i11 & 4) != 0 ? null : c7780k, null, null, (i11 & 32) != 0 ? null : AbstractC7786q.f32548a, null, (i11 & 128) != 0 ? C10651l.f42531c : j12, null, null, null, j14, null, null), new C6299m(Integer.MIN_VALUE, Integer.MIN_VALUE, (i11 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? C10651l.f42531c : j13, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
