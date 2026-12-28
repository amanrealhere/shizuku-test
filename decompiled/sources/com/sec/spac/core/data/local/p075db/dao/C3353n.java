package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.n */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3353n implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OTTDao_Impl f18898b;

    public /* synthetic */ C3353n(OTTDao_Impl oTTDao_Impl, int i11) {
        this.f18897a = i11;
        this.f18898b = oTTDao_Impl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18897a;
        OTTDao_Impl oTTDao_Impl = this.f18898b;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        switch (i11) {
            case 0:
                return oTTDao_Impl.lambda$getAllInternal$5(sQLiteConnection);
            default:
                return oTTDao_Impl.lambda$getFirstInternal$7(sQLiteConnection);
        }
    }
}
