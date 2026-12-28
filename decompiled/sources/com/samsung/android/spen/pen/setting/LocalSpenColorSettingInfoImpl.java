package com.samsung.android.spen.pen.setting;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/LocalSpenColorSettingInfoImpl;", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "<init>", "()V", "cachedSwatchList", "", "", "setSwatchList", "", "swatchList", "maxSelectCount", "getMaxSelectCount", "()I", "setMaxSelectCount", "(I)V", "getSwatchList", "()Ljava/util/List;", "getRawObject", "", "copyTo", "", "target", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LocalSpenColorSettingInfoImpl implements ICoreSpenColorSettingInfo {
    private List<Integer> cachedSwatchList;
    private int maxSelectCount;

    public final void copyTo(ICoreSpenColorSettingInfo target) {
        AbstractC6405j.m14278f(target, "target");
        List<Integer> list = this.cachedSwatchList;
        target.setSwatchList(list != null ? AbstractC7332o.m15762v0(list) : null);
        target.setMaxSelectCount(getMaxSelectCount());
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo
    public int getMaxSelectCount() {
        return this.maxSelectCount;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo
    public Object getRawObject() {
        return this;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo
    public List<Integer> getSwatchList() {
        List<Integer> list = this.cachedSwatchList;
        return list != null ? AbstractC7332o.m15762v0(list) : C7339v.f30921a;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo
    public void setMaxSelectCount(int i11) {
        this.maxSelectCount = i11;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo
    public boolean setSwatchList(List<Integer> swatchList) {
        this.cachedSwatchList = swatchList != null ? AbstractC7332o.m15762v0(swatchList) : null;
        return true;
    }
}
