package f10;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.fragment.app.C0436e0;
import b50.AbstractC1064d;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import e10.InterfaceC4167a;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p083d4.C3905q0;
import p256k2.AbstractC6281a;
import p256k2.C6286c0;
import p256k2.C6299m;
import p256k2.C6302p;
import p256k2.C6309w;
import p274l1.C6519d;
import p274l1.C6521f;
import p275l2.AbstractC6545v;
import p275l2.C6533j;
import p275l2.C6543t;
import p275l2.C6544u;
import p299m1.AbstractC7041c;
import p299m1.InterfaceC7062n;
import p300m2.C7078c;
import p300m2.C7083h;
import p413r2.AbstractC8825b;
import p413r2.C8824a;
import p413r2.C8827d;
import p413r2.C8828e;
import p452t2.C9709b;
import p467u2.EnumC10005f;
import p494v2.C10640a;
import p494v2.C10651l;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12432ha;
import x00.C11592b;

/* JADX INFO: renamed from: f10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4522a implements InterfaceC4524c {

    /* JADX INFO: renamed from: a */
    public int f22182a;

    /* JADX INFO: renamed from: b */
    public long f22183b;

    /* JADX INFO: renamed from: c */
    public Object f22184c;

    /* JADX INFO: renamed from: d */
    public Object f22185d;

    /* JADX INFO: renamed from: e */
    public Object f22186e;

    /* JADX INFO: renamed from: f */
    public Object f22187f;

    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x0157  */
    public C4522a(C8827d c8827d, int i11, boolean z9, long j11) {
        int i12;
        int i13;
        TextUtils.TruncateAt truncateAt;
        C9709b[] c9709bArr;
        Object obj;
        C6519d c6519d;
        float fM14585g;
        this.f22184c = c8827d;
        this.f22182a = i11;
        this.f22183b = j11;
        if (C10640a.m19966i(j11) != 0 || C10640a.m19967j(j11) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        C6286c0 c6286c0 = c8827d.f36824b;
        CharSequence charSequence = c8827d.f36818H;
        Object obj2 = charSequence;
        if (z9) {
            obj2 = charSequence;
            if (!C10651l.m19979a(c6286c0.f27781a.f27893h, AbstractC12432ha.m21944b(0))) {
                obj2 = charSequence;
                if (!C10651l.m19979a(c6286c0.f27781a.f27893h, C10651l.f42531c)) {
                    int i14 = c6286c0.f27782b.f27804a;
                    obj2 = charSequence;
                    obj2 = charSequence;
                    obj2 = charSequence;
                    if (i14 != Integer.MIN_VALUE && i14 != 5 && i14 != 4) {
                        int length = charSequence.length();
                        obj2 = charSequence;
                        if (length != 0) {
                            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                            spannableString.setSpan(new C7078c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                            obj2 = spannableString;
                        }
                    }
                }
            }
        }
        this.f22186e = obj2;
        C6299m c6299m = c6286c0.f27782b;
        C6309w c6309w = c6286c0.f27781a;
        int i15 = c6299m.f27804a;
        int i16 = 3;
        int i17 = i15 == 1 ? 3 : i15 == 2 ? 4 : i15 == 3 ? 2 : (i15 != 5 && i15 == 6) ? 1 : 0;
        int i18 = i15 == 4 ? 1 : 0;
        int i19 = c6299m.f27811h == 2 ? 4 : 0;
        int i21 = c6299m.f27810g;
        int i22 = i21 & ScoverState.TYPE_NFC_SMART_COVER;
        if (i22 == 1) {
            i12 = 0;
        } else if (i22 == 2) {
            i12 = 1;
        } else if (i22 == 3) {
            i12 = 2;
        } else {
            i12 = 0;
        }
        int i23 = (i21 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
        if (i23 == 1) {
            i16 = 0;
        } else if (i23 == 2) {
            i16 = 1;
        } else if (i23 == 3) {
            i16 = 2;
        } else if (i23 != 4) {
            i16 = 0;
        }
        int i24 = (i21 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
        int i25 = (i24 != 1 && i24 == 2) ? 1 : 0;
        if (z9) {
            int i26 = i17;
            truncateAt = TextUtils.TruncateAt.END;
            i13 = i26;
        } else {
            i13 = i17;
            truncateAt = null;
        }
        C6544u c6544uM11939c = m11939c(i13, i18, truncateAt, i11, i19, i12, i16, i25);
        int i27 = c6544uM11939c.f28657e;
        if (z9) {
            int i28 = i13;
            if (c6544uM11939c.m14579a() <= C10640a.m19964g(j11) || i11 <= 1) {
                this.f22185d = c6544uM11939c;
            } else {
                int iM19964g = C10640a.m19964g(j11);
                for (int i29 = 0; i29 < i27; i29++) {
                    if (c6544uM11939c.m14582d(i29) > iM19964g) {
                        i27 = i29;
                        break;
                    }
                }
                if (i27 >= 0 && i27 != this.f22182a) {
                    c6544uM11939c = m11939c(i28, i18, truncateAt, i27 < 1 ? 1 : i27, i19, i12, i16, i25);
                }
                this.f22185d = c6544uM11939c;
            }
        } else {
            this.f22185d = c6544uM11939c;
        }
        ((C8827d) this.f22184c).f36829s.m18073c(c6309w.f27886a.mo19280b(), AbstractC11304sd.m20561a(m11942f(), m11941e()), c6309w.f27886a.mo19281c());
        Layout layout = ((C6544u) this.f22185d).f28656d;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            AbstractC6405j.m14276d(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), C9709b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                AbstractC6405j.m14276d(text2, "null cannot be cast to non-null type android.text.Spanned");
                c9709bArr = (C9709b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), C9709b.class);
            } else {
                c9709bArr = null;
            }
        } else {
            c9709bArr = null;
        }
        if (c9709bArr != null) {
            C3905q0 c3905q0M14280h = AbstractC6405j.m14280h(c9709bArr);
            while (c3905q0M14280h.hasNext()) {
                ((C9709b) c3905q0M14280h.next()).f40078b.setValue(new C6521f(AbstractC11304sd.m20561a(m11942f(), m11941e())));
            }
        }
        CharSequence charSequence2 = (CharSequence) this.f22186e;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence2;
            Object[] spans = spanned2.getSpans(0, charSequence2.length(), C7083h.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj3 : spans) {
                C7083h c7083h = (C7083h) obj3;
                int spanStart = spanned2.getSpanStart(c7083h);
                int spanEnd = spanned2.getSpanEnd(c7083h);
                int lineForOffset = ((C6544u) this.f22185d).f28656d.getLineForOffset(spanStart);
                boolean z11 = lineForOffset >= this.f22182a;
                boolean z12 = ((C6544u) this.f22185d).f28656d.getEllipsisCount(lineForOffset) > 0 && spanEnd > ((C6544u) this.f22185d).f28656d.getEllipsisStart(lineForOffset);
                boolean z13 = spanEnd > ((C6544u) this.f22185d).m14583e(lineForOffset);
                if (z12 || z13 || z11) {
                    c6519d = null;
                } else {
                    int i31 = AbstractC6281a.f27764a[(((C6544u) this.f22185d).f28656d.isRtlCharAt(spanStart) ? EnumC10005f.Rtl : EnumC10005f.Ltr).ordinal()];
                    if (i31 == 1) {
                        fM14585g = ((C6544u) this.f22185d).m14585g(spanStart, false);
                    } else {
                        if (i31 != 2) {
                            throw new C0436e0(7);
                        }
                        float fM14585g2 = ((C6544u) this.f22185d).m14585g(spanStart, false);
                        if (!c7083h.f30246d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fM14585g = fM14585g2 - c7083h.f30244b;
                    }
                    if (!c7083h.f30246d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f11 = c7083h.f30244b + fM14585g;
                    float fM14581c = ((C6544u) this.f22185d).m14581c(lineForOffset) - c7083h.m15318b();
                    c6519d = new C6519d(fM14585g, fM14581c, f11, c7083h.m15318b() + fM14581c);
                }
                arrayList.add(c6519d);
            }
            obj = arrayList;
        } else {
            obj = C7339v.f30921a;
        }
        this.f22187f = obj;
    }

    @Override // f10.InterfaceC4524c
    /* JADX INFO: renamed from: a */
    public int mo11937a(byte[] bArr, boolean z9) {
        C11592b c11592b = (C11592b) this.f22187f;
        byte[] bArr2 = (byte[]) this.f22185d;
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f22183b > 140737488355328L) {
            return -1;
        }
        if (z9) {
            mo11938b(null);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / bArr2.length;
        c11592b.mo307a(new C1388t0((byte[]) this.f22184c));
        for (int i11 = 0; i11 < length3; i11++) {
            c11592b.mo311e(0, bArr2.length, bArr2);
            c11592b.mo309c(0, bArr2);
            System.arraycopy(bArr2, 0, bArr3, bArr2.length * i11, bArr2.length);
        }
        if (bArr2.length * length3 < length2) {
            c11592b.mo311e(0, bArr2.length, bArr2);
            c11592b.mo309c(0, bArr2);
            System.arraycopy(bArr2, 0, bArr3, bArr2.length * length3, length2 - (length3 * bArr2.length));
        }
        m11943g(null, (byte) 0);
        this.f22183b++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // f10.InterfaceC4524c
    /* JADX INFO: renamed from: b */
    public void mo11938b(byte[] bArr) {
        byte[] bArrM2652m = AbstractC1064d.m2652m(m11940d(), bArr);
        m11943g(bArrM2652m, (byte) 0);
        if (bArrM2652m != null) {
            m11943g(bArrM2652m, (byte) 1);
        }
        this.f22183b = 1L;
    }

    /* JADX INFO: renamed from: c */
    public C6544u m11939c(int i11, int i12, TextUtils.TruncateAt truncateAt, int i13, int i14, int i15, int i16, int i17) {
        CharSequence charSequence = (CharSequence) this.f22186e;
        float fM11942f = m11942f();
        C8827d c8827d = (C8827d) this.f22184c;
        C8828e c8828e = c8827d.f36829s;
        int i18 = c8827d.f36822X;
        C6533j c6533j = c8827d.f36819L;
        C6286c0 c6286c0 = c8827d.f36824b;
        C8824a c8824a = AbstractC8825b.f36816a;
        C6302p c6302p = c6286c0.f27783c;
        return new C6544u(charSequence, fM11942f, c8828e, i11, truncateAt, i18, false, i13, i15, i16, i17, i14, i12, c6533j);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m11940d() {
        byte[] bArrMo11568b = ((InterfaceC4167a) this.f22186e).mo11568b();
        if (bArrMo11568b.length >= (this.f22182a + 7) / 8) {
            return bArrMo11568b;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    /* JADX INFO: renamed from: e */
    public float m11941e() {
        return ((C6544u) this.f22185d).m14579a();
    }

    /* JADX INFO: renamed from: f */
    public float m11942f() {
        return C10640a.m19965h(this.f22183b);
    }

    /* JADX INFO: renamed from: g */
    public void m11943g(byte[] bArr, byte b9) {
        C11592b c11592b = (C11592b) this.f22187f;
        byte[] bArr2 = (byte[]) this.f22184c;
        c11592b.mo307a(new C1388t0(bArr2));
        byte[] bArr3 = (byte[]) this.f22185d;
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo310d(b9);
        if (bArr != null) {
            c11592b.mo311e(0, bArr.length, bArr);
        }
        c11592b.mo309c(0, bArr2);
        c11592b.mo307a(new C1388t0(0, bArr2.length, bArr2));
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo309c(0, bArr3);
    }

    /* JADX INFO: renamed from: h */
    public void m11944h(InterfaceC7062n interfaceC7062n) {
        Canvas canvasM15258a = AbstractC7041c.m15258a(interfaceC7062n);
        C6544u c6544u = (C6544u) this.f22185d;
        if (c6544u.f28655c) {
            canvasM15258a.save();
            canvasM15258a.clipRect(0.0f, 0.0f, m11942f(), m11941e());
        }
        int i11 = c6544u.f28658f;
        if (canvasM15258a.getClipBounds(c6544u.f28666n)) {
            if (i11 != 0) {
                canvasM15258a.translate(0.0f, i11);
            }
            C6543t c6543t = AbstractC6545v.f28668a;
            c6543t.f28652a = canvasM15258a;
            c6544u.f28656d.draw(c6543t);
            if (i11 != 0) {
                canvasM15258a.translate(0.0f, (-1) * i11);
            }
        }
        if (c6544u.f28655c) {
            canvasM15258a.restore();
        }
    }
}
