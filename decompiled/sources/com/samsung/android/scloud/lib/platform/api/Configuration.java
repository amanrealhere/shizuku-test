package com.samsung.android.scloud.lib.platform.api;

import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.data.ConfigurationDataSet;
import com.samsung.android.scloud.lib.platform.p068vo.ConfigurationVo;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class Configuration extends AbstractApi {
    public Configuration(Context context) {
        super(context, "ConfigurationApi");
    }

    public ConfigurationDataSet getData(String str, String str2) {
        LOG.m8514i(this.TAG, AbstractC2834b.m8492i("getData : ", str2));
        LOG.m8511d(this.TAG, AbstractC0073a.m162n("getData : ", str2, ", token : ", str));
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFile = openFile(str, str2);
            Bundle bundle = new Bundle();
            bundle.putString(ScpmApiContract.Key.TOKEN, str);
            if (parcelFileDescriptorOpenFile != null) {
                return DataSetFactory.newConfigurationDataSet(call(ScpmApiContract.Method.GET_STATUS, this.context.getPackageName(), bundle), parcelFileDescriptorOpenFile);
            }
            Bundle bundleCall = call(ScpmApiContract.Method.GET_LAST_ERROR, this.context.getPackageName(), bundle);
            LOG.m8512e(this.TAG, "cannot get new policy : " + bundleCall.getInt(ScpmApiContract.Key.RCODE) + ArcCommonLog.TAG_COMMA + bundleCall.getString(ScpmApiContract.Key.RMSG));
            return DataSetFactory.newConfigurationDataSet(bundleCall, null);
        } catch (Exception e2) {
            LOG.m8512e(this.TAG, AbstractC8471a.m17565z(e2, new StringBuilder("cannot get new policy : ")));
            return DataSetFactory.newConfigurationDataSet(e2);
        }
    }

    public ConfigurationDataSet initialize(ConfigurationVo configurationVo) {
        LOG.m8514i(this.TAG, "initialize : " + configurationVo.appId + ", appVer : " + configurationVo.appVersion);
        try {
            Bundle bundle = new Bundle();
            bundle.putString(ScpmApiContract.Key.TOKEN, configurationVo.token);
            bundle.putString("appId", configurationVo.appId);
            bundle.putString("version", configurationVo.appVersion);
            bundle.putString(ScpmApiContract.Key.RECEIVER_PACKAGE_NAME, configurationVo.receiverPackageName);
            return DataSetFactory.newConfigurationDataSet(call(ScpmApiContract.Method.INITIALIZE, this.context.getPackageName(), bundle), null);
        } catch (Exception e2) {
            LOG.m8512e(this.TAG, AbstractC8471a.m17565z(e2, new StringBuilder("cannot register package : ")));
            return DataSetFactory.newConfigurationDataSet(e2);
        }
    }

    public boolean isAvailable() {
        return this.context.getPackageManager().resolveContentProvider(ScpmApiContract.AUTHORITY, 0) != null;
    }
}
