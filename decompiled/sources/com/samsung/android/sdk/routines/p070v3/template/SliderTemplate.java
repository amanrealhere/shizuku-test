package com.samsung.android.sdk.routines.p070v3.template;

import ad.InterfaceC0241b;
import android.os.Bundle;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import gd.C5130a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p610zc.C13107k;
import p610zc.C13114r;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0004\u000e\u000f\u0010\rJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\t¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate;", "Lcom/samsung/android/sdk/routines/v3/template/UiTemplate;", "", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getDescription", "", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderType;", "getSliderTypes", "()Ljava/util/List;", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderItem;", "getSliderItems", "getDefaultSliderItems", "Companion", "SliderType", "SliderItem", "Builder", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SliderTemplate extends UiTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_SELECTED_SLIDER_ITEMS = "KEY_SELECTED_SLIDER_ITEMS";

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u001b\u0010\r\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0011\u0010\u000eJ\u001b\u0010\u0013\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0013\u0010\u000eJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$Builder;", "", "<init>", "()V", "", "title", "setTitle", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$Builder;", "description", "setDescription", "", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderType;", "types", "setSliderTypes", "(Ljava/util/List;)Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$Builder;", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderItem;", "items", "setSliderItems", StateHandler.VALUES, "setDefaultSliderItems", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate;", "build", "()Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final Bundle f18229a = new Bundle();

        public final SliderTemplate build() {
            return new SliderTemplate(this.f18229a, null);
        }

        public final Builder setDefaultSliderItems(List<SliderItem> values) {
            AbstractC6405j.m14278f(values, "values");
            this.f18229a.putString("KEY_DEFAULT_SLIDER_ITEMS", new C13107k().m22577j(values));
            return this;
        }

        public final Builder setDescription(String description) {
            AbstractC6405j.m14278f(description, "description");
            this.f18229a.putString("KEY_DESCRIPTION", description);
            return this;
        }

        public final Builder setSliderItems(List<SliderItem> items) {
            AbstractC6405j.m14278f(items, "items");
            this.f18229a.putString(SliderTemplate.KEY_SELECTED_SLIDER_ITEMS, new C13107k().m22577j(items));
            return this;
        }

        public final Builder setSliderTypes(List<SliderType> types) {
            AbstractC6405j.m14278f(types, "types");
            this.f18229a.putString("KEY_SLIDER_TYPES", new C13107k().m22577j(types));
            return this;
        }

        public final Builder setTitle(String title) {
            AbstractC6405j.m14278f(title, "title");
            this.f18229a.putString("KEY_TITLE", title);
            return this;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\t¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$Companion;", "", "Landroid/os/Bundle;", "bundle", "Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate;", "fromBundle", "(Landroid/os/Bundle;)Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate;", "", "KEY_TITLE", "Ljava/lang/String;", "KEY_DESCRIPTION", "KEY_DEFAULT_SLIDER_ITEMS", "KEY_SLIDER_TYPES", SliderTemplate.KEY_SELECTED_SLIDER_ITEMS, "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final SliderTemplate fromBundle(Bundle bundle) {
            AbstractC6405j.m14278f(bundle, "bundle");
            return new SliderTemplate(bundle, null);
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderItem;", "", "", "id", "", "percent", "<init>", "(Ljava/lang/String;F)V", "component1", "()Ljava/lang/String;", "component2", "()F", "copy", "(Ljava/lang/String;F)Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderItem;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "F", "getPercent", "setPercent", "(F)V", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class SliderItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @InterfaceC0241b("id")
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @InterfaceC0241b("percent")
        private float percent;

        public SliderItem(String id2, float f11) {
            AbstractC6405j.m14278f(id2, "id");
            this.id = id2;
            this.percent = f11;
        }

        public static /* synthetic */ SliderItem copy$default(SliderItem sliderItem, String str, float f11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = sliderItem.id;
            }
            if ((i11 & 2) != 0) {
                f11 = sliderItem.percent;
            }
            return sliderItem.copy(str, f11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getPercent() {
            return this.percent;
        }

        public final SliderItem copy(String id2, float percent) {
            AbstractC6405j.m14278f(id2, "id");
            return new SliderItem(id2, percent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SliderItem)) {
                return false;
            }
            SliderItem sliderItem = (SliderItem) other;
            return AbstractC6405j.m14274b(this.id, sliderItem.id) && Float.compare(this.percent, sliderItem.percent) == 0;
        }

        public final String getId() {
            return this.id;
        }

        public final float getPercent() {
            return this.percent;
        }

        public int hashCode() {
            return Float.hashCode(this.percent) + (this.id.hashCode() * 31);
        }

        public final void setPercent(float f11) {
            this.percent = f11;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SliderItem(id=");
            sb2.append(this.id);
            sb2.append(", percent=");
            return AbstractC0073a.m165q(sb2, this.percent, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0010¨\u0006("}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderType;", "", "", "id", AlarmParameter.FIELD_LABEL, "encodedIcon", "", "minPercent", "maxPercent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FF)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()F", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FF)Lcom/samsung/android/sdk/routines/v3/template/SliderTemplate$SliderType;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "getLabel", "c", "getEncodedIcon", "d", "F", "getMinPercent", "e", "getMaxPercent", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class SliderType {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @InterfaceC0241b("id")
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @InterfaceC0241b(AlarmParameter.FIELD_LABEL)
        private final String label;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @InterfaceC0241b("encoded_icon")
        private final String encodedIcon;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @InterfaceC0241b("min_percent")
        private final float minPercent;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @InterfaceC0241b("max_percent")
        private final float maxPercent;

        public SliderType(String id2, String label, String str, float f11, float f12) {
            AbstractC6405j.m14278f(id2, "id");
            AbstractC6405j.m14278f(label, "label");
            this.id = id2;
            this.label = label;
            this.encodedIcon = str;
            this.minPercent = f11;
            this.maxPercent = f12;
        }

        public static /* synthetic */ SliderType copy$default(SliderType sliderType, String str, String str2, String str3, float f11, float f12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = sliderType.id;
            }
            if ((i11 & 2) != 0) {
                str2 = sliderType.label;
            }
            if ((i11 & 4) != 0) {
                str3 = sliderType.encodedIcon;
            }
            if ((i11 & 8) != 0) {
                f11 = sliderType.minPercent;
            }
            if ((i11 & 16) != 0) {
                f12 = sliderType.maxPercent;
            }
            float f13 = f12;
            String str4 = str3;
            return sliderType.copy(str, str2, str4, f11, f13);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEncodedIcon() {
            return this.encodedIcon;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getMinPercent() {
            return this.minPercent;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getMaxPercent() {
            return this.maxPercent;
        }

        public final SliderType copy(String id2, String label, String encodedIcon, float minPercent, float maxPercent) {
            AbstractC6405j.m14278f(id2, "id");
            AbstractC6405j.m14278f(label, "label");
            return new SliderType(id2, label, encodedIcon, minPercent, maxPercent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SliderType)) {
                return false;
            }
            SliderType sliderType = (SliderType) other;
            return AbstractC6405j.m14274b(this.id, sliderType.id) && AbstractC6405j.m14274b(this.label, sliderType.label) && AbstractC6405j.m14274b(this.encodedIcon, sliderType.encodedIcon) && Float.compare(this.minPercent, sliderType.minPercent) == 0 && Float.compare(this.maxPercent, sliderType.maxPercent) == 0;
        }

        public final String getEncodedIcon() {
            return this.encodedIcon;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final float getMaxPercent() {
            return this.maxPercent;
        }

        public final float getMinPercent() {
            return this.minPercent;
        }

        public int hashCode() {
            int iM8661a = AbstractC2933b.m8661a(this.label, this.id.hashCode() * 31, 31);
            String str = this.encodedIcon;
            return Float.hashCode(this.maxPercent) + AbstractC0073a.m149a(this.minPercent, (iM8661a + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SliderType(id=");
            sb2.append(this.id);
            sb2.append(", label=");
            sb2.append(this.label);
            sb2.append(", encodedIcon=");
            sb2.append(this.encodedIcon);
            sb2.append(", minPercent=");
            sb2.append(this.minPercent);
            sb2.append(", maxPercent=");
            return AbstractC0073a.m165q(sb2, this.maxPercent, ')');
        }
    }

    public SliderTemplate(Bundle bundle, DefaultConstructorMarker defaultConstructorMarker) {
        super(bundle);
    }

    public final List<SliderItem> getDefaultSliderItems() {
        String string = toBundle().getString("KEY_DEFAULT_SLIDER_ITEMS");
        C7339v c7339v = C7339v.f30921a;
        if (string != null) {
            try {
                Object objM22572e = new C13107k().m22572e(string, new SliderTemplate$getSliderItemsFromJsonString$type$1().getType());
                AbstractC6405j.m14275c(objM22572e);
                return (List) objM22572e;
            } catch (C13114r unused) {
            }
        }
        return c7339v;
    }

    public final String getDescription() {
        String string = toBundle().getString("KEY_DESCRIPTION", "");
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }

    public final List<SliderItem> getSliderItems() {
        String string = toBundle().getString(KEY_SELECTED_SLIDER_ITEMS);
        C7339v c7339v = C7339v.f30921a;
        if (string != null) {
            try {
                Object objM22572e = new C13107k().m22572e(string, new SliderTemplate$getSliderItemsFromJsonString$type$1().getType());
                AbstractC6405j.m14275c(objM22572e);
                return (List) objM22572e;
            } catch (C13114r unused) {
            }
        }
        return c7339v;
    }

    public final List<SliderType> getSliderTypes() {
        String string = toBundle().getString("KEY_SLIDER_TYPES");
        C7339v c7339v = C7339v.f30921a;
        if (string == null) {
            return c7339v;
        }
        try {
            Object objM22572e = new C13107k().m22572e(string, new C5130a<List<? extends SliderType>>() { // from class: com.samsung.android.sdk.routines.v3.template.SliderTemplate$getSliderTypesFromJsonString$type$1
            }.getType());
            AbstractC6405j.m14275c(objM22572e);
            return (List) objM22572e;
        } catch (C13114r unused) {
            return c7339v;
        }
    }

    public final String getTitle() {
        String string = toBundle().getString("KEY_TITLE", "");
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
