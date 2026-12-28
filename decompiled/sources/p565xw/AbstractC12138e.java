package p565xw;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p295lx.AbstractC7022x;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p432rv.AbstractC9217p;
import p432rv.C9218p0;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9206j0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9215o;
import p488uv.AbstractC10426b0;
import p488uv.C10442j0;
import p488uv.C10464w;
import p489uw.AbstractC10475h;
import p489uw.C10470c;
import p489uw.C10471d;

/* JADX INFO: renamed from: xw.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12138e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f46073a = 0;

    static {
        new C10470c("kotlin.jvm.JvmName");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21566a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 47:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case MOCRLang.NEPALI /* 93 */:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 47:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case MOCRLang.NEPALI /* 93 */:
            case 95:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 57:
            case 58:
            case 60:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 47:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case MOCRLang.NEPALI /* 93 */:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case 44:
            case 48:
            case MOCRLang.SERBIAN /* 54 */:
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
            case 68:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case MOCRLang.UKRAINIAN /* 55 */:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = Contract.VARIABLE;
                break;
            case MOCRLang.JAPANESE /* 70 */:
                objArr[0] = "f";
                break;
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case MOCRLang.HINDI /* 91 */:
                objArr[0] = "scope";
                break;
            case 87:
            case MOCRLang.DEVANAGARI /* 90 */:
            case MOCRLang.MARATHI /* 92 */:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case MOCRLang.KOREAN /* 40 */:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case MOCRLang.NEPALI /* 93 */:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i11) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 47:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case MOCRLang.NEPALI /* 93 */:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case MOCRLang.SERBIAN /* 54 */:
            case MOCRLang.UKRAINIAN /* 55 */:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case MOCRLang.JAPANESE /* 70 */:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case MOCRLang.DEVANAGARI /* 90 */:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case MOCRLang.HINDI /* 91 */:
            case MOCRLang.MARATHI /* 92 */:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 47:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case MOCRLang.NEPALI /* 93 */:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21567b(InterfaceC9184b interfaceC9184b, LinkedHashSet linkedHashSet) {
        if (interfaceC9184b == null) {
            m21566a(72);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC9184b)) {
            return;
        }
        Iterator it = interfaceC9184b.mo16224a().mo16242k().iterator();
        while (it.hasNext()) {
            InterfaceC9184b interfaceC9184bMo16224a = ((InterfaceC9184b) it.next()).mo16224a();
            m21567b(interfaceC9184bMo16224a, linkedHashSet);
            linkedHashSet.add(interfaceC9184bMo16224a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC9196f m21568c(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m21566a(45);
            throw null;
        }
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC7022x.mo15168i0();
        if (interfaceC7001m0Mo15168i0 == null) {
            m21566a(46);
            throw null;
        }
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC7001m0Mo15168i0.mo13435f();
        if (interfaceC9196f != null) {
            return interfaceC9196f;
        }
        m21566a(47);
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC9182a0 m21569d(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            m21566a(21);
            throw null;
        }
        InterfaceC9182a0 interfaceC9182a0M21570e = m21570e(interfaceC9209l);
        if (interfaceC9182a0M21570e != null) {
            return interfaceC9182a0M21570e;
        }
        m21566a(22);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC9182a0 m21570e(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            m21566a(23);
            throw null;
        }
        while (interfaceC9209l != null) {
            if (interfaceC9209l instanceof InterfaceC9182a0) {
                return (InterfaceC9182a0) interfaceC9209l;
            }
            if (interfaceC9209l instanceof InterfaceC9206j0) {
                return ((C10464w) ((InterfaceC9206j0) interfaceC9209l)).f41859d;
            }
            interfaceC9209l = interfaceC9209l.mo14041j();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C9218p0 m21571f(InterfaceC9209l interfaceC9209l) {
        C9218p0 c9218p0 = C9218p0.f38095b;
        if (interfaceC9209l == null) {
            m21566a(81);
            throw null;
        }
        if (interfaceC9209l instanceof C10442j0) {
            interfaceC9209l = ((C10442j0) interfaceC9209l).m19686Z0();
        }
        if (interfaceC9209l instanceof InterfaceC9211m) {
            ((InterfaceC9211m) interfaceC9209l).mo13478o().getClass();
        }
        return c9218p0;
    }

    /* JADX INFO: renamed from: g */
    public static C10471d m21572g(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l != null) {
            C10470c c10470cM21573h = m21573h(interfaceC9209l);
            return c10470cM21573h != null ? c10470cM21573h.f41884a : m21572g(interfaceC9209l.mo14041j()).m19763a(interfaceC9209l.getName());
        }
        m21566a(2);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public static C10470c m21573h(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            m21566a(5);
            throw null;
        }
        if ((interfaceC9209l instanceof InterfaceC9182a0) || C7694l.m16254f(interfaceC9209l)) {
            return C10470c.f41883c;
        }
        if (interfaceC9209l instanceof InterfaceC9206j0) {
            return ((C10464w) ((InterfaceC9206j0) interfaceC9209l)).f41860e;
        }
        if (interfaceC9209l instanceof InterfaceC9197f0) {
            return ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209l)).f41696f;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC9209l m21574i(InterfaceC9209l interfaceC9209l, Class cls, boolean z9) {
        if (interfaceC9209l == null) {
            return null;
        }
        if (z9) {
            interfaceC9209l = interfaceC9209l.mo14041j();
        }
        while (interfaceC9209l != null) {
            if (cls.isInstance(interfaceC9209l)) {
                return interfaceC9209l;
            }
            interfaceC9209l = interfaceC9209l.mo14041j();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC9196f m21575j(InterfaceC9196f interfaceC9196f) {
        if (interfaceC9196f == null) {
            m21566a(44);
            throw null;
        }
        Iterator it = interfaceC9196f.mo13451s().mo15193g().iterator();
        while (it.hasNext()) {
            InterfaceC9196f interfaceC9196fM21568c = m21568c((AbstractC7022x) it.next());
            if (interfaceC9196fM21568c.mo13444f() != EnumC9199g.INTERFACE) {
                return interfaceC9196fM21568c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m21576k(InterfaceC9209l interfaceC9209l) {
        return m21578m(interfaceC9209l, EnumC9199g.CLASS) && interfaceC9209l.getName().equals(AbstractC10475h.f41896a);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m21577l(InterfaceC9209l interfaceC9209l) {
        return m21578m(interfaceC9209l, EnumC9199g.OBJECT) && ((InterfaceC9196f) interfaceC9209l).mo13452t();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m21578m(InterfaceC9209l interfaceC9209l, EnumC9199g enumC9199g) {
        if (enumC9199g != null) {
            return (interfaceC9209l instanceof InterfaceC9196f) && ((InterfaceC9196f) interfaceC9209l).mo13444f() == enumC9199g;
        }
        m21566a(37);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m21579n(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l == null) {
            m21566a(1);
            throw null;
        }
        while (interfaceC9209l != null) {
            if (m21576k(interfaceC9209l) || ((interfaceC9209l instanceof InterfaceC9215o) && ((InterfaceC9215o) interfaceC9209l).getVisibility() == AbstractC9217p.f38085f)) {
                return true;
            }
            interfaceC9209l = interfaceC9209l.mo14041j();
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m21580o(AbstractC7022x abstractC7022x, InterfaceC9209l interfaceC9209l) {
        if (abstractC7022x == null) {
            m21566a(30);
            throw null;
        }
        if (interfaceC9209l == null) {
            m21566a(31);
            throw null;
        }
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f == null) {
            return false;
        }
        InterfaceC9209l interfaceC9209lMo16224a = interfaceC9203iMo13435f.mo16224a();
        return (interfaceC9209lMo16224a instanceof InterfaceC9203i) && (interfaceC9209l instanceof InterfaceC9203i) && ((InterfaceC9203i) interfaceC9209l).mo13451s().equals(((InterfaceC9203i) interfaceC9209lMo16224a).mo13451s());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m21581p(InterfaceC9209l interfaceC9209l) {
        return (m21578m(interfaceC9209l, EnumC9199g.CLASS) || m21578m(interfaceC9209l, EnumC9199g.INTERFACE)) && ((InterfaceC9196f) interfaceC9209l).mo13445g() == EnumC9237z.SEALED;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m21582q(AbstractC7022x abstractC7022x, InterfaceC9209l interfaceC9209l) {
        if (abstractC7022x == null) {
            m21566a(32);
            throw null;
        }
        if (interfaceC9209l == null) {
            m21566a(33);
            throw null;
        }
        if (m21580o(abstractC7022x, interfaceC9209l)) {
            return true;
        }
        Iterator it = abstractC7022x.mo15168i0().mo15193g().iterator();
        while (it.hasNext()) {
            if (m21582q((AbstractC7022x) it.next(), interfaceC9209l)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m21583r(InterfaceC9209l interfaceC9209l) {
        return interfaceC9209l != null && (interfaceC9209l.mo14041j() instanceof InterfaceC9197f0);
    }

    /* JADX INFO: renamed from: s */
    public static InterfaceC9190d m21584s(InterfaceC9190d interfaceC9190d) {
        if (interfaceC9190d == null) {
            m21566a(58);
            throw null;
        }
        while (interfaceC9190d.mo16238f() == EnumC9187c.FAKE_OVERRIDE) {
            Collection collectionMo16242k = interfaceC9190d.mo16242k();
            if (collectionMo16242k.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC9190d);
            }
            interfaceC9190d = (InterfaceC9190d) collectionMo16242k.iterator().next();
        }
        return interfaceC9190d;
    }
}
