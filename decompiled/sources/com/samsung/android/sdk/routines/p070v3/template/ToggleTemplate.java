package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class ToggleTemplate extends UiTemplate {
    public static final String KEY_IS_ORDER_REVERSED = "is_order_reversed";
    public static final String KEY_TOGGLE_VALUE = "toggle_value";

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public final Bundle f18257a = new Bundle();

        public ToggleTemplate build() {
            return new ToggleTemplate(this.f18257a);
        }

        public Builder setDefaultSelection(boolean isOn) {
            this.f18257a.putBoolean("default_selection", isOn);
            return this;
        }

        public Builder setDescription(String description) {
            this.f18257a.putString("description", description);
            return this;
        }

        public Builder setIsOrderReversed(boolean isOrderReversed) {
            this.f18257a.putBoolean(ToggleTemplate.KEY_IS_ORDER_REVERSED, isOrderReversed);
            return this;
        }

        public Builder setOffLabel(String label) {
            this.f18257a.putString("label_off", label);
            return this;
        }

        public Builder setOnLabel(String label) {
            this.f18257a.putString("label_on", label);
            return this;
        }

        public Builder setTitle(String title) {
            this.f18257a.putString("title", title);
            return this;
        }
    }

    public ToggleTemplate(Bundle bundle) {
        super(bundle);
    }

    public static ToggleTemplate fromBundle(Bundle bundle) {
        return new ToggleTemplate(bundle);
    }

    public boolean getDefaultSelection() {
        return toBundle().getBoolean("default_selection", false);
    }

    public String getDescription() {
        return toBundle().getString("description", "");
    }

    public String getOffLabel() {
        return toBundle().getString(isOrderReversed() ? "label_on" : "label_off", "");
    }

    public boolean getOffValue() {
        return isOrderReversed();
    }

    public String getOnLabel() {
        return toBundle().getString(isOrderReversed() ? "label_off" : "label_on", "");
    }

    public boolean getOnValue() {
        return !isOrderReversed();
    }

    public String getTitle() {
        return toBundle().getString("title", "");
    }

    public boolean isOrderReversed() {
        return toBundle().getBoolean(KEY_IS_ORDER_REVERSED, false);
    }
}
