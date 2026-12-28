package com.samsung.android.aidrawing.view.size;

import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/WaterMarkParamsFactory;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class WaterMarkParamsFactory {

    /* JADX INFO: renamed from: a */
    public static final WaterMarkParamsFactory f9798a = new WaterMarkParamsFactory();

    private WaterMarkParamsFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static WaterMarkParams m5125a() {
        AiDrawingRune.f8676a.getClass();
        if (AiDrawingRune.f8678c) {
            return WaterMarkParams.CHNTypeWaterMarkParams.f9796a;
        }
        DeviceUtils.f8709a.getClass();
        return (!DeviceUtils.m4882a() || DeviceUtils.m4884c()) ? WaterMarkParams.BarTypeWaterMarkParams.f9795a : WaterMarkParams.FoldWaterMarkParams.f9797a;
    }
}
