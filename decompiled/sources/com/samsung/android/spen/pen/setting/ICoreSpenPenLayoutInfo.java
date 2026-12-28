package com.samsung.android.spen.pen.setting;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u000f\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "", "supportFixedOpacity", "", "getSupportFixedOpacity", "()Z", "setSupportFixedOpacity", "(Z)V", "customizedPenList", "", "", "getCustomizedPenList", "()Ljava/util/List;", "setCustomizedPenList", "(Ljava/util/List;)V", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenPenLayoutInfo {
    List<String> getCustomizedPenList();

    Object getRawObject();

    boolean getSupportFixedOpacity();

    void setCustomizedPenList(List<String> list);

    void setSupportFixedOpacity(boolean z9);
}
