package j20;

import com.samsung.android.ocr.AbstractC2834b;
import java.math.BigInteger;
import m20.AbstractC7088b;
import m20.C7131w0;
import m20.C7137z0;
import p545x9.AbstractC11937x7;

/* JADX INFO: renamed from: j20.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6011n extends AbstractC6013p {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f26908g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6011n(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, int i11) {
        super(abstractC6005h, abstractC5996a0, abstractC5996a1);
        this.f26908g = i11;
    }

    /* JADX INFO: renamed from: A */
    private final AbstractC6013p m13777A(AbstractC6013p abstractC6013p) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13744x2;
        AbstractC5996a0 abstractC5996a0Mo13744x3;
        AbstractC5996a0 abstractC5996a0Mo13744x4;
        AbstractC5996a0 abstractC5996a0;
        AbstractC5996a0 abstractC5996a1;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13744x5 = this.f26912b;
        boolean zMo13740t = abstractC5996a0Mo13744x5.mo13740t();
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zMo13740t) {
            return abstractC5996a2.mo13740t() ? abstractC6005h.mo13762m() : abstractC6013p.mo13783a(this);
        }
        AbstractC5996a0 abstractC5996a3 = this.f26914d[0];
        AbstractC5996a0 abstractC5996a4 = abstractC6013p.f26913c;
        AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
        boolean zMo13739s = abstractC5996a3.mo13739s();
        if (zMo13739s) {
            abstractC5996a0Mo13744x = abstractC5996a2;
            abstractC5996a0Mo13744x2 = abstractC5996a4;
        } else {
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a3);
            abstractC5996a0Mo13744x2 = abstractC5996a4.mo13744x(abstractC5996a3);
        }
        boolean zMo13739s2 = abstractC5996a0M13811j.mo13739s();
        AbstractC5996a0 abstractC5996a5 = this.f26913c;
        if (zMo13739s2) {
            abstractC5996a0Mo13744x3 = abstractC5996a5;
        } else {
            abstractC5996a0Mo13744x5 = abstractC5996a0Mo13744x5.mo13744x(abstractC5996a0M13811j);
            abstractC5996a0Mo13744x3 = abstractC5996a5.mo13744x(abstractC5996a0M13811j);
        }
        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x2);
        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13744x);
        if (abstractC5996a0Mo13730a2.mo13740t()) {
            return abstractC5996a0Mo13730a.mo13740t() ? mo13793y() : abstractC6005h.mo13762m();
        }
        if (abstractC5996a2.mo13740t()) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            AbstractC5996a0 abstractC5996a6 = abstractC6013pM13816p.f26912b;
            AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
            AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(abstractC5996a4).mo13733f(abstractC5996a6);
            AbstractC5996a0 abstractC5996a0M8489f = AbstractC2834b.m8489f(abstractC5996a0Mo13733f, abstractC5996a0Mo13733f, abstractC5996a6);
            if (abstractC5996a0M8489f.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0M8489f, abstractC6005h.f26892c, 13);
            }
            AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13733f.mo13744x(abstractC5996a6.mo13730a(abstractC5996a0M8489f)).mo13730a(abstractC5996a0M8489f).mo13730a(abstractC5996a0Mo13786i).mo13733f(abstractC5996a0M8489f).mo13730a(abstractC5996a0M8489f);
            abstractC5996a0Mo13744x4 = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
            abstractC5996a0 = abstractC5996a0Mo13730a3;
            abstractC5996a1 = abstractC5996a0M8489f;
        } else {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
            AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x5);
            AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x);
            AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a0Mo13744x6.mo13744x(abstractC5996a0Mo13744x7);
            if (abstractC5996a0Mo13744x8.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13744x8, abstractC6005h.f26892c, 13);
            }
            AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13724F);
            abstractC5996a0Mo13744x4 = !zMo13739s2 ? abstractC5996a0Mo13744x9.mo13744x(abstractC5996a0M13811j) : abstractC5996a0Mo13744x9;
            AbstractC5996a0 abstractC5996a0Mo13725G = abstractC5996a0Mo13744x7.mo13730a(abstractC5996a0Mo13724F).mo13725G(abstractC5996a0Mo13744x4, abstractC5996a5.mo13730a(abstractC5996a3));
            if (!zMo13739s) {
                abstractC5996a0Mo13744x4 = abstractC5996a0Mo13744x4.mo13744x(abstractC5996a3);
            }
            abstractC5996a0 = abstractC5996a0Mo13725G;
            abstractC5996a1 = abstractC5996a0Mo13744x8;
        }
        return new C6011n(abstractC6005h, abstractC5996a1, abstractC5996a0, new AbstractC5996a0[]{abstractC5996a0Mo13744x4}, 13);
    }

    /* JADX INFO: renamed from: B */
    private final AbstractC6013p m13778B(AbstractC6013p abstractC6013p) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13744x2;
        AbstractC5996a0 abstractC5996a0Mo13744x3;
        AbstractC5996a0 abstractC5996a0Mo13744x4;
        AbstractC5996a0 abstractC5996a0;
        AbstractC5996a0 abstractC5996a1;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13744x5 = this.f26912b;
        boolean zMo13740t = abstractC5996a0Mo13744x5.mo13740t();
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zMo13740t) {
            return abstractC5996a2.mo13740t() ? abstractC6005h.mo13762m() : abstractC6013p.mo13783a(this);
        }
        AbstractC5996a0 abstractC5996a3 = this.f26914d[0];
        AbstractC5996a0 abstractC5996a4 = abstractC6013p.f26913c;
        AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
        boolean zMo13739s = abstractC5996a3.mo13739s();
        if (zMo13739s) {
            abstractC5996a0Mo13744x = abstractC5996a2;
            abstractC5996a0Mo13744x2 = abstractC5996a4;
        } else {
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a3);
            abstractC5996a0Mo13744x2 = abstractC5996a4.mo13744x(abstractC5996a3);
        }
        boolean zMo13739s2 = abstractC5996a0M13811j.mo13739s();
        AbstractC5996a0 abstractC5996a5 = this.f26913c;
        if (zMo13739s2) {
            abstractC5996a0Mo13744x3 = abstractC5996a5;
        } else {
            abstractC5996a0Mo13744x5 = abstractC5996a0Mo13744x5.mo13744x(abstractC5996a0M13811j);
            abstractC5996a0Mo13744x3 = abstractC5996a5.mo13744x(abstractC5996a0M13811j);
        }
        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x2);
        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13744x);
        if (abstractC5996a0Mo13730a2.mo13740t()) {
            return abstractC5996a0Mo13730a.mo13740t() ? mo13793y() : abstractC6005h.mo13762m();
        }
        if (abstractC5996a2.mo13740t()) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            AbstractC5996a0 abstractC5996a6 = abstractC6013pM13816p.f26912b;
            AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
            AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(abstractC5996a4).mo13733f(abstractC5996a6);
            AbstractC5996a0 abstractC5996a0Mo13731b = abstractC5996a0Mo13733f.mo13724F().mo13730a(abstractC5996a0Mo13733f).mo13730a(abstractC5996a6).mo13731b();
            if (abstractC5996a0Mo13731b.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13731b, abstractC6005h.f26892c.mo13723E(), 14);
            }
            AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13733f.mo13744x(abstractC5996a6.mo13730a(abstractC5996a0Mo13731b)).mo13730a(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13786i).mo13733f(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13731b);
            abstractC5996a0Mo13744x4 = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
            abstractC5996a0 = abstractC5996a0Mo13730a3;
            abstractC5996a1 = abstractC5996a0Mo13731b;
        } else {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
            AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x5);
            AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x);
            AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a0Mo13744x6.mo13744x(abstractC5996a0Mo13744x7);
            if (abstractC5996a0Mo13744x8.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13744x8, abstractC6005h.f26892c.mo13723E(), 14);
            }
            AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13724F);
            abstractC5996a0Mo13744x4 = !zMo13739s2 ? abstractC5996a0Mo13744x9.mo13744x(abstractC5996a0M13811j) : abstractC5996a0Mo13744x9;
            AbstractC5996a0 abstractC5996a0Mo13725G = abstractC5996a0Mo13744x7.mo13730a(abstractC5996a0Mo13724F).mo13725G(abstractC5996a0Mo13744x4, abstractC5996a5.mo13730a(abstractC5996a3));
            if (!zMo13739s) {
                abstractC5996a0Mo13744x4 = abstractC5996a0Mo13744x4.mo13744x(abstractC5996a3);
            }
            abstractC5996a0 = abstractC5996a0Mo13725G;
            abstractC5996a1 = abstractC5996a0Mo13744x8;
        }
        return new C6011n(abstractC6005h, abstractC5996a1, abstractC5996a0, new AbstractC5996a0[]{abstractC5996a0Mo13744x4}, 14);
    }

    /* JADX INFO: renamed from: C */
    private final AbstractC6013p m13779C(AbstractC6013p abstractC6013p) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13744x2;
        AbstractC5996a0 abstractC5996a0Mo13744x3;
        AbstractC5996a0 abstractC5996a0Mo13744x4;
        AbstractC5996a0 abstractC5996a0;
        AbstractC5996a0 abstractC5996a1;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13744x5 = this.f26912b;
        boolean zMo13740t = abstractC5996a0Mo13744x5.mo13740t();
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zMo13740t) {
            return abstractC5996a2.mo13740t() ? abstractC6005h.mo13762m() : abstractC6013p.mo13783a(this);
        }
        AbstractC5996a0 abstractC5996a3 = this.f26914d[0];
        AbstractC5996a0 abstractC5996a4 = abstractC6013p.f26913c;
        AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
        boolean zMo13739s = abstractC5996a3.mo13739s();
        if (zMo13739s) {
            abstractC5996a0Mo13744x = abstractC5996a2;
            abstractC5996a0Mo13744x2 = abstractC5996a4;
        } else {
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a3);
            abstractC5996a0Mo13744x2 = abstractC5996a4.mo13744x(abstractC5996a3);
        }
        boolean zMo13739s2 = abstractC5996a0M13811j.mo13739s();
        AbstractC5996a0 abstractC5996a5 = this.f26913c;
        if (zMo13739s2) {
            abstractC5996a0Mo13744x3 = abstractC5996a5;
        } else {
            abstractC5996a0Mo13744x5 = abstractC5996a0Mo13744x5.mo13744x(abstractC5996a0M13811j);
            abstractC5996a0Mo13744x3 = abstractC5996a5.mo13744x(abstractC5996a0M13811j);
        }
        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x2);
        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13744x);
        if (abstractC5996a0Mo13730a2.mo13740t()) {
            return abstractC5996a0Mo13730a.mo13740t() ? mo13793y() : abstractC6005h.mo13762m();
        }
        if (abstractC5996a2.mo13740t()) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            AbstractC5996a0 abstractC5996a6 = abstractC6013pM13816p.f26912b;
            AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
            AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(abstractC5996a4).mo13733f(abstractC5996a6);
            AbstractC5996a0 abstractC5996a0M8489f = AbstractC2834b.m8489f(abstractC5996a0Mo13733f, abstractC5996a0Mo13733f, abstractC5996a6);
            if (abstractC5996a0M8489f.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0M8489f, abstractC6005h.f26892c, 15);
            }
            AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13733f.mo13744x(abstractC5996a6.mo13730a(abstractC5996a0M8489f)).mo13730a(abstractC5996a0M8489f).mo13730a(abstractC5996a0Mo13786i).mo13733f(abstractC5996a0M8489f).mo13730a(abstractC5996a0M8489f);
            abstractC5996a0Mo13744x4 = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
            abstractC5996a0 = abstractC5996a0Mo13730a3;
            abstractC5996a1 = abstractC5996a0M8489f;
        } else {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
            AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x5);
            AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x);
            AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a0Mo13744x6.mo13744x(abstractC5996a0Mo13744x7);
            if (abstractC5996a0Mo13744x8.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13744x8, abstractC6005h.f26892c, 15);
            }
            AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13724F);
            abstractC5996a0Mo13744x4 = !zMo13739s2 ? abstractC5996a0Mo13744x9.mo13744x(abstractC5996a0M13811j) : abstractC5996a0Mo13744x9;
            AbstractC5996a0 abstractC5996a0Mo13725G = abstractC5996a0Mo13744x7.mo13730a(abstractC5996a0Mo13724F).mo13725G(abstractC5996a0Mo13744x4, abstractC5996a5.mo13730a(abstractC5996a3));
            if (!zMo13739s) {
                abstractC5996a0Mo13744x4 = abstractC5996a0Mo13744x4.mo13744x(abstractC5996a3);
            }
            abstractC5996a0 = abstractC5996a0Mo13725G;
            abstractC5996a1 = abstractC5996a0Mo13744x8;
        }
        return new C6011n(abstractC6005h, abstractC5996a1, abstractC5996a0, new AbstractC5996a0[]{abstractC5996a0Mo13744x4}, 15);
    }

    /* JADX INFO: renamed from: D */
    private final AbstractC6013p m13780D(AbstractC6013p abstractC6013p) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13744x2;
        AbstractC5996a0 abstractC5996a0Mo13744x3;
        AbstractC5996a0 abstractC5996a0Mo13744x4;
        AbstractC5996a0 abstractC5996a0;
        AbstractC5996a0 abstractC5996a1;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13744x5 = this.f26912b;
        boolean zMo13740t = abstractC5996a0Mo13744x5.mo13740t();
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zMo13740t) {
            return abstractC5996a2.mo13740t() ? abstractC6005h.mo13762m() : abstractC6013p.mo13783a(this);
        }
        AbstractC5996a0 abstractC5996a3 = this.f26914d[0];
        AbstractC5996a0 abstractC5996a4 = abstractC6013p.f26913c;
        AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
        boolean zMo13739s = abstractC5996a3.mo13739s();
        if (zMo13739s) {
            abstractC5996a0Mo13744x = abstractC5996a2;
            abstractC5996a0Mo13744x2 = abstractC5996a4;
        } else {
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a3);
            abstractC5996a0Mo13744x2 = abstractC5996a4.mo13744x(abstractC5996a3);
        }
        boolean zMo13739s2 = abstractC5996a0M13811j.mo13739s();
        AbstractC5996a0 abstractC5996a5 = this.f26913c;
        if (zMo13739s2) {
            abstractC5996a0Mo13744x3 = abstractC5996a5;
        } else {
            abstractC5996a0Mo13744x5 = abstractC5996a0Mo13744x5.mo13744x(abstractC5996a0M13811j);
            abstractC5996a0Mo13744x3 = abstractC5996a5.mo13744x(abstractC5996a0M13811j);
        }
        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x2);
        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13744x);
        if (abstractC5996a0Mo13730a2.mo13740t()) {
            return abstractC5996a0Mo13730a.mo13740t() ? mo13793y() : abstractC6005h.mo13762m();
        }
        if (abstractC5996a2.mo13740t()) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            AbstractC5996a0 abstractC5996a6 = abstractC6013pM13816p.f26912b;
            AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
            AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(abstractC5996a4).mo13733f(abstractC5996a6);
            AbstractC5996a0 abstractC5996a0Mo13731b = abstractC5996a0Mo13733f.mo13724F().mo13730a(abstractC5996a0Mo13733f).mo13730a(abstractC5996a6).mo13731b();
            if (abstractC5996a0Mo13731b.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13731b, abstractC6005h.f26892c.mo13723E(), 16);
            }
            AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13733f.mo13744x(abstractC5996a6.mo13730a(abstractC5996a0Mo13731b)).mo13730a(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13786i).mo13733f(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13731b);
            abstractC5996a0Mo13744x4 = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
            abstractC5996a0 = abstractC5996a0Mo13730a3;
            abstractC5996a1 = abstractC5996a0Mo13731b;
        } else {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
            AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x5);
            AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x);
            AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a0Mo13744x6.mo13744x(abstractC5996a0Mo13744x7);
            if (abstractC5996a0Mo13744x8.mo13740t()) {
                return new C6011n(abstractC6005h, abstractC5996a0Mo13744x8, abstractC6005h.f26892c.mo13723E(), 16);
            }
            AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13724F);
            abstractC5996a0Mo13744x4 = !zMo13739s2 ? abstractC5996a0Mo13744x9.mo13744x(abstractC5996a0M13811j) : abstractC5996a0Mo13744x9;
            AbstractC5996a0 abstractC5996a0Mo13725G = abstractC5996a0Mo13744x7.mo13730a(abstractC5996a0Mo13724F).mo13725G(abstractC5996a0Mo13744x4, abstractC5996a5.mo13730a(abstractC5996a3));
            if (!zMo13739s) {
                abstractC5996a0Mo13744x4 = abstractC5996a0Mo13744x4.mo13744x(abstractC5996a3);
            }
            abstractC5996a0 = abstractC5996a0Mo13725G;
            abstractC5996a1 = abstractC5996a0Mo13744x8;
        }
        return new C6011n(abstractC6005h, abstractC5996a1, abstractC5996a0, new AbstractC5996a0[]{abstractC5996a0Mo13744x4}, 16);
    }

    /* JADX INFO: renamed from: E */
    private final AbstractC6013p m13781E(AbstractC6013p abstractC6013p) {
        long[] jArr;
        long[] jArr2;
        C7131w0 c7131w0;
        C7131w0 c7131w1;
        C7131w0 c7131w2;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        C7131w0 c7131w3 = (C7131w0) this.f26912b;
        C7131w0 c7131w4 = (C7131w0) abstractC6013p.f26912b;
        long[] jArr3 = c7131w3.f30381f;
        boolean zM21324b = AbstractC11937x7.m21324b(jArr3);
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zM21324b) {
            return AbstractC11937x7.m21324b(c7131w4.f30381f) ? abstractC6005h.mo13762m() : abstractC6013p.mo13783a(this);
        }
        C7131w0 c7131w5 = (C7131w0) this.f26913c;
        C7131w0 c7131w6 = (C7131w0) this.f26914d[0];
        C7131w0 c7131w7 = (C7131w0) abstractC6013p.f26913c;
        C7131w0 c7131w8 = (C7131w0) abstractC6013p.m13811j();
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        long[] jArr6 = new long[9];
        long[] jArr7 = new long[9];
        boolean zMo13739s = c7131w6.mo13739s();
        long[] jArr8 = c7131w6.f30381f;
        long[] jArrM15456w0 = zMo13739s ? null : AbstractC7088b.m15456w0(jArr8);
        long[] jArr9 = c7131w4.f30381f;
        if (jArrM15456w0 == null) {
            jArr = c7131w7.f30381f;
        } else {
            AbstractC7088b.m15450u0(jArr9, jArrM15456w0, jArr5);
            AbstractC7088b.m15450u0(c7131w7.f30381f, jArrM15456w0, jArr7);
            jArr = jArr7;
            jArr9 = jArr5;
        }
        long[] jArrM15456w1 = c7131w8.mo13739s() ? null : AbstractC7088b.m15456w0(c7131w8.f30381f);
        if (jArrM15456w1 == null) {
            jArr2 = c7131w5.f30381f;
        } else {
            AbstractC7088b.m15450u0(jArr3, jArrM15456w1, jArr4);
            AbstractC7088b.m15450u0(c7131w5.f30381f, jArrM15456w1, jArr6);
            jArr3 = jArr4;
            jArr2 = jArr6;
        }
        AbstractC7088b.m15392b(jArr2, jArr, jArr6);
        AbstractC7088b.m15392b(jArr3, jArr9, jArr7);
        if (AbstractC11937x7.m21324b(jArr7)) {
            return AbstractC11937x7.m21324b(jArr6) ? mo13793y() : abstractC6005h.mo13762m();
        }
        if (AbstractC11937x7.m21324b(c7131w4.f30381f)) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            C7131w0 c7131w9 = (C7131w0) abstractC6013pM13816p.f26912b;
            AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
            AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(c7131w7).mo13733f(c7131w9);
            c7131w0 = (C7131w0) abstractC5996a0Mo13733f.mo13724F().mo13730a(abstractC5996a0Mo13733f).mo13730a(c7131w9);
            if (AbstractC11937x7.m21324b(c7131w0.f30381f)) {
                return new C6011n(abstractC6005h, c7131w0, abstractC6005h.f26892c, 17);
            }
            c7131w2 = (C7131w0) abstractC5996a0Mo13733f.mo13744x(c7131w9.mo13730a(c7131w0)).mo13730a(c7131w0).mo13730a(abstractC5996a0Mo13786i).mo13733f(c7131w0).mo13730a(c7131w0);
            c7131w1 = (C7131w0) abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
        } else {
            AbstractC7088b.m15406f1(jArr7, jArr7);
            long[] jArrM15456w2 = AbstractC7088b.m15456w0(jArr6);
            AbstractC7088b.m15450u0(jArr3, jArrM15456w2, jArr4);
            AbstractC7088b.m15450u0(jArr9, jArrM15456w2, jArr5);
            c7131w0 = new C7131w0(jArr4);
            AbstractC7088b.m15417j0(jArr4, jArr5, jArr4);
            if (AbstractC11937x7.m21324b(jArr4)) {
                return new C6011n(abstractC6005h, c7131w0, abstractC6005h.f26892c, 17);
            }
            c7131w1 = new C7131w0(jArr6);
            AbstractC7088b.m15450u0(jArr7, jArrM15456w2, jArr6);
            if (jArrM15456w1 != null) {
                AbstractC7088b.m15450u0(jArr6, jArrM15456w1, jArr6);
            }
            long[] jArr10 = new long[18];
            AbstractC7088b.m15392b(jArr5, jArr7, jArr7);
            long[] jArr11 = new long[18];
            AbstractC7088b.m15379V(jArr7, jArr11);
            AbstractC7088b.m15416j(jArr10, jArr11, jArr10);
            AbstractC7088b.m15392b(c7131w5.f30381f, jArr8, jArr7);
            AbstractC7088b.m15447t0(jArr7, jArr6, jArr10);
            c7131w2 = new C7131w0(jArr7);
            AbstractC7088b.m15335F0(jArr10, jArr7);
            if (jArrM15456w0 != null) {
                AbstractC7088b.m15450u0(jArr6, jArrM15456w0, jArr6);
            }
        }
        return new C6011n(abstractC6005h, c7131w0, c7131w2, new AbstractC5996a0[]{c7131w1}, 17);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX INFO: renamed from: F */
    public final C6011n m13782F(int i11) {
        AbstractC6013p abstractC6013pMo13758e;
        if (m13813l()) {
            return this;
        }
        AbstractC6005h abstractC6005h = this.f26911a;
        int i12 = abstractC6005h.f26895f;
        AbstractC5996a0 abstractC5996a0 = this.f26913c;
        AbstractC5996a0 abstractC5996a1 = this.f26912b;
        if (i12 == 0) {
            abstractC6013pMo13758e = abstractC6005h.mo13758e(abstractC5996a1.mo13726H(i11), abstractC5996a0.mo13726H(i11));
        } else {
            if (i12 != 1) {
                if (i12 == 5) {
                    abstractC6013pMo13758e = abstractC6005h.mo13758e(abstractC5996a1.mo13726H(i11), abstractC5996a0.mo13726H(i11));
                } else if (i12 != 6) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            abstractC6013pMo13758e = abstractC6005h.mo13759f(abstractC5996a1.mo13726H(i11), abstractC5996a0.mo13726H(i11), new AbstractC5996a0[]{this.f26914d[0].mo13726H(i11)});
        }
        return (C6011n) abstractC6013pMo13758e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:621:0x0f68, code lost:
    
        if (r10.mo13740t() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x1056, code lost:
    
        if (r4.mo13740t() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x10b1, code lost:
    
        if (r2.mo13740t() != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:768:?, code lost:
    
        return mo13793y();
     */
    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC6013p mo13783a(AbstractC6013p abstractC6013p) {
        C6011n c6011n;
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13744x2;
        AbstractC5996a0 abstractC5996a0Mo13744x3;
        AbstractC5996a0 abstractC5996a0Mo13725G;
        AbstractC5996a0 abstractC5996a0Mo13744x4;
        AbstractC5996a0 abstractC5996a0;
        AbstractC5996a0 abstractC5996a0Mo13744x5;
        AbstractC5996a0 abstractC5996a0Mo13744x6;
        AbstractC5996a0 abstractC5996a0Mo13744x7;
        AbstractC5996a0 abstractC5996a0Mo13744x8;
        AbstractC5996a0 abstractC5996a1;
        AbstractC5996a0 abstractC5996a2;
        AbstractC5996a0 abstractC5996a0Mo13744x9;
        AbstractC5996a0 abstractC5996a0Mo13744x10;
        AbstractC5996a0 abstractC5996a0Mo13744x11;
        AbstractC5996a0 abstractC5996a0Mo13744x12;
        AbstractC5996a0 abstractC5996a3;
        AbstractC5996a0 abstractC5996a4;
        AbstractC5996a0 abstractC5996a0Mo13744x13;
        AbstractC5996a0 abstractC5996a0Mo13744x14;
        AbstractC5996a0 abstractC5996a0Mo13744x15;
        AbstractC5996a0 abstractC5996a0Mo13744x16;
        AbstractC5996a0 abstractC5996a5;
        AbstractC5996a0 abstractC5996a6;
        AbstractC5996a0 abstractC5996a0Mo13744x17;
        AbstractC5996a0 abstractC5996a0Mo13744x18;
        AbstractC5996a0 abstractC5996a0Mo13744x19;
        AbstractC5996a0 abstractC5996a0Mo13744x20;
        AbstractC5996a0 abstractC5996a7;
        AbstractC5996a0 abstractC5996a8;
        AbstractC5996a0 abstractC5996a0Mo13744x21;
        AbstractC5996a0 abstractC5996a0Mo13744x22;
        AbstractC5996a0 abstractC5996a0Mo13744x23;
        AbstractC5996a0 abstractC5996a0Mo13744x24;
        AbstractC5996a0 abstractC5996a9;
        AbstractC5996a0 abstractC5996a10;
        AbstractC5996a0 abstractC5996a0Mo13744x25;
        AbstractC5996a0 abstractC5996a0Mo13744x26;
        AbstractC5996a0 abstractC5996a0Mo13744x27;
        AbstractC5996a0 abstractC5996a0Mo13744x28;
        AbstractC5996a0 abstractC5996a11;
        AbstractC5996a0 abstractC5996a12;
        AbstractC5996a0 abstractC5996a0Mo13744x29;
        AbstractC5996a0 abstractC5996a0Mo13744x30;
        AbstractC5996a0 abstractC5996a0Mo13744x31;
        AbstractC5996a0 abstractC5996a0Mo13744x32;
        AbstractC5996a0 abstractC5996a13;
        AbstractC5996a0 abstractC5996a14;
        AbstractC5996a0 abstractC5996a0Mo13744x33;
        AbstractC5996a0 abstractC5996a0Mo13744x34;
        AbstractC5996a0 abstractC5996a0Mo13744x35;
        AbstractC5996a0 abstractC5996a0Mo13744x36;
        AbstractC5996a0 abstractC5996a15;
        AbstractC5996a0 abstractC5996a16;
        AbstractC5996a0 abstractC5996a0Mo13744x37;
        AbstractC5996a0 abstractC5996a0Mo13744x38;
        AbstractC5996a0 abstractC5996a0Mo13744x39;
        AbstractC5996a0 abstractC5996a0Mo13744x40;
        AbstractC5996a0 abstractC5996a17;
        AbstractC5996a0 abstractC5996a18;
        AbstractC5996a0 abstractC5996a0Mo13744x41;
        AbstractC5996a0 abstractC5996a0Mo13744x42;
        AbstractC5996a0 abstractC5996a0Mo13744x43;
        AbstractC5996a0 abstractC5996a0Mo13744x44;
        AbstractC5996a0 abstractC5996a19;
        AbstractC5996a0 abstractC5996a20;
        AbstractC5996a0 abstractC5996a0Mo13744x45;
        AbstractC5996a0 abstractC5996a0Mo13744x46;
        AbstractC5996a0 abstractC5996a0Mo13744x47;
        AbstractC5996a0 abstractC5996a0Mo13744x48;
        AbstractC5996a0 abstractC5996a21;
        AbstractC5996a0 abstractC5996a22;
        AbstractC5996a0 abstractC5996a0Mo13744x49;
        AbstractC5996a0 abstractC5996a0Mo13744x50;
        AbstractC5996a0 abstractC5996a0Mo13744x51;
        AbstractC5996a0 abstractC5996a0Mo13744x52;
        AbstractC5996a0 abstractC5996a23;
        AbstractC5996a0 abstractC5996a24;
        long[] jArr;
        long[] jArr2;
        C7131w0 c7131w0;
        C7131w0 c7131w1;
        C7131w0 c7131w2;
        switch (this.f26908g) {
            case 0:
                if (m13813l()) {
                    return abstractC6013p;
                }
                boolean zM13813l = abstractC6013p.m13813l();
                AbstractC5996a0[] abstractC5996a0Arr = abstractC6013p.f26914d;
                AbstractC5996a0 abstractC5996a25 = abstractC6013p.f26913c;
                if (zM13813l) {
                    return this;
                }
                AbstractC6005h abstractC6005h = this.f26911a;
                int i11 = abstractC6005h.f26895f;
                AbstractC5996a0 abstractC5996a26 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a27 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x53 = this.f26912b;
                if (i11 != 0) {
                    AbstractC5996a0[] abstractC5996a0Arr2 = this.f26914d;
                    if (i11 != 1) {
                        if (i11 != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        if (!abstractC5996a0Mo13744x53.mo13740t()) {
                            AbstractC5996a0 abstractC5996a28 = abstractC5996a0Arr2[0];
                            AbstractC5996a0 abstractC5996a29 = abstractC5996a0Arr[0];
                            boolean zMo13739s = abstractC5996a28.mo13739s();
                            if (zMo13739s) {
                                abstractC5996a0Mo13744x = abstractC5996a25;
                                abstractC5996a0Mo13744x2 = abstractC5996a26;
                            } else {
                                abstractC5996a0Mo13744x2 = abstractC5996a26.mo13744x(abstractC5996a28);
                                abstractC5996a0Mo13744x = abstractC5996a25.mo13744x(abstractC5996a28);
                            }
                            boolean zMo13739s2 = abstractC5996a29.mo13739s();
                            if (zMo13739s2) {
                                abstractC5996a0Mo13744x3 = abstractC5996a27;
                            } else {
                                abstractC5996a0Mo13744x53 = abstractC5996a0Mo13744x53.mo13744x(abstractC5996a29);
                                abstractC5996a0Mo13744x3 = abstractC5996a27.mo13744x(abstractC5996a29);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x);
                            AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x53.mo13730a(abstractC5996a0Mo13744x2);
                            if (!abstractC5996a0Mo13730a2.mo13740t()) {
                                if (abstractC5996a26.mo13740t()) {
                                    AbstractC6013p abstractC6013pM13816p = m13816p();
                                    AbstractC5996a0 abstractC5996a30 = abstractC6013pM13816p.f26912b;
                                    AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
                                    AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13786i.mo13730a(abstractC5996a25).mo13733f(abstractC5996a30);
                                    AbstractC5996a0 abstractC5996a0Mo13730a3 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f, abstractC5996a0Mo13733f, abstractC5996a30).mo13730a(abstractC6005h.f26891b);
                                    if (abstractC5996a0Mo13730a3.mo13740t()) {
                                        return new C6011n(abstractC6005h, abstractC5996a0Mo13730a3, abstractC6005h.f26892c.mo13723E(), 0);
                                    }
                                    AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC5996a0Mo13733f.mo13744x(abstractC5996a30.mo13730a(abstractC5996a0Mo13730a3)).mo13730a(abstractC5996a0Mo13730a3).mo13730a(abstractC5996a0Mo13786i).mo13733f(abstractC5996a0Mo13730a3).mo13730a(abstractC5996a0Mo13730a3);
                                    abstractC5996a0Mo13744x4 = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
                                    abstractC5996a0Mo13725G = abstractC5996a0Mo13730a4;
                                    abstractC5996a0 = abstractC5996a0Mo13730a3;
                                } else {
                                    AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
                                    AbstractC5996a0 abstractC5996a0Mo13744x54 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x53);
                                    AbstractC5996a0 abstractC5996a0Mo13744x55 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13744x2);
                                    AbstractC5996a0 abstractC5996a0Mo13744x56 = abstractC5996a0Mo13744x54.mo13744x(abstractC5996a0Mo13744x55);
                                    if (abstractC5996a0Mo13744x56.mo13740t()) {
                                        return new C6011n(abstractC6005h, abstractC5996a0Mo13744x56, abstractC6005h.f26892c.mo13723E(), 0);
                                    }
                                    AbstractC5996a0 abstractC5996a0Mo13744x57 = abstractC5996a0Mo13730a.mo13744x(abstractC5996a0Mo13724F);
                                    AbstractC5996a0 abstractC5996a0Mo13744x58 = !zMo13739s2 ? abstractC5996a0Mo13744x57.mo13744x(abstractC5996a29) : abstractC5996a0Mo13744x57;
                                    abstractC5996a0Mo13725G = abstractC5996a0Mo13744x55.mo13730a(abstractC5996a0Mo13724F).mo13725G(abstractC5996a0Mo13744x58, abstractC5996a27.mo13730a(abstractC5996a28));
                                    abstractC5996a0Mo13744x4 = !zMo13739s ? abstractC5996a0Mo13744x58.mo13744x(abstractC5996a28) : abstractC5996a0Mo13744x58;
                                    abstractC5996a0 = abstractC5996a0Mo13744x56;
                                }
                                c6011n = new C6011n(abstractC6005h, abstractC5996a0, abstractC5996a0Mo13725G, new AbstractC5996a0[]{abstractC5996a0Mo13744x4}, 0);
                                return c6011n;
                            }
                            break;
                        } else if (!abstractC5996a26.mo13740t()) {
                            return abstractC6013p.mo13783a(this);
                        }
                        return abstractC6005h.mo13762m();
                    }
                    AbstractC5996a0 abstractC5996a0Mo13744x59 = abstractC5996a0Arr2[0];
                    AbstractC5996a0 abstractC5996a31 = abstractC5996a0Arr[0];
                    boolean zMo13739s3 = abstractC5996a31.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC5996a0Mo13744x59.mo13744x(abstractC5996a25).mo13730a(zMo13739s3 ? abstractC5996a27 : abstractC5996a27.mo13744x(abstractC5996a31));
                    AbstractC5996a0 abstractC5996a0Mo13730a6 = abstractC5996a0Mo13744x59.mo13744x(abstractC5996a26).mo13730a(zMo13739s3 ? abstractC5996a0Mo13744x53 : abstractC5996a0Mo13744x53.mo13744x(abstractC5996a31));
                    if (!abstractC5996a0Mo13730a6.mo13740t()) {
                        AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a0Mo13730a6.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x60 = abstractC5996a0Mo13724F2.mo13744x(abstractC5996a0Mo13730a6);
                        if (!zMo13739s3) {
                            abstractC5996a0Mo13744x59 = abstractC5996a0Mo13744x59.mo13744x(abstractC5996a31);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13730a7 = abstractC5996a0Mo13730a5.mo13730a(abstractC5996a0Mo13730a6);
                        AbstractC5996a0 abstractC5996a0Mo13730a8 = abstractC5996a0Mo13730a7.mo13746z(abstractC5996a0Mo13730a5, abstractC5996a0Mo13724F2, abstractC6005h.f26891b).mo13744x(abstractC5996a0Mo13744x59).mo13730a(abstractC5996a0Mo13744x60);
                        AbstractC5996a0 abstractC5996a0Mo13744x61 = abstractC5996a0Mo13730a6.mo13744x(abstractC5996a0Mo13730a8);
                        if (!zMo13739s3) {
                            abstractC5996a0Mo13724F2 = abstractC5996a0Mo13724F2.mo13744x(abstractC5996a31);
                        }
                        c6011n = new C6011n(abstractC6005h, abstractC5996a0Mo13744x61, abstractC5996a0Mo13730a5.mo13746z(abstractC5996a0Mo13744x53, abstractC5996a0Mo13730a6, abstractC5996a27).mo13746z(abstractC5996a0Mo13724F2, abstractC5996a0Mo13730a7, abstractC5996a0Mo13730a8), new AbstractC5996a0[]{abstractC5996a0Mo13744x60.mo13744x(abstractC5996a0Mo13744x59)}, 0);
                        return c6011n;
                    }
                } else {
                    AbstractC5996a0 abstractC5996a0Mo13730a9 = abstractC5996a0Mo13744x53.mo13730a(abstractC5996a26);
                    AbstractC5996a0 abstractC5996a0Mo13730a10 = abstractC5996a27.mo13730a(abstractC5996a25);
                    if (!abstractC5996a0Mo13730a9.mo13740t()) {
                        AbstractC5996a0 abstractC5996a0Mo13733f2 = abstractC5996a0Mo13730a10.mo13733f(abstractC5996a0Mo13730a9);
                        AbstractC5996a0 abstractC5996a0Mo13730a11 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f2, abstractC5996a0Mo13733f2, abstractC5996a0Mo13730a9).mo13730a(abstractC6005h.f26891b);
                        return new C6011n(abstractC6005h, abstractC5996a0Mo13730a11, abstractC5996a0Mo13733f2.mo13744x(abstractC5996a0Mo13744x53.mo13730a(abstractC5996a0Mo13730a11)).mo13730a(abstractC5996a0Mo13730a11).mo13730a(abstractC5996a27), 0);
                    }
                }
                break;
                break;
            case 1:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a32 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x62 = this.f26912b;
                boolean zMo13740t = abstractC5996a0Mo13744x62.mo13740t();
                AbstractC6005h abstractC6005h2 = this.f26911a;
                if (!zMo13740t) {
                    AbstractC5996a0 abstractC5996a33 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a34 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
                    boolean zMo13739s4 = abstractC5996a33.mo13739s();
                    if (zMo13739s4) {
                        abstractC5996a0Mo13744x5 = abstractC5996a32;
                        abstractC5996a0Mo13744x6 = abstractC5996a34;
                    } else {
                        abstractC5996a0Mo13744x5 = abstractC5996a32.mo13744x(abstractC5996a33);
                        abstractC5996a0Mo13744x6 = abstractC5996a34.mo13744x(abstractC5996a33);
                    }
                    boolean zMo13739s5 = abstractC5996a0M13811j.mo13739s();
                    AbstractC5996a0 abstractC5996a35 = this.f26913c;
                    if (zMo13739s5) {
                        abstractC5996a0Mo13744x7 = abstractC5996a35;
                    } else {
                        abstractC5996a0Mo13744x62 = abstractC5996a0Mo13744x62.mo13744x(abstractC5996a0M13811j);
                        abstractC5996a0Mo13744x7 = abstractC5996a35.mo13744x(abstractC5996a0M13811j);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a12 = abstractC5996a0Mo13744x7.mo13730a(abstractC5996a0Mo13744x6);
                    AbstractC5996a0 abstractC5996a0Mo13730a13 = abstractC5996a0Mo13744x62.mo13730a(abstractC5996a0Mo13744x5);
                    if (!abstractC5996a0Mo13730a13.mo13740t()) {
                        if (abstractC5996a32.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p2 = m13816p();
                            AbstractC5996a0 abstractC5996a36 = abstractC6013pM13816p2.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i2 = abstractC6013pM13816p2.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f3 = abstractC5996a0Mo13786i2.mo13730a(abstractC5996a34).mo13733f(abstractC5996a36);
                            AbstractC5996a0 abstractC5996a0Mo13730a14 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f3, abstractC5996a0Mo13733f3, abstractC5996a36).mo13730a(abstractC6005h2.f26891b);
                            if (abstractC5996a0Mo13730a14.mo13740t()) {
                                return new C6011n(abstractC6005h2, abstractC5996a0Mo13730a14, abstractC6005h2.f26892c.mo13723E(), 1);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a15 = abstractC5996a0Mo13733f3.mo13744x(abstractC5996a36.mo13730a(abstractC5996a0Mo13730a14)).mo13730a(abstractC5996a0Mo13730a14).mo13730a(abstractC5996a0Mo13786i2).mo13733f(abstractC5996a0Mo13730a14).mo13730a(abstractC5996a0Mo13730a14);
                            abstractC5996a0Mo13744x8 = abstractC6005h2.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a1 = abstractC5996a0Mo13730a15;
                            abstractC5996a2 = abstractC5996a0Mo13730a14;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F3 = abstractC5996a0Mo13730a13.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x63 = abstractC5996a0Mo13730a12.mo13744x(abstractC5996a0Mo13744x62);
                            AbstractC5996a0 abstractC5996a0Mo13744x64 = abstractC5996a0Mo13730a12.mo13744x(abstractC5996a0Mo13744x5);
                            AbstractC5996a0 abstractC5996a0Mo13744x65 = abstractC5996a0Mo13744x63.mo13744x(abstractC5996a0Mo13744x64);
                            if (abstractC5996a0Mo13744x65.mo13740t()) {
                                return new C6011n(abstractC6005h2, abstractC5996a0Mo13744x65, abstractC6005h2.f26892c.mo13723E(), 1);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x66 = abstractC5996a0Mo13730a12.mo13744x(abstractC5996a0Mo13724F3);
                            abstractC5996a0Mo13744x8 = !zMo13739s5 ? abstractC5996a0Mo13744x66.mo13744x(abstractC5996a0M13811j) : abstractC5996a0Mo13744x66;
                            AbstractC5996a0 abstractC5996a0Mo13725G2 = abstractC5996a0Mo13744x64.mo13730a(abstractC5996a0Mo13724F3).mo13725G(abstractC5996a0Mo13744x8, abstractC5996a35.mo13730a(abstractC5996a33));
                            if (!zMo13739s4) {
                                abstractC5996a0Mo13744x8 = abstractC5996a0Mo13744x8.mo13744x(abstractC5996a33);
                            }
                            abstractC5996a1 = abstractC5996a0Mo13725G2;
                            abstractC5996a2 = abstractC5996a0Mo13744x65;
                        }
                        return new C6011n(abstractC6005h2, abstractC5996a2, abstractC5996a1, new AbstractC5996a0[]{abstractC5996a0Mo13744x8}, 1);
                    }
                    if (abstractC5996a0Mo13730a12.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a32.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h2.mo13762m();
            case 2:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a37 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x67 = this.f26912b;
                boolean zMo13740t2 = abstractC5996a0Mo13744x67.mo13740t();
                AbstractC6005h abstractC6005h3 = this.f26911a;
                if (!zMo13740t2) {
                    AbstractC5996a0 abstractC5996a38 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a39 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j2 = abstractC6013p.m13811j();
                    boolean zMo13739s6 = abstractC5996a38.mo13739s();
                    if (zMo13739s6) {
                        abstractC5996a0Mo13744x9 = abstractC5996a37;
                        abstractC5996a0Mo13744x10 = abstractC5996a39;
                    } else {
                        abstractC5996a0Mo13744x9 = abstractC5996a37.mo13744x(abstractC5996a38);
                        abstractC5996a0Mo13744x10 = abstractC5996a39.mo13744x(abstractC5996a38);
                    }
                    boolean zMo13739s7 = abstractC5996a0M13811j2.mo13739s();
                    AbstractC5996a0 abstractC5996a40 = this.f26913c;
                    if (zMo13739s7) {
                        abstractC5996a0Mo13744x11 = abstractC5996a40;
                    } else {
                        abstractC5996a0Mo13744x67 = abstractC5996a0Mo13744x67.mo13744x(abstractC5996a0M13811j2);
                        abstractC5996a0Mo13744x11 = abstractC5996a40.mo13744x(abstractC5996a0M13811j2);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a16 = abstractC5996a0Mo13744x11.mo13730a(abstractC5996a0Mo13744x10);
                    AbstractC5996a0 abstractC5996a0Mo13730a17 = abstractC5996a0Mo13744x67.mo13730a(abstractC5996a0Mo13744x9);
                    if (!abstractC5996a0Mo13730a17.mo13740t()) {
                        if (abstractC5996a37.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p3 = m13816p();
                            AbstractC5996a0 abstractC5996a41 = abstractC6013pM13816p3.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i3 = abstractC6013pM13816p3.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f4 = abstractC5996a0Mo13786i3.mo13730a(abstractC5996a39).mo13733f(abstractC5996a41);
                            AbstractC5996a0 abstractC5996a0Mo13730a18 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f4, abstractC5996a0Mo13733f4, abstractC5996a41).mo13730a(abstractC6005h3.f26891b);
                            if (abstractC5996a0Mo13730a18.mo13740t()) {
                                return new C6011n(abstractC6005h3, abstractC5996a0Mo13730a18, abstractC6005h3.f26892c.mo13723E(), 2);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a19 = abstractC5996a0Mo13733f4.mo13744x(abstractC5996a41.mo13730a(abstractC5996a0Mo13730a18)).mo13730a(abstractC5996a0Mo13730a18).mo13730a(abstractC5996a0Mo13786i3).mo13733f(abstractC5996a0Mo13730a18).mo13730a(abstractC5996a0Mo13730a18);
                            abstractC5996a0Mo13744x12 = abstractC6005h3.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a3 = abstractC5996a0Mo13730a19;
                            abstractC5996a4 = abstractC5996a0Mo13730a18;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13730a17.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x68 = abstractC5996a0Mo13730a16.mo13744x(abstractC5996a0Mo13744x67);
                            AbstractC5996a0 abstractC5996a0Mo13744x69 = abstractC5996a0Mo13730a16.mo13744x(abstractC5996a0Mo13744x9);
                            AbstractC5996a0 abstractC5996a0Mo13744x70 = abstractC5996a0Mo13744x68.mo13744x(abstractC5996a0Mo13744x69);
                            if (abstractC5996a0Mo13744x70.mo13740t()) {
                                return new C6011n(abstractC6005h3, abstractC5996a0Mo13744x70, abstractC6005h3.f26892c.mo13723E(), 2);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x71 = abstractC5996a0Mo13730a16.mo13744x(abstractC5996a0Mo13724F4);
                            abstractC5996a0Mo13744x12 = !zMo13739s7 ? abstractC5996a0Mo13744x71.mo13744x(abstractC5996a0M13811j2) : abstractC5996a0Mo13744x71;
                            AbstractC5996a0 abstractC5996a0Mo13725G3 = abstractC5996a0Mo13744x69.mo13730a(abstractC5996a0Mo13724F4).mo13725G(abstractC5996a0Mo13744x12, abstractC5996a40.mo13730a(abstractC5996a38));
                            if (!zMo13739s6) {
                                abstractC5996a0Mo13744x12 = abstractC5996a0Mo13744x12.mo13744x(abstractC5996a38);
                            }
                            abstractC5996a3 = abstractC5996a0Mo13725G3;
                            abstractC5996a4 = abstractC5996a0Mo13744x70;
                        }
                        return new C6011n(abstractC6005h3, abstractC5996a4, abstractC5996a3, new AbstractC5996a0[]{abstractC5996a0Mo13744x12}, 2);
                    }
                    if (abstractC5996a0Mo13730a16.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a37.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h3.mo13762m();
            case 3:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a42 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x72 = this.f26912b;
                boolean zMo13740t3 = abstractC5996a0Mo13744x72.mo13740t();
                AbstractC6005h abstractC6005h4 = this.f26911a;
                if (!zMo13740t3) {
                    AbstractC5996a0 abstractC5996a43 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a44 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j3 = abstractC6013p.m13811j();
                    boolean zMo13739s8 = abstractC5996a43.mo13739s();
                    if (zMo13739s8) {
                        abstractC5996a0Mo13744x13 = abstractC5996a42;
                        abstractC5996a0Mo13744x14 = abstractC5996a44;
                    } else {
                        abstractC5996a0Mo13744x13 = abstractC5996a42.mo13744x(abstractC5996a43);
                        abstractC5996a0Mo13744x14 = abstractC5996a44.mo13744x(abstractC5996a43);
                    }
                    boolean zMo13739s9 = abstractC5996a0M13811j3.mo13739s();
                    AbstractC5996a0 abstractC5996a45 = this.f26913c;
                    if (zMo13739s9) {
                        abstractC5996a0Mo13744x15 = abstractC5996a45;
                    } else {
                        abstractC5996a0Mo13744x72 = abstractC5996a0Mo13744x72.mo13744x(abstractC5996a0M13811j3);
                        abstractC5996a0Mo13744x15 = abstractC5996a45.mo13744x(abstractC5996a0M13811j3);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a20 = abstractC5996a0Mo13744x15.mo13730a(abstractC5996a0Mo13744x14);
                    AbstractC5996a0 abstractC5996a0Mo13730a21 = abstractC5996a0Mo13744x72.mo13730a(abstractC5996a0Mo13744x13);
                    if (!abstractC5996a0Mo13730a21.mo13740t()) {
                        if (abstractC5996a42.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p4 = m13816p();
                            AbstractC5996a0 abstractC5996a46 = abstractC6013pM13816p4.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i4 = abstractC6013pM13816p4.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f5 = abstractC5996a0Mo13786i4.mo13730a(abstractC5996a44).mo13733f(abstractC5996a46);
                            AbstractC5996a0 abstractC5996a0Mo13730a22 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f5, abstractC5996a0Mo13733f5, abstractC5996a46).mo13730a(abstractC6005h4.f26891b);
                            if (abstractC5996a0Mo13730a22.mo13740t()) {
                                return new C6011n(abstractC6005h4, abstractC5996a0Mo13730a22, abstractC6005h4.f26892c.mo13723E(), 3);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a23 = abstractC5996a0Mo13733f5.mo13744x(abstractC5996a46.mo13730a(abstractC5996a0Mo13730a22)).mo13730a(abstractC5996a0Mo13730a22).mo13730a(abstractC5996a0Mo13786i4).mo13733f(abstractC5996a0Mo13730a22).mo13730a(abstractC5996a0Mo13730a22);
                            abstractC5996a0Mo13744x16 = abstractC6005h4.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a5 = abstractC5996a0Mo13730a23;
                            abstractC5996a6 = abstractC5996a0Mo13730a22;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F5 = abstractC5996a0Mo13730a21.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x73 = abstractC5996a0Mo13730a20.mo13744x(abstractC5996a0Mo13744x72);
                            AbstractC5996a0 abstractC5996a0Mo13744x74 = abstractC5996a0Mo13730a20.mo13744x(abstractC5996a0Mo13744x13);
                            AbstractC5996a0 abstractC5996a0Mo13744x75 = abstractC5996a0Mo13744x73.mo13744x(abstractC5996a0Mo13744x74);
                            if (abstractC5996a0Mo13744x75.mo13740t()) {
                                return new C6011n(abstractC6005h4, abstractC5996a0Mo13744x75, abstractC6005h4.f26892c.mo13723E(), 3);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x76 = abstractC5996a0Mo13730a20.mo13744x(abstractC5996a0Mo13724F5);
                            abstractC5996a0Mo13744x16 = !zMo13739s9 ? abstractC5996a0Mo13744x76.mo13744x(abstractC5996a0M13811j3) : abstractC5996a0Mo13744x76;
                            AbstractC5996a0 abstractC5996a0Mo13725G4 = abstractC5996a0Mo13744x74.mo13730a(abstractC5996a0Mo13724F5).mo13725G(abstractC5996a0Mo13744x16, abstractC5996a45.mo13730a(abstractC5996a43));
                            if (!zMo13739s8) {
                                abstractC5996a0Mo13744x16 = abstractC5996a0Mo13744x16.mo13744x(abstractC5996a43);
                            }
                            abstractC5996a5 = abstractC5996a0Mo13725G4;
                            abstractC5996a6 = abstractC5996a0Mo13744x75;
                        }
                        return new C6011n(abstractC6005h4, abstractC5996a6, abstractC5996a5, new AbstractC5996a0[]{abstractC5996a0Mo13744x16}, 3);
                    }
                    if (abstractC5996a0Mo13730a20.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a42.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h4.mo13762m();
            case 4:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a47 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x77 = this.f26912b;
                boolean zMo13740t4 = abstractC5996a0Mo13744x77.mo13740t();
                AbstractC6005h abstractC6005h5 = this.f26911a;
                if (!zMo13740t4) {
                    AbstractC5996a0 abstractC5996a48 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a49 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j4 = abstractC6013p.m13811j();
                    boolean zMo13739s10 = abstractC5996a48.mo13739s();
                    if (zMo13739s10) {
                        abstractC5996a0Mo13744x17 = abstractC5996a47;
                        abstractC5996a0Mo13744x18 = abstractC5996a49;
                    } else {
                        abstractC5996a0Mo13744x17 = abstractC5996a47.mo13744x(abstractC5996a48);
                        abstractC5996a0Mo13744x18 = abstractC5996a49.mo13744x(abstractC5996a48);
                    }
                    boolean zMo13739s11 = abstractC5996a0M13811j4.mo13739s();
                    AbstractC5996a0 abstractC5996a50 = this.f26913c;
                    if (zMo13739s11) {
                        abstractC5996a0Mo13744x19 = abstractC5996a50;
                    } else {
                        abstractC5996a0Mo13744x77 = abstractC5996a0Mo13744x77.mo13744x(abstractC5996a0M13811j4);
                        abstractC5996a0Mo13744x19 = abstractC5996a50.mo13744x(abstractC5996a0M13811j4);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a24 = abstractC5996a0Mo13744x19.mo13730a(abstractC5996a0Mo13744x18);
                    AbstractC5996a0 abstractC5996a0Mo13730a25 = abstractC5996a0Mo13744x77.mo13730a(abstractC5996a0Mo13744x17);
                    if (!abstractC5996a0Mo13730a25.mo13740t()) {
                        if (abstractC5996a47.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p5 = m13816p();
                            AbstractC5996a0 abstractC5996a51 = abstractC6013pM13816p5.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i5 = abstractC6013pM13816p5.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f6 = abstractC5996a0Mo13786i5.mo13730a(abstractC5996a49).mo13733f(abstractC5996a51);
                            AbstractC5996a0 abstractC5996a0Mo13730a26 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f6, abstractC5996a0Mo13733f6, abstractC5996a51).mo13730a(abstractC6005h5.f26891b);
                            if (abstractC5996a0Mo13730a26.mo13740t()) {
                                return new C6011n(abstractC6005h5, abstractC5996a0Mo13730a26, abstractC6005h5.f26892c.mo13723E(), 4);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a27 = abstractC5996a0Mo13733f6.mo13744x(abstractC5996a51.mo13730a(abstractC5996a0Mo13730a26)).mo13730a(abstractC5996a0Mo13730a26).mo13730a(abstractC5996a0Mo13786i5).mo13733f(abstractC5996a0Mo13730a26).mo13730a(abstractC5996a0Mo13730a26);
                            abstractC5996a0Mo13744x20 = abstractC6005h5.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a7 = abstractC5996a0Mo13730a27;
                            abstractC5996a8 = abstractC5996a0Mo13730a26;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F6 = abstractC5996a0Mo13730a25.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x78 = abstractC5996a0Mo13730a24.mo13744x(abstractC5996a0Mo13744x77);
                            AbstractC5996a0 abstractC5996a0Mo13744x79 = abstractC5996a0Mo13730a24.mo13744x(abstractC5996a0Mo13744x17);
                            AbstractC5996a0 abstractC5996a0Mo13744x80 = abstractC5996a0Mo13744x78.mo13744x(abstractC5996a0Mo13744x79);
                            if (abstractC5996a0Mo13744x80.mo13740t()) {
                                return new C6011n(abstractC6005h5, abstractC5996a0Mo13744x80, abstractC6005h5.f26892c.mo13723E(), 4);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x81 = abstractC5996a0Mo13730a24.mo13744x(abstractC5996a0Mo13724F6);
                            abstractC5996a0Mo13744x20 = !zMo13739s11 ? abstractC5996a0Mo13744x81.mo13744x(abstractC5996a0M13811j4) : abstractC5996a0Mo13744x81;
                            AbstractC5996a0 abstractC5996a0Mo13725G5 = abstractC5996a0Mo13744x79.mo13730a(abstractC5996a0Mo13724F6).mo13725G(abstractC5996a0Mo13744x20, abstractC5996a50.mo13730a(abstractC5996a48));
                            if (!zMo13739s10) {
                                abstractC5996a0Mo13744x20 = abstractC5996a0Mo13744x20.mo13744x(abstractC5996a48);
                            }
                            abstractC5996a7 = abstractC5996a0Mo13725G5;
                            abstractC5996a8 = abstractC5996a0Mo13744x80;
                        }
                        return new C6011n(abstractC6005h5, abstractC5996a8, abstractC5996a7, new AbstractC5996a0[]{abstractC5996a0Mo13744x20}, 4);
                    }
                    if (abstractC5996a0Mo13730a24.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a47.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h5.mo13762m();
            case 5:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a52 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x82 = this.f26912b;
                boolean zMo13740t5 = abstractC5996a0Mo13744x82.mo13740t();
                AbstractC6005h abstractC6005h6 = this.f26911a;
                if (!zMo13740t5) {
                    AbstractC5996a0 abstractC5996a53 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a54 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j5 = abstractC6013p.m13811j();
                    boolean zMo13739s12 = abstractC5996a53.mo13739s();
                    if (zMo13739s12) {
                        abstractC5996a0Mo13744x21 = abstractC5996a52;
                        abstractC5996a0Mo13744x22 = abstractC5996a54;
                    } else {
                        abstractC5996a0Mo13744x21 = abstractC5996a52.mo13744x(abstractC5996a53);
                        abstractC5996a0Mo13744x22 = abstractC5996a54.mo13744x(abstractC5996a53);
                    }
                    boolean zMo13739s13 = abstractC5996a0M13811j5.mo13739s();
                    AbstractC5996a0 abstractC5996a55 = this.f26913c;
                    if (zMo13739s13) {
                        abstractC5996a0Mo13744x23 = abstractC5996a55;
                    } else {
                        abstractC5996a0Mo13744x82 = abstractC5996a0Mo13744x82.mo13744x(abstractC5996a0M13811j5);
                        abstractC5996a0Mo13744x23 = abstractC5996a55.mo13744x(abstractC5996a0M13811j5);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a28 = abstractC5996a0Mo13744x23.mo13730a(abstractC5996a0Mo13744x22);
                    AbstractC5996a0 abstractC5996a0Mo13730a29 = abstractC5996a0Mo13744x82.mo13730a(abstractC5996a0Mo13744x21);
                    if (!abstractC5996a0Mo13730a29.mo13740t()) {
                        if (abstractC5996a52.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p6 = m13816p();
                            AbstractC5996a0 abstractC5996a56 = abstractC6013pM13816p6.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i6 = abstractC6013pM13816p6.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f7 = abstractC5996a0Mo13786i6.mo13730a(abstractC5996a54).mo13733f(abstractC5996a56);
                            AbstractC5996a0 abstractC5996a0Mo13731b = abstractC5996a0Mo13733f7.mo13724F().mo13730a(abstractC5996a0Mo13733f7).mo13730a(abstractC5996a56).mo13731b();
                            if (abstractC5996a0Mo13731b.mo13740t()) {
                                return new C6011n(abstractC6005h6, abstractC5996a0Mo13731b, abstractC6005h6.f26892c, 5);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a30 = abstractC5996a0Mo13733f7.mo13744x(abstractC5996a56.mo13730a(abstractC5996a0Mo13731b)).mo13730a(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13786i6).mo13733f(abstractC5996a0Mo13731b).mo13730a(abstractC5996a0Mo13731b);
                            abstractC5996a0Mo13744x24 = abstractC6005h6.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a9 = abstractC5996a0Mo13730a30;
                            abstractC5996a10 = abstractC5996a0Mo13731b;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F7 = abstractC5996a0Mo13730a29.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x83 = abstractC5996a0Mo13730a28.mo13744x(abstractC5996a0Mo13744x82);
                            AbstractC5996a0 abstractC5996a0Mo13744x84 = abstractC5996a0Mo13730a28.mo13744x(abstractC5996a0Mo13744x21);
                            AbstractC5996a0 abstractC5996a0Mo13744x85 = abstractC5996a0Mo13744x83.mo13744x(abstractC5996a0Mo13744x84);
                            if (abstractC5996a0Mo13744x85.mo13740t()) {
                                return new C6011n(abstractC6005h6, abstractC5996a0Mo13744x85, abstractC6005h6.f26892c, 5);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x86 = abstractC5996a0Mo13730a28.mo13744x(abstractC5996a0Mo13724F7);
                            abstractC5996a0Mo13744x24 = !zMo13739s13 ? abstractC5996a0Mo13744x86.mo13744x(abstractC5996a0M13811j5) : abstractC5996a0Mo13744x86;
                            AbstractC5996a0 abstractC5996a0Mo13725G6 = abstractC5996a0Mo13744x84.mo13730a(abstractC5996a0Mo13724F7).mo13725G(abstractC5996a0Mo13744x24, abstractC5996a55.mo13730a(abstractC5996a53));
                            if (!zMo13739s12) {
                                abstractC5996a0Mo13744x24 = abstractC5996a0Mo13744x24.mo13744x(abstractC5996a53);
                            }
                            abstractC5996a9 = abstractC5996a0Mo13725G6;
                            abstractC5996a10 = abstractC5996a0Mo13744x85;
                        }
                        return new C6011n(abstractC6005h6, abstractC5996a10, abstractC5996a9, new AbstractC5996a0[]{abstractC5996a0Mo13744x24}, 5);
                    }
                    if (abstractC5996a0Mo13730a28.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a52.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h6.mo13762m();
            case 6:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a57 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x87 = this.f26912b;
                boolean zMo13740t6 = abstractC5996a0Mo13744x87.mo13740t();
                AbstractC6005h abstractC6005h7 = this.f26911a;
                if (!zMo13740t6) {
                    AbstractC5996a0 abstractC5996a58 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a59 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j6 = abstractC6013p.m13811j();
                    boolean zMo13739s14 = abstractC5996a58.mo13739s();
                    if (zMo13739s14) {
                        abstractC5996a0Mo13744x25 = abstractC5996a57;
                        abstractC5996a0Mo13744x26 = abstractC5996a59;
                    } else {
                        abstractC5996a0Mo13744x25 = abstractC5996a57.mo13744x(abstractC5996a58);
                        abstractC5996a0Mo13744x26 = abstractC5996a59.mo13744x(abstractC5996a58);
                    }
                    boolean zMo13739s15 = abstractC5996a0M13811j6.mo13739s();
                    AbstractC5996a0 abstractC5996a60 = this.f26913c;
                    if (zMo13739s15) {
                        abstractC5996a0Mo13744x27 = abstractC5996a60;
                    } else {
                        abstractC5996a0Mo13744x87 = abstractC5996a0Mo13744x87.mo13744x(abstractC5996a0M13811j6);
                        abstractC5996a0Mo13744x27 = abstractC5996a60.mo13744x(abstractC5996a0M13811j6);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a31 = abstractC5996a0Mo13744x27.mo13730a(abstractC5996a0Mo13744x26);
                    AbstractC5996a0 abstractC5996a0Mo13730a32 = abstractC5996a0Mo13744x87.mo13730a(abstractC5996a0Mo13744x25);
                    if (!abstractC5996a0Mo13730a32.mo13740t()) {
                        if (abstractC5996a57.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p7 = m13816p();
                            AbstractC5996a0 abstractC5996a61 = abstractC6013pM13816p7.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i7 = abstractC6013pM13816p7.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f8 = abstractC5996a0Mo13786i7.mo13730a(abstractC5996a59).mo13733f(abstractC5996a61);
                            AbstractC5996a0 abstractC5996a0Mo13730a33 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f8, abstractC5996a0Mo13733f8, abstractC5996a61).mo13730a(abstractC6005h7.f26891b);
                            if (abstractC5996a0Mo13730a33.mo13740t()) {
                                return new C6011n(abstractC6005h7, abstractC5996a0Mo13730a33, abstractC6005h7.f26892c.mo13723E(), 6);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a34 = abstractC5996a0Mo13733f8.mo13744x(abstractC5996a61.mo13730a(abstractC5996a0Mo13730a33)).mo13730a(abstractC5996a0Mo13730a33).mo13730a(abstractC5996a0Mo13786i7).mo13733f(abstractC5996a0Mo13730a33).mo13730a(abstractC5996a0Mo13730a33);
                            abstractC5996a0Mo13744x28 = abstractC6005h7.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a11 = abstractC5996a0Mo13730a34;
                            abstractC5996a12 = abstractC5996a0Mo13730a33;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F8 = abstractC5996a0Mo13730a32.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x88 = abstractC5996a0Mo13730a31.mo13744x(abstractC5996a0Mo13744x87);
                            AbstractC5996a0 abstractC5996a0Mo13744x89 = abstractC5996a0Mo13730a31.mo13744x(abstractC5996a0Mo13744x25);
                            AbstractC5996a0 abstractC5996a0Mo13744x90 = abstractC5996a0Mo13744x88.mo13744x(abstractC5996a0Mo13744x89);
                            if (abstractC5996a0Mo13744x90.mo13740t()) {
                                return new C6011n(abstractC6005h7, abstractC5996a0Mo13744x90, abstractC6005h7.f26892c.mo13723E(), 6);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x91 = abstractC5996a0Mo13730a31.mo13744x(abstractC5996a0Mo13724F8);
                            abstractC5996a0Mo13744x28 = !zMo13739s15 ? abstractC5996a0Mo13744x91.mo13744x(abstractC5996a0M13811j6) : abstractC5996a0Mo13744x91;
                            AbstractC5996a0 abstractC5996a0Mo13725G7 = abstractC5996a0Mo13744x89.mo13730a(abstractC5996a0Mo13724F8).mo13725G(abstractC5996a0Mo13744x28, abstractC5996a60.mo13730a(abstractC5996a58));
                            if (!zMo13739s14) {
                                abstractC5996a0Mo13744x28 = abstractC5996a0Mo13744x28.mo13744x(abstractC5996a58);
                            }
                            abstractC5996a11 = abstractC5996a0Mo13725G7;
                            abstractC5996a12 = abstractC5996a0Mo13744x90;
                        }
                        return new C6011n(abstractC6005h7, abstractC5996a12, abstractC5996a11, new AbstractC5996a0[]{abstractC5996a0Mo13744x28}, 6);
                    }
                    if (abstractC5996a0Mo13730a31.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a57.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h7.mo13762m();
            case 7:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a62 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x92 = this.f26912b;
                boolean zMo13740t7 = abstractC5996a0Mo13744x92.mo13740t();
                AbstractC6005h abstractC6005h8 = this.f26911a;
                if (!zMo13740t7) {
                    AbstractC5996a0 abstractC5996a63 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a64 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j7 = abstractC6013p.m13811j();
                    boolean zMo13739s16 = abstractC5996a63.mo13739s();
                    if (zMo13739s16) {
                        abstractC5996a0Mo13744x29 = abstractC5996a62;
                        abstractC5996a0Mo13744x30 = abstractC5996a64;
                    } else {
                        abstractC5996a0Mo13744x29 = abstractC5996a62.mo13744x(abstractC5996a63);
                        abstractC5996a0Mo13744x30 = abstractC5996a64.mo13744x(abstractC5996a63);
                    }
                    boolean zMo13739s17 = abstractC5996a0M13811j7.mo13739s();
                    AbstractC5996a0 abstractC5996a65 = this.f26913c;
                    if (zMo13739s17) {
                        abstractC5996a0Mo13744x31 = abstractC5996a65;
                    } else {
                        abstractC5996a0Mo13744x92 = abstractC5996a0Mo13744x92.mo13744x(abstractC5996a0M13811j7);
                        abstractC5996a0Mo13744x31 = abstractC5996a65.mo13744x(abstractC5996a0M13811j7);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a35 = abstractC5996a0Mo13744x31.mo13730a(abstractC5996a0Mo13744x30);
                    AbstractC5996a0 abstractC5996a0Mo13730a36 = abstractC5996a0Mo13744x92.mo13730a(abstractC5996a0Mo13744x29);
                    if (!abstractC5996a0Mo13730a36.mo13740t()) {
                        if (abstractC5996a62.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p8 = m13816p();
                            AbstractC5996a0 abstractC5996a66 = abstractC6013pM13816p8.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i8 = abstractC6013pM13816p8.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f9 = abstractC5996a0Mo13786i8.mo13730a(abstractC5996a64).mo13733f(abstractC5996a66);
                            AbstractC5996a0 abstractC5996a0Mo13731b2 = abstractC5996a0Mo13733f9.mo13724F().mo13730a(abstractC5996a0Mo13733f9).mo13730a(abstractC5996a66).mo13731b();
                            if (abstractC5996a0Mo13731b2.mo13740t()) {
                                return new C6011n(abstractC6005h8, abstractC5996a0Mo13731b2, abstractC6005h8.f26892c.mo13723E(), 7);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a37 = abstractC5996a0Mo13733f9.mo13744x(abstractC5996a66.mo13730a(abstractC5996a0Mo13731b2)).mo13730a(abstractC5996a0Mo13731b2).mo13730a(abstractC5996a0Mo13786i8).mo13733f(abstractC5996a0Mo13731b2).mo13730a(abstractC5996a0Mo13731b2);
                            abstractC5996a0Mo13744x32 = abstractC6005h8.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a13 = abstractC5996a0Mo13730a37;
                            abstractC5996a14 = abstractC5996a0Mo13731b2;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F9 = abstractC5996a0Mo13730a36.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x93 = abstractC5996a0Mo13730a35.mo13744x(abstractC5996a0Mo13744x92);
                            AbstractC5996a0 abstractC5996a0Mo13744x94 = abstractC5996a0Mo13730a35.mo13744x(abstractC5996a0Mo13744x29);
                            AbstractC5996a0 abstractC5996a0Mo13744x95 = abstractC5996a0Mo13744x93.mo13744x(abstractC5996a0Mo13744x94);
                            if (abstractC5996a0Mo13744x95.mo13740t()) {
                                return new C6011n(abstractC6005h8, abstractC5996a0Mo13744x95, abstractC6005h8.f26892c.mo13723E(), 7);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x96 = abstractC5996a0Mo13730a35.mo13744x(abstractC5996a0Mo13724F9);
                            abstractC5996a0Mo13744x32 = !zMo13739s17 ? abstractC5996a0Mo13744x96.mo13744x(abstractC5996a0M13811j7) : abstractC5996a0Mo13744x96;
                            AbstractC5996a0 abstractC5996a0Mo13725G8 = abstractC5996a0Mo13744x94.mo13730a(abstractC5996a0Mo13724F9).mo13725G(abstractC5996a0Mo13744x32, abstractC5996a65.mo13730a(abstractC5996a63));
                            if (!zMo13739s16) {
                                abstractC5996a0Mo13744x32 = abstractC5996a0Mo13744x32.mo13744x(abstractC5996a63);
                            }
                            abstractC5996a13 = abstractC5996a0Mo13725G8;
                            abstractC5996a14 = abstractC5996a0Mo13744x95;
                        }
                        return new C6011n(abstractC6005h8, abstractC5996a14, abstractC5996a13, new AbstractC5996a0[]{abstractC5996a0Mo13744x32}, 7);
                    }
                    if (abstractC5996a0Mo13730a35.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a62.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h8.mo13762m();
            case 8:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a67 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x97 = this.f26912b;
                boolean zMo13740t8 = abstractC5996a0Mo13744x97.mo13740t();
                AbstractC6005h abstractC6005h9 = this.f26911a;
                if (!zMo13740t8) {
                    AbstractC5996a0 abstractC5996a68 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a69 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j8 = abstractC6013p.m13811j();
                    boolean zMo13739s18 = abstractC5996a68.mo13739s();
                    if (zMo13739s18) {
                        abstractC5996a0Mo13744x33 = abstractC5996a67;
                        abstractC5996a0Mo13744x34 = abstractC5996a69;
                    } else {
                        abstractC5996a0Mo13744x33 = abstractC5996a67.mo13744x(abstractC5996a68);
                        abstractC5996a0Mo13744x34 = abstractC5996a69.mo13744x(abstractC5996a68);
                    }
                    boolean zMo13739s19 = abstractC5996a0M13811j8.mo13739s();
                    AbstractC5996a0 abstractC5996a70 = this.f26913c;
                    if (zMo13739s19) {
                        abstractC5996a0Mo13744x35 = abstractC5996a70;
                    } else {
                        abstractC5996a0Mo13744x97 = abstractC5996a0Mo13744x97.mo13744x(abstractC5996a0M13811j8);
                        abstractC5996a0Mo13744x35 = abstractC5996a70.mo13744x(abstractC5996a0M13811j8);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a38 = abstractC5996a0Mo13744x35.mo13730a(abstractC5996a0Mo13744x34);
                    AbstractC5996a0 abstractC5996a0Mo13730a39 = abstractC5996a0Mo13744x97.mo13730a(abstractC5996a0Mo13744x33);
                    if (!abstractC5996a0Mo13730a39.mo13740t()) {
                        if (abstractC5996a67.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p9 = m13816p();
                            AbstractC5996a0 abstractC5996a71 = abstractC6013pM13816p9.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i9 = abstractC6013pM13816p9.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f10 = abstractC5996a0Mo13786i9.mo13730a(abstractC5996a69).mo13733f(abstractC5996a71);
                            AbstractC5996a0 abstractC5996a0Mo13730a40 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f10, abstractC5996a0Mo13733f10, abstractC5996a71).mo13730a(abstractC6005h9.f26891b);
                            if (abstractC5996a0Mo13730a40.mo13740t()) {
                                return new C6011n(abstractC6005h9, abstractC5996a0Mo13730a40, abstractC6005h9.f26892c.mo13723E(), 8);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a41 = abstractC5996a0Mo13733f10.mo13744x(abstractC5996a71.mo13730a(abstractC5996a0Mo13730a40)).mo13730a(abstractC5996a0Mo13730a40).mo13730a(abstractC5996a0Mo13786i9).mo13733f(abstractC5996a0Mo13730a40).mo13730a(abstractC5996a0Mo13730a40);
                            abstractC5996a0Mo13744x36 = abstractC6005h9.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a15 = abstractC5996a0Mo13730a41;
                            abstractC5996a16 = abstractC5996a0Mo13730a40;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F10 = abstractC5996a0Mo13730a39.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x98 = abstractC5996a0Mo13730a38.mo13744x(abstractC5996a0Mo13744x97);
                            AbstractC5996a0 abstractC5996a0Mo13744x99 = abstractC5996a0Mo13730a38.mo13744x(abstractC5996a0Mo13744x33);
                            AbstractC5996a0 abstractC5996a0Mo13744x100 = abstractC5996a0Mo13744x98.mo13744x(abstractC5996a0Mo13744x99);
                            if (abstractC5996a0Mo13744x100.mo13740t()) {
                                return new C6011n(abstractC6005h9, abstractC5996a0Mo13744x100, abstractC6005h9.f26892c.mo13723E(), 8);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x101 = abstractC5996a0Mo13730a38.mo13744x(abstractC5996a0Mo13724F10);
                            abstractC5996a0Mo13744x36 = !zMo13739s19 ? abstractC5996a0Mo13744x101.mo13744x(abstractC5996a0M13811j8) : abstractC5996a0Mo13744x101;
                            AbstractC5996a0 abstractC5996a0Mo13725G9 = abstractC5996a0Mo13744x99.mo13730a(abstractC5996a0Mo13724F10).mo13725G(abstractC5996a0Mo13744x36, abstractC5996a70.mo13730a(abstractC5996a68));
                            if (!zMo13739s18) {
                                abstractC5996a0Mo13744x36 = abstractC5996a0Mo13744x36.mo13744x(abstractC5996a68);
                            }
                            abstractC5996a15 = abstractC5996a0Mo13725G9;
                            abstractC5996a16 = abstractC5996a0Mo13744x100;
                        }
                        return new C6011n(abstractC6005h9, abstractC5996a16, abstractC5996a15, new AbstractC5996a0[]{abstractC5996a0Mo13744x36}, 8);
                    }
                    if (abstractC5996a0Mo13730a38.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a67.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h9.mo13762m();
            case 9:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a72 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x102 = this.f26912b;
                boolean zMo13740t9 = abstractC5996a0Mo13744x102.mo13740t();
                AbstractC6005h abstractC6005h10 = this.f26911a;
                if (!zMo13740t9) {
                    AbstractC5996a0 abstractC5996a73 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a74 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j9 = abstractC6013p.m13811j();
                    boolean zMo13739s20 = abstractC5996a73.mo13739s();
                    if (zMo13739s20) {
                        abstractC5996a0Mo13744x37 = abstractC5996a72;
                        abstractC5996a0Mo13744x38 = abstractC5996a74;
                    } else {
                        abstractC5996a0Mo13744x37 = abstractC5996a72.mo13744x(abstractC5996a73);
                        abstractC5996a0Mo13744x38 = abstractC5996a74.mo13744x(abstractC5996a73);
                    }
                    boolean zMo13739s21 = abstractC5996a0M13811j9.mo13739s();
                    AbstractC5996a0 abstractC5996a75 = this.f26913c;
                    if (zMo13739s21) {
                        abstractC5996a0Mo13744x39 = abstractC5996a75;
                    } else {
                        abstractC5996a0Mo13744x102 = abstractC5996a0Mo13744x102.mo13744x(abstractC5996a0M13811j9);
                        abstractC5996a0Mo13744x39 = abstractC5996a75.mo13744x(abstractC5996a0M13811j9);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a42 = abstractC5996a0Mo13744x39.mo13730a(abstractC5996a0Mo13744x38);
                    AbstractC5996a0 abstractC5996a0Mo13730a43 = abstractC5996a0Mo13744x102.mo13730a(abstractC5996a0Mo13744x37);
                    if (!abstractC5996a0Mo13730a43.mo13740t()) {
                        if (abstractC5996a72.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p10 = m13816p();
                            AbstractC5996a0 abstractC5996a76 = abstractC6013pM13816p10.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i10 = abstractC6013pM13816p10.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f11 = abstractC5996a0Mo13786i10.mo13730a(abstractC5996a74).mo13733f(abstractC5996a76);
                            AbstractC5996a0 abstractC5996a0Mo13730a44 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f11, abstractC5996a0Mo13733f11, abstractC5996a76).mo13730a(abstractC6005h10.f26891b);
                            if (abstractC5996a0Mo13730a44.mo13740t()) {
                                return new C6011n(abstractC6005h10, abstractC5996a0Mo13730a44, abstractC6005h10.f26892c.mo13723E(), 9);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a45 = abstractC5996a0Mo13733f11.mo13744x(abstractC5996a76.mo13730a(abstractC5996a0Mo13730a44)).mo13730a(abstractC5996a0Mo13730a44).mo13730a(abstractC5996a0Mo13786i10).mo13733f(abstractC5996a0Mo13730a44).mo13730a(abstractC5996a0Mo13730a44);
                            abstractC5996a0Mo13744x40 = abstractC6005h10.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a17 = abstractC5996a0Mo13730a45;
                            abstractC5996a18 = abstractC5996a0Mo13730a44;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F11 = abstractC5996a0Mo13730a43.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x103 = abstractC5996a0Mo13730a42.mo13744x(abstractC5996a0Mo13744x102);
                            AbstractC5996a0 abstractC5996a0Mo13744x104 = abstractC5996a0Mo13730a42.mo13744x(abstractC5996a0Mo13744x37);
                            AbstractC5996a0 abstractC5996a0Mo13744x105 = abstractC5996a0Mo13744x103.mo13744x(abstractC5996a0Mo13744x104);
                            if (abstractC5996a0Mo13744x105.mo13740t()) {
                                return new C6011n(abstractC6005h10, abstractC5996a0Mo13744x105, abstractC6005h10.f26892c.mo13723E(), 9);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x106 = abstractC5996a0Mo13730a42.mo13744x(abstractC5996a0Mo13724F11);
                            abstractC5996a0Mo13744x40 = !zMo13739s21 ? abstractC5996a0Mo13744x106.mo13744x(abstractC5996a0M13811j9) : abstractC5996a0Mo13744x106;
                            AbstractC5996a0 abstractC5996a0Mo13725G10 = abstractC5996a0Mo13744x104.mo13730a(abstractC5996a0Mo13724F11).mo13725G(abstractC5996a0Mo13744x40, abstractC5996a75.mo13730a(abstractC5996a73));
                            if (!zMo13739s20) {
                                abstractC5996a0Mo13744x40 = abstractC5996a0Mo13744x40.mo13744x(abstractC5996a73);
                            }
                            abstractC5996a17 = abstractC5996a0Mo13725G10;
                            abstractC5996a18 = abstractC5996a0Mo13744x105;
                        }
                        return new C6011n(abstractC6005h10, abstractC5996a18, abstractC5996a17, new AbstractC5996a0[]{abstractC5996a0Mo13744x40}, 9);
                    }
                    if (abstractC5996a0Mo13730a42.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a72.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h10.mo13762m();
            case 10:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a77 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x107 = this.f26912b;
                boolean zMo13740t10 = abstractC5996a0Mo13744x107.mo13740t();
                AbstractC6005h abstractC6005h11 = this.f26911a;
                if (!zMo13740t10) {
                    AbstractC5996a0 abstractC5996a78 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a79 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j10 = abstractC6013p.m13811j();
                    boolean zMo13739s22 = abstractC5996a78.mo13739s();
                    if (zMo13739s22) {
                        abstractC5996a0Mo13744x41 = abstractC5996a77;
                        abstractC5996a0Mo13744x42 = abstractC5996a79;
                    } else {
                        abstractC5996a0Mo13744x41 = abstractC5996a77.mo13744x(abstractC5996a78);
                        abstractC5996a0Mo13744x42 = abstractC5996a79.mo13744x(abstractC5996a78);
                    }
                    boolean zMo13739s23 = abstractC5996a0M13811j10.mo13739s();
                    AbstractC5996a0 abstractC5996a80 = this.f26913c;
                    if (zMo13739s23) {
                        abstractC5996a0Mo13744x43 = abstractC5996a80;
                    } else {
                        abstractC5996a0Mo13744x107 = abstractC5996a0Mo13744x107.mo13744x(abstractC5996a0M13811j10);
                        abstractC5996a0Mo13744x43 = abstractC5996a80.mo13744x(abstractC5996a0M13811j10);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a46 = abstractC5996a0Mo13744x43.mo13730a(abstractC5996a0Mo13744x42);
                    AbstractC5996a0 abstractC5996a0Mo13730a47 = abstractC5996a0Mo13744x107.mo13730a(abstractC5996a0Mo13744x41);
                    if (!abstractC5996a0Mo13730a47.mo13740t()) {
                        if (abstractC5996a77.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p11 = m13816p();
                            AbstractC5996a0 abstractC5996a81 = abstractC6013pM13816p11.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i11 = abstractC6013pM13816p11.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f12 = abstractC5996a0Mo13786i11.mo13730a(abstractC5996a79).mo13733f(abstractC5996a81);
                            AbstractC5996a0 abstractC5996a0M8489f = AbstractC2834b.m8489f(abstractC5996a0Mo13733f12, abstractC5996a0Mo13733f12, abstractC5996a81);
                            if (abstractC5996a0M8489f.mo13740t()) {
                                return new C6011n(abstractC6005h11, abstractC5996a0M8489f, abstractC6005h11.f26892c, 10);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a48 = abstractC5996a0Mo13733f12.mo13744x(abstractC5996a81.mo13730a(abstractC5996a0M8489f)).mo13730a(abstractC5996a0M8489f).mo13730a(abstractC5996a0Mo13786i11).mo13733f(abstractC5996a0M8489f).mo13730a(abstractC5996a0M8489f);
                            abstractC5996a0Mo13744x44 = abstractC6005h11.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a19 = abstractC5996a0Mo13730a48;
                            abstractC5996a20 = abstractC5996a0M8489f;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F12 = abstractC5996a0Mo13730a47.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x108 = abstractC5996a0Mo13730a46.mo13744x(abstractC5996a0Mo13744x107);
                            AbstractC5996a0 abstractC5996a0Mo13744x109 = abstractC5996a0Mo13730a46.mo13744x(abstractC5996a0Mo13744x41);
                            AbstractC5996a0 abstractC5996a0Mo13744x110 = abstractC5996a0Mo13744x108.mo13744x(abstractC5996a0Mo13744x109);
                            if (abstractC5996a0Mo13744x110.mo13740t()) {
                                return new C6011n(abstractC6005h11, abstractC5996a0Mo13744x110, abstractC6005h11.f26892c, 10);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x111 = abstractC5996a0Mo13730a46.mo13744x(abstractC5996a0Mo13724F12);
                            abstractC5996a0Mo13744x44 = !zMo13739s23 ? abstractC5996a0Mo13744x111.mo13744x(abstractC5996a0M13811j10) : abstractC5996a0Mo13744x111;
                            AbstractC5996a0 abstractC5996a0Mo13725G11 = abstractC5996a0Mo13744x109.mo13730a(abstractC5996a0Mo13724F12).mo13725G(abstractC5996a0Mo13744x44, abstractC5996a80.mo13730a(abstractC5996a78));
                            if (!zMo13739s22) {
                                abstractC5996a0Mo13744x44 = abstractC5996a0Mo13744x44.mo13744x(abstractC5996a78);
                            }
                            abstractC5996a19 = abstractC5996a0Mo13725G11;
                            abstractC5996a20 = abstractC5996a0Mo13744x110;
                        }
                        return new C6011n(abstractC6005h11, abstractC5996a20, abstractC5996a19, new AbstractC5996a0[]{abstractC5996a0Mo13744x44}, 10);
                    }
                    if (abstractC5996a0Mo13730a46.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a77.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h11.mo13762m();
            case 11:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a82 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x112 = this.f26912b;
                boolean zMo13740t11 = abstractC5996a0Mo13744x112.mo13740t();
                AbstractC6005h abstractC6005h12 = this.f26911a;
                if (!zMo13740t11) {
                    AbstractC5996a0 abstractC5996a83 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a84 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j11 = abstractC6013p.m13811j();
                    boolean zMo13739s24 = abstractC5996a83.mo13739s();
                    if (zMo13739s24) {
                        abstractC5996a0Mo13744x45 = abstractC5996a82;
                        abstractC5996a0Mo13744x46 = abstractC5996a84;
                    } else {
                        abstractC5996a0Mo13744x45 = abstractC5996a82.mo13744x(abstractC5996a83);
                        abstractC5996a0Mo13744x46 = abstractC5996a84.mo13744x(abstractC5996a83);
                    }
                    boolean zMo13739s25 = abstractC5996a0M13811j11.mo13739s();
                    AbstractC5996a0 abstractC5996a85 = this.f26913c;
                    if (zMo13739s25) {
                        abstractC5996a0Mo13744x47 = abstractC5996a85;
                    } else {
                        abstractC5996a0Mo13744x112 = abstractC5996a0Mo13744x112.mo13744x(abstractC5996a0M13811j11);
                        abstractC5996a0Mo13744x47 = abstractC5996a85.mo13744x(abstractC5996a0M13811j11);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a49 = abstractC5996a0Mo13744x47.mo13730a(abstractC5996a0Mo13744x46);
                    AbstractC5996a0 abstractC5996a0Mo13730a50 = abstractC5996a0Mo13744x112.mo13730a(abstractC5996a0Mo13744x45);
                    if (!abstractC5996a0Mo13730a50.mo13740t()) {
                        if (abstractC5996a82.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p12 = m13816p();
                            AbstractC5996a0 abstractC5996a86 = abstractC6013pM13816p12.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i12 = abstractC6013pM13816p12.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f13 = abstractC5996a0Mo13786i12.mo13730a(abstractC5996a84).mo13733f(abstractC5996a86);
                            AbstractC5996a0 abstractC5996a0Mo13731b3 = abstractC5996a0Mo13733f13.mo13724F().mo13730a(abstractC5996a0Mo13733f13).mo13730a(abstractC5996a86).mo13731b();
                            if (abstractC5996a0Mo13731b3.mo13740t()) {
                                return new C6011n(abstractC6005h12, abstractC5996a0Mo13731b3, abstractC6005h12.f26892c.mo13723E(), 11);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a51 = abstractC5996a0Mo13733f13.mo13744x(abstractC5996a86.mo13730a(abstractC5996a0Mo13731b3)).mo13730a(abstractC5996a0Mo13731b3).mo13730a(abstractC5996a0Mo13786i12).mo13733f(abstractC5996a0Mo13731b3).mo13730a(abstractC5996a0Mo13731b3);
                            abstractC5996a0Mo13744x48 = abstractC6005h12.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a21 = abstractC5996a0Mo13730a51;
                            abstractC5996a22 = abstractC5996a0Mo13731b3;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F13 = abstractC5996a0Mo13730a50.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x113 = abstractC5996a0Mo13730a49.mo13744x(abstractC5996a0Mo13744x112);
                            AbstractC5996a0 abstractC5996a0Mo13744x114 = abstractC5996a0Mo13730a49.mo13744x(abstractC5996a0Mo13744x45);
                            AbstractC5996a0 abstractC5996a0Mo13744x115 = abstractC5996a0Mo13744x113.mo13744x(abstractC5996a0Mo13744x114);
                            if (abstractC5996a0Mo13744x115.mo13740t()) {
                                return new C6011n(abstractC6005h12, abstractC5996a0Mo13744x115, abstractC6005h12.f26892c.mo13723E(), 11);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x116 = abstractC5996a0Mo13730a49.mo13744x(abstractC5996a0Mo13724F13);
                            abstractC5996a0Mo13744x48 = !zMo13739s25 ? abstractC5996a0Mo13744x116.mo13744x(abstractC5996a0M13811j11) : abstractC5996a0Mo13744x116;
                            AbstractC5996a0 abstractC5996a0Mo13725G12 = abstractC5996a0Mo13744x114.mo13730a(abstractC5996a0Mo13724F13).mo13725G(abstractC5996a0Mo13744x48, abstractC5996a85.mo13730a(abstractC5996a83));
                            if (!zMo13739s24) {
                                abstractC5996a0Mo13744x48 = abstractC5996a0Mo13744x48.mo13744x(abstractC5996a83);
                            }
                            abstractC5996a21 = abstractC5996a0Mo13725G12;
                            abstractC5996a22 = abstractC5996a0Mo13744x115;
                        }
                        return new C6011n(abstractC6005h12, abstractC5996a22, abstractC5996a21, new AbstractC5996a0[]{abstractC5996a0Mo13744x48}, 11);
                    }
                    if (abstractC5996a0Mo13730a49.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a82.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h12.mo13762m();
            case 12:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a87 = abstractC6013p.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13744x117 = this.f26912b;
                boolean zMo13740t12 = abstractC5996a0Mo13744x117.mo13740t();
                AbstractC6005h abstractC6005h13 = this.f26911a;
                if (!zMo13740t12) {
                    AbstractC5996a0 abstractC5996a88 = this.f26914d[0];
                    AbstractC5996a0 abstractC5996a89 = abstractC6013p.f26913c;
                    AbstractC5996a0 abstractC5996a0M13811j12 = abstractC6013p.m13811j();
                    boolean zMo13739s26 = abstractC5996a88.mo13739s();
                    if (zMo13739s26) {
                        abstractC5996a0Mo13744x49 = abstractC5996a87;
                        abstractC5996a0Mo13744x50 = abstractC5996a89;
                    } else {
                        abstractC5996a0Mo13744x49 = abstractC5996a87.mo13744x(abstractC5996a88);
                        abstractC5996a0Mo13744x50 = abstractC5996a89.mo13744x(abstractC5996a88);
                    }
                    boolean zMo13739s27 = abstractC5996a0M13811j12.mo13739s();
                    AbstractC5996a0 abstractC5996a90 = this.f26913c;
                    if (zMo13739s27) {
                        abstractC5996a0Mo13744x51 = abstractC5996a90;
                    } else {
                        abstractC5996a0Mo13744x117 = abstractC5996a0Mo13744x117.mo13744x(abstractC5996a0M13811j12);
                        abstractC5996a0Mo13744x51 = abstractC5996a90.mo13744x(abstractC5996a0M13811j12);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a52 = abstractC5996a0Mo13744x51.mo13730a(abstractC5996a0Mo13744x50);
                    AbstractC5996a0 abstractC5996a0Mo13730a53 = abstractC5996a0Mo13744x117.mo13730a(abstractC5996a0Mo13744x49);
                    if (!abstractC5996a0Mo13730a53.mo13740t()) {
                        if (abstractC5996a87.mo13740t()) {
                            AbstractC6013p abstractC6013pM13816p13 = m13816p();
                            AbstractC5996a0 abstractC5996a91 = abstractC6013pM13816p13.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i13 = abstractC6013pM13816p13.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f14 = abstractC5996a0Mo13786i13.mo13730a(abstractC5996a89).mo13733f(abstractC5996a91);
                            AbstractC5996a0 abstractC5996a0M8489f2 = AbstractC2834b.m8489f(abstractC5996a0Mo13733f14, abstractC5996a0Mo13733f14, abstractC5996a91);
                            if (abstractC5996a0M8489f2.mo13740t()) {
                                return new C6011n(abstractC6005h13, abstractC5996a0M8489f2, abstractC6005h13.f26892c, 12);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13730a54 = abstractC5996a0Mo13733f14.mo13744x(abstractC5996a91.mo13730a(abstractC5996a0M8489f2)).mo13730a(abstractC5996a0M8489f2).mo13730a(abstractC5996a0Mo13786i13).mo13733f(abstractC5996a0M8489f2).mo13730a(abstractC5996a0M8489f2);
                            abstractC5996a0Mo13744x52 = abstractC6005h13.mo13760j(InterfaceC5995a.f26860y0);
                            abstractC5996a23 = abstractC5996a0Mo13730a54;
                            abstractC5996a24 = abstractC5996a0M8489f2;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F14 = abstractC5996a0Mo13730a53.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13744x118 = abstractC5996a0Mo13730a52.mo13744x(abstractC5996a0Mo13744x117);
                            AbstractC5996a0 abstractC5996a0Mo13744x119 = abstractC5996a0Mo13730a52.mo13744x(abstractC5996a0Mo13744x49);
                            AbstractC5996a0 abstractC5996a0Mo13744x120 = abstractC5996a0Mo13744x118.mo13744x(abstractC5996a0Mo13744x119);
                            if (abstractC5996a0Mo13744x120.mo13740t()) {
                                return new C6011n(abstractC6005h13, abstractC5996a0Mo13744x120, abstractC6005h13.f26892c, 12);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13744x121 = abstractC5996a0Mo13730a52.mo13744x(abstractC5996a0Mo13724F14);
                            abstractC5996a0Mo13744x52 = !zMo13739s27 ? abstractC5996a0Mo13744x121.mo13744x(abstractC5996a0M13811j12) : abstractC5996a0Mo13744x121;
                            AbstractC5996a0 abstractC5996a0Mo13725G13 = abstractC5996a0Mo13744x119.mo13730a(abstractC5996a0Mo13724F14).mo13725G(abstractC5996a0Mo13744x52, abstractC5996a90.mo13730a(abstractC5996a88));
                            if (!zMo13739s26) {
                                abstractC5996a0Mo13744x52 = abstractC5996a0Mo13744x52.mo13744x(abstractC5996a88);
                            }
                            abstractC5996a23 = abstractC5996a0Mo13725G13;
                            abstractC5996a24 = abstractC5996a0Mo13744x120;
                        }
                        return new C6011n(abstractC6005h13, abstractC5996a24, abstractC5996a23, new AbstractC5996a0[]{abstractC5996a0Mo13744x52}, 12);
                    }
                    if (abstractC5996a0Mo13730a52.mo13740t()) {
                        return mo13793y();
                    }
                } else if (!abstractC5996a87.mo13740t()) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h13.mo13762m();
            case 13:
                return m13777A(abstractC6013p);
            case 14:
                return m13778B(abstractC6013p);
            case 15:
                return m13779C(abstractC6013p);
            case 16:
                return m13780D(abstractC6013p);
            case 17:
                return m13781E(abstractC6013p);
            default:
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return this;
                }
                C7131w0 c7131w3 = (C7131w0) this.f26912b;
                C7131w0 c7131w4 = (C7131w0) abstractC6013p.f26912b;
                long[] jArr3 = c7131w3.f30381f;
                boolean zM21324b = AbstractC11937x7.m21324b(jArr3);
                AbstractC6005h abstractC6005h14 = this.f26911a;
                if (!zM21324b) {
                    C7131w0 c7131w5 = (C7131w0) this.f26913c;
                    C7131w0 c7131w6 = (C7131w0) this.f26914d[0];
                    C7131w0 c7131w7 = (C7131w0) abstractC6013p.f26913c;
                    C7131w0 c7131w8 = (C7131w0) abstractC6013p.m13811j();
                    long[] jArr4 = new long[9];
                    long[] jArr5 = new long[9];
                    long[] jArr6 = new long[9];
                    long[] jArr7 = new long[9];
                    boolean zMo13739s28 = c7131w6.mo13739s();
                    long[] jArr8 = c7131w6.f30381f;
                    long[] jArrM15456w0 = zMo13739s28 ? null : AbstractC7088b.m15456w0(jArr8);
                    long[] jArr9 = c7131w4.f30381f;
                    if (jArrM15456w0 == null) {
                        jArr = c7131w7.f30381f;
                    } else {
                        AbstractC7088b.m15450u0(jArr9, jArrM15456w0, jArr5);
                        AbstractC7088b.m15450u0(c7131w7.f30381f, jArrM15456w0, jArr7);
                        jArr = jArr7;
                        jArr9 = jArr5;
                    }
                    long[] jArrM15456w1 = c7131w8.mo13739s() ? null : AbstractC7088b.m15456w0(c7131w8.f30381f);
                    if (jArrM15456w1 == null) {
                        jArr2 = c7131w5.f30381f;
                    } else {
                        AbstractC7088b.m15450u0(jArr3, jArrM15456w1, jArr4);
                        AbstractC7088b.m15450u0(c7131w5.f30381f, jArrM15456w1, jArr6);
                        jArr3 = jArr4;
                        jArr2 = jArr6;
                    }
                    AbstractC7088b.m15392b(jArr2, jArr, jArr6);
                    AbstractC7088b.m15392b(jArr3, jArr9, jArr7);
                    if (!AbstractC11937x7.m21324b(jArr7)) {
                        if (AbstractC11937x7.m21324b(c7131w4.f30381f)) {
                            AbstractC6013p abstractC6013pM13816p14 = m13816p();
                            C7131w0 c7131w9 = (C7131w0) abstractC6013pM13816p14.f26912b;
                            AbstractC5996a0 abstractC5996a0Mo13786i14 = abstractC6013pM13816p14.mo13786i();
                            AbstractC5996a0 abstractC5996a0Mo13733f15 = abstractC5996a0Mo13786i14.mo13730a(c7131w7).mo13733f(c7131w9);
                            c7131w0 = (C7131w0) abstractC5996a0Mo13733f15.mo13724F().mo13730a(abstractC5996a0Mo13733f15).mo13730a(c7131w9).mo13731b();
                            if (AbstractC11937x7.m21324b(c7131w0.f30381f)) {
                                return new C6011n(abstractC6005h14, c7131w0, C7137z0.f30395m, 18);
                            }
                            c7131w2 = (C7131w0) abstractC5996a0Mo13733f15.mo13744x(c7131w9.mo13730a(c7131w0)).mo13730a(c7131w0).mo13730a(abstractC5996a0Mo13786i14).mo13733f(c7131w0).mo13730a(c7131w0);
                            c7131w1 = (C7131w0) abstractC6005h14.mo13760j(InterfaceC5995a.f26860y0);
                        } else {
                            AbstractC7088b.m15406f1(jArr7, jArr7);
                            long[] jArrM15456w2 = AbstractC7088b.m15456w0(jArr6);
                            AbstractC7088b.m15450u0(jArr3, jArrM15456w2, jArr4);
                            AbstractC7088b.m15450u0(jArr9, jArrM15456w2, jArr5);
                            c7131w0 = new C7131w0(jArr4);
                            AbstractC7088b.m15417j0(jArr4, jArr5, jArr4);
                            if (AbstractC11937x7.m21324b(jArr4)) {
                                return new C6011n(abstractC6005h14, c7131w0, C7137z0.f30395m, 18);
                            }
                            c7131w1 = new C7131w0(jArr6);
                            AbstractC7088b.m15450u0(jArr7, jArrM15456w2, jArr6);
                            if (jArrM15456w1 != null) {
                                AbstractC7088b.m15450u0(jArr6, jArrM15456w1, jArr6);
                            }
                            long[] jArr10 = new long[18];
                            AbstractC7088b.m15392b(jArr5, jArr7, jArr7);
                            long[] jArr11 = new long[18];
                            AbstractC7088b.m15379V(jArr7, jArr11);
                            AbstractC7088b.m15416j(jArr10, jArr11, jArr10);
                            AbstractC7088b.m15392b(c7131w5.f30381f, jArr8, jArr7);
                            AbstractC7088b.m15447t0(jArr7, jArr6, jArr10);
                            c7131w2 = new C7131w0(jArr7);
                            AbstractC7088b.m15335F0(jArr10, jArr7);
                            if (jArrM15456w0 != null) {
                                AbstractC7088b.m15450u0(jArr6, jArrM15456w0, jArr6);
                            }
                        }
                        return new C6011n(abstractC6005h14, c7131w0, c7131w2, new AbstractC5996a0[]{c7131w1}, 18);
                    }
                    if (AbstractC11937x7.m21324b(jArr6)) {
                        return mo13793y();
                    }
                } else if (!AbstractC11937x7.m21324b(c7131w4.f30381f)) {
                    return abstractC6013p.mo13783a(this);
                }
                return abstractC6005h14.mo13762m();
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: c */
    public final AbstractC6013p mo13784c() {
        switch (this.f26908g) {
            case 0:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 0);
            case 1:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 1);
            case 2:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 2);
            case 3:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 3);
            case 4:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 4);
            case 5:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 5);
            case 6:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 6);
            case 7:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 7);
            case 8:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 8);
            case 9:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 9);
            case 10:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 10);
            case 11:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 11);
            case 12:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 12);
            case 13:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 13);
            case 14:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 14);
            case 15:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 15);
            case 16:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 16);
            case 17:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 17);
            default:
                m13806b();
                return new C6011n(null, this.f26912b, m13808e(), 18);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: f */
    public final boolean mo13785f() {
        switch (this.f26908g) {
            case 0:
                AbstractC5996a0 abstractC5996a0 = this.f26912b;
                if (!abstractC5996a0.mo13740t()) {
                    int iM13809g = m13809g();
                    AbstractC5996a0 abstractC5996a1 = this.f26913c;
                    if (iM13809g != 5 && iM13809g != 6) {
                        return abstractC5996a1.mo13733f(abstractC5996a0).mo13728K();
                    }
                    if (abstractC5996a1.mo13728K() != abstractC5996a0.mo13728K()) {
                        return true;
                    }
                }
                return false;
            case 1:
                AbstractC5996a0 abstractC5996a2 = this.f26912b;
                return (abstractC5996a2.mo13740t() || this.f26913c.mo13728K() == abstractC5996a2.mo13728K()) ? false : true;
            case 2:
                AbstractC5996a0 abstractC5996a3 = this.f26912b;
                return (abstractC5996a3.mo13740t() || this.f26913c.mo13728K() == abstractC5996a3.mo13728K()) ? false : true;
            case 3:
                AbstractC5996a0 abstractC5996a4 = this.f26912b;
                return (abstractC5996a4.mo13740t() || this.f26913c.mo13728K() == abstractC5996a4.mo13728K()) ? false : true;
            case 4:
                AbstractC5996a0 abstractC5996a5 = this.f26912b;
                return (abstractC5996a5.mo13740t() || this.f26913c.mo13728K() == abstractC5996a5.mo13728K()) ? false : true;
            case 5:
                AbstractC5996a0 abstractC5996a6 = this.f26912b;
                return (abstractC5996a6.mo13740t() || this.f26913c.mo13728K() == abstractC5996a6.mo13728K()) ? false : true;
            case 6:
                AbstractC5996a0 abstractC5996a7 = this.f26912b;
                return (abstractC5996a7.mo13740t() || this.f26913c.mo13728K() == abstractC5996a7.mo13728K()) ? false : true;
            case 7:
                AbstractC5996a0 abstractC5996a8 = this.f26912b;
                return (abstractC5996a8.mo13740t() || this.f26913c.mo13728K() == abstractC5996a8.mo13728K()) ? false : true;
            case 8:
                AbstractC5996a0 abstractC5996a9 = this.f26912b;
                return (abstractC5996a9.mo13740t() || this.f26913c.mo13728K() == abstractC5996a9.mo13728K()) ? false : true;
            case 9:
                AbstractC5996a0 abstractC5996a10 = this.f26912b;
                return (abstractC5996a10.mo13740t() || this.f26913c.mo13728K() == abstractC5996a10.mo13728K()) ? false : true;
            case 10:
                AbstractC5996a0 abstractC5996a11 = this.f26912b;
                return (abstractC5996a11.mo13740t() || this.f26913c.mo13728K() == abstractC5996a11.mo13728K()) ? false : true;
            case 11:
                AbstractC5996a0 abstractC5996a12 = this.f26912b;
                return (abstractC5996a12.mo13740t() || this.f26913c.mo13728K() == abstractC5996a12.mo13728K()) ? false : true;
            case 12:
                AbstractC5996a0 abstractC5996a13 = this.f26912b;
                return (abstractC5996a13.mo13740t() || this.f26913c.mo13728K() == abstractC5996a13.mo13728K()) ? false : true;
            case 13:
                AbstractC5996a0 abstractC5996a14 = this.f26912b;
                return (abstractC5996a14.mo13740t() || this.f26913c.mo13728K() == abstractC5996a14.mo13728K()) ? false : true;
            case 14:
                AbstractC5996a0 abstractC5996a15 = this.f26912b;
                return (abstractC5996a15.mo13740t() || this.f26913c.mo13728K() == abstractC5996a15.mo13728K()) ? false : true;
            case 15:
                AbstractC5996a0 abstractC5996a16 = this.f26912b;
                return (abstractC5996a16.mo13740t() || this.f26913c.mo13728K() == abstractC5996a16.mo13728K()) ? false : true;
            case 16:
                AbstractC5996a0 abstractC5996a17 = this.f26912b;
                return (abstractC5996a17.mo13740t() || this.f26913c.mo13728K() == abstractC5996a17.mo13728K()) ? false : true;
            case 17:
                AbstractC5996a0 abstractC5996a18 = this.f26912b;
                return (abstractC5996a18.mo13740t() || this.f26913c.mo13728K() == abstractC5996a18.mo13728K()) ? false : true;
            default:
                AbstractC5996a0 abstractC5996a19 = this.f26912b;
                return (abstractC5996a19.mo13740t() || this.f26913c.mo13728K() == abstractC5996a19.mo13728K()) ? false : true;
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: i */
    public final AbstractC5996a0 mo13786i() {
        switch (this.f26908g) {
            case 0:
                int iM13809g = m13809g();
                AbstractC5996a0 abstractC5996a0 = this.f26913c;
                if ((iM13809g != 5 && iM13809g != 6) || m13813l()) {
                    return abstractC5996a0;
                }
                AbstractC5996a0 abstractC5996a1 = this.f26912b;
                if (abstractC5996a1.mo13740t()) {
                    return abstractC5996a0;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a0.mo13730a(abstractC5996a1).mo13744x(abstractC5996a1);
                if (6 != iM13809g) {
                    return abstractC5996a0Mo13744x;
                }
                AbstractC5996a0 abstractC5996a2 = this.f26914d[0];
                return !abstractC5996a2.mo13739s() ? abstractC5996a0Mo13744x.mo13733f(abstractC5996a2) : abstractC5996a0Mo13744x;
            case 1:
                boolean zM13813l = m13813l();
                AbstractC5996a0 abstractC5996a3 = this.f26913c;
                if (zM13813l) {
                    return abstractC5996a3;
                }
                AbstractC5996a0 abstractC5996a4 = this.f26912b;
                if (abstractC5996a4.mo13740t()) {
                    return abstractC5996a3;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC5996a3.mo13730a(abstractC5996a4).mo13744x(abstractC5996a4);
                AbstractC5996a0 abstractC5996a5 = this.f26914d[0];
                return !abstractC5996a5.mo13739s() ? abstractC5996a0Mo13744x2.mo13733f(abstractC5996a5) : abstractC5996a0Mo13744x2;
            case 2:
                boolean zM13813l2 = m13813l();
                AbstractC5996a0 abstractC5996a6 = this.f26913c;
                if (zM13813l2) {
                    return abstractC5996a6;
                }
                AbstractC5996a0 abstractC5996a7 = this.f26912b;
                if (abstractC5996a7.mo13740t()) {
                    return abstractC5996a6;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a6.mo13730a(abstractC5996a7).mo13744x(abstractC5996a7);
                AbstractC5996a0 abstractC5996a8 = this.f26914d[0];
                return !abstractC5996a8.mo13739s() ? abstractC5996a0Mo13744x3.mo13733f(abstractC5996a8) : abstractC5996a0Mo13744x3;
            case 3:
                boolean zM13813l3 = m13813l();
                AbstractC5996a0 abstractC5996a9 = this.f26913c;
                if (zM13813l3) {
                    return abstractC5996a9;
                }
                AbstractC5996a0 abstractC5996a10 = this.f26912b;
                if (abstractC5996a10.mo13740t()) {
                    return abstractC5996a9;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a9.mo13730a(abstractC5996a10).mo13744x(abstractC5996a10);
                AbstractC5996a0 abstractC5996a11 = this.f26914d[0];
                return !abstractC5996a11.mo13739s() ? abstractC5996a0Mo13744x4.mo13733f(abstractC5996a11) : abstractC5996a0Mo13744x4;
            case 4:
                boolean zM13813l4 = m13813l();
                AbstractC5996a0 abstractC5996a12 = this.f26913c;
                if (zM13813l4) {
                    return abstractC5996a12;
                }
                AbstractC5996a0 abstractC5996a13 = this.f26912b;
                if (abstractC5996a13.mo13740t()) {
                    return abstractC5996a12;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x5 = abstractC5996a12.mo13730a(abstractC5996a13).mo13744x(abstractC5996a13);
                AbstractC5996a0 abstractC5996a14 = this.f26914d[0];
                return !abstractC5996a14.mo13739s() ? abstractC5996a0Mo13744x5.mo13733f(abstractC5996a14) : abstractC5996a0Mo13744x5;
            case 5:
                boolean zM13813l5 = m13813l();
                AbstractC5996a0 abstractC5996a15 = this.f26913c;
                if (zM13813l5) {
                    return abstractC5996a15;
                }
                AbstractC5996a0 abstractC5996a16 = this.f26912b;
                if (abstractC5996a16.mo13740t()) {
                    return abstractC5996a15;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a15.mo13730a(abstractC5996a16).mo13744x(abstractC5996a16);
                AbstractC5996a0 abstractC5996a17 = this.f26914d[0];
                return !abstractC5996a17.mo13739s() ? abstractC5996a0Mo13744x6.mo13733f(abstractC5996a17) : abstractC5996a0Mo13744x6;
            case 6:
                boolean zM13813l6 = m13813l();
                AbstractC5996a0 abstractC5996a18 = this.f26913c;
                if (zM13813l6) {
                    return abstractC5996a18;
                }
                AbstractC5996a0 abstractC5996a19 = this.f26912b;
                if (abstractC5996a19.mo13740t()) {
                    return abstractC5996a18;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a18.mo13730a(abstractC5996a19).mo13744x(abstractC5996a19);
                AbstractC5996a0 abstractC5996a20 = this.f26914d[0];
                return !abstractC5996a20.mo13739s() ? abstractC5996a0Mo13744x7.mo13733f(abstractC5996a20) : abstractC5996a0Mo13744x7;
            case 7:
                boolean zM13813l7 = m13813l();
                AbstractC5996a0 abstractC5996a21 = this.f26913c;
                if (zM13813l7) {
                    return abstractC5996a21;
                }
                AbstractC5996a0 abstractC5996a22 = this.f26912b;
                if (abstractC5996a22.mo13740t()) {
                    return abstractC5996a21;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a21.mo13730a(abstractC5996a22).mo13744x(abstractC5996a22);
                AbstractC5996a0 abstractC5996a23 = this.f26914d[0];
                return !abstractC5996a23.mo13739s() ? abstractC5996a0Mo13744x8.mo13733f(abstractC5996a23) : abstractC5996a0Mo13744x8;
            case 8:
                boolean zM13813l8 = m13813l();
                AbstractC5996a0 abstractC5996a24 = this.f26913c;
                if (zM13813l8) {
                    return abstractC5996a24;
                }
                AbstractC5996a0 abstractC5996a25 = this.f26912b;
                if (abstractC5996a25.mo13740t()) {
                    return abstractC5996a24;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a24.mo13730a(abstractC5996a25).mo13744x(abstractC5996a25);
                AbstractC5996a0 abstractC5996a26 = this.f26914d[0];
                return !abstractC5996a26.mo13739s() ? abstractC5996a0Mo13744x9.mo13733f(abstractC5996a26) : abstractC5996a0Mo13744x9;
            case 9:
                boolean zM13813l9 = m13813l();
                AbstractC5996a0 abstractC5996a27 = this.f26913c;
                if (zM13813l9) {
                    return abstractC5996a27;
                }
                AbstractC5996a0 abstractC5996a28 = this.f26912b;
                if (abstractC5996a28.mo13740t()) {
                    return abstractC5996a27;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x10 = abstractC5996a27.mo13730a(abstractC5996a28).mo13744x(abstractC5996a28);
                AbstractC5996a0 abstractC5996a29 = this.f26914d[0];
                return !abstractC5996a29.mo13739s() ? abstractC5996a0Mo13744x10.mo13733f(abstractC5996a29) : abstractC5996a0Mo13744x10;
            case 10:
                boolean zM13813l10 = m13813l();
                AbstractC5996a0 abstractC5996a30 = this.f26913c;
                if (zM13813l10) {
                    return abstractC5996a30;
                }
                AbstractC5996a0 abstractC5996a31 = this.f26912b;
                if (abstractC5996a31.mo13740t()) {
                    return abstractC5996a30;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x11 = abstractC5996a30.mo13730a(abstractC5996a31).mo13744x(abstractC5996a31);
                AbstractC5996a0 abstractC5996a32 = this.f26914d[0];
                return !abstractC5996a32.mo13739s() ? abstractC5996a0Mo13744x11.mo13733f(abstractC5996a32) : abstractC5996a0Mo13744x11;
            case 11:
                boolean zM13813l11 = m13813l();
                AbstractC5996a0 abstractC5996a33 = this.f26913c;
                if (zM13813l11) {
                    return abstractC5996a33;
                }
                AbstractC5996a0 abstractC5996a34 = this.f26912b;
                if (abstractC5996a34.mo13740t()) {
                    return abstractC5996a33;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x12 = abstractC5996a33.mo13730a(abstractC5996a34).mo13744x(abstractC5996a34);
                AbstractC5996a0 abstractC5996a35 = this.f26914d[0];
                return !abstractC5996a35.mo13739s() ? abstractC5996a0Mo13744x12.mo13733f(abstractC5996a35) : abstractC5996a0Mo13744x12;
            case 12:
                boolean zM13813l12 = m13813l();
                AbstractC5996a0 abstractC5996a36 = this.f26913c;
                if (zM13813l12) {
                    return abstractC5996a36;
                }
                AbstractC5996a0 abstractC5996a37 = this.f26912b;
                if (abstractC5996a37.mo13740t()) {
                    return abstractC5996a36;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x13 = abstractC5996a36.mo13730a(abstractC5996a37).mo13744x(abstractC5996a37);
                AbstractC5996a0 abstractC5996a38 = this.f26914d[0];
                return !abstractC5996a38.mo13739s() ? abstractC5996a0Mo13744x13.mo13733f(abstractC5996a38) : abstractC5996a0Mo13744x13;
            case 13:
                boolean zM13813l13 = m13813l();
                AbstractC5996a0 abstractC5996a39 = this.f26913c;
                if (zM13813l13) {
                    return abstractC5996a39;
                }
                AbstractC5996a0 abstractC5996a40 = this.f26912b;
                if (abstractC5996a40.mo13740t()) {
                    return abstractC5996a39;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x14 = abstractC5996a39.mo13730a(abstractC5996a40).mo13744x(abstractC5996a40);
                AbstractC5996a0 abstractC5996a41 = this.f26914d[0];
                return !abstractC5996a41.mo13739s() ? abstractC5996a0Mo13744x14.mo13733f(abstractC5996a41) : abstractC5996a0Mo13744x14;
            case 14:
                boolean zM13813l14 = m13813l();
                AbstractC5996a0 abstractC5996a42 = this.f26913c;
                if (zM13813l14) {
                    return abstractC5996a42;
                }
                AbstractC5996a0 abstractC5996a43 = this.f26912b;
                if (abstractC5996a43.mo13740t()) {
                    return abstractC5996a42;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x15 = abstractC5996a42.mo13730a(abstractC5996a43).mo13744x(abstractC5996a43);
                AbstractC5996a0 abstractC5996a44 = this.f26914d[0];
                return !abstractC5996a44.mo13739s() ? abstractC5996a0Mo13744x15.mo13733f(abstractC5996a44) : abstractC5996a0Mo13744x15;
            case 15:
                boolean zM13813l15 = m13813l();
                AbstractC5996a0 abstractC5996a45 = this.f26913c;
                if (zM13813l15) {
                    return abstractC5996a45;
                }
                AbstractC5996a0 abstractC5996a46 = this.f26912b;
                if (abstractC5996a46.mo13740t()) {
                    return abstractC5996a45;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x16 = abstractC5996a45.mo13730a(abstractC5996a46).mo13744x(abstractC5996a46);
                AbstractC5996a0 abstractC5996a47 = this.f26914d[0];
                return !abstractC5996a47.mo13739s() ? abstractC5996a0Mo13744x16.mo13733f(abstractC5996a47) : abstractC5996a0Mo13744x16;
            case 16:
                boolean zM13813l16 = m13813l();
                AbstractC5996a0 abstractC5996a48 = this.f26913c;
                if (zM13813l16) {
                    return abstractC5996a48;
                }
                AbstractC5996a0 abstractC5996a49 = this.f26912b;
                if (abstractC5996a49.mo13740t()) {
                    return abstractC5996a48;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x17 = abstractC5996a48.mo13730a(abstractC5996a49).mo13744x(abstractC5996a49);
                AbstractC5996a0 abstractC5996a50 = this.f26914d[0];
                return !abstractC5996a50.mo13739s() ? abstractC5996a0Mo13744x17.mo13733f(abstractC5996a50) : abstractC5996a0Mo13744x17;
            case 17:
                boolean zM13813l17 = m13813l();
                AbstractC5996a0 abstractC5996a51 = this.f26913c;
                if (zM13813l17) {
                    return abstractC5996a51;
                }
                AbstractC5996a0 abstractC5996a52 = this.f26912b;
                if (abstractC5996a52.mo13740t()) {
                    return abstractC5996a51;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x18 = abstractC5996a51.mo13730a(abstractC5996a52).mo13744x(abstractC5996a52);
                AbstractC5996a0 abstractC5996a53 = this.f26914d[0];
                return !abstractC5996a53.mo13739s() ? abstractC5996a0Mo13744x18.mo13733f(abstractC5996a53) : abstractC5996a0Mo13744x18;
            default:
                boolean zM13813l18 = m13813l();
                AbstractC5996a0 abstractC5996a54 = this.f26913c;
                if (zM13813l18) {
                    return abstractC5996a54;
                }
                AbstractC5996a0 abstractC5996a55 = this.f26912b;
                if (abstractC5996a55.mo13740t()) {
                    return abstractC5996a54;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x19 = abstractC5996a54.mo13730a(abstractC5996a55).mo13744x(abstractC5996a55);
                AbstractC5996a0 abstractC5996a56 = this.f26914d[0];
                return !abstractC5996a56.mo13739s() ? abstractC5996a0Mo13744x19.mo13733f(abstractC5996a56) : abstractC5996a0Mo13744x19;
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: o */
    public final AbstractC6013p mo13787o() {
        C6011n c6011n;
        switch (this.f26908g) {
            case 0:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0 = this.f26912b;
                if (abstractC5996a0.mo13740t()) {
                    return this;
                }
                int iM13809g = m13809g();
                AbstractC6005h abstractC6005h = this.f26911a;
                AbstractC5996a0 abstractC5996a1 = this.f26913c;
                if (iM13809g == 0) {
                    return new C6011n(abstractC6005h, abstractC5996a0, abstractC5996a1.mo13730a(abstractC5996a0), 0);
                }
                AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
                if (iM13809g == 1) {
                    c6011n = new C6011n(abstractC6005h, abstractC5996a0, abstractC5996a1.mo13730a(abstractC5996a0), new AbstractC5996a0[]{abstractC5996a0Arr[0]}, 0);
                } else {
                    if (iM13809g == 5) {
                        return new C6011n(abstractC6005h, abstractC5996a0, abstractC5996a1.mo13731b(), 0);
                    }
                    if (iM13809g != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    AbstractC5996a0 abstractC5996a2 = abstractC5996a0Arr[0];
                    c6011n = new C6011n(abstractC6005h, abstractC5996a0, abstractC5996a1.mo13730a(abstractC5996a2), new AbstractC5996a0[]{abstractC5996a2}, 0);
                }
                return c6011n;
            case 1:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a3 = this.f26912b;
                if (abstractC5996a3.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a4 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a3, this.f26913c.mo13730a(abstractC5996a4), new AbstractC5996a0[]{abstractC5996a4}, 1);
            case 2:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a5 = this.f26912b;
                if (abstractC5996a5.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a6 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a5, this.f26913c.mo13730a(abstractC5996a6), new AbstractC5996a0[]{abstractC5996a6}, 2);
            case 3:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a7 = this.f26912b;
                if (abstractC5996a7.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a8 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a7, this.f26913c.mo13730a(abstractC5996a8), new AbstractC5996a0[]{abstractC5996a8}, 3);
            case 4:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a9 = this.f26912b;
                if (abstractC5996a9.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a10 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a9, this.f26913c.mo13730a(abstractC5996a10), new AbstractC5996a0[]{abstractC5996a10}, 4);
            case 5:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a11 = this.f26912b;
                if (abstractC5996a11.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a12 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a11, this.f26913c.mo13730a(abstractC5996a12), new AbstractC5996a0[]{abstractC5996a12}, 5);
            case 6:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a13 = this.f26912b;
                if (abstractC5996a13.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a14 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a13, this.f26913c.mo13730a(abstractC5996a14), new AbstractC5996a0[]{abstractC5996a14}, 6);
            case 7:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a15 = this.f26912b;
                if (abstractC5996a15.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a16 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a15, this.f26913c.mo13730a(abstractC5996a16), new AbstractC5996a0[]{abstractC5996a16}, 7);
            case 8:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a17 = this.f26912b;
                if (abstractC5996a17.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a18 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a17, this.f26913c.mo13730a(abstractC5996a18), new AbstractC5996a0[]{abstractC5996a18}, 8);
            case 9:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a19 = this.f26912b;
                if (abstractC5996a19.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a20 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a19, this.f26913c.mo13730a(abstractC5996a20), new AbstractC5996a0[]{abstractC5996a20}, 9);
            case 10:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a21 = this.f26912b;
                if (abstractC5996a21.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a22 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a21, this.f26913c.mo13730a(abstractC5996a22), new AbstractC5996a0[]{abstractC5996a22}, 10);
            case 11:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a23 = this.f26912b;
                if (abstractC5996a23.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a24 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a23, this.f26913c.mo13730a(abstractC5996a24), new AbstractC5996a0[]{abstractC5996a24}, 11);
            case 12:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a25 = this.f26912b;
                if (abstractC5996a25.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a26 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a25, this.f26913c.mo13730a(abstractC5996a26), new AbstractC5996a0[]{abstractC5996a26}, 12);
            case 13:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a27 = this.f26912b;
                if (abstractC5996a27.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a28 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a27, this.f26913c.mo13730a(abstractC5996a28), new AbstractC5996a0[]{abstractC5996a28}, 13);
            case 14:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a29 = this.f26912b;
                if (abstractC5996a29.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a30 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a29, this.f26913c.mo13730a(abstractC5996a30), new AbstractC5996a0[]{abstractC5996a30}, 14);
            case 15:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a31 = this.f26912b;
                if (abstractC5996a31.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a32 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a31, this.f26913c.mo13730a(abstractC5996a32), new AbstractC5996a0[]{abstractC5996a32}, 15);
            case 16:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a33 = this.f26912b;
                if (abstractC5996a33.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a34 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a33, this.f26913c.mo13730a(abstractC5996a34), new AbstractC5996a0[]{abstractC5996a34}, 16);
            case 17:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a35 = this.f26912b;
                if (abstractC5996a35.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a36 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a35, this.f26913c.mo13730a(abstractC5996a36), new AbstractC5996a0[]{abstractC5996a36}, 17);
            default:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a37 = this.f26912b;
                if (abstractC5996a37.mo13740t()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a38 = this.f26914d[0];
                return new C6011n(this.f26911a, abstractC5996a37, this.f26913c.mo13730a(abstractC5996a38), new AbstractC5996a0[]{abstractC5996a38}, 18);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: r */
    public final boolean mo13788r() {
        AbstractC5996a0 abstractC5996a0Mo13746z;
        AbstractC5996a0 abstractC5996a0Mo13725G;
        AbstractC6005h abstractC6005h = this.f26911a;
        AbstractC5996a0 abstractC5996a0Mo13744x = abstractC6005h.f26891b;
        AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC6005h.f26892c;
        int i11 = abstractC6005h.f26895f;
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        AbstractC5996a0 abstractC5996a0 = this.f26913c;
        AbstractC5996a0 abstractC5996a1 = this.f26912b;
        if (i11 != 6) {
            AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a0.mo13730a(abstractC5996a1).mo13744x(abstractC5996a0);
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                AbstractC5996a0 abstractC5996a2 = abstractC5996a0Arr[0];
                if (!abstractC5996a2.mo13739s()) {
                    AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a2.mo13744x(abstractC5996a2.mo13724F());
                    abstractC5996a0Mo13744x3 = abstractC5996a0Mo13744x3.mo13744x(abstractC5996a2);
                    abstractC5996a0Mo13744x = abstractC5996a0Mo13744x.mo13744x(abstractC5996a2);
                    abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13744x4);
                }
            }
            return abstractC5996a0Mo13744x3.equals(abstractC5996a1.mo13730a(abstractC5996a0Mo13744x).mo13744x(abstractC5996a1.mo13724F()).mo13730a(abstractC5996a0Mo13744x2));
        }
        AbstractC5996a0 abstractC5996a3 = abstractC5996a0Arr[0];
        boolean zMo13739s = abstractC5996a3.mo13739s();
        if (abstractC5996a1.mo13740t()) {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0.mo13724F();
            if (!zMo13739s) {
                abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a3.mo13724F());
            }
            return abstractC5996a0Mo13724F.equals(abstractC5996a0Mo13744x2);
        }
        AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a1.mo13724F();
        if (zMo13739s) {
            abstractC5996a0Mo13746z = AbstractC2834b.m8489f(abstractC5996a0, abstractC5996a0, abstractC5996a0Mo13744x);
            abstractC5996a0Mo13725G = abstractC5996a0Mo13724F2.mo13724F().mo13730a(abstractC5996a0Mo13744x2);
        } else {
            AbstractC5996a0 abstractC5996a0Mo13724F3 = abstractC5996a3.mo13724F();
            AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13724F3.mo13724F();
            abstractC5996a0Mo13746z = abstractC5996a0.mo13730a(abstractC5996a3).mo13746z(abstractC5996a0, abstractC5996a0Mo13744x, abstractC5996a0Mo13724F3);
            abstractC5996a0Mo13725G = abstractC5996a0Mo13724F2.mo13725G(abstractC5996a0Mo13744x2, abstractC5996a0Mo13724F4);
        }
        return abstractC5996a0Mo13746z.mo13744x(abstractC5996a0Mo13724F2).equals(abstractC5996a0Mo13725G);
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: s */
    public final boolean mo13789s() {
        AbstractC6005h abstractC6005h = this.f26911a;
        BigInteger bigInteger = abstractC6005h.f26894e;
        if (InterfaceC5995a.f26861z0.equals(bigInteger)) {
            AbstractC6013p abstractC6013pM13816p = m13816p();
            abstractC6013pM13816p.m13806b();
            return ((AbstractC6006i) abstractC6013pM13816p.f26912b).mo13773O() != 0;
        }
        if (!InterfaceC5995a.f26857B0.equals(bigInteger)) {
            return super.mo13789s();
        }
        AbstractC6013p abstractC6013pM13816p2 = m13816p();
        abstractC6013pM13816p2.m13806b();
        AbstractC5996a0 abstractC5996a0 = abstractC6013pM13816p2.f26912b;
        AbstractC5996a0 abstractC5996a0M13752v = ((AbstractC5999c) abstractC6005h).m13752v(abstractC5996a0.mo13730a(abstractC6005h.f26891b));
        if (abstractC5996a0M13752v == null) {
            return false;
        }
        return ((AbstractC6006i) abstractC5996a0.mo13744x(abstractC5996a0M13752v).mo13730a(abstractC6013pM13816p2.m13808e())).mo13773O() == 0;
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: t */
    public final AbstractC6013p mo13790t(AbstractC5996a0 abstractC5996a0) {
        if (m13813l()) {
            return this;
        }
        int iM13809g = m13809g();
        AbstractC6005h abstractC6005h = this.f26911a;
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        AbstractC5996a0 abstractC5996a1 = this.f26913c;
        AbstractC5996a0 abstractC5996a2 = this.f26912b;
        if (iM13809g == 5) {
            return abstractC6005h.mo13759f(abstractC5996a2, abstractC5996a1.mo13730a(abstractC5996a2).mo13733f(abstractC5996a0).mo13730a(abstractC5996a2.mo13744x(abstractC5996a0)), abstractC5996a0Arr);
        }
        if (iM13809g != 6) {
            return super.mo13790t(abstractC5996a0);
        }
        AbstractC5996a0 abstractC5996a3 = abstractC5996a0Arr[0];
        AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a0.mo13724F());
        return abstractC6005h.mo13759f(abstractC5996a0Mo13744x, abstractC5996a1.mo13730a(abstractC5996a2).mo13730a(abstractC5996a0Mo13744x), new AbstractC5996a0[]{abstractC5996a3.mo13744x(abstractC5996a0)});
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: u */
    public final AbstractC6013p mo13791u(AbstractC5996a0 abstractC5996a0) {
        if (m13813l()) {
            return this;
        }
        int iM13809g = m13809g();
        if (iM13809g != 5 && iM13809g != 6) {
            return super.mo13791u(abstractC5996a0);
        }
        AbstractC5996a0 abstractC5996a1 = this.f26913c;
        AbstractC5996a0 abstractC5996a2 = this.f26912b;
        return this.f26911a.mo13759f(abstractC5996a2, abstractC5996a1.mo13730a(abstractC5996a2).mo13744x(abstractC5996a0).mo13730a(abstractC5996a2), this.f26914d);
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13792v(AbstractC6013p abstractC6013p) {
        return abstractC6013p.m13813l() ? this : mo13783a(abstractC6013p.mo13787o());
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: y */
    public final AbstractC6013p mo13793y() {
        C6011n c6011n;
        AbstractC5996a0 abstractC5996a0Mo13730a;
        switch (this.f26908g) {
            case 0:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x = this.f26912b;
                boolean zMo13740t = abstractC5996a0Mo13744x.mo13740t();
                AbstractC6005h abstractC6005h = this.f26911a;
                if (zMo13740t) {
                    return abstractC6005h.mo13762m();
                }
                int i11 = abstractC6005h.f26895f;
                AbstractC5996a0 abstractC5996a0Mo13744x2 = this.f26913c;
                if (i11 == 0) {
                    AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x2.mo13733f(abstractC5996a0Mo13744x).mo13730a(abstractC5996a0Mo13744x);
                    AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13730a2.mo13724F().mo13730a(abstractC5996a0Mo13730a2).mo13730a(abstractC6005h.f26891b);
                    return new C6011n(abstractC6005h, abstractC5996a0Mo13730a3, abstractC5996a0Mo13744x.mo13725G(abstractC5996a0Mo13730a3, abstractC5996a0Mo13730a2.mo13731b()), 0);
                }
                AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
                if (i11 == 1) {
                    AbstractC5996a0 abstractC5996a0 = abstractC5996a0Arr[0];
                    boolean zMo13739s = abstractC5996a0.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13744x3 = zMo13739s ? abstractC5996a0Mo13744x : abstractC5996a0Mo13744x.mo13744x(abstractC5996a0);
                    if (!zMo13739s) {
                        abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13744x.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC5996a0Mo13724F.mo13730a(abstractC5996a0Mo13744x2);
                    AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a0Mo13744x3.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC5996a0Mo13730a4.mo13730a(abstractC5996a0Mo13744x3);
                    AbstractC5996a0 abstractC5996a0Mo13746z = abstractC5996a0Mo13730a5.mo13746z(abstractC5996a0Mo13730a4, abstractC5996a0Mo13724F2, abstractC6005h.f26891b);
                    AbstractC5996a0 abstractC5996a1 = abstractC5996a0Mo13744x3;
                    c6011n = new C6011n(abstractC6005h, abstractC5996a1.mo13744x(abstractC5996a0Mo13746z), abstractC5996a0Mo13724F.mo13724F().mo13746z(abstractC5996a1, abstractC5996a0Mo13746z, abstractC5996a0Mo13730a5), new AbstractC5996a0[]{abstractC5996a1.mo13744x(abstractC5996a0Mo13724F2)}, 0);
                } else {
                    if (i11 != 6) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    AbstractC5996a0 abstractC5996a2 = abstractC5996a0Arr[0];
                    boolean zMo13739s2 = abstractC5996a2.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13744x4 = zMo13739s2 ? abstractC5996a0Mo13744x2 : abstractC5996a0Mo13744x2.mo13744x(abstractC5996a2);
                    AbstractC5996a0 abstractC5996a0Mo13724F3 = zMo13739s2 ? abstractC5996a2 : abstractC5996a2.mo13724F();
                    AbstractC5996a0 abstractC5996a3 = abstractC6005h.f26891b;
                    AbstractC5996a0 abstractC5996a0Mo13744x5 = zMo13739s2 ? abstractC5996a3 : abstractC5996a3.mo13744x(abstractC5996a0Mo13724F3);
                    AbstractC5996a0 abstractC5996a0M8489f = AbstractC2834b.m8489f(abstractC5996a0Mo13744x2, abstractC5996a0Mo13744x4, abstractC5996a0Mo13744x5);
                    if (abstractC5996a0M8489f.mo13740t()) {
                        return new C6011n(abstractC6005h, abstractC5996a0M8489f, abstractC6005h.f26892c.mo13723E(), 0);
                    }
                    AbstractC5996a0 abstractC5996a4 = abstractC5996a0Mo13744x4;
                    AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0M8489f.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13744x6 = zMo13739s2 ? abstractC5996a0M8489f : abstractC5996a0M8489f.mo13744x(abstractC5996a0Mo13724F3);
                    AbstractC5996a0 abstractC5996a5 = abstractC6005h.f26892c;
                    if (abstractC5996a5.mo13732c() < (abstractC6005h.mo13761l() >> 1)) {
                        AbstractC5996a0 abstractC5996a0Mo13724F5 = abstractC5996a0Mo13744x2.mo13730a(abstractC5996a0Mo13744x).mo13724F();
                        abstractC5996a0Mo13730a = abstractC5996a0Mo13724F5.mo13730a(abstractC5996a0M8489f).mo13730a(abstractC5996a0Mo13724F3).mo13744x(abstractC5996a0Mo13724F5).mo13730a(abstractC5996a5.mo13739s() ? abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13724F3).mo13724F() : abstractC5996a0Mo13744x5.mo13725G(abstractC5996a5, abstractC5996a0Mo13724F3.mo13724F())).mo13730a(abstractC5996a0Mo13724F4);
                        if (!abstractC5996a3.mo13740t()) {
                            if (!abstractC5996a3.mo13739s()) {
                                abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13730a(abstractC5996a3.mo13731b().mo13744x(abstractC5996a0Mo13744x6));
                            }
                        }
                        c6011n = new C6011n(abstractC6005h, abstractC5996a0Mo13724F4, abstractC5996a0Mo13730a, new AbstractC5996a0[]{abstractC5996a0Mo13744x6}, 0);
                    } else {
                        if (!zMo13739s2) {
                            abstractC5996a0Mo13744x = abstractC5996a0Mo13744x.mo13744x(abstractC5996a2);
                        }
                        abstractC5996a0Mo13730a = abstractC5996a0Mo13744x.mo13725G(abstractC5996a0M8489f, abstractC5996a4).mo13730a(abstractC5996a0Mo13724F4);
                    }
                    abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13730a(abstractC5996a0Mo13744x6);
                    c6011n = new C6011n(abstractC6005h, abstractC5996a0Mo13724F4, abstractC5996a0Mo13730a, new AbstractC5996a0[]{abstractC5996a0Mo13744x6}, 0);
                }
                return c6011n;
            case 1:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x7 = this.f26912b;
                boolean zMo13740t2 = abstractC5996a0Mo13744x7.mo13740t();
                AbstractC6005h abstractC6005h2 = this.f26911a;
                if (zMo13740t2) {
                    return abstractC6005h2.mo13762m();
                }
                AbstractC5996a0 abstractC5996a6 = this.f26914d[0];
                boolean zMo13739s3 = abstractC5996a6.mo13739s();
                AbstractC5996a0 abstractC5996a7 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x8 = zMo13739s3 ? abstractC5996a7 : abstractC5996a7.mo13744x(abstractC5996a6);
                AbstractC5996a0 abstractC5996a0Mo13724F6 = zMo13739s3 ? abstractC5996a6 : abstractC5996a6.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC6005h2.f26891b;
                if (!zMo13739s3) {
                    abstractC5996a0Mo13744x9 = abstractC5996a0Mo13744x9.mo13744x(abstractC5996a0Mo13724F6);
                }
                AbstractC5996a0 abstractC5996a0M8489f2 = AbstractC2834b.m8489f(abstractC5996a7, abstractC5996a0Mo13744x8, abstractC5996a0Mo13744x9);
                if (abstractC5996a0M8489f2.mo13740t()) {
                    return new C6011n(abstractC6005h2, abstractC5996a0M8489f2, abstractC6005h2.f26892c.mo13723E(), 1);
                }
                AbstractC5996a0 abstractC5996a8 = abstractC5996a0Mo13744x8;
                AbstractC5996a0 abstractC5996a0Mo13724F7 = abstractC5996a0M8489f2.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x10 = zMo13739s3 ? abstractC5996a0M8489f2 : abstractC5996a0M8489f2.mo13744x(abstractC5996a0Mo13724F6);
                if (!zMo13739s3) {
                    abstractC5996a0Mo13744x7 = abstractC5996a0Mo13744x7.mo13744x(abstractC5996a6);
                }
                return new C6011n(abstractC6005h2, abstractC5996a0Mo13724F7, abstractC5996a0Mo13744x7.mo13725G(abstractC5996a0M8489f2, abstractC5996a8).mo13730a(abstractC5996a0Mo13724F7).mo13730a(abstractC5996a0Mo13744x10), new AbstractC5996a0[]{abstractC5996a0Mo13744x10}, 1);
            case 2:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x11 = this.f26912b;
                boolean zMo13740t3 = abstractC5996a0Mo13744x11.mo13740t();
                AbstractC6005h abstractC6005h3 = this.f26911a;
                if (zMo13740t3) {
                    return abstractC6005h3.mo13762m();
                }
                AbstractC5996a0 abstractC5996a9 = this.f26914d[0];
                boolean zMo13739s4 = abstractC5996a9.mo13739s();
                AbstractC5996a0 abstractC5996a10 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x12 = zMo13739s4 ? abstractC5996a10 : abstractC5996a10.mo13744x(abstractC5996a9);
                AbstractC5996a0 abstractC5996a0Mo13724F8 = zMo13739s4 ? abstractC5996a9 : abstractC5996a9.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x13 = abstractC6005h3.f26891b;
                if (!zMo13739s4) {
                    abstractC5996a0Mo13744x13 = abstractC5996a0Mo13744x13.mo13744x(abstractC5996a0Mo13724F8);
                }
                AbstractC5996a0 abstractC5996a0M8489f3 = AbstractC2834b.m8489f(abstractC5996a10, abstractC5996a0Mo13744x12, abstractC5996a0Mo13744x13);
                if (abstractC5996a0M8489f3.mo13740t()) {
                    return new C6011n(abstractC6005h3, abstractC5996a0M8489f3, abstractC6005h3.f26892c.mo13723E(), 2);
                }
                AbstractC5996a0 abstractC5996a11 = abstractC5996a0Mo13744x12;
                AbstractC5996a0 abstractC5996a0Mo13724F9 = abstractC5996a0M8489f3.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x14 = zMo13739s4 ? abstractC5996a0M8489f3 : abstractC5996a0M8489f3.mo13744x(abstractC5996a0Mo13724F8);
                if (!zMo13739s4) {
                    abstractC5996a0Mo13744x11 = abstractC5996a0Mo13744x11.mo13744x(abstractC5996a9);
                }
                return new C6011n(abstractC6005h3, abstractC5996a0Mo13724F9, abstractC5996a0Mo13744x11.mo13725G(abstractC5996a0M8489f3, abstractC5996a11).mo13730a(abstractC5996a0Mo13724F9).mo13730a(abstractC5996a0Mo13744x14), new AbstractC5996a0[]{abstractC5996a0Mo13744x14}, 2);
            case 3:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x15 = this.f26912b;
                boolean zMo13740t4 = abstractC5996a0Mo13744x15.mo13740t();
                AbstractC6005h abstractC6005h4 = this.f26911a;
                if (zMo13740t4) {
                    return abstractC6005h4.mo13762m();
                }
                AbstractC5996a0 abstractC5996a12 = this.f26914d[0];
                boolean zMo13739s5 = abstractC5996a12.mo13739s();
                AbstractC5996a0 abstractC5996a13 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x16 = zMo13739s5 ? abstractC5996a13 : abstractC5996a13.mo13744x(abstractC5996a12);
                AbstractC5996a0 abstractC5996a0Mo13724F10 = zMo13739s5 ? abstractC5996a12 : abstractC5996a12.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x17 = abstractC6005h4.f26891b;
                if (!zMo13739s5) {
                    abstractC5996a0Mo13744x17 = abstractC5996a0Mo13744x17.mo13744x(abstractC5996a0Mo13724F10);
                }
                AbstractC5996a0 abstractC5996a0M8489f4 = AbstractC2834b.m8489f(abstractC5996a13, abstractC5996a0Mo13744x16, abstractC5996a0Mo13744x17);
                if (abstractC5996a0M8489f4.mo13740t()) {
                    return new C6011n(abstractC6005h4, abstractC5996a0M8489f4, abstractC6005h4.f26892c.mo13723E(), 3);
                }
                AbstractC5996a0 abstractC5996a14 = abstractC5996a0Mo13744x16;
                AbstractC5996a0 abstractC5996a0Mo13724F11 = abstractC5996a0M8489f4.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x18 = zMo13739s5 ? abstractC5996a0M8489f4 : abstractC5996a0M8489f4.mo13744x(abstractC5996a0Mo13724F10);
                if (!zMo13739s5) {
                    abstractC5996a0Mo13744x15 = abstractC5996a0Mo13744x15.mo13744x(abstractC5996a12);
                }
                return new C6011n(abstractC6005h4, abstractC5996a0Mo13724F11, abstractC5996a0Mo13744x15.mo13725G(abstractC5996a0M8489f4, abstractC5996a14).mo13730a(abstractC5996a0Mo13724F11).mo13730a(abstractC5996a0Mo13744x18), new AbstractC5996a0[]{abstractC5996a0Mo13744x18}, 3);
            case 4:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x19 = this.f26912b;
                boolean zMo13740t5 = abstractC5996a0Mo13744x19.mo13740t();
                AbstractC6005h abstractC6005h5 = this.f26911a;
                if (zMo13740t5) {
                    return abstractC6005h5.mo13762m();
                }
                AbstractC5996a0 abstractC5996a15 = this.f26914d[0];
                boolean zMo13739s6 = abstractC5996a15.mo13739s();
                AbstractC5996a0 abstractC5996a16 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x20 = zMo13739s6 ? abstractC5996a16 : abstractC5996a16.mo13744x(abstractC5996a15);
                AbstractC5996a0 abstractC5996a0Mo13724F12 = zMo13739s6 ? abstractC5996a15 : abstractC5996a15.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x21 = abstractC6005h5.f26891b;
                if (!zMo13739s6) {
                    abstractC5996a0Mo13744x21 = abstractC5996a0Mo13744x21.mo13744x(abstractC5996a0Mo13724F12);
                }
                AbstractC5996a0 abstractC5996a0M8489f5 = AbstractC2834b.m8489f(abstractC5996a16, abstractC5996a0Mo13744x20, abstractC5996a0Mo13744x21);
                if (abstractC5996a0M8489f5.mo13740t()) {
                    return new C6011n(abstractC6005h5, abstractC5996a0M8489f5, abstractC6005h5.f26892c.mo13723E(), 4);
                }
                AbstractC5996a0 abstractC5996a17 = abstractC5996a0Mo13744x20;
                AbstractC5996a0 abstractC5996a0Mo13724F13 = abstractC5996a0M8489f5.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x22 = zMo13739s6 ? abstractC5996a0M8489f5 : abstractC5996a0M8489f5.mo13744x(abstractC5996a0Mo13724F12);
                if (!zMo13739s6) {
                    abstractC5996a0Mo13744x19 = abstractC5996a0Mo13744x19.mo13744x(abstractC5996a15);
                }
                return new C6011n(abstractC6005h5, abstractC5996a0Mo13724F13, abstractC5996a0Mo13744x19.mo13725G(abstractC5996a0M8489f5, abstractC5996a17).mo13730a(abstractC5996a0Mo13724F13).mo13730a(abstractC5996a0Mo13744x22), new AbstractC5996a0[]{abstractC5996a0Mo13744x22}, 4);
            case 5:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a18 = this.f26912b;
                boolean zMo13740t6 = abstractC5996a18.mo13740t();
                AbstractC6005h abstractC6005h6 = this.f26911a;
                if (zMo13740t6) {
                    return abstractC6005h6.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F14 = this.f26914d[0];
                boolean zMo13739s7 = abstractC5996a0Mo13724F14.mo13739s();
                AbstractC5996a0 abstractC5996a19 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x23 = zMo13739s7 ? abstractC5996a19 : abstractC5996a19.mo13744x(abstractC5996a0Mo13724F14);
                if (!zMo13739s7) {
                    abstractC5996a0Mo13724F14 = abstractC5996a0Mo13724F14.mo13724F();
                }
                AbstractC5996a0 abstractC5996a0M8489f6 = AbstractC2834b.m8489f(abstractC5996a19, abstractC5996a0Mo13744x23, abstractC5996a0Mo13724F14);
                if (abstractC5996a0M8489f6.mo13740t()) {
                    return new C6011n(abstractC6005h6, abstractC5996a0M8489f6, abstractC6005h6.f26892c, 5);
                }
                AbstractC5996a0 abstractC5996a0Mo13724F15 = abstractC5996a0M8489f6.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x24 = zMo13739s7 ? abstractC5996a0M8489f6 : abstractC5996a0M8489f6.mo13744x(abstractC5996a0Mo13724F14);
                AbstractC5996a0 abstractC5996a0Mo13724F16 = abstractC5996a19.mo13730a(abstractC5996a18).mo13724F();
                return new C6011n(abstractC6005h6, abstractC5996a0Mo13724F15, abstractC5996a0Mo13724F16.mo13730a(abstractC5996a0M8489f6).mo13730a(abstractC5996a0Mo13724F14).mo13744x(abstractC5996a0Mo13724F16).mo13730a(abstractC5996a0Mo13724F15), new AbstractC5996a0[]{abstractC5996a0Mo13744x24}, 5);
            case 6:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x25 = this.f26912b;
                boolean zMo13740t7 = abstractC5996a0Mo13744x25.mo13740t();
                AbstractC6005h abstractC6005h7 = this.f26911a;
                if (zMo13740t7) {
                    return abstractC6005h7.mo13762m();
                }
                AbstractC5996a0 abstractC5996a20 = this.f26914d[0];
                boolean zMo13739s8 = abstractC5996a20.mo13739s();
                AbstractC5996a0 abstractC5996a21 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x26 = zMo13739s8 ? abstractC5996a21 : abstractC5996a21.mo13744x(abstractC5996a20);
                AbstractC5996a0 abstractC5996a0Mo13724F17 = zMo13739s8 ? abstractC5996a20 : abstractC5996a20.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x27 = abstractC6005h7.f26891b;
                if (!zMo13739s8) {
                    abstractC5996a0Mo13744x27 = abstractC5996a0Mo13744x27.mo13744x(abstractC5996a0Mo13724F17);
                }
                AbstractC5996a0 abstractC5996a0M8489f7 = AbstractC2834b.m8489f(abstractC5996a21, abstractC5996a0Mo13744x26, abstractC5996a0Mo13744x27);
                if (abstractC5996a0M8489f7.mo13740t()) {
                    return new C6011n(abstractC6005h7, abstractC5996a0M8489f7, abstractC6005h7.f26892c.mo13723E(), 6);
                }
                AbstractC5996a0 abstractC5996a22 = abstractC5996a0Mo13744x26;
                AbstractC5996a0 abstractC5996a0Mo13724F18 = abstractC5996a0M8489f7.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x28 = zMo13739s8 ? abstractC5996a0M8489f7 : abstractC5996a0M8489f7.mo13744x(abstractC5996a0Mo13724F17);
                if (!zMo13739s8) {
                    abstractC5996a0Mo13744x25 = abstractC5996a0Mo13744x25.mo13744x(abstractC5996a20);
                }
                return new C6011n(abstractC6005h7, abstractC5996a0Mo13724F18, abstractC5996a0Mo13744x25.mo13725G(abstractC5996a0M8489f7, abstractC5996a22).mo13730a(abstractC5996a0Mo13724F18).mo13730a(abstractC5996a0Mo13744x28), new AbstractC5996a0[]{abstractC5996a0Mo13744x28}, 6);
            case 7:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x29 = this.f26912b;
                boolean zMo13740t8 = abstractC5996a0Mo13744x29.mo13740t();
                AbstractC6005h abstractC6005h8 = this.f26911a;
                if (zMo13740t8) {
                    return abstractC6005h8.mo13762m();
                }
                AbstractC5996a0 abstractC5996a23 = this.f26914d[0];
                boolean zMo13739s9 = abstractC5996a23.mo13739s();
                AbstractC5996a0 abstractC5996a24 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x30 = zMo13739s9 ? abstractC5996a24 : abstractC5996a24.mo13744x(abstractC5996a23);
                AbstractC5996a0 abstractC5996a0Mo13724F19 = zMo13739s9 ? abstractC5996a23 : abstractC5996a23.mo13724F();
                AbstractC5996a0 abstractC5996a0M8489f8 = AbstractC2834b.m8489f(abstractC5996a24, abstractC5996a0Mo13744x30, abstractC5996a0Mo13724F19);
                if (abstractC5996a0M8489f8.mo13740t()) {
                    return new C6011n(abstractC6005h8, abstractC5996a0M8489f8, abstractC6005h8.f26892c.mo13723E(), 7);
                }
                AbstractC5996a0 abstractC5996a25 = abstractC5996a0Mo13744x30;
                AbstractC5996a0 abstractC5996a0Mo13724F20 = abstractC5996a0M8489f8.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x31 = zMo13739s9 ? abstractC5996a0M8489f8 : abstractC5996a0M8489f8.mo13744x(abstractC5996a0Mo13724F19);
                if (!zMo13739s9) {
                    abstractC5996a0Mo13744x29 = abstractC5996a0Mo13744x29.mo13744x(abstractC5996a23);
                }
                return new C6011n(abstractC6005h8, abstractC5996a0Mo13724F20, abstractC5996a0Mo13744x29.mo13725G(abstractC5996a0M8489f8, abstractC5996a25).mo13730a(abstractC5996a0Mo13724F20).mo13730a(abstractC5996a0Mo13744x31), new AbstractC5996a0[]{abstractC5996a0Mo13744x31}, 7);
            case 8:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x32 = this.f26912b;
                boolean zMo13740t9 = abstractC5996a0Mo13744x32.mo13740t();
                AbstractC6005h abstractC6005h9 = this.f26911a;
                if (zMo13740t9) {
                    return abstractC6005h9.mo13762m();
                }
                AbstractC5996a0 abstractC5996a26 = this.f26914d[0];
                boolean zMo13739s10 = abstractC5996a26.mo13739s();
                AbstractC5996a0 abstractC5996a27 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x33 = zMo13739s10 ? abstractC5996a27 : abstractC5996a27.mo13744x(abstractC5996a26);
                AbstractC5996a0 abstractC5996a0Mo13724F21 = zMo13739s10 ? abstractC5996a26 : abstractC5996a26.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x34 = abstractC6005h9.f26891b;
                if (!zMo13739s10) {
                    abstractC5996a0Mo13744x34 = abstractC5996a0Mo13744x34.mo13744x(abstractC5996a0Mo13724F21);
                }
                AbstractC5996a0 abstractC5996a0M8489f9 = AbstractC2834b.m8489f(abstractC5996a27, abstractC5996a0Mo13744x33, abstractC5996a0Mo13744x34);
                if (abstractC5996a0M8489f9.mo13740t()) {
                    return new C6011n(abstractC6005h9, abstractC5996a0M8489f9, abstractC6005h9.f26892c.mo13723E(), 8);
                }
                AbstractC5996a0 abstractC5996a28 = abstractC5996a0Mo13744x33;
                AbstractC5996a0 abstractC5996a0Mo13724F22 = abstractC5996a0M8489f9.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x35 = zMo13739s10 ? abstractC5996a0M8489f9 : abstractC5996a0M8489f9.mo13744x(abstractC5996a0Mo13724F21);
                if (!zMo13739s10) {
                    abstractC5996a0Mo13744x32 = abstractC5996a0Mo13744x32.mo13744x(abstractC5996a26);
                }
                return new C6011n(abstractC6005h9, abstractC5996a0Mo13724F22, abstractC5996a0Mo13744x32.mo13725G(abstractC5996a0M8489f9, abstractC5996a28).mo13730a(abstractC5996a0Mo13724F22).mo13730a(abstractC5996a0Mo13744x35), new AbstractC5996a0[]{abstractC5996a0Mo13744x35}, 8);
            case 9:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x36 = this.f26912b;
                boolean zMo13740t10 = abstractC5996a0Mo13744x36.mo13740t();
                AbstractC6005h abstractC6005h10 = this.f26911a;
                if (zMo13740t10) {
                    return abstractC6005h10.mo13762m();
                }
                AbstractC5996a0 abstractC5996a29 = this.f26914d[0];
                boolean zMo13739s11 = abstractC5996a29.mo13739s();
                AbstractC5996a0 abstractC5996a30 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x37 = zMo13739s11 ? abstractC5996a30 : abstractC5996a30.mo13744x(abstractC5996a29);
                AbstractC5996a0 abstractC5996a0Mo13724F23 = zMo13739s11 ? abstractC5996a29 : abstractC5996a29.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x38 = abstractC6005h10.f26891b;
                if (!zMo13739s11) {
                    abstractC5996a0Mo13744x38 = abstractC5996a0Mo13744x38.mo13744x(abstractC5996a0Mo13724F23);
                }
                AbstractC5996a0 abstractC5996a0M8489f10 = AbstractC2834b.m8489f(abstractC5996a30, abstractC5996a0Mo13744x37, abstractC5996a0Mo13744x38);
                if (abstractC5996a0M8489f10.mo13740t()) {
                    return new C6011n(abstractC6005h10, abstractC5996a0M8489f10, abstractC6005h10.f26892c.mo13723E(), 9);
                }
                AbstractC5996a0 abstractC5996a31 = abstractC5996a0Mo13744x37;
                AbstractC5996a0 abstractC5996a0Mo13724F24 = abstractC5996a0M8489f10.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x39 = zMo13739s11 ? abstractC5996a0M8489f10 : abstractC5996a0M8489f10.mo13744x(abstractC5996a0Mo13724F23);
                if (!zMo13739s11) {
                    abstractC5996a0Mo13744x36 = abstractC5996a0Mo13744x36.mo13744x(abstractC5996a29);
                }
                return new C6011n(abstractC6005h10, abstractC5996a0Mo13724F24, abstractC5996a0Mo13744x36.mo13725G(abstractC5996a0M8489f10, abstractC5996a31).mo13730a(abstractC5996a0Mo13724F24).mo13730a(abstractC5996a0Mo13744x39), new AbstractC5996a0[]{abstractC5996a0Mo13744x39}, 9);
            case 10:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a32 = this.f26912b;
                boolean zMo13740t11 = abstractC5996a32.mo13740t();
                AbstractC6005h abstractC6005h11 = this.f26911a;
                if (zMo13740t11) {
                    return abstractC6005h11.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F25 = this.f26914d[0];
                boolean zMo13739s12 = abstractC5996a0Mo13724F25.mo13739s();
                AbstractC5996a0 abstractC5996a0Mo13724F26 = zMo13739s12 ? abstractC5996a0Mo13724F25 : abstractC5996a0Mo13724F25.mo13724F();
                AbstractC5996a0 abstractC5996a33 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13730a6 = zMo13739s12 ? abstractC5996a33.mo13724F().mo13730a(abstractC5996a33) : abstractC5996a33.mo13730a(abstractC5996a0Mo13724F25).mo13744x(abstractC5996a33);
                if (abstractC5996a0Mo13730a6.mo13740t()) {
                    return new C6011n(abstractC6005h11, abstractC5996a0Mo13730a6, abstractC6005h11.f26892c, 10);
                }
                AbstractC5996a0 abstractC5996a34 = abstractC5996a0Mo13724F26;
                AbstractC5996a0 abstractC5996a0Mo13724F27 = abstractC5996a0Mo13730a6.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x40 = zMo13739s12 ? abstractC5996a0Mo13730a6 : abstractC5996a0Mo13730a6.mo13744x(abstractC5996a34);
                AbstractC5996a0 abstractC5996a0Mo13724F28 = abstractC5996a33.mo13730a(abstractC5996a32).mo13724F();
                if (!zMo13739s12) {
                    abstractC5996a0Mo13724F25 = abstractC5996a34.mo13724F();
                }
                return new C6011n(abstractC6005h11, abstractC5996a0Mo13724F27, abstractC5996a0Mo13724F28.mo13730a(abstractC5996a0Mo13730a6).mo13730a(abstractC5996a34).mo13744x(abstractC5996a0Mo13724F28).mo13730a(abstractC5996a0Mo13724F25).mo13730a(abstractC5996a0Mo13724F27).mo13730a(abstractC5996a0Mo13744x40), new AbstractC5996a0[]{abstractC5996a0Mo13744x40}, 10);
            case 11:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x41 = this.f26912b;
                boolean zMo13740t12 = abstractC5996a0Mo13744x41.mo13740t();
                AbstractC6005h abstractC6005h12 = this.f26911a;
                if (zMo13740t12) {
                    return abstractC6005h12.mo13762m();
                }
                AbstractC5996a0 abstractC5996a35 = this.f26914d[0];
                boolean zMo13739s13 = abstractC5996a35.mo13739s();
                AbstractC5996a0 abstractC5996a36 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x42 = zMo13739s13 ? abstractC5996a36 : abstractC5996a36.mo13744x(abstractC5996a35);
                AbstractC5996a0 abstractC5996a0Mo13724F29 = zMo13739s13 ? abstractC5996a35 : abstractC5996a35.mo13724F();
                AbstractC5996a0 abstractC5996a0M8489f11 = AbstractC2834b.m8489f(abstractC5996a36, abstractC5996a0Mo13744x42, abstractC5996a0Mo13724F29);
                if (abstractC5996a0M8489f11.mo13740t()) {
                    return new C6011n(abstractC6005h12, abstractC5996a0M8489f11, abstractC6005h12.f26892c.mo13723E(), 11);
                }
                AbstractC5996a0 abstractC5996a37 = abstractC5996a0Mo13744x42;
                AbstractC5996a0 abstractC5996a0Mo13724F30 = abstractC5996a0M8489f11.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x43 = zMo13739s13 ? abstractC5996a0M8489f11 : abstractC5996a0M8489f11.mo13744x(abstractC5996a0Mo13724F29);
                if (!zMo13739s13) {
                    abstractC5996a0Mo13744x41 = abstractC5996a0Mo13744x41.mo13744x(abstractC5996a35);
                }
                return new C6011n(abstractC6005h12, abstractC5996a0Mo13724F30, abstractC5996a0Mo13744x41.mo13725G(abstractC5996a0M8489f11, abstractC5996a37).mo13730a(abstractC5996a0Mo13724F30).mo13730a(abstractC5996a0Mo13744x43), new AbstractC5996a0[]{abstractC5996a0Mo13744x43}, 11);
            case 12:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a38 = this.f26912b;
                boolean zMo13740t13 = abstractC5996a38.mo13740t();
                AbstractC6005h abstractC6005h13 = this.f26911a;
                if (zMo13740t13) {
                    return abstractC6005h13.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F31 = this.f26914d[0];
                boolean zMo13739s14 = abstractC5996a0Mo13724F31.mo13739s();
                AbstractC5996a0 abstractC5996a0Mo13724F32 = zMo13739s14 ? abstractC5996a0Mo13724F31 : abstractC5996a0Mo13724F31.mo13724F();
                AbstractC5996a0 abstractC5996a39 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13730a7 = zMo13739s14 ? abstractC5996a39.mo13724F().mo13730a(abstractC5996a39) : abstractC5996a39.mo13730a(abstractC5996a0Mo13724F31).mo13744x(abstractC5996a39);
                if (abstractC5996a0Mo13730a7.mo13740t()) {
                    return new C6011n(abstractC6005h13, abstractC5996a0Mo13730a7, abstractC6005h13.f26892c, 12);
                }
                AbstractC5996a0 abstractC5996a40 = abstractC5996a0Mo13724F32;
                AbstractC5996a0 abstractC5996a0Mo13724F33 = abstractC5996a0Mo13730a7.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x44 = zMo13739s14 ? abstractC5996a0Mo13730a7 : abstractC5996a0Mo13730a7.mo13744x(abstractC5996a40);
                AbstractC5996a0 abstractC5996a0Mo13724F34 = abstractC5996a39.mo13730a(abstractC5996a38).mo13724F();
                if (!zMo13739s14) {
                    abstractC5996a0Mo13724F31 = abstractC5996a40.mo13724F();
                }
                return new C6011n(abstractC6005h13, abstractC5996a0Mo13724F33, abstractC5996a0Mo13724F34.mo13730a(abstractC5996a0Mo13730a7).mo13730a(abstractC5996a40).mo13744x(abstractC5996a0Mo13724F34).mo13730a(abstractC5996a0Mo13724F31).mo13730a(abstractC5996a0Mo13724F33).mo13730a(abstractC5996a0Mo13744x44), new AbstractC5996a0[]{abstractC5996a0Mo13744x44}, 12);
            case 13:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a41 = this.f26912b;
                boolean zMo13740t14 = abstractC5996a41.mo13740t();
                AbstractC6005h abstractC6005h14 = this.f26911a;
                if (zMo13740t14) {
                    return abstractC6005h14.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F35 = this.f26914d[0];
                boolean zMo13739s15 = abstractC5996a0Mo13724F35.mo13739s();
                AbstractC5996a0 abstractC5996a0Mo13724F36 = zMo13739s15 ? abstractC5996a0Mo13724F35 : abstractC5996a0Mo13724F35.mo13724F();
                AbstractC5996a0 abstractC5996a42 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13730a8 = zMo13739s15 ? abstractC5996a42.mo13724F().mo13730a(abstractC5996a42) : abstractC5996a42.mo13730a(abstractC5996a0Mo13724F35).mo13744x(abstractC5996a42);
                if (abstractC5996a0Mo13730a8.mo13740t()) {
                    return new C6011n(abstractC6005h14, abstractC5996a0Mo13730a8, abstractC6005h14.f26892c, 13);
                }
                AbstractC5996a0 abstractC5996a43 = abstractC5996a0Mo13724F36;
                AbstractC5996a0 abstractC5996a0Mo13724F37 = abstractC5996a0Mo13730a8.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x45 = zMo13739s15 ? abstractC5996a0Mo13730a8 : abstractC5996a0Mo13730a8.mo13744x(abstractC5996a43);
                AbstractC5996a0 abstractC5996a0Mo13724F38 = abstractC5996a42.mo13730a(abstractC5996a41).mo13724F();
                if (!zMo13739s15) {
                    abstractC5996a0Mo13724F35 = abstractC5996a43.mo13724F();
                }
                return new C6011n(abstractC6005h14, abstractC5996a0Mo13724F37, abstractC5996a0Mo13724F38.mo13730a(abstractC5996a0Mo13730a8).mo13730a(abstractC5996a43).mo13744x(abstractC5996a0Mo13724F38).mo13730a(abstractC5996a0Mo13724F35).mo13730a(abstractC5996a0Mo13724F37).mo13730a(abstractC5996a0Mo13744x45), new AbstractC5996a0[]{abstractC5996a0Mo13744x45}, 13);
            case 14:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x46 = this.f26912b;
                boolean zMo13740t15 = abstractC5996a0Mo13744x46.mo13740t();
                AbstractC6005h abstractC6005h15 = this.f26911a;
                if (zMo13740t15) {
                    return abstractC6005h15.mo13762m();
                }
                AbstractC5996a0 abstractC5996a44 = this.f26914d[0];
                boolean zMo13739s16 = abstractC5996a44.mo13739s();
                AbstractC5996a0 abstractC5996a45 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x47 = zMo13739s16 ? abstractC5996a45 : abstractC5996a45.mo13744x(abstractC5996a44);
                AbstractC5996a0 abstractC5996a0Mo13724F39 = zMo13739s16 ? abstractC5996a44 : abstractC5996a44.mo13724F();
                AbstractC5996a0 abstractC5996a0M8489f12 = AbstractC2834b.m8489f(abstractC5996a45, abstractC5996a0Mo13744x47, abstractC5996a0Mo13724F39);
                if (abstractC5996a0M8489f12.mo13740t()) {
                    return new C6011n(abstractC6005h15, abstractC5996a0M8489f12, abstractC6005h15.f26892c.mo13723E(), 14);
                }
                AbstractC5996a0 abstractC5996a46 = abstractC5996a0Mo13744x47;
                AbstractC5996a0 abstractC5996a0Mo13724F40 = abstractC5996a0M8489f12.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x48 = zMo13739s16 ? abstractC5996a0M8489f12 : abstractC5996a0M8489f12.mo13744x(abstractC5996a0Mo13724F39);
                if (!zMo13739s16) {
                    abstractC5996a0Mo13744x46 = abstractC5996a0Mo13744x46.mo13744x(abstractC5996a44);
                }
                return new C6011n(abstractC6005h15, abstractC5996a0Mo13724F40, abstractC5996a0Mo13744x46.mo13725G(abstractC5996a0M8489f12, abstractC5996a46).mo13730a(abstractC5996a0Mo13724F40).mo13730a(abstractC5996a0Mo13744x48), new AbstractC5996a0[]{abstractC5996a0Mo13744x48}, 14);
            case 15:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a47 = this.f26912b;
                boolean zMo13740t16 = abstractC5996a47.mo13740t();
                AbstractC6005h abstractC6005h16 = this.f26911a;
                if (zMo13740t16) {
                    return abstractC6005h16.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F41 = this.f26914d[0];
                boolean zMo13739s17 = abstractC5996a0Mo13724F41.mo13739s();
                AbstractC5996a0 abstractC5996a0Mo13724F42 = zMo13739s17 ? abstractC5996a0Mo13724F41 : abstractC5996a0Mo13724F41.mo13724F();
                AbstractC5996a0 abstractC5996a48 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13730a9 = zMo13739s17 ? abstractC5996a48.mo13724F().mo13730a(abstractC5996a48) : abstractC5996a48.mo13730a(abstractC5996a0Mo13724F41).mo13744x(abstractC5996a48);
                if (abstractC5996a0Mo13730a9.mo13740t()) {
                    return new C6011n(abstractC6005h16, abstractC5996a0Mo13730a9, abstractC6005h16.f26892c, 15);
                }
                AbstractC5996a0 abstractC5996a49 = abstractC5996a0Mo13724F42;
                AbstractC5996a0 abstractC5996a0Mo13724F43 = abstractC5996a0Mo13730a9.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x49 = zMo13739s17 ? abstractC5996a0Mo13730a9 : abstractC5996a0Mo13730a9.mo13744x(abstractC5996a49);
                AbstractC5996a0 abstractC5996a0Mo13724F44 = abstractC5996a48.mo13730a(abstractC5996a47).mo13724F();
                if (!zMo13739s17) {
                    abstractC5996a0Mo13724F41 = abstractC5996a49.mo13724F();
                }
                return new C6011n(abstractC6005h16, abstractC5996a0Mo13724F43, abstractC5996a0Mo13724F44.mo13730a(abstractC5996a0Mo13730a9).mo13730a(abstractC5996a49).mo13744x(abstractC5996a0Mo13724F44).mo13730a(abstractC5996a0Mo13724F41).mo13730a(abstractC5996a0Mo13724F43).mo13730a(abstractC5996a0Mo13744x49), new AbstractC5996a0[]{abstractC5996a0Mo13744x49}, 15);
            case 16:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0Mo13744x50 = this.f26912b;
                boolean zMo13740t17 = abstractC5996a0Mo13744x50.mo13740t();
                AbstractC6005h abstractC6005h17 = this.f26911a;
                if (zMo13740t17) {
                    return abstractC6005h17.mo13762m();
                }
                AbstractC5996a0 abstractC5996a50 = this.f26914d[0];
                boolean zMo13739s18 = abstractC5996a50.mo13739s();
                AbstractC5996a0 abstractC5996a51 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13744x51 = zMo13739s18 ? abstractC5996a51 : abstractC5996a51.mo13744x(abstractC5996a50);
                AbstractC5996a0 abstractC5996a0Mo13724F45 = zMo13739s18 ? abstractC5996a50 : abstractC5996a50.mo13724F();
                AbstractC5996a0 abstractC5996a0M8489f13 = AbstractC2834b.m8489f(abstractC5996a51, abstractC5996a0Mo13744x51, abstractC5996a0Mo13724F45);
                if (abstractC5996a0M8489f13.mo13740t()) {
                    return new C6011n(abstractC6005h17, abstractC5996a0M8489f13, abstractC6005h17.f26892c.mo13723E(), 16);
                }
                AbstractC5996a0 abstractC5996a52 = abstractC5996a0Mo13744x51;
                AbstractC5996a0 abstractC5996a0Mo13724F46 = abstractC5996a0M8489f13.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x52 = zMo13739s18 ? abstractC5996a0M8489f13 : abstractC5996a0M8489f13.mo13744x(abstractC5996a0Mo13724F45);
                if (!zMo13739s18) {
                    abstractC5996a0Mo13744x50 = abstractC5996a0Mo13744x50.mo13744x(abstractC5996a50);
                }
                return new C6011n(abstractC6005h17, abstractC5996a0Mo13724F46, abstractC5996a0Mo13744x50.mo13725G(abstractC5996a0M8489f13, abstractC5996a52).mo13730a(abstractC5996a0Mo13724F46).mo13730a(abstractC5996a0Mo13744x52), new AbstractC5996a0[]{abstractC5996a0Mo13744x52}, 16);
            case 17:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a53 = this.f26912b;
                boolean zMo13740t18 = abstractC5996a53.mo13740t();
                AbstractC6005h abstractC6005h18 = this.f26911a;
                if (zMo13740t18) {
                    return abstractC6005h18.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13724F47 = this.f26914d[0];
                boolean zMo13739s19 = abstractC5996a0Mo13724F47.mo13739s();
                AbstractC5996a0 abstractC5996a0Mo13724F48 = zMo13739s19 ? abstractC5996a0Mo13724F47 : abstractC5996a0Mo13724F47.mo13724F();
                AbstractC5996a0 abstractC5996a54 = this.f26913c;
                AbstractC5996a0 abstractC5996a0Mo13730a10 = zMo13739s19 ? abstractC5996a54.mo13724F().mo13730a(abstractC5996a54) : abstractC5996a54.mo13730a(abstractC5996a0Mo13724F47).mo13744x(abstractC5996a54);
                if (abstractC5996a0Mo13730a10.mo13740t()) {
                    return new C6011n(abstractC6005h18, abstractC5996a0Mo13730a10, abstractC6005h18.f26892c, 17);
                }
                AbstractC5996a0 abstractC5996a55 = abstractC5996a0Mo13724F48;
                AbstractC5996a0 abstractC5996a0Mo13724F49 = abstractC5996a0Mo13730a10.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13744x53 = zMo13739s19 ? abstractC5996a0Mo13730a10 : abstractC5996a0Mo13730a10.mo13744x(abstractC5996a55);
                AbstractC5996a0 abstractC5996a0Mo13724F50 = abstractC5996a54.mo13730a(abstractC5996a53).mo13724F();
                if (!zMo13739s19) {
                    abstractC5996a0Mo13724F47 = abstractC5996a55.mo13724F();
                }
                return new C6011n(abstractC6005h18, abstractC5996a0Mo13724F49, abstractC5996a0Mo13724F50.mo13730a(abstractC5996a0Mo13730a10).mo13730a(abstractC5996a55).mo13744x(abstractC5996a0Mo13724F50).mo13730a(abstractC5996a0Mo13724F47).mo13730a(abstractC5996a0Mo13724F49).mo13730a(abstractC5996a0Mo13744x53), new AbstractC5996a0[]{abstractC5996a0Mo13744x53}, 17);
            default:
                if (m13813l()) {
                    return this;
                }
                long[] jArr = ((C7131w0) this.f26912b).f30381f;
                boolean zM21324b = AbstractC11937x7.m21324b(jArr);
                AbstractC6005h abstractC6005h19 = this.f26911a;
                if (zM21324b) {
                    return abstractC6005h19.mo13762m();
                }
                C7131w0 c7131w0 = (C7131w0) this.f26913c;
                C7131w0 c7131w1 = (C7131w0) this.f26914d[0];
                long[] jArr2 = new long[9];
                long[] jArr3 = new long[9];
                boolean zMo13739s20 = c7131w1.mo13739s();
                long[] jArr4 = c7131w1.f30381f;
                long[] jArrM15456w0 = zMo13739s20 ? null : AbstractC7088b.m15456w0(jArr4);
                long[] jArr5 = c7131w0.f30381f;
                if (jArrM15456w0 != null) {
                    AbstractC7088b.m15450u0(jArr5, jArrM15456w0, jArr2);
                    AbstractC7088b.m15406f1(jArr4, jArr3);
                    jArr5 = jArr2;
                    jArr4 = jArr3;
                }
                long[] jArr6 = new long[9];
                AbstractC7088b.m15406f1(c7131w0.f30381f, jArr6);
                AbstractC7088b.m15404f(jArr5, jArr4, jArr6);
                if (AbstractC11937x7.m21324b(jArr6)) {
                    return new C6011n(abstractC6005h19, new C7131w0(jArr6), C7137z0.f30395m, 18);
                }
                long[] jArr7 = new long[18];
                AbstractC7088b.m15447t0(jArr6, jArr5, jArr7);
                C7131w0 c7131w2 = new C7131w0(jArr2);
                AbstractC7088b.m15406f1(jArr6, jArr2);
                C7131w0 c7131w3 = new C7131w0(jArr6);
                if (jArrM15456w0 != null) {
                    AbstractC7088b.m15417j0(jArr6, jArr4, jArr6);
                }
                if (jArrM15456w0 != null) {
                    AbstractC7088b.m15450u0(jArr, jArrM15456w0, jArr3);
                    jArr = jArr3;
                }
                long[] jArr8 = new long[18];
                AbstractC7088b.m15379V(jArr, jArr8);
                AbstractC7088b.m15416j(jArr7, jArr8, jArr7);
                AbstractC7088b.m15335F0(jArr7, jArr3);
                AbstractC7088b.m15404f(jArr2, jArr6, jArr3);
                return new C6011n(abstractC6005h19, c7131w2, new C7131w0(jArr3), new AbstractC5996a0[]{c7131w3}, 18);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: z */
    public final AbstractC6013p mo13794z(AbstractC6013p abstractC6013p) {
        switch (this.f26908g) {
            case 0:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a0 = this.f26912b;
                    if (!abstractC5996a0.mo13740t()) {
                        AbstractC6005h abstractC6005h = this.f26911a;
                        if (abstractC6005h.f26895f == 6) {
                            AbstractC5996a0 abstractC5996a1 = abstractC6013p.f26912b;
                            AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26914d[0];
                            if (!abstractC5996a1.mo13740t() && abstractC5996a2.mo13739s()) {
                                AbstractC5996a0 abstractC5996a3 = this.f26914d[0];
                                AbstractC5996a0 abstractC5996a4 = abstractC6013p.f26913c;
                                AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0.mo13724F();
                                AbstractC5996a0 abstractC5996a5 = this.f26913c;
                                AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a5.mo13724F();
                                AbstractC5996a0 abstractC5996a0Mo13724F3 = abstractC5996a3.mo13724F();
                                AbstractC5996a0 abstractC5996a0Mo13730a = abstractC6005h.f26891b.mo13744x(abstractC5996a0Mo13724F3).mo13730a(abstractC5996a0Mo13724F2).mo13730a(abstractC5996a5.mo13744x(abstractC5996a3));
                                AbstractC5996a0 abstractC5996a0Mo13731b = abstractC5996a4.mo13731b();
                                AbstractC5996a0 abstractC5996a0Mo13746z = abstractC6005h.f26891b.mo13730a(abstractC5996a0Mo13731b).mo13744x(abstractC5996a0Mo13724F3).mo13730a(abstractC5996a0Mo13724F2).mo13746z(abstractC5996a0Mo13730a, abstractC5996a0Mo13724F, abstractC5996a0Mo13724F3);
                                AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a1.mo13744x(abstractC5996a0Mo13724F3);
                                AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13744x.mo13730a(abstractC5996a0Mo13730a).mo13724F();
                                if (abstractC5996a0Mo13724F4.mo13740t()) {
                                    return abstractC5996a0Mo13746z.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h.mo13762m();
                                }
                                if (abstractC5996a0Mo13746z.mo13740t()) {
                                    return new C6011n(abstractC6005h, abstractC5996a0Mo13746z, abstractC6005h.f26892c.mo13723E(), 0);
                                }
                                AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC5996a0Mo13746z.mo13724F().mo13744x(abstractC5996a0Mo13744x);
                                AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a0Mo13746z.mo13744x(abstractC5996a0Mo13724F4).mo13744x(abstractC5996a0Mo13724F3);
                                return new C6011n(abstractC6005h, abstractC5996a0Mo13744x2, abstractC5996a0Mo13746z.mo13730a(abstractC5996a0Mo13724F4).mo13724F().mo13746z(abstractC5996a0Mo13730a, abstractC5996a0Mo13731b, abstractC5996a0Mo13744x3), new AbstractC5996a0[]{abstractC5996a0Mo13744x3}, 0);
                            }
                        }
                        return mo13793y().mo13783a(abstractC6013p);
                    }
                }
                return abstractC6013p;
            case 1:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a6 = this.f26912b;
                    if (!abstractC5996a6.mo13740t()) {
                        AbstractC5996a0 abstractC5996a7 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j = abstractC6013p.m13811j();
                        if (abstractC5996a7.mo13740t() || !abstractC5996a0M13811j.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a8 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a9 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F5 = abstractC5996a6.mo13724F();
                        AbstractC5996a0 abstractC5996a10 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F6 = abstractC5996a10.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F7 = abstractC5996a8.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a10.mo13744x(abstractC5996a8);
                        AbstractC6005h abstractC6005h2 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC6005h2.f26891b.mo13744x(abstractC5996a0Mo13724F7).mo13730a(abstractC5996a0Mo13724F6).mo13730a(abstractC5996a0Mo13744x4);
                        AbstractC5996a0 abstractC5996a0Mo13731b2 = abstractC5996a9.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z2 = abstractC6005h2.f26891b.mo13730a(abstractC5996a0Mo13731b2).mo13744x(abstractC5996a0Mo13724F7).mo13730a(abstractC5996a0Mo13724F6).mo13746z(abstractC5996a0Mo13730a2, abstractC5996a0Mo13724F5, abstractC5996a0Mo13724F7);
                        AbstractC5996a0 abstractC5996a0Mo13744x5 = abstractC5996a7.mo13744x(abstractC5996a0Mo13724F7);
                        AbstractC5996a0 abstractC5996a0Mo13724F8 = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13730a2).mo13724F();
                        if (abstractC5996a0Mo13724F8.mo13740t()) {
                            return abstractC5996a0Mo13746z2.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h2.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z2.mo13740t()) {
                            return new C6011n(abstractC6005h2, abstractC5996a0Mo13746z2, abstractC6005h2.f26892c.mo13723E(), 1);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13746z2.mo13724F().mo13744x(abstractC5996a0Mo13744x5);
                        AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC5996a0Mo13746z2.mo13744x(abstractC5996a0Mo13724F8).mo13744x(abstractC5996a0Mo13724F7);
                        return new C6011n(abstractC6005h2, abstractC5996a0Mo13744x6, abstractC5996a0Mo13746z2.mo13730a(abstractC5996a0Mo13724F8).mo13724F().mo13746z(abstractC5996a0Mo13730a2, abstractC5996a0Mo13731b2, abstractC5996a0Mo13744x7), new AbstractC5996a0[]{abstractC5996a0Mo13744x7}, 1);
                    }
                }
                return abstractC6013p;
            case 2:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a11 = this.f26912b;
                    if (!abstractC5996a11.mo13740t()) {
                        AbstractC5996a0 abstractC5996a12 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j2 = abstractC6013p.m13811j();
                        if (abstractC5996a12.mo13740t() || !abstractC5996a0M13811j2.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a13 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a14 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F9 = abstractC5996a11.mo13724F();
                        AbstractC5996a0 abstractC5996a15 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F10 = abstractC5996a15.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F11 = abstractC5996a13.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a15.mo13744x(abstractC5996a13);
                        AbstractC6005h abstractC6005h3 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC6005h3.f26891b.mo13744x(abstractC5996a0Mo13724F11).mo13730a(abstractC5996a0Mo13724F10).mo13730a(abstractC5996a0Mo13744x8);
                        AbstractC5996a0 abstractC5996a0Mo13731b3 = abstractC5996a14.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z3 = abstractC6005h3.f26891b.mo13730a(abstractC5996a0Mo13731b3).mo13744x(abstractC5996a0Mo13724F11).mo13730a(abstractC5996a0Mo13724F10).mo13746z(abstractC5996a0Mo13730a3, abstractC5996a0Mo13724F9, abstractC5996a0Mo13724F11);
                        AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a12.mo13744x(abstractC5996a0Mo13724F11);
                        AbstractC5996a0 abstractC5996a0Mo13724F12 = abstractC5996a0Mo13744x9.mo13730a(abstractC5996a0Mo13730a3).mo13724F();
                        if (abstractC5996a0Mo13724F12.mo13740t()) {
                            return abstractC5996a0Mo13746z3.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h3.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z3.mo13740t()) {
                            return new C6011n(abstractC6005h3, abstractC5996a0Mo13746z3, abstractC6005h3.f26892c.mo13723E(), 2);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x10 = abstractC5996a0Mo13746z3.mo13724F().mo13744x(abstractC5996a0Mo13744x9);
                        AbstractC5996a0 abstractC5996a0Mo13744x11 = abstractC5996a0Mo13746z3.mo13744x(abstractC5996a0Mo13724F12).mo13744x(abstractC5996a0Mo13724F11);
                        return new C6011n(abstractC6005h3, abstractC5996a0Mo13744x10, abstractC5996a0Mo13746z3.mo13730a(abstractC5996a0Mo13724F12).mo13724F().mo13746z(abstractC5996a0Mo13730a3, abstractC5996a0Mo13731b3, abstractC5996a0Mo13744x11), new AbstractC5996a0[]{abstractC5996a0Mo13744x11}, 2);
                    }
                }
                return abstractC6013p;
            case 3:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a16 = this.f26912b;
                    if (!abstractC5996a16.mo13740t()) {
                        AbstractC5996a0 abstractC5996a17 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j3 = abstractC6013p.m13811j();
                        if (abstractC5996a17.mo13740t() || !abstractC5996a0M13811j3.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a18 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a19 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F13 = abstractC5996a16.mo13724F();
                        AbstractC5996a0 abstractC5996a20 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F14 = abstractC5996a20.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F15 = abstractC5996a18.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x12 = abstractC5996a20.mo13744x(abstractC5996a18);
                        AbstractC6005h abstractC6005h4 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC6005h4.f26891b.mo13744x(abstractC5996a0Mo13724F15).mo13730a(abstractC5996a0Mo13724F14).mo13730a(abstractC5996a0Mo13744x12);
                        AbstractC5996a0 abstractC5996a0Mo13731b4 = abstractC5996a19.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z4 = abstractC6005h4.f26891b.mo13730a(abstractC5996a0Mo13731b4).mo13744x(abstractC5996a0Mo13724F15).mo13730a(abstractC5996a0Mo13724F14).mo13746z(abstractC5996a0Mo13730a4, abstractC5996a0Mo13724F13, abstractC5996a0Mo13724F15);
                        AbstractC5996a0 abstractC5996a0Mo13744x13 = abstractC5996a17.mo13744x(abstractC5996a0Mo13724F15);
                        AbstractC5996a0 abstractC5996a0Mo13724F16 = abstractC5996a0Mo13744x13.mo13730a(abstractC5996a0Mo13730a4).mo13724F();
                        if (abstractC5996a0Mo13724F16.mo13740t()) {
                            return abstractC5996a0Mo13746z4.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h4.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z4.mo13740t()) {
                            return new C6011n(abstractC6005h4, abstractC5996a0Mo13746z4, abstractC6005h4.f26892c.mo13723E(), 3);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x14 = abstractC5996a0Mo13746z4.mo13724F().mo13744x(abstractC5996a0Mo13744x13);
                        AbstractC5996a0 abstractC5996a0Mo13744x15 = abstractC5996a0Mo13746z4.mo13744x(abstractC5996a0Mo13724F16).mo13744x(abstractC5996a0Mo13724F15);
                        return new C6011n(abstractC6005h4, abstractC5996a0Mo13744x14, abstractC5996a0Mo13746z4.mo13730a(abstractC5996a0Mo13724F16).mo13724F().mo13746z(abstractC5996a0Mo13730a4, abstractC5996a0Mo13731b4, abstractC5996a0Mo13744x15), new AbstractC5996a0[]{abstractC5996a0Mo13744x15}, 3);
                    }
                }
                return abstractC6013p;
            case 4:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a21 = this.f26912b;
                    if (!abstractC5996a21.mo13740t()) {
                        AbstractC5996a0 abstractC5996a22 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j4 = abstractC6013p.m13811j();
                        if (abstractC5996a22.mo13740t() || !abstractC5996a0M13811j4.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a23 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a24 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F17 = abstractC5996a21.mo13724F();
                        AbstractC5996a0 abstractC5996a25 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F18 = abstractC5996a25.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F19 = abstractC5996a23.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x16 = abstractC5996a25.mo13744x(abstractC5996a23);
                        AbstractC6005h abstractC6005h5 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC6005h5.f26891b.mo13744x(abstractC5996a0Mo13724F19).mo13730a(abstractC5996a0Mo13724F18).mo13730a(abstractC5996a0Mo13744x16);
                        AbstractC5996a0 abstractC5996a0Mo13731b5 = abstractC5996a24.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z5 = abstractC6005h5.f26891b.mo13730a(abstractC5996a0Mo13731b5).mo13744x(abstractC5996a0Mo13724F19).mo13730a(abstractC5996a0Mo13724F18).mo13746z(abstractC5996a0Mo13730a5, abstractC5996a0Mo13724F17, abstractC5996a0Mo13724F19);
                        AbstractC5996a0 abstractC5996a0Mo13744x17 = abstractC5996a22.mo13744x(abstractC5996a0Mo13724F19);
                        AbstractC5996a0 abstractC5996a0Mo13724F20 = abstractC5996a0Mo13744x17.mo13730a(abstractC5996a0Mo13730a5).mo13724F();
                        if (abstractC5996a0Mo13724F20.mo13740t()) {
                            return abstractC5996a0Mo13746z5.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h5.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z5.mo13740t()) {
                            return new C6011n(abstractC6005h5, abstractC5996a0Mo13746z5, abstractC6005h5.f26892c.mo13723E(), 4);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x18 = abstractC5996a0Mo13746z5.mo13724F().mo13744x(abstractC5996a0Mo13744x17);
                        AbstractC5996a0 abstractC5996a0Mo13744x19 = abstractC5996a0Mo13746z5.mo13744x(abstractC5996a0Mo13724F20).mo13744x(abstractC5996a0Mo13724F19);
                        return new C6011n(abstractC6005h5, abstractC5996a0Mo13744x18, abstractC5996a0Mo13746z5.mo13730a(abstractC5996a0Mo13724F20).mo13724F().mo13746z(abstractC5996a0Mo13730a5, abstractC5996a0Mo13731b5, abstractC5996a0Mo13744x19), new AbstractC5996a0[]{abstractC5996a0Mo13744x19}, 4);
                    }
                }
                return abstractC6013p;
            case 5:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a26 = this.f26912b;
                    if (!abstractC5996a26.mo13740t()) {
                        AbstractC5996a0 abstractC5996a27 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j5 = abstractC6013p.m13811j();
                        if (abstractC5996a27.mo13740t() || !abstractC5996a0M13811j5.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a28 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a29 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F21 = abstractC5996a26.mo13724F();
                        AbstractC5996a0 abstractC5996a30 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F22 = abstractC5996a30.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F23 = abstractC5996a28.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a6 = abstractC5996a0Mo13724F23.mo13730a(abstractC5996a0Mo13724F22).mo13730a(abstractC5996a30.mo13744x(abstractC5996a28));
                        AbstractC5996a0 abstractC5996a0Mo13746z6 = abstractC5996a29.mo13744x(abstractC5996a0Mo13724F23).mo13730a(abstractC5996a0Mo13724F22).mo13746z(abstractC5996a0Mo13730a6, abstractC5996a0Mo13724F21, abstractC5996a0Mo13724F23);
                        AbstractC5996a0 abstractC5996a0Mo13744x20 = abstractC5996a27.mo13744x(abstractC5996a0Mo13724F23);
                        AbstractC5996a0 abstractC5996a0Mo13724F24 = abstractC5996a0Mo13744x20.mo13730a(abstractC5996a0Mo13730a6).mo13724F();
                        boolean zMo13740t = abstractC5996a0Mo13724F24.mo13740t();
                        AbstractC6005h abstractC6005h6 = this.f26911a;
                        boolean zMo13740t2 = abstractC5996a0Mo13746z6.mo13740t();
                        if (zMo13740t) {
                            return zMo13740t2 ? abstractC6013p.mo13793y() : abstractC6005h6.mo13762m();
                        }
                        if (zMo13740t2) {
                            return new C6011n(abstractC6005h6, abstractC5996a0Mo13746z6, abstractC6005h6.f26892c, 5);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x21 = abstractC5996a0Mo13746z6.mo13724F().mo13744x(abstractC5996a0Mo13744x20);
                        AbstractC5996a0 abstractC5996a0Mo13744x22 = abstractC5996a0Mo13746z6.mo13744x(abstractC5996a0Mo13724F24).mo13744x(abstractC5996a0Mo13724F23);
                        return new C6011n(abstractC6005h6, abstractC5996a0Mo13744x21, abstractC5996a0Mo13746z6.mo13730a(abstractC5996a0Mo13724F24).mo13724F().mo13746z(abstractC5996a0Mo13730a6, abstractC5996a29.mo13731b(), abstractC5996a0Mo13744x22), new AbstractC5996a0[]{abstractC5996a0Mo13744x22}, 5);
                    }
                }
                return abstractC6013p;
            case 6:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a31 = this.f26912b;
                    if (!abstractC5996a31.mo13740t()) {
                        AbstractC5996a0 abstractC5996a32 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j6 = abstractC6013p.m13811j();
                        if (abstractC5996a32.mo13740t() || !abstractC5996a0M13811j6.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a33 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a34 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F25 = abstractC5996a31.mo13724F();
                        AbstractC5996a0 abstractC5996a35 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F26 = abstractC5996a35.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F27 = abstractC5996a33.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x23 = abstractC5996a35.mo13744x(abstractC5996a33);
                        AbstractC6005h abstractC6005h7 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a7 = abstractC6005h7.f26891b.mo13744x(abstractC5996a0Mo13724F27).mo13730a(abstractC5996a0Mo13724F26).mo13730a(abstractC5996a0Mo13744x23);
                        AbstractC5996a0 abstractC5996a0Mo13731b6 = abstractC5996a34.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z7 = abstractC6005h7.f26891b.mo13730a(abstractC5996a0Mo13731b6).mo13744x(abstractC5996a0Mo13724F27).mo13730a(abstractC5996a0Mo13724F26).mo13746z(abstractC5996a0Mo13730a7, abstractC5996a0Mo13724F25, abstractC5996a0Mo13724F27);
                        AbstractC5996a0 abstractC5996a0Mo13744x24 = abstractC5996a32.mo13744x(abstractC5996a0Mo13724F27);
                        AbstractC5996a0 abstractC5996a0Mo13724F28 = abstractC5996a0Mo13744x24.mo13730a(abstractC5996a0Mo13730a7).mo13724F();
                        if (abstractC5996a0Mo13724F28.mo13740t()) {
                            return abstractC5996a0Mo13746z7.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h7.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z7.mo13740t()) {
                            return new C6011n(abstractC6005h7, abstractC5996a0Mo13746z7, abstractC6005h7.f26892c.mo13723E(), 6);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x25 = abstractC5996a0Mo13746z7.mo13724F().mo13744x(abstractC5996a0Mo13744x24);
                        AbstractC5996a0 abstractC5996a0Mo13744x26 = abstractC5996a0Mo13746z7.mo13744x(abstractC5996a0Mo13724F28).mo13744x(abstractC5996a0Mo13724F27);
                        return new C6011n(abstractC6005h7, abstractC5996a0Mo13744x25, abstractC5996a0Mo13746z7.mo13730a(abstractC5996a0Mo13724F28).mo13724F().mo13746z(abstractC5996a0Mo13730a7, abstractC5996a0Mo13731b6, abstractC5996a0Mo13744x26), new AbstractC5996a0[]{abstractC5996a0Mo13744x26}, 6);
                    }
                }
                return abstractC6013p;
            case 7:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a36 = this.f26912b;
                    if (!abstractC5996a36.mo13740t()) {
                        AbstractC5996a0 abstractC5996a37 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j7 = abstractC6013p.m13811j();
                        if (abstractC5996a37.mo13740t() || !abstractC5996a0M13811j7.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a38 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a39 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F29 = abstractC5996a36.mo13724F();
                        AbstractC5996a0 abstractC5996a40 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F30 = abstractC5996a40.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F31 = abstractC5996a38.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a8 = abstractC5996a0Mo13724F31.mo13730a(abstractC5996a0Mo13724F30).mo13730a(abstractC5996a40.mo13744x(abstractC5996a38));
                        AbstractC5996a0 abstractC5996a0Mo13746z8 = abstractC5996a39.mo13744x(abstractC5996a0Mo13724F31).mo13730a(abstractC5996a0Mo13724F30).mo13746z(abstractC5996a0Mo13730a8, abstractC5996a0Mo13724F29, abstractC5996a0Mo13724F31);
                        AbstractC5996a0 abstractC5996a0Mo13744x27 = abstractC5996a37.mo13744x(abstractC5996a0Mo13724F31);
                        AbstractC5996a0 abstractC5996a0Mo13724F32 = abstractC5996a0Mo13744x27.mo13730a(abstractC5996a0Mo13730a8).mo13724F();
                        boolean zMo13740t3 = abstractC5996a0Mo13724F32.mo13740t();
                        AbstractC6005h abstractC6005h8 = this.f26911a;
                        boolean zMo13740t4 = abstractC5996a0Mo13746z8.mo13740t();
                        if (zMo13740t3) {
                            return zMo13740t4 ? abstractC6013p.mo13793y() : abstractC6005h8.mo13762m();
                        }
                        if (zMo13740t4) {
                            return new C6011n(abstractC6005h8, abstractC5996a0Mo13746z8, abstractC6005h8.f26892c.mo13723E(), 7);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x28 = abstractC5996a0Mo13746z8.mo13724F().mo13744x(abstractC5996a0Mo13744x27);
                        AbstractC5996a0 abstractC5996a0Mo13744x29 = abstractC5996a0Mo13746z8.mo13744x(abstractC5996a0Mo13724F32).mo13744x(abstractC5996a0Mo13724F31);
                        return new C6011n(abstractC6005h8, abstractC5996a0Mo13744x28, abstractC5996a0Mo13746z8.mo13730a(abstractC5996a0Mo13724F32).mo13724F().mo13746z(abstractC5996a0Mo13730a8, abstractC5996a39.mo13731b(), abstractC5996a0Mo13744x29), new AbstractC5996a0[]{abstractC5996a0Mo13744x29}, 7);
                    }
                }
                return abstractC6013p;
            case 8:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a41 = this.f26912b;
                    if (!abstractC5996a41.mo13740t()) {
                        AbstractC5996a0 abstractC5996a42 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j8 = abstractC6013p.m13811j();
                        if (abstractC5996a42.mo13740t() || !abstractC5996a0M13811j8.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a43 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a44 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F33 = abstractC5996a41.mo13724F();
                        AbstractC5996a0 abstractC5996a45 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F34 = abstractC5996a45.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F35 = abstractC5996a43.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x30 = abstractC5996a45.mo13744x(abstractC5996a43);
                        AbstractC6005h abstractC6005h9 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a9 = abstractC6005h9.f26891b.mo13744x(abstractC5996a0Mo13724F35).mo13730a(abstractC5996a0Mo13724F34).mo13730a(abstractC5996a0Mo13744x30);
                        AbstractC5996a0 abstractC5996a0Mo13731b7 = abstractC5996a44.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z9 = abstractC6005h9.f26891b.mo13730a(abstractC5996a0Mo13731b7).mo13744x(abstractC5996a0Mo13724F35).mo13730a(abstractC5996a0Mo13724F34).mo13746z(abstractC5996a0Mo13730a9, abstractC5996a0Mo13724F33, abstractC5996a0Mo13724F35);
                        AbstractC5996a0 abstractC5996a0Mo13744x31 = abstractC5996a42.mo13744x(abstractC5996a0Mo13724F35);
                        AbstractC5996a0 abstractC5996a0Mo13724F36 = abstractC5996a0Mo13744x31.mo13730a(abstractC5996a0Mo13730a9).mo13724F();
                        if (abstractC5996a0Mo13724F36.mo13740t()) {
                            return abstractC5996a0Mo13746z9.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h9.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z9.mo13740t()) {
                            return new C6011n(abstractC6005h9, abstractC5996a0Mo13746z9, abstractC6005h9.f26892c.mo13723E(), 8);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x32 = abstractC5996a0Mo13746z9.mo13724F().mo13744x(abstractC5996a0Mo13744x31);
                        AbstractC5996a0 abstractC5996a0Mo13744x33 = abstractC5996a0Mo13746z9.mo13744x(abstractC5996a0Mo13724F36).mo13744x(abstractC5996a0Mo13724F35);
                        return new C6011n(abstractC6005h9, abstractC5996a0Mo13744x32, abstractC5996a0Mo13746z9.mo13730a(abstractC5996a0Mo13724F36).mo13724F().mo13746z(abstractC5996a0Mo13730a9, abstractC5996a0Mo13731b7, abstractC5996a0Mo13744x33), new AbstractC5996a0[]{abstractC5996a0Mo13744x33}, 8);
                    }
                }
                return abstractC6013p;
            case 9:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a46 = this.f26912b;
                    if (!abstractC5996a46.mo13740t()) {
                        AbstractC5996a0 abstractC5996a47 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j9 = abstractC6013p.m13811j();
                        if (abstractC5996a47.mo13740t() || !abstractC5996a0M13811j9.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a48 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a49 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F37 = abstractC5996a46.mo13724F();
                        AbstractC5996a0 abstractC5996a50 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F38 = abstractC5996a50.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F39 = abstractC5996a48.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x34 = abstractC5996a50.mo13744x(abstractC5996a48);
                        AbstractC6005h abstractC6005h10 = this.f26911a;
                        AbstractC5996a0 abstractC5996a0Mo13730a10 = abstractC6005h10.f26891b.mo13744x(abstractC5996a0Mo13724F39).mo13730a(abstractC5996a0Mo13724F38).mo13730a(abstractC5996a0Mo13744x34);
                        AbstractC5996a0 abstractC5996a0Mo13731b8 = abstractC5996a49.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z10 = abstractC6005h10.f26891b.mo13730a(abstractC5996a0Mo13731b8).mo13744x(abstractC5996a0Mo13724F39).mo13730a(abstractC5996a0Mo13724F38).mo13746z(abstractC5996a0Mo13730a10, abstractC5996a0Mo13724F37, abstractC5996a0Mo13724F39);
                        AbstractC5996a0 abstractC5996a0Mo13744x35 = abstractC5996a47.mo13744x(abstractC5996a0Mo13724F39);
                        AbstractC5996a0 abstractC5996a0Mo13724F40 = abstractC5996a0Mo13744x35.mo13730a(abstractC5996a0Mo13730a10).mo13724F();
                        if (abstractC5996a0Mo13724F40.mo13740t()) {
                            return abstractC5996a0Mo13746z10.mo13740t() ? abstractC6013p.mo13793y() : abstractC6005h10.mo13762m();
                        }
                        if (abstractC5996a0Mo13746z10.mo13740t()) {
                            return new C6011n(abstractC6005h10, abstractC5996a0Mo13746z10, abstractC6005h10.f26892c.mo13723E(), 9);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x36 = abstractC5996a0Mo13746z10.mo13724F().mo13744x(abstractC5996a0Mo13744x35);
                        AbstractC5996a0 abstractC5996a0Mo13744x37 = abstractC5996a0Mo13746z10.mo13744x(abstractC5996a0Mo13724F40).mo13744x(abstractC5996a0Mo13724F39);
                        return new C6011n(abstractC6005h10, abstractC5996a0Mo13744x36, abstractC5996a0Mo13746z10.mo13730a(abstractC5996a0Mo13724F40).mo13724F().mo13746z(abstractC5996a0Mo13730a10, abstractC5996a0Mo13731b8, abstractC5996a0Mo13744x37), new AbstractC5996a0[]{abstractC5996a0Mo13744x37}, 9);
                    }
                }
                return abstractC6013p;
            case 10:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a51 = this.f26912b;
                    if (!abstractC5996a51.mo13740t()) {
                        AbstractC5996a0 abstractC5996a52 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j10 = abstractC6013p.m13811j();
                        if (abstractC5996a52.mo13740t() || !abstractC5996a0M13811j10.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a53 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a54 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F41 = abstractC5996a51.mo13724F();
                        AbstractC5996a0 abstractC5996a55 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F42 = abstractC5996a55.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F43 = abstractC5996a53.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a11 = abstractC5996a0Mo13724F42.mo13730a(abstractC5996a55.mo13744x(abstractC5996a53));
                        AbstractC5996a0 abstractC5996a0Mo13731b9 = abstractC5996a54.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z11 = abstractC5996a0Mo13731b9.mo13744x(abstractC5996a0Mo13724F43).mo13730a(abstractC5996a0Mo13724F42).mo13746z(abstractC5996a0Mo13730a11, abstractC5996a0Mo13724F41, abstractC5996a0Mo13724F43);
                        AbstractC5996a0 abstractC5996a0Mo13744x38 = abstractC5996a52.mo13744x(abstractC5996a0Mo13724F43);
                        AbstractC5996a0 abstractC5996a0Mo13724F44 = abstractC5996a0Mo13744x38.mo13730a(abstractC5996a0Mo13730a11).mo13724F();
                        boolean zMo13740t5 = abstractC5996a0Mo13724F44.mo13740t();
                        AbstractC6005h abstractC6005h11 = this.f26911a;
                        boolean zMo13740t6 = abstractC5996a0Mo13746z11.mo13740t();
                        if (zMo13740t5) {
                            return zMo13740t6 ? abstractC6013p.mo13793y() : abstractC6005h11.mo13762m();
                        }
                        if (zMo13740t6) {
                            return new C6011n(abstractC6005h11, abstractC5996a0Mo13746z11, abstractC6005h11.f26892c, 10);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x39 = abstractC5996a0Mo13746z11.mo13724F().mo13744x(abstractC5996a0Mo13744x38);
                        AbstractC5996a0 abstractC5996a0Mo13744x40 = abstractC5996a0Mo13746z11.mo13744x(abstractC5996a0Mo13724F44).mo13744x(abstractC5996a0Mo13724F43);
                        return new C6011n(abstractC6005h11, abstractC5996a0Mo13744x39, abstractC5996a0Mo13746z11.mo13730a(abstractC5996a0Mo13724F44).mo13724F().mo13746z(abstractC5996a0Mo13730a11, abstractC5996a0Mo13731b9, abstractC5996a0Mo13744x40), new AbstractC5996a0[]{abstractC5996a0Mo13744x40}, 10);
                    }
                }
                return abstractC6013p;
            case 11:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a56 = this.f26912b;
                    if (!abstractC5996a56.mo13740t()) {
                        AbstractC5996a0 abstractC5996a57 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j11 = abstractC6013p.m13811j();
                        if (abstractC5996a57.mo13740t() || !abstractC5996a0M13811j11.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a58 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a59 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F45 = abstractC5996a56.mo13724F();
                        AbstractC5996a0 abstractC5996a60 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F46 = abstractC5996a60.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F47 = abstractC5996a58.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a12 = abstractC5996a0Mo13724F47.mo13730a(abstractC5996a0Mo13724F46).mo13730a(abstractC5996a60.mo13744x(abstractC5996a58));
                        AbstractC5996a0 abstractC5996a0Mo13746z12 = abstractC5996a59.mo13744x(abstractC5996a0Mo13724F47).mo13730a(abstractC5996a0Mo13724F46).mo13746z(abstractC5996a0Mo13730a12, abstractC5996a0Mo13724F45, abstractC5996a0Mo13724F47);
                        AbstractC5996a0 abstractC5996a0Mo13744x41 = abstractC5996a57.mo13744x(abstractC5996a0Mo13724F47);
                        AbstractC5996a0 abstractC5996a0Mo13724F48 = abstractC5996a0Mo13744x41.mo13730a(abstractC5996a0Mo13730a12).mo13724F();
                        boolean zMo13740t7 = abstractC5996a0Mo13724F48.mo13740t();
                        AbstractC6005h abstractC6005h12 = this.f26911a;
                        boolean zMo13740t8 = abstractC5996a0Mo13746z12.mo13740t();
                        if (zMo13740t7) {
                            return zMo13740t8 ? abstractC6013p.mo13793y() : abstractC6005h12.mo13762m();
                        }
                        if (zMo13740t8) {
                            return new C6011n(abstractC6005h12, abstractC5996a0Mo13746z12, abstractC6005h12.f26892c.mo13723E(), 11);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x42 = abstractC5996a0Mo13746z12.mo13724F().mo13744x(abstractC5996a0Mo13744x41);
                        AbstractC5996a0 abstractC5996a0Mo13744x43 = abstractC5996a0Mo13746z12.mo13744x(abstractC5996a0Mo13724F48).mo13744x(abstractC5996a0Mo13724F47);
                        return new C6011n(abstractC6005h12, abstractC5996a0Mo13744x42, abstractC5996a0Mo13746z12.mo13730a(abstractC5996a0Mo13724F48).mo13724F().mo13746z(abstractC5996a0Mo13730a12, abstractC5996a59.mo13731b(), abstractC5996a0Mo13744x43), new AbstractC5996a0[]{abstractC5996a0Mo13744x43}, 11);
                    }
                }
                return abstractC6013p;
            case 12:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a61 = this.f26912b;
                    if (!abstractC5996a61.mo13740t()) {
                        AbstractC5996a0 abstractC5996a62 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j12 = abstractC6013p.m13811j();
                        if (abstractC5996a62.mo13740t() || !abstractC5996a0M13811j12.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a63 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a64 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F49 = abstractC5996a61.mo13724F();
                        AbstractC5996a0 abstractC5996a65 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F50 = abstractC5996a65.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F51 = abstractC5996a63.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a13 = abstractC5996a0Mo13724F50.mo13730a(abstractC5996a65.mo13744x(abstractC5996a63));
                        AbstractC5996a0 abstractC5996a0Mo13731b10 = abstractC5996a64.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z13 = abstractC5996a0Mo13731b10.mo13744x(abstractC5996a0Mo13724F51).mo13730a(abstractC5996a0Mo13724F50).mo13746z(abstractC5996a0Mo13730a13, abstractC5996a0Mo13724F49, abstractC5996a0Mo13724F51);
                        AbstractC5996a0 abstractC5996a0Mo13744x44 = abstractC5996a62.mo13744x(abstractC5996a0Mo13724F51);
                        AbstractC5996a0 abstractC5996a0Mo13724F52 = abstractC5996a0Mo13744x44.mo13730a(abstractC5996a0Mo13730a13).mo13724F();
                        boolean zMo13740t9 = abstractC5996a0Mo13724F52.mo13740t();
                        AbstractC6005h abstractC6005h13 = this.f26911a;
                        boolean zMo13740t10 = abstractC5996a0Mo13746z13.mo13740t();
                        if (zMo13740t9) {
                            return zMo13740t10 ? abstractC6013p.mo13793y() : abstractC6005h13.mo13762m();
                        }
                        if (zMo13740t10) {
                            return new C6011n(abstractC6005h13, abstractC5996a0Mo13746z13, abstractC6005h13.f26892c, 12);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x45 = abstractC5996a0Mo13746z13.mo13724F().mo13744x(abstractC5996a0Mo13744x44);
                        AbstractC5996a0 abstractC5996a0Mo13744x46 = abstractC5996a0Mo13746z13.mo13744x(abstractC5996a0Mo13724F52).mo13744x(abstractC5996a0Mo13724F51);
                        return new C6011n(abstractC6005h13, abstractC5996a0Mo13744x45, abstractC5996a0Mo13746z13.mo13730a(abstractC5996a0Mo13724F52).mo13724F().mo13746z(abstractC5996a0Mo13730a13, abstractC5996a0Mo13731b10, abstractC5996a0Mo13744x46), new AbstractC5996a0[]{abstractC5996a0Mo13744x46}, 12);
                    }
                }
                return abstractC6013p;
            case 13:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a66 = this.f26912b;
                    if (!abstractC5996a66.mo13740t()) {
                        AbstractC5996a0 abstractC5996a67 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j13 = abstractC6013p.m13811j();
                        if (abstractC5996a67.mo13740t() || !abstractC5996a0M13811j13.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a68 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a69 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F53 = abstractC5996a66.mo13724F();
                        AbstractC5996a0 abstractC5996a70 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F54 = abstractC5996a70.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F55 = abstractC5996a68.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a14 = abstractC5996a0Mo13724F54.mo13730a(abstractC5996a70.mo13744x(abstractC5996a68));
                        AbstractC5996a0 abstractC5996a0Mo13731b11 = abstractC5996a69.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z14 = abstractC5996a0Mo13731b11.mo13744x(abstractC5996a0Mo13724F55).mo13730a(abstractC5996a0Mo13724F54).mo13746z(abstractC5996a0Mo13730a14, abstractC5996a0Mo13724F53, abstractC5996a0Mo13724F55);
                        AbstractC5996a0 abstractC5996a0Mo13744x47 = abstractC5996a67.mo13744x(abstractC5996a0Mo13724F55);
                        AbstractC5996a0 abstractC5996a0Mo13724F56 = abstractC5996a0Mo13744x47.mo13730a(abstractC5996a0Mo13730a14).mo13724F();
                        boolean zMo13740t11 = abstractC5996a0Mo13724F56.mo13740t();
                        AbstractC6005h abstractC6005h14 = this.f26911a;
                        boolean zMo13740t12 = abstractC5996a0Mo13746z14.mo13740t();
                        if (zMo13740t11) {
                            return zMo13740t12 ? abstractC6013p.mo13793y() : abstractC6005h14.mo13762m();
                        }
                        if (zMo13740t12) {
                            return new C6011n(abstractC6005h14, abstractC5996a0Mo13746z14, abstractC6005h14.f26892c, 13);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x48 = abstractC5996a0Mo13746z14.mo13724F().mo13744x(abstractC5996a0Mo13744x47);
                        AbstractC5996a0 abstractC5996a0Mo13744x49 = abstractC5996a0Mo13746z14.mo13744x(abstractC5996a0Mo13724F56).mo13744x(abstractC5996a0Mo13724F55);
                        return new C6011n(abstractC6005h14, abstractC5996a0Mo13744x48, abstractC5996a0Mo13746z14.mo13730a(abstractC5996a0Mo13724F56).mo13724F().mo13746z(abstractC5996a0Mo13730a14, abstractC5996a0Mo13731b11, abstractC5996a0Mo13744x49), new AbstractC5996a0[]{abstractC5996a0Mo13744x49}, 13);
                    }
                }
                return abstractC6013p;
            case 14:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a71 = this.f26912b;
                    if (!abstractC5996a71.mo13740t()) {
                        AbstractC5996a0 abstractC5996a72 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j14 = abstractC6013p.m13811j();
                        if (abstractC5996a72.mo13740t() || !abstractC5996a0M13811j14.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a73 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a74 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F57 = abstractC5996a71.mo13724F();
                        AbstractC5996a0 abstractC5996a75 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F58 = abstractC5996a75.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F59 = abstractC5996a73.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a15 = abstractC5996a0Mo13724F59.mo13730a(abstractC5996a0Mo13724F58).mo13730a(abstractC5996a75.mo13744x(abstractC5996a73));
                        AbstractC5996a0 abstractC5996a0Mo13746z15 = abstractC5996a74.mo13744x(abstractC5996a0Mo13724F59).mo13730a(abstractC5996a0Mo13724F58).mo13746z(abstractC5996a0Mo13730a15, abstractC5996a0Mo13724F57, abstractC5996a0Mo13724F59);
                        AbstractC5996a0 abstractC5996a0Mo13744x50 = abstractC5996a72.mo13744x(abstractC5996a0Mo13724F59);
                        AbstractC5996a0 abstractC5996a0Mo13724F60 = abstractC5996a0Mo13744x50.mo13730a(abstractC5996a0Mo13730a15).mo13724F();
                        boolean zMo13740t13 = abstractC5996a0Mo13724F60.mo13740t();
                        AbstractC6005h abstractC6005h15 = this.f26911a;
                        boolean zMo13740t14 = abstractC5996a0Mo13746z15.mo13740t();
                        if (zMo13740t13) {
                            return zMo13740t14 ? abstractC6013p.mo13793y() : abstractC6005h15.mo13762m();
                        }
                        if (zMo13740t14) {
                            return new C6011n(abstractC6005h15, abstractC5996a0Mo13746z15, abstractC6005h15.f26892c.mo13723E(), 14);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x51 = abstractC5996a0Mo13746z15.mo13724F().mo13744x(abstractC5996a0Mo13744x50);
                        AbstractC5996a0 abstractC5996a0Mo13744x52 = abstractC5996a0Mo13746z15.mo13744x(abstractC5996a0Mo13724F60).mo13744x(abstractC5996a0Mo13724F59);
                        return new C6011n(abstractC6005h15, abstractC5996a0Mo13744x51, abstractC5996a0Mo13746z15.mo13730a(abstractC5996a0Mo13724F60).mo13724F().mo13746z(abstractC5996a0Mo13730a15, abstractC5996a74.mo13731b(), abstractC5996a0Mo13744x52), new AbstractC5996a0[]{abstractC5996a0Mo13744x52}, 14);
                    }
                }
                return abstractC6013p;
            case 15:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a76 = this.f26912b;
                    if (!abstractC5996a76.mo13740t()) {
                        AbstractC5996a0 abstractC5996a77 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j15 = abstractC6013p.m13811j();
                        if (abstractC5996a77.mo13740t() || !abstractC5996a0M13811j15.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a78 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a79 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F61 = abstractC5996a76.mo13724F();
                        AbstractC5996a0 abstractC5996a80 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F62 = abstractC5996a80.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F63 = abstractC5996a78.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a16 = abstractC5996a0Mo13724F62.mo13730a(abstractC5996a80.mo13744x(abstractC5996a78));
                        AbstractC5996a0 abstractC5996a0Mo13731b12 = abstractC5996a79.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z16 = abstractC5996a0Mo13731b12.mo13744x(abstractC5996a0Mo13724F63).mo13730a(abstractC5996a0Mo13724F62).mo13746z(abstractC5996a0Mo13730a16, abstractC5996a0Mo13724F61, abstractC5996a0Mo13724F63);
                        AbstractC5996a0 abstractC5996a0Mo13744x53 = abstractC5996a77.mo13744x(abstractC5996a0Mo13724F63);
                        AbstractC5996a0 abstractC5996a0Mo13724F64 = abstractC5996a0Mo13744x53.mo13730a(abstractC5996a0Mo13730a16).mo13724F();
                        boolean zMo13740t15 = abstractC5996a0Mo13724F64.mo13740t();
                        AbstractC6005h abstractC6005h16 = this.f26911a;
                        boolean zMo13740t16 = abstractC5996a0Mo13746z16.mo13740t();
                        if (zMo13740t15) {
                            return zMo13740t16 ? abstractC6013p.mo13793y() : abstractC6005h16.mo13762m();
                        }
                        if (zMo13740t16) {
                            return new C6011n(abstractC6005h16, abstractC5996a0Mo13746z16, abstractC6005h16.f26892c, 15);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x54 = abstractC5996a0Mo13746z16.mo13724F().mo13744x(abstractC5996a0Mo13744x53);
                        AbstractC5996a0 abstractC5996a0Mo13744x55 = abstractC5996a0Mo13746z16.mo13744x(abstractC5996a0Mo13724F64).mo13744x(abstractC5996a0Mo13724F63);
                        return new C6011n(abstractC6005h16, abstractC5996a0Mo13744x54, abstractC5996a0Mo13746z16.mo13730a(abstractC5996a0Mo13724F64).mo13724F().mo13746z(abstractC5996a0Mo13730a16, abstractC5996a0Mo13731b12, abstractC5996a0Mo13744x55), new AbstractC5996a0[]{abstractC5996a0Mo13744x55}, 15);
                    }
                }
                return abstractC6013p;
            case 16:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a81 = this.f26912b;
                    if (!abstractC5996a81.mo13740t()) {
                        AbstractC5996a0 abstractC5996a82 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j16 = abstractC6013p.m13811j();
                        if (abstractC5996a82.mo13740t() || !abstractC5996a0M13811j16.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a83 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a84 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F65 = abstractC5996a81.mo13724F();
                        AbstractC5996a0 abstractC5996a85 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F66 = abstractC5996a85.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F67 = abstractC5996a83.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a17 = abstractC5996a0Mo13724F67.mo13730a(abstractC5996a0Mo13724F66).mo13730a(abstractC5996a85.mo13744x(abstractC5996a83));
                        AbstractC5996a0 abstractC5996a0Mo13746z17 = abstractC5996a84.mo13744x(abstractC5996a0Mo13724F67).mo13730a(abstractC5996a0Mo13724F66).mo13746z(abstractC5996a0Mo13730a17, abstractC5996a0Mo13724F65, abstractC5996a0Mo13724F67);
                        AbstractC5996a0 abstractC5996a0Mo13744x56 = abstractC5996a82.mo13744x(abstractC5996a0Mo13724F67);
                        AbstractC5996a0 abstractC5996a0Mo13724F68 = abstractC5996a0Mo13744x56.mo13730a(abstractC5996a0Mo13730a17).mo13724F();
                        boolean zMo13740t17 = abstractC5996a0Mo13724F68.mo13740t();
                        AbstractC6005h abstractC6005h17 = this.f26911a;
                        boolean zMo13740t18 = abstractC5996a0Mo13746z17.mo13740t();
                        if (zMo13740t17) {
                            return zMo13740t18 ? abstractC6013p.mo13793y() : abstractC6005h17.mo13762m();
                        }
                        if (zMo13740t18) {
                            return new C6011n(abstractC6005h17, abstractC5996a0Mo13746z17, abstractC6005h17.f26892c.mo13723E(), 16);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x57 = abstractC5996a0Mo13746z17.mo13724F().mo13744x(abstractC5996a0Mo13744x56);
                        AbstractC5996a0 abstractC5996a0Mo13744x58 = abstractC5996a0Mo13746z17.mo13744x(abstractC5996a0Mo13724F68).mo13744x(abstractC5996a0Mo13724F67);
                        return new C6011n(abstractC6005h17, abstractC5996a0Mo13744x57, abstractC5996a0Mo13746z17.mo13730a(abstractC5996a0Mo13724F68).mo13724F().mo13746z(abstractC5996a0Mo13730a17, abstractC5996a84.mo13731b(), abstractC5996a0Mo13744x58), new AbstractC5996a0[]{abstractC5996a0Mo13744x58}, 16);
                    }
                }
                return abstractC6013p;
            case 17:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a86 = this.f26912b;
                    if (!abstractC5996a86.mo13740t()) {
                        AbstractC5996a0 abstractC5996a87 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a0M13811j17 = abstractC6013p.m13811j();
                        if (abstractC5996a87.mo13740t() || !abstractC5996a0M13811j17.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a88 = this.f26914d[0];
                        AbstractC5996a0 abstractC5996a89 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F69 = abstractC5996a86.mo13724F();
                        AbstractC5996a0 abstractC5996a90 = this.f26913c;
                        AbstractC5996a0 abstractC5996a0Mo13724F70 = abstractC5996a90.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13724F71 = abstractC5996a88.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a18 = abstractC5996a0Mo13724F70.mo13730a(abstractC5996a90.mo13744x(abstractC5996a88));
                        AbstractC5996a0 abstractC5996a0Mo13731b13 = abstractC5996a89.mo13731b();
                        AbstractC5996a0 abstractC5996a0Mo13746z18 = abstractC5996a0Mo13731b13.mo13744x(abstractC5996a0Mo13724F71).mo13730a(abstractC5996a0Mo13724F70).mo13746z(abstractC5996a0Mo13730a18, abstractC5996a0Mo13724F69, abstractC5996a0Mo13724F71);
                        AbstractC5996a0 abstractC5996a0Mo13744x59 = abstractC5996a87.mo13744x(abstractC5996a0Mo13724F71);
                        AbstractC5996a0 abstractC5996a0Mo13724F72 = abstractC5996a0Mo13744x59.mo13730a(abstractC5996a0Mo13730a18).mo13724F();
                        boolean zMo13740t19 = abstractC5996a0Mo13724F72.mo13740t();
                        AbstractC6005h abstractC6005h18 = this.f26911a;
                        boolean zMo13740t20 = abstractC5996a0Mo13746z18.mo13740t();
                        if (zMo13740t19) {
                            return zMo13740t20 ? abstractC6013p.mo13793y() : abstractC6005h18.mo13762m();
                        }
                        if (zMo13740t20) {
                            return new C6011n(abstractC6005h18, abstractC5996a0Mo13746z18, abstractC6005h18.f26892c, 17);
                        }
                        AbstractC5996a0 abstractC5996a0Mo13744x60 = abstractC5996a0Mo13746z18.mo13724F().mo13744x(abstractC5996a0Mo13744x59);
                        AbstractC5996a0 abstractC5996a0Mo13744x61 = abstractC5996a0Mo13746z18.mo13744x(abstractC5996a0Mo13724F72).mo13744x(abstractC5996a0Mo13724F71);
                        return new C6011n(abstractC6005h18, abstractC5996a0Mo13744x60, abstractC5996a0Mo13746z18.mo13730a(abstractC5996a0Mo13724F72).mo13724F().mo13746z(abstractC5996a0Mo13730a18, abstractC5996a0Mo13731b13, abstractC5996a0Mo13744x61), new AbstractC5996a0[]{abstractC5996a0Mo13744x61}, 17);
                    }
                }
                return abstractC6013p;
            default:
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    C7131w0 c7131w0 = (C7131w0) this.f26912b;
                    if (!AbstractC11937x7.m21324b(c7131w0.f30381f)) {
                        C7131w0 c7131w1 = (C7131w0) abstractC6013p.f26912b;
                        C7131w0 c7131w2 = (C7131w0) abstractC6013p.m13811j();
                        if (AbstractC11937x7.m21324b(c7131w1.f30381f) || !c7131w2.mo13739s()) {
                            return mo13793y().mo13783a(abstractC6013p);
                        }
                        C7131w0 c7131w3 = (C7131w0) this.f26913c;
                        C7131w0 c7131w4 = (C7131w0) this.f26914d[0];
                        C7131w0 c7131w5 = (C7131w0) abstractC6013p.f26913c;
                        long[] jArr = new long[9];
                        long[] jArr2 = new long[9];
                        long[] jArr3 = new long[9];
                        long[] jArr4 = new long[9];
                        AbstractC7088b.m15406f1(c7131w0.f30381f, jArr);
                        AbstractC7088b.m15406f1(c7131w3.f30381f, jArr2);
                        AbstractC7088b.m15406f1(c7131w4.f30381f, jArr3);
                        AbstractC7088b.m15417j0(c7131w3.f30381f, c7131w4.f30381f, jArr4);
                        AbstractC7088b.m15404f(jArr3, jArr2, jArr4);
                        long[] jArrM15456w0 = AbstractC7088b.m15456w0(jArr3);
                        AbstractC7088b.m15450u0(c7131w5.f30381f, jArrM15456w0, jArr3);
                        AbstractC7088b.m15392b(jArr3, jArr2, jArr3);
                        long[] jArr5 = new long[18];
                        AbstractC7088b.m15447t0(jArr3, jArr4, jArr5);
                        long[] jArr6 = new long[18];
                        AbstractC7088b.m15343I(jArr, jArrM15456w0, jArr6);
                        AbstractC7088b.m15416j(jArr5, jArr6, jArr5);
                        AbstractC7088b.m15335F0(jArr5, jArr3);
                        AbstractC7088b.m15450u0(c7131w1.f30381f, jArrM15456w0, jArr);
                        AbstractC7088b.m15392b(jArr, jArr4, jArr2);
                        AbstractC7088b.m15406f1(jArr2, jArr2);
                        boolean zM21324b = AbstractC11937x7.m21324b(jArr2);
                        AbstractC6005h abstractC6005h19 = this.f26911a;
                        boolean zM21324b2 = AbstractC11937x7.m21324b(jArr3);
                        if (zM21324b) {
                            return zM21324b2 ? abstractC6013p.mo13793y() : abstractC6005h19.mo13762m();
                        }
                        if (zM21324b2) {
                            return new C6011n(abstractC6005h19, new C7131w0(jArr3), C7137z0.f30395m, 18);
                        }
                        C7131w0 c7131w6 = new C7131w0(4);
                        long[] jArr7 = new long[9];
                        c7131w6.f30381f = jArr7;
                        AbstractC7088b.m15406f1(jArr3, jArr7);
                        AbstractC7088b.m15417j0(jArr7, jArr, jArr7);
                        C7131w0 c7131w7 = new C7131w0(jArr);
                        AbstractC7088b.m15417j0(jArr3, jArr2, jArr);
                        AbstractC7088b.m15450u0(jArr, jArrM15456w0, jArr);
                        C7131w0 c7131w8 = new C7131w0(jArr2);
                        AbstractC7088b.m15392b(jArr3, jArr2, jArr2);
                        AbstractC7088b.m15406f1(jArr2, jArr2);
                        for (int i11 = 0; i11 < 18; i11++) {
                            jArr5[i11] = 0;
                        }
                        AbstractC7088b.m15447t0(c7131w8.f30381f, jArr4, jArr5);
                        long[] jArr8 = c7131w5.f30381f;
                        jArr4[0] = jArr8[0] ^ 1;
                        for (int i12 = 1; i12 < 9; i12++) {
                            jArr4[i12] = jArr8[i12];
                        }
                        AbstractC7088b.m15447t0(jArr4, c7131w7.f30381f, jArr5);
                        AbstractC7088b.m15335F0(jArr5, c7131w8.f30381f);
                        return new C6011n(abstractC6005h19, c7131w6, c7131w8, new AbstractC5996a0[]{c7131w7}, 18);
                    }
                }
                return abstractC6013p;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6011n(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr, int i11) {
        super(abstractC6005h, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr);
        this.f26908g = i11;
    }
}
