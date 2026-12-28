package p610zc;

import ad.InterfaceC0240a;
import androidx.fragment.app.C0422a2;
import bd.AbstractC1112h;
import bd.C1108d;
import cd.C1671p;
import cd.C1677r;
import cd.C1684u;
import cd.C1688w;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import gd.C5130a;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p016an.C0275a;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.C5415d;
import p193hd.EnumC5413b;

/* JADX INFO: renamed from: zc.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13107k {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal f48280a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f48281b;

    /* JADX INFO: renamed from: c */
    public final C0275a f48282c;

    /* JADX INFO: renamed from: d */
    public final C1671p f48283d;

    /* JADX INFO: renamed from: e */
    public final List f48284e;

    /* JADX INFO: renamed from: f */
    public final C1108d f48285f;

    /* JADX INFO: renamed from: g */
    public final boolean f48286g;

    /* JADX INFO: renamed from: h */
    public final C13105i f48287h;

    /* JADX INFO: renamed from: i */
    public final EnumC13122z f48288i;

    /* JADX INFO: renamed from: j */
    public final List f48289j;

    /* JADX INFO: renamed from: k */
    public final List f48290k;

    /* JADX INFO: renamed from: l */
    public final List f48291l;

    public C13107k() {
        this(C13108l.f48298w);
    }

    /* JADX INFO: renamed from: a */
    public final Object m22568a(JsonElement jsonElement, C5130a c5130a) {
        if (jsonElement == null) {
            return null;
        }
        C1684u c1684u = new C1684u(C1684u.f6701l2);
        c1684u.f6703h2 = new Object[32];
        c1684u.f6704i2 = 0;
        c1684u.f6705j2 = new String[32];
        c1684u.f6706k2 = new int[32];
        c1684u.m3521x0(jsonElement);
        return m22569b(c1684u, c5130a);
    }

    /* JADX INFO: renamed from: b */
    public final Object m22569b(C5412a c5412a, C5130a c5130a) {
        boolean z9;
        EnumC13122z enumC13122z = c5412a.f25086b;
        EnumC13122z enumC13122z2 = this.f48288i;
        if (enumC13122z2 != null) {
            c5412a.f25086b = enumC13122z2;
        } else if (enumC13122z == EnumC13122z.LEGACY_STRICT) {
            c5412a.m12942j0(EnumC13122z.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        try {
                            c5412a.mo3509g0();
                            z9 = false;
                            try {
                                AbstractC13102g0 abstractC13102g0M22573f = m22573f(c5130a);
                                Object objMo2771b = abstractC13102g0M22573f.mo2771b(c5412a);
                                Class clsM2787m = AbstractC1112h.m2787m(c5130a.getRawType());
                                if (objMo2771b != null && !clsM2787m.isInstance(objMo2771b)) {
                                    throw new ClassCastException("Type adapter '" + abstractC13102g0M22573f + "' returned wrong type; requested " + c5130a.getRawType() + " but got instance of " + objMo2771b.getClass() + "\nVerify that the adapter was registered for the correct type.");
                                }
                                c5412a.m12942j0(enumC13122z);
                                return objMo2771b;
                            } catch (EOFException e2) {
                                e = e2;
                                if (!z9) {
                                    throw new C13117u(e);
                                }
                                c5412a.m12942j0(enumC13122z);
                                return null;
                            }
                        } catch (Throwable th2) {
                            c5412a.m12942j0(enumC13122z);
                            throw th2;
                        }
                    } catch (EOFException e11) {
                        e = e11;
                        z9 = true;
                    }
                } catch (IOException e12) {
                    throw new C13117u(e12);
                }
            } catch (IllegalStateException e13) {
                throw new C13117u(e13);
            }
        } catch (AssertionError e14) {
            throw new AssertionError("AssertionError (GSON 2.14.0): " + e14.getMessage(), e14);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m22570c(Reader reader, C5130a c5130a) {
        C5412a c5412a = new C5412a(reader);
        EnumC13122z enumC13122z = this.f48288i;
        if (enumC13122z == null) {
            enumC13122z = EnumC13122z.LEGACY_STRICT;
        }
        c5412a.m12942j0(enumC13122z);
        Object objM22569b = m22569b(c5412a, c5130a);
        if (objM22569b != null) {
            try {
                if (c5412a.mo3509g0() != EnumC5413b.END_DOCUMENT) {
                    throw new C13117u("JSON document was not fully consumed.");
                }
            } catch (C5415d e2) {
                throw new C13117u(e2);
            } catch (IOException e11) {
                throw new C13111o(e11);
            }
        }
        return objM22569b;
    }

    /* JADX INFO: renamed from: d */
    public final Object m22571d(String str, Class cls) {
        C5130a c5130a = C5130a.get(cls);
        if (str == null) {
            return null;
        }
        return m22570c(new StringReader(str), c5130a);
    }

    /* JADX INFO: renamed from: e */
    public final Object m22572e(String str, Type type) {
        C5130a<?> c5130a = C5130a.get(type);
        if (str == null) {
            return null;
        }
        return m22570c(new StringReader(str), c5130a);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC13102g0 m22573f(C5130a c5130a) {
        boolean z9;
        Objects.requireNonNull(c5130a, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f48281b;
        AbstractC13102g0 abstractC13102g0 = (AbstractC13102g0) concurrentHashMap.get(c5130a);
        if (abstractC13102g0 != null) {
            return abstractC13102g0;
        }
        ThreadLocal threadLocal = this.f48280a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z9 = true;
        } else {
            AbstractC13102g0 abstractC13102g1 = (AbstractC13102g0) map.get(c5130a);
            if (abstractC13102g1 != null) {
                return abstractC13102g1;
            }
            z9 = false;
        }
        try {
            C13106j c13106j = new C13106j();
            map.put(c5130a, c13106j);
            Iterator it = this.f48284e.iterator();
            AbstractC13102g0 abstractC13102g0Mo2773a = null;
            while (it.hasNext()) {
                abstractC13102g0Mo2773a = ((InterfaceC13104h0) it.next()).mo2773a(this, c5130a);
                if (abstractC13102g0Mo2773a != null) {
                    if (c13106j.f48279a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    c13106j.f48279a = abstractC13102g0Mo2773a;
                    map.put(c5130a, abstractC13102g0Mo2773a);
                    break;
                }
            }
            if (z9) {
                threadLocal.remove();
            }
            if (abstractC13102g0Mo2773a != null) {
                if (z9) {
                    concurrentHashMap.putAll(map);
                }
                return abstractC13102g0Mo2773a;
            }
            throw new IllegalArgumentException("GSON (2.14.0) cannot handle " + c5130a);
        } catch (Throwable th2) {
            if (z9) {
                threadLocal.remove();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC13102g0 m22574g(Class cls) {
        return m22573f(C5130a.get(cls));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX INFO: renamed from: h */
    public final AbstractC13102g0 m22575h(InterfaceC13104h0 interfaceC13104h0, C5130a c5130a) {
        Objects.requireNonNull(interfaceC13104h0, "skipPast must not be null");
        Objects.requireNonNull(c5130a, "type must not be null");
        C1671p c1671p = this.f48283d;
        c1671p.getClass();
        ConcurrentHashMap concurrentHashMap = c1671p.f6663b;
        if (interfaceC13104h0 == C1671p.f6660c) {
            interfaceC13104h0 = c1671p;
        } else {
            Class rawType = c5130a.getRawType();
            InterfaceC13104h0 interfaceC13104h1 = (InterfaceC13104h0) concurrentHashMap.get(rawType);
            if (interfaceC13104h1 == null) {
                InterfaceC0240a interfaceC0240a = (InterfaceC0240a) rawType.getAnnotation(InterfaceC0240a.class);
                if (interfaceC0240a != null) {
                    Class clsValue = interfaceC0240a.value();
                    if (InterfaceC13104h0.class.isAssignableFrom(clsValue)) {
                        InterfaceC13104h0 interfaceC13104h2 = (InterfaceC13104h0) c1671p.f6662a.m586i(C5130a.get(clsValue), true).mo571b();
                        InterfaceC13104h0 interfaceC13104h3 = (InterfaceC13104h0) concurrentHashMap.putIfAbsent(rawType, interfaceC13104h2);
                        if (interfaceC13104h3 != null) {
                            interfaceC13104h2 = interfaceC13104h3;
                        }
                        if (interfaceC13104h2 == interfaceC13104h0) {
                            interfaceC13104h0 = c1671p;
                        }
                    }
                }
            } else if (interfaceC13104h1 == interfaceC13104h0) {
                interfaceC13104h0 = c1671p;
            }
        }
        boolean z9 = false;
        for (InterfaceC13104h0 interfaceC13104h4 : this.f48284e) {
            if (z9) {
                AbstractC13102g0 abstractC13102g0Mo2773a = interfaceC13104h4.mo2773a(this, c5130a);
                if (abstractC13102g0Mo2773a != null) {
                    return abstractC13102g0Mo2773a;
                }
            } else if (interfaceC13104h4 == interfaceC13104h0) {
                z9 = true;
            }
        }
        if (!z9) {
            return m22573f(c5130a);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + c5130a);
    }

    /* JADX INFO: renamed from: i */
    public final C5414c m22576i(Writer writer) {
        C5414c c5414c = new C5414c(writer);
        c5414c.m12958y(this.f48287h);
        c5414c.f25096L = this.f48286g;
        EnumC13122z enumC13122z = this.f48288i;
        if (enumC13122z == null) {
            enumC13122z = EnumC13122z.LEGACY_STRICT;
        }
        c5414c.m12951D(enumC13122z);
        c5414c.f25098Q = false;
        return c5414c;
    }

    /* JADX INFO: renamed from: j */
    public final String m22577j(Object obj) {
        if (obj == null) {
            C13112p c13112p = C13112p.f48317a;
            StringBuilder sb2 = new StringBuilder();
            try {
                m22578k(c13112p, m22576i(new C0422a2(sb2)));
                return sb2.toString();
            } catch (IOException e2) {
                throw new C13111o(e2);
            }
        }
        Class<?> cls = obj.getClass();
        StringBuilder sb3 = new StringBuilder();
        try {
            m22579l(obj, cls, m22576i(new C0422a2(sb3)));
            return sb3.toString();
        } catch (IOException e11) {
            throw new C13111o(e11);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m22578k(JsonElement jsonElement, C5414c c5414c) {
        EnumC13122z enumC13122z = c5414c.f25095H;
        boolean z9 = c5414c.f25096L;
        boolean z11 = c5414c.f25098Q;
        c5414c.f25096L = this.f48286g;
        c5414c.f25098Q = false;
        EnumC13122z enumC13122z2 = this.f48288i;
        if (enumC13122z2 != null) {
            c5414c.f25095H = enumC13122z2;
        } else if (enumC13122z == EnumC13122z.LEGACY_STRICT) {
            c5414c.m12951D(EnumC13122z.LENIENT);
        }
        try {
            try {
                C1677r.f6667a.getClass();
                C1677r.m3497g(jsonElement, c5414c);
                c5414c.m12951D(enumC13122z);
                c5414c.f25096L = z9;
                c5414c.f25098Q = z11;
            } catch (IOException e2) {
                throw new C13111o(e2);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            c5414c.m12951D(enumC13122z);
            c5414c.f25096L = z9;
            c5414c.f25098Q = z11;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22579l(Object obj, Type type, C5414c c5414c) {
        AbstractC13102g0 abstractC13102g0M22573f = m22573f(C5130a.get(type));
        EnumC13122z enumC13122z = c5414c.f25095H;
        EnumC13122z enumC13122z2 = this.f48288i;
        if (enumC13122z2 != null) {
            c5414c.f25095H = enumC13122z2;
        } else if (enumC13122z == EnumC13122z.LEGACY_STRICT) {
            c5414c.m12951D(EnumC13122z.LENIENT);
        }
        boolean z9 = c5414c.f25096L;
        boolean z11 = c5414c.f25098Q;
        c5414c.f25096L = this.f48286g;
        c5414c.f25098Q = false;
        try {
            try {
                try {
                    abstractC13102g0M22573f.mo2772c(c5414c, obj);
                    c5414c.m12951D(enumC13122z);
                    c5414c.f25096L = z9;
                    c5414c.f25098Q = z11;
                } catch (IOException e2) {
                    throw new C13111o(e2);
                }
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.14.0): " + e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            c5414c.m12951D(enumC13122z);
            c5414c.f25096L = z9;
            c5414c.f25098Q = z11;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final JsonElement m22580m(Object obj) {
        if (obj == null) {
            return C13112p.f48317a;
        }
        Type type = obj.getClass();
        C1688w c1688w = new C1688w();
        m22579l(obj, type, c1688w);
        ArrayList arrayList = c1688w.f6709V1;
        if (arrayList.isEmpty()) {
            return c1688w.f6711i2;
        }
        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f48284e + ",instanceCreators:" + this.f48282c + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }

    public C13107k(C13108l c13108l) {
        this.f48280a = new ThreadLocal();
        this.f48281b = new ConcurrentHashMap();
        this.f48285f = c13108l.f48300a;
        HashMap map = new HashMap(c13108l.f48303d);
        this.f48286g = c13108l.f48309j;
        this.f48287h = c13108l.f48310k;
        this.f48288i = c13108l.f48311l;
        boolean z9 = c13108l.f48312m;
        this.f48289j = C13108l.m22581b(c13108l.f48304e);
        this.f48290k = C13108l.m22581b(c13108l.f48305f);
        List listM22581b = C13108l.m22581b(c13108l.f48315p);
        this.f48291l = listM22581b;
        if (c13108l == C13108l.f48298w) {
            this.f48282c = C13108l.f48296u;
            this.f48283d = C13108l.f48297v;
            this.f48284e = C13108l.f48299x;
        } else {
            C0275a c0275a = new C0275a(map, z9, listM22581b);
            this.f48282c = c0275a;
            C1671p c1671p = new C1671p(c0275a);
            this.f48283d = c1671p;
            this.f48284e = c13108l.m22582a(c0275a, c1671p);
        }
    }
}
