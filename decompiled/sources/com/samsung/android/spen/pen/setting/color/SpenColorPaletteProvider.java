package com.samsung.android.spen.pen.setting.color;

import android.content.pm.PackageManager;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/color/SpenColorPaletteProvider;", "", "<init>", "()V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/color/ICoreSpenColorPaletteProvider;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "getSupportedCount", "", "getSupportedIds", "", "getValidIds", "ids", "isValidId", "", "id", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenColorPaletteProvider {
    private final ICoreSpenColorPaletteProvider coreImpl;

    public SpenColorPaletteProvider() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenColorPaletteProvider iCoreSpenColorPaletteProviderCreateSpenColorPaletteProvider = SpenLoader.INSTANCE.createSpenColorPaletteProvider();
        if (iCoreSpenColorPaletteProviderCreateSpenColorPaletteProvider == null) {
            throw new IllegalStateException("SpenColorPaletteProvider core is not available");
        }
        this.coreImpl = iCoreSpenColorPaletteProviderCreateSpenColorPaletteProvider;
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final int getSupportedCount() {
        return this.coreImpl.getSupportedCount();
    }

    public final List<Integer> getSupportedIds() {
        return this.coreImpl.getSupportedIds();
    }

    public final List<Integer> getValidIds(List<Integer> ids) {
        AbstractC6405j.m14278f(ids, "ids");
        return this.coreImpl.getValidIds(ids);
    }

    public final boolean isValidId(int id2) {
        return this.coreImpl.isValidId(id2);
    }
}
