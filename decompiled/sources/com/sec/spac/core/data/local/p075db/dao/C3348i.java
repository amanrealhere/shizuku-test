package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.KeyModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3348i implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18883a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ KeyDao_Impl f18884b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ KeyModel f18885c;

    public /* synthetic */ C3348i(KeyDao_Impl keyDao_Impl, KeyModel keyModel, int i11) {
        this.f18883a = i11;
        this.f18884b = keyDao_Impl;
        this.f18885c = keyModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18883a) {
            case 0:
                return this.f18884b.lambda$delete$2(this.f18885c, (SQLiteConnection) obj);
            case 1:
                return this.f18884b.lambda$update$3(this.f18885c, (SQLiteConnection) obj);
            default:
                return this.f18884b.lambda$insert$0(this.f18885c, (SQLiteConnection) obj);
        }
    }
}
