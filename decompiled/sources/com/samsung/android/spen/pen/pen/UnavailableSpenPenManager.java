package com.samsung.android.spen.pen.pen;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/UnavailableSpenPenManager;", "Lcom/samsung/android/spen/pen/pen/ICoreSpenPenManager;", "<init>", "()V", "penInfoList", "", "Lcom/samsung/android/spen/pen/pen/SpenPenInfo;", "getPenInfoList", "()Ljava/util/List;", "createPen", "Lcom/samsung/android/spen/pen/pen/SpenPen;", "info", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "", "destroyPen", "", "pen", "setPenAttributeEnabled", "", "penName", "attribute", "", "enable", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "getBrushPenNameList", "convertSizeLevelToDpSize", "", "sizeLevel", "checkPenColor", "rawUiPenInfo", "", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class UnavailableSpenPenManager implements ICoreSpenPenManager {
    public static final UnavailableSpenPenManager INSTANCE = new UnavailableSpenPenManager();
    private static final List<SpenPenInfo> penInfoList = null;

    private UnavailableSpenPenManager() {
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public boolean checkPenColor(Object rawUiPenInfo) {
        AbstractC6405j.m14278f(rawUiPenInfo, "rawUiPenInfo");
        return false;
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public void close() {
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public float convertSizeLevelToDpSize(Context appContext, String penName, int sizeLevel) {
        AbstractC6405j.m14278f(appContext, "appContext");
        return 0.0f;
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public SpenPen createPen(SpenPenInfo info) {
        AbstractC6405j.m14278f(info, "info");
        throw new IllegalStateException("SPen core runtime is not available");
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public void destroyPen(SpenPen pen) {
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public List<String> getBrushPenNameList(Context appContext) {
        AbstractC6405j.m14278f(appContext, "appContext");
        return C7339v.f30921a;
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public List<SpenPenInfo> getPenInfoList(Context appContext) {
        AbstractC6405j.m14278f(appContext, "appContext");
        return null;
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public boolean setPenAttributeEnabled(String penName, int attribute, boolean enable) {
        AbstractC6405j.m14278f(penName, "penName");
        return false;
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public SpenPen createPen(String className) {
        throw new IllegalStateException("SPen core runtime is not available");
    }

    @Override // com.samsung.android.spen.pen.pen.ICoreSpenPenManager
    public List<SpenPenInfo> getPenInfoList() {
        return penInfoList;
    }
}
