package com.samsung.android.sdk.command.action;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class StringAction extends CommandAction {
    public static final String KEY_NEW_VALUE = "key_new_value";
    private static final int TYPE = 4;
    private String mNewValue;

    public StringAction(String str) {
        this.mNewValue = str;
    }

    @Override // com.samsung.android.sdk.command.action.CommandAction
    public int getActionType() {
        return 4;
    }

    @Override // com.samsung.android.sdk.command.action.CommandAction
    public Bundle getDataBundle() {
        Bundle dataBundle = super.getDataBundle();
        dataBundle.putString("key_new_value", this.mNewValue);
        return dataBundle;
    }

    public String getNewValue() {
        return this.mNewValue;
    }

    public StringAction(Bundle bundle) {
        super(bundle);
        this.mNewValue = bundle.getString("key_new_value");
    }
}
