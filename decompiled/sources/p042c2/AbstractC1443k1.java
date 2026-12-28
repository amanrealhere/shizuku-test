package p042c2;

import androidx.compose.p017ui.focus.C0298a;
import androidx.compose.p017ui.semantics.AppendedSemanticsElement;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p025b2.InterfaceC0983c;
import p025b2.InterfaceC0985e;
import p025b2.InterfaceC0986f;
import p081d2.C3790r;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4517j;
import p163g0.C4950d0;
import p206i0.C5550d;
import p230j1.InterfaceC5981e;
import p255k1.AbstractC6258e;
import p255k1.C6259f;
import p255k1.C6274u;
import p255k1.InterfaceC6256c;
import p255k1.InterfaceC6267n;
import p466u1.InterfaceC9997c;
import p492v0.C10629d;
import p571y1.C12226a;
import p578y9.AbstractC12687ve;
import p600z.AbstractC12930b0;
import p600z.C12954u;

/* JADX INFO: renamed from: c2.k1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1443k1 {

    /* JADX INFO: renamed from: a */
    public static final C12954u f5832a;

    static {
        C12954u c12954u = AbstractC12930b0.f47841a;
        f5832a = new C12954u();
    }

    /* JADX INFO: renamed from: a */
    public static final void m3249a(AbstractC4518k abstractC4518k) {
        if (abstractC4518k.f22173Y) {
            m3250b(abstractC4518k, -1, 1);
        } else {
            AbstractC12687ve.m22203b("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3250b(AbstractC4518k abstractC4518k, int i11, int i12) {
        if (!(abstractC4518k instanceof AbstractC1450n)) {
            m3251c(abstractC4518k, i11 & abstractC4518k.f22176c, i12);
            return;
        }
        AbstractC1450n abstractC1450n = (AbstractC1450n) abstractC4518k;
        int i13 = abstractC1450n.f5840Z;
        m3251c(abstractC4518k, i13 & i11, i12);
        int i14 = (~i13) & i11;
        for (AbstractC4518k abstractC4518k2 = abstractC1450n.f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
            m3250b(abstractC4518k2, i14, i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX INFO: renamed from: c */
    public static final void m3251c(AbstractC4518k abstractC4518k, int i11, int i12) {
        if (i12 != 0 || abstractC4518k.mo114k0()) {
            if ((i11 & 2) != 0 && (abstractC4518k instanceof InterfaceC1483y)) {
                AbstractC1426f.m3130o((InterfaceC1483y) abstractC4518k);
                if (i12 == 2) {
                    AbstractC1440j1 abstractC1440j1M3135t = AbstractC1426f.m3135t(abstractC4518k, 2);
                    abstractC1440j1M3135t.f5811V1 = true;
                    abstractC1440j1M3135t.f5827t2.invoke();
                    if (abstractC1440j1M3135t.f5829v2 != null) {
                        abstractC1440j1M3135t.m3228U0(null, false);
                        abstractC1440j1M3135t.f5812X.m3162S(false);
                    }
                }
            }
            if ((i11 & 128) != 0 && (abstractC4518k instanceof InterfaceC1480x) && i12 != 2) {
                AbstractC1426f.m3137v(abstractC4518k).m3147B();
            }
            if ((i11 & 256) != 0 && (abstractC4518k instanceof InterfaceC1456p) && i12 != 2) {
                C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(abstractC4518k);
                C1466s0 c1466s0 = c1433h0M3137v.f5764q2;
                if (!c1466s0.f5913e && !c1466s0.f5912d && !c1433h0M3137v.f5771w2) {
                    C3790r c3790r = (C3790r) AbstractC1442k0.m3248a(c1433h0M3137v);
                    ((C10629d) c3790r.f20164B2.f5977e.f202b).m19930b(c1433h0M3137v);
                    c1433h0M3137v.f5771w2 = true;
                    c3790r.m11147y(null);
                }
            }
            if ((i11 & 4) != 0 && (abstractC4518k instanceof InterfaceC1453o)) {
                AbstractC1426f.m3129n((InterfaceC1453o) abstractC4518k);
            }
            if ((i11 & 8) != 0 && (abstractC4518k instanceof InterfaceC1485y1)) {
                AbstractC1426f.m3131p((InterfaceC1485y1) abstractC4518k);
            }
            if ((i11 & 64) != 0 && (abstractC4518k instanceof InterfaceC1473u1)) {
                C1466s0 c1466s1 = AbstractC1426f.m3137v((InterfaceC1473u1) abstractC4518k).f5764q2;
                c1466s1.f5926r.f5881h2 = true;
                C1454o0 c1454o0 = c1466s1.f5927s;
                if (c1454o0 != null) {
                    c1454o0.f5858m2 = true;
                }
            }
            if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518k instanceof C6274u) && i12 != 2) {
                AbstractC6258e.m14106q((C6274u) abstractC4518k);
            }
            if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 && (abstractC4518k instanceof InterfaceC6267n)) {
                InterfaceC6267n interfaceC6267n = (InterfaceC6267n) abstractC4518k;
                C1429g.f5724b = null;
                interfaceC6267n.mo3095i0(C1429g.f5723a);
                if (C1429g.f5724b != null) {
                    if (i12 == 2) {
                        AbstractC4518k abstractC4518k2 = ((AbstractC4518k) interfaceC6267n).f22174a;
                        if (!abstractC4518k2.f22173Y) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        C10629d c10629d = new C10629d(new AbstractC4518k[16]);
                        AbstractC4518k abstractC4518k3 = abstractC4518k2.f22179f;
                        if (abstractC4518k3 == null) {
                            AbstractC1426f.m3117b(c10629d, abstractC4518k2);
                        } else {
                            c10629d.m19930b(abstractC4518k3);
                        }
                        while (c10629d.m19940m()) {
                            AbstractC4518k abstractC4518kM3121f = (AbstractC4518k) c10629d.m19942o(c10629d.f42457c - 1);
                            if ((abstractC4518kM3121f.f22177d & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
                                AbstractC1426f.m3117b(c10629d, abstractC4518kM3121f);
                            } else {
                                while (abstractC4518kM3121f != null) {
                                    if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                        C10629d c10629d2 = null;
                                        while (abstractC4518kM3121f != null) {
                                            if (abstractC4518kM3121f instanceof C6274u) {
                                                AbstractC6258e.m14106q((C6274u) abstractC4518kM3121f);
                                            } else if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                                int i13 = 0;
                                                for (AbstractC4518k abstractC4518k4 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k4 != null; abstractC4518k4 = abstractC4518k4.f22179f) {
                                                    if ((abstractC4518k4.f22176c & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                                                        i13++;
                                                        if (i13 == 1) {
                                                            abstractC4518kM3121f = abstractC4518k4;
                                                        } else {
                                                            if (c10629d2 == null) {
                                                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                            }
                                                            if (abstractC4518kM3121f != null) {
                                                                c10629d2.m19930b(abstractC4518kM3121f);
                                                                abstractC4518kM3121f = null;
                                                            }
                                                            c10629d2.m19930b(abstractC4518k4);
                                                        }
                                                    }
                                                }
                                                if (i13 == 1) {
                                                }
                                            }
                                            abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d2);
                                        }
                                        break;
                                    }
                                    abstractC4518kM3121f = abstractC4518kM3121f.f22179f;
                                }
                            }
                        }
                    } else {
                        C6259f c6259f = ((C0298a) ((C3790r) AbstractC1426f.m3138w(interfaceC6267n)).getFocusOwner()).f1403e;
                        c6259f.m14117b(c6259f.f27709e, interfaceC6267n);
                    }
                }
            }
            if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 0 || !(abstractC4518k instanceof InterfaceC6256c)) {
                return;
            }
            InterfaceC6256c interfaceC6256c = (InterfaceC6256c) abstractC4518k;
            C6259f c6259f2 = ((C0298a) ((C3790r) AbstractC1426f.m3138w(interfaceC6256c)).getFocusOwner()).f1403e;
            c6259f2.m14117b(c6259f2.f27708d, interfaceC6256c);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3252d(AbstractC4518k abstractC4518k) {
        if (abstractC4518k.f22173Y) {
            m3250b(abstractC4518k, -1, 0);
        } else {
            AbstractC12687ve.m22203b("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m3253e(InterfaceC4517j interfaceC4517j) {
        int i11 = interfaceC4517j instanceof C4950d0 ? 3 : 1;
        if (interfaceC4517j instanceof InterfaceC5981e) {
            i11 |= 4;
        }
        if (interfaceC4517j instanceof AppendedSemanticsElement) {
            i11 |= 8;
        }
        if ((interfaceC4517j instanceof InterfaceC0983c) || (interfaceC4517j instanceof InterfaceC0986f)) {
            i11 |= 32;
        }
        return interfaceC4517j instanceof C5550d ? i11 | 256 : i11;
    }

    /* JADX INFO: renamed from: f */
    public static final int m3254f(AbstractC4518k abstractC4518k) {
        int i11 = abstractC4518k.f22176c;
        if (i11 != 0) {
            return i11;
        }
        Class<?> cls = abstractC4518k.getClass();
        C12954u c12954u = f5832a;
        int iM22476c = c12954u.m22476c(cls);
        if (iM22476c >= 0) {
            return c12954u.f47909c[iM22476c];
        }
        int i12 = abstractC4518k instanceof InterfaceC1483y ? 3 : 1;
        if (abstractC4518k instanceof InterfaceC1453o) {
            i12 |= 4;
        }
        if (abstractC4518k instanceof InterfaceC1485y1) {
            i12 |= 8;
        }
        if (abstractC4518k instanceof InterfaceC1479w1) {
            i12 |= 16;
        }
        if (abstractC4518k instanceof InterfaceC0985e) {
            i12 |= 32;
        }
        if (abstractC4518k instanceof InterfaceC1473u1) {
            i12 |= 64;
        }
        if (abstractC4518k instanceof InterfaceC1480x) {
            i12 |= 128;
        }
        if (abstractC4518k instanceof InterfaceC1456p) {
            i12 |= 256;
        }
        if (abstractC4518k instanceof C6274u) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if (abstractC4518k instanceof InterfaceC6267n) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_TABLE;
        }
        if (abstractC4518k instanceof InterfaceC6256c) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
        }
        if (abstractC4518k instanceof InterfaceC9997c) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if (abstractC4518k instanceof C12226a) {
            i12 |= 16384;
        }
        if (abstractC4518k instanceof InterfaceC1444l) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
        }
        if (abstractC4518k instanceof InterfaceC1415b2) {
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN;
        }
        c12954u.m22479f(i12, cls);
        return i12;
    }

    /* JADX INFO: renamed from: g */
    public static final int m3255g(AbstractC4518k abstractC4518k) {
        if (!(abstractC4518k instanceof AbstractC1450n)) {
            return m3254f(abstractC4518k);
        }
        AbstractC1450n abstractC1450n = (AbstractC1450n) abstractC4518k;
        int iM3255g = abstractC1450n.f5840Z;
        for (AbstractC4518k abstractC4518k2 = abstractC1450n.f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
            iM3255g |= m3255g(abstractC4518k2);
        }
        return iM3255g;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m3256h(int i11) {
        return (i11 & 128) != 0;
    }
}
