package p475ub;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import p578y9.AbstractC12315b1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ub.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10345f {

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f41487d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final ConcurrentHashMap f41488e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final boolean f41489a;

    /* JADX INFO: renamed from: b */
    public final IdentityHashMap f41490b = new IdentityHashMap();

    /* JADX INFO: renamed from: c */
    public final List f41491c;

    public C10345f(Class cls, boolean z9) {
        this.f41489a = z9;
        AbstractC12580pf.m22108e((z9 && cls.isEnum()) ? false : true, "cannot ignore case on an enum: " + cls);
        TreeSet treeSet = new TreeSet(new C10344e());
        for (Field field : cls.getDeclaredFields()) {
            C10354o c10354oM19621c = C10354o.m19621c(field);
            if (c10354oM19621c != null) {
                String strIntern = c10354oM19621c.f41524d;
                strIntern = z9 ? strIntern.toLowerCase(Locale.US).intern() : strIntern;
                C10354o c10354o = (C10354o) this.f41490b.get(strIntern);
                AbstractC12315b1.m21845a(c10354o == null, "two fields have the same %sname <%s>: %s and %s", z9 ? "case-insensitive " : "", strIntern, field, c10354o == null ? null : c10354o.f41522b);
                this.f41490b.put(strIntern, c10354oM19621c);
                treeSet.add(strIntern);
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            C10345f c10345fM19605b = m19605b(superclass, z9);
            treeSet.addAll(c10345fM19605b.f41491c);
            for (Map.Entry entry : c10345fM19605b.f41490b.entrySet()) {
                String str = (String) entry.getKey();
                if (!this.f41490b.containsKey(str)) {
                    this.f41490b.put(str, entry.getValue());
                }
            }
        }
        this.f41491c = treeSet.isEmpty() ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(treeSet));
    }

    /* JADX INFO: renamed from: b */
    public static C10345f m19605b(Class cls, boolean z9) {
        if (cls == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = z9 ? f41488e : f41487d;
        C10345f c10345f = (C10345f) concurrentHashMap.get(cls);
        if (c10345f != null) {
            return c10345f;
        }
        C10345f c10345f2 = new C10345f(cls, z9);
        C10345f c10345f3 = (C10345f) concurrentHashMap.putIfAbsent(cls, c10345f2);
        return c10345f3 == null ? c10345f2 : c10345f3;
    }

    /* JADX INFO: renamed from: a */
    public final C10354o m19606a(String str) {
        if (str != null) {
            if (this.f41489a) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return (C10354o) this.f41490b.get(str);
    }
}
