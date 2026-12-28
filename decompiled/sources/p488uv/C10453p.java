package p488uv;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p086d7.C3950h;
import p130ex.AbstractC4355p;
import p130ex.C4345f;
import p130ex.InterfaceC4354o;
import p251jx.C6214g;
import p271kx.C6445e;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6988g;
import p295lx.AbstractC7022x;
import p489uw.C10473f;
import p565xw.C12148o;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: uv.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C10453p extends AbstractC4355p {

    /* JADX INFO: renamed from: b */
    public final C6445e f41785b;

    /* JADX INFO: renamed from: c */
    public final C6445e f41786c;

    /* JADX INFO: renamed from: d */
    public final C6449i f41787d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C10455q f41788e;

    public C10453p(C10455q c10455q, InterfaceC6456p interfaceC6456p) {
        if (interfaceC6456p == null) {
            m19728h(0);
            throw null;
        }
        this.f41788e = c10455q;
        C6452l c6452l = (C6452l) interfaceC6456p;
        this.f41785b = c6452l.m14338b(new C10451o(this, 0));
        this.f41786c = c6452l.m14338b(new C10451o(this, 1));
        this.f41787d = new C6449i(c6452l, new C3950h(29, this));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m19728h(int i11) {
        String str;
        int i12;
        if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 4:
            case 5:
            case 8:
            case 10:
                objArr[0] = "name";
                break;
            case 2:
            case 6:
                objArr[0] = "location";
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                break;
            case 11:
                objArr[0] = "fromSupertypes";
                break;
            case 13:
                objArr[0] = "kindFilter";
                break;
            case 14:
                objArr[0] = "nameFilter";
                break;
            case 20:
                objArr[0] = "p";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 3) {
            objArr[1] = "getContributedVariables";
        } else if (i11 == 7) {
            objArr[1] = "getContributedFunctions";
        } else if (i11 == 9) {
            objArr[1] = "getSupertypeScope";
        } else if (i11 != 12) {
            switch (i11) {
                case 15:
                    objArr[1] = "getContributedDescriptors";
                    break;
                case 16:
                    objArr[1] = "computeAllDeclarations";
                    break;
                case 17:
                    objArr[1] = "getFunctionNames";
                    break;
                case 18:
                    objArr[1] = "getClassifierNames";
                    break;
                case 19:
                    objArr[1] = "getVariableNames";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
            }
        } else {
            objArr[1] = "resolveFakeOverrides";
        }
        switch (i11) {
            case 1:
            case 2:
                objArr[2] = "getContributedVariables";
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 4:
                objArr[2] = "computeProperties";
                break;
            case 5:
            case 6:
                objArr[2] = "getContributedFunctions";
                break;
            case 8:
                objArr[2] = "computeFunctions";
                break;
            case 10:
            case 11:
                objArr[2] = "resolveFakeOverrides";
                break;
            case 13:
            case 14:
                objArr[2] = "getContributedDescriptors";
                break;
            case 20:
                objArr[2] = "printScopeStructure";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 7 && i11 != 9 && i11 != 12) {
            switch (i11) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public final Set mo11794a() {
        Set set = (Set) this.f41788e.f41792L.invoke();
        if (set != null) {
            return set;
        }
        m19728h(17);
        throw null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public final Collection mo11795b(C4345f c4345f, Function1 function1) {
        if (c4345f == null) {
            m19728h(13);
            throw null;
        }
        Collection collection = (Collection) this.f41787d.invoke();
        if (collection != null) {
            return collection;
        }
        m19728h(15);
        throw null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: c */
    public final Collection mo11796c(C10473f c10473f, InterfaceC13185a interfaceC13185a) {
        if (c10473f == null) {
            m19728h(1);
            throw null;
        }
        if (interfaceC13185a != null) {
            return (Collection) this.f41786c.invoke(c10473f);
        }
        m19728h(2);
        throw null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public final Set mo11797d() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        m19728h(18);
        throw null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: f */
    public final Collection mo11799f(C10473f c10473f, InterfaceC13185a interfaceC13185a) {
        if (c10473f == null) {
            m19728h(5);
            throw null;
        }
        if (interfaceC13185a != null) {
            return (Collection) this.f41785b.invoke(c10473f);
        }
        m19728h(6);
        throw null;
    }

    @Override // p130ex.AbstractC4355p, p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public final Set mo11800g() {
        Set set = (Set) this.f41788e.f41792L.invoke();
        if (set != null) {
            return set;
        }
        m19728h(19);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC4354o m19729i() {
        InterfaceC4354o interfaceC4354oMo14019O = ((AbstractC7022x) ((AbstractC6988g) this.f41788e.mo13451s()).mo15193g().iterator().next()).mo14019O();
        if (interfaceC4354oMo14019O != null) {
            return interfaceC4354oMo14019O;
        }
        m19728h(9);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet m19730j(C10473f c10473f, Collection collection) {
        if (c10473f == null) {
            m19728h(10);
            throw null;
        }
        if (collection == null) {
            m19728h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C12148o.f46085c.m21612h(c10473f, collection, Collections.EMPTY_SET, this.f41788e, new C6214g(linkedHashSet, 1));
        return linkedHashSet;
    }
}
