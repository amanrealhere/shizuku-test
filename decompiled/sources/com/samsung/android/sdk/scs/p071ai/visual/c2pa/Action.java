package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import ad.InterfaceC0241b;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12165o;
import p610zc.C13113q;
import p610zc.C13115s;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b8\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001LB\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u00104\u001a\u00020\rJ\u0006\u00105\u001a\u00020\rJ\u0006\u00106\u001a\u00020\rJ\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011J\u0012\u00108\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¤\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020\r2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020JHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\f\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R\u0011\u00102\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b3\u0010\u0016¨\u0006M"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action;", "", CommandContract.KEY_ACTION, "", "digitalSourceType", "softwareAgentElement", "Lcom/google/gson/JsonElement;", "parameters", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Parameters;", "actionTime", "issuer", "claimGenerator", "isInvalid", "", "title", "activeManifest", "ingredientsFile", "", "instanceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "getDigitalSourceType", "getSoftwareAgentElement", "()Lcom/google/gson/JsonElement;", "getParameters", "()Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Parameters;", "getActionTime", "setActionTime", "getIssuer", "setIssuer", "getClaimGenerator", "setClaimGenerator", "()Ljava/lang/Boolean;", "setInvalid", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", DynamicActionBarProvider.METHOD_GET_DATA, "setTitle", "getActiveManifest", "setActiveManifest", "getIngredientsFile", "()Ljava/util/List;", "setIngredientsFile", "(Ljava/util/List;)V", "getInstanceId", "setInstanceId", "softwareAgent", "getSoftwareAgent", "isAiGenerated", "isEnhanced", "isEdited", "getAuthorsList", "hasAiSourceType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Parameters;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action;", "equals", "other", "hashCode", "", "toString", "Builder", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class Action {
    private String action;
    private String actionTime;
    private String activeManifest;
    private String claimGenerator;

    @InterfaceC0241b("digitalSourceType")
    private final String digitalSourceType;
    private List<String> ingredientsFile;

    @InterfaceC0241b("instanceId")
    private String instanceId;
    private Boolean isInvalid;
    private String issuer;
    private final Parameters parameters;

    @InterfaceC0241b("softwareAgent")
    private final JsonElement softwareAgentElement;
    private String title;

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fJ\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J:\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action$Builder;", "", "<init>", "()V", CommandContract.KEY_ACTION, "", "digitalSourceType", "softwareAgent", "parameters", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Parameters;", "c2PaAction", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/C2paAction;", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/DigitalSourceType;", "type", "version", "value", "authors", "", "build", "Lcom/samsung/android/sdk/scs/ai/visual/c2pa/Action;", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        private String action;
        private String digitalSourceType;
        private Parameters parameters;
        private String softwareAgent;

        public static /* synthetic */ Builder parameters$default(Builder builder, String str, String str2, String str3, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = null;
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 4) != 0) {
                str3 = null;
            }
            return builder.parameters(str, str2, str3, list);
        }

        public final Builder action(C2paAction c2PaAction) {
            AbstractC6405j.m14278f(c2PaAction, "c2PaAction");
            this.action = c2PaAction.getStr();
            return this;
        }

        public final Action build() {
            String str = this.action;
            String str2 = this.digitalSourceType;
            String str3 = this.softwareAgent;
            return new Action(str, str2, str3 != null ? new C13115s(str3) : null, this.parameters, null, null, null, null, null, null, null, null);
        }

        public final Builder digitalSourceType(DigitalSourceType digitalSourceType) {
            AbstractC6405j.m14278f(digitalSourceType, "digitalSourceType");
            this.digitalSourceType = digitalSourceType.getUri();
            return this;
        }

        public final Builder parameters(String type, String version, String value, List<String> authors) {
            if (authors == null) {
                this.parameters = new Parameters(null, null, type, version, value, null);
                return this;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = authors.iterator();
            while (it.hasNext()) {
                arrayList.add(new Author(it.next()));
            }
            this.parameters = new Parameters(null, null, type, version, value, arrayList);
            return this;
        }

        public final Builder softwareAgent(String softwareAgent) {
            AbstractC6405j.m14278f(softwareAgent, "softwareAgent");
            this.softwareAgent = softwareAgent;
            return this;
        }
    }

    public Action(String str, String str2, JsonElement jsonElement, Parameters parameters, String str3, String str4, String str5, Boolean bool, String str6, String str7, List<String> list, String str8) {
        this.action = str;
        this.digitalSourceType = str2;
        this.softwareAgentElement = jsonElement;
        this.parameters = parameters;
        this.actionTime = str3;
        this.issuer = str4;
        this.claimGenerator = str5;
        this.isInvalid = bool;
        this.title = str6;
        this.activeManifest = str7;
        this.ingredientsFile = list;
        this.instanceId = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Action copy$default(Action action, String str, String str2, JsonElement jsonElement, Parameters parameters, String str3, String str4, String str5, Boolean bool, String str6, String str7, List list, String str8, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = action.action;
        }
        if ((i11 & 2) != 0) {
            str2 = action.digitalSourceType;
        }
        if ((i11 & 4) != 0) {
            jsonElement = action.softwareAgentElement;
        }
        if ((i11 & 8) != 0) {
            parameters = action.parameters;
        }
        if ((i11 & 16) != 0) {
            str3 = action.actionTime;
        }
        if ((i11 & 32) != 0) {
            str4 = action.issuer;
        }
        if ((i11 & 64) != 0) {
            str5 = action.claimGenerator;
        }
        if ((i11 & 128) != 0) {
            bool = action.isInvalid;
        }
        if ((i11 & 256) != 0) {
            str6 = action.title;
        }
        if ((i11 & 512) != 0) {
            str7 = action.activeManifest;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            list = action.ingredientsFile;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            str8 = action.instanceId;
        }
        List list2 = list;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        Boolean bool2 = bool;
        String str13 = str3;
        String str14 = str4;
        return action.copy(str, str2, jsonElement, parameters, str13, str14, str12, bool2, str10, str11, list2, str9);
    }

    private final boolean hasAiSourceType(String digitalSourceType) {
        return digitalSourceType != null && (AbstractC12165o.m21672s(digitalSourceType, DigitalSourceType.TRAINED_ALGORITHMIC_MEDIA.getUri(), false) || AbstractC12165o.m21672s(digitalSourceType, DigitalSourceType.C2PA_TRAINED_ALGORITHMIC_MEDIA_NEW.getUri(), false) || AbstractC12165o.m21672s(digitalSourceType, DigitalSourceType.C2PA_TRAINED_ALGORITHMIC_MEDIA_OLD.getUri(), false) || AbstractC12165o.m21672s(digitalSourceType, DigitalSourceType.COMPOSITE_SYNTHETIC.getUri(), false) || AbstractC12165o.m21672s(digitalSourceType, DigitalSourceType.COMPOSITE_WITH_TRAINED_ALGORITHMIC_MEDIA.getUri(), false));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getActiveManifest() {
        return this.activeManifest;
    }

    public final List<String> component11() {
        return this.ingredientsFile;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDigitalSourceType() {
        return this.digitalSourceType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonElement getSoftwareAgentElement() {
        return this.softwareAgentElement;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Parameters getParameters() {
        return this.parameters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionTime() {
        return this.actionTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClaimGenerator() {
        return this.claimGenerator;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsInvalid() {
        return this.isInvalid;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Action copy(String action, String digitalSourceType, JsonElement softwareAgentElement, Parameters parameters, String actionTime, String issuer, String claimGenerator, Boolean isInvalid, String title, String activeManifest, List<String> ingredientsFile, String instanceId) {
        return new Action(action, digitalSourceType, softwareAgentElement, parameters, actionTime, issuer, claimGenerator, isInvalid, title, activeManifest, ingredientsFile, instanceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return AbstractC6405j.m14274b(this.action, action.action) && AbstractC6405j.m14274b(this.digitalSourceType, action.digitalSourceType) && AbstractC6405j.m14274b(this.softwareAgentElement, action.softwareAgentElement) && AbstractC6405j.m14274b(this.parameters, action.parameters) && AbstractC6405j.m14274b(this.actionTime, action.actionTime) && AbstractC6405j.m14274b(this.issuer, action.issuer) && AbstractC6405j.m14274b(this.claimGenerator, action.claimGenerator) && AbstractC6405j.m14274b(this.isInvalid, action.isInvalid) && AbstractC6405j.m14274b(this.title, action.title) && AbstractC6405j.m14274b(this.activeManifest, action.activeManifest) && AbstractC6405j.m14274b(this.ingredientsFile, action.ingredientsFile) && AbstractC6405j.m14274b(this.instanceId, action.instanceId);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getActionTime() {
        return this.actionTime;
    }

    public final String getActiveManifest() {
        return this.activeManifest;
    }

    public final List<String> getAuthorsList() {
        ArrayList arrayList;
        List<Author> author;
        Parameters parameters = this.parameters;
        if (parameters == null || (author = parameters.getAuthor()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = author.iterator();
            while (it.hasNext()) {
                String name = ((Author) it.next()).getName();
                if (name != null) {
                    arrayList.add(name);
                }
            }
        }
        return arrayList == null ? C7339v.f30921a : arrayList;
    }

    public final String getClaimGenerator() {
        return this.claimGenerator;
    }

    public final String getDigitalSourceType() {
        return this.digitalSourceType;
    }

    public final List<String> getIngredientsFile() {
        return this.ingredientsFile;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final Parameters getParameters() {
        return this.parameters;
    }

    public final String getSoftwareAgent() {
        JsonElement jsonElement = this.softwareAgentElement;
        if (jsonElement != null && (jsonElement instanceof C13115s)) {
            String strMo3828t = jsonElement.mo3828t();
            AbstractC6405j.m14277e(strMo3828t, "getAsString(...)");
            return strMo3828t;
        }
        if (jsonElement == null || !(jsonElement instanceof C13113q) || !jsonElement.m3825q().f48318a.containsKey("name")) {
            return "";
        }
        String strMo3828t2 = this.softwareAgentElement.m3825q().m22587A("name").mo3828t();
        AbstractC6405j.m14277e(strMo3828t2, "getAsString(...)");
        return strMo3828t2;
    }

    public final JsonElement getSoftwareAgentElement() {
        return this.softwareAgentElement;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.digitalSourceType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonElement jsonElement = this.softwareAgentElement;
        int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Parameters parameters = this.parameters;
        int iHashCode4 = (iHashCode3 + (parameters == null ? 0 : parameters.hashCode())) * 31;
        String str3 = this.actionTime;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.issuer;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.claimGenerator;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isInvalid;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.activeManifest;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.ingredientsFile;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        String str8 = this.instanceId;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isAiGenerated() {
        List<Ingredient> allIngredients;
        if (!hasAiSourceType(this.digitalSourceType)) {
            String str = this.action;
            if (str != null && AbstractC12165o.m21672s(str, C2paAction.C2PA_PLACED.getStr(), false)) {
                Parameters parameters = this.parameters;
                if (parameters == null || (allIngredients = parameters.getAllIngredients()) == null) {
                    allIngredients = C7339v.f30921a;
                }
                if (!allIngredients.isEmpty()) {
                    Iterator<T> it = allIngredients.iterator();
                    while (it.hasNext()) {
                        if (hasAiSourceType(((Ingredient) it.next()).getDigitalSourceType())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isEdited() {
        String str = this.action;
        if (str == null) {
            return false;
        }
        return AbstractC12165o.m21672s(str, C2paAction.C2PA_EDITED.getStr(), false);
    }

    public final boolean isEnhanced() {
        String str = this.digitalSourceType;
        if (str == null) {
            return false;
        }
        return AbstractC12165o.m21672s(str, DigitalSourceType.ALGORITHMICALLY_ENHANCED.getUri(), false);
    }

    public final Boolean isInvalid() {
        return this.isInvalid;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setActionTime(String str) {
        this.actionTime = str;
    }

    public final void setActiveManifest(String str) {
        this.activeManifest = str;
    }

    public final void setClaimGenerator(String str) {
        this.claimGenerator = str;
    }

    public final void setIngredientsFile(List<String> list) {
        this.ingredientsFile = list;
    }

    public final void setInstanceId(String str) {
        this.instanceId = str;
    }

    public final void setInvalid(Boolean bool) {
        this.isInvalid = bool;
    }

    public final void setIssuer(String str) {
        this.issuer = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.action;
        String str2 = this.digitalSourceType;
        JsonElement jsonElement = this.softwareAgentElement;
        Parameters parameters = this.parameters;
        String str3 = this.actionTime;
        String str4 = this.issuer;
        String str5 = this.claimGenerator;
        Boolean bool = this.isInvalid;
        String str6 = this.title;
        String str7 = this.activeManifest;
        List<String> list = this.ingredientsFile;
        String str8 = this.instanceId;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Action(action=", str, ", digitalSourceType=", str2, ", softwareAgentElement=");
        sbM17555p.append(jsonElement);
        sbM17555p.append(", parameters=");
        sbM17555p.append(parameters);
        sbM17555p.append(", actionTime=");
        AbstractC0073a.m146B(sbM17555p, str3, ", issuer=", str4, ", claimGenerator=");
        sbM17555p.append(str5);
        sbM17555p.append(", isInvalid=");
        sbM17555p.append(bool);
        sbM17555p.append(", title=");
        AbstractC0073a.m146B(sbM17555p, str6, ", activeManifest=", str7, ", ingredientsFile=");
        sbM17555p.append(list);
        sbM17555p.append(", instanceId=");
        sbM17555p.append(str8);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
