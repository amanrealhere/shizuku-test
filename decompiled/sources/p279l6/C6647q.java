package p279l6;

import androidx.fragment.app.RunnableC0467m;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p315n4.InterfaceC7475f;
import ua.C10334f;

/* JADX INFO: renamed from: l6.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6647q implements InterfaceC7475f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28986a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28987b;

    public /* synthetic */ C6647q(int i11, Object obj) {
        this.f28986a = i11;
        this.f28987b = obj;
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
    @Override // p315n4.InterfaceC7475f
    /* JADX INFO: renamed from: a */
    public final void mo471a(float f11, boolean z9) {
        int i11 = this.f28986a;
        Object obj = this.f28987b;
        switch (i11) {
            case 0:
                C6648r c6648r = (C6648r) obj;
                C6623b0 c6623b0 = c6648r.f28994g;
                if (!z9) {
                    InterfaceC6650t interfaceC6650t = InterfaceC6650t.f28996F0;
                    if (f11 >= 1.0f) {
                        c6623b0.m14730G(c6623b0, interfaceC6650t, false);
                    } else {
                        long j11 = c6623b0.f29026p2;
                        AbstractC6651u abstractC6651uM14700X = c6623b0.m14700X(0);
                        AbstractC6651u abstractC6651u = abstractC6651uM14700X.f29021k2;
                        abstractC6651uM14700X.f29021k2 = null;
                        c6623b0.mo14691N(-1L, c6648r.f28988a);
                        c6623b0.mo14691N(j11, -1L);
                        c6648r.f28988a = j11;
                        RunnableC0467m runnableC0467m = c6648r.f28993f;
                        if (runnableC0467m != null) {
                            runnableC0467m.run();
                        }
                        c6623b0.f29023m2.clear();
                        if (abstractC6651u != null) {
                            abstractC6651u.m14730G(abstractC6651u, interfaceC6650t, true);
                        }
                    }
                }
                break;
            default:
                C10334f c10334f = (C10334f) obj;
                if (!c10334f.m19596c()) {
                    Iterator it = c10334f.f41463d.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(Boolean.valueOf(z9));
                    }
                }
                break;
        }
    }
}
