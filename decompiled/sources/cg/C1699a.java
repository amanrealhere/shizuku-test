package cg;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.infra.storage.C3409f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: cg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1699a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6724a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f6725b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f6726c;

    public /* synthetic */ C1699a(String str, String str2, int i11) {
        this.f6724a = i11;
        this.f6725b = str;
        this.f6726c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f6724a) {
            case 0:
                return OcrData.toBlockStringList$lambda$5$lambda$4(this.f6725b, this.f6726c, (OcrData.LineInfo) obj);
            case 1:
                return OcrData.joinToStringWithSeparator$lambda$9$lambda$8(this.f6725b, this.f6726c, (OcrData.LineInfo) obj);
            case 2:
                return AttestationDao_Impl.lambda$deleteByModelAndKeyId$15(this.f6725b, this.f6726c, (SQLiteConnection) obj);
            case 3:
                return AttestationDao_Impl.lambda$deleteByModelAndNodeId$13(this.f6725b, this.f6726c, (SQLiteConnection) obj);
            case 4:
                return AttestationDao_Impl.lambda$getByModelAndKeyId$10(this.f6725b, this.f6726c, (SQLiteConnection) obj);
            case 5:
                return SpacTransparencyReportDao_Impl.lambda$setAttestations$9(this.f6725b, this.f6726c, (SQLiteConnection) obj);
            default:
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                editSuspend.m10390c("ohttp_relay_kid", this.f6725b);
                editSuspend.m10390c("ohttp_relay_secret", this.f6726c);
                return Unit.f28134a;
        }
    }
}
