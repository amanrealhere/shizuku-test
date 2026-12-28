package p565xw;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.AbstractC7399g;
import mx.InterfaceC7395c;
import mx.InterfaceC7396d;
import p008a7.C0158t0;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.C6984e;
import p295lx.C6999l0;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9224s0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10434f0;
import p488uv.AbstractC10461t;
import p488uv.C10438h0;
import p488uv.C10442j0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p490ux.C10485h;
import t00.C9699a;

/* JADX INFO: renamed from: xw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C12148o {

    /* JADX INFO: renamed from: b */
    public static final List f46084b = AbstractC7332o.m15762v0(ServiceLoader.load(InterfaceC12141h.class, InterfaceC12141h.class.getClassLoader()));

    /* JADX INFO: renamed from: c */
    public static final C12148o f46085c;

    /* JADX INFO: renamed from: d */
    public static final C12136c f46086d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC7395c f46087a;

    static {
        C12136c c12136c = new C12136c();
        f46086d = c12136c;
        f46085c = new C12148o(c12136c);
    }

    public C12148o(InterfaceC7395c interfaceC7395c) {
        if (interfaceC7395c != null) {
            this.f46087a = interfaceC7395c;
        } else {
            m21597a(5);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21597a(int i11) {
        String str;
        int i12;
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 93 && i11 != 96 && i11 != 101 && i11 != 42 && i11 != 43) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case 88:
                                        case 89:
                                        case MOCRLang.DEVANAGARI /* 90 */:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 93 && i11 != 96 && i11 != 101 && i11 != 42 && i11 != 43) {
            switch (i11) {
                case 24:
                case 25:
                case 26:
                case 27:
                    i12 = 2;
                    break;
                default:
                    switch (i11) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                            i12 = 2;
                            break;
                        default:
                            switch (i11) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i12 = 2;
                                    break;
                                default:
                                    switch (i11) {
                                        case 88:
                                        case 89:
                                        case MOCRLang.DEVANAGARI /* 90 */:
                                            i12 = 2;
                                            break;
                                        default:
                                            i12 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i12 = 2;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case MOCRLang.DEVANAGARI /* 90 */:
            case MOCRLang.NEPALI /* 93 */:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case MOCRLang.KOREAN /* 40 */:
                objArr[0] = "firstParameters";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case MOCRLang.CYRILLIC /* 50 */:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case MOCRLang.RUSSIAN /* 53 */:
            case 59:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case MOCRLang.SERBIAN /* 54 */:
            case 60:
            case 64:
            case 85:
            case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
                objArr[0] = "strategy";
                break;
            case MOCRLang.UKRAINIAN /* 55 */:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
            case 71:
                objArr[0] = "a";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
                objArr[0] = "candidate";
                break;
            case MOCRLang.JAPANESE /* 70 */:
            case 86:
            case MOCRLang.HINDI /* 91 */:
            case 107:
                objArr[0] = "descriptors";
                break;
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case MOCRLang.MARATHI /* 92 */:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case LlmServiceConst.Error.Code.DEVICE_INIT_ERROR /* 102 */:
                objArr[0] = "overrider";
                break;
            case 98:
            case Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER /* 103 */:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i11 == 11 || i11 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i11 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i11 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i11 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i11 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i11 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i11 != 42 && i11 != 43) {
            switch (i11) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i11) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i11) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i11) {
                                        case 88:
                                        case 89:
                                        case MOCRLang.DEVANAGARI /* 90 */:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i11) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case MOCRLang.DEVANAGARI /* 90 */:
            case MOCRLang.NEPALI /* 93 */:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case MOCRLang.SERBIAN /* 54 */:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case MOCRLang.UKRAINIAN /* 55 */:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                objArr[2] = "isMoreSpecific";
                break;
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
            case MOCRLang.JAPANESE /* 70 */:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case MOCRLang.HINDI /* 91 */:
            case MOCRLang.MARATHI /* 92 */:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case LlmServiceConst.Error.Code.DEVICE_INIT_ERROR /* 102 */:
            case Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER /* 103 */:
            case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 12 && i11 != 16 && i11 != 21 && i11 != 93 && i11 != 96 && i11 != 101 && i11 != 42 && i11 != 43) {
            switch (i11) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i11) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                            break;
                        default:
                            switch (i11) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i11) {
                                        case 88:
                                        case 89:
                                        case MOCRLang.DEVANAGARI /* 90 */:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21598b(AbstractC7022x abstractC7022x, AbstractC7022x abstractC7022x2, C6999l0 c6999l0) {
        if (abstractC7022x == null) {
            m21597a(44);
            throw null;
        }
        if (abstractC7022x2 == null) {
            m21597a(45);
            throw null;
        }
        if (AbstractC6979c.m15149k(abstractC7022x) && AbstractC6979c.m15149k(abstractC7022x2)) {
            return true;
        }
        return C6984e.m15175h(c6999l0, abstractC7022x.mo15131s0(), abstractC7022x2.mo15131s0());
    }

    /* JADX INFO: renamed from: c */
    public static void m21599c(InterfaceC9190d interfaceC9190d, LinkedHashSet linkedHashSet) {
        if (interfaceC9190d == null) {
            m21597a(17);
            throw null;
        }
        EnumC9187c enumC9187cMo16238f = interfaceC9190d.mo16238f();
        enumC9187cMo16238f.getClass();
        if (enumC9187cMo16238f != EnumC9187c.FAKE_OVERRIDE) {
            linkedHashSet.add(interfaceC9190d);
            return;
        }
        if (interfaceC9190d.mo16242k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC9190d);
        }
        Iterator it = interfaceC9190d.mo16242k().iterator();
        while (it.hasNext()) {
            m21599c((InterfaceC9190d) it.next(), linkedHashSet);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m21600d(InterfaceC9184b interfaceC9184b) {
        C10462u c10462uMo16236c0 = interfaceC9184b.mo16236c0();
        ArrayList arrayList = new ArrayList();
        if (c10462uMo16236c0 != null) {
            arrayList.add(c10462uMo16236c0.getType());
        }
        Iterator it = interfaceC9184b.mo16231Q().iterator();
        while (it.hasNext()) {
            arrayList.add(((C10458r0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX INFO: renamed from: e */
    public static void m21601e(Collection collection, InterfaceC9196f interfaceC9196f, AbstractC12149p abstractC12149p) {
        EnumC9237z enumC9237zMo13445g;
        boolean z9;
        if (collection == null) {
            m21597a(83);
            throw null;
        }
        if (interfaceC9196f == null) {
            m21597a(84);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                boolean zIsEmpty = arrayList.isEmpty();
                if (!zIsEmpty) {
                    collection = arrayList;
                }
                Iterator it2 = collection.iterator();
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    if (!it2.hasNext()) {
                        if (interfaceC9196f.mo13439D() && interfaceC9196f.mo13445g() != EnumC9237z.ABSTRACT && interfaceC9196f.mo13445g() != EnumC9237z.SEALED) {
                            z11 = true;
                        }
                        if (z12 && !z13) {
                            enumC9237zMo13445g = EnumC9237z.OPEN;
                            if (enumC9237zMo13445g != null) {
                                break;
                            }
                            m21597a(89);
                            throw null;
                        }
                        if (!z12 && z13) {
                            enumC9237zMo13445g = z11 ? interfaceC9196f.mo13445g() : EnumC9237z.ABSTRACT;
                            if (enumC9237zMo13445g != null) {
                                break;
                            }
                            m21597a(90);
                            throw null;
                        }
                        HashSet<InterfaceC9190d> hashSet = new HashSet();
                        for (InterfaceC9190d interfaceC9190d : collection) {
                            if (interfaceC9190d == null) {
                                m21597a(15);
                                throw null;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            m21599c(interfaceC9190d, linkedHashSet);
                            hashSet.addAll(linkedHashSet);
                        }
                        if (!hashSet.isEmpty() && AbstractC1226e.m2949j((InterfaceC9209l) hashSet.iterator().next()).mo16222T(AbstractC7399g.f31019a) != null) {
                            throw new ClassCastException();
                        }
                        if (hashSet.size() > 1) {
                            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                            for (Object obj : hashSet) {
                                Iterator it3 = linkedHashSet2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        linkedHashSet2.add(obj);
                                        break;
                                    }
                                    InterfaceC9184b interfaceC9184b = (InterfaceC9184b) obj;
                                    InterfaceC9184b interfaceC9184b2 = (InterfaceC9184b) it3.next();
                                    if (!m21608q(interfaceC9184b, interfaceC9184b2)) {
                                        if (m21608q(interfaceC9184b2, interfaceC9184b)) {
                                            break;
                                        }
                                    } else {
                                        it3.remove();
                                    }
                                }
                            }
                            hashSet = linkedHashSet2;
                        }
                        EnumC9237z enumC9237zMo13445g2 = interfaceC9196f.mo13445g();
                        if (enumC9237zMo13445g2 == null) {
                            m21597a(92);
                            throw null;
                        }
                        EnumC9237z enumC9237z = EnumC9237z.ABSTRACT;
                        for (InterfaceC9190d interfaceC9190d2 : hashSet) {
                            EnumC9237z enumC9237zMo13445g3 = (z11 && interfaceC9190d2.mo13445g() == EnumC9237z.ABSTRACT) ? enumC9237zMo13445g2 : interfaceC9190d2.mo13445g();
                            if (enumC9237zMo13445g3.compareTo(enumC9237z) < 0) {
                                enumC9237z = enumC9237zMo13445g3;
                            }
                        }
                        if (enumC9237z != null) {
                            enumC9237zMo13445g = enumC9237z;
                            break;
                        } else {
                            m21597a(93);
                            throw null;
                        }
                    }
                    InterfaceC9190d interfaceC9190d3 = (InterfaceC9190d) it2.next();
                    int i11 = AbstractC12145l.f46080c[interfaceC9190d3.mo13445g().ordinal()];
                    if (i11 == 1) {
                        enumC9237zMo13445g = EnumC9237z.FINAL;
                        if (enumC9237zMo13445g != null) {
                            break;
                        }
                        m21597a(88);
                        throw null;
                    }
                    if (i11 == 2) {
                        throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC9190d3);
                    }
                    if (i11 == 3) {
                        z12 = true;
                    } else if (i11 == 4) {
                        z13 = true;
                    }
                }
                InterfaceC9190d interfaceC9190dMo16218m0 = ((InterfaceC9190d) m21610s(collection, new C12144k(0))).mo16218m0(interfaceC9196f, enumC9237zMo13445g, zIsEmpty ? AbstractC9217p.f38087h : AbstractC9217p.f38086g, EnumC9187c.FAKE_OVERRIDE);
                abstractC12149p.mo12355p(interfaceC9190dMo16218m0, collection);
                abstractC12149p.mo11803b(interfaceC9190dMo16218m0);
                return;
            }
            Object next = it.next();
            InterfaceC9190d interfaceC9190d4 = (InterfaceC9190d) next;
            if (!AbstractC9217p.m18469e(interfaceC9190d4.getVisibility())) {
                if (interfaceC9190d4 == null) {
                    AbstractC9217p.m18465a(2);
                    throw null;
                }
                if (interfaceC9196f == null) {
                    AbstractC9217p.m18465a(3);
                    throw null;
                }
                z9 = AbstractC9217p.m18467c(AbstractC9217p.f38091l, interfaceC9190d4, interfaceC9196f) == null;
            }
            if (z9) {
                arrayList.add(next);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m21602g(Object obj, LinkedList linkedList, Function1 function1, Function1 function2) {
        if (obj == null) {
            m21597a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC9184b interfaceC9184b2 = (InterfaceC9184b) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                EnumC12146m enumC12146mM21604j = m21604j(interfaceC9184b, interfaceC9184b2);
                if (enumC12146mM21604j == EnumC12146m.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (enumC12146mM21604j == EnumC12146m.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static C12147n m21603i(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        boolean z9;
        C12147n c12147nM21595c;
        if (interfaceC9184b == null) {
            m21597a(38);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(39);
            throw null;
        }
        boolean z11 = interfaceC9184b instanceof InterfaceC9227u;
        if ((z11 && !(interfaceC9184b2 instanceof InterfaceC9227u)) || (((z9 = interfaceC9184b instanceof InterfaceC9212m0)) && !(interfaceC9184b2 instanceof InterfaceC9212m0))) {
            return C12147n.m21595c("Member kind mismatch");
        }
        if (!z11 && !z9) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC9184b);
        }
        if (!interfaceC9184b.getName().equals(interfaceC9184b2.getName())) {
            return C12147n.m21595c("Name mismatch");
        }
        if ((interfaceC9184b.mo16236c0() == null) != (interfaceC9184b2.mo16236c0() == null)) {
            c12147nM21595c = C12147n.m21595c("Receiver presence mismatch");
        } else {
            c12147nM21595c = interfaceC9184b.mo16231Q().size() != interfaceC9184b2.mo16231Q().size() ? C12147n.m21595c("Value parameter number mismatch") : null;
        }
        if (c12147nM21595c != null) {
            return c12147nM21595c;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static EnumC12146m m21604j(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        C12148o c12148o = f46085c;
        EnumC12146m enumC12146mM21596b = c12148o.m21613l(interfaceC9184b2, interfaceC9184b, null).m21596b();
        EnumC12146m enumC12146mM21596b2 = c12148o.m21614m(interfaceC9184b, interfaceC9184b2, null, false).m21596b();
        EnumC12146m enumC12146m = EnumC12146m.OVERRIDABLE;
        if (enumC12146mM21596b == enumC12146m && enumC12146mM21596b2 == enumC12146m) {
            return enumC12146m;
        }
        EnumC12146m enumC12146m2 = EnumC12146m.CONFLICT;
        return (enumC12146mM21596b == enumC12146m2 || enumC12146mM21596b2 == enumC12146m2) ? enumC12146m2 : EnumC12146m.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m21605k(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        if (interfaceC9184b == null) {
            m21597a(65);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(66);
            throw null;
        }
        AbstractC7022x returnType = interfaceC9184b.getReturnType();
        AbstractC7022x returnType2 = interfaceC9184b2.getReturnType();
        if (!m21607p(interfaceC9184b, interfaceC9184b2)) {
            return false;
        }
        C6999l0 c6999l0M21611f = f46085c.m21611f(interfaceC9184b.getTypeParameters(), interfaceC9184b2.getTypeParameters());
        if (interfaceC9184b instanceof InterfaceC9227u) {
            return m21606o(interfaceC9184b, returnType, interfaceC9184b2, returnType2, c6999l0M21611f);
        }
        if (!(interfaceC9184b instanceof InterfaceC9212m0)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC9184b.getClass());
        }
        InterfaceC9212m0 interfaceC9212m0 = (InterfaceC9212m0) interfaceC9184b;
        InterfaceC9212m0 interfaceC9212m1 = (InterfaceC9212m0) interfaceC9184b2;
        C10442j0 c10442j0Mo16235c = interfaceC9212m0.mo16235c();
        C10442j0 c10442j0Mo16235c2 = interfaceC9212m1.mo16235c();
        if (!((c10442j0Mo16235c == null || c10442j0Mo16235c2 == null) ? true : m21607p(c10442j0Mo16235c, c10442j0Mo16235c2))) {
            return false;
        }
        if (interfaceC9212m0.mo16234b0() && interfaceC9212m1.mo16234b0()) {
            return C6984e.m15175h(c6999l0M21611f, returnType.mo15131s0(), returnType2.mo15131s0());
        }
        return (interfaceC9212m0.mo16234b0() || !interfaceC9212m1.mo16234b0()) && m21606o(interfaceC9184b, returnType, interfaceC9184b2, returnType2, c6999l0M21611f);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m21606o(InterfaceC9184b interfaceC9184b, AbstractC7022x abstractC7022x, InterfaceC9184b interfaceC9184b2, AbstractC7022x abstractC7022x2, C6999l0 c6999l0) {
        if (interfaceC9184b == null) {
            m21597a(71);
            throw null;
        }
        if (abstractC7022x == null) {
            m21597a(72);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(73);
            throw null;
        }
        if (abstractC7022x2 == null) {
            m21597a(74);
            throw null;
        }
        return C6984e.m15179n(C6984e.f30058a, c6999l0, abstractC7022x.mo15131s0(), abstractC7022x2.mo15131s0());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m21607p(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        if (interfaceC9184b == null) {
            m21597a(67);
            throw null;
        }
        if (interfaceC9184b2 != null) {
            Integer numM18466b = AbstractC9217p.m18466b(interfaceC9184b.getVisibility(), interfaceC9184b2.getVisibility());
            return numM18466b == null || numM18466b.intValue() >= 0;
        }
        m21597a(68);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m21608q(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        if (interfaceC9184b == null) {
            m21597a(13);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(14);
            throw null;
        }
        boolean zEquals = interfaceC9184b.equals(interfaceC9184b2);
        C12136c c12136c = C12136c.f46072a;
        if (!zEquals && c12136c.m21564c(interfaceC9184b.mo16224a(), interfaceC9184b2.mo16224a(), false)) {
            return true;
        }
        InterfaceC9184b interfaceC9184bMo16224a = interfaceC9184b2.mo16224a();
        int i11 = AbstractC12138e.f46073a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        AbstractC12138e.m21567b(interfaceC9184b.mo16224a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (c12136c.m21564c(interfaceC9184bMo16224a, (InterfaceC9184b) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static void m21609r(InterfaceC9190d interfaceC9190d, Function1 function1) {
        C4328o c4328o;
        C4328o c4328oM18470f;
        C4328o c4328o2;
        if (interfaceC9190d == null) {
            m21597a(105);
            throw null;
        }
        for (InterfaceC9190d interfaceC9190d2 : interfaceC9190d.mo16242k()) {
            if (interfaceC9190d2.getVisibility() == AbstractC9217p.f38086g) {
                m21609r(interfaceC9190d2, function1);
            }
        }
        if (interfaceC9190d.getVisibility() != AbstractC9217p.f38086g) {
            return;
        }
        Collection<InterfaceC9190d> collectionMo16242k = interfaceC9190d.mo16242k();
        if (collectionMo16242k == null) {
            m21597a(107);
            throw null;
        }
        if (!collectionMo16242k.isEmpty()) {
            Iterator it = collectionMo16242k.iterator();
            loop3: while (true) {
                c4328o = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    C4328o visibility = ((InterfaceC9190d) it.next()).getVisibility();
                    if (c4328o != null) {
                        Integer numM18466b = AbstractC9217p.m18466b(visibility, c4328o);
                        if (numM18466b != null) {
                            if (numM18466b.intValue() > 0) {
                            }
                        }
                    }
                    c4328o = visibility;
                }
            }
            if (c4328o == null) {
                c4328oM18470f = null;
                break;
            }
            Iterator it2 = collectionMo16242k.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    c4328oM18470f = c4328o;
                    break;
                }
                Integer numM18466b2 = AbstractC9217p.m18466b(c4328o, ((InterfaceC9190d) it2.next()).getVisibility());
                if (numM18466b2 == null || numM18466b2.intValue() < 0) {
                    c4328oM18470f = null;
                    break;
                }
            }
        } else {
            c4328oM18470f = AbstractC9217p.f38089j;
        }
        if (c4328oM18470f == null) {
            c4328oM18470f = null;
            break;
        }
        if (interfaceC9190d.mo16238f() == EnumC9187c.FAKE_OVERRIDE) {
            for (InterfaceC9190d interfaceC9190d3 : collectionMo16242k) {
                if (interfaceC9190d3.mo13445g() != EnumC9237z.ABSTRACT && !interfaceC9190d3.getVisibility().equals(c4328oM18470f)) {
                    c4328oM18470f = null;
                    break;
                }
            }
        } else {
            c4328oM18470f = AbstractC9217p.m18470f(c4328oM18470f.f21621a.mo16354t());
        }
        if (c4328oM18470f == null) {
            if (function1 != null) {
                function1.invoke(interfaceC9190d);
            }
            c4328o2 = AbstractC9217p.f38084e;
        } else {
            c4328o2 = c4328oM18470f;
        }
        if (interfaceC9190d instanceof C10438h0) {
            C10438h0 c10438h0 = (C10438h0) interfaceC9190d;
            if (c4328o2 == null) {
                C10438h0.m19692E0(20);
                throw null;
            }
            c10438h0.f41738Q = c4328o2;
            Iterator it3 = ((InterfaceC9212m0) interfaceC9190d).mo16243q().iterator();
            while (it3.hasNext()) {
                m21609r((InterfaceC9210l0) it3.next(), c4328oM18470f == null ? null : function1);
            }
            return;
        }
        if (interfaceC9190d instanceof AbstractC10461t) {
            AbstractC10461t abstractC10461t = (AbstractC10461t) interfaceC9190d;
            if (c4328o2 != null) {
                abstractC10461t.f41833Y = c4328o2;
                return;
            } else {
                AbstractC10461t.m19739E0(10);
                throw null;
            }
        }
        AbstractC10434f0 abstractC10434f0 = (AbstractC10434f0) interfaceC9190d;
        abstractC10434f0.f41712X = c4328o2;
        if (c4328o2 != abstractC10434f0.m19686Z0().getVisibility()) {
            abstractC10434f0.f41714f = false;
        }
    }

    /* JADX INFO: renamed from: s */
    public static Object m21610s(Collection collection, Function1 function1) {
        Object next;
        if (collection.size() == 1) {
            Object objM15719G = AbstractC7332o.m15719G(collection);
            if (objM15719G != null) {
                return objM15719G;
            }
            m21597a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(function1.invoke(it.next()));
        }
        Object objM15719G2 = AbstractC7332o.m15719G(collection);
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) function1.invoke(objM15719G2);
        for (Object obj : collection) {
            InterfaceC9184b interfaceC9184b2 = (InterfaceC9184b) function1.invoke(obj);
            if (interfaceC9184b2 == null) {
                m21597a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(obj);
                    break;
                }
            } while (m21605k(interfaceC9184b2, (InterfaceC9184b) it2.next()));
            if (m21605k(interfaceC9184b2, interfaceC9184b) && !m21605k(interfaceC9184b, interfaceC9184b2)) {
                objM15719G2 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objM15719G2 != null) {
                return objM15719G2;
            }
            m21597a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object objM15719G3 = AbstractC7332o.m15719G(arrayList);
            if (objM15719G3 != null) {
                return objM15719G3;
            }
            m21597a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (AbstractC6979c.m15150l(((InterfaceC9184b) function1.invoke(next)).getReturnType()));
        if (next != null) {
            return next;
        }
        Object objM15719G4 = AbstractC7332o.m15719G(arrayList);
        if (objM15719G4 != null) {
            return objM15719G4;
        }
        m21597a(82);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final C6999l0 m21611f(List list, List list2) {
        if (list == null) {
            m21597a(40);
            throw null;
        }
        if (list2 == null) {
            m21597a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        InterfaceC7395c interfaceC7395c = this.f46087a;
        if (zIsEmpty) {
            return new C9699a((HashMap) null, interfaceC7395c).m18979G0();
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < list.size(); i11++) {
            map.put(((InterfaceC9224s0) list.get(i11)).mo13451s(), ((InterfaceC9224s0) list2.get(i11)).mo13451s());
        }
        return new C9699a(map, interfaceC7395c).m18979G0();
    }

    /* JADX INFO: renamed from: h */
    public final void m21612h(C10473f c10473f, Collection collection, Collection collection2, InterfaceC9196f interfaceC9196f, AbstractC12149p abstractC12149p) {
        Integer numM18466b;
        if (c10473f == null) {
            m21597a(50);
            throw null;
        }
        if (collection == null) {
            m21597a(51);
            throw null;
        }
        if (collection2 == null) {
            m21597a(52);
            throw null;
        }
        if (interfaceC9196f == null) {
            m21597a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC9190d interfaceC9190d = (InterfaceC9190d) it.next();
            if (interfaceC9190d == null) {
                m21597a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            int i11 = C10485h.f41940c;
            C10485h c10485hM19784e = AbstractC10488k.m19784e();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC9190d interfaceC9190d2 = (InterfaceC9190d) it2.next();
                EnumC12146m enumC12146mM21596b = m21613l(interfaceC9190d2, interfaceC9190d, interfaceC9196f).m21596b();
                boolean z9 = !AbstractC9217p.m18469e(interfaceC9190d2.getVisibility()) && AbstractC9217p.m18467c(AbstractC9217p.f38091l, interfaceC9190d2, interfaceC9190d) == null;
                int i12 = AbstractC12145l.f46079b[enumC12146mM21596b.ordinal()];
                if (i12 == 1) {
                    if (z9) {
                        c10485hM19784e.add(interfaceC9190d2);
                    }
                    arrayList.add(interfaceC9190d2);
                } else if (i12 == 2) {
                    if (z9) {
                        abstractC12149p.mo11804d(interfaceC9190d2, interfaceC9190d);
                    }
                    arrayList.add(interfaceC9190d2);
                }
            }
            abstractC12149p.mo12355p(interfaceC9190d, c10485hM19784e);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            InterfaceC9209l interfaceC9209lMo14041j = ((InterfaceC9190d) linkedHashSet.iterator().next()).mo14041j();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC9190d) it3.next()).mo14041j() != interfaceC9209lMo14041j) {
                        LinkedList<InterfaceC9190d> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            InterfaceC9190d interfaceC9190d3 = null;
                            for (InterfaceC9190d interfaceC9190d4 : linkedList) {
                                if (interfaceC9190d3 == null || ((numM18466b = AbstractC9217p.m18466b(interfaceC9190d3.getVisibility(), interfaceC9190d4.getVisibility())) != null && numM18466b.intValue() < 0)) {
                                    interfaceC9190d3 = interfaceC9190d4;
                                }
                            }
                            AbstractC6405j.m14275c(interfaceC9190d3);
                            m21601e(m21602g(interfaceC9190d3, linkedList, new C12144k(1), new C0158t0(8, abstractC12149p, interfaceC9190d3)), interfaceC9196f, abstractC12149p);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            m21601e(Collections.singleton((InterfaceC9190d) it4.next()), interfaceC9196f, abstractC12149p);
        }
    }

    /* JADX INFO: renamed from: l */
    public final C12147n m21613l(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2, InterfaceC9196f interfaceC9196f) {
        if (interfaceC9184b == null) {
            m21597a(19);
            throw null;
        }
        if (interfaceC9184b2 != null) {
            return m21614m(interfaceC9184b, interfaceC9184b2, interfaceC9196f, false);
        }
        m21597a(20);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final C12147n m21614m(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2, InterfaceC9196f interfaceC9196f, boolean z9) {
        if (interfaceC9184b == null) {
            m21597a(22);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(23);
            throw null;
        }
        C12147n c12147nM21615n = m21615n(interfaceC9184b, interfaceC9184b2, z9);
        boolean z11 = c12147nM21615n.m21596b() == EnumC12146m.OVERRIDABLE;
        List<InterfaceC12141h> list = f46084b;
        for (InterfaceC12141h interfaceC12141h : list) {
            if (interfaceC12141h.mo11782a() != EnumC12139f.CONFLICTS_ONLY && (!z11 || interfaceC12141h.mo11782a() != EnumC12139f.SUCCESS_ONLY)) {
                int i11 = AbstractC12145l.f46078a[interfaceC12141h.mo11783b(interfaceC9184b, interfaceC9184b2, interfaceC9196f).ordinal()];
                if (i11 == 1) {
                    z11 = true;
                } else if (i11 == 2) {
                    return C12147n.m21595c("External condition");
                }
            }
        }
        if (!z11) {
            return c12147nM21615n;
        }
        for (InterfaceC12141h interfaceC12141h2 : list) {
            if (interfaceC12141h2.mo11782a() == EnumC12139f.CONFLICTS_ONLY) {
                int i12 = AbstractC12145l.f46078a[interfaceC12141h2.mo11783b(interfaceC9184b, interfaceC9184b2, interfaceC9196f).ordinal()];
                if (i12 == 1) {
                    throw new IllegalStateException("Contract violation in " + interfaceC12141h2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i12 == 2) {
                    return C12147n.m21595c("External condition");
                }
            }
        }
        C12147n c12147n = C12147n.f46081c;
        if (c12147n != null) {
            return c12147n;
        }
        C12147n.m21594a(0);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final C12147n m21615n(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2, boolean z9) {
        if (interfaceC9184b == null) {
            m21597a(28);
            throw null;
        }
        if (interfaceC9184b2 == null) {
            m21597a(29);
            throw null;
        }
        C12147n c12147nM21603i = m21603i(interfaceC9184b, interfaceC9184b2);
        if (c12147nM21603i != null) {
            return c12147nM21603i;
        }
        ArrayList arrayListM21600d = m21600d(interfaceC9184b);
        ArrayList arrayListM21600d2 = m21600d(interfaceC9184b2);
        List typeParameters = interfaceC9184b.getTypeParameters();
        List typeParameters2 = interfaceC9184b2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i11 = 0; i11 < arrayListM21600d.size(); i11++) {
                if (!InterfaceC7396d.f31016a.m15937a((AbstractC7022x) arrayListM21600d.get(i11), (AbstractC7022x) arrayListM21600d2.get(i11))) {
                    return C12147n.m21595c("Type parameter number mismatch");
                }
            }
            return new C12147n(EnumC12146m.CONFLICT, "Type parameter number mismatch");
        }
        C6999l0 c6999l0M21611f = m21611f(typeParameters, typeParameters2);
        for (int i12 = 0; i12 < typeParameters.size(); i12++) {
            InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) typeParameters.get(i12);
            InterfaceC9224s0 interfaceC9224s1 = (InterfaceC9224s0) typeParameters2.get(i12);
            if (interfaceC9224s0 == null) {
                m21597a(47);
                throw null;
            }
            if (interfaceC9224s1 == null) {
                m21597a(48);
                throw null;
            }
            List<AbstractC7022x> upperBounds = interfaceC9224s0.getUpperBounds();
            ArrayList arrayList = new ArrayList(interfaceC9224s1.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (AbstractC7022x abstractC7022x : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!m21598b(abstractC7022x, (AbstractC7022x) listIterator.next(), c6999l0M21611f));
                    listIterator.remove();
                }
            }
            return C12147n.m21595c("Type parameter bounds mismatch");
        }
        for (int i13 = 0; i13 < arrayListM21600d.size(); i13++) {
            if (!m21598b((AbstractC7022x) arrayListM21600d.get(i13), (AbstractC7022x) arrayListM21600d2.get(i13), c6999l0M21611f)) {
                return C12147n.m21595c("Value parameter type mismatch");
            }
        }
        if ((interfaceC9184b instanceof InterfaceC9227u) && (interfaceC9184b2 instanceof InterfaceC9227u) && ((InterfaceC9227u) interfaceC9184b).isSuspend() != ((InterfaceC9227u) interfaceC9184b2).isSuspend()) {
            return new C12147n(EnumC12146m.CONFLICT, "Incompatible suspendability");
        }
        if (z9) {
            AbstractC7022x returnType = interfaceC9184b.getReturnType();
            AbstractC7022x returnType2 = interfaceC9184b2.getReturnType();
            if (returnType != null && returnType2 != null && (!AbstractC6979c.m15149k(returnType2) || !AbstractC6979c.m15149k(returnType))) {
                if (!C6984e.m15179n(C6984e.f30058a, c6999l0M21611f, returnType2.mo15131s0(), returnType.mo15131s0())) {
                    return new C12147n(EnumC12146m.CONFLICT, "Return type mismatch");
                }
            }
        }
        C12147n c12147n = C12147n.f46081c;
        if (c12147n != null) {
            return c12147n;
        }
        C12147n.m21594a(0);
        throw null;
    }
}
