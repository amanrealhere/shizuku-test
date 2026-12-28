package com.samsung.android.lvmmanager.utils.filters;

import android.graphics.Bitmap;
import com.samsung.android.lvmmanager.utils.LvmUtils;
import srib.aivs.lvmpm.LVMUtilityInterface;

/* JADX INFO: loaded from: classes.dex */
public class PostHumanFaceFilter implements HumanFaceFilter {
    @Override // com.samsung.android.lvmmanager.utils.filters.HumanFaceFilter
    public boolean isNormal(Bitmap base, Bitmap mask) {
        return new LVMUtilityInterface().m18675f(LvmUtils.convertBitmapToRBG8888(base), LvmUtils.convertBitmapToAlpha8(mask), base.getHeight(), base.getWidth());
    }
}
