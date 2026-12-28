package p474u9;

import a10.C0009b;
import bt.C1202f;
import gs.C5149a;
import gs.C5150b;
import gs.C5158j;
import kotlin.jvm.internal.AbstractC6405j;
import p355os.AbstractC7974c;
import p355os.C7978e;
import p610zc.C13107k;
import p610zc.C13108l;

/* JADX INFO: renamed from: u9.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10229q {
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
    /* JADX INFO: renamed from: a */
    public static void m19493a(C5150b c5150b) {
        C7978e contentType = AbstractC7974c.f33859a;
        AbstractC6405j.m14278f(c5150b, "<this>");
        AbstractC6405j.m14278f(contentType, "contentType");
        c5150b.f24118b.add(new C5149a(new C1202f(new C13107k(new C13108l())), contentType, contentType.equals(contentType) ? C5158j.f24140a : new C0009b(14, contentType)));
    }
}
