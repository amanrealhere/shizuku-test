package com.samsung.android.imagetranslation.util;

import java.util.function.BinaryOperator;

/* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2762b implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
    }
}
