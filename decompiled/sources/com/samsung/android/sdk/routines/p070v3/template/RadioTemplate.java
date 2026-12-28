package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import gl.C5140a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RadioTemplate extends UiTemplate {
    public static final String KEY_RADIO_VALUE = "radio_value";

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public final Bundle f18226a = new Bundle();

        public RadioTemplate build() {
            return new RadioTemplate(this.f18226a);
        }

        public Builder setDefaultSelection(String defaultValue) {
            this.f18226a.putString("default_selection", defaultValue);
            return this;
        }

        public Builder setDescription(String description) {
            this.f18226a.putString("description", description);
            return this;
        }

        public Builder setRadioItemList(List<RadioItem> radioItemList) {
            this.f18226a.putStringArrayList("radio_item_list", RadioTemplate.m8680a(radioItemList));
            return this;
        }

        public Builder setTitle(String title) {
            this.f18226a.putString("title", title);
            return this;
        }
    }

    public static class RadioItem {

        /* JADX INFO: renamed from: a */
        public final String f18227a;

        /* JADX INFO: renamed from: b */
        public final String f18228b;

        public RadioItem(String value, String label) {
            this.f18227a = value;
            this.f18228b = label;
        }

        public String getLabel() {
            return this.f18228b;
        }

        public String getValue() {
            return this.f18227a;
        }
    }

    public RadioTemplate(Bundle bundle) {
        super(bundle);
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m8680a(List list) {
        ArrayList arrayList = new ArrayList();
        list.forEach(new C5140a(2, arrayList));
        return arrayList;
    }

    public static RadioTemplate fromBundle(Bundle bundle) {
        return new RadioTemplate(bundle);
    }

    public static ArrayList<RadioItem> toRadioItemList(ArrayList<String> stringList) {
        ArrayList<RadioItem> arrayList = new ArrayList<>();
        stringList.forEach(new C5140a(1, arrayList));
        return arrayList;
    }

    public String getDefaultSelection() {
        return toBundle().getString("default_selection", "");
    }

    public String getDescription() {
        return toBundle().getString("description", "");
    }

    public ArrayList<String> getStringRadioItemList() {
        return toBundle().getStringArrayList("radio_item_list");
    }

    public String getTitle() {
        return toBundle().getString("title", "");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8682a(ArrayList arrayList, String str) {
        String[] strArrSplit = str.split(";");
        arrayList.add(new RadioItem(strArrSplit[0], strArrSplit[1]));
    }
}
