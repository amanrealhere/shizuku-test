package p488uv;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.ocr.MOCRLang;
import gw.C5195f;
import java.util.LinkedHashMap;
import java.util.List;
import mu.C7339v;
import p129ew.C4328o;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9225t;
import p432rv.InterfaceC9227u;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C10459s implements InterfaceC9225t {

    /* JADX INFO: renamed from: H */
    public final List f41802H;

    /* JADX INFO: renamed from: L */
    public C10462u f41803L;

    /* JADX INFO: renamed from: M */
    public C10462u f41804M;

    /* JADX INFO: renamed from: Q */
    public AbstractC7022x f41805Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f41806V1;

    /* JADX INFO: renamed from: X */
    public C10473f f41807X;

    /* JADX INFO: renamed from: Y */
    public boolean f41808Y;

    /* JADX INFO: renamed from: Z */
    public boolean f41809Z;

    /* JADX INFO: renamed from: a */
    public AbstractC7013s0 f41810a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9209l f41811b;

    /* JADX INFO: renamed from: c */
    public EnumC9237z f41812c;

    /* JADX INFO: renamed from: d */
    public C4328o f41813d;

    /* JADX INFO: renamed from: e */
    public InterfaceC9227u f41814e;

    /* JADX INFO: renamed from: f */
    public EnumC9187c f41815f;

    /* JADX INFO: renamed from: h2 */
    public boolean f41816h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f41817i2;

    /* JADX INFO: renamed from: j2 */
    public C7339v f41818j2;

    /* JADX INFO: renamed from: k2 */
    public InterfaceC9542h f41819k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f41820l2;

    /* JADX INFO: renamed from: m2 */
    public final LinkedHashMap f41821m2;

    /* JADX INFO: renamed from: n2 */
    public Boolean f41822n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f41823o2;

    /* JADX INFO: renamed from: p2 */
    public final /* synthetic */ AbstractC10461t f41824p2;

    /* JADX INFO: renamed from: s */
    public List f41825s;

    public C10459s(AbstractC10461t abstractC10461t, AbstractC7013s0 abstractC7013s0, InterfaceC9209l interfaceC9209l, EnumC9237z enumC9237z, C4328o c4328o, EnumC9187c enumC9187c, List list, List list2, C10462u c10462u, AbstractC7022x abstractC7022x) {
        if (abstractC7013s0 == null) {
            m19737a(0);
            throw null;
        }
        if (interfaceC9209l == null) {
            m19737a(1);
            throw null;
        }
        if (enumC9237z == null) {
            m19737a(2);
            throw null;
        }
        if (c4328o == null) {
            m19737a(3);
            throw null;
        }
        if (enumC9187c == null) {
            m19737a(4);
            throw null;
        }
        if (list == null) {
            m19737a(5);
            throw null;
        }
        if (list2 == null) {
            m19737a(6);
            throw null;
        }
        if (abstractC7022x == null) {
            m19737a(7);
            throw null;
        }
        this.f41824p2 = abstractC10461t;
        this.f41814e = null;
        this.f41804M = abstractC10461t.f41830Q;
        this.f41808Y = true;
        this.f41809Z = false;
        this.f41806V1 = false;
        this.f41816h2 = false;
        this.f41817i2 = abstractC10461t.f41840l2;
        this.f41818j2 = null;
        this.f41819k2 = null;
        this.f41820l2 = abstractC10461t.f41841m2;
        this.f41821m2 = new LinkedHashMap();
        this.f41822n2 = null;
        this.f41823o2 = false;
        this.f41810a = abstractC7013s0;
        this.f41811b = interfaceC9209l;
        this.f41812c = enumC9237z;
        this.f41813d = c4328o;
        this.f41815f = enumC9187c;
        this.f41825s = list;
        this.f41802H = list2;
        this.f41803L = c10462u;
        this.f41805Q = abstractC7022x;
        this.f41807X = null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m19737a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                i12 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i11) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case MOCRLang.KOREAN /* 40 */:
                objArr[1] = "putUserData";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                objArr[1] = "getSubstitution";
                break;
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i11) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
            case 38:
            case MOCRLang.KOREAN /* 40 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: B */
    public final InterfaceC9225t mo11596B() {
        this.f41809Z = true;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: b */
    public final InterfaceC9225t mo11620b(EnumC9187c enumC9187c) {
        if (enumC9187c != null) {
            this.f41815f = enumC9187c;
            return this;
        }
        m19737a(14);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    public final InterfaceC9227u build() {
        return this.f41824p2.mo17373c1(this);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: e */
    public final InterfaceC9225t mo11625e(List list) {
        this.f41825s = list;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: f */
    public final InterfaceC9225t mo11627f(InterfaceC9542h interfaceC9542h) {
        if (interfaceC9542h != null) {
            this.f41819k2 = interfaceC9542h;
            return this;
        }
        m19737a(35);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: i */
    public final InterfaceC9225t mo11629i() {
        this.f41806V1 = true;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: j */
    public final InterfaceC9225t mo11630j(C4328o c4328o) {
        if (c4328o != null) {
            this.f41813d = c4328o;
            return this;
        }
        m19737a(12);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: l */
    public final InterfaceC9225t mo11631l(AbstractC7022x abstractC7022x) {
        if (abstractC7022x != null) {
            this.f41805Q = abstractC7022x;
            return this;
        }
        m19737a(23);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: m */
    public final InterfaceC9225t mo11632m() {
        this.f41821m2.put(C5195f.f24235z2, Boolean.TRUE);
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: n */
    public final InterfaceC9225t mo11633n() {
        this.f41820l2 = true;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: o */
    public final InterfaceC9225t mo11634o() {
        this.f41808Y = false;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: p */
    public final InterfaceC9225t mo11635p(C10462u c10462u) {
        this.f41804M = c10462u;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: r */
    public final InterfaceC9225t mo11636r(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l != null) {
            this.f41811b = interfaceC9209l;
            return this;
        }
        m19737a(8);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: t */
    public final InterfaceC9225t mo11637t() {
        this.f41818j2 = C7339v.f30921a;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: u */
    public final InterfaceC9225t mo11638u() {
        this.f41817i2 = true;
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: w */
    public final InterfaceC9225t mo11639w(EnumC9237z enumC9237z) {
        if (enumC9237z != null) {
            this.f41812c = enumC9237z;
            return this;
        }
        m19737a(10);
        throw null;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: z */
    public final InterfaceC9225t mo11640z(C10473f c10473f) {
        if (c10473f != null) {
            this.f41807X = c10473f;
            return this;
        }
        m19737a(17);
        throw null;
    }
}
