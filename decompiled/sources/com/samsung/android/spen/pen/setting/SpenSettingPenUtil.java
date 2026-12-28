package com.samsung.android.spen.pen.setting;

import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.pen.ICoreSpenPenManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingPenUtil;", "", "<init>", "()V", "checkPenColor", "", "uiPenInfo", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenSettingPenUtil {
    public static final SpenSettingPenUtil INSTANCE = new SpenSettingPenUtil();

    private SpenSettingPenUtil() {
    }

    public static final boolean checkPenColor(SpenSettingUIPenInfo uiPenInfo) {
        AbstractC6405j.m14278f(uiPenInfo, "uiPenInfo");
        ICoreSpenPenManager iCoreSpenPenManagerCreateSpenPenManager = SpenLoader.INSTANCE.createSpenPenManager();
        if (iCoreSpenPenManagerCreateSpenPenManager == null) {
            return false;
        }
        try {
            return iCoreSpenPenManagerCreateSpenPenManager.checkPenColor(uiPenInfo.ensureUiCoreImpl$SPenApi_release().getRawObject());
        } finally {
            iCoreSpenPenManagerCreateSpenPenManager.close();
        }
    }
}
