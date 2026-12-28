package p463ty;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0099k;
import p027b4.C0998f;
import p191hb.C5374f;
import p330ny.C7701f;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9277b;
import p434ry.AbstractC9354z0;
import p434ry.C9291e1;
import p545x9.AbstractC11749i;
import p545x9.AbstractC11768j6;
import py.AbstractC8351d;
import py.AbstractC8353f;
import py.C8357j;
import py.C8358k;
import py.InterfaceC8354g;
import q00.AbstractC8471a;
import sy.AbstractC9564c;
import sy.AbstractC9576n;
import sy.C9572j;
import sy.EnumC9560a;

/* JADX INFO: renamed from: ty.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C9925x implements InterfaceC8734d, InterfaceC8732b {

    /* JADX INFO: renamed from: a */
    public final C0998f f40621a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9564c f40622b;

    /* JADX INFO: renamed from: c */
    public final EnumC9902a0 f40623c;

    /* JADX INFO: renamed from: d */
    public final C9925x[] f40624d;

    /* JADX INFO: renamed from: e */
    public final C5374f f40625e;

    /* JADX INFO: renamed from: f */
    public final C9572j f40626f;

    /* JADX INFO: renamed from: g */
    public boolean f40627g;

    /* JADX INFO: renamed from: h */
    public String f40628h;

    /* JADX INFO: renamed from: i */
    public String f40629i;

    public C9925x(C0998f composer, AbstractC9564c abstractC9564c, EnumC9902a0 enumC9902a0, C9925x[] c9925xArr) {
        AbstractC6405j.m14278f(composer, "composer");
        this.f40621a = composer;
        this.f40622b = abstractC9564c;
        this.f40623c = enumC9902a0;
        this.f40624d = c9925xArr;
        this.f40625e = abstractC9564c.f39265b;
        this.f40626f = abstractC9564c.f39264a;
        int iOrdinal = enumC9902a0.ordinal();
        if (c9925xArr != null) {
            C9925x c9925x = c9925xArr[iOrdinal];
            if (c9925x == null && c9925x == this) {
                return;
            }
            c9925xArr[iOrdinal] = this;
        }
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: A */
    public final void mo17921A(long j11) {
        if (this.f40627g) {
            mo17922C(String.valueOf(j11));
        } else {
            this.f40621a.mo2571y(j11);
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: B */
    public final void mo17893B(InterfaceC8354g descriptor, int i11, String value) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(value, "value");
        m19178E(descriptor, i11);
        mo17922C(value);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: C */
    public final void mo17922C(String value) {
        AbstractC6405j.m14278f(value, "value");
        this.f40621a.mo2543C(value);
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: D */
    public final void mo17894D(InterfaceC8354g descriptor, int i11, boolean z9) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17932l(z9);
    }

    /* JADX INFO: renamed from: E */
    public final void m19178E(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        int i12 = AbstractC9924w.f40620a[this.f40623c.ordinal()];
        C0998f c0998f = this.f40621a;
        boolean z9 = true;
        if (i12 == 1) {
            if (!c0998f.f4148b) {
                c0998f.m2569w(',');
            }
            c0998f.mo2565s();
            return;
        }
        if (i12 == 2) {
            if (c0998f.f4148b) {
                this.f40627g = true;
                c0998f.mo2565s();
                return;
            }
            if (i11 % 2 == 0) {
                c0998f.m2569w(',');
                c0998f.mo2565s();
            } else {
                c0998f.m2569w(':');
                c0998f.mo2544D();
                z9 = false;
            }
            this.f40627g = z9;
            return;
        }
        if (i12 != 3) {
            if (!c0998f.f4148b) {
                c0998f.m2569w(',');
            }
            c0998f.mo2565s();
            AbstractC9913l.m19171m(descriptor, this.f40622b);
            mo17922C(descriptor.mo17477k(i11));
            c0998f.m2569w(':');
            c0998f.mo2544D();
            return;
        }
        if (i11 == 0) {
            this.f40627g = true;
        }
        if (i11 == 1) {
            c0998f.m2569w(',');
            c0998f.mo2544D();
            this.f40627g = false;
        }
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: a */
    public final C5374f mo17923a() {
        return this.f40625e;
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: b */
    public final InterfaceC8732b mo17924b(InterfaceC8354g descriptor) {
        C9925x c9925x;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC9564c abstractC9564c = this.f40622b;
        EnumC9902a0 enumC9902a0M19173o = AbstractC9913l.m19173o(descriptor, abstractC9564c);
        char c11 = enumC9902a0M19173o.begin;
        C0998f c0998f = this.f40621a;
        if (c11 != 0) {
            c0998f.m2569w(c11);
            c0998f.mo2562p();
        }
        String str = this.f40628h;
        if (str != null) {
            String strMo17473g = this.f40629i;
            if (strMo17473g == null) {
                strMo17473g = descriptor.mo17473g();
            }
            c0998f.mo2565s();
            mo17922C(str);
            c0998f.m2569w(':');
            c0998f.mo2544D();
            mo17922C(strMo17473g);
            this.f40628h = null;
            this.f40629i = null;
        }
        if (this.f40623c == enumC9902a0M19173o) {
            return this;
        }
        C9925x[] c9925xArr = this.f40624d;
        return (c9925xArr == null || (c9925x = c9925xArr[enumC9902a0M19173o.ordinal()]) == null) ? new C9925x(c0998f, abstractC9564c, enumC9902a0M19173o, c9925xArr) : c9925x;
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: c */
    public final void mo17895c(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        EnumC9902a0 enumC9902a0 = this.f40623c;
        if (enumC9902a0.end != 0) {
            C0998f c0998f = this.f40621a;
            c0998f.mo2545E();
            c0998f.mo2566t();
            c0998f.m2569w(enumC9902a0.end);
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: d */
    public final void mo17896d(C9291e1 descriptor, int i11, double d11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17927g(d11);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: e */
    public final void mo17925e() {
        this.f40621a.m2572z("null");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: f */
    public final void mo17926f(InterfaceC7696a serializer, Object obj) {
        String strM19165g;
        AbstractC6405j.m14278f(serializer, "serializer");
        AbstractC9564c abstractC9564c = this.f40622b;
        C9572j c9572j = abstractC9564c.f39264a;
        boolean z9 = serializer instanceof AbstractC9277b;
        if (!z9) {
            int i11 = AbstractC9921t.f40610a[c9572j.f39297k.ordinal()];
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    throw new C0436e0(7);
                }
                AbstractC11768j6 abstractC11768j6Mo17472f = serializer.getDescriptor().mo17472f();
                strM19165g = (AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35407b) || AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35410e)) ? AbstractC9913l.m19165g(serializer.getDescriptor(), abstractC9564c) : null;
            }
        } else if (c9572j.f39297k != EnumC9560a.NONE) {
        }
        if (z9) {
            AbstractC9277b abstractC9277b = (AbstractC9277b) serializer;
            if (obj == null) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC9277b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            InterfaceC7696a interfaceC7696aM21058b = AbstractC11749i.m21058b(abstractC9277b, this, obj);
            if (strM19165g != null && (serializer instanceof C7701f)) {
                InterfaceC8354g descriptor = interfaceC7696aM21058b.getDescriptor();
                AbstractC6405j.m14278f(descriptor, "<this>");
                if (AbstractC9354z0.m18515b(descriptor).contains(strM19165g)) {
                    StringBuilder sbM17555p = AbstractC8471a.m17555p("Sealed class '", interfaceC7696aM21058b.getDescriptor().mo17473g(), "' cannot be serialized as base class '", ((C7701f) serializer).getDescriptor().mo17473g(), "' because it has property name that conflicts with JSON class discriminator '");
                    sbM17555p.append(strM19165g);
                    sbM17555p.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                    throw new IllegalStateException(sbM17555p.toString().toString());
                }
            }
            AbstractC11768j6 kind = interfaceC7696aM21058b.getDescriptor().mo17472f();
            AbstractC6405j.m14278f(kind, "kind");
            if (kind instanceof C8357j) {
                throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
            }
            if (kind instanceof AbstractC8353f) {
                throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
            }
            if (kind instanceof AbstractC8351d) {
                throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
            }
            serializer = interfaceC7696aM21058b;
        }
        if (strM19165g != null) {
            String strMo17473g = serializer.getDescriptor().mo17473g();
            this.f40628h = strM19165g;
            this.f40629i = strMo17473g;
        }
        serializer.serialize(this, obj);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: g */
    public final void mo17927g(double d11) {
        boolean z9 = this.f40627g;
        C0998f c0998f = this.f40621a;
        if (z9) {
            mo17922C(String.valueOf(d11));
        } else {
            ((C0099k) c0998f.f4149c).m306B(String.valueOf(d11));
        }
        if (this.f40626f.f39294h) {
            return;
        }
        if (Double.isInfinite(d11) || Double.isNaN(d11)) {
            throw AbstractC9913l.m19159a(Double.valueOf(d11), ((C0099k) c0998f.f4149c).toString());
        }
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: h */
    public final void mo17928h(short s5) {
        if (this.f40627g) {
            mo17922C(String.valueOf((int) s5));
        } else {
            this.f40621a.mo2542B(s5);
        }
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: i */
    public final void mo17929i(InterfaceC8354g enumDescriptor, int i11) {
        AbstractC6405j.m14278f(enumDescriptor, "enumDescriptor");
        mo17922C(enumDescriptor.mo17477k(i11));
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: j */
    public final InterfaceC8732b mo17930j(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return mo17924b(descriptor);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: k */
    public final void mo17931k(byte b9) {
        if (this.f40627g) {
            mo17922C(String.valueOf((int) b9));
        } else {
            this.f40621a.mo2568v(b9);
        }
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: l */
    public final void mo17932l(boolean z9) {
        if (this.f40627g) {
            mo17922C(String.valueOf(z9));
        } else {
            ((C0099k) this.f40621a.f4149c).m306B(String.valueOf(z9));
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: m */
    public final void mo17897m(C9291e1 descriptor, int i11, char c11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17935q(c11);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: n */
    public final InterfaceC8734d mo17933n(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        boolean zM19179a = AbstractC9926y.m19179a(descriptor);
        EnumC9902a0 enumC9902a0 = this.f40623c;
        AbstractC9564c abstractC9564c = this.f40622b;
        C0998f c9906e = this.f40621a;
        if (zM19179a) {
            if (!(c9906e instanceof C9907f)) {
                c9906e = new C9907f((C0099k) c9906e.f4149c, this.f40627g);
            }
            return new C9925x(c9906e, abstractC9564c, enumC9902a0, null);
        }
        if (descriptor.isInline() && descriptor.equals(AbstractC9576n.f39298a)) {
            if (!(c9906e instanceof C9906e)) {
                c9906e = new C9906e((C0099k) c9906e.f4149c, this.f40627g);
            }
            return new C9925x(c9906e, abstractC9564c, enumC9902a0, null);
        }
        if (this.f40628h != null) {
            this.f40629i = descriptor.mo17473g();
        }
        return this;
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: o */
    public final void mo17934o(float f11) {
        boolean z9 = this.f40627g;
        C0998f c0998f = this.f40621a;
        if (z9) {
            mo17922C(String.valueOf(f11));
        } else {
            ((C0099k) c0998f.f4149c).m306B(String.valueOf(f11));
        }
        if (this.f40626f.f39294h) {
            return;
        }
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            throw AbstractC9913l.m19159a(Float.valueOf(f11), ((C0099k) c0998f.f4149c).toString());
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: p */
    public final void mo17898p(InterfaceC8354g descriptor, int i11, long j11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17921A(j11);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: q */
    public final void mo17935q(char c11) {
        mo17922C(String.valueOf(c11));
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: r */
    public final void mo17899r(InterfaceC8354g descriptor, int i11, InterfaceC7696a serializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(serializer, "serializer");
        m19178E(descriptor, i11);
        mo17926f(serializer, obj);
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: s */
    public final void mo17900s(InterfaceC8354g descriptor, int i11, InterfaceC7696a serializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(serializer, "serializer");
        if (obj != null || this.f40626f.f39291e) {
            AbstractC6405j.m14278f(descriptor, "descriptor");
            AbstractC6405j.m14278f(serializer, "serializer");
            m19178E(descriptor, i11);
            AbstractC6405j.m14278f(serializer, "serializer");
            if (serializer.getDescriptor().mo17474h()) {
                mo17926f(serializer, obj);
            } else if (obj == null) {
                mo17925e();
            } else {
                mo17926f(serializer, obj);
            }
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: t */
    public final void mo17901t(C9291e1 descriptor, int i11, short s5) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17928h(s5);
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: u */
    public final void mo17902u(C9291e1 descriptor, int i11, float f11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17934o(f11);
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: v */
    public final boolean mo17903v(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return this.f40626f.f39287a;
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: w */
    public final InterfaceC8734d mo17904w(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        return mo17933n(descriptor.mo17479m(i11));
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: x */
    public final void mo17905x(C9291e1 descriptor, int i11, byte b9) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17931k(b9);
    }

    @Override // p409qy.InterfaceC8734d
    /* JADX INFO: renamed from: y */
    public final void mo17936y(int i11) {
        if (this.f40627g) {
            mo17922C(String.valueOf(i11));
        } else {
            this.f40621a.mo2570x(i11);
        }
    }

    @Override // p409qy.InterfaceC8732b
    /* JADX INFO: renamed from: z */
    public final void mo17906z(int i11, int i12, InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        m19178E(descriptor, i11);
        mo17936y(i12);
    }
}
