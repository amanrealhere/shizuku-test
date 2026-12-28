package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p299m1.AbstractC7044d0;
import p299m1.C7050g0;
import p299m1.C7064p;
import p333o1.AbstractC7764c;
import p334o2.AbstractC7786q;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p384q2.C8493b;
import p467u2.C10000a;
import p467u2.C10002c;
import p467u2.C10007h;
import p467u2.C10009j;
import p467u2.C10011l;
import p467u2.InterfaceC10010k;
import p494v2.C10651l;
import p494v2.C10652m;

/* JADX INFO: renamed from: k2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6309w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10010k f27886a;

    /* JADX INFO: renamed from: b */
    public final long f27887b;

    /* JADX INFO: renamed from: c */
    public final C7780k f27888c;

    /* JADX INFO: renamed from: d */
    public final C7778i f27889d;

    /* JADX INFO: renamed from: e */
    public final C7779j f27890e;

    /* JADX INFO: renamed from: f */
    public final AbstractC7786q f27891f;

    /* JADX INFO: renamed from: g */
    public final String f27892g;

    /* JADX INFO: renamed from: h */
    public final long f27893h;

    /* JADX INFO: renamed from: i */
    public final C10000a f27894i;

    /* JADX INFO: renamed from: j */
    public final C10011l f27895j;

    /* JADX INFO: renamed from: k */
    public final C8493b f27896k;

    /* JADX INFO: renamed from: l */
    public final long f27897l;

    /* JADX INFO: renamed from: m */
    public final C10007h f27898m;

    /* JADX INFO: renamed from: n */
    public final C7050g0 f27899n;

    /* JADX INFO: renamed from: o */
    public final AbstractC7764c f27900o;

    public C6309w(long j11, long j12, C7780k c7780k, C7778i c7778i, C7779j c7779j, AbstractC7786q abstractC7786q, String str, long j13, C10000a c10000a, C10011l c10011l, C8493b c8493b, long j14, C10007h c10007h, C7050g0 c7050g0) {
        this(j11 != 16 ? new C10002c(j11) : C10009j.f40945a, j12, c7780k, c7778i, c7779j, abstractC7786q, str, j13, c10000a, c10011l, c8493b, j14, c10007h, c7050g0, (AbstractC7764c) null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14136a(C6309w c6309w) {
        if (this == c6309w) {
            return true;
        }
        return C10651l.m19979a(this.f27887b, c6309w.f27887b) && AbstractC6405j.m14274b(this.f27888c, c6309w.f27888c) && AbstractC6405j.m14274b(this.f27889d, c6309w.f27889d) && AbstractC6405j.m14274b(this.f27890e, c6309w.f27890e) && AbstractC6405j.m14274b(this.f27891f, c6309w.f27891f) && AbstractC6405j.m14274b(this.f27892g, c6309w.f27892g) && C10651l.m19979a(this.f27893h, c6309w.f27893h) && AbstractC6405j.m14274b(this.f27894i, c6309w.f27894i) && AbstractC6405j.m14274b(this.f27895j, c6309w.f27895j) && AbstractC6405j.m14274b(this.f27896k, c6309w.f27896k) && C7064p.m15307c(this.f27897l, c6309w.f27897l);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14137b(C6309w c6309w) {
        return AbstractC6405j.m14274b(this.f27886a, c6309w.f27886a) && AbstractC6405j.m14274b(this.f27898m, c6309w.f27898m) && AbstractC6405j.m14274b(this.f27899n, c6309w.f27899n) && AbstractC6405j.m14274b(this.f27900o, c6309w.f27900o);
    }

    /* JADX INFO: renamed from: c */
    public final C6309w m14138c(C6309w c6309w) {
        if (c6309w == null) {
            return this;
        }
        InterfaceC10010k interfaceC10010k = c6309w.f27886a;
        return AbstractC6310x.m14139a(this, interfaceC10010k.mo19279a(), interfaceC10010k.mo19280b(), interfaceC10010k.mo19281c(), c6309w.f27887b, c6309w.f27888c, c6309w.f27889d, c6309w.f27890e, c6309w.f27891f, c6309w.f27892g, c6309w.f27893h, c6309w.f27894i, c6309w.f27895j, c6309w.f27896k, c6309w.f27897l, c6309w.f27898m, c6309w.f27899n, c6309w.f27900o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6309w)) {
            return false;
        }
        C6309w c6309w = (C6309w) obj;
        return m14136a(c6309w) && m14137b(c6309w);
    }

    public final int hashCode() {
        InterfaceC10010k interfaceC10010k = this.f27886a;
        long jMo19279a = interfaceC10010k.mo19279a();
        int i11 = C7064p.f30211h;
        int iHashCode = Long.hashCode(jMo19279a) * 31;
        AbstractC7044d0 abstractC7044d0Mo19280b = interfaceC10010k.mo19280b();
        int iHashCode2 = (Float.hashCode(interfaceC10010k.mo19281c()) + ((iHashCode + (abstractC7044d0Mo19280b != null ? abstractC7044d0Mo19280b.hashCode() : 0)) * 31)) * 31;
        C10652m[] c10652mArr = C10651l.f42530b;
        int iM153e = AbstractC0073a.m153e(iHashCode2, this.f27887b, 31);
        C7780k c7780k = this.f27888c;
        int i12 = (iM153e + (c7780k != null ? c7780k.f32544a : 0)) * 31;
        C7778i c7778i = this.f27889d;
        int iHashCode3 = (i12 + (c7778i != null ? Integer.hashCode(c7778i.f32538a) : 0)) * 31;
        C7779j c7779j = this.f27890e;
        int iHashCode4 = (iHashCode3 + (c7779j != null ? Integer.hashCode(c7779j.f32539a) : 0)) * 31;
        AbstractC7786q abstractC7786q = this.f27891f;
        int iHashCode5 = (iHashCode4 + (abstractC7786q != null ? abstractC7786q.hashCode() : 0)) * 31;
        String str = this.f27892g;
        int iM153e2 = AbstractC0073a.m153e((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, this.f27893h, 31);
        C10000a c10000a = this.f27894i;
        int iHashCode6 = (iM153e2 + (c10000a != null ? Float.hashCode(c10000a.f40931a) : 0)) * 31;
        C10011l c10011l = this.f27895j;
        int iHashCode7 = (iHashCode6 + (c10011l != null ? c10011l.hashCode() : 0)) * 31;
        C8493b c8493b = this.f27896k;
        int iM153e3 = AbstractC0073a.m153e((iHashCode7 + (c8493b != null ? c8493b.f36008a.hashCode() : 0)) * 31, this.f27897l, 31);
        C10007h c10007h = this.f27898m;
        int i13 = (iM153e3 + (c10007h != null ? c10007h.f40943a : 0)) * 31;
        C7050g0 c7050g0 = this.f27899n;
        int iHashCode8 = (i13 + (c7050g0 != null ? c7050g0.hashCode() : 0)) * 961;
        AbstractC7764c abstractC7764c = this.f27900o;
        return iHashCode8 + (abstractC7764c != null ? abstractC7764c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        InterfaceC10010k interfaceC10010k = this.f27886a;
        sb2.append((Object) C7064p.m15313i(interfaceC10010k.mo19279a()));
        sb2.append(", brush=");
        sb2.append(interfaceC10010k.mo19280b());
        sb2.append(", alpha=");
        sb2.append(interfaceC10010k.mo19281c());
        sb2.append(", fontSize=");
        sb2.append((Object) C10651l.m19982d(this.f27887b));
        sb2.append(", fontWeight=");
        sb2.append(this.f27888c);
        sb2.append(", fontStyle=");
        sb2.append(this.f27889d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f27890e);
        sb2.append(", fontFamily=");
        sb2.append(this.f27891f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f27892g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) C10651l.m19982d(this.f27893h));
        sb2.append(", baselineShift=");
        sb2.append(this.f27894i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f27895j);
        sb2.append(", localeList=");
        sb2.append(this.f27896k);
        sb2.append(", background=");
        AbstractC2834b.m8507x(this.f27897l, ", textDecoration=", sb2);
        sb2.append(this.f27898m);
        sb2.append(", shadow=");
        sb2.append(this.f27899n);
        sb2.append(", platformStyle=null, drawStyle=");
        sb2.append(this.f27900o);
        sb2.append(')');
        return sb2.toString();
    }

    public C6309w(InterfaceC10010k interfaceC10010k, long j11, C7780k c7780k, C7778i c7778i, C7779j c7779j, AbstractC7786q abstractC7786q, String str, long j12, C10000a c10000a, C10011l c10011l, C8493b c8493b, long j13, C10007h c10007h, C7050g0 c7050g0, AbstractC7764c abstractC7764c) {
        this.f27886a = interfaceC10010k;
        this.f27887b = j11;
        this.f27888c = c7780k;
        this.f27889d = c7778i;
        this.f27890e = c7779j;
        this.f27891f = abstractC7786q;
        this.f27892g = str;
        this.f27893h = j12;
        this.f27894i = c10000a;
        this.f27895j = c10011l;
        this.f27896k = c8493b;
        this.f27897l = j13;
        this.f27898m = c10007h;
        this.f27899n = c7050g0;
        this.f27900o = abstractC7764c;
    }

    public C6309w(long j11, long j12, C7780k c7780k, C7778i c7778i, C7779j c7779j, AbstractC7786q abstractC7786q, String str, long j13, C10000a c10000a, C10011l c10011l, C8493b c8493b, long j14, C10007h c10007h, C7050g0 c7050g0, int i11) {
        this((i11 & 1) != 0 ? C7064p.f30210g : j11, (i11 & 2) != 0 ? C10651l.f42531c : j12, (i11 & 4) != 0 ? null : c7780k, (i11 & 8) != 0 ? null : c7778i, (i11 & 16) != 0 ? null : c7779j, (i11 & 32) != 0 ? null : abstractC7786q, (i11 & 64) != 0 ? null : str, (i11 & 128) != 0 ? C10651l.f42531c : j13, (i11 & 256) != 0 ? null : c10000a, (i11 & 512) != 0 ? null : c10011l, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? null : c8493b, (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? C7064p.f30210g : j14, (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? null : c10007h, (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? null : c7050g0);
    }
}
