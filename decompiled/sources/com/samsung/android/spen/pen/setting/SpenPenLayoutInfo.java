package com.samsung.android.spen.pen.setting;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B1\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\rB!\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R$\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R4\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00072\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenPenLayoutInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "<init>", "(Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;)V", "paletteList", "", "", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "supportEyedropper", "", "(Ljava/util/List;Ljava/util/List;Z)V", "(Ljava/util/List;Z)V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "setCoreImpl$SPenApi_release", "ensureCoreImpl", "ensureCoreImpl$SPenApi_release", "value", "supportFixedOpacity", "getSupportFixedOpacity", "()Z", "setSupportFixedOpacity", "(Z)V", "", "customizedPenList", "getCustomizedPenList", "()Ljava/util/List;", "setCustomizedPenList", "(Ljava/util/List;)V", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPenLayoutInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ICoreSpenPenLayoutInfo coreImpl;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenPenLayoutInfo$Companion;", "", "<init>", "()V", "createInitialCoreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "paletteList", "", "", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "supportEyedropper", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ICoreSpenPenLayoutInfo createInitialCoreImpl(List<Integer> paletteList, List<SpenHSVColor> recentList, boolean supportEyedropper) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
            try {
                ICoreSpenPenLayoutInfo iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo = SpenLoader.INSTANCE.createSpenPenLayoutInfo(paletteList, recentList, supportEyedropper);
                return iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo == null ? new LocalSpenPenLayoutInfoImpl(paletteList, recentList, supportEyedropper) : iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo;
            } catch (IllegalStateException unused) {
                return new LocalSpenPenLayoutInfoImpl(paletteList, recentList, supportEyedropper);
            }
        }

        private Companion() {
        }
    }

    public SpenPenLayoutInfo(ICoreSpenPenLayoutInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final ICoreSpenPenLayoutInfo ensureCoreImpl$SPenApi_release() {
        ICoreSpenPenLayoutInfo iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo;
        ICoreSpenPenLayoutInfo iCoreSpenPenLayoutInfo = this.coreImpl;
        if (!(iCoreSpenPenLayoutInfo instanceof LocalSpenPenLayoutInfoImpl)) {
            return iCoreSpenPenLayoutInfo;
        }
        AbstractC6405j.m14276d(iCoreSpenPenLayoutInfo, "null cannot be cast to non-null type com.samsung.android.spen.pen.setting.LocalSpenPenLayoutInfoImpl");
        LocalSpenPenLayoutInfoImpl localSpenPenLayoutInfoImpl = (LocalSpenPenLayoutInfoImpl) iCoreSpenPenLayoutInfo;
        try {
            iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo = SpenLoader.INSTANCE.createSpenPenLayoutInfo(localSpenPenLayoutInfoImpl.getInitialPaletteList(), localSpenPenLayoutInfoImpl.getInitialRecentList(), localSpenPenLayoutInfoImpl.getSupportEyedropper());
        } catch (IllegalStateException unused) {
            iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo = null;
        }
        if (iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo == null) {
            return this.coreImpl;
        }
        localSpenPenLayoutInfoImpl.copyTo(iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo);
        this.coreImpl = iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo;
        return iCoreSpenPenLayoutInfoCreateSpenPenLayoutInfo;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenPenLayoutInfo getCoreImpl() {
        return this.coreImpl;
    }

    public final List<String> getCustomizedPenList() {
        return this.coreImpl.getCustomizedPenList();
    }

    public final boolean getSupportFixedOpacity() {
        return this.coreImpl.getSupportFixedOpacity();
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenPenLayoutInfo iCoreSpenPenLayoutInfo) {
        AbstractC6405j.m14278f(iCoreSpenPenLayoutInfo, "<set-?>");
        this.coreImpl = iCoreSpenPenLayoutInfo;
    }

    public final void setCustomizedPenList(List<String> list) {
        this.coreImpl.setCustomizedPenList(list);
    }

    public final void setSupportFixedOpacity(boolean z9) {
        this.coreImpl.setSupportFixedOpacity(z9);
    }

    public /* synthetic */ SpenPenLayoutInfo(List list, List list2, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i11 & 4) != 0 ? true : z9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenPenLayoutInfo(List<Integer> paletteList, List<SpenHSVColor> list, boolean z9) {
        this(INSTANCE.createInitialCoreImpl(paletteList, list, z9));
        AbstractC6405j.m14278f(paletteList, "paletteList");
    }

    public /* synthetic */ SpenPenLayoutInfo(List list, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? true : z9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenPenLayoutInfo(List<Integer> paletteList, boolean z9) {
        this(paletteList, null, z9);
        AbstractC6405j.m14278f(paletteList, "paletteList");
    }
}
