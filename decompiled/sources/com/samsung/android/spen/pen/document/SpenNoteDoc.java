package com.samsung.android.spen.pen.document;

import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.exceptions.SpenAlreadyClosedException;
import com.samsung.android.spen.pen.document.exceptions.SpenUnsupportedTypeException;
import com.samsung.android.spen.pen.document.exceptions.SpenUnsupportedVersionException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 A2\u00020\u0001:\u0001AB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rB1\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u0014B)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u0017B3\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u0019B3\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u001aB1\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u001cB;\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u001dJ\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\tJ\b\u0010-\u001a\u0004\u0018\u00010+J\u0018\u0010-\u001a\u0004\u0018\u00010+2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010-\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u00100\u001a\u00020\tJ\u0016\u00101\u001a\u0002022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u000fJ\u000e\u00104\u001a\u0002022\u0006\u0010,\u001a\u00020\tJ\u0010\u00105\u001a\u0004\u0018\u00010\u00122\u0006\u0010,\u001a\u00020\tJ\u000e\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0012J\u000e\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0012J\u0018\u0010:\u001a\u0002022\u0006\u00109\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010\u0012J\u0006\u0010<\u001a\u000202J\u0006\u0010=\u001a\u000202J\u001a\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020\u000f2\b\b\u0002\u0010?\u001a\u00020\u000fH\u0007J\u0006\u0010@\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b(\u0010\"R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\"¨\u0006B"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenNoteDoc;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;)V", "context", "Landroid/content/Context;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "(Landroid/content/Context;II)V", IParameterKey.SRC_ORIENT, "(Landroid/content/Context;III)V", "isSaveHistory", "", "(Landroid/content/Context;IIIZ)V", "filePath", "", "mode", "(Landroid/content/Context;Ljava/lang/String;II)V", "rotation", "", "(Landroid/content/Context;Ljava/lang/String;DI)V", "password", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;II)V", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;DI)V", "discardUnsavedData", "(Landroid/content/Context;Ljava/lang/String;IIZ)V", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIZ)V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;", "pageCount", "getPageCount", "()I", "isChanged", "()Z", "id", "getId", "()Ljava/lang/String;", "getWidth", "getHeight", "getPage", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "pageIndex", "appendPage", "backgroundColor", "backgroundImagePath", "backgroundImageMode", "save", "", "compatibleMode", "removePage", "getPageIdByIndex", "getPageIndexById", "pageId", "getExtraDataString", "key", "setExtraDataString", "value", "discard", ExtensionConst.VALUE_SCS_OP_CLOSE, "removeCache", "updateCacheState", "unwrap", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenNoteDoc {
    public static final int MODE_READ_ONLY = 0;
    public static final int MODE_WRITABLE = 1;
    public static final int ORIENTATION_LANDSCAPE = 0;
    public static final int ORIENTATION_PORTRAIT = 1;
    private final ISpenNoteDoc coreImpl;

    public SpenNoteDoc(ISpenNoteDoc coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public static /* synthetic */ void close$default(SpenNoteDoc spenNoteDoc, boolean z9, boolean z11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        spenNoteDoc.close(z9, z11);
    }

    public final SpenPageDoc appendPage() {
        ISpenPageDoc iSpenPageDocAppendPage = this.coreImpl.appendPage();
        if (iSpenPageDocAppendPage != null) {
            return new SpenPageDoc(iSpenPageDocAppendPage);
        }
        return null;
    }

    public final void close(boolean z9) throws IOException {
        close$default(this, z9, false, 2, null);
    }

    public final void discard() throws IOException {
        this.coreImpl.discard();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ISpenNoteDoc getCoreImpl() {
        return this.coreImpl;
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

    public final SpenPageDoc getPage(int pageIndex) {
        return new SpenPageDoc(this.coreImpl.getPage(pageIndex));
    }

    public final int getPageCount() {
        return this.coreImpl.getPageCount();
    }

    public final String getPageIdByIndex(int pageIndex) {
        return this.coreImpl.getPageIdByIndex(pageIndex);
    }

    public final int getPageIndexById(String pageId) {
        AbstractC6405j.m14278f(pageId, "pageId");
        return this.coreImpl.getPageIndexById(pageId);
    }

    public final int getWidth() {
        return this.coreImpl.getWidth();
    }

    public final boolean isChanged() {
        return this.coreImpl.isChanged();
    }

    public final void removePage(int pageIndex) {
        this.coreImpl.removePage(pageIndex);
    }

    public final void save(String filePath, boolean compatibleMode) throws IOException {
        AbstractC6405j.m14278f(filePath, "filePath");
        this.coreImpl.save(filePath, compatibleMode);
    }

    public final void setExtraDataString(String key, String value) {
        AbstractC6405j.m14278f(key, "key");
        this.coreImpl.setExtraDataString(key, value);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    public final SpenPageDoc appendPage(int width, int height) {
        ISpenPageDoc iSpenPageDocAppendPage = this.coreImpl.appendPage(width, height);
        if (iSpenPageDocAppendPage != null) {
            return new SpenPageDoc(iSpenPageDocAppendPage);
        }
        return null;
    }

    public final void close() throws IOException {
        this.coreImpl.close();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, int i11, int i12) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException {
        AbstractC6405j.m14278f(context, "context");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, i11, i12);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    public final SpenPageDoc appendPage(int backgroundColor, String backgroundImagePath, int backgroundImageMode) {
        ISpenPageDoc iSpenPageDocAppendPage = this.coreImpl.appendPage(backgroundColor, backgroundImagePath, backgroundImageMode);
        if (iSpenPageDocAppendPage != null) {
            return new SpenPageDoc(iSpenPageDocAppendPage);
        }
        return null;
    }

    public final void close(boolean removeCache, boolean updateCacheState) throws IOException {
        this.coreImpl.close(removeCache, updateCacheState);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, int i11, int i12, int i13) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(context, "context");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, i11, i12, i13);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, int i11, int i12, int i13, boolean z9) throws SpenAlreadyClosedException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException {
        AbstractC6405j.m14278f(context, "context");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, i11, i12, i13, z9);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, int i11, int i12) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, i11, i12);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, double d11, int i11) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, d11, i11);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, String str, int i11, int i12) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, str, i11, i12);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, String str, double d11, int i11) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, str, d11, i11);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, int i11, int i12, boolean z9) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, i11, i12, z9);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenNoteDoc(Context context, String filePath, String str, int i11, int i12, boolean z9) throws SpenUnsupportedVersionException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, IOException, SpenUnsupportedTypeException {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenNoteDoc iSpenNoteDocCreateSpenNoteDoc = SpenLoader.INSTANCE.createSpenNoteDoc(context, filePath, str, i11, i12, z9);
        AbstractC6405j.m14275c(iSpenNoteDocCreateSpenNoteDoc);
        this(iSpenNoteDocCreateSpenNoteDoc);
    }
}
