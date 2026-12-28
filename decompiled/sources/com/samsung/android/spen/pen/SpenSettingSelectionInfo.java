package com.samsung.android.spen.pen;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\n\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingSelectionInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "<init>", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "setCoreImpl$SPenApi_release", "ensureCoreImpl", "ensureCoreImpl$SPenApi_release", "value", "", "type", "getType", "()I", "setType", "(I)V", "typeFilter", "getTypeFilter", "setTypeFilter", "", "includePartiallySelected", "getIncludePartiallySelected", "()Z", "setIncludePartiallySelected", "(Z)V", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenSettingSelectionInfo {
    public static final int FIND_TYPE_ALL = 2097151;
    public static final int FIND_TYPE_CONTAINER = 8;
    public static final int FIND_TYPE_DUMMY_STROKE = 256;
    public static final int FIND_TYPE_FORMULA = 1024;
    public static final int FIND_TYPE_IMAGE = 4;
    public static final int FIND_TYPE_LINE = 128;
    public static final int FIND_TYPE_LINK = 65536;
    public static final int FIND_TYPE_MATH = 1048576;
    public static final int FIND_TYPE_PAINTING = 8192;
    public static final int FIND_TYPE_PLOT = 524288;
    public static final int FIND_TYPE_SHAPE = 64;
    public static final int FIND_TYPE_SHAPE_BASE = 32;
    public static final int FIND_TYPE_STROKE = 1;
    public static final int FIND_TYPE_STROKE_BOX = 16;
    public static final int FIND_TYPE_STROKE_BRUSH = 131072;
    public static final int FIND_TYPE_STROKE_DEV_VERSION = 16384;
    public static final int FIND_TYPE_TABLE = 2048;
    public static final int FIND_TYPE_TEXT_BOX = 2;
    public static final int FIND_TYPE_UNKNOWN = 262144;
    public static final int FIND_TYPE_VIDEO = 32768;
    public static final int FIND_TYPE_VOICE = 512;
    public static final int FIND_TYPE_WEB = 4096;
    public static final int TYPE_CIRCLE = 2;
    public static final int TYPE_LASSO = 0;
    public static final int TYPE_MAGIC_WAND = 3;
    public static final int TYPE_OBJECT = 4;
    public static final int TYPE_RECT = 1;
    private ICoreSpenSettingSelectionInfo coreImpl;

    public SpenSettingSelectionInfo(ICoreSpenSettingSelectionInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final ICoreSpenSettingSelectionInfo ensureCoreImpl$SPenApi_release() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfo = this.coreImpl;
        if (!(iCoreSpenSettingSelectionInfo instanceof LocalSpenSettingSelectionInfoImpl)) {
            return iCoreSpenSettingSelectionInfo;
        }
        ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo = SpenLoader.INSTANCE.createSpenSettingSelectionInfo();
        if (iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo == null) {
            return this.coreImpl;
        }
        iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo.setType(this.coreImpl.getType());
        iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo.setTypeFilter(this.coreImpl.getTypeFilter());
        iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo.setIncludePartiallySelected(this.coreImpl.getIncludePartiallySelected());
        this.coreImpl = iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo;
        return iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenSettingSelectionInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final boolean getIncludePartiallySelected() {
        return this.coreImpl.getIncludePartiallySelected();
    }

    public final int getType() {
        return this.coreImpl.getType();
    }

    public final int getTypeFilter() {
        return this.coreImpl.getTypeFilter();
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfo) {
        AbstractC6405j.m14278f(iCoreSpenSettingSelectionInfo, "<set-?>");
        this.coreImpl = iCoreSpenSettingSelectionInfo;
    }

    public final void setIncludePartiallySelected(boolean z9) {
        this.coreImpl.setIncludePartiallySelected(z9);
    }

    public final void setType(int i11) {
        this.coreImpl.setType(i11);
    }

    public final void setTypeFilter(int i11) {
        this.coreImpl.setTypeFilter(i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenSettingSelectionInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo = SpenLoader.INSTANCE.createSpenSettingSelectionInfo();
        this(iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo == null ? new LocalSpenSettingSelectionInfoImpl() : iCoreSpenSettingSelectionInfoCreateSpenSettingSelectionInfo);
    }
}
