package com.samsung.android.spen.pen.document;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.exceptions.SpenUnsupportedTypeException;
import com.samsung.android.spen.pen.document.exceptions.SpenUnsupportedVersionException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u0001:\u0002BCB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0004\u0010\rB7\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0012J\u0006\u0010+\u001a\u00020,J\u000e\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u001cJ\u0010\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u000101J\u0010\u00102\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u000101J\u0011\u00103\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0002\u00106J\u0011\u00107\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0002\u00106J\u0011\u00108\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0002\u00106J\u0011\u00109\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0002\u00106J\u0010\u0010:\u001a\u00020,2\b\u0010;\u001a\u0004\u0018\u00010\fJ\r\u0010<\u001a\u00020\u0001H\u0000¢\u0006\u0002\b=J\u001f\u0010>\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001042\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010@J\u0010\u0010A\u001a\u0002052\u0006\u0010?\u001a\u00020\u0001H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR$\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR\u0011\u0010$\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001dR\u0011\u0010%\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001aR\u0013\u0010'\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006D"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPaintingDoc;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;)V", "context", "Landroid/content/Context;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "filePath", "", "(Landroid/content/Context;IILjava/lang/String;)V", "password", "mode", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;II)V", "rawPaintingDoc", "(Ljava/lang/Object;)V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "mContext", "getMContext$annotations", "()V", "layerCount", "getLayerCount", "()I", "isAllObjectsLoaded", "", "()Z", "value", "undoLimit", "getUndoLimit", "setUndoLimit", "(I)V", "isUndoable", "isRedoable", "currentLayerId", "getCurrentLayerId", "drawnRectOfAllObject", "Landroid/graphics/RectF;", "getDrawnRectOfAllObject", "()Landroid/graphics/RectF;", "clearHistory", "", "getObjectCount", "includeInvisible", "addHistoryListener", "listener", "Lcom/samsung/android/spen/pen/document/SpenPaintingDoc$HistoryListener;", "removeHistoryListener", "undoAll", "", "Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "()[Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "undo", "redoAll", "redo", "save", ServiceManagerUtil.PHOTO_EDIT_EXTRA_FILE_PATH_KEY, "unwrap", "unwrap$SPenApi_release", "toHistoryUpdateInfoArray", "raw", "(Ljava/lang/Object;)[Lcom/samsung/android/spen/pen/document/SpenHistoryUpdateInfo;", "toHistoryUpdateInfo", "HistoryListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPaintingDoc {
    public static final int MODE_READ_ONLY = 0;
    public static final int MODE_WRITABLE = 1;
    private final ISpenPaintingDoc coreImpl;
    private Context mContext;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPaintingDoc$HistoryListener;", "", "onCommit", "", "paintingDoc", "Lcom/samsung/android/spen/pen/document/SpenPaintingDoc;", "onUndoable", "undoable", "", "onRedoable", "redoable", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface HistoryListener {
        void onCommit(SpenPaintingDoc paintingDoc);

        void onRedoable(SpenPaintingDoc paintingDoc, boolean redoable);

        void onUndoable(SpenPaintingDoc paintingDoc, boolean undoable);
    }

    public SpenPaintingDoc(ISpenPaintingDoc coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    private static /* synthetic */ void getMContext$annotations() {
    }

    private final SpenHistoryUpdateInfo toHistoryUpdateInfo(Object raw) throws IllegalAccessException {
        SpenHistoryUpdateInfo spenHistoryUpdateInfo = new SpenHistoryUpdateInfo();
        Class<?> cls = raw.getClass();
        Object obj = cls.getField("updateRect").get(raw);
        spenHistoryUpdateInfo.setUpdateRect(obj instanceof RectF ? (RectF) obj : null);
        Object obj2 = cls.getField("undoFile").get(raw);
        spenHistoryUpdateInfo.setUndoFile(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = cls.getField("redoFile").get(raw);
        spenHistoryUpdateInfo.setRedoFile(obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = cls.getField("layerId").get(raw);
        Integer num = obj4 instanceof Integer ? (Integer) obj4 : null;
        spenHistoryUpdateInfo.setLayerId(num != null ? num.intValue() : 0);
        return spenHistoryUpdateInfo;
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
        this.coreImpl.addHistoryListener(listener, this);
    }

    public final void clearHistory() {
        this.coreImpl.clearHistory();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ISpenPaintingDoc getCoreImpl() {
        return this.coreImpl;
    }

    public final int getCurrentLayerId() {
        return this.coreImpl.getCurrentLayerId();
    }

    public final RectF getDrawnRectOfAllObject() {
        return this.coreImpl.getDrawnRectOfAllObject();
    }

    public final int getLayerCount() {
        return this.coreImpl.getLayerCount();
    }

    public final int getObjectCount(boolean includeInvisible) {
        return this.coreImpl.getObjectCount(includeInvisible);
    }

    public final int getUndoLimit() {
        return this.coreImpl.getUndoLimit();
    }

    public final boolean isAllObjectsLoaded() {
        return this.coreImpl.isAllObjectsLoaded();
    }

    public final boolean isRedoable() {
        return this.coreImpl.isRedoable();
    }

    public final boolean isUndoable() {
        return this.coreImpl.isUndoable();
    }

    public final SpenHistoryUpdateInfo[] redo() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.redo());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final SpenHistoryUpdateInfo[] redoAll() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.redoAll());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final void removeHistoryListener(HistoryListener listener) {
        this.coreImpl.removeHistoryListener(listener);
    }

    public final void save(String filepath) throws IOException {
        this.coreImpl.save(filepath);
    }

    public final void setUndoLimit(int i11) {
        this.coreImpl.setUndoLimit(i11);
    }

    public final SpenHistoryUpdateInfo[] undo() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.undo());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final SpenHistoryUpdateInfo[] undoAll() {
        SpenHistoryUpdateInfo[] historyUpdateInfoArray = toHistoryUpdateInfoArray(this.coreImpl.undoAll());
        return historyUpdateInfoArray == null ? new SpenHistoryUpdateInfo[0] : historyUpdateInfoArray;
    }

    public final Object unwrap$SPenApi_release() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenPaintingDoc(Context context, int i11, int i12, String str) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException {
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ISpenPaintingDoc iSpenPaintingDocCreateSpenPaintingDoc = spenLoader.createSpenPaintingDoc(context, i11, i12, str);
        if (iSpenPaintingDocCreateSpenPaintingDoc != null) {
            this(iSpenPaintingDocCreateSpenPaintingDoc);
            this.mContext = context;
            return;
        }
        throw new IllegalStateException("SpenPaintingDoc core is not available");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenPaintingDoc(Context context, String str, String str2, int i11, int i12) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ISpenPaintingDoc iSpenPaintingDocCreateSpenPaintingDoc = spenLoader.createSpenPaintingDoc(context, str, str2, i11, i12);
        if (iSpenPaintingDocCreateSpenPaintingDoc != null) {
            this(iSpenPaintingDocCreateSpenPaintingDoc);
            this.mContext = context;
            return;
        }
        throw new IllegalStateException("SpenPaintingDoc core is not available");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenPaintingDoc(Object rawPaintingDoc) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(rawPaintingDoc, "rawPaintingDoc");
        ISpenPaintingDoc iSpenPaintingDocCreateSpenPaintingDoc = SpenLoader.INSTANCE.createSpenPaintingDoc(rawPaintingDoc);
        if (iSpenPaintingDocCreateSpenPaintingDoc != null) {
            this(iSpenPaintingDocCreateSpenPaintingDoc);
            return;
        }
        throw new IllegalStateException("SpenPaintingDoc core is not available");
    }
}
