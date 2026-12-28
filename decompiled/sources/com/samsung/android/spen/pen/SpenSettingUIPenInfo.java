package com.samsung.android.spen.pen;

import android.content.pm.PackageManager;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "uiCoreImpl", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "<init>", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;)V", "()V", TextConst.KEY_PARAM_SOURCE, "(Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;)V", "getUiCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "setUiCoreImpl$SPenApi_release", "ensureUiCoreImpl", "ensureUiCoreImpl$SPenApi_release", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingUIPenInfo extends SpenSettingPenInfo {
    private ICoreSpenSettingUIPenInfo uiCoreImpl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingUIPenInfo(ICoreSpenSettingUIPenInfo uiCoreImpl) {
        super(uiCoreImpl);
        AbstractC6405j.m14278f(uiCoreImpl, "uiCoreImpl");
        this.uiCoreImpl = uiCoreImpl;
    }

    public final ICoreSpenSettingUIPenInfo ensureUiCoreImpl$SPenApi_release() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingUIPenInfo iCoreSpenSettingUIPenInfo = this.uiCoreImpl;
        if (!(iCoreSpenSettingUIPenInfo instanceof LocalSpenSettingUIPenInfoImpl)) {
            return iCoreSpenSettingUIPenInfo;
        }
        ICoreSpenSettingUIPenInfo iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo = SpenLoader.INSTANCE.createSpenSettingUIPenInfo();
        if (iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo == null) {
            return this.uiCoreImpl;
        }
        SpenSettingPenInfoKt.copyFrom(iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo, this.uiCoreImpl);
        this.uiCoreImpl = iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo;
        setCoreImpl$SPenApi_release(iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo);
        return iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo;
    }

    /* JADX INFO: renamed from: getUiCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenSettingUIPenInfo getUiCoreImpl() {
        return this.uiCoreImpl;
    }

    public final void setUiCoreImpl$SPenApi_release(ICoreSpenSettingUIPenInfo iCoreSpenSettingUIPenInfo) {
        AbstractC6405j.m14278f(iCoreSpenSettingUIPenInfo, "<set-?>");
        this.uiCoreImpl = iCoreSpenSettingUIPenInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenSettingUIPenInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingUIPenInfo iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo = SpenLoader.INSTANCE.createSpenSettingUIPenInfo();
        this(iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo == null ? new LocalSpenSettingUIPenInfoImpl() : iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenSettingUIPenInfo(SpenSettingUIPenInfo source) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(source, "source");
        ICoreSpenSettingUIPenInfo iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo = SpenLoader.INSTANCE.createSpenSettingUIPenInfo();
        this(iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo == null ? new LocalSpenSettingUIPenInfoImpl() : iCoreSpenSettingUIPenInfoCreateSpenSettingUIPenInfo);
        SpenSettingPenInfoKt.copyFrom(this.uiCoreImpl, source.ensureUiCoreImpl$SPenApi_release());
        setCoreImpl$SPenApi_release(this.uiCoreImpl);
    }
}
