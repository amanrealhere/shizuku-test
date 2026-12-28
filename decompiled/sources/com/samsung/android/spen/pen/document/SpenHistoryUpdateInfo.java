package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "", "<init>", "()V", "updateRect", "Landroid/graphics/RectF;", "getUpdateRect", "()Landroid/graphics/RectF;", "setUpdateRect", "(Landroid/graphics/RectF;)V", "undoFile", "", "getUndoFile", "()Ljava/lang/String;", "setUndoFile", "(Ljava/lang/String;)V", "redoFile", "getRedoFile", "setRedoFile", "layerId", "", "getLayerId", "()I", "setLayerId", "(I)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenHistoryUpdateInfo {
    private int layerId;
    private String redoFile;
    private String undoFile;
    private RectF updateRect;

    public final int getLayerId() {
        return this.layerId;
    }

    public final String getRedoFile() {
        return this.redoFile;
    }

    public final String getUndoFile() {
        return this.undoFile;
    }

    public final RectF getUpdateRect() {
        return this.updateRect;
    }

    public final void setLayerId(int i11) {
        this.layerId = i11;
    }

    public final void setRedoFile(String str) {
        this.redoFile = str;
    }

    public final void setUndoFile(String str) {
        this.undoFile = str;
    }

    public final void setUpdateRect(RectF rectF) {
        this.updateRect = rectF;
    }
}
