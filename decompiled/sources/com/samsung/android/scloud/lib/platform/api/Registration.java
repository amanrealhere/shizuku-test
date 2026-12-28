package com.samsung.android.scloud.lib.platform.api;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.data.ScpmDataSet;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class Registration extends AbstractApi {
    public Registration(Context context) {
        super(context, "RegistrationApi");
    }

    public ScpmDataSet register(String str, String str2, String str3) {
        LOG.m8514i(this.TAG, AbstractC0073a.m162n("register : ", str, ", appId : ", str2));
        try {
            Bundle bundle = new Bundle();
            bundle.putString(ScpmApiContract.Key.PACKAGE_NAME, str);
            bundle.putString("appId", str2);
            bundle.putString(ScpmApiContract.Key.APP_SIGNATURE, str3);
            return DataSetFactory.newScpmDataSet(call(ScpmApiContract.Method.REGISTER, this.context.getPackageName(), bundle));
        } catch (Exception e2) {
            LOG.m8512e(this.TAG, AbstractC8471a.m17565z(e2, new StringBuilder("cannot register package : ")));
            return DataSetFactory.newScpmDataSet(e2);
        }
    }

    public ScpmDataSet unregister(String str) {
        LOG.m8514i(this.TAG, AbstractC2834b.m8492i("unRegister : ", str));
        try {
            Bundle bundle = new Bundle();
            bundle.putString("appId", str);
            return DataSetFactory.newScpmDataSet(call(ScpmApiContract.Method.UNREGISTER, this.context.getPackageName(), bundle));
        } catch (Exception e2) {
            LOG.m8512e(this.TAG, AbstractC8471a.m17565z(e2, new StringBuilder("cannot unregister package : ")));
            return DataSetFactory.newScpmDataSet(e2);
        }
    }
}
