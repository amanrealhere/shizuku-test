package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import bd.C1118n;
import cg.C1701c;
import com.google.gson.JsonElement;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.sdk.pen.ocr.C2885a;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7323g0;
import mu.C7339v;
import p566xx.AbstractC12172v;
import p610zc.C13109m;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ?2\u00020\u0001:\u0001?B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0000J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J;\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u0016J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0003J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012J\b\u0010 \u001a\u0004\u0018\u00010\u0012J\b\u0010!\u001a\u0004\u0018\u00010\u0012J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030$2\u0006\u0010\u000e\u001a\u00020\u0003J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030$J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00112\u0006\u0010\u000e\u001a\u00020\u0003J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000e\u001a\u00020\u0003J\u0018\u0010*\u001a\u0004\u0018\u00010\u00122\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0018\u0010,\u001a\u0004\u0018\u00010\u00122\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u00020\u0003H\u0002J\u0016\u00100\u001a\u00020\u00162\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0011H\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020.2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010:\u001a\u00020\u00162\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006@"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paManifestList;", "", "activeManifest", "", "manifests", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paManifest;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getActiveManifest", "()Ljava/lang/String;", "getManifests", "()Ljava/util/Map;", "getSingleTreeC2paManifestList", "manifestKey", "getSingleTreeC2paManifestListLatest", "getAllActions", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action;", "getFilteredActions", "actionType", "isAi", "", "isValid", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/util/List;", "getAllValidActions", "isAiGenerated", "isEnhanced", "isEdited", "getManifestKeys", "getManifest", "getLatestAiAction", "getLatestEditAction", "getSourceAction", "getAllEditActions", "getExif", "", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Exif;", "getExifFromSource", "getIngredientManifestInfo", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/IngredientManifestInfo;", "getActionsFromManifestKey", "getOldestAction", "actions", "getLatestAction", "calculateValidation", "", "getRootParentManifestKey", "checkInvalid", "validationStatusList", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/ValidationStatus;", "validationResult", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/ValidationResults;", "setValidationStatus", "sortedByManifest", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class C2paManifestList {
    public static final String EXIF_LABEL = "stds.exif";
    public static final String METADATA_LABEL = "c2pa.metadata";
    public static final String PARENT_RELATION = "parentOf";
    public static final String UNKNOWN_TIME = "1970-01-01T00:00:00+00:00";
    public static final String UNKNOWN_VALUE = "Unknown";
    private final String activeManifest;
    private final Map<String, C2paManifest> manifests;

    public C2paManifestList(String activeManifest, Map<String, C2paManifest> manifests) {
        AbstractC6405j.m14278f(activeManifest, "activeManifest");
        AbstractC6405j.m14278f(manifests, "manifests");
        this.activeManifest = activeManifest;
        this.manifests = manifests;
    }

    private final boolean checkInvalid(List<ValidationStatus> validationStatusList) {
        C2paSoVersionInfo c2paSoVersionInfo = ((Integer) Optional.ofNullable(SemFloatingFeature.getInstance()).map(new C2885a(2, new C3069a())).orElse(-1)).intValue() >= 20261 ? C2paSoVersionInfo.V2 : C2paSoVersionInfo.V1;
        if (validationStatusList.isEmpty()) {
            return false;
        }
        return C2paError.INSTANCE.checkInvalid(AbstractC7332o.m15727O(validationStatusList, "::", null, null, new C1701c(9), 30), c2paSoVersionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer checkInvalid$lambda$20(SemFloatingFeature semFloatingFeature) {
        return Integer.valueOf(semFloatingFeature.getInt("SEC_FLOATING_FEATURE_COMMON_CONFIG_AI_VERSION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer checkInvalid$lambda$21(Function1 function1, Object obj) {
        return (Integer) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence checkInvalid$lambda$22(ValidationStatus it) {
        AbstractC6405j.m14278f(it, "it");
        return String.valueOf(it.getCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C2paManifestList copy$default(C2paManifestList c2paManifestList, String str, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c2paManifestList.activeManifest;
        }
        if ((i11 & 2) != 0) {
            map = c2paManifestList.manifests;
        }
        return c2paManifestList.copy(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getFilteredActions$default(C2paManifestList c2paManifestList, List list, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        if ((i11 & 4) != 0) {
            bool2 = null;
        }
        return c2paManifestList.getFilteredActions(list, bool, bool2);
    }

    private final Action getLatestAction(List<Action> actions) {
        return (Action) AbstractC7332o.m15722J(sortedByManifest(actions));
    }

    private final Action getOldestAction(List<Action> actions) {
        return (Action) AbstractC7332o.m15722J(sortedByManifest(actions));
    }

    private final String getRootParentManifestKey() {
        List<Ingredients> ingredients;
        String activeManifest = this.activeManifest;
        while (true) {
            for (boolean z9 = true; z9; z9 = false) {
                C2paManifest c2paManifest = this.manifests.get(activeManifest);
                if (c2paManifest == null || (ingredients = c2paManifest.getIngredients()) == null) {
                    ingredients = C7339v.f30921a;
                }
                Iterator<Ingredients> it = ingredients.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Ingredients next = it.next();
                        if (AbstractC6405j.m14274b(next.getRelationship(), PARENT_RELATION) && next.getActiveManifest() != null) {
                            activeManifest = next.getActiveManifest();
                        }
                    }
                }
            }
            return activeManifest;
        }
    }

    public static /* synthetic */ C2paManifestList getSingleTreeC2paManifestList$default(C2paManifestList c2paManifestList, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c2paManifestList.activeManifest;
        }
        return c2paManifestList.getSingleTreeC2paManifestList(str);
    }

    private final void setValidationStatus(String manifestKey) {
        C2paManifest c2paManifest = this.manifests.get(manifestKey);
        if (c2paManifest == null) {
            return;
        }
        c2paManifest.setInvalid(true);
        C2paManifest c2paManifest2 = this.manifests.get(manifestKey);
        List<Ingredients> ingredients = c2paManifest2 != null ? c2paManifest2.getIngredients() : null;
        if (ingredients != null) {
            Iterator<Ingredients> it = ingredients.iterator();
            while (it.hasNext()) {
                String activeManifest = it.next().getActiveManifest();
                if (activeManifest != null) {
                    setValidationStatus(activeManifest);
                }
            }
        }
    }

    private final List<Action> sortedByManifest(List<Action> actions) {
        ArrayList arrayList = new ArrayList();
        AbstractC6405j.m14278f(actions, "<this>");
        sortedByManifest$preOrderSearch(arrayList, new C7323g0(actions), this, this.activeManifest);
        return arrayList;
    }

    private static final void sortedByManifest$preOrderSearch(List<Action> list, List<Action> list2, C2paManifestList c2paManifestList, String str) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (AbstractC6405j.m14274b(((Action) obj).getActiveManifest(), str)) {
                arrayList.add(obj);
            }
        }
        list.addAll(arrayList);
        Iterator<IngredientManifestInfo> it = c2paManifestList.getIngredientManifestInfo(str).iterator();
        while (it.hasNext()) {
            sortedByManifest$preOrderSearch(list, list2, c2paManifestList, it.next().getManifestKey());
        }
    }

    public final void calculateValidation() {
        ValidationResults validationResults;
        Iterator<String> it = getManifestKeys().iterator();
        while (it.hasNext()) {
            C2paManifest c2paManifest = this.manifests.get(it.next());
            List<Ingredients> ingredients = c2paManifest != null ? c2paManifest.getIngredients() : null;
            if (ingredients != null) {
                for (Ingredients ingredients2 : ingredients) {
                    List<ValidationStatus> validationStatus = ingredients2.getValidationStatus();
                    if ((validationStatus != null && checkInvalid(validationStatus)) || ((validationResults = ingredients2.getValidationResults()) != null && checkInvalid(validationResults))) {
                        String activeManifest = ingredients2.getActiveManifest();
                        if (activeManifest != null) {
                            setValidationStatus(activeManifest);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveManifest() {
        return this.activeManifest;
    }

    public final Map<String, C2paManifest> component2() {
        return this.manifests;
    }

    public final C2paManifestList copy(String activeManifest, Map<String, C2paManifest> manifests) {
        AbstractC6405j.m14278f(activeManifest, "activeManifest");
        AbstractC6405j.m14278f(manifests, "manifests");
        return new C2paManifestList(activeManifest, manifests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2paManifestList)) {
            return false;
        }
        C2paManifestList c2paManifestList = (C2paManifestList) other;
        return AbstractC6405j.m14274b(this.activeManifest, c2paManifestList.activeManifest) && AbstractC6405j.m14274b(this.manifests, c2paManifestList.manifests);
    }

    public final List<Action> getActionsFromManifestKey(String manifestKey) {
        AbstractC6405j.m14278f(manifestKey, "manifestKey");
        List<Action> allActions = getAllActions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allActions) {
            if (AbstractC6405j.m14274b(((Action) obj).getActiveManifest(), manifestKey)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getActiveManifest() {
        return this.activeManifest;
    }

    public final List<Action> getAllActions() {
        List<Action> actions;
        for (Map.Entry<String, C2paManifest> entry : this.manifests.entrySet()) {
            String key = entry.getKey();
            List<C2paAssertion> assertions = entry.getValue().getAssertions();
            C7339v c7339v = C7339v.f30921a;
            if (assertions == null) {
                assertions = c7339v;
            }
            Iterator<C2paAssertion> it = assertions.iterator();
            while (it.hasNext()) {
                Data data = it.next().getData();
                if (data == null || (actions = data.getActions()) == null) {
                    actions = c7339v;
                }
                Iterator<Action> it2 = actions.iterator();
                while (it2.hasNext()) {
                    it2.next().setActiveManifest(key);
                }
            }
        }
        Collection<C2paManifest> collectionValues = this.manifests.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it3 = collectionValues.iterator();
        while (it3.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((C2paManifest) it3.next()).getActions());
        }
        return sortedByManifest(AbstractC7332o.m15762v0(arrayList));
    }

    public final List<Action> getAllEditActions() {
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(getAllValidActions());
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListM15766x0) {
            if (!AbstractC6405j.m14274b((Action) obj, getSourceAction())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Action> getAllValidActions() {
        return getFilteredActions(null, null, Boolean.TRUE);
    }

    public final Map<Exif, String> getExif(String manifestKey) {
        C13109m assertionsJsonArray;
        Object next;
        JsonElement jsonElementM22587A;
        String strMo3828t;
        AbstractC6405j.m14278f(manifestKey, "manifestKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2paManifest manifest = getManifest(manifestKey);
        if (manifest != null && (assertionsJsonArray = manifest.getAssertionsJsonArray()) != null) {
            Iterator it = assertionsJsonArray.f48316a.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
                if (AbstractC7333p.m15780j(EXIF_LABEL, METADATA_LABEL).contains(c13113qM3825q.m22587A(AlarmParameter.FIELD_LABEL).mo3828t())) {
                    C13113q c13113qM3825q2 = c13113qM3825q.m22587A("data").m3825q();
                    C1118n c1118n = c13113qM3825q2.f48318a;
                    for (Exif exif : Exif.values()) {
                        Set setKeySet = c1118n.keySet();
                        if (!setKeySet.isEmpty()) {
                            Iterator it2 = setKeySet.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC12172v.m21687h((String) it2.next(), exif.getStr(), true)) {
                                    Iterator it3 = c1118n.keySet().iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it3.next();
                                    } while (!AbstractC12172v.m21687h((String) next, exif.getStr(), true));
                                    String str = (String) next;
                                    if (str != null && (jsonElementM22587A = c13113qM3825q2.m22587A(str)) != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
                                        linkedHashMap.put(exif, strMo3828t);
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final Map<Exif, String> getExifFromSource() {
        return getExif(getRootParentManifestKey());
    }

    public final List<Action> getFilteredActions(List<String> actionType, Boolean isAi, Boolean isValid) {
        ArrayList arrayList;
        List<Action> allActions = getAllActions();
        if (actionType != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : allActions) {
                if (AbstractC7332o.m15710A(actionType, ((Action) obj).getAction())) {
                    arrayList2.add(obj);
                }
            }
            allActions = arrayList2;
        }
        if (isAi != null) {
            if (isAi.booleanValue()) {
                arrayList = new ArrayList();
                for (Object obj2 : allActions) {
                    if (((Action) obj2).isAiGenerated()) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = new ArrayList();
                for (Object obj3 : allActions) {
                    if (!((Action) obj3).isAiGenerated()) {
                        arrayList.add(obj3);
                    }
                }
            }
            allActions = arrayList;
        }
        if (isValid == null) {
            return allActions;
        }
        if (isValid.booleanValue()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : allActions) {
                if (AbstractC6405j.m14274b(((Action) obj4).isInvalid(), Boolean.FALSE)) {
                    arrayList3.add(obj4);
                }
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : allActions) {
            if (AbstractC6405j.m14274b(((Action) obj5).isInvalid(), Boolean.TRUE)) {
                arrayList4.add(obj5);
            }
        }
        return arrayList4;
    }

    public final List<IngredientManifestInfo> getIngredientManifestInfo(String manifestKey) {
        List<Ingredients> ingredients;
        AbstractC6405j.m14278f(manifestKey, "manifestKey");
        ArrayList arrayList = new ArrayList();
        C2paManifest c2paManifest = this.manifests.get(manifestKey);
        if (c2paManifest == null || (ingredients = c2paManifest.getIngredients()) == null) {
            ingredients = C7339v.f30921a;
        }
        for (Ingredients ingredients2 : ingredients) {
            String activeManifest = ingredients2.getActiveManifest();
            boolean zM14274b = AbstractC6405j.m14274b(ingredients2.getRelationship(), PARENT_RELATION);
            if (activeManifest != null) {
                if (zM14274b) {
                    arrayList.add(0, new IngredientManifestInfo(activeManifest, zM14274b));
                } else {
                    arrayList.add(new IngredientManifestInfo(activeManifest, zM14274b));
                }
            }
        }
        return arrayList;
    }

    public final Action getLatestAiAction() {
        Boolean bool = Boolean.TRUE;
        return getLatestAction(getFilteredActions(null, bool, bool));
    }

    public final Action getLatestEditAction() {
        return (Action) AbstractC7332o.m15730R(getAllEditActions());
    }

    public final C2paManifest getManifest(String manifestKey) {
        AbstractC6405j.m14278f(manifestKey, "manifestKey");
        return this.manifests.get(manifestKey);
    }

    public final List<String> getManifestKeys() {
        return AbstractC7332o.m15762v0(this.manifests.keySet());
    }

    public final Map<String, C2paManifest> getManifests() {
        return this.manifests;
    }

    public final C2paManifestList getSingleTreeC2paManifestList(String manifestKey) {
        AbstractC6405j.m14278f(manifestKey, "manifestKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String manifestKey2 = manifestKey;
        while (true) {
            C2paManifest manifest = getManifest(manifestKey2);
            if (manifest == null) {
                break;
            }
            linkedHashMap.put(manifestKey2, manifest);
            List<IngredientManifestInfo> ingredientManifestInfo = getIngredientManifestInfo(manifestKey2);
            if (ingredientManifestInfo.size() != 1) {
                break;
            }
            manifestKey2 = ingredientManifestInfo.get(0).getManifestKey();
        }
        return new C2paManifestList(manifestKey, linkedHashMap);
    }

    public final C2paManifestList getSingleTreeC2paManifestListLatest() {
        return getSingleTreeC2paManifestList(this.activeManifest);
    }

    public final Action getSourceAction() {
        String rootParentManifestKey = getRootParentManifestKey();
        for (Action action : getFilteredActions(AbstractC7333p.m15779i(C2paAction.C2PA_CREATED.getStr()), null, Boolean.TRUE)) {
            if (AbstractC6405j.m14274b(action.getActiveManifest(), rootParentManifestKey)) {
                return action;
            }
        }
        return null;
    }

    public int hashCode() {
        return this.manifests.hashCode() + (this.activeManifest.hashCode() * 31);
    }

    public final boolean isAiGenerated() {
        List<Action> allValidActions = getAllValidActions();
        if (allValidActions != null && allValidActions.isEmpty()) {
            return false;
        }
        Iterator<T> it = allValidActions.iterator();
        while (it.hasNext()) {
            if (((Action) it.next()).isAiGenerated()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEdited() {
        List<Action> allValidActions = getAllValidActions();
        if (allValidActions != null && allValidActions.isEmpty()) {
            return false;
        }
        Iterator<T> it = allValidActions.iterator();
        while (it.hasNext()) {
            if (((Action) it.next()).isEdited()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEnhanced() {
        List<Action> allValidActions = getAllValidActions();
        if (allValidActions != null && allValidActions.isEmpty()) {
            return false;
        }
        Iterator<T> it = allValidActions.iterator();
        while (it.hasNext()) {
            if (((Action) it.next()).isEnhanced()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "C2paManifestList(activeManifest=" + this.activeManifest + ", manifests=" + this.manifests + ")";
    }

    private final boolean checkInvalid(ValidationResults validationResult) {
        ValidationResultMap activeManifest = validationResult.getActiveManifest();
        List<ValidationStatus> failure = activeManifest != null ? activeManifest.getFailure() : null;
        if (failure == null || failure.isEmpty()) {
            return false;
        }
        ValidationResultMap activeManifest2 = validationResult.getActiveManifest();
        AbstractC6405j.m14275c(activeManifest2);
        List<ValidationStatus> failure2 = activeManifest2.getFailure();
        AbstractC6405j.m14275c(failure2);
        return checkInvalid(failure2);
    }
}
