package p027b4;

import ac.C0222h;
import android.util.SparseBooleanArray;
import androidx.appcompat.widget.ActionMenuView;
import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.AbstractC1987t5;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1758a5;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1878k4;
import com.google.protobuf.C2007v1;
import com.google.protobuf.C2046y4;
import com.google.protobuf.C2058z4;
import com.google.protobuf.EnumC1930o8;
import com.google.protobuf.EnumC2064za;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1942p8;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p005a4.C0099k;
import p077ct.AbstractC3561v;
import p084d5.AbstractC3927a;
import p108e0.C4104d1;
import p108e0.C4147s0;
import p20.C8114d;
import p228j.C5951m0;
import p355os.AbstractC7972b;
import p355os.InterfaceC8002z;
import p463ty.AbstractC9927z;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p491v.C10526g;
import p491v.C10551l;
import p494v2.C10653n;
import p504vm.C10762a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11702e0;
import p578y9.C12615re;
import p578y9.EnumC12648tb;
import p578y9.EnumC12666ub;
import p578y9.InterfaceC12473jg;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: b4.f */
/* JADX INFO: loaded from: classes.dex */
public class C0998f implements InterfaceC1942p8, InterfaceC9958v, InterfaceC8002z, InterfaceC12473jg {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4147a;

    /* JADX INFO: renamed from: b */
    public boolean f4148b;

    /* JADX INFO: renamed from: c */
    public Object f4149c;

    public /* synthetic */ C0998f(int i11, Object obj) {
        this.f4147a = i11;
        this.f4149c = obj;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public boolean mo16A(MenuC9947k menuC9947k) {
        ((C5951m0) this.f4149c).f26725b.onMenuOpened(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public void mo2542B(short s5) {
        ((C0099k) this.f4149c).m306B(String.valueOf(s5));
    }

    /* JADX INFO: renamed from: C */
    public void mo2543C(String value) {
        byte b9;
        AbstractC6405j.m14278f(value, "value");
        C0099k c0099k = (C0099k) this.f4149c;
        c0099k.m323t(c0099k.f267b, value.length() + 2);
        char[] cArr = (char[]) c0099k.f268c;
        int i11 = c0099k.f267b;
        int i12 = i11 + 1;
        cArr[i11] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i12);
        int i13 = length + i12;
        int i14 = i12;
        while (i14 < i13) {
            char c11 = cArr[i14];
            byte[] bArr = AbstractC9927z.f40632b;
            if (c11 < bArr.length && bArr[c11] != 0) {
                int length2 = value.length();
                for (int i15 = i14 - i12; i15 < length2; i15++) {
                    c0099k.m323t(i14, 2);
                    char cCharAt = value.charAt(i15);
                    byte[] bArr2 = AbstractC9927z.f40632b;
                    if (cCharAt >= bArr2.length || (b9 = bArr2[cCharAt]) == 0) {
                        int i16 = i14 + 1;
                        ((char[]) c0099k.f268c)[i14] = cCharAt;
                        i14 = i16;
                    } else if (b9 == 1) {
                        String str = AbstractC9927z.f40631a[cCharAt];
                        AbstractC6405j.m14275c(str);
                        c0099k.m323t(i14, str.length());
                        str.getChars(0, str.length(), (char[]) c0099k.f268c, i14);
                        int length3 = str.length() + i14;
                        c0099k.f267b = length3;
                        i14 = length3;
                    } else {
                        char[] cArr2 = (char[]) c0099k.f268c;
                        cArr2[i14] = '\\';
                        cArr2[i14 + 1] = (char) b9;
                        i14 += 2;
                        c0099k.f267b = i14;
                    }
                }
                c0099k.m323t(i14, 1);
                ((char[]) c0099k.f268c)[i14] = '\"';
                c0099k.f267b = i14 + 1;
                return;
            }
            i14++;
        }
        cArr[i13] = '\"';
        c0099k.f267b = i13 + 1;
    }

    /* JADX INFO: renamed from: D */
    public void mo2544D() {
    }

    /* JADX INFO: renamed from: E */
    public void mo2545E() {
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: I */
    public void mo2546I(String name, List values) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(values, "values");
        InterfaceC8002z interfaceC8002z = (InterfaceC8002z) this.f4149c;
        String strM17043f = AbstractC7972b.m17043f(name, false);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC6405j.m14278f(str, "<this>");
            arrayList.add(AbstractC7972b.m17043f(str, true));
        }
        interfaceC8002z.mo2546I(strM17043f, arrayList);
    }

    @Override // p578y9.InterfaceC12473jg
    /* JADX INFO: renamed from: a */
    public C0222h mo2547a() {
        C10762a c10762a = new C10762a(11);
        EnumC12648tb enumC12648tb = this.f4148b ? EnumC12648tb.TYPE_THICK : EnumC12648tb.TYPE_THIN;
        EnumC12666ub enumC12666ub = (EnumC12666ub) this.f4149c;
        c10762a.f42936d = enumC12648tb;
        C8114d c8114d = new C8114d(19, false);
        c8114d.f34309b = enumC12666ub;
        c10762a.f42938f = new C12615re(c8114d);
        return new C0222h(c10762a, 0, (byte) 0);
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: b */
    public InterfaceC1942p8 mo2548b(C1878k4 c1878k4, Object obj) {
        AbstractC1752a abstractC1752a = (AbstractC1752a) this.f4149c;
        if (c1878k4.m4213y() || !(obj instanceof InterfaceC1858i8)) {
            abstractC1752a.mo3867O(c1878k4, obj);
            return this;
        }
        if (obj != m2561o(c1878k4)) {
            abstractC1752a.mo3867O(c1878k4, ((InterfaceC1858i8) obj).mo3894t());
        }
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: c */
    public void mo2549c(AbstractC1957r abstractC1957r, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        AbstractC1752a abstractC1752aM2564r;
        AbstractC1752a abstractC1752a = (AbstractC1752a) this.f4149c;
        if (c1878k4.m4213y()) {
            AbstractC1752a abstractC1752aM2564r2 = m2564r(c1878k4, abstractC1777c);
            abstractC1957r.mo4385v(abstractC1752aM2564r2, c1795d5);
            mo2554i(c1878k4, abstractC1752aM2564r2.mo3894t());
            return;
        }
        if (abstractC1752a.mo4224e(c1878k4)) {
            AbstractC1752a abstractC1752aM2561o = m2561o(c1878k4);
            if (abstractC1752aM2561o != null) {
                abstractC1957r.mo4385v(abstractC1752aM2561o, c1795d5);
                return;
            } else {
                abstractC1752aM2564r = m2564r(c1878k4, abstractC1777c);
                abstractC1752aM2564r.mo3863J((AbstractC1777c) abstractC1752a.mo4226o(c1878k4));
            }
        } else {
            abstractC1752aM2564r = m2564r(c1878k4, abstractC1777c);
        }
        abstractC1957r.mo4385v(abstractC1752aM2564r, c1795d5);
        mo2548b(c1878k4, abstractC1752aM2564r.mo3894t());
    }

    @Override // p077ct.InterfaceC3560u
    public void clear() {
        ((InterfaceC8002z) this.f4149c).clear();
    }

    @Override // p077ct.InterfaceC3560u
    public boolean contains(String name) {
        AbstractC6405j.m14278f(name, "name");
        return ((InterfaceC8002z) this.f4149c).contains(AbstractC7972b.m17043f(name, false));
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public void mo35d(MenuC9947k menuC9947k, boolean z9) {
        C10551l c10551l;
        C5951m0 c5951m0 = (C5951m0) this.f4149c;
        if (this.f4148b) {
            return;
        }
        this.f4148b = true;
        ActionMenuView actionMenuView = c5951m0.f26724a.f42434a.f1197a;
        if (actionMenuView != null && (c10551l = actionMenuView.f987o2) != null) {
            c10551l.m19826j();
            C10526g c10526g = c10551l.f42134l2;
            if (c10526g != null && c10526g.m19246b()) {
                c10526g.f40808i.dismiss();
            }
        }
        c5951m0.f26725b.onPanelClosed(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        this.f4148b = false;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: e */
    public boolean mo2550e(C1878k4 c1878k4) {
        return ((AbstractC1752a) this.f4149c).mo4224e(c1878k4);
    }

    @Override // p077ct.InterfaceC3560u
    public Set entries() {
        return ((AbstractC3561v) AbstractC11702e0.m20981a((InterfaceC8002z) this.f4149c)).entries();
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: f */
    public void mo2551f(AbstractC1957r abstractC1957r, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        AbstractC1752a abstractC1752aM2564r;
        AbstractC1752a abstractC1752a = (AbstractC1752a) this.f4149c;
        boolean zM4213y = c1878k4.m4213y();
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (zM4213y) {
            AbstractC1752a abstractC1752aM2564r2 = m2564r(c1878k4, abstractC1777c);
            abstractC1957r.mo4381r(c2007v1.f8154e, abstractC1752aM2564r2, c1795d5);
            mo2554i(c1878k4, abstractC1752aM2564r2.mo3894t());
            return;
        }
        if (abstractC1752a.mo4224e(c1878k4)) {
            AbstractC1752a abstractC1752aM2561o = m2561o(c1878k4);
            if (abstractC1752aM2561o != null) {
                abstractC1957r.mo4381r(c2007v1.f8154e, abstractC1752aM2561o, c1795d5);
                return;
            } else {
                abstractC1752aM2564r = m2564r(c1878k4, abstractC1777c);
                abstractC1752aM2564r.mo3863J((AbstractC1777c) abstractC1752a.mo4226o(c1878k4));
            }
        } else {
            abstractC1752aM2564r = m2564r(c1878k4, abstractC1777c);
        }
        abstractC1957r.mo4381r(c2007v1.f8154e, abstractC1752aM2564r, c1795d5);
        mo2548b(c1878k4, abstractC1752aM2564r.mo3894t());
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: g */
    public C2058z4 mo2552g(C1758a5 c1758a5, C1757a4 c1757a4, int i11) {
        return (C2058z4) c1758a5.f7418f.get(new C2046y4(c1757a4, i11));
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: h */
    public EnumC1930o8 mo2553h() {
        return EnumC1930o8.MESSAGE;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: i */
    public InterfaceC1942p8 mo2554i(C1878k4 c1878k4, Object obj) {
        if (obj instanceof InterfaceC1858i8) {
            obj = ((InterfaceC1858i8) obj).mo3894t();
        }
        ((AbstractC1752a) this.f4149c).mo3873w(c1878k4, obj);
        return this;
    }

    @Override // p077ct.InterfaceC3560u
    public boolean isEmpty() {
        return ((InterfaceC8002z) this.f4149c).isEmpty();
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: j */
    public EnumC2064za mo2555j(C1878k4 c1878k4) {
        if (c1878k4.m4196B()) {
            return EnumC2064za.STRICT;
        }
        return (c1878k4.m4213y() || !(((AbstractC1752a) this.f4149c) instanceof AbstractC1987t5)) ? EnumC2064za.LOOSE : EnumC2064za.LAZY;
    }

    @Override // com.google.protobuf.InterfaceC1942p8
    /* JADX INFO: renamed from: k */
    public AbstractC1777c mo2556k(ByteString byteString, C1795d5 c1795d5, C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        AbstractC1777c abstractC1777c2;
        AbstractC1752a abstractC1752a = (AbstractC1752a) this.f4149c;
        AbstractC1752a abstractC1752aMo3875A = abstractC1777c != null ? abstractC1777c.mo3886q() : abstractC1752a.mo3866M(c1878k4);
        if (!c1878k4.m4213y() && (abstractC1777c2 = (AbstractC1777c) abstractC1752a.mo4226o(c1878k4)) != null) {
            abstractC1752aMo3875A.mo3863J(abstractC1777c2);
        }
        abstractC1752aMo3875A.m3864K(byteString, c1795d5);
        return abstractC1752aMo3875A.mo3894t();
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: l */
    public boolean mo2557l() {
        return this.f4148b;
    }

    /* JADX INFO: renamed from: m */
    public void m2558m(int i11) {
        AbstractC3927a.m11354e(!this.f4148b);
        ((SparseBooleanArray) this.f4149c).append(i11, true);
    }

    /* JADX INFO: renamed from: n */
    public boolean m2559n() {
        return this.f4148b;
    }

    @Override // p077ct.InterfaceC3560u
    /* JADX INFO: renamed from: n0 */
    public List mo2560n0(String name) {
        AbstractC6405j.m14278f(name, "name");
        List listMo2560n0 = ((InterfaceC8002z) this.f4149c).mo2560n0(AbstractC7972b.m17043f(name, false));
        if (listMo2560n0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo2560n0, 10));
        Iterator it = listMo2560n0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7972b.m17042e((String) it.next(), 0, 0, 11));
        }
        return arrayList;
    }

    @Override // p077ct.InterfaceC3560u
    public Set names() {
        Set setNames = ((InterfaceC8002z) this.f4149c).names();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(setNames, 10));
        Iterator it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7972b.m17042e((String) it.next(), 0, 0, 15));
        }
        return AbstractC7332o.m15711A0(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public AbstractC1752a m2561o(C1878k4 c1878k4) {
        if (!this.f4148b) {
            return null;
        }
        try {
            return ((AbstractC1752a) this.f4149c).mo3857C(c1878k4);
        } catch (UnsupportedOperationException unused) {
            this.f4148b = false;
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo2562p() {
        this.f4148b = true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    /* JADX INFO: renamed from: q */
    public boolean m2563q(CharSequence charSequence, int i11) {
        if (charSequence == null || i11 < 0 || charSequence.length() - i11 < 0) {
            throw new IllegalArgumentException();
        }
        C0997e c0997e = (C0997e) this.f4149c;
        if (c0997e == null) {
            return m2559n();
        }
        c0997e.getClass();
        char c11 = 0;
        c11 = 2;
        for (int i12 = 0; i12 < i11 && c11 == 2; i12++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i12));
            C0998f c0998f = AbstractC0999g.f4150a;
            if (directionality == 0) {
                c11 = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c11 = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c11 = 2;
                        continue;
                }
            }
        }
        if (c11 == 0) {
            return true;
        }
        if (c11 != 1) {
            return m2559n();
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public AbstractC1752a m2564r(C1878k4 c1878k4, AbstractC1777c abstractC1777c) {
        return abstractC1777c != null ? abstractC1777c.mo3886q() : ((AbstractC1752a) this.f4149c).mo3866M(c1878k4);
    }

    /* JADX INFO: renamed from: s */
    public void mo2565s() {
        this.f4148b = false;
    }

    /* JADX INFO: renamed from: t */
    public void mo2566t() {
        this.f4148b = false;
    }

    public String toString() {
        switch (this.f4147a) {
            case 7:
                return this.f4148b ? "FALL_THROUGH" : String.valueOf(this.f4149c);
            case 8:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((int) ((((long[]) this.f4149c)[1] >>> 56) & 63));
                sb2.append(" first: ");
                sb2.append((((long[]) this.f4149c)[1] & 4611686018427387904L) != 0);
                sb2.append(", final: ");
                sb2.append((((long[]) this.f4149c)[1] & Long.MIN_VALUE) != 0);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public Object m2567u(long j11, long j12, AbstractC9529c abstractC9529c) {
        C4147s0 c4147s0;
        long jM19987d;
        if (abstractC9529c instanceof C4147s0) {
            c4147s0 = (C4147s0) abstractC9529c;
            int i11 = c4147s0.f21167H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4147s0.f21167H = i11 - Integer.MIN_VALUE;
            } else {
                c4147s0 = new C4147s0(this, abstractC9529c);
            }
        } else {
            c4147s0 = new C4147s0(this, abstractC9529c);
        }
        Object objM11546b = c4147s0.f21169f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4147s0.f21167H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11546b);
            if (this.f4148b) {
                C4104d1 c4104d1 = (C4104d1) this.f4149c;
                c4147s0.f21168e = j12;
                c4147s0.f21167H = 1;
                objM11546b = c4104d1.m11546b(j12, c4147s0);
                if (objM11546b == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                jM19987d = 0;
            }
            return new C10653n(jM19987d);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j12 = c4147s0.f21168e;
        AbstractC11267qe.m20542b(objM11546b);
        jM19987d = C10653n.m19987d(j12, ((C10653n) objM11546b).f42534a);
        return new C10653n(jM19987d);
    }

    /* JADX INFO: renamed from: v */
    public void mo2568v(byte b9) {
        ((C0099k) this.f4149c).m306B(String.valueOf(b9));
    }

    /* JADX INFO: renamed from: w */
    public void m2569w(char c11) {
        C0099k c0099k = (C0099k) this.f4149c;
        c0099k.m323t(c0099k.f267b, 1);
        char[] cArr = (char[]) c0099k.f268c;
        int i11 = c0099k.f267b;
        c0099k.f267b = i11 + 1;
        cArr[i11] = c11;
    }

    /* JADX INFO: renamed from: x */
    public void mo2570x(int i11) {
        ((C0099k) this.f4149c).m306B(String.valueOf(i11));
    }

    /* JADX INFO: renamed from: y */
    public void mo2571y(long j11) {
        ((C0099k) this.f4149c).m306B(String.valueOf(j11));
    }

    /* JADX INFO: renamed from: z */
    public void m2572z(String v5) {
        AbstractC6405j.m14278f(v5, "v");
        ((C0099k) this.f4149c).m306B(v5);
    }

    public /* synthetic */ C0998f(Object obj, int i11, boolean z9) {
        this.f4147a = i11;
        this.f4148b = true;
        this.f4149c = obj;
    }

    public /* synthetic */ C0998f(Object obj, boolean z9, int i11) {
        this.f4147a = i11;
        this.f4149c = obj;
        this.f4148b = z9;
    }

    public /* synthetic */ C0998f(boolean z9, EnumC12666ub enumC12666ub) {
        this.f4147a = 12;
        this.f4148b = z9;
        this.f4149c = enumC12666ub;
    }

    public C0998f(InterfaceC8002z encodedParametersBuilder) {
        this.f4147a = 9;
        AbstractC6405j.m14278f(encodedParametersBuilder, "encodedParametersBuilder");
        this.f4149c = encodedParametersBuilder;
        this.f4148b = encodedParametersBuilder.mo2557l();
    }

    public C0998f(int i11) {
        this.f4147a = i11;
        switch (i11) {
            case 8:
                break;
            default:
                this.f4149c = new SparseBooleanArray();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0998f(C0997e c0997e, boolean z9) {
        this(0, c0997e);
        this.f4147a = 0;
        this.f4148b = z9;
    }
}
