package com.samsung.android.sdk.routines.p070v3.util;

import kotlin.Lazy;
import kotlin.Metadata;
import p522w9.AbstractC11248pe;
import tj.C9808m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/util/ConfigUiAnchorPointInterface;", "a", "Lkotlin/Lazy;", "getConfigUiAnchorPoint", "()Lcom/samsung/android/sdk/routines/v3/util/ConfigUiAnchorPointInterface;", "ConfigUiAnchorPoint", "routine-plugin-sdk-4.0.27_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConfigUiAnchorPointKt {

    /* JADX INFO: renamed from: a */
    public static final Lazy f18280a = AbstractC11248pe.m20529b(new C9808m(16));

    /* JADX INFO: renamed from: a */
    public static final ConfigUiAnchorPointImpl m8686a() {
        return ConfigUiAnchorPointImpl.INSTANCE.getInstance$routine_plugin_sdk_4_0_27_release();
    }

    public static final ConfigUiAnchorPointInterface getConfigUiAnchorPoint() {
        return (ConfigUiAnchorPointInterface) f18280a.getValue();
    }
}
