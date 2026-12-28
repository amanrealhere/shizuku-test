package com.samsung.android.spen.pen.setting;

import android.content.Context;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.pen.ICoreSpenPenManager;
import java.util.List;
import kotlin.Metadata;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingBrushUtil;", "", "<init>", "()V", "getPenNameList", "", "", "context", "Landroid/content/Context;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenSettingBrushUtil {
    public static final SpenSettingBrushUtil INSTANCE = new SpenSettingBrushUtil();

    private SpenSettingBrushUtil() {
    }

    public static final List<String> getPenNameList(Context context) {
        ICoreSpenPenManager iCoreSpenPenManagerCreateSpenPenManager;
        C7339v c7339v = C7339v.f30921a;
        if (context == null || (iCoreSpenPenManagerCreateSpenPenManager = SpenLoader.INSTANCE.createSpenPenManager(context)) == null) {
            return c7339v;
        }
        try {
            return iCoreSpenPenManagerCreateSpenPenManager.getBrushPenNameList(context);
        } finally {
            iCoreSpenPenManagerCreateSpenPenManager.close();
        }
    }
}
