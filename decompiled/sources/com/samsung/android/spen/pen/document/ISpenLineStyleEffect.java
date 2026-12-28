package com.samsung.android.spen.pen.document;

import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0011\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "", IParameterKey.SRC_WIDTH, "", "getWidth", "()F", "setWidth", "(F)V", "capType", "", "getCapType", "()I", "setCapType", "(I)V", "joinType", "getJoinType", "setJoinType", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenLineStyleEffect {
    int getCapType();

    int getJoinType();

    Object getRawObject();

    float getWidth();

    void setCapType(int i11);

    void setJoinType(int i11);

    void setWidth(float f11);
}
