package com.samsung.android.sdk.routines.p070v3.template;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/ConfigNodeIds;", "", "<init>", "()V", "", "next", "()Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConfigNodeIds {

    /* JADX INFO: renamed from: a */
    public int f18158a;

    public final String next() {
        StringBuilder sb2 = new StringBuilder("node_");
        int i11 = this.f18158a;
        this.f18158a = i11 + 1;
        sb2.append(i11);
        return sb2.toString();
    }
}
