package p463ty;

import g10.C5031p;
import java.lang.annotation.Annotation;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p005a4.C0099k;
import p015ak.C0270e;
import p027b4.C0998f;
import p191hb.C5374f;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p359ow.C8055d;
import p545x9.AbstractC11744h6;
import p545x9.AbstractC11768j6;
import py.AbstractC8351d;
import py.AbstractC8353f;
import py.C8356i;
import py.C8357j;
import py.C8358k;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.C9586x;
import sy.InterfaceC9571i;

/* JADX INFO: renamed from: ty.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9913l {

    /* JADX INFO: renamed from: a */
    public static final C9914m f40586a = new C9914m();

    /* JADX INFO: renamed from: a */
    public static final C9912k m19159a(Number number, String str) {
        return new C9912k("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19170l(str, -1)));
    }

    /* JADX INFO: renamed from: b */
    public static final C9912k m19160b(InterfaceC8354g keyDescriptor) {
        AbstractC6405j.m14278f(keyDescriptor, "keyDescriptor");
        return new C9912k("Value of type '" + keyDescriptor.mo17473g() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.mo17472f() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: c */
    public static final C9910i m19161c(int i11, CharSequence input, String message) {
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(input, "input");
        return m19162d(i11, message + "\nJSON input: " + ((Object) m19170l(input, i11)));
    }

    /* JADX INFO: renamed from: d */
    public static final C9910i m19162d(int i11, String message) {
        AbstractC6405j.m14278f(message, "message");
        if (i11 >= 0) {
            message = "Unexpected JSON token at offset " + i11 + ": " + message;
        }
        AbstractC6405j.m14278f(message, "message");
        return new C9910i(message);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8354g m19163e(InterfaceC8354g interfaceC8354g, C5374f module) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        AbstractC6405j.m14278f(module, "module");
        if (!AbstractC6405j.m14274b(interfaceC8354g.mo17472f(), C8356i.f35405b)) {
            return interfaceC8354g.isInline() ? m19163e(interfaceC8354g.mo17479m(0), module) : interfaceC8354g;
        }
        AbstractC11744h6.m21048a(interfaceC8354g);
        return interfaceC8354g;
    }

    /* JADX INFO: renamed from: f */
    public static final byte m19164f(char c11) {
        if (c11 < '~') {
            return C9905d.f40577b[c11];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: g */
    public static final String m19165g(InterfaceC8354g interfaceC8354g, AbstractC9564c json) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        AbstractC6405j.m14278f(json, "json");
        for (Annotation annotation : interfaceC8354g.getAnnotations()) {
            if (annotation instanceof InterfaceC9571i) {
                return ((InterfaceC9571i) annotation).discriminator();
            }
        }
        return json.f39264a.f39293g;
    }

    /* JADX INFO: renamed from: h */
    public static final void m19166h(AbstractC9564c abstractC9564c, C0099k c0099k, InterfaceC7696a interfaceC7696a, Object obj) {
        EnumC9902a0 mode = EnumC9902a0.OBJ;
        C9925x[] c9925xArr = new C9925x[EnumC9902a0.m19157a().size()];
        AbstractC6405j.m14278f(mode, "mode");
        new C9925x(abstractC9564c.f39264a.f39290d ? new C9908g(c0099k, abstractC9564c) : new C0998f((Object) c0099k, 10, false), abstractC9564c, mode, c9925xArr).mo17926f(interfaceC7696a, obj);
    }

    /* JADX INFO: renamed from: i */
    public static final int m19167i(InterfaceC8354g interfaceC8354g, AbstractC9564c json, String name) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(name, "name");
        m19171m(interfaceC8354g, json);
        int iMo17475i = interfaceC8354g.mo17475i(name);
        if (iMo17475i != -3 || !json.f39264a.f39295i) {
            return iMo17475i;
        }
        C8055d c8055d = json.f39266c;
        C0270e c0270e = new C0270e(23, interfaceC8354g, json);
        c8055d.getClass();
        C9914m c9914m = f40586a;
        Object objM17142o = c8055d.m17142o(interfaceC8354g, c9914m);
        if (objM17142o == null) {
            objM17142o = c0270e.invoke();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c8055d.f34114a;
            Object concurrentHashMap2 = concurrentHashMap.get(interfaceC8354g);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(interfaceC8354g, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(c9914m, objM17142o);
        }
        Integer num = (Integer) ((Map) objM17142o).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: j */
    public static final int m19168j(InterfaceC8354g interfaceC8354g, AbstractC9564c json, String name, String suffix) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(suffix, "suffix");
        int iM19167i = m19167i(interfaceC8354g, json, name);
        if (iM19167i != -3) {
            return iM19167i;
        }
        throw new C7703h(interfaceC8354g.mo17473g() + " does not contain element with name '" + name + '\'' + suffix);
    }

    /* JADX INFO: renamed from: k */
    public static final void m19169k(C5031p c5031p, String str) {
        c5031p.m12513y(c5031p.f23746b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static final CharSequence m19170l(CharSequence charSequence, int i11) {
        AbstractC6405j.m14278f(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i11 != -1) {
                int i12 = i11 - 30;
                int i13 = i11 + 30;
                String str = i12 <= 0 ? "" : ".....";
                String str2 = i13 >= charSequence.length() ? "" : ".....";
                StringBuilder sbM170v = AbstractC0073a.m170v(str);
                if (i12 < 0) {
                    i12 = 0;
                }
                int length = charSequence.length();
                if (i13 > length) {
                    i13 = length;
                }
                sbM170v.append(charSequence.subSequence(i12, i13).toString());
                sbM170v.append(str2);
                return sbM170v.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: m */
    public static final void m19171m(InterfaceC8354g interfaceC8354g, AbstractC9564c json) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14274b(interfaceC8354g.mo17472f(), C8358k.f35407b);
    }

    /* JADX INFO: renamed from: n */
    public static final Object m19172n(AbstractC9564c abstractC9564c, String discriminator, C9586x c9586x, InterfaceC7696a interfaceC7696a) {
        AbstractC6405j.m14278f(abstractC9564c, "<this>");
        AbstractC6405j.m14278f(discriminator, "discriminator");
        return new C9916o(abstractC9564c, c9586x, discriminator, interfaceC7696a.getDescriptor()).mo17917r(interfaceC7696a);
    }

    /* JADX INFO: renamed from: o */
    public static final EnumC9902a0 m19173o(InterfaceC8354g desc, AbstractC9564c abstractC9564c) {
        AbstractC6405j.m14278f(desc, "desc");
        AbstractC11768j6 abstractC11768j6Mo17472f = desc.mo17472f();
        if (abstractC11768j6Mo17472f instanceof AbstractC8351d) {
            return EnumC9902a0.POLY_OBJ;
        }
        if (AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35408c)) {
            return EnumC9902a0.LIST;
        }
        if (!AbstractC6405j.m14274b(abstractC11768j6Mo17472f, C8358k.f35409d)) {
            return EnumC9902a0.OBJ;
        }
        InterfaceC8354g interfaceC8354gM19163e = m19163e(desc.mo17479m(0), abstractC9564c.f39265b);
        AbstractC11768j6 abstractC11768j6Mo17472f2 = interfaceC8354gM19163e.mo17472f();
        if ((abstractC11768j6Mo17472f2 instanceof AbstractC8353f) || AbstractC6405j.m14274b(abstractC11768j6Mo17472f2, C8357j.f35406b)) {
            return EnumC9902a0.MAP;
        }
        throw m19160b(interfaceC8354gM19163e);
    }

    /* JADX INFO: renamed from: p */
    public static final void m19174p(C5031p c5031p, Number number) {
        C5031p.m12479z(c5031p, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public static final String m19175q(byte b9) {
        if (b9 == 1) {
            return "quotation mark '\"'";
        }
        if (b9 == 2) {
            return "string escape sequence '\\'";
        }
        if (b9 == 4) {
            return "comma ','";
        }
        if (b9 == 5) {
            return "colon ':'";
        }
        if (b9 == 6) {
            return "start of the object '{'";
        }
        if (b9 == 7) {
            return "end of the object '}'";
        }
        if (b9 == 8) {
            return "start of the array '['";
        }
        if (b9 == 9) {
            return "end of the array ']'";
        }
        if (b9 == 10) {
            return "end of the input";
        }
        return b9 == 127 ? "invalid token" : "valid token";
    }

    /* JADX INFO: renamed from: r */
    public static final String m19176r(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19170l(str2, -1));
    }
}
