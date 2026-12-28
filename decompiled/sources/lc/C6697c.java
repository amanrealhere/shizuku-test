package lc;

import p342oc.C7855c;
import p342oc.C7872t;
import p342oc.C7873u;
import p373pc.InterfaceC8220e;
import p392qc.AbstractC8564e;
import p392qc.C8561b;
import p522w9.AbstractC11080gg;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6697c extends AbstractC6716o {

    /* JADX INFO: renamed from: H */
    public C6705g f29250H;

    /* JADX INFO: renamed from: L */
    public final C6693a f29251L;

    /* JADX INFO: renamed from: b */
    public final C7873u f29252b;

    /* JADX INFO: renamed from: c */
    public final int f29253c;

    /* JADX INFO: renamed from: d */
    public final C7873u f29254d;

    /* JADX INFO: renamed from: e */
    public C6706g0 f29255e;

    /* JADX INFO: renamed from: f */
    public final C7872t f29256f;

    /* JADX INFO: renamed from: s */
    public final C6695b f29257s;

    /* JADX WARN: Multi-variable type inference failed */
    public C6697c(C7873u c7873u, int i11, C7873u c7873u2, InterfaceC8220e interfaceC8220e, C7872t c7872t) {
        if (c7873u == null) {
            throw new NullPointerException("thisClass == null");
        }
        if (interfaceC8220e == 0) {
            throw new NullPointerException("interfaces == null");
        }
        this.f29252b = c7873u;
        this.f29253c = i11;
        this.f29254d = c7873u2;
        this.f29255e = ((AbstractC8564e) interfaceC8220e).f36185b.length == 0 ? null : new C6706g0(interfaceC8220e);
        this.f29256f = c7872t;
        this.f29257s = new C6695b(c7873u);
        this.f29250H = null;
        this.f29251L = new C6693a(4, -1);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6696b0 c6696b0 = c6703f.f29278f;
        C6726y c6726y = c6703f.f29284l;
        C6726y c6726y2 = c6703f.f29274b;
        C6696b0 c6696b1 = c6703f.f29277e;
        c6696b0.m14837p(this.f29252b);
        C6695b c6695b = this.f29257s;
        if (!c6695b.m14829p()) {
            c6703f.f29283k.m14865k(c6695b);
            C7855c c7855cM14828o = c6695b.m14828o();
            if (c7855cM14828o != null) {
                this.f29250H = (C6705g) c6726y.m14866l(new C6705g(c7855cM14828o));
            }
        }
        C7873u c7873u = this.f29254d;
        if (c7873u != null) {
            c6696b0.m14837p(c7873u);
        }
        C6706g0 c6706g0 = this.f29255e;
        if (c6706g0 != null) {
            this.f29255e = (C6706g0) c6726y2.m14866l(c6706g0);
        }
        C7872t c7872t = this.f29256f;
        if (c7872t != null) {
            c6696b1.m14836o(c7872t);
        }
        this.f29251L.getClass();
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_CLASS_DEF_ITEM;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 32;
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
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        boolean zM17661d = c8561b.m17661d();
        C6696b0 c6696b0 = c6703f.f29278f;
        C7873u c7873u = this.f29252b;
        int iM14834m = c6696b0.m14834m(c7873u);
        C7873u c7873u2 = this.f29254d;
        int iM14834m2 = c7873u2 == null ? -1 : c6696b0.m14834m(c7873u2);
        C6706g0 c6706g0 = this.f29255e;
        int iM14868f = c6706g0 == null ? 0 : c6706g0.m14868f();
        this.f29251L.getClass();
        C7872t c7872t = this.f29256f;
        int iM14833l = c7872t != null ? c6703f.f29277e.m14833l(c7872t) : -1;
        C6695b c6695b = this.f29257s;
        int iM14868f2 = c6695b.m14829p() ? 0 : c6695b.m14868f();
        C6705g c6705g = this.f29250H;
        int iM14868f3 = c6705g == null ? 0 : c6705g.m14868f();
        int i11 = this.f29253c;
        if (zM17661d) {
            c8561b.m17659b(0, m14858f() + ' ' + c7873u.f32748a.mo13896a());
            c8561b.m17659b(4, "  class_idx:           ".concat(AbstractC11828o6.m21130c(iM14834m)));
            StringBuilder sb2 = new StringBuilder("  access_flags:        ");
            sb2.append(AbstractC11080gg.m20394a(i11, 30257, 1));
            c8561b.m17659b(4, sb2.toString());
            StringBuilder sb3 = new StringBuilder("  superclass_idx:      ");
            sb3.append(AbstractC11828o6.m21130c(iM14834m2));
            sb3.append(" // ");
            sb3.append(c7873u2 == null ? "<none>" : c7873u2.f32748a.mo13896a());
            c8561b.m17659b(4, sb3.toString());
            c8561b.m17659b(4, "  interfaces_off:      ".concat(AbstractC11828o6.m21130c(iM14868f)));
            if (iM14868f != 0) {
                InterfaceC8220e interfaceC8220e = this.f29255e.f29290e;
                int length = ((AbstractC8564e) interfaceC8220e).f36185b.length;
                for (int i12 = 0; i12 < length; i12++) {
                    c8561b.m17659b(0, "    " + interfaceC8220e.getType(i12).mo13896a());
                }
            }
            StringBuilder sb4 = new StringBuilder("  source_file_idx:     ");
            sb4.append(AbstractC11828o6.m21130c(iM14833l));
            sb4.append(" // ");
            sb4.append(c7872t != null ? c7872t.mo13896a() : "<none>");
            c8561b.m17659b(4, sb4.toString());
            c8561b.m17659b(4, "  annotations_off:     ".concat(AbstractC11828o6.m21130c(0)));
            c8561b.m17659b(4, "  class_data_off:      ".concat(AbstractC11828o6.m21130c(iM14868f2)));
            c8561b.m17659b(4, "  static_values_off:   ".concat(AbstractC11828o6.m21130c(iM14868f3)));
        }
        c8561b.m17666j(iM14834m);
        c8561b.m17666j(i11);
        c8561b.m17666j(iM14834m2);
        c8561b.m17666j(iM14868f);
        c8561b.m17666j(iM14833l);
        c8561b.m17666j(0);
        c8561b.m17666j(iM14868f2);
        c8561b.m17666j(iM14868f3);
    }
}
