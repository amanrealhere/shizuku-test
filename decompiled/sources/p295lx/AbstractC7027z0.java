package p295lx;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import mu.AbstractC7332o;
import p250jw.C6199a;
import p329nx.C7691i;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9224s0;
import p490ux.AbstractC10488k;
import p490ux.C10485h;

/* JADX INFO: renamed from: lx.z0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7027z0 {

    /* JADX INFO: renamed from: a */
    public static final C7691i f30127a = C7694l.m16251c(EnumC7693k.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final C7691i f30128b = C7694l.m16251c(EnumC7693k.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final C7025y0 f30129c = new C7025y0("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final C7025y0 f30130d = new C7025y0("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15226a(int i11) {
        String str;
        int i12;
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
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
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case MOCRLang.RUSSIAN /* 53 */:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[0] = "typeParameterConstructors";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
                objArr[0] = "supertypes";
                break;
            case 52:
            case MOCRLang.UKRAINIAN /* 55 */:
                objArr[0] = "expectedType";
                break;
            case MOCRLang.SERBIAN /* 54 */:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i11 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i11 == 11 || i11 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i11 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i11 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i11 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i11 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i11 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i11 != 53) {
            if (i11 != 6 && i11 != 7) {
                switch (i11) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i11) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case MOCRLang.RUSSIAN /* 53 */:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case MOCRLang.CYRILLIC /* 50 */:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case MOCRLang.SERBIAN /* 54 */:
            case MOCRLang.UKRAINIAN /* 55 */:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 9 && i11 != 11 && i11 != 15 && i11 != 17 && i11 != 19 && i11 != 26 && i11 != 35 && i11 != 48 && i11 != 53 && i11 != 6 && i11 != 7) {
            switch (i11) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m15227b(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m15226a(28);
            throw null;
        }
        if (abstractC7022x.mo15124k0()) {
            return true;
        }
        return AbstractC6979c.m15150l(abstractC7022x) && m15227b(((AbstractC7010r) abstractC7022x.mo15131s0()).f30102c);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m15228c(AbstractC7022x abstractC7022x, Function1 function1, C10485h c10485h) {
        if (abstractC7022x == null) {
            return false;
        }
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (m15237l(abstractC7022x)) {
            return ((Boolean) function1.invoke(abstractC6978b1Mo15131s0)).booleanValue();
        }
        if (c10485h != null && c10485h.contains(abstractC7022x)) {
            return false;
        }
        if (((Boolean) function1.invoke(abstractC6978b1Mo15131s0)).booleanValue()) {
            return true;
        }
        if (c10485h == null) {
            int i11 = C10485h.f41940c;
            c10485h = AbstractC10488k.m19784e();
        }
        c10485h.add(abstractC7022x);
        AbstractC7010r abstractC7010r = abstractC6978b1Mo15131s0 instanceof AbstractC7010r ? (AbstractC7010r) abstractC6978b1Mo15131s0 : null;
        if (abstractC7010r != null && (m15228c(abstractC7010r.f30101b, function1, c10485h) || m15228c(abstractC7010r.f30102c, function1, c10485h))) {
            return true;
        }
        if ((abstractC6978b1Mo15131s0 instanceof C7000m) && m15228c(((C7000m) abstractC6978b1Mo15131s0).f30092b, function1, c10485h)) {
            return true;
        }
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC7022x.mo15168i0();
        if (interfaceC7001m0Mo15168i0 instanceof C7020w) {
            Iterator it = ((C7020w) interfaceC7001m0Mo15168i0).f30115b.iterator();
            while (it.hasNext()) {
                if (m15228c((AbstractC7022x) it.next(), function1, c10485h)) {
                    return true;
                }
            }
            return false;
        }
        for (AbstractC7007p0 abstractC7007p0 : abstractC7022x.mo15166R()) {
            if (!abstractC7007p0.mo15191c() && m15228c(abstractC7007p0.mo15190b(), function1, c10485h)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static List m15229d(List list) {
        if (list == null) {
            m15226a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C6989g0(((InterfaceC9224s0) it.next()).mo14055n()));
        }
        return AbstractC7332o.m15762v0(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m15230e(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m15226a(27);
            throw null;
        }
        if (!abstractC7022x.mo15124k0() && (!AbstractC6979c.m15150l(abstractC7022x) || !m15230e(((AbstractC7010r) abstractC7022x.mo15131s0()).f30102c))) {
            if (!(abstractC7022x.mo15131s0() instanceof C7000m)) {
                if (m15231f(abstractC7022x)) {
                    if (!(abstractC7022x.mo15168i0().mo13435f() instanceof InterfaceC9196f)) {
                        C7021w0 c7021w0M15217d = C7021w0.m15217d(abstractC7022x);
                        Collection<AbstractC7022x> collectionMo15193g = abstractC7022x.mo15168i0().mo15193g();
                        ArrayList arrayList = new ArrayList(collectionMo15193g.size());
                        for (AbstractC7022x abstractC7022x2 : collectionMo15193g) {
                            if (abstractC7022x2 == null) {
                                m15226a(21);
                                throw null;
                            }
                            AbstractC7022x abstractC7022xM15222i = c7021w0M15217d.m15222i(abstractC7022x2, EnumC6981c1.INVARIANT);
                            AbstractC7022x abstractC7022xM15233h = abstractC7022xM15222i != null ? m15233h(abstractC7022xM15222i, abstractC7022x.mo15124k0()) : null;
                            if (abstractC7022xM15233h != null) {
                                arrayList.add(abstractC7022xM15233h);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (m15230e((AbstractC7022x) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC7022x.mo15168i0();
                if (interfaceC7001m0Mo15168i0 instanceof C7020w) {
                    Iterator it2 = ((C7020w) interfaceC7001m0Mo15168i0).f30115b.iterator();
                    while (it2.hasNext()) {
                        if (m15230e((AbstractC7022x) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m15231f(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m15226a(60);
            throw null;
        }
        if ((abstractC7022x.mo15168i0().mo13435f() instanceof InterfaceC9224s0 ? (InterfaceC9224s0) abstractC7022x.mo15168i0().mo13435f() : null) != null) {
            return true;
        }
        abstractC7022x.mo15168i0();
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC6978b1 m15232g(AbstractC7022x abstractC7022x, boolean z9) {
        if (abstractC7022x == null) {
            m15226a(3);
            throw null;
        }
        AbstractC6978b1 abstractC6978b1Mo14021u0 = abstractC7022x.mo15131s0().mo14021u0(z9);
        if (abstractC6978b1Mo14021u0 != null) {
            return abstractC6978b1Mo14021u0;
        }
        m15226a(4);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC7022x m15233h(AbstractC7022x abstractC7022x, boolean z9) {
        if (abstractC7022x != null) {
            return z9 ? m15232g(abstractC7022x, true) : abstractC7022x;
        }
        m15226a(8);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC6977b0 m15234i(AbstractC6977b0 abstractC6977b0, boolean z9) {
        if (abstractC6977b0 == null) {
            m15226a(5);
            throw null;
        }
        if (!z9) {
            return abstractC6977b0;
        }
        AbstractC6977b0 abstractC6977b0Mo14021u0 = abstractC6977b0.mo14021u0(true);
        if (abstractC6977b0Mo14021u0 != null) {
            return abstractC6977b0Mo14021u0;
        }
        m15226a(6);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static C6989g0 m15235j(InterfaceC9224s0 interfaceC9224s0) {
        if (interfaceC9224s0 != null) {
            return new C6989g0(interfaceC9224s0);
        }
        m15226a(45);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC7007p0 m15236k(InterfaceC9224s0 interfaceC9224s0, C6199a c6199a) {
        if (interfaceC9224s0 != null) {
            return c6199a.f27542a == EnumC7023x0.SUPERTYPE ? new C6989g0(AbstractC6979c.m15162x(interfaceC9224s0)) : new C6989g0(interfaceC9224s0);
        }
        m15226a(46);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m15237l(AbstractC7022x abstractC7022x) {
        if (abstractC7022x != null) {
            return abstractC7022x == f30129c || abstractC7022x == f30130d;
        }
        m15226a(0);
        throw null;
    }
}
