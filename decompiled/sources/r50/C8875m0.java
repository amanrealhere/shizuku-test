package r50;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p504vm.C10762a;
import p513vy.C10880s;
import p513vy.C10884w;

/* JADX INFO: renamed from: r50.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8875m0 {

    /* JADX INFO: renamed from: x */
    public static final Pattern f36981x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

    /* JADX INFO: renamed from: y */
    public static final Pattern f36982y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

    /* JADX INFO: renamed from: a */
    public final C10762a f36983a;

    /* JADX INFO: renamed from: b */
    public final Method f36984b;

    /* JADX INFO: renamed from: c */
    public final Annotation[] f36985c;

    /* JADX INFO: renamed from: d */
    public final Annotation[][] f36986d;

    /* JADX INFO: renamed from: e */
    public final Type[] f36987e;

    /* JADX INFO: renamed from: f */
    public boolean f36988f;

    /* JADX INFO: renamed from: g */
    public boolean f36989g;

    /* JADX INFO: renamed from: h */
    public boolean f36990h;

    /* JADX INFO: renamed from: i */
    public boolean f36991i;

    /* JADX INFO: renamed from: j */
    public boolean f36992j;

    /* JADX INFO: renamed from: k */
    public boolean f36993k;

    /* JADX INFO: renamed from: l */
    public boolean f36994l;

    /* JADX INFO: renamed from: m */
    public boolean f36995m;

    /* JADX INFO: renamed from: n */
    public String f36996n;

    /* JADX INFO: renamed from: o */
    public boolean f36997o;

    /* JADX INFO: renamed from: p */
    public boolean f36998p;

    /* JADX INFO: renamed from: q */
    public boolean f36999q;

    /* JADX INFO: renamed from: r */
    public String f37000r;

    /* JADX INFO: renamed from: s */
    public C10880s f37001s;

    /* JADX INFO: renamed from: t */
    public C10884w f37002t;

    /* JADX INFO: renamed from: u */
    public LinkedHashSet f37003u;

    /* JADX INFO: renamed from: v */
    public AbstractC8887s0[] f37004v;

    /* JADX INFO: renamed from: w */
    public boolean f37005w;

    public C8875m0(C10762a c10762a, Method method) {
        this.f36983a = c10762a;
        this.f36984b = method;
        this.f36985c = method.getAnnotations();
        this.f36987e = method.getGenericParameterTypes();
        this.f36986d = method.getParameterAnnotations();
    }

    /* JADX INFO: renamed from: a */
    public static Class m18145a(Class cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        return Short.TYPE == cls ? Short.class : cls;
    }

    /* JADX INFO: renamed from: b */
    public final void m18146b(String str, String str2, boolean z9) {
        String str3 = this.f36996n;
        Method method = this.f36984b;
        if (str3 != null) {
            throw AbstractC8887s0.m18166m(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }
        this.f36996n = str;
        this.f36997o = z9;
        if (str2.isEmpty()) {
            return;
        }
        int iIndexOf = str2.indexOf(63);
        Pattern pattern = f36981x;
        if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
            String strSubstring = str2.substring(iIndexOf + 1);
            if (pattern.matcher(strSubstring).find()) {
                throw AbstractC8887s0.m18166m(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
            }
        }
        this.f37000r = str2;
        Matcher matcher = pattern.matcher(str2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        this.f37003u = linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public final void m18147c(int i11, Type type) {
        if (AbstractC8887s0.m18163j(type)) {
            throw AbstractC8887s0.m18167n(this.f36984b, i11, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }
}
