package p373pc;

import java.util.HashMap;

/* JADX INFO: renamed from: pc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8216a implements Comparable {

    /* JADX INFO: renamed from: e */
    public static final HashMap f34645e = new HashMap(500);

    /* JADX INFO: renamed from: a */
    public final String f34646a;

    /* JADX INFO: renamed from: b */
    public final C8218c f34647b;

    /* JADX INFO: renamed from: c */
    public final C8217b f34648c;

    /* JADX INFO: renamed from: d */
    public C8217b f34649d;

    public C8216a(String str, C8218c c8218c, C8217b c8217b) {
        if (str == null) {
            throw new NullPointerException("descriptor == null");
        }
        if (c8218c == null) {
            throw new NullPointerException("returnType == null");
        }
        this.f34646a = str;
        this.f34647b = c8218c;
        this.f34648c = c8217b;
        this.f34649d = null;
    }

    /* JADX INFO: renamed from: c */
    public static C8216a m17313c(String str) {
        C8216a c8216a;
        int i11;
        if (str == null) {
            throw new NullPointerException("descriptor == null");
        }
        HashMap map = f34645e;
        synchronized (map) {
            c8216a = (C8216a) map.get(str);
        }
        if (c8216a != null) {
            return c8216a;
        }
        int length = str.length();
        if (str.charAt(0) != '(') {
            throw new IllegalArgumentException("bad descriptor");
        }
        int i12 = 0;
        int i13 = 1;
        while (true) {
            if (i13 >= length) {
                i13 = 0;
                break;
            }
            char cCharAt = str.charAt(i13);
            if (cCharAt == ')') {
                break;
            }
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                i12++;
            }
            i13++;
        }
        if (i13 == 0 || i13 == length - 1) {
            throw new IllegalArgumentException("bad descriptor");
        }
        if (str.indexOf(41, i13 + 1) != -1) {
            throw new IllegalArgumentException("bad descriptor");
        }
        C8218c[] c8218cArr = new C8218c[i12];
        int i14 = 0;
        int i15 = 1;
        while (true) {
            char cCharAt2 = str.charAt(i15);
            if (cCharAt2 == ')') {
                String strSubstring = str.substring(i15 + 1);
                HashMap map2 = C8218c.f34699f;
                try {
                    C8218c c8218cM17320g = strSubstring.equals("V") ? C8218c.f34695V1 : C8218c.m17320g(strSubstring);
                    C8217b c8217b = new C8217b(i14);
                    for (int i16 = 0; i16 < i14; i16++) {
                        c8217b.m17673e(i16, c8218cArr[i16]);
                    }
                    return m17314d(new C8216a(str, c8218cM17320g, c8217b));
                } catch (NullPointerException unused) {
                    throw new NullPointerException("descriptor == null");
                }
            }
            int i17 = i15;
            while (cCharAt2 == '[') {
                i17++;
                cCharAt2 = str.charAt(i17);
            }
            if (cCharAt2 == 'L') {
                int iIndexOf = str.indexOf(59, i17);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("bad descriptor");
                }
                i11 = iIndexOf + 1;
            } else {
                i11 = i17 + 1;
            }
            c8218cArr[i14] = C8218c.m17320g(str.substring(i15, i11));
            i14++;
            i15 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C8216a m17314d(C8216a c8216a) {
        HashMap map = f34645e;
        synchronized (map) {
            try {
                String str = c8216a.f34646a;
                C8216a c8216a2 = (C8216a) map.get(str);
                if (c8216a2 != null) {
                    return c8216a2;
                }
                map.put(str, c8216a);
                return c8216a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C8216a c8216a) {
        if (this != c8216a) {
            C8218c c8218c = c8216a.f34647b;
            C8217b c8217b = c8216a.f34648c;
            int iCompareTo = this.f34647b.f34720a.compareTo(c8218c.f34720a);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            C8217b c8217b2 = this.f34648c;
            int length = c8217b2.f36185b.length;
            int length2 = c8217b.f36185b.length;
            int iMin = Math.min(length, length2);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iCompareTo2 = ((C8218c) c8217b2.m17672d(i11)).f34720a.compareTo(((C8218c) c8217b.m17672d(i11)).f34720a);
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
            }
            if (length < length2) {
                return -1;
            }
            if (length > length2) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final C8217b m17316b() {
        if (this.f34649d == null) {
            C8217b c8217b = this.f34648c;
            int length = c8217b.f36185b.length;
            C8217b c8217b2 = new C8217b(length);
            boolean z9 = false;
            for (int i11 = 0; i11 < length; i11++) {
                C8218c c8218c = (C8218c) c8217b.m17672d(i11);
                int i12 = c8218c.f34721b;
                if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 6 || i12 == 8) {
                    c8218c = C8218c.f34696X;
                    z9 = true;
                }
                c8217b2.m17673e(i11, c8218c);
            }
            if (z9) {
                c8217b = c8217b2;
            }
            this.f34649d = c8217b;
        }
        return this.f34649d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8216a)) {
            return false;
        }
        return this.f34646a.equals(((C8216a) obj).f34646a);
    }

    public final int hashCode() {
        return this.f34646a.hashCode();
    }

    public final String toString() {
        return this.f34646a;
    }
}
