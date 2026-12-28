package com.samsung.android.spen.pen.setting;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\b\u0010\u000e\u001a\u00020\u0001H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\u0006X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "", "setSwatchList", "", "swatchList", "", "", "getSwatchList", "()Ljava/util/List;", "maxSelectCount", "getMaxSelectCount", "()I", "setMaxSelectCount", "(I)V", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenColorSettingInfo {
    int getMaxSelectCount();

    Object getRawObject();

    List<Integer> getSwatchList();

    void setMaxSelectCount(int i11);

    boolean setSwatchList(List<Integer> swatchList);
}
