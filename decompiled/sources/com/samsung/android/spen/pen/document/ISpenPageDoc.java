package com.samsung.android.spen.pen.document;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\tH&J$\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u00192\u0006\u00104\u001a\u00020\u0003H&J\u0012\u00105\u001a\u0004\u0018\u00010\u00132\u0006\u00106\u001a\u00020\u0003H&J$\u00107\u001a\u0016\u0012\u0004\u0012\u00020/\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020/\u0018\u0001`\u00192\u0006\u00108\u001a\u00020\u0003H&J\n\u00109\u001a\u0004\u0018\u00010\u0001H&J\n\u0010:\u001a\u0004\u0018\u00010\u0001H&J\b\u0010;\u001a\u00020<H&J\b\u0010=\u001a\u00020<H&J\b\u0010>\u001a\u00020<H&J\u0012\u0010?\u001a\u00020<2\b\u0010@\u001a\u0004\u0018\u00010\u0013H&J$\u0010?\u001a\u00020<2\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\u0019H&J\u0010\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020\u0013H&J \u0010B\u001a\u00020<2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0017j\b\u0012\u0004\u0012\u00020\u0013`\u0019H&J\u0010\u0010C\u001a\u00020<2\u0006\u0010@\u001a\u00020\u0013H&J \u0010D\u001a\u00020\t2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0017j\b\u0012\u0004\u0012\u00020\u0013`\u0019H&J\u0010\u0010E\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0013H&J \u0010F\u001a\u00020<2\u0006\u0010@\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\tH&J\u0010\u0010I\u001a\u00020<2\u0006\u0010\u0016\u001a\u00020\u0018H&J\b\u0010J\u001a\u00020<H&J\b\u0010K\u001a\u00020<H&J\b\u0010L\u001a\u00020<H&J\b\u0010M\u001a\u00020<H&J\u0010\u0010N\u001a\u00020<2\u0006\u0010O\u001a\u00020\u0000H&J\u0010\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u0018H&J\u0018\u0010R\u001a\u00020<2\u0006\u0010Q\u001a\u00020\u00182\u0006\u0010S\u001a\u00020\u0003H&J\u0010\u0010T\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u0018H&J\u001a\u0010U\u001a\u00020<2\u0006\u0010Q\u001a\u00020\u00182\b\u0010S\u001a\u0004\u0018\u00010\u0018H&J\u0010\u0010V\u001a\u00020<2\u0006\u0010W\u001a\u00020XH&J\u0012\u0010Y\u001a\u00020<2\b\u0010Z\u001a\u0004\u0018\u00010$H&J\u0012\u0010[\u001a\u00020<2\b\u0010\\\u001a\u0004\u0018\u00010\u0018H&J\u0010\u0010]\u001a\u00020<2\u0006\u0010^\u001a\u00020_H&J\u0010\u0010`\u001a\u00020<2\u0006\u0010^\u001a\u00020aH&J*\u0010b\u001a\u0004\u0018\u00010\u00132\u0016\u0010c\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0017j\b\u0012\u0004\u0012\u00020\u0013`\u00192\u0006\u0010d\u001a\u00020\tH&J\u0018\u0010e\u001a\u00020<2\u0006\u0010f\u001a\u00020\u00132\u0006\u0010g\u001a\u00020\tH&J\n\u0010h\u001a\u0004\u0018\u00010\u0001H&J\n\u0010i\u001a\u0004\u0018\u00010\u0001H&J\u0018\u0010j\u001a\u00020<2\u0006\u0010^\u001a\u00020_2\u0006\u0010k\u001a\u00020lH&J\u0018\u0010m\u001a\u00020<2\u0006\u0010^\u001a\u00020a2\u0006\u0010k\u001a\u00020lH&J\b\u0010n\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0012\u0010\r\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u0012\u0010\u000f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001`\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0012\u0010\u001f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\nR\u0018\u0010 \u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u0005\"\u0004\b\"\u0010\u0007R\u0012\u0010#\u001a\u00020$X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0018\u0010'\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0005\"\u0004\b)\u0010\u0007R\u0012\u0010*\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0005R\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0015R\u0012\u0010.\u001a\u00020/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006o"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "", "undoLimit", "", "getUndoLimit", "()I", "setUndoLimit", "(I)V", "isUndoable", "", "()Z", "isRedoable", "isChanged", IParameterKey.SRC_WIDTH, "getWidth", IParameterKey.SRC_HEIGHT, "getHeight", "objectList", "", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "getObjectList", "()Ljava/util/List;", "tag", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTag", "()Ljava/util/ArrayList;", "id", "getId", "()Ljava/lang/String;", "isValid", "backgroundColor", "getBackgroundColor", "setBackgroundColor", "backgroundImage", "Landroid/graphics/Bitmap;", "getBackgroundImage", "()Landroid/graphics/Bitmap;", "backgroundImageMode", "getBackgroundImageMode", "setBackgroundImageMode", "selectedObjectCount", "getSelectedObjectCount", "selectedObject", "getSelectedObject", "drawnRectOfAllObject", "Landroid/graphics/RectF;", "getDrawnRectOfAllObject", "()Landroid/graphics/RectF;", "getObjectCount", "includeInvisible", "findType", "getObject", "index", "getObjectRectList", "type", "undo", "redo", "clearHistory", "", "removeAllObject", "removeSelectedObject", "selectObject", "obj", "appendObject", "appendObjectList", "removeObject", "copyNAppendObject", "getObjectIndex", "moveObjectIndex", "step", "ignoreInvisible", "addTag", "clearChangedFlag", "clearHistoryTag", "clearRedoHistory", "save", "copy", "sourcePage", "getExtraDataInt", "key", "setExtraDataInt", "value", "getExtraDataString", "setExtraDataString", "commitHistory", "userData", "Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "setVolatileBackgroundImage", "bitmap", "setBackgroundImage", "filePath", "removeHistoryListener", "listener", "Lcom/samsung/android/spen/pen/document/SpenPageDoc$HistoryListener;", "removeObjectListener", "Lcom/samsung/android/spen/pen/document/SpenPageDoc$ObjectListener;", "groupObject", "objects", "selectAfterGroup", "ungroupObject", "group", "selectAfterUngroup", "undoAll", "redoAll", "addHistoryListener", "wrapper", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "addObjectListener", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenPageDoc {
    void addHistoryListener(SpenPageDoc.HistoryListener listener, SpenPageDoc wrapper);

    void addObjectListener(SpenPageDoc.ObjectListener listener, SpenPageDoc wrapper);

    void addTag(String tag);

    void appendObject(ISpenObjectBase obj);

    void appendObjectList(ArrayList<ISpenObjectBase> objectList);

    void clearChangedFlag();

    void clearHistory();

    void clearHistoryTag();

    void clearRedoHistory();

    void commitHistory(SpenHistoryUpdateInfo userData);

    void copy(ISpenPageDoc sourcePage);

    boolean copyNAppendObject(ArrayList<ISpenObjectBase> objectList);

    int getBackgroundColor();

    Bitmap getBackgroundImage();

    int getBackgroundImageMode();

    RectF getDrawnRectOfAllObject();

    int getExtraDataInt(String key);

    String getExtraDataString(String key);

    int getHeight();

    String getId();

    ISpenObjectBase getObject(int index);

    int getObjectCount(boolean includeInvisible);

    int getObjectIndex(ISpenObjectBase obj);

    ArrayList<ISpenObjectBase> getObjectList(int findType);

    List<ISpenObjectBase> getObjectList();

    ArrayList<RectF> getObjectRectList(int type);

    Object getRawObject();

    List<ISpenObjectBase> getSelectedObject();

    int getSelectedObjectCount();

    ArrayList<String> getTag();

    int getUndoLimit();

    int getWidth();

    ISpenObjectBase groupObject(ArrayList<ISpenObjectBase> objects, boolean selectAfterGroup);

    boolean isChanged();

    boolean isRedoable();

    boolean isUndoable();

    boolean isValid();

    void moveObjectIndex(ISpenObjectBase obj, int step, boolean ignoreInvisible);

    Object redo();

    Object redoAll();

    void removeAllObject();

    void removeHistoryListener(SpenPageDoc.HistoryListener listener);

    void removeObject(ISpenObjectBase obj);

    void removeObjectListener(SpenPageDoc.ObjectListener listener);

    void removeSelectedObject();

    void save() throws IOException;

    void selectObject(ISpenObjectBase obj);

    void selectObject(ArrayList<ISpenObjectBase> objectList);

    void setBackgroundColor(int i11);

    void setBackgroundImage(String filePath);

    void setBackgroundImageMode(int i11);

    void setExtraDataInt(String key, int value);

    void setExtraDataString(String key, String value);

    void setUndoLimit(int i11);

    void setVolatileBackgroundImage(Bitmap bitmap);

    Object undo();

    Object undoAll();

    void ungroupObject(ISpenObjectBase group, boolean selectAfterUngroup);
}
