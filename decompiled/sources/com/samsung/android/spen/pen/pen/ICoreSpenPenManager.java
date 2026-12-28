package com.samsung.android.spen.pen.pen;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH&J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u0013H&J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0001H&J\b\u0010\u001d\u001a\u00020\rH&R\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/ICoreSpenPenManager;", "", "penInfoList", "", "Lcom/samsung/android/spen/pen/pen/SpenPenInfo;", "getPenInfoList", "()Ljava/util/List;", "createPen", "Lcom/samsung/android/spen/pen/pen/SpenPen;", "info", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "", "destroyPen", "", "pen", "setPenAttributeEnabled", "", "penName", "attribute", "", "enable", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "getBrushPenNameList", "convertSizeLevelToDpSize", "", "sizeLevel", "checkPenColor", "rawUiPenInfo", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenPenManager {
    boolean checkPenColor(Object rawUiPenInfo);

    void close();

    float convertSizeLevelToDpSize(Context appContext, String penName, int sizeLevel);

    SpenPen createPen(SpenPenInfo info) throws Exception;

    SpenPen createPen(String className) throws Exception;

    void destroyPen(SpenPen pen);

    List<String> getBrushPenNameList(Context appContext);

    List<SpenPenInfo> getPenInfoList();

    List<SpenPenInfo> getPenInfoList(Context appContext);

    boolean setPenAttributeEnabled(String penName, int attribute, boolean enable);
}
