package p358ov;

import androidx.room.C0656l;
import aq.C0726b0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p010a9.C0178c;
import p038bx.AbstractC1226e;
import p143f9.C4679l;
import p202hx.C5500k;
import p226ix.C5895a;
import p226ix.C5896b;
import p226ix.C5897c;
import p226ix.C5898d;
import p263kd.C6359a;
import p271kx.C6445e;
import p271kx.C6449i;
import p271kx.C6452l;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p378pv.C8273a;
import p378pv.C8283k;
import p403qr.C8642l;
import p432rv.AbstractC9231w;
import p432rv.C9202h0;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10426b0;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p522w9.AbstractC11037eb;
import p565xw.AbstractC12138e;
import p622zv.EnumC13187c;
import sv.C9541g;
import sv.InterfaceC9542h;
import tv.C9888a;
import tv.InterfaceC9889b;
import tv.InterfaceC9891d;

/* JADX INFO: renamed from: ov.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8039i {

    /* JADX INFO: renamed from: e */
    public static final C10473f f34015e = C10473f.m19775g("<built-ins module>");

    /* JADX INFO: renamed from: a */
    public C10467z f34016a;

    /* JADX INFO: renamed from: b */
    public final C6449i f34017b;

    /* JADX INFO: renamed from: c */
    public final C6445e f34018c;

    /* JADX INFO: renamed from: d */
    public final C6452l f34019d;

    public AbstractC8039i(C6452l c6452l) {
        this.f34019d = c6452l;
        c6452l.m14337a(new C8036f(this, 0));
        this.f34017b = new C6449i(c6452l, new C8036f(this, 1));
        this.f34018c = c6452l.m14338b(new C8037g(this, 0));
    }

    /* JADX INFO: renamed from: A */
    public static boolean m17066A(AbstractC7022x abstractC7022x, C10471d c10471d) {
        if (abstractC7022x == null) {
            m17075a(97);
            throw null;
        }
        if (c10471d != null) {
            return m17073H(abstractC7022x.mo15168i0(), c10471d);
        }
        m17075a(98);
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m17067B(AbstractC7022x abstractC7022x, C10471d c10471d) {
        if (c10471d != null) {
            return m17066A(abstractC7022x, c10471d) && !abstractC7022x.mo15124k0();
        }
        m17075a(135);
        throw null;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m17068C(InterfaceC9227u interfaceC9227u) {
        if (interfaceC9227u.mo16224a().getAnnotations().mo13018n(AbstractC8046p.f34074m)) {
            return true;
        }
        if (!(interfaceC9227u instanceof InterfaceC9212m0)) {
            return false;
        }
        InterfaceC9212m0 interfaceC9212m0 = (InterfaceC9212m0) interfaceC9227u;
        boolean zMo16234b0 = interfaceC9212m0.mo16234b0();
        C10440i0 c10440i0Mo16233b = interfaceC9212m0.mo16233b();
        C10442j0 c10442j0Mo16235c = interfaceC9212m0.mo16235c();
        if (c10440i0Mo16233b == null || !m17068C(c10440i0Mo16233b)) {
            return false;
        }
        if (zMo16234b0) {
            return c10442j0Mo16235c != null && m17068C(c10442j0Mo16235c);
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m17069D(AbstractC7022x abstractC7022x, C10471d c10471d) {
        if (abstractC7022x == null) {
            m17075a(105);
            throw null;
        }
        if (c10471d != null) {
            return !abstractC7022x.mo15124k0() && m17066A(abstractC7022x, c10471d);
        }
        m17075a(106);
        throw null;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m17070E(AbstractC7022x abstractC7022x) {
        if (abstractC7022x != null) {
            return m17066A(abstractC7022x, AbstractC8046p.f34057b) && !AbstractC7027z0.m15230e(abstractC7022x);
        }
        m17075a(136);
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m17071F(AbstractC7022x abstractC7022x) {
        if (abstractC7022x.mo15124k0()) {
            return false;
        }
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        return (interfaceC9203iMo13435f instanceof InterfaceC9196f) && m17078t((InterfaceC9196f) interfaceC9203iMo13435f) != null;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m17072G(AbstractC7022x abstractC7022x) {
        return m17069D(abstractC7022x, AbstractC8046p.f34065f);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m17073H(InterfaceC7001m0 interfaceC7001m0, C10471d c10471d) {
        if (interfaceC7001m0 == null) {
            m17075a(101);
            throw null;
        }
        if (c10471d != null) {
            InterfaceC9203i interfaceC9203iMo13435f = interfaceC7001m0.mo13435f();
            return (interfaceC9203iMo13435f instanceof InterfaceC9196f) && m17076b((InterfaceC9196f) interfaceC9203iMo13435f, c10471d);
        }
        m17075a(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m17074I(InterfaceC9203i interfaceC9203i) {
        if (interfaceC9203i == null) {
            m17075a(10);
            throw null;
        }
        for (InterfaceC9209l interfaceC9209lMo14041j = interfaceC9203i; interfaceC9209lMo14041j != null; interfaceC9209lMo14041j = interfaceC9209lMo14041j.mo14041j()) {
            if (interfaceC9209lMo14041j instanceof InterfaceC9197f0) {
                C10470c c10470c = ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f;
                C10473f segment = AbstractC8047q.f34098k;
                c10470c.getClass();
                AbstractC6405j.m14278f(segment, "segment");
                return c10470c.f41884a.m19769h(segment);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17075a(int i11) {
        String str;
        int i12;
        if (i11 != 11 && i11 != 13 && i11 != 15 && i11 != 69 && i11 != 74 && i11 != 81 && i11 != 84 && i11 != 86 && i11 != 87) {
            switch (i11) {
                default:
                    switch (i11) {
                        default:
                            switch (i11) {
                                default:
                                    switch (i11) {
                                        case MOCRLang.UKRAINIAN /* 55 */:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                                        case 64:
                                        case 65:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                        case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case MOCRLang.CYRILLIC /* 50 */:
                                case 51:
                                case 52:
                                case MOCRLang.RUSSIAN /* 53 */:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case MOCRLang.KOREAN /* 40 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i11 != 11 && i11 != 13 && i11 != 15 && i11 != 69 && i11 != 74 && i11 != 81 && i11 != 84 && i11 != 86 && i11 != 87) {
            switch (i11) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i12 = 2;
                    break;
                default:
                    switch (i11) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case MOCRLang.KOREAN /* 40 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i12 = 2;
                            break;
                        default:
                            switch (i11) {
                                case 48:
                                case 49:
                                case MOCRLang.CYRILLIC /* 50 */:
                                case 51:
                                case 52:
                                case MOCRLang.RUSSIAN /* 53 */:
                                    i12 = 2;
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.UKRAINIAN /* 55 */:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                                        case 64:
                                        case 65:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                        case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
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
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
            case 38:
            case 39:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case MOCRLang.UKRAINIAN /* 55 */:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
            case 64:
            case 65:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER /* 103 */:
            case 107:
            case OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC /* 108 */:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case LlmServiceConst.Error.Code.DEVICE_INIT_ERROR /* 102 */:
            case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case MOCRLang.SERBIAN /* 54 */:
            case 88:
            case MOCRLang.DEVANAGARI /* 90 */:
            case MOCRLang.HINDI /* 91 */:
            case MOCRLang.MARATHI /* 92 */:
            case MOCRLang.NEPALI /* 93 */:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case MOCRLang.TELUGU /* 110 */:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case MOCRLang.KANNADA /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case MOCRLang.THAI /* 130 */:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case MOCRLang.BENGALI /* 140 */:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case MOCRLang.PUNJABI /* 161 */:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case MOCRLang.JAPANESE /* 70 */:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case MOCRLang.GURMUKHI /* 160 */:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i11 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i11 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i11 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i11 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i11 == 81 || i11 == 84) {
            objArr[1] = "getArrayType";
        } else if (i11 == 86) {
            objArr[1] = "getEnumType";
        } else if (i11 != 87) {
            switch (i11) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i11) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case MOCRLang.KOREAN /* 40 */:
                            objArr[1] = "getMutableSet";
                            break;
                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                            objArr[1] = "getMap";
                            break;
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i11) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case MOCRLang.CYRILLIC /* 50 */:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case MOCRLang.RUSSIAN /* 53 */:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.UKRAINIAN /* 55 */:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                            objArr[1] = "getStringType";
                                            break;
                                        case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i11) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 37:
            case 38:
            case 39:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case MOCRLang.CYRILLIC /* 50 */:
            case 51:
            case 52:
            case MOCRLang.RUSSIAN /* 53 */:
            case MOCRLang.UKRAINIAN /* 55 */:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
            case 64:
            case 65:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case MOCRLang.SERBIAN /* 54 */:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case MOCRLang.JAPANESE /* 70 */:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case MOCRLang.NEPALI /* 93 */:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case MOCRLang.DEVANAGARI /* 90 */:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case MOCRLang.HINDI /* 91 */:
                objArr[2] = "isPrimitiveArray";
                break;
            case MOCRLang.MARATHI /* 92 */:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case LlmServiceConst.Error.Code.DEVICE_INIT_ERROR /* 102 */:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER /* 103 */:
            case Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER /* 104 */:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC /* 108 */:
            case 109:
                objArr[2] = "isAny";
                break;
            case MOCRLang.TELUGU /* 110 */:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case MOCRLang.KANNADA /* 120 */:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case MOCRLang.THAI /* 130 */:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case MOCRLang.BENGALI /* 140 */:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case MOCRLang.GURMUKHI /* 160 */:
                objArr[2] = "isDeprecated";
                break;
            case MOCRLang.PUNJABI /* 161 */:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 13 && i11 != 15 && i11 != 69 && i11 != 74 && i11 != 81 && i11 != 84 && i11 != 86 && i11 != 87) {
            switch (i11) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i11) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        case 37:
                        case 38:
                        case 39:
                        case MOCRLang.KOREAN /* 40 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i11) {
                                case 48:
                                case 49:
                                case MOCRLang.CYRILLIC /* 50 */:
                                case 51:
                                case 52:
                                case MOCRLang.RUSSIAN /* 53 */:
                                    break;
                                default:
                                    switch (i11) {
                                        case MOCRLang.UKRAINIAN /* 55 */:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                                        case 64:
                                        case 65:
                                        case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                        case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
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
    public static boolean m17076b(InterfaceC9196f interfaceC9196f, C10471d c10471d) {
        if (interfaceC9196f == null) {
            m17075a(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            throw null;
        }
        if (c10471d != null) {
            return interfaceC9196f.getName().equals(c10471d.m19768g()) && c10471d.equals(AbstractC12138e.m21572g(interfaceC9196f));
        }
        m17075a(Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER);
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public static EnumC8042l m17077r(InterfaceC9203i interfaceC9203i) {
        if (interfaceC9203i == null) {
            m17075a(77);
            throw null;
        }
        if (AbstractC8046p.f34064e0.contains(interfaceC9203i.getName())) {
            return (EnumC8042l) AbstractC8046p.f34068g0.get(AbstractC12138e.m21572g(interfaceC9203i));
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static EnumC8042l m17078t(InterfaceC9196f interfaceC9196f) {
        if (AbstractC8046p.f34062d0.contains(interfaceC9196f.getName())) {
            return (EnumC8042l) AbstractC8046p.f34066f0.get(AbstractC12138e.m21572g(interfaceC9196f));
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m17079x(AbstractC7022x abstractC7022x) {
        if (abstractC7022x != null) {
            return m17066A(abstractC7022x, AbstractC8046p.f34055a);
        }
        m17075a(139);
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m17080y(AbstractC7022x abstractC7022x) {
        if (abstractC7022x != null) {
            return m17066A(abstractC7022x, AbstractC8046p.f34067g);
        }
        m17075a(88);
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m17081z(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l != null) {
            return AbstractC12138e.m21574i(interfaceC9209l, C5897c.class, false) != null;
        }
        m17075a(9);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: c */
    public final void m17082c() {
        C10473f moduleName = f34015e;
        AbstractC6405j.m14278f(moduleName, "moduleName");
        C6452l c6452l = this.f34019d;
        C10467z c10467z = new C10467z(moduleName, c6452l, this, 48);
        this.f34016a = c10467z;
        InterfaceC8033c.f34006a.getClass();
        InterfaceC8033c interfaceC8033c = (InterfaceC8033c) C8032b.f34005b.getValue();
        C10467z builtInsModule = this.f34016a;
        Iterable classDescriptorFactories = mo17092m();
        InterfaceC9891d platformDependentDeclarationFilter = mo17095p();
        InterfaceC9889b additionalClassPartsProvider = mo17083d();
        C5896b c5896b = (C5896b) interfaceC8033c;
        c5896b.getClass();
        AbstractC6405j.m14278f(builtInsModule, "builtInsModule");
        AbstractC6405j.m14278f(classDescriptorFactories, "classDescriptorFactories");
        AbstractC6405j.m14278f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        AbstractC6405j.m14278f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<C10470c> packageFqNames = AbstractC8047q.f34105r;
        C0656l c0656l = new C0656l(1, c5896b.f26484b, C5898d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, 7);
        AbstractC6405j.m14278f(packageFqNames, "packageFqNames");
        ArrayList arrayList = new ArrayList();
        for (C10470c c10470c : packageFqNames) {
            C5895a.f26483m.getClass();
            InputStream inputStream = (InputStream) c0656l.invoke(C5895a.m13481a(c10470c));
            C5897c c5897cM20368a = inputStream != null ? AbstractC11037eb.m20368a(c10470c, c6452l, builtInsModule, inputStream) : null;
            if (c5897cM20368a != null) {
                arrayList.add(c5897cM20368a);
            }
        }
        C9202h0 c9202h0 = new C9202h0(arrayList);
        C0726b0 c0726b0 = new C0726b0(c6452l, builtInsModule);
        C8642l c8642l = new C8642l(16, c9202h0);
        C5895a c5895a = C5895a.f26483m;
        C5500k c5500k = new C5500k(c6452l, builtInsModule, c8642l, new C4679l(builtInsModule, c0726b0, c5895a), c9202h0, classDescriptorFactories, c0726b0, additionalClassPartsProvider, platformDependentDeclarationFilter, c5895a.f24240a, null, new C6359a(c6452l), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C5897c) it.next()).m13482a1(c5500k);
        }
        c10467z.f41870L = c9202h0;
        C10467z c10467z2 = this.f34016a;
        c10467z2.getClass();
        c10467z2.f41869H = new C0178c(AbstractC7329l.m15681O(new C10467z[]{c10467z2}));
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC9889b mo17083d() {
        return C9888a.f40551b;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC6977b0 m17084e() {
        AbstractC6977b0 abstractC6977b0Mo14055n = m17090k("Any").mo14055n();
        if (abstractC6977b0Mo14055n != null) {
            return abstractC6977b0Mo14055n;
        }
        m17075a(51);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC7022x m17085f(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            m17075a(68);
            throw null;
        }
        AbstractC7022x abstractC7022xM17086g = m17086g(abstractC7022x);
        if (abstractC7022xM17086g != null) {
            return abstractC7022xM17086g;
        }
        throw new IllegalStateException("not array: " + abstractC7022x);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX INFO: renamed from: g */
    public final AbstractC7022x m17086g(AbstractC7022x abstractC7022x) {
        C10469b c10469bM2945f;
        C10469b c10469b;
        InterfaceC9196f interfaceC9196fM18477d;
        AbstractC6977b0 abstractC6977b0Mo14055n;
        if (abstractC7022x == null) {
            m17075a(70);
            throw null;
        }
        if (!m17080y(abstractC7022x)) {
            AbstractC6978b1 abstractC6978b1M15232g = AbstractC7027z0.m15232g(abstractC7022x, false);
            AbstractC7022x abstractC7022x2 = (AbstractC7022x) ((C8038h) this.f34017b.invoke()).f34014b.get(abstractC6978b1M15232g);
            if (abstractC7022x2 != null) {
                return abstractC7022x2;
            }
            int i11 = AbstractC12138e.f46073a;
            InterfaceC9203i interfaceC9203iMo13435f = abstractC6978b1M15232g.mo15168i0().mo13435f();
            InterfaceC9182a0 interfaceC9182a0M21570e = interfaceC9203iMo13435f == null ? null : AbstractC12138e.m21570e(interfaceC9203iMo13435f);
            if (interfaceC9182a0M21570e != null) {
                InterfaceC9203i interfaceC9203iMo13435f2 = abstractC6978b1M15232g.mo15168i0().mo13435f();
                if (interfaceC9203iMo13435f2 == null) {
                    abstractC6977b0Mo14055n = null;
                } else {
                    Set set = AbstractC8051u.f34107a;
                    C10473f name = interfaceC9203iMo13435f2.getName();
                    AbstractC6405j.m14278f(name, "name");
                    if (!AbstractC8051u.f34110d.contains(name) || (c10469bM2945f = AbstractC1226e.m2945f(interfaceC9203iMo13435f2)) == null || (c10469b = (C10469b) AbstractC8051u.f34108b.get(c10469bM2945f)) == null || (interfaceC9196fM18477d = AbstractC9231w.m18477d(interfaceC9182a0M21570e, c10469b)) == null) {
                        abstractC6977b0Mo14055n = null;
                    } else {
                        abstractC6977b0Mo14055n = interfaceC9196fM18477d.mo14055n();
                    }
                }
                if (abstractC6977b0Mo14055n != null) {
                    return abstractC6977b0Mo14055n;
                }
            }
        } else if (abstractC7022x.mo15166R().size() == 1) {
            return ((AbstractC7007p0) abstractC7022x.mo15166R().get(0)).mo15190b();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC6977b0 m17087h(AbstractC7022x abstractC7022x, EnumC6981c1 enumC6981c1) {
        if (enumC6981c1 == null) {
            m17075a(82);
            throw null;
        }
        if (abstractC7022x != null) {
            return m17088i(enumC6981c1, abstractC7022x, C9541g.f39176a);
        }
        m17075a(83);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC6977b0 m17088i(EnumC6981c1 enumC6981c1, AbstractC7022x abstractC7022x, InterfaceC9542h interfaceC9542h) {
        if (enumC6981c1 == null) {
            m17075a(78);
            throw null;
        }
        if (abstractC7022x != null) {
            return AbstractC6979c.m15158t(AbstractC6979c.m15135D(interfaceC9542h), m17090k("Array"), Collections.singletonList(new C6989g0(abstractC7022x, enumC6981c1)));
        }
        m17075a(79);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC9196f m17089j(C10470c c10470c) {
        if (c10470c == null) {
            m17075a(12);
            throw null;
        }
        InterfaceC9196f interfaceC9196fM18483j = AbstractC9231w.m18483j(m17091l(), c10470c, EnumC13187c.FROM_BUILTINS);
        if (interfaceC9196fM18483j != null) {
            return interfaceC9196fM18483j;
        }
        m17075a(13);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC9196f m17090k(String str) {
        if (str != null) {
            return (InterfaceC9196f) this.f34018c.invoke(C10473f.m19773e(str));
        }
        m17075a(14);
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final C10467z m17091l() {
        this.f34016a.getClass();
        C10467z c10467z = this.f34016a;
        if (c10467z != null) {
            return c10467z;
        }
        m17075a(7);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public Iterable mo17092m() {
        List listSingletonList = Collections.singletonList(new C8273a(this.f34019d, m17091l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        m17075a(5);
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 m17093n() {
        AbstractC6977b0 abstractC6977b0Mo14055n = m17090k("Nothing").mo14055n();
        if (abstractC6977b0Mo14055n != null) {
            return abstractC6977b0Mo14055n;
        }
        m17075a(49);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC6977b0 m17094o() {
        AbstractC6977b0 abstractC6977b0Mo14021u0 = m17084e().mo14021u0(true);
        if (abstractC6977b0Mo14021u0 != null) {
            return abstractC6977b0Mo14021u0;
        }
        m17075a(52);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC9891d mo17095p() {
        return C9888a.f40553d;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC6977b0 m17096q(EnumC8042l enumC8042l) {
        if (enumC8042l == null) {
            m17075a(73);
            throw null;
        }
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) ((C8038h) this.f34017b.invoke()).f34013a.get(enumC8042l);
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        m17075a(74);
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC6977b0 m17097s(EnumC8042l enumC8042l) {
        if (enumC8042l == null) {
            m17075a(54);
            throw null;
        }
        AbstractC6977b0 abstractC6977b0Mo14055n = m17090k(enumC8042l.m17106f().m19776b()).mo14055n();
        if (abstractC6977b0Mo14055n != null) {
            return abstractC6977b0Mo14055n;
        }
        m17075a(55);
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC6977b0 m17098u() {
        AbstractC6977b0 abstractC6977b0Mo14055n = m17090k("String").mo14055n();
        if (abstractC6977b0Mo14055n != null) {
            return abstractC6977b0Mo14055n;
        }
        m17075a(66);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC9196f m17099v(int i11) {
        InterfaceC9196f interfaceC9196fM17089j = m17089j(AbstractC8047q.f34093f.m19760a(C10473f.m19773e(C8283k.f34860c.f34862b + i11)));
        if (interfaceC9196fM17089j != null) {
            return interfaceC9196fM17089j;
        }
        m17075a(18);
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC6977b0 m17100w() {
        AbstractC6977b0 abstractC6977b0Mo14055n = m17090k("Unit").mo14055n();
        if (abstractC6977b0Mo14055n != null) {
            return abstractC6977b0Mo14055n;
        }
        m17075a(65);
        throw null;
    }
}
