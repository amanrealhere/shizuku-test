package com.samsung.android.aidrawing.view.size;

import android.content.Context;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.view.SemWindowManager;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/PageImageParamsFactory;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PageImageParamsFactory {

    /* JADX INFO: renamed from: a */
    public static final PageImageParamsFactory f9791a = new PageImageParamsFactory();

    private PageImageParamsFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static PageImageParams m5121a(Context context) {
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.f8712d == 113) {
            return SemWindowManager.getInstance().isFolded() ? new PageImageParams.FoldCoverPageImageParams(context) : new PageImageParams.FoldPageImageParams(context);
        }
        return DeviceUtils.m4887f() ? new PageImageParams.TabletPageImageParams(context) : new PageImageParams.ClamShellPageImageParams(context);
    }
}
