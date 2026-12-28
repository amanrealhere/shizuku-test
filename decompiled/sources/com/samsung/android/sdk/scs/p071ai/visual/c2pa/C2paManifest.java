package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import cg.C1701c;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p534wx.AbstractC11564l;
import p534wx.C11559g;
import p534wx.C11566n;
import p534wx.InterfaceC11562j;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.C13109m;
import p610zc.EnumC13103h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u0001GB\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b'\u0010(J¤\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001bJ\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001bR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00104\u001a\u0004\b5\u0010\u0019\"\u0004\b6\u00107R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b8\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b9\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b:\u0010\u001bR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b;\u0010\u0019R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b<\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b>\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b?\u0010\u001bR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010@\u001a\u0004\b\u0012\u0010&\"\u0004\bA\u0010BR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010(\"\u0004\bE\u0010F¨\u0006H"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paManifest;", "", "", "claimGenerator", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/ClaimGeneratorInfo;", "claimGeneratorInfo", "title", "format", "instanceId", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Ingredients;", "ingredients", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paAssertion;", "assertions", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/SignatureInfo;", "signatureInfo", AlarmParameter.FIELD_LABEL, "", "isInvalid", "Lzc/m;", "assertionsJsonArray", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/samsung/android/sdk/scs/ai/visual/c2pa/SignatureInfo;Ljava/lang/String;ZLzc/m;)V", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action;", "getActions", "()Ljava/util/List;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lcom/samsung/android/sdk/scs/ai/visual/c2pa/SignatureInfo;", "component9", "component10", "()Z", "component11", "()Lzc/m;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/samsung/android/sdk/scs/ai/visual/c2pa/SignatureInfo;Ljava/lang/String;ZLzc/m;)Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paManifest;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getClaimGenerator", "Ljava/util/List;", "getClaimGeneratorInfo", "setClaimGeneratorInfo", "(Ljava/util/List;)V", DynamicActionBarProvider.METHOD_GET_DATA, "getFormat", "getInstanceId", "getIngredients", "getAssertions", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/SignatureInfo;", "getSignatureInfo", "getLabel", "Z", "setInvalid", "(Z)V", "Lzc/m;", "getAssertionsJsonArray", "setAssertionsJsonArray", "(Lzc/m;)V", "Builder", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class C2paManifest {
    private final List<C2paAssertion> assertions;
    private C13109m assertionsJsonArray;
    private final String claimGenerator;
    private List<ClaimGeneratorInfo> claimGeneratorInfo;
    private final String format;
    private final List<Ingredients> ingredients;
    private final String instanceId;
    private boolean isInvalid;
    private final String label;
    private final SignatureInfo signatureInfo;
    private final String title;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paManifest$Builder;", "", "<init>", "()V", "TAG", "", "claimGenerator", "assertions", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paAssertion;", "addAssertion", "assertion", "build", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        private String TAG = AbstractC6416u.f28156a.mo14287b(Builder.class).mo14268k();
        private String claimGenerator = Constant.CLAIM_GENERATOR;
        private List<C2paAssertion> assertions = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC11562j build$lambda$2(C2paAssertion it) {
            AbstractC6405j.m14278f(it, "it");
            Data data = it.getData();
            List<Action> actions = data != null ? data.getActions() : null;
            if (actions == null) {
                actions = C7339v.f30921a;
            }
            return AbstractC7332o.m15765x(actions);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String build$lambda$3(Action it) {
            AbstractC6405j.m14278f(it, "it");
            return it.getAction();
        }

        public final Builder addAssertion(C2paAssertion assertion) {
            AbstractC6405j.m14278f(assertion, "assertion");
            this.assertions.add(assertion);
            return this;
        }

        public final String build() {
            if (!AbstractC7332o.m15710A(AbstractC7333p.m15780j(C2paAction.C2PA_CREATED.getStr(), C2paAction.C2PA_OPENED.getStr()), AbstractC11564l.m20812e(AbstractC11564l.m20817j(new C11559g(AbstractC7332o.m15765x(this.assertions), new C1701c(7), C11566n.f44681a), new C1701c(8))))) {
                Log.m9289d(this.TAG, "First actions is not one of CREATED or OPENED. But, it will be handled by DPS service.");
            }
            C13108l c13108l = new C13108l();
            EnumC13103h enumC13103h = EnumC13103h.LOWER_CASE_WITH_UNDERSCORES;
            Objects.requireNonNull(enumC13103h);
            c13108l.f48302c = enumC13103h;
            String strM22577j = new C13107k(c13108l).m22577j(new C2paManifest(this.claimGenerator, null, null, null, null, null, this.assertions, null, null, false, null));
            AbstractC6405j.m14277e(strM22577j, "toJson(...)");
            return strM22577j;
        }

        public final Builder claimGenerator(String claimGenerator) {
            AbstractC6405j.m14278f(claimGenerator, "claimGenerator");
            this.claimGenerator = claimGenerator;
            return this;
        }
    }

    public C2paManifest(String str, List<ClaimGeneratorInfo> list, String str2, String str3, String str4, List<Ingredients> list2, List<C2paAssertion> list3, SignatureInfo signatureInfo, String str5, boolean z9, C13109m c13109m) {
        this.claimGenerator = str;
        this.claimGeneratorInfo = list;
        this.title = str2;
        this.format = str3;
        this.instanceId = str4;
        this.ingredients = list2;
        this.assertions = list3;
        this.signatureInfo = signatureInfo;
        this.label = str5;
        this.isInvalid = z9;
        this.assertionsJsonArray = c13109m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C2paManifest copy$default(C2paManifest c2paManifest, String str, List list, String str2, String str3, String str4, List list2, List list3, SignatureInfo signatureInfo, String str5, boolean z9, C13109m c13109m, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c2paManifest.claimGenerator;
        }
        if ((i11 & 2) != 0) {
            list = c2paManifest.claimGeneratorInfo;
        }
        if ((i11 & 4) != 0) {
            str2 = c2paManifest.title;
        }
        if ((i11 & 8) != 0) {
            str3 = c2paManifest.format;
        }
        if ((i11 & 16) != 0) {
            str4 = c2paManifest.instanceId;
        }
        if ((i11 & 32) != 0) {
            list2 = c2paManifest.ingredients;
        }
        if ((i11 & 64) != 0) {
            list3 = c2paManifest.assertions;
        }
        if ((i11 & 128) != 0) {
            signatureInfo = c2paManifest.signatureInfo;
        }
        if ((i11 & 256) != 0) {
            str5 = c2paManifest.label;
        }
        if ((i11 & 512) != 0) {
            z9 = c2paManifest.isInvalid;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            c13109m = c2paManifest.assertionsJsonArray;
        }
        boolean z11 = z9;
        C13109m c13109m2 = c13109m;
        SignatureInfo signatureInfo2 = signatureInfo;
        String str6 = str5;
        List list4 = list2;
        List list5 = list3;
        String str7 = str4;
        String str8 = str2;
        return c2paManifest.copy(str, list, str8, str3, str7, list4, list5, signatureInfo2, str6, z11, c13109m2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaimGenerator() {
        return this.claimGenerator;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsInvalid() {
        return this.isInvalid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final C13109m getAssertionsJsonArray() {
        return this.assertionsJsonArray;
    }

    public final List<ClaimGeneratorInfo> component2() {
        return this.claimGeneratorInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    public final List<Ingredients> component6() {
        return this.ingredients;
    }

    public final List<C2paAssertion> component7() {
        return this.assertions;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SignatureInfo getSignatureInfo() {
        return this.signatureInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final C2paManifest copy(String claimGenerator, List<ClaimGeneratorInfo> claimGeneratorInfo, String title, String format, String instanceId, List<Ingredients> ingredients, List<C2paAssertion> assertions, SignatureInfo signatureInfo, String label, boolean isInvalid, C13109m assertionsJsonArray) {
        return new C2paManifest(claimGenerator, claimGeneratorInfo, title, format, instanceId, ingredients, assertions, signatureInfo, label, isInvalid, assertionsJsonArray);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2paManifest)) {
            return false;
        }
        C2paManifest c2paManifest = (C2paManifest) other;
        return AbstractC6405j.m14274b(this.claimGenerator, c2paManifest.claimGenerator) && AbstractC6405j.m14274b(this.claimGeneratorInfo, c2paManifest.claimGeneratorInfo) && AbstractC6405j.m14274b(this.title, c2paManifest.title) && AbstractC6405j.m14274b(this.format, c2paManifest.format) && AbstractC6405j.m14274b(this.instanceId, c2paManifest.instanceId) && AbstractC6405j.m14274b(this.ingredients, c2paManifest.ingredients) && AbstractC6405j.m14274b(this.assertions, c2paManifest.assertions) && AbstractC6405j.m14274b(this.signatureInfo, c2paManifest.signatureInfo) && AbstractC6405j.m14274b(this.label, c2paManifest.label) && this.isInvalid == c2paManifest.isInvalid && AbstractC6405j.m14274b(this.assertionsJsonArray, c2paManifest.assertionsJsonArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.samsung.android.sdk.scs.ai.visual.c2pa.Action] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public final List<Action> getActions() {
        String time;
        String issuer;
        String strM19442h;
        ?? arrayList;
        ClaimGeneratorInfo claimGeneratorInfo;
        List<C2paAssertion> list = this.assertions;
        Iterable iterable = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Data data = ((C2paAssertion) it.next()).getData();
                List<Action> actions = data != null ? data.getActions() : null;
                if (actions != null) {
                    arrayList2.add(actions);
                }
            }
            iterable = arrayList2;
        }
        C7339v c7339v = C7339v.f30921a;
        if (iterable == null) {
            iterable = c7339v;
        }
        ArrayList<??> arrayListM15776f = AbstractC7333p.m15776f(iterable);
        if (!arrayListM15776f.isEmpty()) {
            for (?? r5 : arrayListM15776f) {
                SignatureInfo signatureInfo = this.signatureInfo;
                if (signatureInfo == null || (time = signatureInfo.getTime()) == null) {
                    time = C2paManifestList.UNKNOWN_TIME;
                }
                r5.setActionTime(time);
                SignatureInfo signatureInfo2 = this.signatureInfo;
                String str = C2paManifestList.UNKNOWN_VALUE;
                if (signatureInfo2 == null || (issuer = signatureInfo2.getIssuer()) == null) {
                    issuer = C2paManifestList.UNKNOWN_VALUE;
                }
                r5.setIssuer(issuer);
                List<ClaimGeneratorInfo> list2 = this.claimGeneratorInfo;
                if ((list2 != null && (claimGeneratorInfo = (ClaimGeneratorInfo) AbstractC7332o.m15722J(list2)) != null && (strM19442h = AbstractC10177l0.m19442h(claimGeneratorInfo.getName(), " ", claimGeneratorInfo.getVersion())) != null) || (strM19442h = this.claimGenerator) != null) {
                    str = strM19442h;
                }
                r5.setClaimGenerator(str);
                r5.setInvalid(Boolean.valueOf(this.isInvalid));
                r5.setTitle(this.title);
                List<Ingredients> list3 = this.ingredients;
                if (list3 != null) {
                    arrayList = new ArrayList();
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        String title = ((Ingredients) it2.next()).getTitle();
                        if (title != null) {
                            arrayList.add(title);
                        }
                    }
                } else {
                    arrayList = c7339v;
                }
                r5.setIngredientsFile(arrayList);
            }
        }
        return arrayListM15776f;
    }

    public final List<C2paAssertion> getAssertions() {
        return this.assertions;
    }

    public final C13109m getAssertionsJsonArray() {
        return this.assertionsJsonArray;
    }

    public final String getClaimGenerator() {
        return this.claimGenerator;
    }

    public final List<ClaimGeneratorInfo> getClaimGeneratorInfo() {
        return this.claimGeneratorInfo;
    }

    public final String getFormat() {
        return this.format;
    }

    public final List<Ingredients> getIngredients() {
        return this.ingredients;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final SignatureInfo getSignatureInfo() {
        return this.signatureInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.claimGenerator;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ClaimGeneratorInfo> list = this.claimGeneratorInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.format;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instanceId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Ingredients> list2 = this.ingredients;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C2paAssertion> list3 = this.assertions;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        SignatureInfo signatureInfo = this.signatureInfo;
        int iHashCode8 = (iHashCode7 + (signatureInfo == null ? 0 : signatureInfo.hashCode())) * 31;
        String str5 = this.label;
        int iM151c = AbstractC0073a.m151c((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isInvalid);
        C13109m c13109m = this.assertionsJsonArray;
        return iM151c + (c13109m != null ? c13109m.f48316a.hashCode() : 0);
    }

    public final boolean isInvalid() {
        return this.isInvalid;
    }

    public final void setAssertionsJsonArray(C13109m c13109m) {
        this.assertionsJsonArray = c13109m;
    }

    public final void setClaimGeneratorInfo(List<ClaimGeneratorInfo> list) {
        this.claimGeneratorInfo = list;
    }

    public final void setInvalid(boolean z9) {
        this.isInvalid = z9;
    }

    public String toString() {
        String str = this.claimGenerator;
        List<ClaimGeneratorInfo> list = this.claimGeneratorInfo;
        String str2 = this.title;
        String str3 = this.format;
        String str4 = this.instanceId;
        List<Ingredients> list2 = this.ingredients;
        List<C2paAssertion> list3 = this.assertions;
        SignatureInfo signatureInfo = this.signatureInfo;
        String str5 = this.label;
        boolean z9 = this.isInvalid;
        C13109m c13109m = this.assertionsJsonArray;
        StringBuilder sb2 = new StringBuilder("C2paManifest(claimGenerator=");
        sb2.append(str);
        sb2.append(", claimGeneratorInfo=");
        sb2.append(list);
        sb2.append(", title=");
        AbstractC0073a.m146B(sb2, str2, ", format=", str3, ", instanceId=");
        sb2.append(str4);
        sb2.append(", ingredients=");
        sb2.append(list2);
        sb2.append(", assertions=");
        sb2.append(list3);
        sb2.append(", signatureInfo=");
        sb2.append(signatureInfo);
        sb2.append(", label=");
        sb2.append(str5);
        sb2.append(", isInvalid=");
        sb2.append(z9);
        sb2.append(", assertionsJsonArray=");
        sb2.append(c13109m);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ C2paManifest(String str, List list, String str2, String str3, String str4, List list2, List list3, SignatureInfo signatureInfo, String str5, boolean z9, C13109m c13109m, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, str3, str4, list2, list3, signatureInfo, str5, (i11 & 512) != 0 ? false : z9, c13109m);
    }
}
