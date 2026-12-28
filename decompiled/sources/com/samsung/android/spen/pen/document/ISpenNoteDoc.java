package com.samsung.android.spen.pen.document;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&J$\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0007H&J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u000fH&J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0007H&J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0007H&J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H&J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0003H&J\b\u0010$\u001a\u00020\u0019H&J\b\u0010%\u001a\u00020\u0019H&J\u0018\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH&J\b\u0010(\u001a\u00020\u0001H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;", "", "id", "", "getId", "()Ljava/lang/String;", IParameterKey.SRC_WIDTH, "", "getWidth", "()I", IParameterKey.SRC_HEIGHT, "getHeight", "pageCount", "getPageCount", "isChanged", "", "()Z", "getPage", "Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "pageIndex", "appendPage", "backgroundColor", "backgroundImagePath", "backgroundImageMode", "save", "", "filePath", "compatibleMode", "removePage", "getPageIdByIndex", "getPageIndexById", "pageId", "getExtraDataString", "key", "setExtraDataString", "value", "discard", ExtensionConst.VALUE_SCS_OP_CLOSE, "removeCache", "updateCacheState", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenNoteDoc {
    ISpenPageDoc appendPage();

    ISpenPageDoc appendPage(int width, int height);

    ISpenPageDoc appendPage(int backgroundColor, String backgroundImagePath, int backgroundImageMode);

    void close() throws IOException;

    void close(boolean removeCache, boolean updateCacheState) throws IOException;

    void discard() throws IOException;

    String getExtraDataString(String key);

    int getHeight();

    String getId();

    ISpenPageDoc getPage(int pageIndex);

    int getPageCount();

    String getPageIdByIndex(int pageIndex);

    int getPageIndexById(String pageId);

    Object getRawObject();

    int getWidth();

    boolean isChanged();

    void removePage(int pageIndex);

    void save(String filePath, boolean compatibleMode);

    void setExtraDataString(String key, String value);
}
