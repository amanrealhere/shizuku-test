package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3344e implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AttestationDao_Impl f18868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18869c;

    public /* synthetic */ C3344e(AttestationDao_Impl attestationDao_Impl, List list, int i11) {
        this.f18867a = i11;
        this.f18868b = attestationDao_Impl;
        this.f18869c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18867a) {
            case 0:
                return this.f18868b.lambda$insertAll$1(this.f18869c, (SQLiteConnection) obj);
            default:
                return this.f18868b.lambda$updateAll$4(this.f18869c, (SQLiteConnection) obj);
        }
    }
}
