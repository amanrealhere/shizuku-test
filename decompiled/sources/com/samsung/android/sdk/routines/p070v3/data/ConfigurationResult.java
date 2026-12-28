package com.samsung.android.sdk.routines.p070v3.data;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationResult {

    /* JADX INFO: renamed from: a */
    public final ParameterValues f17955a;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public ParameterValues f17956a;

        public ConfigurationResult build() {
            return new ConfigurationResult(this.f17956a);
        }

        public Builder setParameterValues(ParameterValues configurationValues) {
            this.f17956a = configurationValues;
            return this;
        }
    }

    public ConfigurationResult(ParameterValues parameterValues) {
        this.f17955a = parameterValues;
    }

    public void sendActivityResult(Activity activity) {
        activity.setResult(-1, toIntent());
    }

    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtra("intent_params", this.f17955a.toJsonString());
        return intent;
    }
}
