package com.samsung.android.sdk.command.action;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class FloatAction extends CommandAction {
    private static final String KEY_NEW_VALUE = "key_new_value";
    private static final int TYPE = 2;
    private final float mNewValue;

    public FloatAction(float f11) {
        super("float");
        this.mNewValue = f11;
    }

    @Override // com.samsung.android.sdk.command.action.CommandAction
    public int getActionType() {
        return 2;
    }

    @Override // com.samsung.android.sdk.command.action.CommandAction
    public Bundle getDataBundle() {
        Bundle dataBundle = super.getDataBundle();
        dataBundle.putFloat("key_new_value", this.mNewValue);
        return dataBundle;
    }

    public float getNewValue() {
        return this.mNewValue;
    }

    public FloatAction(Bundle bundle) {
        super(bundle);
        this.mNewValue = bundle.getFloat("key_new_value");
    }
}
