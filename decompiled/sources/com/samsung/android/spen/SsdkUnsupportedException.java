package com.samsung.android.spen;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/SsdkUnsupportedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SsdkUnsupportedException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public SsdkUnsupportedException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SsdkUnsupportedException(String str) {
        super(str);
    }

    public /* synthetic */ SsdkUnsupportedException(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str);
    }
}
