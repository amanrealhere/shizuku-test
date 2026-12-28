package com.samsung.android.spen.pen.document;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.changedInfo.SpenObjectChangedInfo;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 |2\u00020\u0001:\u0003z{|B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0007J\u000e\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0012J\"\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d2\u0006\u0010=\u001a\u00020\u000bJ\u0010\u0010>\u001a\u0004\u0018\u00010\u001c2\u0006\u0010?\u001a\u00020\u000bJ\u0013\u0010@\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A¢\u0006\u0002\u0010CJ\u0006\u0010E\u001a\u00020FJ\u0006\u0010G\u001a\u00020FJ\u0006\u0010H\u001a\u00020FJ\u0010\u0010I\u001a\u00020F2\b\u0010J\u001a\u0004\u0018\u00010\u001cJ\u0016\u0010I\u001a\u00020F2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u000104J\u000e\u0010K\u001a\u00020F2\u0006\u0010J\u001a\u00020\u001cJ\u001e\u0010L\u001a\u00020F2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dJ\u000e\u0010M\u001a\u00020F2\u0006\u0010J\u001a\u00020\u001cJ\u001e\u0010N\u001a\u00020\u00122\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001dJ\u0014\u0010N\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c04J\u000e\u0010O\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u001cJ\u001e\u0010P\u001a\u00020F2\u0006\u0010J\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u0012J\u000e\u0010S\u001a\u00020F2\u0006\u0010 \u001a\u00020!J\u0006\u0010T\u001a\u00020FJ\u0006\u0010U\u001a\u00020FJ\u0006\u0010V\u001a\u00020FJ\u0006\u0010W\u001a\u00020FJ\u000e\u0010X\u001a\u00020F2\u0006\u0010Y\u001a\u00020\u0000J\u000e\u0010Z\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020!J\u0016\u0010\\\u001a\u00020F2\u0006\u0010[\u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010]\u001a\u00020!2\u0006\u0010[\u001a\u00020!J\u0018\u0010^\u001a\u00020F2\u0006\u0010[\u001a\u00020!2\b\u0010\n\u001a\u0004\u0018\u00010!J\"\u0010_\u001a\u0016\u0012\u0004\u0012\u000208\u0018\u00010\u001bj\n\u0012\u0004\u0012\u000208\u0018\u0001`\u001d2\u0006\u0010`\u001a\u00020\u000bJ\u0010\u0010a\u001a\u00020F2\b\u0010b\u001a\u0004\u0018\u00010+J\u0010\u0010c\u001a\u00020F2\b\u0010d\u001a\u0004\u0018\u00010!J\u000e\u0010e\u001a\u00020F2\u0006\u0010f\u001a\u00020BJ\u000e\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020iJ\u000e\u0010j\u001a\u00020F2\u0006\u0010h\u001a\u00020kJ(\u0010l\u001a\u0004\u0018\u00010\u001c2\u0016\u0010m\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d2\u0006\u0010n\u001a\u00020\u0012J\u0016\u0010o\u001a\u00020F2\u0006\u0010p\u001a\u00020\u001c2\u0006\u0010q\u001a\u00020\u0012J\u0011\u0010r\u001a\b\u0012\u0004\u0012\u00020B0A¢\u0006\u0002\u0010CJ\u0011\u0010s\u001a\b\u0012\u0004\u0012\u00020B0A¢\u0006\u0002\u0010CJ\u000e\u0010t\u001a\u00020F2\u0006\u0010h\u001a\u00020iJ\u000e\u0010u\u001a\u00020F2\u0006\u0010h\u001a\u00020kJ\u001f\u0010v\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A2\b\u0010w\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010xJ\u0010\u0010y\u001a\u00020B2\u0006\u0010w\u001a\u00020\u0001H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR%\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR%\u0010 \u001a\u0016\u0012\u0004\u0012\u00020!\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020!\u0018\u0001`\u001d8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001fR\u0011\u0010#\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b&\u0010\u0013R$\u0010'\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u000e\"\u0004\b)\u0010\u0010R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010\u0010R\u0011\u00101\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b2\u0010\u000eR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006}"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenPageDoc;)V", "rawPageDoc", "(Ljava/lang/Object;)V", "getCoreImpl", "()Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "value", "", "undoLimit", "getUndoLimit", "()I", "setUndoLimit", "(I)V", "isUndoable", "", "()Z", "isRedoable", "isChanged", IParameterKey.SRC_WIDTH, "getWidth", IParameterKey.SRC_HEIGHT, "getHeight", "objectList", "Ljava/util/ArrayList;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "Lkotlin/collections/ArrayList;", "getObjectList", "()Ljava/util/ArrayList;", "tag", "", "getTag", "id", "getId", "()Ljava/lang/String;", "isValid", "backgroundColor", "getBackgroundColor", "setBackgroundColor", "backgroundImage", "Landroid/graphics/Bitmap;", "getBackgroundImage", "()Landroid/graphics/Bitmap;", "backgroundImageMode", "getBackgroundImageMode", "setBackgroundImageMode", "selectedObjectCount", "getSelectedObjectCount", "selectedObject", "", "getSelectedObject", "()Ljava/util/List;", "drawnRectOfAllObject", "Landroid/graphics/RectF;", "getDrawnRectOfAllObject", "()Landroid/graphics/RectF;", "getObjectCount", "includeInvisible", "findType", "getObject", "index", "undo", "", "Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "()[Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "redo", "clearHistory", "", "removeAllObject", "removeSelectedObject", "selectObject", "obj", "appendObject", "appendObjectList", "removeObject", "copyNAppendObject", "getObjectIndex", "moveObjectIndex", "step", "ignoreInvisible", "addTag", "clearChangedFlag", "clearHistoryTag", "clearRedoHistory", "save", "copy", "sourcePage", "getExtraDataInt", "key", "setExtraDataInt", "getExtraDataString", "setExtraDataString", "getObjectRectList", "type", "setVolatileBackgroundImage", "bitmap", "setBackgroundImage", "filePath", "commitHistory", "userData", "removeHistoryListener", "listener", "Lcom/samsung/android/spen/pen/document/SpenPageDoc$HistoryListener;", "removeObjectListener", "Lcom/samsung/android/spen/pen/document/SpenPageDoc$ObjectListener;", "groupObject", "objects", "selectAfterGroup", "ungroupObject", "group", "selectAfterUngroup", "undoAll", "redoAll", "addHistoryListener", "addObjectListener", "toHistoryUpdateInfoArray", "raw", "(Ljava/lang/Object;)[Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "toHistoryUpdateInfo", "HistoryListener", "ObjectListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPageDoc {
    public static final int BACKGROUND_IMAGE_MODE_CENTER = 0;
    public static final int BACKGROUND_IMAGE_MODE_STRETCH = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int FIND_TYPE_ALL = 16383;
    public static final int FIND_TYPE_SHAPE = 64;
    public static final int FIND_TYPE_STROKE = 1;
    private final ISpenPageDoc coreImpl;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPageDoc$Companion;", "", "<init>", "()V", "FIND_TYPE_STROKE", "", "FIND_TYPE_SHAPE", "FIND_TYPE_ALL", "BACKGROUND_IMAGE_MODE_CENTER", "BACKGROUND_IMAGE_MODE_STRETCH", "wrap", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "core", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpenObjectBase wrap(ISpenObjectBase core) {
            AbstractC6405j.m14278f(core, "core");
            if (core instanceof ISpenObjectStroke) {
                return new SpenObjectStroke((ISpenObjectStroke) core);
            }
            if (core instanceof ISpenObjectShape) {
                return new SpenObjectShape((ISpenObjectShape) core);
            }
            return core instanceof ISpenObjectContainer ? new SpenObjectContainer((ISpenObjectContainer) core) : new SpenObjectBase(core);
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPageDoc$HistoryListener;", "", "onCommit", "", "page", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "onUndoable", "undoable", "", "onRedoable", "redoable", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface HistoryListener {
        void onCommit(SpenPageDoc page);

        void onRedoable(SpenPageDoc page, boolean redoable);

        void onUndoable(SpenPageDoc page, boolean undoable);
    }

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH&J,\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH&J$\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPageDoc$ObjectListener;", "", "onObjectAdded", "", "page", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "objectList", "Ljava/util/ArrayList;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "type", "", "onObjectRemoved", "onObjectChanged", "changedInfo", "Lcom/samsung/android/spen/pen/document/changedInfo/SpenObjectChangedInfo;", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ObjectListener {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int TYPE_REDO = 2;
        public static final int TYPE_SET = 0;
        public static final int TYPE_UNDO = 1;

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPageDoc$ObjectListener$Companion;", "", "<init>", "()V", "TYPE_SET", "", "TYPE_UNDO", "TYPE_REDO", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int TYPE_REDO = 2;
            public static final int TYPE_SET = 0;
            public static final int TYPE_UNDO = 1;

            private Companion() {
            }
        }

        void onObjectAdded(SpenPageDoc page, ArrayList<SpenObjectBase> objectList, int type);

        void onObjectChanged(SpenPageDoc page, SpenObjectChangedInfo changedInfo, int type);

        void onObjectRemoved(SpenPageDoc page, ArrayList<SpenObjectBase> objectList, int type);
    }

    public SpenPageDoc(ISpenPageDoc coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    private final SpenHistoryUpdateInfo toHistoryUpdateInfo(Object raw) {
        if (raw instanceof SpenHistoryUpdateInfo) {
            return (SpenHistoryUpdateInfo) raw;
        }
        SpenHistoryUpdateInfo spenHistoryUpdateInfo = new SpenHistoryUpdateInfo();
        Object historyUpdateInfo$getter = toHistoryUpdateInfo$getter(raw, "getUpdateRect");
        spenHistoryUpdateInfo.setUpdateRect(historyUpdateInfo$getter instanceof RectF ? (RectF) historyUpdateInfo$getter : null);
        Object historyUpdateInfo$getter2 = toHistoryUpdateInfo$getter(raw, "getUndoFile");
        spenHistoryUpdateInfo.setUndoFile(historyUpdateInfo$getter2 instanceof String ? (String) historyUpdateInfo$getter2 : null);
        Object historyUpdateInfo$getter3 = toHistoryUpdateInfo$getter(raw, "getRedoFile");
        spenHistoryUpdateInfo.setRedoFile(historyUpdateInfo$getter3 instanceof String ? (String) historyUpdateInfo$getter3 : null);
        Object historyUpdateInfo$getter4 = toHistoryUpdateInfo$getter(raw, "getLayerId");
        Integer num = historyUpdateInfo$getter4 instanceof Integer ? (Integer) historyUpdateInfo$getter4 : null;
        spenHistoryUpdateInfo.setLayerId(num != null ? num.intValue() : 0);
        return spenHistoryUpdateInfo;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[RETURN] */
    private static final Object toHistoryUpdateInfo$getter(Object obj, String str) {
        Method[] methods = obj.getClass().getMethods();
        AbstractC6405j.m14277e(methods, "getMethods(...)");
        for (Method method : methods) {
            if (AbstractC6405j.m14274b(method.getName(), str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
                if (parameterTypes.length == 0) {
                    if (method != null) {
                        return method.invoke(obj, null);
                    }
                    return null;
                }
            }
        }
        method = null;
        if (method != null) {
            return method.invoke(obj, null);
        }
        return null;
    }

    private final SpenHistoryUpdateInfo[] toHistoryUpdateInfoArray(Object raw) {
        Object[] objArr = raw instanceof Object[] ? (Object[]) raw : null;
        if (objArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = objArr[i11];
            SpenHistoryUpdateInfo historyUpdateInfo = obj != null ? toHistoryUpdateInfo(obj) : null;
            if (historyUpdateInfo != null) {
                arrayList.add(historyUpdateInfo);
            }
        }
        return (SpenHistoryUpdateInfo[]) arrayList.toArray(new SpenHistoryUpdateInfo[0]);
    }

    public final void addHistoryListener(HistoryListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.coreImpl.addHistoryListener(listener, this);
    }

    public final void addObjectListener(ObjectListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.coreImpl.addObjectListener(listener, this);
    }

    public final void addTag(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        this.coreImpl.addTag(tag);
    }

    public final void appendObject(SpenObjectBase obj) {
        AbstractC6405j.m14278f(obj, "obj");
        this.coreImpl.appendObject(obj.getCoreImpl());
    }

    public final void appendObjectList(ArrayList<SpenObjectBase> objectList) {
        AbstractC6405j.m14278f(objectList, "objectList");
        ISpenPageDoc iSpenPageDoc = this.coreImpl;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(((SpenObjectBase) it.next()).getCoreImpl());
        }
        iSpenPageDoc.appendObjectList(new ArrayList<>(arrayList));
    }

    public final void clearChangedFlag() {
        this.coreImpl.clearChangedFlag();
    }

    public final void clearHistory() {
        this.coreImpl.clearHistory();
    }

    public final void clearHistoryTag() {
        this.coreImpl.clearHistoryTag();
    }

    public final void clearRedoHistory() {
        this.coreImpl.clearRedoHistory();
    }

    public final void commitHistory(SpenHistoryUpdateInfo userData) {
        AbstractC6405j.m14278f(userData, "userData");
        this.coreImpl.commitHistory(userData);
    }

    public final void copy(SpenPageDoc sourcePage) {
        AbstractC6405j.m14278f(sourcePage, "sourcePage");
        this.coreImpl.copy(sourcePage.coreImpl);
    }

    public final boolean copyNAppendObject(ArrayList<SpenObjectBase> objectList) {
        AbstractC6405j.m14278f(objectList, "objectList");
        ISpenPageDoc iSpenPageDoc = this.coreImpl;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(((SpenObjectBase) it.next()).getCoreImpl());
        }
        return iSpenPageDoc.copyNAppendObject(new ArrayList<>(arrayList));
    }

    public final int getBackgroundColor() {
        return this.coreImpl.getBackgroundColor();
    }

    public final Bitmap getBackgroundImage() {
        return this.coreImpl.getBackgroundImage();
    }

    public final int getBackgroundImageMode() {
        return this.coreImpl.getBackgroundImageMode();
    }

    public final ISpenPageDoc getCoreImpl() {
        return this.coreImpl;
    }

    public final RectF getDrawnRectOfAllObject() {
        return this.coreImpl.getDrawnRectOfAllObject();
    }

    public final int getExtraDataInt(String key) {
        AbstractC6405j.m14278f(key, "key");
        return this.coreImpl.getExtraDataInt(key);
    }

    public final String getExtraDataString(String key) {
        AbstractC6405j.m14278f(key, "key");
        return this.coreImpl.getExtraDataString(key);
    }

    public final int getHeight() {
        return this.coreImpl.getHeight();
    }

    public final String getId() {
        return this.coreImpl.getId();
    }

    public final SpenObjectBase getObject(int index) {
        ISpenObjectBase object = this.coreImpl.getObject(index);
        if (object != null) {
            return INSTANCE.wrap(object);
        }
        return null;
    }

    public final int getObjectCount(boolean includeInvisible) {
        return this.coreImpl.getObjectCount(includeInvisible);
    }

    public final int getObjectIndex(SpenObjectBase obj) {
        AbstractC6405j.m14278f(obj, "obj");
        return this.coreImpl.getObjectIndex(obj.getCoreImpl());
    }

    public final ArrayList<SpenObjectBase> getObjectList() {
        List<ISpenObjectBase> objectList = this.coreImpl.getObjectList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.wrap((ISpenObjectBase) it.next()));
        }
        return new ArrayList<>(arrayList);
    }

    public final ArrayList<RectF> getObjectRectList(int type) {
        return this.coreImpl.getObjectRectList(type);
    }

    public final List<SpenObjectBase> getSelectedObject() {
        List<ISpenObjectBase> selectedObject = this.coreImpl.getSelectedObject();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(selectedObject, 10));
        Iterator<T> it = selectedObject.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.wrap((ISpenObjectBase) it.next()));
        }
        return arrayList;
    }

    public final int getSelectedObjectCount() {
        return this.coreImpl.getSelectedObjectCount();
    }

    public final ArrayList<String> getTag() {
        return this.coreImpl.getTag();
    }

    public final int getUndoLimit() {
        return this.coreImpl.getUndoLimit();
    }

    public final int getWidth() {
        return this.coreImpl.getWidth();
    }

    public final SpenObjectBase groupObject(ArrayList<SpenObjectBase> objects, boolean selectAfterGroup) {
        AbstractC6405j.m14278f(objects, "objects");
        ISpenPageDoc iSpenPageDoc = this.coreImpl;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objects, 10));
        Iterator<T> it = objects.iterator();
        while (it.hasNext()) {
            arrayList.add(((SpenObjectBase) it.next()).getCoreImpl());
        }
        ISpenObjectBase iSpenObjectBaseGroupObject = iSpenPageDoc.groupObject(new ArrayList<>(arrayList), selectAfterGroup);
        if (iSpenObjectBaseGroupObject != null) {
            return INSTANCE.wrap(iSpenObjectBaseGroupObject);
        }
        return null;
    }

    public final boolean isChanged() {
        return this.coreImpl.isChanged();
    }

    public final boolean isRedoable() {
        return this.coreImpl.isRedoable();
    }

    public final boolean isUndoable() {
        return this.coreImpl.isUndoable();
    }

    public final boolean isValid() {
        return this.coreImpl.isValid();
    }

    public final void moveObjectIndex(SpenObjectBase obj, int step, boolean ignoreInvisible) {
        AbstractC6405j.m14278f(obj, "obj");
        this.coreImpl.moveObjectIndex(obj.getCoreImpl(), step, ignoreInvisible);
    }

    public final SpenHistoryUpdateInfo[] redo() {
        return toHistoryUpdateInfoArray(this.coreImpl.redo());
    }

    public final SpenHistoryUpdateInfo[] redoAll() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.redoAll());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final void removeAllObject() {
        this.coreImpl.removeAllObject();
    }

    public final void removeHistoryListener(HistoryListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.coreImpl.removeHistoryListener(listener);
    }

    public final void removeObject(SpenObjectBase obj) {
        AbstractC6405j.m14278f(obj, "obj");
        this.coreImpl.removeObject(obj.getCoreImpl());
    }

    public final void removeObjectListener(ObjectListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.coreImpl.removeObjectListener(listener);
    }

    public final void removeSelectedObject() {
        this.coreImpl.removeSelectedObject();
    }

    public final void save() throws IOException {
        this.coreImpl.save();
    }

    public final void selectObject(SpenObjectBase obj) {
        this.coreImpl.selectObject(obj != null ? obj.getCoreImpl() : null);
    }

    public final void setBackgroundColor(int i11) {
        this.coreImpl.setBackgroundColor(i11);
    }

    public final void setBackgroundImage(String filePath) {
        this.coreImpl.setBackgroundImage(filePath);
    }

    public final void setBackgroundImageMode(int i11) {
        this.coreImpl.setBackgroundImageMode(i11);
    }

    public final void setExtraDataInt(String key, int value) {
        AbstractC6405j.m14278f(key, "key");
        this.coreImpl.setExtraDataInt(key, value);
    }

    public final void setExtraDataString(String key, String value) {
        AbstractC6405j.m14278f(key, "key");
        this.coreImpl.setExtraDataString(key, value);
    }

    public final void setUndoLimit(int i11) {
        this.coreImpl.setUndoLimit(i11);
    }

    public final void setVolatileBackgroundImage(Bitmap bitmap) {
        this.coreImpl.setVolatileBackgroundImage(bitmap);
    }

    public final SpenHistoryUpdateInfo[] undo() {
        return toHistoryUpdateInfoArray(this.coreImpl.undo());
    }

    public final SpenHistoryUpdateInfo[] undoAll() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.undoAll());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final void ungroupObject(SpenObjectBase group, boolean selectAfterUngroup) {
        AbstractC6405j.m14278f(group, "group");
        this.coreImpl.ungroupObject(group.getCoreImpl(), selectAfterUngroup);
    }

    public final void selectObject(List<? extends SpenObjectBase> objectList) {
        ArrayList<ISpenObjectBase> arrayList;
        ISpenPageDoc iSpenPageDoc = this.coreImpl;
        if (objectList != null) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
            Iterator<T> it = objectList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SpenObjectBase) it.next()).getCoreImpl());
            }
            arrayList = new ArrayList<>(arrayList2);
        } else {
            arrayList = null;
        }
        iSpenPageDoc.selectObject(arrayList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenPageDoc(Object rawPageDoc) {
        AbstractC6405j.m14278f(rawPageDoc, "rawPageDoc");
        SpenPageDoc spenPageDocCreateSpenPageDoc = SpenLoader.INSTANCE.createSpenPageDoc(rawPageDoc);
        AbstractC6405j.m14275c(spenPageDocCreateSpenPageDoc);
        this(spenPageDocCreateSpenPageDoc.coreImpl);
    }

    public final boolean copyNAppendObject(List<? extends SpenObjectBase> objectList) {
        AbstractC6405j.m14278f(objectList, "objectList");
        return copyNAppendObject(new ArrayList<>(objectList));
    }

    public final ArrayList<SpenObjectBase> getObjectList(int findType) {
        ArrayList<ISpenObjectBase> objectList = this.coreImpl.getObjectList(findType);
        if (objectList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectList, 10));
        Iterator<T> it = objectList.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.wrap((ISpenObjectBase) it.next()));
        }
        return new ArrayList<>(arrayList);
    }
}
