package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3339a0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TokenValidationPolicyDao_Impl f18850b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TokenValidationPolicyModel f18851c;

    public /* synthetic */ C3339a0(TokenValidationPolicyDao_Impl tokenValidationPolicyDao_Impl, TokenValidationPolicyModel tokenValidationPolicyModel, int i11) {
        this.f18849a = i11;
        this.f18850b = tokenValidationPolicyDao_Impl;
        this.f18851c = tokenValidationPolicyModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18849a) {
            case 0:
                return this.f18850b.lambda$delete$2(this.f18851c, (SQLiteConnection) obj);
            case 1:
                return this.f18850b.lambda$update$3(this.f18851c, (SQLiteConnection) obj);
            default:
                return this.f18850b.lambda$insert$0(this.f18851c, (SQLiteConnection) obj);
        }
    }
}
