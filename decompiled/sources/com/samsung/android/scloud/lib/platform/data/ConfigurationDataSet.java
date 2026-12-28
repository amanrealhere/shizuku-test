package com.samsung.android.scloud.lib.platform.data;

import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigurationDataSet extends ScpmDataSet {
    public final String filterId;
    public final ParcelFileDescriptor parcelFileDescriptor;

    public ConfigurationDataSet(int i11, int i12, String str, String str2, String str3, ParcelFileDescriptor parcelFileDescriptor) {
        super(i11, i12, str, str2);
        this.parcelFileDescriptor = parcelFileDescriptor;
        this.filterId = str3;
    }
}
