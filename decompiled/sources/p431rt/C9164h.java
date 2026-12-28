package p431rt;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Arrays;

/* JADX INFO: renamed from: rt.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9164h {

    /* JADX INFO: renamed from: a */
    public static final C9164h f38023a;

    static {
        new C9172p(C9172p.f38041a);
        f38023a = new C9164h();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9164h)) {
            return false;
        }
        C9169m c9169m = C9169m.f38037a;
        if (!c9169m.equals(c9169m)) {
            return false;
        }
        C9165i c9165i = C9165i.f38024a;
        if (!c9165i.equals(c9165i)) {
            return false;
        }
        C9170n c9170n = C9170n.f38038b;
        return c9170n.equals(c9170n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{C9169m.f38037a, C9165i.f38024a, C9170n.f38038b});
    }

    public final String toString() {
        return "SpanContext{traceId=" + C9169m.f38037a + ", spanId=" + C9165i.f38024a + ", traceOptions=" + C9170n.f38038b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
