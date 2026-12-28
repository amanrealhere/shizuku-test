package com.samsung.android.vexfwk.metadata;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "T", "", "from", "data", "", "([B)Ljava/lang/Object;", "to", "value", "(Ljava/lang/Object;)[B", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface IVexFwkMetadataConverter<T> {
    T from(byte[] data);

    /* JADX INFO: renamed from: to */
    byte[] mo9746to(T value);
}
