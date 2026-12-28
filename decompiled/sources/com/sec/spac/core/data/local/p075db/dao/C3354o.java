package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.o */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3354o implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18899a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ OTTDao_Impl f18900b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f18901c;

    public /* synthetic */ C3354o(OTTDao_Impl oTTDao_Impl, long j11, int i11) {
        this.f18899a = i11;
        this.f18900b = oTTDao_Impl;
        this.f18901c = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18899a) {
            case 0:
                return this.f18900b.lambda$getByIdInternal$6(this.f18901c, (SQLiteConnection) obj);
            default:
                return this.f18900b.lambda$getFirstForLttInternal$8(this.f18901c, (SQLiteConnection) obj);
        }
    }
}
