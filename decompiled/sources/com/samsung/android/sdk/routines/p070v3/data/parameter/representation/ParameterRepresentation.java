package com.samsung.android.sdk.routines.p070v3.data.parameter.representation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.internal.GsonWrapper;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.EnumC6861j;
import mu.AbstractC7315c0;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7340w;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p409qy.InterfaceC8732b;
import p434ry.AbstractC9310k1;
import p434ry.C9285d;
import p434ry.C9290e0;
import p434ry.C9306j0;
import p434ry.C9325p1;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12524md;
import py.InterfaceC8354g;
import q00.AbstractC8471a;
import tj.C9808m;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0005<=>;?B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010$J@\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0012J\u0010\u0010(\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b(\u0010$J\u001a\u0010+\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b-\u0010\u0012J\u001c\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004HÂ\u0003¢\u0006\u0004\b.\u0010\u0016J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÂ\u0003¢\u0006\u0004\b/\u0010\u0018J'\u00107\u001a\u00020 2\u0006\u00100\u001a\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:¨\u0006@"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", "Landroid/os/Parcelable;", "", "labelWithFormat", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;", "linkedParameterMap", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "displayItems", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "", "seen0", "Lry/k1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/List;Lry/k1;)V", "toDebugString", "()Ljava/lang/String;", "getDisplayContents", "getRawLabelWithFormat", "getRawLinkedParameterMap", "()Ljava/util/Map;", "getDisplayItems", "()Ljava/util/List;", "", "hasLinkedParameters", "()Z", "toJsonString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "component3", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "write$Self$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;Lqy/b;Lpy/g;)V", "write$Self", "Ljava/lang/String;", "Ljava/util/Map;", "Ljava/util/List;", "Companion", "DisplayItem", "Entry", "Builder", "$serializer", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class ParameterRepresentation implements Parcelable {
    private static final Lazy[] $childSerializers;
    public static final String LINKED_PATTERN_PRECEDING = "${";
    public static final String LINKED_PATTERN_REGEX = "\\$\\{([^}]*)\\}";
    public static final String LINKED_PATTERN_SUBSEQUENT = "}";
    public static final String TAG = "ParameterRepresentation";
    private final List<DisplayItem> displayItems;
    private final String labelWithFormat;
    private final Map<String, LinkedParameter> linkedParameterMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ParameterRepresentation> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Builder;", "", "<init>", "()V", "", AlarmParameter.FIELD_LABEL, "", "appendLabel", "(Ljava/lang/String;)V", "", "maxLines", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Entry;", "entry", "insertConnection", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Entry;)V", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Entry;Ljava/lang/Integer;)V", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", "representation", "append", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;)V", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;Ljava/lang/Integer;)V", "build", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final StringBuilder f17978a = new StringBuilder();

        /* JADX INFO: renamed from: b */
        public final LinkedHashMap f17979b = new LinkedHashMap();

        /* JADX INFO: renamed from: c */
        public final ArrayList f17980c = new ArrayList();

        public final void append(ParameterRepresentation representation) {
            AbstractC6405j.m14278f(representation, "representation");
            append(representation, null);
        }

        public final void appendLabel(String label) {
            AbstractC6405j.m14278f(label, "label");
            appendLabel(label, null);
        }

        public final ParameterRepresentation build() {
            String string = this.f17978a.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return new ParameterRepresentation(AbstractC12165o.m21669X(string).toString(), this.f17979b, this.f17980c);
        }

        public final void insertConnection(Entry entry) {
            AbstractC6405j.m14278f(entry, "entry");
            insertConnection(entry, null);
        }

        public final void append(ParameterRepresentation representation, Integer maxLines) {
            AbstractC6405j.m14278f(representation, "representation");
            StringBuilder sb2 = this.f17978a;
            sb2.append(representation.labelWithFormat);
            sb2.append('\n');
            this.f17979b.putAll(representation.linkedParameterMap);
            if (maxLines != null || representation.displayItems.isEmpty()) {
                this.f17980c.add(new DisplayItem(representation.labelWithFormat, representation.linkedParameterMap, maxLines));
            } else {
                AbstractC7337t.m15788r(this.f17980c, representation.displayItems);
            }
        }

        public final void appendLabel(String label, Integer maxLines) {
            AbstractC6405j.m14278f(label, "label");
            StringBuilder sb2 = this.f17978a;
            sb2.append(label);
            sb2.append('\n');
            this.f17980c.add(new DisplayItem(label, (Map) null, maxLines, 2, (DefaultConstructorMarker) null));
        }

        public final void insertConnection(Entry entry, Integer maxLines) {
            AbstractC6405j.m14278f(entry, "entry");
            StringBuilder sb2 = this.f17978a;
            Companion companion = ParameterRepresentation.INSTANCE;
            sb2.append(companion.toFormattedLabel(entry.getKey()));
            sb2.append('\n');
            this.f17979b.put(entry.getKey(), entry.getLinkedParameter());
            this.f17980c.add(new DisplayItem(companion.toFormattedLabel(entry.getKey()), AbstractC7315c0.m15648b(new Pair(entry.getKey(), entry.getLinkedParameter())), maxLines));
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Companion;", "", "", OCRServiceConstant.KEY_PARAM_JSON, "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", "fromJsonString", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation;", AlarmParameter.FIELD_LABEL, "toFormattedLabel", "(Ljava/lang/String;)Ljava/lang/String;", "toUnformattedLabel", "Lny/a;", "serializer", "()Lny/a;", "TAG", "Ljava/lang/String;", "LINKED_PATTERN_PRECEDING", "LINKED_PATTERN_SUBSEQUENT", "LINKED_PATTERN_REGEX", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final ParameterRepresentation fromJsonString(String json) {
            ParameterRepresentation parameterRepresentation = (ParameterRepresentation) GsonWrapper.INSTANCE.fromJson(json, ParameterRepresentation.class);
            if (parameterRepresentation != null) {
                return parameterRepresentation;
            }
            return new ParameterRepresentation((String) null, (Map) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        public final InterfaceC7696a serializer() {
            return ParameterRepresentation$$serializer.INSTANCE;
        }

        public final String toFormattedLabel(String label) {
            AbstractC6405j.m14278f(label, "label");
            return ParameterRepresentation.LINKED_PATTERN_PRECEDING + label + '}';
        }

        public final String toUnformattedLabel(String label) {
            AbstractC6405j.m14278f(label, "label");
            return AbstractC12165o.m21656K(AbstractC12165o.m21655J(label, ParameterRepresentation.LINKED_PATTERN_PRECEDING), AbstractC12165o.m21669X(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT).toString());
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ParameterRepresentation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterRepresentation createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            String string = parcel.readString();
            int i11 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
            int iM17542c = 0;
            for (int i12 = 0; i12 != i11; i12++) {
                linkedHashMap.put(parcel.readString(), LinkedParameter.CREATOR.createFromParcel(parcel));
            }
            int i13 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i13);
            while (iM17542c != i13) {
                iM17542c = AbstractC8471a.m17542c(DisplayItem.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            return new ParameterRepresentation(string, linkedHashMap, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParameterRepresentation[] newArray(int i11) {
            return new ParameterRepresentation[i11];
        }
    }

    @Keep
    @Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u0019\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001d\u0010\u0012J\u001d\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J<\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0010J\u0010\u0010*\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b*\u0010$J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010&¨\u00066"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "Landroid/os/Parcelable;", "", "labelWithFormat", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;", "linkedParameterMap", "", "maxLines", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;)V", "seen0", "Lry/k1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Lry/k1;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "", "write$Self$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;Lqy/b;Lpy/g;)V", "write$Self", "getRawLabelWithFormat", "getRawLinkedParameterMap", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component3", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;)Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Ljava/util/Map;", "Ljava/lang/Integer;", "getMaxLines", "Companion", "$serializer", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC7702g
    public static final /* data */ class DisplayItem implements Parcelable {
        private final String labelWithFormat;
        private final Map<String, LinkedParameter> linkedParameterMap;
        private final Integer maxLines;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<DisplayItem> CREATOR = new Creator();
        private static final Lazy[] $childSerializers = {null, AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C9808m(10)), null};

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$DisplayItem;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public final InterfaceC7696a serializer() {
                return ParameterRepresentation$DisplayItem$$serializer.INSTANCE;
            }
        }

        @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<DisplayItem> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DisplayItem createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                String string = parcel.readString();
                int i11 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    linkedHashMap.put(parcel.readString(), LinkedParameter.CREATOR.createFromParcel(parcel));
                }
                return new DisplayItem(string, linkedHashMap, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DisplayItem[] newArray(int i11) {
                return new DisplayItem[i11];
            }
        }

        public DisplayItem() {
            this((String) null, (Map) null, (Integer) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC7696a _childSerializers$_anonymous_() {
            return new C9290e0(C9325p1.f38324a, LinkedParameter$$serializer.INSTANCE, 1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final String getLabelWithFormat() {
            return this.labelWithFormat;
        }

        private final Map<String, LinkedParameter> component2() {
            return this.linkedParameterMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayItem copy$default(DisplayItem displayItem, String str, Map map, Integer num, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = displayItem.labelWithFormat;
            }
            if ((i11 & 2) != 0) {
                map = displayItem.linkedParameterMap;
            }
            if ((i11 & 4) != 0) {
                num = displayItem.maxLines;
            }
            return displayItem.copy(str, map, num);
        }

        public static final /* synthetic */ void write$Self$routine_plugin_sdk_4_0_27_release(DisplayItem self, InterfaceC8732b output, InterfaceC8354g serialDesc) {
            Lazy[] lazyArr = $childSerializers;
            if (output.mo17903v(serialDesc) || !AbstractC6405j.m14274b(self.labelWithFormat, "")) {
                output.mo17893B(serialDesc, 0, self.labelWithFormat);
            }
            if (output.mo17903v(serialDesc) || !AbstractC6405j.m14274b(self.linkedParameterMap, C7340w.f30922a)) {
                output.mo17899r(serialDesc, 1, (InterfaceC7696a) lazyArr[1].getValue(), self.linkedParameterMap);
            }
            if (!output.mo17903v(serialDesc) && self.maxLines == null) {
                return;
            }
            output.mo17900s(serialDesc, 2, C9306j0.f38297a, self.maxLines);
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getMaxLines() {
            return this.maxLines;
        }

        public final DisplayItem copy(String labelWithFormat, Map<String, LinkedParameter> linkedParameterMap, Integer maxLines) {
            AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
            AbstractC6405j.m14278f(linkedParameterMap, "linkedParameterMap");
            return new DisplayItem(labelWithFormat, linkedParameterMap, maxLines);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayItem)) {
                return false;
            }
            DisplayItem displayItem = (DisplayItem) other;
            return AbstractC6405j.m14274b(this.labelWithFormat, displayItem.labelWithFormat) && AbstractC6405j.m14274b(this.linkedParameterMap, displayItem.linkedParameterMap) && AbstractC6405j.m14274b(this.maxLines, displayItem.maxLines);
        }

        public final Integer getMaxLines() {
            return this.maxLines;
        }

        public final String getRawLabelWithFormat() {
            return this.labelWithFormat;
        }

        public final Map<String, LinkedParameter> getRawLinkedParameterMap() {
            return this.linkedParameterMap;
        }

        public int hashCode() {
            int iHashCode = (this.linkedParameterMap.hashCode() + (this.labelWithFormat.hashCode() * 31)) * 31;
            Integer num = this.maxLines;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "DisplayItem(labelWithFormat=" + this.labelWithFormat + ", linkedParameterMap=" + this.linkedParameterMap + ", maxLines=" + this.maxLines + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeString(this.labelWithFormat);
            Map<String, LinkedParameter> map = this.linkedParameterMap;
            dest.writeInt(map.size());
            for (Map.Entry<String, LinkedParameter> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                entry.getValue().writeToParcel(dest, flags);
            }
            Integer num = this.maxLines;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
        }

        public /* synthetic */ DisplayItem(int i11, String str, Map map, Integer num, AbstractC9310k1 abstractC9310k1) {
            this.labelWithFormat = (i11 & 1) == 0 ? "" : str;
            if ((i11 & 2) == 0) {
                this.linkedParameterMap = C7340w.f30922a;
            } else {
                this.linkedParameterMap = map;
            }
            if ((i11 & 4) == 0) {
                this.maxLines = null;
            } else {
                this.maxLines = num;
            }
            Integer num2 = this.maxLines;
            if (num2 != null && num2.intValue() <= 0) {
                throw new IllegalArgumentException("maxLines must be greater than 0");
            }
        }

        public DisplayItem(String labelWithFormat, Map<String, LinkedParameter> linkedParameterMap, Integer num) {
            AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
            AbstractC6405j.m14278f(linkedParameterMap, "linkedParameterMap");
            this.labelWithFormat = labelWithFormat;
            this.linkedParameterMap = linkedParameterMap;
            this.maxLines = num;
            if (num != null && num.intValue() <= 0) {
                throw new IllegalArgumentException("maxLines must be greater than 0");
            }
        }

        public /* synthetic */ DisplayItem(String str, Map map, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? C7340w.f30922a : map, (i11 & 4) != 0 ? null : num);
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Entry;", "", "", "key", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;", "linkedParameter", "<init>", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;", "copy", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;)Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/ParameterRepresentation$Entry;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getKey", "b", "Lcom/samsung/android/sdk/routines/v3/data/parameter/representation/LinkedParameter;", "getLinkedParameter", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Entry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final LinkedParameter linkedParameter;

        public Entry(String key, LinkedParameter linkedParameter) {
            AbstractC6405j.m14278f(key, "key");
            AbstractC6405j.m14278f(linkedParameter, "linkedParameter");
            this.key = key;
            this.linkedParameter = linkedParameter;
        }

        public static /* synthetic */ Entry copy$default(Entry entry, String str, LinkedParameter linkedParameter, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = entry.key;
            }
            if ((i11 & 2) != 0) {
                linkedParameter = entry.linkedParameter;
            }
            return entry.copy(str, linkedParameter);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LinkedParameter getLinkedParameter() {
            return this.linkedParameter;
        }

        public final Entry copy(String key, LinkedParameter linkedParameter) {
            AbstractC6405j.m14278f(key, "key");
            AbstractC6405j.m14278f(linkedParameter, "linkedParameter");
            return new Entry(key, linkedParameter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return AbstractC6405j.m14274b(this.key, entry.key) && AbstractC6405j.m14274b(this.linkedParameter, entry.linkedParameter);
        }

        public final String getKey() {
            return this.key;
        }

        public final LinkedParameter getLinkedParameter() {
            return this.linkedParameter;
        }

        public int hashCode() {
            return this.linkedParameter.hashCode() + (this.key.hashCode() * 31);
        }

        public String toString() {
            return "Entry(key=" + this.key + ", linkedParameter=" + this.linkedParameter + ')';
        }
    }

    static {
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        $childSerializers = new Lazy[]{null, AbstractC11248pe.m20528a(enumC6861j, new C9808m(8)), AbstractC11248pe.m20528a(enumC6861j, new C9808m(9))};
    }

    public ParameterRepresentation() {
        this((String) null, (Map) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC7696a _childSerializers$_anonymous_() {
        return new C9290e0(C9325p1.f38324a, LinkedParameter$$serializer.INSTANCE, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC7696a _childSerializers$_anonymous_$2() {
        return new C9285d(ParameterRepresentation$DisplayItem$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getLabelWithFormat() {
        return this.labelWithFormat;
    }

    private final Map<String, LinkedParameter> component2() {
        return this.linkedParameterMap;
    }

    private final List<DisplayItem> component3() {
        return this.displayItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParameterRepresentation copy$default(ParameterRepresentation parameterRepresentation, String str, Map map, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = parameterRepresentation.labelWithFormat;
        }
        if ((i11 & 2) != 0) {
            map = parameterRepresentation.linkedParameterMap;
        }
        if ((i11 & 4) != 0) {
            list = parameterRepresentation.displayItems;
        }
        return parameterRepresentation.copy(str, map, list);
    }

    public static final /* synthetic */ void write$Self$routine_plugin_sdk_4_0_27_release(ParameterRepresentation self, InterfaceC8732b output, InterfaceC8354g serialDesc) {
        Lazy[] lazyArr = $childSerializers;
        if (output.mo17903v(serialDesc) || !AbstractC6405j.m14274b(self.labelWithFormat, "")) {
            output.mo17893B(serialDesc, 0, self.labelWithFormat);
        }
        if (output.mo17903v(serialDesc) || !AbstractC6405j.m14274b(self.linkedParameterMap, C7340w.f30922a)) {
            output.mo17899r(serialDesc, 1, (InterfaceC7696a) lazyArr[1].getValue(), self.linkedParameterMap);
        }
        if (!output.mo17903v(serialDesc) && AbstractC6405j.m14274b(self.displayItems, C7339v.f30921a)) {
            return;
        }
        output.mo17899r(serialDesc, 2, (InterfaceC7696a) lazyArr[2].getValue(), self.displayItems);
    }

    public final ParameterRepresentation copy(String labelWithFormat, Map<String, LinkedParameter> linkedParameterMap, List<DisplayItem> displayItems) {
        AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
        AbstractC6405j.m14278f(linkedParameterMap, "linkedParameterMap");
        AbstractC6405j.m14278f(displayItems, "displayItems");
        return new ParameterRepresentation(labelWithFormat, linkedParameterMap, displayItems);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterRepresentation)) {
            return false;
        }
        ParameterRepresentation parameterRepresentation = (ParameterRepresentation) other;
        return AbstractC6405j.m14274b(this.labelWithFormat, parameterRepresentation.labelWithFormat) && AbstractC6405j.m14274b(this.linkedParameterMap, parameterRepresentation.linkedParameterMap) && AbstractC6405j.m14274b(this.displayItems, parameterRepresentation.displayItems);
    }

    public final String getDisplayContents() {
        CharSequence charSequenceSubSequence;
        String str = this.labelWithFormat;
        AbstractC6405j.m14278f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i11 = length - 1;
            if (!AbstractC12524md.m22042c(str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i11 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i11;
        }
        String string = charSequenceSubSequence.toString();
        for (Map.Entry<String, LinkedParameter> entry : this.linkedParameterMap.entrySet()) {
            String key = entry.getKey();
            LinkedParameter value = entry.getValue();
            Companion companion = INSTANCE;
            string = AbstractC12172v.m21691l(string, companion.toFormattedLabel(key), companion.toFormattedLabel(value.getLabel()), false);
        }
        Log.m8643d(TAG, "getDisplayContents: result=" + string);
        return string;
    }

    public final List<DisplayItem> getDisplayItems() {
        return this.displayItems;
    }

    public final String getRawLabelWithFormat() {
        return this.labelWithFormat;
    }

    public final Map<String, LinkedParameter> getRawLinkedParameterMap() {
        return this.linkedParameterMap;
    }

    public final boolean hasLinkedParameters() {
        return !this.linkedParameterMap.isEmpty();
    }

    public int hashCode() {
        return this.displayItems.hashCode() + ((this.linkedParameterMap.hashCode() + (this.labelWithFormat.hashCode() * 31)) * 31);
    }

    public final String toDebugString() {
        try {
            MessageFormat messageFormat = new MessageFormat(this.labelWithFormat);
            Map<String, LinkedParameter> map = this.linkedParameterMap;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, LinkedParameter> entry : map.entrySet()) {
                entry.getKey();
                arrayList.add(entry.getValue().toDebugString());
            }
            String str = messageFormat.format(arrayList.toArray(new String[0]));
            AbstractC6405j.m14275c(str);
            return str;
        } catch (IllegalArgumentException unused) {
            return this.labelWithFormat;
        }
    }

    public final String toJsonString() {
        return GsonWrapper.INSTANCE.toJson(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParameterRepresentation(labelWithFormat=");
        sb2.append(this.labelWithFormat);
        sb2.append(", linkedParameterMap=");
        sb2.append(this.linkedParameterMap);
        sb2.append(", displayItems=");
        return AbstractC8471a.m17551l(sb2, this.displayItems, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.labelWithFormat);
        Map<String, LinkedParameter> map = this.linkedParameterMap;
        dest.writeInt(map.size());
        for (Map.Entry<String, LinkedParameter> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            entry.getValue().writeToParcel(dest, flags);
        }
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.displayItems);
        while (itM17558s.hasNext()) {
            ((DisplayItem) itM17558s.next()).writeToParcel(dest, flags);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParameterRepresentation(String labelWithFormat) {
        this(labelWithFormat, (Map) null, (List) null, 6, (DefaultConstructorMarker) null);
        AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParameterRepresentation(String labelWithFormat, Map<String, LinkedParameter> linkedParameterMap) {
        this(labelWithFormat, linkedParameterMap, (List) null, 4, (DefaultConstructorMarker) null);
        AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
        AbstractC6405j.m14278f(linkedParameterMap, "linkedParameterMap");
    }

    public /* synthetic */ ParameterRepresentation(int i11, String str, Map map, List list, AbstractC9310k1 abstractC9310k1) {
        this.labelWithFormat = (i11 & 1) == 0 ? "" : str;
        if ((i11 & 2) == 0) {
            this.linkedParameterMap = C7340w.f30922a;
        } else {
            this.linkedParameterMap = map;
        }
        if ((i11 & 4) == 0) {
            this.displayItems = C7339v.f30921a;
        } else {
            this.displayItems = list;
        }
    }

    public ParameterRepresentation(String labelWithFormat, Map<String, LinkedParameter> linkedParameterMap, List<DisplayItem> displayItems) {
        AbstractC6405j.m14278f(labelWithFormat, "labelWithFormat");
        AbstractC6405j.m14278f(linkedParameterMap, "linkedParameterMap");
        AbstractC6405j.m14278f(displayItems, "displayItems");
        this.labelWithFormat = labelWithFormat;
        this.linkedParameterMap = linkedParameterMap;
        this.displayItems = displayItems;
    }

    public /* synthetic */ ParameterRepresentation(String str, Map map, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? C7340w.f30922a : map, (i11 & 4) != 0 ? C7339v.f30921a : list);
    }
}
