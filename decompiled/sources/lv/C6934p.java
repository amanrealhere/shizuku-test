package lv;

import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p021ay.C0875c0;
import p129ew.AbstractC4335v;
import p251jx.C6216i;
import p251jx.C6226s;
import p251jx.InterfaceC6218k;
import p257k3.AbstractC6317a;
import p328nw.C7669h;
import p432rv.AbstractC9217p;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p448sw.AbstractC9559j;
import p448sw.C9553d;
import p489uw.AbstractC10474g;
import p489uw.C10473f;
import p511vw.C10838o;
import p522w9.AbstractC11323te;
import p545x9.AbstractC11710e8;
import p566xx.AbstractC12165o;
import pw.C8314j0;
import pw.C8315k;
import rw.InterfaceC9244f;
import tw.C9896d;
import tw.C9900h;

/* JADX INFO: renamed from: lv.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C6934p extends AbstractC11323te {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9212m0 f29961a;

    /* JADX INFO: renamed from: b */
    public final C8314j0 f29962b;

    /* JADX INFO: renamed from: c */
    public final C9553d f29963c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9244f f29964d;

    /* JADX INFO: renamed from: e */
    public final C0178c f29965e;

    /* JADX INFO: renamed from: f */
    public final String f29966f;

    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    public C6934p(InterfaceC9212m0 interfaceC9212m0, C8314j0 proto, C9553d c9553d, InterfaceC9244f nameResolver, C0178c typeTable) {
        String string;
        String strM14170n;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        this.f29961a = interfaceC9212m0;
        this.f29962b = proto;
        this.f29963c = c9553d;
        this.f29964d = nameResolver;
        this.f29965e = typeTable;
        if (c9553d.m18704i()) {
            strM14170n = nameResolver.getString(c9553d.f39214e.f39202c).concat(nameResolver.getString(c9553d.f39214e.f39203d));
        } else {
            C9896d c9896dM19131b = C9900h.m19131b(proto, nameResolver, typeTable, true);
            if (c9896dM19131b == null) {
                throw new C0875c0("No field signature for property: " + interfaceC9212m0);
            }
            String str = c9896dM19131b.f40559b;
            String str2 = c9896dM19131b.f40560c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AbstractC4335v.m11791a(str));
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9212m0.mo14041j();
            AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
            if (AbstractC6405j.m14274b(interfaceC9212m0.getVisibility(), AbstractC9217p.f38083d) && (interfaceC9209lMo14041j instanceof C6216i)) {
                C8315k c8315k = ((C6216i) interfaceC9209lMo14041j).f27586e;
                C10838o classModuleName = AbstractC9559j.f39257i;
                AbstractC6405j.m14277e(classModuleName, "classModuleName");
                Integer num = (Integer) AbstractC11710e8.m20983a(c8315k, classModuleName);
                string = "$".concat(AbstractC10474g.f41894a.m21643e(num != null ? nameResolver.getString(num.intValue()) : "main", "_"));
            } else if (AbstractC6405j.m14274b(interfaceC9212m0.getVisibility(), AbstractC9217p.f38080a) && (interfaceC9209lMo14041j instanceof InterfaceC9197f0)) {
                InterfaceC6218k interfaceC6218k = ((C6226s) interfaceC9212m0).f27627x2;
                if (interfaceC6218k instanceof C7669h) {
                    C7669h c7669h = (C7669h) interfaceC6218k;
                    if (c7669h.f32126b != null) {
                        StringBuilder sb3 = new StringBuilder("$");
                        String strM10792d = c7669h.f32125a.m10792d();
                        AbstractC6405j.m14277e(strM10792d, "getInternalName(...)");
                        sb3.append(C10473f.m19773e(AbstractC12165o.m21665T('/', strM10792d, strM10792d)).m19776b());
                        string = sb3.toString();
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            strM14170n = AbstractC6317a.m14170n(sb2, string, "()", str2);
        }
        this.f29966f = strM14170n;
    }

    @Override // p522w9.AbstractC11323te
    /* JADX INFO: renamed from: a */
    public final String mo15106a() {
        return this.f29966f;
    }
}
