package com.samsung.android.aidrawing.common.utils;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightFactory;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BarHeightFactory {

    /* JADX INFO: renamed from: a */
    public static final BarHeightFactory f8695a = new BarHeightFactory();

    private BarHeightFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static BarHeightParams m4868a(BarHeightFactory barHeightFactory, Context context, boolean z9, boolean z11, Integer num, int i11) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        boolean z12 = (i11 & 8) == 0;
        if ((i11 & 16) != 0) {
            num = null;
        }
        Integer num2 = num;
        barHeightFactory.getClass();
        DeviceUtils.f8709a.getClass();
        if (!DeviceUtils.m4882a() || DeviceUtils.m4884c()) {
            return DeviceUtils.m4887f() ? new BarHeightParams.TabletTypeParams(context) : new BarHeightParams.BarTypeParams(context, z9, z11, z12, num2);
        }
        return new BarHeightParams.FoldTypeParams(context);
    }
}
