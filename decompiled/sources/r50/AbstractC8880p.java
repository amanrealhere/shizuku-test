package r50;

import bd.C1110f;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.Response;
import p031b8.C1080c;
import p504vm.C10762a;
import p513vy.AbstractC10855c;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.C10884w;
import p513vy.C10885x;
import p513vy.InterfaceC10859e;
import t50.InterfaceC9723a;
import t50.InterfaceC9724b;
import t50.InterfaceC9725c;
import t50.InterfaceC9726d;
import t50.InterfaceC9727e;
import t50.InterfaceC9728f;
import t50.InterfaceC9729g;
import t50.InterfaceC9730h;
import t50.InterfaceC9731i;
import t50.InterfaceC9732j;
import t50.InterfaceC9733k;
import t50.InterfaceC9734l;
import t50.InterfaceC9735m;
import t50.InterfaceC9736n;
import t50.InterfaceC9737o;
import t50.InterfaceC9738p;
import t50.InterfaceC9739q;
import t50.InterfaceC9740r;
import t50.InterfaceC9741s;
import t50.InterfaceC9742t;
import t50.InterfaceC9743u;
import t50.InterfaceC9744v;
import t50.InterfaceC9746x;
import t50.InterfaceC9747y;

/* JADX INFO: renamed from: r50.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8880p {

    /* JADX INFO: renamed from: a */
    public final C8877n0 f37024a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10859e f37025b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8870k f37026c;

    public AbstractC8880p(C8877n0 c8877n0, InterfaceC10859e interfaceC10859e, InterfaceC8870k interfaceC8870k) {
        this.f37024a = c8877n0;
        this.f37025b = interfaceC10859e;
        this.f37026c = interfaceC8870k;
    }

    /* JADX WARN: Code duplicated, block: B:388:0x0902 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x0904  */
    /* JADX WARN: Code duplicated, block: B:592:0x091b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0906 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static AbstractC8880p m18149b(C10762a c10762a, Method method) {
        Type genericReturnType;
        boolean z9;
        boolean z11;
        boolean z12;
        char c11;
        AbstractC8887s0 abstractC8887s0;
        int i11;
        int i12;
        int i13;
        AbstractC8887s0[] abstractC8887s0Arr;
        int i14;
        AbstractC8887s0 c8865h0;
        AbstractC8887s0 c8857d0;
        C8893y c8893y;
        C8893y c8893y2;
        char c12;
        C8875m0 c8875m0 = new C8875m0(c10762a, method);
        Annotation[] annotationArr = c8875m0.f36985c;
        int length = annotationArr.length;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            char c13 = 2;
            String str = "HEAD";
            boolean z13 = true;
            if (i16 >= length) {
                if (c8875m0.f36996n == null) {
                    throw AbstractC8887s0.m18166m(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!c8875m0.f36997o) {
                    if (c8875m0.f36999q) {
                        throw AbstractC8887s0.m18166m(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (c8875m0.f36998p) {
                        throw AbstractC8887s0.m18166m(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = c8875m0.f36986d;
                int length2 = annotationArr2.length;
                c8875m0.f37004v = new AbstractC8887s0[length2];
                int i17 = length2 - 1;
                int i18 = 0;
                while (i18 < length2) {
                    AbstractC8887s0[] abstractC8887s0Arr2 = c8875m0.f37004v;
                    Type type = c8875m0.f36987e[i18];
                    Annotation[] annotationArr3 = annotationArr2[i18];
                    int i19 = i18 == i17 ? 1 : i15;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        int i21 = i15;
                        abstractC8887s0 = null;
                        while (i21 < length3) {
                            Annotation annotation = annotationArr3[i21];
                            Annotation[][] annotationArr4 = annotationArr2;
                            int i22 = length2;
                            if (annotation instanceof InterfaceC9747y) {
                                c8875m0.m18147c(i18, type);
                                if (c8875m0.f36995m) {
                                    throw AbstractC8887s0.m18167n(method, i18, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (c8875m0.f36991i) {
                                    throw AbstractC8887s0.m18167n(method, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (c8875m0.f36992j) {
                                    throw AbstractC8887s0.m18167n(method, i18, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (c8875m0.f36993k) {
                                    throw AbstractC8887s0.m18167n(method, i18, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (c8875m0.f36994l) {
                                    throw AbstractC8887s0.m18167n(method, i18, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (c8875m0.f37000r != null) {
                                    throw AbstractC8887s0.m18167n(method, i18, "@Url cannot be used with @%s URL", c8875m0.f36996n);
                                }
                                c8875m0.f36995m = true;
                                if (type != C10882u.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw AbstractC8887s0.m18167n(method, i18, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                c8865h0 = new C8855c0(method, i18, 1);
                                i11 = i21;
                            } else {
                                i11 = i21;
                                boolean z14 = annotation instanceof InterfaceC9741s;
                                C10762a c10762a2 = c8875m0.f36983a;
                                if (z14) {
                                    c8875m0.m18147c(i18, type);
                                    if (c8875m0.f36992j) {
                                        throw AbstractC8887s0.m18167n(method, i18, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (c8875m0.f36993k) {
                                        throw AbstractC8887s0.m18167n(method, i18, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (c8875m0.f36994l) {
                                        throw AbstractC8887s0.m18167n(method, i18, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (c8875m0.f36995m) {
                                        throw AbstractC8887s0.m18167n(method, i18, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (c8875m0.f37000r == null) {
                                        throw AbstractC8887s0.m18167n(method, i18, "@Path can only be used with relative url on @%s", c8875m0.f36996n);
                                    }
                                    c8875m0.f36991i = true;
                                    InterfaceC9741s interfaceC9741s = (InterfaceC9741s) annotation;
                                    String strValue = interfaceC9741s.value();
                                    if (!C8875m0.f36982y.matcher(strValue).matches()) {
                                        throw AbstractC8887s0.m18167n(method, i18, "@Path parameter name must match %s. Found: %s", C8875m0.f36981x.pattern(), strValue);
                                    }
                                    if (!c8875m0.f37003u.contains(strValue)) {
                                        throw AbstractC8887s0.m18167n(method, i18, "URL \"%s\" does not contain \"{%s}\".", c8875m0.f37000r, strValue);
                                    }
                                    c10762a2.m20100O(type, annotationArr3);
                                    c8865h0 = new C8859e0(c8875m0.f36984b, i18, strValue, interfaceC9741s.encoded());
                                } else {
                                    i12 = i17;
                                    i13 = length3;
                                    if (annotation instanceof InterfaceC9742t) {
                                        c8875m0.m18147c(i18, type);
                                        InterfaceC9742t interfaceC9742t = (InterfaceC9742t) annotation;
                                        String strValue2 = interfaceC9742t.value();
                                        boolean zEncoded = interfaceC9742t.encoded();
                                        abstractC8887s0Arr = abstractC8887s0Arr2;
                                        Class clsM18161h = AbstractC8887s0.m18161h(type);
                                        i14 = i19;
                                        c8875m0.f36992j = true;
                                        if (!Iterable.class.isAssignableFrom(clsM18161h)) {
                                            if (clsM18161h.isArray()) {
                                                c10762a2.m20100O(C8875m0.m18145a(clsM18161h.getComponentType()), annotationArr3);
                                                c12 = 2;
                                                c8865h0 = new C8893y(new C8851a0(2, strValue2, zEncoded), 1);
                                            } else {
                                                c12 = 2;
                                                c10762a2.m20100O(type, annotationArr3);
                                                c8865h0 = new C8851a0(2, strValue2, zEncoded);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw AbstractC8887s0.m18167n(method, i18, clsM18161h.getSimpleName() + " must include generic type (e.g., " + clsM18161h.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            c10762a2.m20100O(AbstractC8887s0.m18160g(0, (ParameterizedType) type), annotationArr3);
                                            c8893y2 = new C8893y(new C8851a0(2, strValue2, zEncoded), 0);
                                            c8865h0 = c8893y2;
                                        }
                                    } else {
                                        abstractC8887s0Arr = abstractC8887s0Arr2;
                                        i14 = i19;
                                        if (annotation instanceof InterfaceC9744v) {
                                            c8875m0.m18147c(i18, type);
                                            boolean zEncoded2 = ((InterfaceC9744v) annotation).encoded();
                                            Class clsM18161h2 = AbstractC8887s0.m18161h(type);
                                            c8875m0.f36993k = true;
                                            if (Iterable.class.isAssignableFrom(clsM18161h2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw AbstractC8887s0.m18167n(method, i18, clsM18161h2.getSimpleName() + " must include generic type (e.g., " + clsM18161h2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                c10762a2.m20100O(AbstractC8887s0.m18160g(0, (ParameterizedType) type), annotationArr3);
                                                c8893y2 = new C8893y(new C8861f0(zEncoded2), 0);
                                            } else if (clsM18161h2.isArray()) {
                                                c10762a2.m20100O(C8875m0.m18145a(clsM18161h2.getComponentType()), annotationArr3);
                                                c8893y2 = new C8893y(new C8861f0(zEncoded2), 1);
                                            } else {
                                                c10762a2.m20100O(type, annotationArr3);
                                                c8865h0 = new C8861f0(zEncoded2);
                                            }
                                            c8865h0 = c8893y2;
                                        } else if (annotation instanceof InterfaceC9743u) {
                                            c8875m0.m18147c(i18, type);
                                            Class clsM18161h3 = AbstractC8887s0.m18161h(type);
                                            c8875m0.f36994l = true;
                                            if (!Map.class.isAssignableFrom(clsM18161h3)) {
                                                throw AbstractC8887s0.m18167n(method, i18, "@QueryMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeM18162i = AbstractC8887s0.m18162i(type, clsM18161h3);
                                            if (!(typeM18162i instanceof ParameterizedType)) {
                                                throw AbstractC8887s0.m18167n(method, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType = (ParameterizedType) typeM18162i;
                                            Type typeM18160g = AbstractC8887s0.m18160g(0, parameterizedType);
                                            if (String.class != typeM18160g) {
                                                throw AbstractC8887s0.m18167n(method, i18, "@QueryMap keys must be of type String: " + typeM18160g, new Object[0]);
                                            }
                                            c10762a2.m20100O(AbstractC8887s0.m18160g(1, parameterizedType), annotationArr3);
                                            c8865h0 = new C8853b0(i18, 2, method, ((InterfaceC9743u) annotation).encoded());
                                            str = str;
                                        } else {
                                            str = str;
                                            if (annotation instanceof InterfaceC9731i) {
                                                c8875m0.m18147c(i18, type);
                                                InterfaceC9731i interfaceC9731i = (InterfaceC9731i) annotation;
                                                String strValue3 = interfaceC9731i.value();
                                                Class clsM18161h4 = AbstractC8887s0.m18161h(type);
                                                if (Iterable.class.isAssignableFrom(clsM18161h4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw AbstractC8887s0.m18167n(method, i18, clsM18161h4.getSimpleName() + " must include generic type (e.g., " + clsM18161h4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    c10762a2.m20100O(AbstractC8887s0.m18160g(0, (ParameterizedType) type), annotationArr3);
                                                    c8857d0 = new C8893y(new C8851a0(1, strValue3, interfaceC9731i.allowUnsafeNonAsciiValues()), 0);
                                                } else if (clsM18161h4.isArray()) {
                                                    c10762a2.m20100O(C8875m0.m18145a(clsM18161h4.getComponentType()), annotationArr3);
                                                    c8857d0 = new C8893y(new C8851a0(1, strValue3, interfaceC9731i.allowUnsafeNonAsciiValues()), 1);
                                                } else {
                                                    c10762a2.m20100O(type, annotationArr3);
                                                    c8865h0 = new C8851a0(1, strValue3, interfaceC9731i.allowUnsafeNonAsciiValues());
                                                }
                                                c8865h0 = c8857d0;
                                            } else if (annotation instanceof InterfaceC9732j) {
                                                if (type == C10880s.class) {
                                                    c8865h0 = new C8855c0(method, i18, 0);
                                                } else {
                                                    c8875m0.m18147c(i18, type);
                                                    Class clsM18161h5 = AbstractC8887s0.m18161h(type);
                                                    if (!Map.class.isAssignableFrom(clsM18161h5)) {
                                                        throw AbstractC8887s0.m18167n(method, i18, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeM18162i2 = AbstractC8887s0.m18162i(type, clsM18161h5);
                                                    if (!(typeM18162i2 instanceof ParameterizedType)) {
                                                        throw AbstractC8887s0.m18167n(method, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeM18162i2;
                                                    Type typeM18160g2 = AbstractC8887s0.m18160g(0, parameterizedType2);
                                                    if (String.class != typeM18160g2) {
                                                        throw AbstractC8887s0.m18167n(method, i18, "@HeaderMap keys must be of type String: " + typeM18160g2, new Object[0]);
                                                    }
                                                    c10762a2.m20100O(AbstractC8887s0.m18160g(1, parameterizedType2), annotationArr3);
                                                    c8865h0 = new C8853b0(i18, 1, method, ((InterfaceC9732j) annotation).allowUnsafeNonAsciiValues());
                                                }
                                            } else if (annotation instanceof InterfaceC9725c) {
                                                c8875m0.m18147c(i18, type);
                                                if (!c8875m0.f36998p) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                InterfaceC9725c interfaceC9725c = (InterfaceC9725c) annotation;
                                                String strValue4 = interfaceC9725c.value();
                                                boolean zEncoded3 = interfaceC9725c.encoded();
                                                c8875m0.f36988f = true;
                                                Class clsM18161h6 = AbstractC8887s0.m18161h(type);
                                                if (Iterable.class.isAssignableFrom(clsM18161h6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw AbstractC8887s0.m18167n(method, i18, clsM18161h6.getSimpleName() + " must include generic type (e.g., " + clsM18161h6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    c10762a2.m20100O(AbstractC8887s0.m18160g(0, (ParameterizedType) type), annotationArr3);
                                                    c8857d0 = new C8893y(new C8851a0(0, strValue4, zEncoded3), 0);
                                                } else if (clsM18161h6.isArray()) {
                                                    c10762a2.m20100O(C8875m0.m18145a(clsM18161h6.getComponentType()), annotationArr3);
                                                    c8857d0 = new C8893y(new C8851a0(0, strValue4, zEncoded3), 1);
                                                } else {
                                                    c10762a2.m20100O(type, annotationArr3);
                                                    c8865h0 = new C8851a0(0, strValue4, zEncoded3);
                                                }
                                                c8865h0 = c8857d0;
                                            } else if (annotation instanceof InterfaceC9726d) {
                                                c8875m0.m18147c(i18, type);
                                                if (!c8875m0.f36998p) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsM18161h7 = AbstractC8887s0.m18161h(type);
                                                if (!Map.class.isAssignableFrom(clsM18161h7)) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeM18162i3 = AbstractC8887s0.m18162i(type, clsM18161h7);
                                                if (!(typeM18162i3 instanceof ParameterizedType)) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeM18162i3;
                                                int i23 = 0;
                                                Type typeM18160g3 = AbstractC8887s0.m18160g(0, parameterizedType3);
                                                if (String.class != typeM18160g3) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@FieldMap keys must be of type String: " + typeM18160g3, new Object[0]);
                                                }
                                                c10762a2.m20100O(AbstractC8887s0.m18160g(1, parameterizedType3), annotationArr3);
                                                c8875m0.f36988f = true;
                                                c8865h0 = new C8853b0(i18, i23, method, ((InterfaceC9726d) annotation).encoded());
                                            } else if (annotation instanceof InterfaceC9739q) {
                                                c8875m0.m18147c(i18, type);
                                                if (!c8875m0.f36999q) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                InterfaceC9739q interfaceC9739q = (InterfaceC9739q) annotation;
                                                c8875m0.f36989g = true;
                                                String strValue5 = interfaceC9739q.value();
                                                Class clsM18161h8 = AbstractC8887s0.m18161h(type);
                                                if (strValue5.isEmpty()) {
                                                    boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsM18161h8);
                                                    C8863g0 c8863g0 = C8863g0.f36955d;
                                                    if (zIsAssignableFrom) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw AbstractC8887s0.m18167n(method, i18, clsM18161h8.getSimpleName() + " must include generic type (e.g., " + clsM18161h8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        if (!C10885x.class.isAssignableFrom(AbstractC8887s0.m18161h(AbstractC8887s0.m18160g(0, (ParameterizedType) type)))) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        c8865h0 = new C8893y(c8863g0, 0);
                                                    } else if (clsM18161h8.isArray()) {
                                                        if (!C10885x.class.isAssignableFrom(clsM18161h8.getComponentType())) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        c8865h0 = new C8893y(c8863g0, 1);
                                                    } else {
                                                        if (!C10885x.class.isAssignableFrom(clsM18161h8)) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                        c8865h0 = c8863g0;
                                                    }
                                                } else {
                                                    C10880s c10880sM20241g = AbstractC10855c.m20241g("Content-Disposition", AbstractC2834b.m8493j("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", interfaceC9739q.encoding());
                                                    if (Iterable.class.isAssignableFrom(clsM18161h8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw AbstractC8887s0.m18167n(method, i18, clsM18161h8.getSimpleName() + " must include generic type (e.g., " + clsM18161h8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        Type typeM18160g4 = AbstractC8887s0.m18160g(0, (ParameterizedType) type);
                                                        if (C10885x.class.isAssignableFrom(AbstractC8887s0.m18161h(typeM18160g4))) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        c8893y = new C8893y(new C8857d0(method, i18, c10880sM20241g, c10762a2.m20098M(typeM18160g4, annotationArr3, annotationArr)), 0);
                                                    } else if (clsM18161h8.isArray()) {
                                                        Class clsM18145a = C8875m0.m18145a(clsM18161h8.getComponentType());
                                                        if (C10885x.class.isAssignableFrom(clsM18145a)) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        c8893y = new C8893y(new C8857d0(method, i18, c10880sM20241g, c10762a2.m20098M(clsM18145a, annotationArr3, annotationArr)), 1);
                                                    } else {
                                                        if (C10885x.class.isAssignableFrom(clsM18161h8)) {
                                                            throw AbstractC8887s0.m18167n(method, i18, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        c8857d0 = new C8857d0(method, i18, c10880sM20241g, c10762a2.m20098M(type, annotationArr3, annotationArr));
                                                        c8865h0 = c8857d0;
                                                    }
                                                    c8865h0 = c8893y;
                                                }
                                            } else if (annotation instanceof InterfaceC9740r) {
                                                c8875m0.m18147c(i18, type);
                                                if (!c8875m0.f36999q) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                c8875m0.f36989g = true;
                                                Class clsM18161h9 = AbstractC8887s0.m18161h(type);
                                                if (!Map.class.isAssignableFrom(clsM18161h9)) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeM18162i4 = AbstractC8887s0.m18162i(type, clsM18161h9);
                                                if (!(typeM18162i4 instanceof ParameterizedType)) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeM18162i4;
                                                Type typeM18160g5 = AbstractC8887s0.m18160g(0, parameterizedType4);
                                                if (String.class != typeM18160g5) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@PartMap keys must be of type String: " + typeM18160g5, new Object[0]);
                                                }
                                                Type typeM18160g6 = AbstractC8887s0.m18160g(1, parameterizedType4);
                                                if (C10885x.class.isAssignableFrom(AbstractC8887s0.m18161h(typeM18160g6))) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                c8865h0 = new C8857d0(method, i18, c10762a2.m20098M(typeM18160g6, annotationArr3, annotationArr), ((InterfaceC9740r) annotation).encoding());
                                            } else if (annotation instanceof InterfaceC9723a) {
                                                c8875m0.m18147c(i18, type);
                                                if (c8875m0.f36998p || c8875m0.f36999q) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (c8875m0.f36990h) {
                                                    throw AbstractC8887s0.m18167n(method, i18, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    InterfaceC8870k interfaceC8870kM20098M = c10762a2.m20098M(type, annotationArr3, annotationArr);
                                                    c8875m0.f36990h = true;
                                                    c8865h0 = new C8894z(method, i18, interfaceC8870kM20098M);
                                                } catch (RuntimeException e2) {
                                                    throw AbstractC8887s0.m18168o(method, e2, i18, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof InterfaceC9746x) {
                                                c8875m0.m18147c(i18, type);
                                                Class clsM18145a2 = C8875m0.m18145a(AbstractC8887s0.m18161h(type));
                                                for (int i24 = i18 - 1; i24 >= 0; i24--) {
                                                    AbstractC8887s0 abstractC8887s1 = c8875m0.f37004v[i24];
                                                    if ((abstractC8887s1 instanceof C8865h0) && ((C8865h0) abstractC8887s1).f36957d.equals(clsM18145a2)) {
                                                        throw AbstractC8887s0.m18167n(method, i18, "@Tag type " + clsM18145a2.getName() + " is duplicate of " + AbstractC8867i0.f36959b.mo18131c(method, i24) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                c8865h0 = new C8865h0(clsM18145a2);
                                            } else {
                                                c8865h0 = null;
                                            }
                                        }
                                    }
                                }
                                if (c8865h0 != null) {
                                    if (abstractC8887s0 == null) {
                                        throw AbstractC8887s0.m18167n(method, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    abstractC8887s0 = c8865h0;
                                }
                                i21 = i11 + 1;
                                annotationArr2 = annotationArr4;
                                length2 = i22;
                                abstractC8887s0Arr2 = abstractC8887s0Arr;
                                i17 = i12;
                                length3 = i13;
                                i19 = i14;
                                str = str;
                            }
                            i12 = i17;
                            i13 = length3;
                            abstractC8887s0Arr = abstractC8887s0Arr2;
                            i14 = i19;
                            if (c8865h0 != null) {
                                if (abstractC8887s0 == null) {
                                    throw AbstractC8887s0.m18167n(method, i18, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                abstractC8887s0 = c8865h0;
                            }
                            i21 = i11 + 1;
                            annotationArr2 = annotationArr4;
                            length2 = i22;
                            abstractC8887s0Arr2 = abstractC8887s0Arr;
                            i17 = i12;
                            length3 = i13;
                            i19 = i14;
                            str = str;
                        }
                        c11 = 2;
                    } else {
                        c11 = c13;
                        abstractC8887s0 = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i25 = length2;
                    String str2 = str;
                    int i26 = i17;
                    AbstractC8887s0[] abstractC8887s0Arr3 = abstractC8887s0Arr2;
                    int i27 = i19;
                    if (abstractC8887s0 == null) {
                        if (i27 != 0) {
                            try {
                                if (AbstractC8887s0.m18161h(type) == Continuation.class) {
                                    c8875m0.f37005w = true;
                                    abstractC8887s0 = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw AbstractC8887s0.m18167n(method, i18, "No Retrofit annotation found.", new Object[0]);
                    }
                    abstractC8887s0Arr3[i18] = abstractC8887s0;
                    i18++;
                    c13 = c11;
                    annotationArr2 = annotationArr5;
                    length2 = i25;
                    i17 = i26;
                    str = str2;
                    i15 = 0;
                }
                String str3 = str;
                if (c8875m0.f37000r == null && !c8875m0.f36995m) {
                    throw AbstractC8887s0.m18166m(method, null, "Missing either @%s URL or @Url parameter.", c8875m0.f36996n);
                }
                boolean z15 = c8875m0.f36998p;
                if (!z15 && !c8875m0.f36999q && !c8875m0.f36997o && c8875m0.f36990h) {
                    throw AbstractC8887s0.m18166m(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z15 && !c8875m0.f36988f) {
                    throw AbstractC8887s0.m18166m(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (c8875m0.f36999q && !c8875m0.f36989g) {
                    throw AbstractC8887s0.m18166m(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                C8877n0 c8877n0 = new C8877n0(c8875m0);
                Type genericReturnType2 = method.getGenericReturnType();
                if (AbstractC8887s0.m18163j(genericReturnType2)) {
                    throw AbstractC8887s0.m18166m(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw AbstractC8887s0.m18166m(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z16 = c8877n0.f37018k;
                if (z16) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeM18160g7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeM18160g7 instanceof WildcardType) {
                        typeM18160g7 = ((WildcardType) typeM18160g7).getLowerBounds()[0];
                    }
                    if (AbstractC8887s0.m18161h(typeM18160g7) == C8879o0.class && (typeM18160g7 instanceof ParameterizedType)) {
                        typeM18160g7 = AbstractC8887s0.m18160g(0, (ParameterizedType) typeM18160g7);
                        z11 = true;
                        z12 = false;
                    } else {
                        if (AbstractC8887s0.m18161h(typeM18160g7) == InterfaceC8856d.class) {
                            throw AbstractC8887s0.m18166m(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", AbstractC8887s0.m18160g(0, (ParameterizedType) typeM18160g7));
                        }
                        z12 = AbstractC8887s0.f37038b && typeM18160g7 == Unit.class;
                        z11 = false;
                    }
                    genericReturnType = new C1110f((Type) null, (Type) InterfaceC8856d.class, new Type[]{typeM18160g7});
                    if (!AbstractC8887s0.m18165l(annotations, InterfaceC8883q0.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = C8885r0.f37035a;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z9 = z12;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z9 = false;
                    z11 = false;
                }
                try {
                    InterfaceC8860f interfaceC8860fM20104y = c10762a.m20104y(genericReturnType, annotations);
                    Type typeMo16471c = interfaceC8860fM20104y.mo16471c();
                    if (typeMo16471c == Response.class) {
                        throw AbstractC8887s0.m18166m(method, null, "'" + AbstractC8887s0.m18161h(typeMo16471c).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeMo16471c == C8879o0.class) {
                        throw AbstractC8887s0.m18166m(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (c8877n0.f37010c.equals(str3) && !Void.class.equals(typeMo16471c) && (!AbstractC8887s0.f37038b || typeMo16471c != Unit.class)) {
                        throw AbstractC8887s0.m18166m(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        InterfaceC8870k interfaceC8870kM20099N = c10762a.m20099N(typeMo16471c, method.getAnnotations());
                        InterfaceC10859e interfaceC10859e = (InterfaceC10859e) c10762a.f42935c;
                        if (z16) {
                            return z11 ? new C8876n(c8877n0, interfaceC10859e, interfaceC8870kM20099N, interfaceC8860fM20104y, 1) : new C8878o(c8877n0, interfaceC10859e, interfaceC8870kM20099N, interfaceC8860fM20104y, z9);
                        }
                        return new C8876n(c8877n0, interfaceC10859e, interfaceC8870kM20099N, interfaceC8860fM20104y, 0);
                    } catch (RuntimeException e11) {
                        throw AbstractC8887s0.m18166m(method, e11, "Unable to create converter for %s", typeMo16471c);
                    }
                } catch (RuntimeException e12) {
                    throw AbstractC8887s0.m18166m(method, e12, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i16];
            if (annotation2 instanceof InterfaceC9724b) {
                c8875m0.m18146b("DELETE", ((InterfaceC9724b) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC9728f) {
                c8875m0.m18146b("GET", ((InterfaceC9728f) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC9729g) {
                c8875m0.m18146b("HEAD", ((InterfaceC9729g) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC9736n) {
                c8875m0.m18146b("PATCH", ((InterfaceC9736n) annotation2).value(), true);
            } else if (annotation2 instanceof InterfaceC9737o) {
                c8875m0.m18146b("POST", ((InterfaceC9737o) annotation2).value(), true);
            } else if (annotation2 instanceof InterfaceC9738p) {
                c8875m0.m18146b("PUT", ((InterfaceC9738p) annotation2).value(), true);
            } else if (annotation2 instanceof InterfaceC9735m) {
                c8875m0.m18146b("OPTIONS", ((InterfaceC9735m) annotation2).value(), false);
            } else if (annotation2 instanceof InterfaceC9730h) {
                InterfaceC9730h interfaceC9730h = (InterfaceC9730h) annotation2;
                c8875m0.m18146b(interfaceC9730h.method(), interfaceC9730h.path(), interfaceC9730h.hasBody());
            } else if (annotation2 instanceof InterfaceC9733k) {
                InterfaceC9733k interfaceC9733k = (InterfaceC9733k) annotation2;
                String[] strArrValue = interfaceC9733k.value();
                if (strArrValue.length == 0) {
                    throw AbstractC8887s0.m18166m(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = interfaceC9733k.allowUnsafeNonAsciiValues();
                C1080c c1080c = new C1080c(2);
                int length4 = strArrValue.length;
                int i28 = 0;
                while (i28 < length4) {
                    String str4 = strArrValue[i28];
                    int iIndexOf = str4.indexOf(58);
                    boolean z17 = z13;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw AbstractC8887s0.m18166m(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            Pattern pattern = C10884w.f43341d;
                            c8875m0.f37002t = AbstractC10855c.m20240f(strTrim);
                        } catch (IllegalArgumentException e13) {
                            throw AbstractC8887s0.m18166m(method, e13, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        c1080c.m2690d(strSubstring, strTrim);
                    } else {
                        c1080c.m2688b(strSubstring, strTrim);
                    }
                    i28++;
                    z13 = z17;
                }
                c8875m0.f37001s = c1080c.m2691e();
            } else if (annotation2 instanceof InterfaceC9734l) {
                if (c8875m0.f36998p) {
                    throw AbstractC8887s0.m18166m(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                c8875m0.f36999q = true;
            } else if (!(annotation2 instanceof InterfaceC9727e)) {
                continue;
            } else {
                if (c8875m0.f36999q) {
                    throw AbstractC8887s0.m18166m(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                c8875m0.f36998p = true;
            }
            i16++;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo18148a(C8892x c8892x, Object[] objArr);
}
