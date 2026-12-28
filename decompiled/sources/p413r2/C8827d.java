package p413r2;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p005a4.C0091c;
import p079d0.C3662o0;
import p20.C8114d;
import p256k2.AbstractC6287d;
import p256k2.C6283b;
import p256k2.C6286c0;
import p256k2.C6299m;
import p256k2.C6301o;
import p256k2.C6302p;
import p256k2.C6309w;
import p256k2.InterfaceC6298l;
import p274l1.C6518c;
import p275l2.C6530g;
import p275l2.C6533j;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7061m;
import p299m1.C7050g0;
import p299m1.C7056j0;
import p299m1.C7064p;
import p300m2.C7076a;
import p300m2.C7077b;
import p300m2.C7080e;
import p300m2.C7081f;
import p300m2.C7082g;
import p300m2.C7084i;
import p300m2.C7085j;
import p306m8.C7238b;
import p333o1.AbstractC7764c;
import p334o2.AbstractC7786q;
import p334o2.C7775f;
import p334o2.C7778i;
import p334o2.C7779j;
import p334o2.C7780k;
import p334o2.C7788s;
import p334o2.InterfaceC7773d;
import p336o4.C7801h;
import p336o4.C7813t;
import p384q2.AbstractC8494c;
import p384q2.C8492a;
import p384q2.C8493b;
import p439s2.C9390a;
import p450t0.InterfaceC9698z1;
import p452t2.C9708a;
import p452t2.C9709b;
import p467u2.C10000a;
import p467u2.C10004e;
import p467u2.C10007h;
import p467u2.C10011l;
import p467u2.C10012m;
import p467u2.C10013n;
import p467u2.InterfaceC10010k;
import p494v2.C10651l;
import p494v2.C10652m;
import p494v2.InterfaceC10641b;
import p500v9.C10736h;
import p545x9.AbstractC11794l8;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: r2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8827d implements InterfaceC6298l {

    /* JADX INFO: renamed from: H */
    public final CharSequence f36818H;

    /* JADX INFO: renamed from: L */
    public final C6533j f36819L;

    /* JADX INFO: renamed from: M */
    public C7238b f36820M;

    /* JADX INFO: renamed from: Q */
    public final boolean f36821Q;

    /* JADX INFO: renamed from: X */
    public final int f36822X;

    /* JADX INFO: renamed from: a */
    public final String f36823a;

    /* JADX INFO: renamed from: b */
    public final C6286c0 f36824b;

    /* JADX INFO: renamed from: c */
    public final List f36825c;

    /* JADX INFO: renamed from: d */
    public final List f36826d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7773d f36827e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC10641b f36828f;

    /* JADX INFO: renamed from: s */
    public final C8828e f36829s;

    /* JADX WARN: Code duplicated, block: B:11:0x006b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX WARN: Code duplicated, block: B:176:0x0375  */
    /* JADX WARN: Code duplicated, block: B:178:0x0379  */
    /* JADX WARN: Code duplicated, block: B:179:0x037c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0392  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:188:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:193:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:199:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:204:0x0406  */
    /* JADX WARN: Code duplicated, block: B:209:0x041c  */
    /* JADX WARN: Code duplicated, block: B:210:0x041f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0425  */
    /* JADX WARN: Code duplicated, block: B:214:0x0428  */
    /* JADX WARN: Code duplicated, block: B:216:0x043e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0443  */
    /* JADX WARN: Code duplicated, block: B:230:0x047c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0486  */
    /* JADX WARN: Code duplicated, block: B:233:0x0491  */
    /* JADX WARN: Code duplicated, block: B:234:0x0498  */
    /* JADX WARN: Code duplicated, block: B:237:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:241:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:245:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:254:0x0509  */
    /* JADX WARN: Code duplicated, block: B:267:0x0526  */
    /* JADX WARN: Code duplicated, block: B:270:0x0560  */
    /* JADX WARN: Code duplicated, block: B:272:0x0566  */
    /* JADX WARN: Code duplicated, block: B:275:0x0574  */
    /* JADX WARN: Code duplicated, block: B:278:0x0597  */
    /* JADX WARN: Code duplicated, block: B:280:0x05a2 A[LOOP:6: B:279:0x05a0->B:280:0x05a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x05b4 A[LOOP:7: B:282:0x05b2->B:283:0x05b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:286:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:289:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:291:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:292:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:294:0x0600  */
    /* JADX WARN: Code duplicated, block: B:305:0x0638  */
    /* JADX WARN: Code duplicated, block: B:310:0x0653  */
    /* JADX WARN: Code duplicated, block: B:317:0x066f  */
    /* JADX WARN: Code duplicated, block: B:371:0x079f  */
    /* JADX WARN: Code duplicated, block: B:373:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:380:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:394:0x0813  */
    /* JADX WARN: Code duplicated, block: B:396:0x081e  */
    /* JADX WARN: Code duplicated, block: B:398:0x082c A[LOOP:5: B:397:0x082a->B:398:0x082c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:401:0x0839  */
    /* JADX WARN: Instruction removed from duplicated block: B:396:0x081e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public C8827d(String str, C6286c0 c6286c0, List list, List list2, InterfaceC7773d interfaceC7773d, InterfaceC10641b interfaceC10641b) throws Throwable {
        Locale locale;
        int i11;
        Typeface typeface;
        long j11;
        ?? arrayList;
        CharSequence charSequence;
        Spannable spannableString;
        C6309w c6309w;
        C10004e c10004e;
        long j12;
        long jM19980b;
        float fM19981c;
        float f11;
        int i12;
        C10012m c10012m;
        ArrayList arrayList2;
        int size;
        int i13;
        C6309w c6309w2;
        AbstractC7786q abstractC7786q;
        C6309w c6309w3;
        C3662o0 c3662o0;
        int size2;
        int i14;
        Integer[] numArr;
        int i15;
        int size3;
        int i16;
        Integer[] numArr2;
        int iIntValue;
        int i17;
        Integer num;
        int iIntValue2;
        int size4;
        int i18;
        ArrayList arrayList3;
        InterfaceC10641b interfaceC10641b2;
        int i19;
        int i21;
        int i22;
        InterfaceC10641b interfaceC10641b3;
        int size5;
        int i23;
        boolean z9;
        C6283b c6283b;
        int i24;
        int size6;
        int i25;
        int i26;
        int i27;
        InterfaceC10641b interfaceC10641b4;
        int i28;
        boolean z11;
        int i29;
        Object obj;
        C6309w c6309w4;
        long j13;
        long j14;
        int i31;
        long jM19980b2;
        long j15;
        float fM19981c2;
        long jM19980b3;
        float fM19981c3;
        int length;
        int i32;
        boolean z12;
        boolean z13;
        CharSequence charSequence2;
        C8493b c8493b;
        this.f36823a = str;
        this.f36824b = c6286c0;
        this.f36825c = list;
        this.f36826d = list2;
        this.f36827e = interfaceC7773d;
        this.f36828f = interfaceC10641b;
        float fMo122b = interfaceC10641b.mo122b();
        C8828e c8828e = new C8828e(1);
        ((TextPaint) c8828e).density = fMo122b;
        c8828e.f36831b = C10007h.f40941b;
        c8828e.f36832c = 3;
        c8828e.f36833d = C7050g0.f30176d;
        this.f36829s = c8828e;
        C6302p c6302p = c6286c0.f27783c;
        C8114d c8114d = C8831h.f36840a;
        C8114d c8114d2 = C8831h.f36840a;
        InterfaceC9698z1 interfaceC9698z1M17200q = (InterfaceC9698z1) c8114d2.f34309b;
        if (interfaceC9698z1M17200q == null) {
            if (C7801h.m16534c()) {
                interfaceC9698z1M17200q = c8114d2.m17200q();
                c8114d2.f34309b = interfaceC9698z1M17200q;
            } else {
                interfaceC9698z1M17200q = AbstractC8832i.f36841a;
            }
        }
        this.f36821Q = ((Boolean) interfaceC9698z1M17200q.getValue()).booleanValue();
        int i33 = c6286c0.f27782b.f27805b;
        C8493b c8493b2 = c6286c0.f27781a.f27896k;
        if (i33 == 4) {
            i11 = 2;
        } else if (i33 == 5) {
            i11 = 3;
        } else if (i33 == 1) {
            i11 = 0;
        } else if (i33 == 2) {
            i11 = 1;
        } else {
            if (i33 != 3 && i33 != Integer.MIN_VALUE) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((c8493b2 == null || (locale = ((C8492a) c8493b2.f36008a.get(0)).f36006a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i11 = 2;
            } else {
                i11 = 3;
            }
        }
        this.f36822X = i11;
        C8826c c8826c = new C8826c(this);
        C10013n c10013n = c6286c0.f27782b.f27812i;
        c10013n = c10013n == null ? C10013n.f40952c : c10013n;
        c8828e.setFlags(c10013n.f40955b ? c8828e.getFlags() | 128 : c8828e.getFlags() & (-129));
        int i34 = c10013n.f40954a;
        if (i34 == 1) {
            c8828e.setFlags(c8828e.getFlags() | 64);
            c8828e.setHinting(0);
        } else if (i34 == 2) {
            c8828e.getFlags();
            c8828e.setHinting(1);
        } else if (i34 == 3) {
            c8828e.getFlags();
            c8828e.setHinting(0);
        } else {
            c8828e.getFlags();
        }
        C6309w c6309w5 = c6286c0.f27781a;
        boolean zIsEmpty = list.isEmpty();
        long j16 = c6309w5.f27887b;
        String str2 = c6309w5.f27892g;
        C8493b c8493b3 = c6309w5.f27896k;
        InterfaceC10010k interfaceC10010k = c6309w5.f27886a;
        C10011l c10011l = c6309w5.f27895j;
        long j17 = c6309w5.f27893h;
        long jM19980b4 = C10651l.m19980b(j16);
        if (C10652m.m19983a(jM19980b4, 4294967296L)) {
            c8828e.setTextSize(interfaceC10641b.mo121Z(j16));
        } else if (C10652m.m19983a(jM19980b4, 8589934592L)) {
            c8828e.setTextSize(C10651l.m19981c(j16) * c8828e.getTextSize());
        }
        AbstractC7786q abstractC7786q2 = c6309w5.f27891f;
        if (abstractC7786q2 != null || c6309w5.f27889d != null || c6309w5.f27888c != null) {
            C7780k c7780k = c6309w5.f27888c;
            c7780k = c7780k == null ? C7780k.f32541c : c7780k;
            C7778i c7778i = c6309w5.f27889d;
            int i35 = c7778i != null ? c7778i.f32538a : 0;
            C7779j c7779j = c6309w5.f27890e;
            C7788s c7788sM16454b = ((C7775f) interfaceC7773d).m16454b(abstractC7786q2, c7780k, i35, c7779j != null ? c7779j.f32539a : 1);
            if (c7788sM16454b instanceof C7788s) {
                Object obj2 = c7788sM16454b.f32555a;
                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj2;
            } else {
                C7238b c7238b = new C7238b(c7788sM16454b, this.f36820M);
                this.f36820M = c7238b;
                Object obj3 = c7238b.f30699d;
                AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type android.graphics.Typeface");
                typeface = (Typeface) obj3;
            }
            c8828e.setTypeface(typeface);
        }
        if (c8493b3 != null) {
            C8493b c8493b4 = C8493b.f36007c;
            C7238b c7238b2 = AbstractC8494c.f36010a;
            c7238b2.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((C10736h) c7238b2.f30699d)) {
                try {
                    c8493b = (C8493b) c7238b2.f30698c;
                    if (c8493b == null || localeList != ((LocaleList) c7238b2.f30697b)) {
                        int size7 = localeList.size();
                        ArrayList arrayList4 = new ArrayList(size7);
                        for (int i36 = 0; i36 < size7; i36++) {
                            arrayList4.add(new C8492a(localeList.get(i36)));
                        }
                        c8493b = new C8493b(arrayList4);
                        c7238b2.f30697b = localeList;
                        c7238b2.f30698c = c8493b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!c8493b3.equals(c8493b)) {
                C9390a.f38698a.m18530b(c8828e, c8493b3);
            }
        }
        if (str2 != null && !str2.equals("")) {
            c8828e.setFontFeatureSettings(str2);
        }
        if (c10011l != null && !c10011l.equals(C10011l.f40946c)) {
            c8828e.setTextScaleX(c8828e.getTextScaleX() * c10011l.f40947a);
            c8828e.setTextSkewX(c8828e.getTextSkewX() + c10011l.f40948b);
        }
        c8828e.m18074d(interfaceC10010k.mo19279a());
        c8828e.m18073c(interfaceC10010k.mo19280b(), 9205357640488583168L, interfaceC10010k.mo19281c());
        c8828e.m18076f(c6309w5.f27899n);
        c8828e.m18077g(c6309w5.f27898m);
        c8828e.m18075e(c6309w5.f27900o);
        if (!C10652m.m19983a(C10651l.m19980b(j17), 4294967296L) || C10651l.m19981c(j17) == 0.0f) {
            j11 = j17;
            if (C10652m.m19983a(C10651l.m19980b(j11), 8589934592L)) {
                c8828e.setLetterSpacing(C10651l.m19981c(j11));
            }
        } else {
            float textScaleX = c8828e.getTextScaleX() * c8828e.getTextSize();
            j11 = j17;
            float fMo121Z = interfaceC10641b.mo121Z(j11);
            if (textScaleX != 0.0f) {
                c8828e.setLetterSpacing(fMo121Z / textScaleX);
            }
        }
        long j18 = c6309w5.f27897l;
        C10000a c10000a = c6309w5.f27894i;
        boolean z14 = (zIsEmpty || !C10652m.m19983a(C10651l.m19980b(j11), 4294967296L) || C10651l.m19981c(j11) == 0.0f) ? false : true;
        long j19 = C7064p.f30210g;
        boolean z15 = (C7064p.m15307c(j18, j19) || C7064p.m15307c(j18, C7064p.f30209f)) ? false : true;
        boolean z16 = (c10000a == null || Float.compare(c10000a.f40931a, 0.0f) == 0) ? false : true;
        C6309w c6309w6 = (z14 || z15 || z16) ? new C6309w(0L, 0L, (C7780k) null, (C7778i) null, (C7779j) null, (AbstractC7786q) null, (String) null, z14 ? j11 : C10651l.f42531c, z16 ? c10000a : null, (C10011l) null, (C8493b) null, z15 ? j18 : j19, (C10007h) null, (C7050g0) null, 63103) : null;
        if (c6309w6 != null) {
            int size8 = list.size() + 1;
            arrayList = new ArrayList(size8);
            int i37 = 0;
            while (i37 < size8) {
                arrayList.add(i37 == 0 ? new C6283b(0, this.f36823a.length(), c6309w6) : (C6283b) this.f36825c.get(i37 - 1));
                i37++;
            }
        } else {
            arrayList = list;
        }
        String str3 = this.f36823a;
        float textSize = this.f36829s.getTextSize();
        C6286c0 c6286c1 = this.f36824b;
        List list3 = this.f36826d;
        InterfaceC10641b interfaceC10641b5 = this.f36828f;
        boolean z17 = this.f36821Q;
        C8824a c8824a = AbstractC8825b.f36816a;
        if (z17 && C7801h.m16534c()) {
            C6302p c6302p2 = c6286c1.f27783c;
            if (c6302p2 != null) {
                C6301o c6301o = c6302p2.f27815a;
            }
            CharSequence charSequenceM16538f = C7801h.m16533a().m16538f(0, str3.length(), 0, str3);
            AbstractC6405j.m14275c(charSequenceM16538f);
            charSequence = charSequenceM16538f;
        } else {
            charSequence = str3;
        }
        if (arrayList.isEmpty() && list3.isEmpty() && AbstractC6405j.m14274b(c6286c1.f27782b.f27807d, C10012m.f40949c)) {
            charSequence2 = charSequence;
            if (!AbstractC12432ha.m21945c(c6286c1.f27782b.f27806c)) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                c6309w = c6286c1.f27781a;
                C6299m c6299m = c6286c1.f27782b;
                if (AbstractC6405j.m14274b(c6309w.f27898m, C10007h.f40942c)) {
                    spannableString.setSpan(AbstractC8825b.f36816a, 0, str3.length(), 33);
                }
                c10004e = c6299m.f27809f;
                if (c10004e == null) {
                }
                j12 = c6299m.f27806c;
                jM19980b = C10651l.m19980b(j12);
                if (C10652m.m19983a(jM19980b, 4294967296L)) {
                    if (interfaceC10641b5.mo117J() > 1.05d) {
                        fM19981c = (C10651l.m19981c(j12) / C10651l.m19981c(interfaceC10641b5.mo125y(textSize))) * textSize;
                    } else {
                        fM19981c = interfaceC10641b5.mo121Z(j12);
                    }
                } else if (C10652m.m19983a(jM19980b, 8589934592L)) {
                    fM19981c = C10651l.m19981c(j12) * textSize;
                } else {
                    fM19981c = Float.NaN;
                }
                f11 = fM19981c;
                if (Float.isNaN(f11)) {
                    i12 = 0;
                } else {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i38 = length;
                    i32 = c10004e.f40939b;
                    if ((i32 & 1) > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((i32 & 16) > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    i12 = 0;
                    spannableString.setSpan(new C7082g(f11, i38, z12, z13, c10004e.f40938a), 0, spannableString.length(), 33);
                }
                c10012m = c6299m.f27807d;
                if (c10012m != null) {
                    j13 = c10012m.f40951b;
                    j14 = c10012m.f40950a;
                    i31 = i12;
                    if (C10651l.m19979a(j14, AbstractC12432ha.m21944b(i31))) {
                        jM19980b2 = C10651l.m19980b(j14);
                        if (C10652m.m19983a(jM19980b2, 4294967296L)) {
                            fM19981c2 = interfaceC10641b5.mo121Z(j14);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (C10652m.m19983a(jM19980b2, 8589934592L)) {
                                fM19981c2 = C10651l.m19981c(j14) * textSize;
                            } else {
                                fM19981c2 = 0.0f;
                            }
                        }
                        jM19980b3 = C10651l.m19980b(j13);
                        if (C10652m.m19983a(jM19980b3, 4294967296L)) {
                            fM19981c3 = interfaceC10641b5.mo121Z(j13);
                        } else if (C10652m.m19983a(jM19980b3, j15)) {
                            fM19981c3 = C10651l.m19981c(j13) * textSize;
                        } else {
                            fM19981c3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM19981c2), (int) Math.ceil(fM19981c3)), 0, spannableString.length(), 33);
                    } else {
                        jM19980b2 = C10651l.m19980b(j14);
                        if (C10652m.m19983a(jM19980b2, 4294967296L)) {
                            fM19981c2 = interfaceC10641b5.mo121Z(j14);
                            j15 = 8589934592L;
                        } else {
                            j15 = 8589934592L;
                            if (C10652m.m19983a(jM19980b2, 8589934592L)) {
                                fM19981c2 = C10651l.m19981c(j14) * textSize;
                            } else {
                                fM19981c2 = 0.0f;
                            }
                        }
                        jM19980b3 = C10651l.m19980b(j13);
                        if (C10652m.m19983a(jM19980b3, 4294967296L)) {
                            fM19981c3 = interfaceC10641b5.mo121Z(j13);
                        } else if (C10652m.m19983a(jM19980b3, j15)) {
                            fM19981c3 = C10651l.m19981c(j13) * textSize;
                        } else {
                            fM19981c3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM19981c2), (int) Math.ceil(fM19981c3)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                for (i13 = 0; i13 < size; i13++) {
                    obj = arrayList.get(i13);
                    Object obj4 = ((C6283b) obj).f27769a;
                    c6309w4 = (C6309w) obj4;
                    if (c6309w4.f27891f == null) {
                        arrayList2.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                c6309w2 = c6286c1.f27781a;
                abstractC7786q = c6309w2.f27891f;
                if (abstractC7786q != null) {
                    c6309w3 = new C6309w(0L, 0L, c6309w2.f27888c, c6309w2.f27889d, c6309w2.f27890e, abstractC7786q, (String) null, 0L, (C10000a) null, (C10011l) null, (C8493b) null, 0L, (C10007h) null, (C7050g0) null, 65475);
                } else {
                    c6309w3 = new C6309w(0L, 0L, c6309w2.f27888c, c6309w2.f27889d, c6309w2.f27890e, abstractC7786q, (String) null, 0L, (C10000a) null, (C10011l) null, (C8493b) null, 0L, (C10007h) null, (C7050g0) null, 65475);
                }
                c3662o0 = new C3662o0(2, spannableString, c8826c);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i14 = size2 * 2;
                    numArr = new Integer[i14];
                    for (i15 = 0; i15 < i14; i15++) {
                        numArr[i15] = 0;
                    }
                    size3 = arrayList2.size();
                    for (i16 = 0; i16 < size3; i16++) {
                        C6283b c6283b2 = (C6283b) arrayList2.get(i16);
                        numArr[i16] = Integer.valueOf(c6283b2.f27770b);
                        numArr[i16 + size2] = Integer.valueOf(c6283b2.f27771c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    iIntValue = ((Number) AbstractC7329l.m15705v(numArr)).intValue();
                    i17 = 0;
                    while (i17 < i14) {
                        num = numArr[i17];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            interfaceC10641b2 = interfaceC10641b5;
                            i19 = i14;
                        } else {
                            size4 = arrayList2.size();
                            i18 = 0;
                            while (i18 < size4) {
                                ArrayList arrayList5 = arrayList2;
                                C6283b c6283b3 = (C6283b) arrayList2.get(i18);
                                InterfaceC10641b interfaceC10641b6 = interfaceC10641b5;
                                i21 = c6283b3.f27770b;
                                int i39 = i14;
                                i22 = c6283b3.f27771c;
                                if (i21 == i22) {
                                }
                                i18++;
                                arrayList2 = arrayList5;
                                i14 = i39;
                                interfaceC10641b5 = interfaceC10641b6;
                            }
                            arrayList3 = arrayList2;
                            interfaceC10641b2 = interfaceC10641b5;
                            i19 = i14;
                            if (c6309w3 != null) {
                                c3662o0.invoke(c6309w3, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i17++;
                        c6309w3 = c6309w3;
                        arrayList2 = arrayList3;
                        i14 = i19;
                        interfaceC10641b5 = interfaceC10641b2;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C6309w c6309w7 = (C6309w) ((C6283b) arrayList2.get(0)).f27769a;
                    c3662o0.invoke(c6309w3 != null ? c6309w3.m14138c(c6309w7) : c6309w7, Integer.valueOf(((C6283b) arrayList2.get(0)).f27770b), Integer.valueOf(((C6283b) arrayList2.get(0)).f27771c));
                }
                interfaceC10641b3 = interfaceC10641b5;
                size5 = arrayList.size();
                i23 = 0;
                z9 = false;
                while (i23 < size5) {
                    C6283b c6283b4 = (C6283b) arrayList.get(i23);
                    i27 = c6283b4.f27770b;
                    Object obj5 = c6283b4.f27769a;
                    int i41 = c6283b4.f27771c;
                    if (i27 >= 0) {
                        size5 = size5;
                        interfaceC10641b4 = interfaceC10641b3;
                    } else {
                        size5 = size5;
                        interfaceC10641b4 = interfaceC10641b3;
                    }
                    i23++;
                    size5 = size5;
                    interfaceC10641b3 = interfaceC10641b4;
                }
                InterfaceC10641b interfaceC10641b7 = interfaceC10641b3;
                if (z9) {
                    size6 = arrayList.size();
                    for (i25 = 0; i25 < size6; i25++) {
                        C6283b c6283b5 = (C6283b) arrayList.get(i25);
                        i26 = c6283b5.f27770b;
                        int i42 = c6283b5.f27771c;
                        C6309w c6309w8 = (C6309w) c6283b5.f27769a;
                        if (i26 < 0) {
                        }
                    }
                }
                charSequence2 = spannableString;
                if (list3.size() > 0) {
                    c6283b = (C6283b) list3.get(0);
                    if (c6283b.f27769a == null) {
                        throw new ClassCastException();
                    }
                    for (Object obj6 : spannableString.getSpans(c6283b.f27770b, c6283b.f27771c, C7813t.class)) {
                        spannableString.removeSpan((C7813t) obj6);
                    }
                    throw null;
                }
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            c6309w = c6286c1.f27781a;
            C6299m c6299m2 = c6286c1.f27782b;
            if (AbstractC6405j.m14274b(c6309w.f27898m, C10007h.f40942c)) {
                spannableString.setSpan(AbstractC8825b.f36816a, 0, str3.length(), 33);
            }
            c10004e = c6299m2.f27809f;
            c10004e = c10004e == null ? C10004e.f40937c : c10004e;
            j12 = c6299m2.f27806c;
            jM19980b = C10651l.m19980b(j12);
            if (C10652m.m19983a(jM19980b, 4294967296L)) {
                if (interfaceC10641b5.mo117J() > 1.05d) {
                    fM19981c = (C10651l.m19981c(j12) / C10651l.m19981c(interfaceC10641b5.mo125y(textSize))) * textSize;
                } else {
                    fM19981c = interfaceC10641b5.mo121Z(j12);
                }
            } else if (C10652m.m19983a(jM19980b, 8589934592L)) {
                fM19981c = C10651l.m19981c(j12) * textSize;
            } else {
                fM19981c = Float.NaN;
            }
            f11 = fM19981c;
            if (Float.isNaN(f11)) {
                if (spannableString.length() == 0 && AbstractC12165o.m21649D(spannableString) != '\n') {
                    length = spannableString.length();
                } else {
                    length = spannableString.length() + 1;
                }
                int i310 = length;
                i32 = c10004e.f40939b;
                if ((i32 & 1) > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i32 & 16) > 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i12 = 0;
                spannableString.setSpan(new C7082g(f11, i310, z12, z13, c10004e.f40938a), 0, spannableString.length(), 33);
            } else {
                i12 = 0;
            }
            c10012m = c6299m2.f27807d;
            if (c10012m != null) {
                j13 = c10012m.f40951b;
                j14 = c10012m.f40950a;
                i31 = i12;
                if ((C10651l.m19979a(j14, AbstractC12432ha.m21944b(i31)) || !C10651l.m19979a(j13, AbstractC12432ha.m21944b(i31))) && !AbstractC12432ha.m21945c(j14) && !AbstractC12432ha.m21945c(j13)) {
                    jM19980b2 = C10651l.m19980b(j14);
                    if (C10652m.m19983a(jM19980b2, 4294967296L)) {
                        fM19981c2 = interfaceC10641b5.mo121Z(j14);
                        j15 = 8589934592L;
                    } else {
                        j15 = 8589934592L;
                        if (C10652m.m19983a(jM19980b2, 8589934592L)) {
                            fM19981c2 = C10651l.m19981c(j14) * textSize;
                        } else {
                            fM19981c2 = 0.0f;
                        }
                    }
                    jM19980b3 = C10651l.m19980b(j13);
                    if (C10652m.m19983a(jM19980b3, 4294967296L)) {
                        fM19981c3 = interfaceC10641b5.mo121Z(j13);
                    } else if (C10652m.m19983a(jM19980b3, j15)) {
                        fM19981c3 = C10651l.m19981c(j13) * textSize;
                    } else {
                        fM19981c3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM19981c2), (int) Math.ceil(fM19981c3)), 0, spannableString.length(), 33);
                }
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i13 < size) {
                obj = arrayList.get(i13);
                Object obj7 = ((C6283b) obj).f27769a;
                c6309w4 = (C6309w) obj7;
                if (c6309w4.f27891f == null || c6309w4.f27889d != null || c6309w4.f27888c != null || ((C6309w) obj7).f27890e != null) {
                    arrayList2.add(obj);
                }
            }
            c6309w2 = c6286c1.f27781a;
            abstractC7786q = c6309w2.f27891f;
            if (abstractC7786q != null && c6309w2.f27889d == null && c6309w2.f27888c == null && c6309w2.f27890e == null) {
                c6309w3 = null;
            } else {
                c6309w3 = new C6309w(0L, 0L, c6309w2.f27888c, c6309w2.f27889d, c6309w2.f27890e, abstractC7786q, (String) null, 0L, (C10000a) null, (C10011l) null, (C8493b) null, 0L, (C10007h) null, (C7050g0) null, 65475);
            }
            c3662o0 = new C3662o0(2, spannableString, c8826c);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i14 = size2 * 2;
                numArr = new Integer[i14];
                while (i15 < i14) {
                    numArr[i15] = 0;
                }
                size3 = arrayList2.size();
                while (i16 < size3) {
                    C6283b c6283b6 = (C6283b) arrayList2.get(i16);
                    numArr[i16] = Integer.valueOf(c6283b6.f27770b);
                    numArr[i16 + size2] = Integer.valueOf(c6283b6.f27771c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                iIntValue = ((Number) AbstractC7329l.m15705v(numArr)).intValue();
                i17 = 0;
                while (i17 < i14) {
                    num = numArr[i17];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        interfaceC10641b2 = interfaceC10641b5;
                        i19 = i14;
                    } else {
                        size4 = arrayList2.size();
                        i18 = 0;
                        while (i18 < size4) {
                            ArrayList arrayList6 = arrayList2;
                            C6283b c6283b7 = (C6283b) arrayList2.get(i18);
                            InterfaceC10641b interfaceC10641b8 = interfaceC10641b5;
                            i21 = c6283b7.f27770b;
                            int i311 = i14;
                            i22 = c6283b7.f27771c;
                            if (i21 == i22 && AbstractC6287d.m14131b(iIntValue, iIntValue2, i21, i22)) {
                                C6309w c6309w9 = (C6309w) c6283b7.f27769a;
                                c6309w3 = c6309w3 != null ? c6309w3.m14138c(c6309w9) : c6309w9;
                            }
                            i18++;
                            arrayList2 = arrayList6;
                            i14 = i311;
                            interfaceC10641b5 = interfaceC10641b8;
                        }
                        arrayList3 = arrayList2;
                        interfaceC10641b2 = interfaceC10641b5;
                        i19 = i14;
                        if (c6309w3 != null) {
                            c3662o0.invoke(c6309w3, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i17++;
                    c6309w3 = c6309w3;
                    arrayList2 = arrayList3;
                    i14 = i19;
                    interfaceC10641b5 = interfaceC10641b2;
                }
            } else if (!arrayList2.isEmpty()) {
                C6309w c6309w10 = (C6309w) ((C6283b) arrayList2.get(0)).f27769a;
                c3662o0.invoke(c6309w3 != null ? c6309w3.m14138c(c6309w10) : c6309w10, Integer.valueOf(((C6283b) arrayList2.get(0)).f27770b), Integer.valueOf(((C6283b) arrayList2.get(0)).f27771c));
            }
            interfaceC10641b3 = interfaceC10641b5;
            size5 = arrayList.size();
            i23 = 0;
            z9 = false;
            while (i23 < size5) {
                C6283b c6283b8 = (C6283b) arrayList.get(i23);
                i27 = c6283b8.f27770b;
                Object obj8 = c6283b8.f27769a;
                int i43 = c6283b8.f27771c;
                if (i27 >= 0 || i27 >= spannableString.length() || i43 <= i27 || i43 > spannableString.length()) {
                    size5 = size5;
                    interfaceC10641b4 = interfaceC10641b3;
                } else {
                    int i44 = c6283b8.f27770b;
                    int i45 = c6283b8.f27771c;
                    C6309w c6309w11 = (C6309w) obj8;
                    C10000a c10000a2 = c6309w11.f27894i;
                    long j21 = c6309w11.f27893h;
                    InterfaceC10010k interfaceC10010k2 = c6309w11.f27886a;
                    if (c10000a2 != null) {
                        spannableString.setSpan(new C7076a(c10000a2.f40931a, 0), i44, i45, 33);
                    }
                    AbstractC11794l8.m21100a(spannableString, interfaceC10010k2.mo19279a(), i44, i45);
                    AbstractC7044d0 abstractC7044d0Mo19280b = interfaceC10010k2.mo19280b();
                    float fMo19281c = interfaceC10010k2.mo19281c();
                    if (abstractC7044d0Mo19280b != null) {
                        if (abstractC7044d0Mo19280b instanceof C7056j0) {
                            AbstractC11794l8.m21100a(spannableString, ((C7056j0) abstractC7044d0Mo19280b).f30196b, i44, i45);
                        } else {
                            spannableString.setSpan(new C9709b((AbstractC7061m) abstractC7044d0Mo19280b, fMo19281c), i44, i45, 33);
                        }
                    }
                    C10007h c10007h = c6309w11.f27898m;
                    if (c10007h != null) {
                        int i46 = c10007h.f40943a;
                        C7085j c7085j = new C7085j((i46 | 1) == i46, (i46 | 2) == i46);
                        i28 = 33;
                        spannableString.setSpan(c7085j, i44, i45, 33);
                    } else {
                        i28 = 33;
                    }
                    AbstractC11794l8.m21101b(spannableString, c6309w11.f27887b, interfaceC10641b3, i44, i45);
                    interfaceC10641b4 = interfaceC10641b3;
                    String str4 = c6309w11.f27892g;
                    if (str4 != null) {
                        spannableString.setSpan(new C7077b(0, str4), i44, i45, i28);
                    }
                    C10011l c10011l2 = c6309w11.f27895j;
                    if (c10011l2 != null) {
                        spannableString.setSpan(new ScaleXSpan(c10011l2.f40947a), i44, i45, i28);
                        z11 = true;
                        spannableString.setSpan(new C7076a(c10011l2.f40948b, 1), i44, i45, i28);
                    } else {
                        z11 = true;
                    }
                    C8493b c8493b5 = c6309w11.f27896k;
                    if (c8493b5 != null) {
                        spannableString.setSpan(C9390a.f38698a.m18529a(c8493b5), i44, i45, i28);
                    }
                    long j22 = c6309w11.f27897l;
                    if (j22 != 16) {
                        spannableString.setSpan(new BackgroundColorSpan(AbstractC7044d0.m15280t(j22)), i44, i45, 33);
                    }
                    C7050g0 c7050g0 = c6309w11.f27899n;
                    if (c7050g0 != null) {
                        long j23 = c7050g0.f30178b;
                        int iM15280t = AbstractC7044d0.m15280t(c7050g0.f30177a);
                        float fM14522d = C6518c.m14522d(j23);
                        float fM14523e = C6518c.m14523e(j23);
                        float f12 = c7050g0.f30179c;
                        C7084i c7084i = new C7084i(iM15280t, fM14522d, fM14523e, f12 == 0.0f ? Float.MIN_VALUE : f12);
                        i29 = 33;
                        spannableString.setSpan(c7084i, i44, i45, 33);
                    } else {
                        i29 = 33;
                    }
                    AbstractC7764c abstractC7764c = c6309w11.f27900o;
                    if (abstractC7764c != null) {
                        spannableString.setSpan(new C9708a(abstractC7764c), i44, i45, i29);
                    }
                    if (C10652m.m19983a(C10651l.m19980b(j21), 4294967296L) || C10652m.m19983a(C10651l.m19980b(j21), 8589934592L)) {
                        z9 = z11;
                    }
                }
                i23++;
                size5 = size5;
                interfaceC10641b3 = interfaceC10641b4;
            }
            InterfaceC10641b interfaceC10641b9 = interfaceC10641b3;
            if (z9) {
                size6 = arrayList.size();
                while (i25 < size6) {
                    C6283b c6283b9 = (C6283b) arrayList.get(i25);
                    i26 = c6283b9.f27770b;
                    int i47 = c6283b9.f27771c;
                    C6309w c6309w12 = (C6309w) c6283b9.f27769a;
                    if (i26 < 0 && i26 < spannableString.length() && i47 > i26 && i47 <= spannableString.length()) {
                        long j24 = c6309w12.f27893h;
                        long jM19980b5 = C10651l.m19980b(j24);
                        Object c7081f = C10652m.m19983a(jM19980b5, 4294967296L) ? new C7081f(interfaceC10641b9.mo121Z(j24)) : C10652m.m19983a(jM19980b5, 8589934592L) ? new C7080e(C10651l.m19981c(j24)) : null;
                        if (c7081f != null) {
                            spannableString.setSpan(c7081f, i26, i47, 33);
                        }
                    }
                }
            }
            charSequence2 = spannableString;
            if (list3.size() > 0) {
                c6283b = (C6283b) list3.get(0);
                if (c6283b.f27769a == null) {
                    throw new ClassCastException();
                }
                while (i24 < r1) {
                    spannableString.removeSpan((C7813t) obj6);
                }
                throw null;
            }
        }
        this.f36818H = charSequence2;
        this.f36819L = new C6533j(charSequence2, this.f36829s, this.f36822X);
    }

    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: a */
    public final boolean mo428a() {
        C7238b c7238b = this.f36820M;
        if (c7238b != null ? c7238b.m15542A() : false) {
            return true;
        }
        if (!this.f36821Q) {
            C6302p c6302p = this.f36824b.f27783c;
            C8114d c8114d = C8831h.f36840a;
            C8114d c8114d2 = C8831h.f36840a;
            InterfaceC9698z1 interfaceC9698z1M17200q = (InterfaceC9698z1) c8114d2.f34309b;
            if (interfaceC9698z1M17200q == null) {
                if (C7801h.m16534c()) {
                    interfaceC9698z1M17200q = c8114d2.m17200q();
                    c8114d2.f34309b = interfaceC9698z1M17200q;
                } else {
                    interfaceC9698z1M17200q = AbstractC8832i.f36841a;
                }
            }
            if (((Boolean) interfaceC9698z1M17200q.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: d */
    public final float mo431d() {
        C6533j c6533j = this.f36819L;
        if (!Float.isNaN(c6533j.f28631e)) {
            return c6533j.f28631e;
        }
        CharSequence charSequence = c6533j.f28627a;
        TextPaint textPaint = c6533j.f28628b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new C6530g(charSequence, charSequence.length()));
        PriorityQueue<Pair> priorityQueue = new PriorityQueue(10, new C0091c(6));
        int i11 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i11), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.f28132b).intValue() - ((Number) pair.f28131a).intValue() < next - i11) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i11), Integer.valueOf(next)));
                }
            }
            i11 = next;
        }
        float fMax = 0.0f;
        for (Pair pair2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) pair2.f28131a).intValue(), ((Number) pair2.f28132b).intValue(), textPaint));
        }
        c6533j.f28631e = fMax;
        return fMax;
    }

    @Override // p256k2.InterfaceC6298l
    /* JADX INFO: renamed from: e */
    public final float mo432e() {
        return this.f36819L.m14571a();
    }
}
