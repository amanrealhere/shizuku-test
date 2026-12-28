package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000bH&J\u001a\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0001H&J\n\u0010 \u001a\u0004\u0018\u00010\u0001H&J\n\u0010!\u001a\u0004\u0018\u00010\u0001H&J\n\u0010\"\u001a\u0004\u0018\u00010\u0001H&J\u0012\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%H&J\b\u0010&\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0012\u0010\u000e\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "", "undoLimit", "", "getUndoLimit", "()I", "setUndoLimit", "(I)V", "layerCount", "getLayerCount", "isAllObjectsLoaded", "", "()Z", "isUndoable", "isRedoable", "currentLayerId", "getCurrentLayerId", "drawnRectOfAllObject", "Landroid/graphics/RectF;", "getDrawnRectOfAllObject", "()Landroid/graphics/RectF;", "clearHistory", "", "getObjectCount", "includeInvisible", "addHistoryListener", "listener", "Lcom/samsung/android/spen/pen/document/SpenPaintingDoc$HistoryListener;", "wrapper", "Lcom/samsung/android/spen/pen/document/SpenPaintingDoc;", "removeHistoryListener", "undoAll", "undo", "redoAll", "redo", "save", "filePath", "", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenPaintingDoc {
    void addHistoryListener(SpenPaintingDoc.HistoryListener listener, SpenPaintingDoc wrapper);

    void clearHistory();

    int getCurrentLayerId();

    RectF getDrawnRectOfAllObject();

    int getLayerCount();

    int getObjectCount(boolean includeInvisible);

    Object getRawObject();

    int getUndoLimit();

    boolean isAllObjectsLoaded();

    boolean isRedoable();

    boolean isUndoable();

    Object redo();

    Object redoAll();

    void removeHistoryListener(SpenPaintingDoc.HistoryListener listener);

    void save(String filePath) throws IOException;

    void setUndoLimit(int i11);

    Object undo();

    Object undoAll();
}
