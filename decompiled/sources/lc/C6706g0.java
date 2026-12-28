package lc;

import p373pc.C8217b;
import p373pc.C8218c;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6706g0 extends AbstractC6727z {

    /* JADX INFO: renamed from: e */
    public final InterfaceC8220e f29290e;

    /* JADX WARN: Multi-variable type inference failed */
    public C6706g0(InterfaceC8220e interfaceC8220e) {
        super(4, (((AbstractC8564e) interfaceC8220e).f36185b.length * 2) + 4);
        this.f29290e = interfaceC8220e;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6696b0 c6696b0 = c6703f.f29278f;
        InterfaceC8220e interfaceC8220e = this.f29290e;
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            c6696b0.m14838q(interfaceC8220e.getType(i11));
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_TYPE_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: e */
    public final int mo14820e(AbstractC6727z abstractC6727z) {
        InterfaceC8220e interfaceC8220e = ((C6706g0) abstractC6727z).f29290e;
        C8217b c8217b = C8217b.f34662c;
        InterfaceC8220e interfaceC8220e2 = this.f29290e;
        int length = ((AbstractC8564e) interfaceC8220e2).f36185b.length;
        int length2 = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        int iMin = Math.min(length, length2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iCompareTo = interfaceC8220e2.getType(i11).f34720a.compareTo(interfaceC8220e.getType(i11).f34720a);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (length == length2) {
            return 0;
        }
        return length < length2 ? -1 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final int hashCode() {
        C8217b c8217b = C8217b.f34662c;
        InterfaceC8220e interfaceC8220e = this.f29290e;
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        int iHashCode = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iHashCode = (iHashCode * 31) + interfaceC8220e.getType(i11).f34720a.hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        C6696b0 c6696b0 = c6703f.f29278f;
        InterfaceC8220e interfaceC8220e = this.f29290e;
        int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, m14869g() + " type_list");
            c8561b.m17659b(4, "  size: ".concat(AbstractC11828o6.m21130c(length)));
            for (int i11 = 0; i11 < length; i11++) {
                C8218c type = interfaceC8220e.getType(i11);
                c8561b.m17659b(2, "  " + AbstractC11828o6.m21129b(c6696b0.m14835n(type)) + " // " + type.mo13896a());
            }
        }
        c8561b.m17666j(length);
        for (int i12 = 0; i12 < length; i12++) {
            c8561b.m17667k(c6696b0.m14835n(interfaceC8220e.getType(i12)));
        }
    }
}
