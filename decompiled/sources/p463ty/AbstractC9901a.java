package p463ty;

import com.samsung.android.ocr.AbstractC2834b;
import g10.C5031p;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p191hb.C5374f;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8733c;
import p434ry.AbstractC9277b;
import p434ry.C9291e1;
import p434ry.C9294f0;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11749i;
import p545x9.AbstractC11768j6;
import p566xx.AbstractC12172v;
import py.AbstractC8351d;
import py.AbstractC8353f;
import py.C8357j;
import py.C8358k;
import py.InterfaceC8354g;
import sy.AbstractC9563b0;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.AbstractC9576n;
import sy.C9567e;
import sy.C9572j;
import sy.C9580r;
import sy.C9583u;
import sy.C9586x;
import sy.InterfaceC9573k;

/* JADX INFO: renamed from: ty.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9901a implements InterfaceC9573k, InterfaceC8733c, InterfaceC8731a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f40569a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public boolean f40570b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9564c f40571c;

    /* JADX INFO: renamed from: d */
    public final String f40572d;

    /* JADX INFO: renamed from: e */
    public final C9572j f40573e;

    public AbstractC9901a(AbstractC9564c abstractC9564c, String str) {
        this.f40571c = abstractC9564c;
        this.f40572d = str;
        this.f40573e = abstractC9564c.f39264a;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: A */
    public final float mo17907A() {
        return m19144K(m19153T());
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: C */
    public final double mo17908C() {
        return m19143J(m19153T());
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: D */
    public final double mo17879D(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19143J(m19151R(descriptor, i11));
    }

    /* JADX INFO: renamed from: E */
    public abstract AbstractC9575m mo19138E(String str);

    /* JADX INFO: renamed from: F */
    public final AbstractC9575m m19139F() {
        AbstractC9575m abstractC9575mMo19138E;
        String str = (String) AbstractC7332o.m15730R(this.f40569a);
        return (str == null || (abstractC9575mMo19138E = mo19138E(str)) == null) ? mo19152S() : abstractC9575mMo19138E;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m19140G(Object obj) {
        Boolean bool;
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of boolean at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            C9294f0 c9294f0 = AbstractC9576n.f39298a;
            String strMo18710e = abstractC9563b0.mo18710e();
            String[] strArr = AbstractC9927z.f40631a;
            AbstractC6405j.m14278f(strMo18710e, "<this>");
            if (strMo18710e.equalsIgnoreCase("true")) {
                bool = Boolean.TRUE;
            } else {
                bool = strMo18710e.equalsIgnoreCase("false") ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            m19156W(abstractC9563b0, "boolean", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "boolean", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: H */
    public final byte m19141H(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of byte at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            int iM18718d = AbstractC9576n.m18718d(abstractC9563b0);
            Byte bValueOf = (-128 > iM18718d || iM18718d > 127) ? null : Byte.valueOf((byte) iM18718d);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            m19156W(abstractC9563b0, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "byte", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: I */
    public final char m19142I(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of char at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            String strMo18710e = abstractC9563b0.mo18710e();
            AbstractC6405j.m14278f(strMo18710e, "<this>");
            int length = strMo18710e.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strMo18710e.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "char", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: J */
    public final double m19143J(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of double at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            C9294f0 c9294f0 = AbstractC9576n.f39298a;
            double d11 = Double.parseDouble(abstractC9563b0.mo18710e());
            if (this.f40571c.f39264a.f39294h || !(Double.isInfinite(d11) || Double.isNaN(d11))) {
                return d11;
            }
            Double dValueOf = Double.valueOf(d11);
            String output = m19139F().toString();
            AbstractC6405j.m14278f(output, "output");
            throw AbstractC9913l.m19162d(-1, AbstractC9913l.m19176r(dValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "double", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final float m19144K(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of float at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            C9294f0 c9294f0 = AbstractC9576n.f39298a;
            float f11 = Float.parseFloat(abstractC9563b0.mo18710e());
            if (this.f40571c.f39264a.f39294h || !(Float.isInfinite(f11) || Float.isNaN(f11))) {
                return f11;
            }
            Float fValueOf = Float.valueOf(f11);
            String output = m19139F().toString();
            AbstractC6405j.m14278f(output, "output");
            throw AbstractC9913l.m19162d(-1, AbstractC9913l.m19176r(fValueOf, tag, output));
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "float", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC8733c m19145L(Object obj, InterfaceC8354g inlineDescriptor) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(inlineDescriptor, "inlineDescriptor");
        if (!AbstractC9926y.m19179a(inlineDescriptor)) {
            this.f40569a.add(tag);
            return this;
        }
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        String strMo17473g = inlineDescriptor.mo17473g();
        if (abstractC9575mMo19138E instanceof AbstractC9563b0) {
            String source = ((AbstractC9563b0) abstractC9575mMo19138E).mo18710e();
            AbstractC9564c json = this.f40571c;
            AbstractC6405j.m14278f(json, "json");
            AbstractC6405j.m14278f(source, "source");
            return new C9909h(new C5031p(source), json);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C6417v c6417v = AbstractC6416u.f28156a;
        sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
        sb2.append(", but had ");
        sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
        AbstractC10177l0.m19458x(sb2, " as the serialized body of ", strMo17473g, " at element: ");
        sb2.append(m19155V(tag));
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
    }

    /* JADX INFO: renamed from: M */
    public final int m19146M(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (abstractC9575mMo19138E instanceof AbstractC9563b0) {
            AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
            try {
                return AbstractC9576n.m18718d(abstractC9563b0);
            } catch (IllegalArgumentException unused) {
                m19156W(abstractC9563b0, "int", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C6417v c6417v = AbstractC6416u.f28156a;
        sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
        sb2.append(", but had ");
        sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
        sb2.append(" as the serialized body of int at element: ");
        sb2.append(m19155V(tag));
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
    }

    /* JADX INFO: renamed from: N */
    public final long m19147N(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (abstractC9575mMo19138E instanceof AbstractC9563b0) {
            AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
            try {
                C9294f0 c9294f0 = AbstractC9576n.f39298a;
                try {
                    return new C5031p(abstractC9563b0.mo18710e()).m12506r();
                } catch (C9910i e2) {
                    throw new NumberFormatException(e2.getMessage());
                }
            } catch (IllegalArgumentException unused) {
                m19156W(abstractC9563b0, "long", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C6417v c6417v = AbstractC6416u.f28156a;
        sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
        sb2.append(", but had ");
        sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
        sb2.append(" as the serialized body of long at element: ");
        sb2.append(m19155V(tag));
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
    }

    /* JADX INFO: renamed from: O */
    public final short m19148O(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of short at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        try {
            int iM18718d = AbstractC9576n.m18718d(abstractC9563b0);
            Short shValueOf = (-32768 > iM18718d || iM18718d > 32767) ? null : Short.valueOf((short) iM18718d);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            m19156W(abstractC9563b0, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19156W(abstractC9563b0, "short", tag);
            throw null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final String m19149P(Object obj) {
        String tag = (String) obj;
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        if (!(abstractC9575mMo19138E instanceof AbstractC9563b0)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
            sb2.append(" as the serialized body of string at element: ");
            sb2.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
        }
        AbstractC9563b0 abstractC9563b0 = (AbstractC9563b0) abstractC9575mMo19138E;
        if (!(abstractC9563b0 instanceof C9580r)) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            sbM8501r.append(m19155V(tag));
            throw AbstractC9913l.m19161c(-1, m19139F().toString(), sbM8501r.toString());
        }
        C9580r c9580r = (C9580r) abstractC9563b0;
        if (c9580r.f39302a || this.f40571c.f39264a.f39289c) {
            return c9580r.f39304c;
        }
        StringBuilder sbM8501r2 = AbstractC2834b.m8501r("String literal for key '", tag, "' should be quoted at element: ");
        sbM8501r2.append(m19155V(tag));
        sbM8501r2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw AbstractC9913l.m19161c(-1, m19139F().toString(), sbM8501r2.toString());
    }

    /* JADX INFO: renamed from: Q */
    public String mo19150Q(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return descriptor.mo17477k(i11);
    }

    /* JADX INFO: renamed from: R */
    public final String m19151R(InterfaceC8354g interfaceC8354g, int i11) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        String nestedName = mo19150Q(interfaceC8354g, i11);
        AbstractC6405j.m14278f(nestedName, "nestedName");
        return nestedName;
    }

    /* JADX INFO: renamed from: S */
    public abstract AbstractC9575m mo19152S();

    /* JADX INFO: renamed from: T */
    public final Object m19153T() {
        ArrayList arrayList = this.f40569a;
        Object objRemove = arrayList.remove(AbstractC7333p.m15778h(arrayList));
        this.f40570b = true;
        return objRemove;
    }

    /* JADX INFO: renamed from: U */
    public final String m19154U() {
        ArrayList arrayList = this.f40569a;
        return arrayList.isEmpty() ? "$" : AbstractC7332o.m15727O(arrayList, ".", "$.", null, null, 60);
    }

    /* JADX INFO: renamed from: V */
    public final String m19155V(String currentTag) {
        AbstractC6405j.m14278f(currentTag, "currentTag");
        return m19154U() + '.' + currentTag;
    }

    /* JADX INFO: renamed from: W */
    public final void m19156W(AbstractC9563b0 abstractC9563b0, String str, String str2) {
        throw AbstractC9913l.m19161c(-1, m19139F().toString(), "Failed to parse literal '" + abstractC9563b0 + "' as " + (AbstractC12172v.m21694o(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + m19155V(str2));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: a */
    public final C5374f mo17880a() {
        return this.f40571c.f39265b;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: b */
    public InterfaceC8731a mo17909b(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC9575m abstractC9575mM19139F = m19139F();
        AbstractC11768j6 abstractC11768j6Mo17472f = descriptor.mo17472f();
        boolean zM14274b = AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35408c);
        AbstractC9564c abstractC9564c = this.f40571c;
        if (zM14274b || (abstractC11768j6Mo17472f instanceof AbstractC8351d)) {
            String strMo17473g = descriptor.mo17473g();
            if (abstractC9575mM19139F instanceof C9567e) {
                return new C9917p(abstractC9564c, (C9567e) abstractC9575mM19139F);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(C9567e.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mM19139F.getClass()).mo14268k());
            sb2.append(" as the serialized body of ");
            sb2.append(strMo17473g);
            sb2.append(" at element: ");
            sb2.append(m19154U());
            throw AbstractC9913l.m19161c(-1, abstractC9575mM19139F.toString(), sb2.toString());
        }
        if (!AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35409d)) {
            String strMo17473g2 = descriptor.mo17473g();
            if (abstractC9575mM19139F instanceof C9586x) {
                return new C9916o(abstractC9564c, (C9586x) abstractC9575mM19139F, this.f40572d, 8);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            C6417v c6417v2 = AbstractC6416u.f28156a;
            sb3.append(c6417v2.mo14287b(C9586x.class).mo14268k());
            sb3.append(", but had ");
            sb3.append(c6417v2.mo14287b(abstractC9575mM19139F.getClass()).mo14268k());
            sb3.append(" as the serialized body of ");
            sb3.append(strMo17473g2);
            sb3.append(" at element: ");
            sb3.append(m19154U());
            throw AbstractC9913l.m19161c(-1, abstractC9575mM19139F.toString(), sb3.toString());
        }
        InterfaceC8354g interfaceC8354gM19163e = AbstractC9913l.m19163e(descriptor.mo17479m(0), abstractC9564c.f39265b);
        AbstractC11768j6 abstractC11768j6Mo17472f2 = interfaceC8354gM19163e.mo17472f();
        if (!(abstractC11768j6Mo17472f2 instanceof AbstractC8353f) && !AbstractC6405j.m14274b(abstractC11768j6Mo17472f2, C8357j.f35406b)) {
            throw AbstractC9913l.m19160b(interfaceC8354gM19163e);
        }
        String strMo17473g3 = descriptor.mo17473g();
        if (abstractC9575mM19139F instanceof C9586x) {
            return new C9918q(abstractC9564c, (C9586x) abstractC9575mM19139F);
        }
        StringBuilder sb4 = new StringBuilder("Expected ");
        C6417v c6417v3 = AbstractC6416u.f28156a;
        sb4.append(c6417v3.mo14287b(C9586x.class).mo14268k());
        sb4.append(", but had ");
        sb4.append(c6417v3.mo14287b(abstractC9575mM19139F.getClass()).mo14268k());
        sb4.append(" as the serialized body of ");
        sb4.append(strMo17473g3);
        sb4.append(" at element: ");
        sb4.append(m19154U());
        throw AbstractC9913l.m19161c(-1, abstractC9575mM19139F.toString(), sb4.toString());
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: c */
    public void mo17881c(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: d */
    public final boolean mo17882d(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19140G(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: e */
    public final String mo17883e(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19149P(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: f */
    public final boolean mo17910f() {
        return m19140G(m19153T());
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: g */
    public final float mo17884g(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19144K(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: h */
    public final char mo17911h() {
        return m19142I(m19153T());
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: i */
    public final int mo17912i(InterfaceC8354g enumDescriptor) {
        AbstractC6405j.m14278f(enumDescriptor, "enumDescriptor");
        String tag = (String) m19153T();
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC9575m abstractC9575mMo19138E = mo19138E(tag);
        String strMo17473g = enumDescriptor.mo17473g();
        if (abstractC9575mMo19138E instanceof AbstractC9563b0) {
            return AbstractC9913l.m19168j(enumDescriptor, this.f40571c, ((AbstractC9563b0) abstractC9575mMo19138E).mo18710e(), "");
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C6417v c6417v = AbstractC6416u.f28156a;
        sb2.append(c6417v.mo14287b(AbstractC9563b0.class).mo14268k());
        sb2.append(", but had ");
        sb2.append(c6417v.mo14287b(abstractC9575mMo19138E.getClass()).mo14268k());
        AbstractC10177l0.m19458x(sb2, " as the serialized body of ", strMo17473g, " at element: ");
        sb2.append(m19155V(tag));
        throw AbstractC9913l.m19161c(-1, abstractC9575mMo19138E.toString(), sb2.toString());
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: j */
    public final byte mo17885j(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19141H(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: k */
    public final InterfaceC8733c mo17886k(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19145L(m19151R(descriptor, i11), descriptor.mo17479m(i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: l */
    public final Object mo17887l(InterfaceC8354g descriptor, int i11, InterfaceC7696a deserializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(deserializer, "deserializer");
        this.f40569a.add(m19151R(descriptor, i11));
        AbstractC6405j.m14278f(deserializer, "deserializer");
        Object objMo17917r = mo17917r(deserializer);
        if (!this.f40570b) {
            m19153T();
        }
        this.f40570b = false;
        return objMo17917r;
    }

    @Override // sy.InterfaceC9573k
    /* JADX INFO: renamed from: m */
    public final AbstractC9575m mo18714m() {
        return m19139F();
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: n */
    public final int mo17913n() {
        return m19146M(m19153T());
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: o */
    public final String mo17914o() {
        return m19149P(m19153T());
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: p */
    public final long mo17915p() {
        return m19147N(m19153T());
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: q */
    public boolean mo17916q() {
        return !(m19139F() instanceof C9583u);
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: r */
    public final Object mo17917r(InterfaceC7696a deserializer) {
        AbstractC6405j.m14278f(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC9277b)) {
            return deserializer.deserialize(this);
        }
        AbstractC9564c abstractC9564c = this.f40571c;
        C9572j c9572j = abstractC9564c.f39264a;
        AbstractC9277b abstractC9277b = (AbstractC9277b) deserializer;
        String strM19165g = AbstractC9913l.m19165g(abstractC9277b.getDescriptor(), abstractC9564c);
        AbstractC9575m abstractC9575mM19139F = m19139F();
        String strMo17473g = abstractC9277b.getDescriptor().mo17473g();
        if (!(abstractC9575mM19139F instanceof C9586x)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            C6417v c6417v = AbstractC6416u.f28156a;
            sb2.append(c6417v.mo14287b(C9586x.class).mo14268k());
            sb2.append(", but had ");
            sb2.append(c6417v.mo14287b(abstractC9575mM19139F.getClass()).mo14268k());
            sb2.append(" as the serialized body of ");
            sb2.append(strMo17473g);
            sb2.append(" at element: ");
            sb2.append(m19154U());
            throw AbstractC9913l.m19161c(-1, abstractC9575mM19139F.toString(), sb2.toString());
        }
        C9586x c9586x = (C9586x) abstractC9575mM19139F;
        AbstractC9575m abstractC9575m = (AbstractC9575m) c9586x.get(strM19165g);
        String strMo18710e = null;
        if (abstractC9575m != null) {
            AbstractC9563b0 abstractC9563b0M18720f = AbstractC9576n.m18720f(abstractC9575m);
            if (!(abstractC9563b0M18720f instanceof C9583u)) {
                strMo18710e = abstractC9563b0M18720f.mo18710e();
            }
        }
        try {
            return AbstractC9913l.m19172n(abstractC9564c, strM19165g, c9586x, AbstractC11749i.m21057a((AbstractC9277b) deserializer, this, strMo18710e));
        } catch (C7703h e2) {
            String message = e2.getMessage();
            AbstractC6405j.m14275c(message);
            throw AbstractC9913l.m19161c(-1, c9586x.toString(), message);
        }
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: s */
    public final long mo17888s(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19147N(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: t */
    public final int mo17889t(InterfaceC8354g descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19146M(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: u */
    public final Object mo17890u(InterfaceC8354g descriptor, int i11, InterfaceC7696a deserializer, Object obj) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(deserializer, "deserializer");
        this.f40569a.add(m19151R(descriptor, i11));
        Object objMo17917r = (deserializer.getDescriptor().mo17474h() || mo17916q()) ? mo17917r(deserializer) : null;
        if (!this.f40570b) {
            m19153T();
        }
        this.f40570b = false;
        return objMo17917r;
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: v */
    public final InterfaceC8733c mo17918v(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        if (AbstractC7332o.m15730R(this.f40569a) != null) {
            return m19145L(m19153T(), descriptor);
        }
        return new C9915n(this.f40571c, mo19152S(), this.f40572d).mo17918v(descriptor);
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: w */
    public final byte mo17919w() {
        return m19141H(m19153T());
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: x */
    public final short mo17891x(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19148O(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: y */
    public final char mo17892y(C9291e1 descriptor, int i11) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        return m19142I(m19151R(descriptor, i11));
    }

    @Override // p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: z */
    public final short mo17920z() {
        return m19148O(m19153T());
    }
}
