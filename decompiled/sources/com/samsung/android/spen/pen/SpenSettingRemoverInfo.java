package com.samsung.android.spen.pen;

import android.content.pm.PackageManager;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\n\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u000bJ\u0006\u0010!\u001a\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "<init>", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "setCoreImpl$SPenApi_release", "ensureCoreImpl", "ensureCoreImpl$SPenApi_release", "value", "", "type", "getType", "()I", "setType", "(I)V", "", CaptureRoutineContract.Tool.PARAM_SIZE, "getSize", "()F", "setSize", "(F)V", "target", "getTarget", "setTarget", "", "isRemoveShapeEnabled", "()Z", "setRemoveShapeEnabled", "(Z)V", "unwrap", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenSettingRemoverInfo {
    public static final int CUTTER_TARGET_ALL = 0;
    public static final int CUTTER_TARGET_HIGHLIGHTER = 2;
    public static final int CUTTER_TARGET_STROKE = 1;
    public static final int CUTTER_TARGET_TAPE = 4;
    public static final int CUTTER_TYPE_CUT = 0;
    public static final int CUTTER_TYPE_REMOVE = 1;
    private ICoreSpenSettingRemoverInfo coreImpl;

    public SpenSettingRemoverInfo(ICoreSpenSettingRemoverInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final ICoreSpenSettingRemoverInfo ensureCoreImpl$SPenApi_release() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfo = this.coreImpl;
        if (!(iCoreSpenSettingRemoverInfo instanceof LocalSpenSettingRemoverInfoImpl)) {
            return iCoreSpenSettingRemoverInfo;
        }
        ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo = SpenLoader.INSTANCE.createSpenSettingRemoverInfo();
        if (iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo == null) {
            return this.coreImpl;
        }
        iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo.setType(this.coreImpl.getType());
        iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo.setSize(this.coreImpl.getSize());
        iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo.setTarget(this.coreImpl.getTarget());
        iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo.setRemoveShapeEnabled(this.coreImpl.getIsRemoveShapeEnabled());
        this.coreImpl = iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo;
        return iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenSettingRemoverInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final float getSize() {
        return this.coreImpl.getSize();
    }

    public final int getTarget() {
        return this.coreImpl.getTarget();
    }

    public final int getType() {
        return this.coreImpl.getType();
    }

    public final boolean isRemoveShapeEnabled() {
        return this.coreImpl.getIsRemoveShapeEnabled();
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfo) {
        AbstractC6405j.m14278f(iCoreSpenSettingRemoverInfo, "<set-?>");
        this.coreImpl = iCoreSpenSettingRemoverInfo;
    }

    public final void setRemoveShapeEnabled(boolean z9) {
        this.coreImpl.setRemoveShapeEnabled(z9);
    }

    public final void setSize(float f11) {
        this.coreImpl.setSize(f11);
    }

    public final void setTarget(int i11) {
        this.coreImpl.setTarget(i11);
    }

    public final void setType(int i11) {
        this.coreImpl.setType(i11);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenSettingRemoverInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingRemoverInfo iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo = SpenLoader.INSTANCE.createSpenSettingRemoverInfo();
        this(iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo == null ? new LocalSpenSettingRemoverInfoImpl() : iCoreSpenSettingRemoverInfoCreateSpenSettingRemoverInfo);
    }
}
