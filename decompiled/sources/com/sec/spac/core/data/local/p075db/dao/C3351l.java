package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.l */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3351l implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LTTDao_Impl f18893b;

    public /* synthetic */ C3351l(LTTDao_Impl lTTDao_Impl, int i11) {
        this.f18892a = i11;
        this.f18893b = lTTDao_Impl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18892a;
        LTTDao_Impl lTTDao_Impl = this.f18893b;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        switch (i11) {
            case 0:
                return lTTDao_Impl.lambda$getNewestInternal$7(sQLiteConnection);
            case 1:
                return lTTDao_Impl.lambda$getFirstFlow$8(sQLiteConnection);
            case 2:
                return lTTDao_Impl.lambda$getAllInternal$5(sQLiteConnection);
            default:
                return lTTDao_Impl.lambda$getFirstInternal$6(sQLiteConnection);
        }
    }
}
