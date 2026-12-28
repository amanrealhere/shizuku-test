package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3338a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18846a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AttestationDao_Impl f18847b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AttestationModel f18848c;

    public /* synthetic */ C3338a(AttestationDao_Impl attestationDao_Impl, AttestationModel attestationModel, int i11) {
        this.f18846a = i11;
        this.f18847b = attestationDao_Impl;
        this.f18848c = attestationModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18846a) {
            case 0:
                return this.f18847b.lambda$update$3(this.f18848c, (SQLiteConnection) obj);
            case 1:
                return this.f18847b.lambda$delete$2(this.f18848c, (SQLiteConnection) obj);
            default:
                return this.f18847b.lambda$insert$0(this.f18848c, (SQLiteConnection) obj);
        }
    }
}
