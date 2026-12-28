package com.samsung.android.spen.pen.setting.pencommon;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo;
import com.samsung.android.spen.pen.setting.LocalSpenColorSettingInfoImpl;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\n\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u000bJ\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/pencommon/SpenColorSettingInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "<init>", "(Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "setCoreImpl$SPenApi_release", "ensureCoreImpl", "ensureCoreImpl$SPenApi_release", "setSwatchList", "", "swatchList", "", "", "getSwatchList", "()Ljava/util/List;", "value", "maxSelectCount", "getMaxSelectCount", "()I", "setMaxSelectCount", "(I)V", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenColorSettingInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ICoreSpenColorSettingInfo coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/pencommon/SpenColorSettingInfo$Companion;", "", "<init>", "()V", "createInitialCoreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ICoreSpenColorSettingInfo createInitialCoreImpl() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
            try {
                ICoreSpenColorSettingInfo iCoreSpenColorSettingInfoCreateSpenColorSettingInfo = SpenLoader.INSTANCE.createSpenColorSettingInfo();
                return iCoreSpenColorSettingInfoCreateSpenColorSettingInfo == null ? new LocalSpenColorSettingInfoImpl() : iCoreSpenColorSettingInfoCreateSpenColorSettingInfo;
            } catch (IllegalStateException unused) {
                return new LocalSpenColorSettingInfoImpl();
            }
        }

        private Companion() {
        }
    }

    public SpenColorSettingInfo(ICoreSpenColorSettingInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final ICoreSpenColorSettingInfo ensureCoreImpl$SPenApi_release() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenColorSettingInfo iCoreSpenColorSettingInfoCreateSpenColorSettingInfo;
        ICoreSpenColorSettingInfo iCoreSpenColorSettingInfo = this.coreImpl;
        if (!(iCoreSpenColorSettingInfo instanceof LocalSpenColorSettingInfoImpl)) {
            return iCoreSpenColorSettingInfo;
        }
        AbstractC6405j.m14276d(iCoreSpenColorSettingInfo, "null cannot be cast to non-null type com.samsung.android.spen.pen.setting.LocalSpenColorSettingInfoImpl");
        LocalSpenColorSettingInfoImpl localSpenColorSettingInfoImpl = (LocalSpenColorSettingInfoImpl) iCoreSpenColorSettingInfo;
        try {
            iCoreSpenColorSettingInfoCreateSpenColorSettingInfo = SpenLoader.INSTANCE.createSpenColorSettingInfo();
        } catch (IllegalStateException unused) {
            iCoreSpenColorSettingInfoCreateSpenColorSettingInfo = null;
        }
        if (iCoreSpenColorSettingInfoCreateSpenColorSettingInfo == null) {
            return this.coreImpl;
        }
        localSpenColorSettingInfoImpl.copyTo(iCoreSpenColorSettingInfoCreateSpenColorSettingInfo);
        this.coreImpl = iCoreSpenColorSettingInfoCreateSpenColorSettingInfo;
        return iCoreSpenColorSettingInfoCreateSpenColorSettingInfo;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenColorSettingInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final int getMaxSelectCount() {
        return this.coreImpl.getMaxSelectCount();
    }

    public final List<Integer> getSwatchList() {
        return this.coreImpl.getSwatchList();
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenColorSettingInfo iCoreSpenColorSettingInfo) {
        AbstractC6405j.m14278f(iCoreSpenColorSettingInfo, "<set-?>");
        this.coreImpl = iCoreSpenColorSettingInfo;
    }

    public final void setMaxSelectCount(int i11) {
        this.coreImpl.setMaxSelectCount(i11);
    }

    public final boolean setSwatchList(List<Integer> swatchList) {
        return this.coreImpl.setSwatchList(swatchList);
    }

    public SpenColorSettingInfo() {
        this(INSTANCE.createInitialCoreImpl());
    }
}
