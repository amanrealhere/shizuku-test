package com.samsung.android.app.smartcapture.smartselect.factory;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionFactoryHelper extends ActionFactory {
    /* JADX INFO: renamed from: g */
    public final Bundle m7647g() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSupportAutoSelect", mo7646f());
        bundle.putBoolean("mIsClearCropViewWhenBackPressed", mo7645e());
        return bundle;
    }
}
