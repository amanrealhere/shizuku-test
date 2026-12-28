package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.q */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3356q implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18905a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OTTDao_Impl f18906b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f18907c;

    public /* synthetic */ C3356q(OTTDao_Impl oTTDao_Impl, List list, int i11) {
        this.f18905a = i11;
        this.f18906b = oTTDao_Impl;
        this.f18907c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18905a) {
            case 0:
                return this.f18906b.lambda$updateAll$4(this.f18907c, (SQLiteConnection) obj);
            default:
                return this.f18906b.lambda$insertAll$1(this.f18907c, (SQLiteConnection) obj);
        }
    }
}
