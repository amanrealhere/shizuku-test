package com.samsung.android.spen.pen.setting;

import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0001J\u0006\u0010\u001f\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/LocalSpenPenLayoutInfoImpl;", "Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "paletteList", "", "", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "supportEyedropper", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "initialPaletteList", "getInitialPaletteList", "()Ljava/util/List;", "initialRecentList", "getInitialRecentList", "supportFixedOpacity", "getSupportFixedOpacity", "()Z", "setSupportFixedOpacity", "(Z)V", "customizedPenList", "", "getCustomizedPenList", "setCustomizedPenList", "(Ljava/util/List;)V", "getRawObject", "", "copyTo", "", "target", "getSupportEyedropper", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LocalSpenPenLayoutInfoImpl implements ICoreSpenPenLayoutInfo {
    private List<String> customizedPenList;
    private final List<Integer> initialPaletteList;
    private final List<SpenHSVColor> initialRecentList;
    private final boolean supportEyedropper;
    private boolean supportFixedOpacity;

    public LocalSpenPenLayoutInfoImpl(List<Integer> paletteList, List<SpenHSVColor> list, boolean z9) {
        AbstractC6405j.m14278f(paletteList, "paletteList");
        this.supportEyedropper = z9;
        this.initialPaletteList = AbstractC7332o.m15762v0(paletteList);
        this.initialRecentList = list != null ? AbstractC7332o.m15762v0(list) : null;
    }

    public final void copyTo(ICoreSpenPenLayoutInfo target) {
        AbstractC6405j.m14278f(target, "target");
        target.setSupportFixedOpacity(getSupportFixedOpacity());
        List<String> customizedPenList = getCustomizedPenList();
        target.setCustomizedPenList(customizedPenList != null ? AbstractC7332o.m15762v0(customizedPenList) : null);
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo
    public List<String> getCustomizedPenList() {
        return this.customizedPenList;
    }

    public final List<Integer> getInitialPaletteList() {
        return this.initialPaletteList;
    }

    public final List<SpenHSVColor> getInitialRecentList() {
        return this.initialRecentList;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo
    public Object getRawObject() {
        return this;
    }

    public final boolean getSupportEyedropper() {
        return this.supportEyedropper;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo
    public boolean getSupportFixedOpacity() {
        return this.supportFixedOpacity;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo
    public void setCustomizedPenList(List<String> list) {
        this.customizedPenList = list;
    }

    @Override // com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo
    public void setSupportFixedOpacity(boolean z9) {
        this.supportFixedOpacity = z9;
    }
}
