package com.samsung.android.scloud.lib.platform.api;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.samsung.android.scloud.lib.platform.data.ConfigurationDataSet;
import com.samsung.android.scloud.lib.platform.data.ScpmDataSet;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: loaded from: classes2.dex */
class DataSetFactory {
    private static final int INTERNAL_AGENT_ERROR = 90000000;

    public static ConfigurationDataSet newConfigurationDataSet(Bundle bundle, ParcelFileDescriptor parcelFileDescriptor) {
        ScpmDataSet scpmDataSetNewScpmDataSet = newScpmDataSet(bundle);
        return new ConfigurationDataSet(scpmDataSetNewScpmDataSet.result, scpmDataSetNewScpmDataSet.rcode, scpmDataSetNewScpmDataSet.rmsg, scpmDataSetNewScpmDataSet.token, bundle != null ? bundle.getString("filterId", null) : null, parcelFileDescriptor);
    }

    public static ScpmDataSet newScpmDataSet(Bundle bundle) {
        String string;
        int i11 = 2;
        String str = null;
        int i12 = INTERNAL_AGENT_ERROR;
        if (bundle != null) {
            i11 = bundle.getInt("result", 2);
            String string2 = bundle.getString(ScpmApiContract.Key.TOKEN, null);
            i12 = bundle.getInt(ScpmApiContract.Key.RCODE, INTERNAL_AGENT_ERROR);
            string = bundle.getString(ScpmApiContract.Key.RMSG, null);
            str = string2;
        } else {
            string = "The returned value from SCPM is not correct(null or empty).";
        }
        return new ScpmDataSet(i11, i12, string, str);
    }

    public static ConfigurationDataSet newConfigurationDataSet(Throwable th2) {
        return new ConfigurationDataSet(2, INTERNAL_AGENT_ERROR, "There is an exception, please check  { " + th2.getMessage() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, null, null, null);
    }

    public static ScpmDataSet newScpmDataSet(Throwable th2) {
        return new ScpmDataSet(2, INTERNAL_AGENT_ERROR, "There is an exception, please check  { " + th2.getMessage() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, null);
    }
}
