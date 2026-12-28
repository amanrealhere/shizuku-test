package com.samsung.android.spen.pen;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/spen/pen/LocalSpenSettingSelectionInfoImpl;", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "<init>", "()V", "type", "", "getType", "()I", "setType", "(I)V", "typeFilter", "getTypeFilter", "setTypeFilter", "includePartiallySelected", "", "getIncludePartiallySelected", "()Z", "setIncludePartiallySelected", "(Z)V", "getRawObject", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LocalSpenSettingSelectionInfoImpl implements ICoreSpenSettingSelectionInfo {
    private boolean includePartiallySelected;
    private int type;
    private int typeFilter = SpenSettingSelectionInfo.FIND_TYPE_ALL;

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public boolean getIncludePartiallySelected() {
        return this.includePartiallySelected;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public Object getRawObject() {
        return this;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public int getType() {
        return this.type;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public int getTypeFilter() {
        return this.typeFilter;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public void setIncludePartiallySelected(boolean z9) {
        this.includePartiallySelected = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public void setType(int i11) {
        this.type = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
    public void setTypeFilter(int i11) {
        this.typeFilter = i11;
    }
}
