package com.samsung.android.sdk.routines.p070v3.data.parameter.enumeration;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import gd.C5130a;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7340w;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11286re;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201BK\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBQ\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000e\"\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u000fJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0016J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003JM\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u000bHÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00062"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "Landroid/os/Parcelable;", "entries", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration$Entry;", "isMultiSelect", "", "isToggleType", "isNotStringType", "isRangeType", "descriptionForEmptyEntries", "", "<init>", "(Ljava/util/List;ZZZZLjava/lang/String;)V", "", "([Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration$Entry;ZZZZLjava/lang/String;)V", "getEntries", "()Ljava/util/List;", "()Z", "getDescriptionForEmptyEntries", "()Ljava/lang/String;", "entryDisplayNames", "", "leafEntries", "resolveResourceReferences", "context", "Landroid/content/Context;", "resolveResourceReferences$routine_plugin_sdk_4_0_27_release", "toJsonString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Entry", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class AvailableEnumeration implements Parcelable {
    private final String descriptionForEmptyEntries;
    private final List<Entry> entries;
    private final boolean isMultiSelect;
    private final boolean isNotStringType;
    private final boolean isRangeType;
    private final boolean isToggleType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<AvailableEnumeration> CREATOR = new Creator();
    private static final Type mapType = new C5130a<Map<String, ? extends AvailableEnumeration>>() { // from class: com.samsung.android.sdk.routines.v3.data.parameter.enumeration.AvailableEnumeration$Companion$mapType$1
    }.getType();

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration$Companion;", "", "", OCRServiceConstant.KEY_PARAM_JSON, "Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "fromJsonString", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "", "enumerations", "mapToJsonString", "(Ljava/util/Map;)Ljava/lang/String;", "mapFromJsonString", "(Ljava/lang/String;)Ljava/util/Map;", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "mapType", "Ljava/lang/reflect/Type;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: renamed from: a */
        public static List m8577a(Entry entry) {
            List<Entry> child = entry.getChild();
            if (child == null) {
                child = C7339v.f30921a;
            }
            if (child.isEmpty()) {
                return AbstractC7333p.m15779i(entry);
            }
            ArrayList arrayList = new ArrayList();
            for (Entry entry2 : child) {
                AvailableEnumeration.INSTANCE.getClass();
                AbstractC7337t.m15788r(arrayList, m8577a(entry2));
            }
            return arrayList;
        }

        public static final /* synthetic */ List access$leafEntries(Companion companion, Entry entry) {
            companion.getClass();
            return m8577a(entry);
        }

        public final AvailableEnumeration fromJsonString(String json) {
            AvailableEnumeration availableEnumeration = (AvailableEnumeration) GsonWrapper.INSTANCE.fromJson(json, AvailableEnumeration.class);
            if (availableEnumeration != null) {
                return availableEnumeration;
            }
            return new AvailableEnumeration((List) null, false, false, false, false, (String) null, 63, (DefaultConstructorMarker) null);
        }

        public final Map<String, AvailableEnumeration> mapFromJsonString(String json) {
            GsonWrapper gsonWrapper = GsonWrapper.INSTANCE;
            Type type = AvailableEnumeration.mapType;
            AbstractC6405j.m14277e(type, "access$getMapType$cp(...)");
            Map<String, AvailableEnumeration> map = (Map) gsonWrapper.fromJson(json, type);
            return map == null ? C7340w.f30922a : map;
        }

        public final String mapToJsonString(Map<String, AvailableEnumeration> enumerations) {
            AbstractC6405j.m14278f(enumerations, "enumerations");
            GsonWrapper gsonWrapper = GsonWrapper.INSTANCE;
            Type type = AvailableEnumeration.mapType;
            AbstractC6405j.m14277e(type, "access$getMapType$cp(...)");
            String json = gsonWrapper.toJson(enumerations, type);
            return json == null ? "" : json;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<AvailableEnumeration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AvailableEnumeration createFromParcel(Parcel parcel) {
            boolean z9;
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            int iM17542c = 0;
            while (true) {
                z9 = true;
                if (iM17542c == i11) {
                    break;
                }
                iM17542c = AbstractC8471a.m17542c(Entry.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            boolean z11 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                z9 = false;
            }
            return new AvailableEnumeration(arrayList, z11, z9, parcel.readInt() != 0, parcel.readInt() != 0 ? z9 : false, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AvailableEnumeration[] newArray(int i11) {
            return new AvailableEnumeration[i11];
        }
    }

    public AvailableEnumeration() {
        this((List) null, false, false, false, false, (String) null, 63, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailableEnumeration copy$default(AvailableEnumeration availableEnumeration, List list, boolean z9, boolean z11, boolean z12, boolean z13, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = availableEnumeration.entries;
        }
        if ((i11 & 2) != 0) {
            z9 = availableEnumeration.isMultiSelect;
        }
        if ((i11 & 4) != 0) {
            z11 = availableEnumeration.isToggleType;
        }
        if ((i11 & 8) != 0) {
            z12 = availableEnumeration.isNotStringType;
        }
        if ((i11 & 16) != 0) {
            z13 = availableEnumeration.isRangeType;
        }
        if ((i11 & 32) != 0) {
            str = availableEnumeration.descriptionForEmptyEntries;
        }
        boolean z14 = z13;
        String str2 = str;
        return availableEnumeration.copy(list, z9, z11, z12, z14, str2);
    }

    public static final AvailableEnumeration fromJsonString(String str) {
        return INSTANCE.fromJsonString(str);
    }

    public static final Map<String, AvailableEnumeration> mapFromJsonString(String str) {
        return INSTANCE.mapFromJsonString(str);
    }

    public static final String mapToJsonString(Map<String, AvailableEnumeration> map) {
        return INSTANCE.mapToJsonString(map);
    }

    public final List<Entry> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsMultiSelect() {
        return this.isMultiSelect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsToggleType() {
        return this.isToggleType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNotStringType() {
        return this.isNotStringType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsRangeType() {
        return this.isRangeType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescriptionForEmptyEntries() {
        return this.descriptionForEmptyEntries;
    }

    public final AvailableEnumeration copy(List<Entry> entries, boolean isMultiSelect, boolean isToggleType, boolean isNotStringType, boolean isRangeType, String descriptionForEmptyEntries) {
        AbstractC6405j.m14278f(entries, "entries");
        return new AvailableEnumeration(entries, isMultiSelect, isToggleType, isNotStringType, isRangeType, descriptionForEmptyEntries);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Map<String, String> entryDisplayNames() {
        List<Entry> listLeafEntries = leafEntries();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listLeafEntries, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Entry entry : listLeafEntries) {
            linkedHashMap.put(entry.getIdentifier(), entry.getDisplayName());
        }
        return linkedHashMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableEnumeration)) {
            return false;
        }
        AvailableEnumeration availableEnumeration = (AvailableEnumeration) other;
        return AbstractC6405j.m14274b(this.entries, availableEnumeration.entries) && this.isMultiSelect == availableEnumeration.isMultiSelect && this.isToggleType == availableEnumeration.isToggleType && this.isNotStringType == availableEnumeration.isNotStringType && this.isRangeType == availableEnumeration.isRangeType && AbstractC6405j.m14274b(this.descriptionForEmptyEntries, availableEnumeration.descriptionForEmptyEntries);
    }

    public final String getDescriptionForEmptyEntries() {
        return this.descriptionForEmptyEntries;
    }

    public final List<Entry> getEntries() {
        return this.entries;
    }

    public int hashCode() {
        int iM151c = AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(this.entries.hashCode() * 31, 31, this.isMultiSelect), 31, this.isToggleType), 31, this.isNotStringType), 31, this.isRangeType);
        String str = this.descriptionForEmptyEntries;
        return iM151c + (str == null ? 0 : str.hashCode());
    }

    public final boolean isMultiSelect() {
        return this.isMultiSelect;
    }

    public final boolean isNotStringType() {
        return this.isNotStringType;
    }

    public final boolean isRangeType() {
        return this.isRangeType;
    }

    public final boolean isToggleType() {
        return this.isToggleType;
    }

    public final List<Entry> leafEntries() {
        List<Entry> list = this.entries;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, Companion.access$leafEntries(INSTANCE, (Entry) it.next()));
        }
        return arrayList;
    }

    public final AvailableEnumeration resolveResourceReferences$routine_plugin_sdk_4_0_27_release(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Iterator<T> it = this.entries.iterator();
        while (it.hasNext()) {
            ((Entry) it.next()).resolveResourceReferences$routine_plugin_sdk_4_0_27_release(context);
        }
        return this;
    }

    public final String toJsonString() {
        String json = GsonWrapper.INSTANCE.toJson(this);
        return json == null ? "" : json;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AvailableEnumeration(entries=");
        sb2.append(this.entries);
        sb2.append(", isMultiSelect=");
        sb2.append(this.isMultiSelect);
        sb2.append(", isToggleType=");
        sb2.append(this.isToggleType);
        sb2.append(", isNotStringType=");
        sb2.append(this.isNotStringType);
        sb2.append(", isRangeType=");
        sb2.append(this.isRangeType);
        sb2.append(", descriptionForEmptyEntries=");
        return AbstractC2932a.m8660a(sb2, this.descriptionForEmptyEntries, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.entries);
        while (itM17558s.hasNext()) {
            ((Entry) itM17558s.next()).writeToParcel(dest, flags);
        }
        dest.writeInt(this.isMultiSelect ? 1 : 0);
        dest.writeInt(this.isToggleType ? 1 : 0);
        dest.writeInt(this.isNotStringType ? 1 : 0);
        dest.writeInt(this.isRangeType ? 1 : 0);
        dest.writeString(this.descriptionForEmptyEntries);
    }

    public AvailableEnumeration(List<Entry> entries, boolean z9, boolean z11, boolean z12, boolean z13, String str) {
        AbstractC6405j.m14278f(entries, "entries");
        this.entries = entries;
        this.isMultiSelect = z9;
        this.isToggleType = z11;
        this.isNotStringType = z12;
        this.isRangeType = z13;
        this.descriptionForEmptyEntries = str;
    }

    @Keep
    @Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\"\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010\"\u001a\u00020#2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0003H\u0002J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0006\u00100\u001a\u00020\nJ\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\nHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001J\u0016\u00107\u001a\u00020!2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R(\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR(\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u000f¨\u0006;"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration$Entry;", "Landroid/os/Parcelable;", "identifier", "", "displayName", "iconUri", "child", "", "encodedBitmap", "labelResId", "", SearchIndexablesContract.BaseColumns.COLUMN_ICON_RESID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;II)V", "getIdentifier", "()Ljava/lang/String;", "getDisplayName", "getIconUri", "getChild", "()Ljava/util/List;", "getEncodedBitmap", "getLabelResId", "()I", "getIconResId", "value", "labelRef", "getLabelRef$annotations", "()V", "getLabelRef", "iconRef", "getIconRef$annotations", "getIconRef", "resolveResourceReferences", "", "context", "Landroid/content/Context;", "resolveResourceReferences$routine_plugin_sdk_4_0_27_release", "resourceReference", "resourceId", "type", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Entry implements Parcelable {
        public static final Parcelable.Creator<Entry> CREATOR = new Creator();
        private final List<Entry> child;
        private final String displayName;
        private final String encodedBitmap;
        private String iconRef;
        private final int iconResId;
        private final String iconUri;
        private final String identifier;
        private String labelRef;
        private final int labelResId;

        @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<Entry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Entry createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                AbstractC6405j.m14278f(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i11);
                    int iM17542c = 0;
                    while (iM17542c != i11) {
                        iM17542c = AbstractC8471a.m17542c(Entry.CREATOR, parcel, arrayList2, iM17542c, 1);
                    }
                    arrayList = arrayList2;
                }
                return new Entry(string, string2, string3, arrayList, parcel.readString(), parcel.readInt(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Entry[] newArray(int i11) {
                return new Entry[i11];
            }
        }

        public Entry(String identifier, String displayName, String iconUri, List<Entry> list, String str, int i11, int i12) {
            AbstractC6405j.m14278f(identifier, "identifier");
            AbstractC6405j.m14278f(displayName, "displayName");
            AbstractC6405j.m14278f(iconUri, "iconUri");
            this.identifier = identifier;
            this.displayName = displayName;
            this.iconUri = iconUri;
            this.child = list;
            this.encodedBitmap = str;
            this.labelResId = i11;
            this.iconResId = i12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, List list, String str4, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = entry.identifier;
            }
            if ((i13 & 2) != 0) {
                str2 = entry.displayName;
            }
            if ((i13 & 4) != 0) {
                str3 = entry.iconUri;
            }
            if ((i13 & 8) != 0) {
                list = entry.child;
            }
            if ((i13 & 16) != 0) {
                str4 = entry.encodedBitmap;
            }
            if ((i13 & 32) != 0) {
                i11 = entry.labelResId;
            }
            if ((i13 & 64) != 0) {
                i12 = entry.iconResId;
            }
            int i14 = i11;
            int i15 = i12;
            String str5 = str4;
            String str6 = str3;
            return entry.copy(str, str2, str6, list, str5, i14, i15);
        }

        public static /* synthetic */ void getIconRef$annotations() {
        }

        public static /* synthetic */ void getLabelRef$annotations() {
        }

        private final String resourceReference(Context context, int resourceId, String type) {
            Object objM20541a;
            try {
                Resources resources = context.getResources();
                String resourceTypeName = resources.getResourceTypeName(resourceId);
                if (AbstractC6405j.m14274b(resourceTypeName, type)) {
                    String resourcePackageName = resources.getResourcePackageName(resourceId);
                    boolean zM14274b = AbstractC6405j.m14274b(resourcePackageName, context.getPackageName());
                    String str = Log.TAG_SEPARATOR;
                    if (!zM14274b) {
                        str = Log.TAG_SEPARATOR + resourcePackageName + ':';
                    }
                    objM20541a = str + type + '/' + resources.getResourceEntryName(resourceId);
                } else {
                    StringBuilder sb2 = new StringBuilder("resourceReference: package=");
                    sb2.append(context.getPackageName());
                    sb2.append(", identifier=");
                    sb2.append(this.identifier);
                    sb2.append(", resourceId=0x");
                    AbstractC12524md.m22040a(16);
                    sb2.append(AbstractC11286re.m20549b(16, ((long) resourceId) & SeslTokenColorPrimitives.basic_token_gray_white));
                    sb2.append(", expectedType=");
                    sb2.append(type);
                    sb2.append(", actualType=");
                    sb2.append(resourceTypeName);
                    sb2.append("; ignoring resource");
                    com.samsung.android.sdk.routines.p070v3.internal.Log.m8644e("AvailableEnumeration", sb2.toString());
                    objM20541a = null;
                }
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                StringBuilder sb3 = new StringBuilder("resourceReference: package=");
                sb3.append(context.getPackageName());
                sb3.append(", identifier=");
                sb3.append(this.identifier);
                sb3.append(", resourceId=0x");
                AbstractC12524md.m22040a(16);
                sb3.append(AbstractC11286re.m20549b(16, ((long) resourceId) & SeslTokenColorPrimitives.basic_token_gray_white));
                sb3.append(", expectedType=");
                sb3.append(type);
                sb3.append("; failed to resolve resource, ignoring resource");
                com.samsung.android.sdk.routines.p070v3.internal.Log.m8645e("AvailableEnumeration", sb3.toString(), thM14262a);
            }
            return (String) (objM20541a instanceof C6864m ? null : objM20541a);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIconUri() {
            return this.iconUri;
        }

        public final List<Entry> component4() {
            return this.child;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEncodedBitmap() {
            return this.encodedBitmap;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getLabelResId() {
            return this.labelResId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getIconResId() {
            return this.iconResId;
        }

        public final Entry copy(String identifier, String displayName, String iconUri, List<Entry> child, String encodedBitmap, int labelResId, int iconResId) {
            AbstractC6405j.m14278f(identifier, "identifier");
            AbstractC6405j.m14278f(displayName, "displayName");
            AbstractC6405j.m14278f(iconUri, "iconUri");
            return new Entry(identifier, displayName, iconUri, child, encodedBitmap, labelResId, iconResId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return AbstractC6405j.m14274b(this.identifier, entry.identifier) && AbstractC6405j.m14274b(this.displayName, entry.displayName) && AbstractC6405j.m14274b(this.iconUri, entry.iconUri) && AbstractC6405j.m14274b(this.child, entry.child) && AbstractC6405j.m14274b(this.encodedBitmap, entry.encodedBitmap) && this.labelResId == entry.labelResId && this.iconResId == entry.iconResId;
        }

        public final List<Entry> getChild() {
            return this.child;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getEncodedBitmap() {
            return this.encodedBitmap;
        }

        public final String getIconRef() {
            return this.iconRef;
        }

        public final int getIconResId() {
            return this.iconResId;
        }

        public final String getIconUri() {
            return this.iconUri;
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        public final String getLabelRef() {
            return this.labelRef;
        }

        public final int getLabelResId() {
            return this.labelResId;
        }

        public int hashCode() {
            int iM8661a = AbstractC2933b.m8661a(this.iconUri, AbstractC2933b.m8661a(this.displayName, this.identifier.hashCode() * 31, 31), 31);
            List<Entry> list = this.child;
            int iHashCode = (iM8661a + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.encodedBitmap;
            return Integer.hashCode(this.iconResId) + AbstractC2834b.m8485b(this.labelResId, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31);
        }

        public final void resolveResourceReferences$routine_plugin_sdk_4_0_27_release(Context context) {
            AbstractC6405j.m14278f(context, "context");
            int i11 = this.labelResId;
            if (i11 != 0) {
                this.labelRef = resourceReference(context, i11, TextConst.KEY_PARAM_STRING);
            }
            int i12 = this.iconResId;
            if (i12 != 0) {
                this.iconRef = resourceReference(context, i12, "drawable");
            }
            List<Entry> list = this.child;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((Entry) it.next()).resolveResourceReferences$routine_plugin_sdk_4_0_27_release(context);
                }
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry(identifier=");
            sb2.append(this.identifier);
            sb2.append(", displayName=");
            sb2.append(this.displayName);
            sb2.append(", iconUri=");
            sb2.append(this.iconUri);
            sb2.append(", child=");
            sb2.append(this.child);
            sb2.append(", encodedBitmap=");
            sb2.append(this.encodedBitmap);
            sb2.append(", labelResId=");
            sb2.append(this.labelResId);
            sb2.append(", iconResId=");
            return AbstractC0073a.m166r(sb2, this.iconResId, ')');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeString(this.identifier);
            dest.writeString(this.displayName);
            dest.writeString(this.iconUri);
            List<Entry> list = this.child;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<Entry> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(dest, flags);
                }
            }
            dest.writeString(this.encodedBitmap);
            dest.writeInt(this.labelResId);
            dest.writeInt(this.iconResId);
        }

        public /* synthetic */ Entry(String str, String str2, String str3, List list, String str4, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i13 & 4) != 0 ? "" : str3, (i13 & 8) != 0 ? null : list, (i13 & 16) != 0 ? null : str4, (i13 & 32) != 0 ? 0 : i11, (i13 & 64) != 0 ? 0 : i12);
        }
    }

    public /* synthetic */ AvailableEnumeration(List list, boolean z9, boolean z11, boolean z12, boolean z13, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<Entry>) ((i11 & 1) != 0 ? C7339v.f30921a : list), (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? false : z13, (i11 & 32) != 0 ? null : str);
    }

    public /* synthetic */ AvailableEnumeration(Entry[] entryArr, boolean z9, boolean z11, boolean z12, boolean z13, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryArr, (i11 & 2) != 0 ? false : z9, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? false : z13, (i11 & 32) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AvailableEnumeration(Entry[] entries, boolean z9, boolean z11, boolean z12, boolean z13, String str) {
        this((List<Entry>) AbstractC7329l.m15681O(entries), z9, z11, z12, z13, str);
        AbstractC6405j.m14278f(entries, "entries");
    }
}
