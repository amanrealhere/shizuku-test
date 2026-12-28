package ar;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.sec.spac.core.data.local.p075db.dao.FPTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.KeyDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.LTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.OTTDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import com.sec.spac.core.infra.storage.C3409f;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p187h7.C5349r;
import p213i7.C5652f;
import p474u9.AbstractC10089d0;
import p522w9.AbstractC11121j1;
import p578y9.AbstractC12365df;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: ar.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0759c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3681a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f3682b;

    public /* synthetic */ C0759c(int i11, long j11) {
        this.f3681a = i11;
        this.f3682b = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i11 = this.f3681a;
        Unit unit = Unit.f28134a;
        long j11 = this.f3682b;
        switch (i11) {
            case 0:
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                editSuspend.m10389b("spac_transparency_report_retention_seconds", j11);
                editSuspend.m10388a("spac_transparency_report_retention_limit");
                return unit;
            case 1:
                return FPTDao_Impl.lambda$deleteExpiredFpts$3(j11, (SQLiteConnection) obj);
            case 2:
                return KeyDao_Impl.lambda$getByPolicyId$7(j11, (SQLiteConnection) obj);
            case 3:
                return LTTDao_Impl.lambda$deleteExpiredLtts$12(j11, (SQLiteConnection) obj);
            case 4:
                return LTTDao_Impl.lambda$deleteAllExcept$10(j11, (SQLiteConnection) obj);
            case 5:
                return LTTDao_Impl.lambda$deleteById$11(j11, (SQLiteConnection) obj);
            case 6:
                return OTTDao_Impl.lambda$deleteExpiredOtts$12(j11, (SQLiteConnection) obj);
            case 7:
                return OTTDao_Impl.lambda$deleteAllExceptLtt$16(j11, (SQLiteConnection) obj);
            case 8:
                return OTTDao_Impl.lambda$deleteByLttId$15(j11, (SQLiteConnection) obj);
            case 9:
                return OTTDao_Impl.lambda$deleteById$14(j11, (SQLiteConnection) obj);
            case 10:
                return OTTDao_Impl.lambda$getMaxTtlForLttInternal$10(j11, (SQLiteConnection) obj);
            case 11:
                return OTTDao_Impl.lambda$getCountForLttInternal$9(j11, (SQLiteConnection) obj);
            case 12:
                return SpacTransparencyReportDao_Impl.lambda$deleteOlderThan$11(j11, (SQLiteConnection) obj);
            case 13:
                return TiledLogTileCacheDao_Impl.lambda$deleteUnusedBefore$6(j11, (SQLiteConnection) obj);
            case 14:
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    interfaceC4197aMo2099d0.bindLong(1, j11);
                    int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
                    int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "state");
                    int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "worker_class_name");
                    int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "input_merger_class_name");
                    int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "input");
                    int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "output");
                    int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "initial_delay");
                    int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "interval_duration");
                    int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "flex_duration");
                    int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "run_attempt_count");
                    int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "backoff_policy");
                    int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "backoff_delay_duration");
                    int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_enqueue_time");
                    int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "minimum_retention_duration");
                    int iM19342d15 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "schedule_requested_at");
                    int iM19342d16 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "run_in_foreground");
                    int iM19342d17 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "out_of_quota_policy");
                    int iM19342d18 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "period_count");
                    int iM19342d19 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "generation");
                    int iM19342d20 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "next_schedule_time_override");
                    int iM19342d21 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "next_schedule_time_override_generation");
                    int iM19342d22 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "stop_reason");
                    int iM19342d23 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "trace_tag");
                    int iM19342d24 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "backoff_on_system_interruptions");
                    int iM19342d25 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "required_network_type");
                    int iM19342d26 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "required_network_request");
                    int iM19342d27 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "requires_charging");
                    int iM19342d28 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "requires_device_idle");
                    int iM19342d29 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "requires_battery_not_low");
                    int iM19342d30 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "requires_storage_not_low");
                    int iM19342d31 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "trigger_content_update_delay");
                    int iM19342d32 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "trigger_max_content_delay");
                    int iM19342d33 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d0.step()) {
                        String strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d);
                        int i12 = iM19342d13;
                        int i13 = iM19342d14;
                        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d0.getLong(iM19342d2));
                        String strMo2055H2 = interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                        String strMo2055H3 = interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                        byte[] blob = interfaceC4197aMo2099d0.getBlob(iM19342d5);
                        C13038h c13038h = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        C13038h c13038hM21890a2 = AbstractC12365df.m21890a(interfaceC4197aMo2099d0.getBlob(iM19342d6));
                        long j12 = interfaceC4197aMo2099d0.getLong(iM19342d7);
                        long j13 = interfaceC4197aMo2099d0.getLong(iM19342d8);
                        long j14 = interfaceC4197aMo2099d0.getLong(iM19342d9);
                        int i14 = (int) interfaceC4197aMo2099d0.getLong(iM19342d10);
                        int i15 = iM19342d;
                        int i16 = iM19342d2;
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d0.getLong(iM19342d11));
                        long j15 = interfaceC4197aMo2099d0.getLong(iM19342d12);
                        long j16 = interfaceC4197aMo2099d0.getLong(i12);
                        long j17 = interfaceC4197aMo2099d0.getLong(i13);
                        int i17 = iM19342d15;
                        long j18 = interfaceC4197aMo2099d0.getLong(i17);
                        iM19342d15 = i17;
                        int i18 = iM19342d16;
                        int i19 = iM19342d3;
                        boolean z9 = ((int) interfaceC4197aMo2099d0.getLong(i18)) != 0;
                        int i21 = iM19342d17;
                        int i22 = iM19342d4;
                        EnumC13039h0 enumC13039h0M20420f = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d0.getLong(i21));
                        int i23 = iM19342d18;
                        int i24 = (int) interfaceC4197aMo2099d0.getLong(i23);
                        int i25 = iM19342d19;
                        int i26 = (int) interfaceC4197aMo2099d0.getLong(i25);
                        int i27 = iM19342d20;
                        long j19 = interfaceC4197aMo2099d0.getLong(i27);
                        int i28 = iM19342d21;
                        int i29 = (int) interfaceC4197aMo2099d0.getLong(i28);
                        iM19342d21 = i28;
                        iM19342d22 = iM19342d22;
                        int i31 = (int) interfaceC4197aMo2099d0.getLong(iM19342d22);
                        int i32 = iM19342d23;
                        Boolean boolValueOf = null;
                        String strMo2055H4 = interfaceC4197aMo2099d0.isNull(i32) ? null : interfaceC4197aMo2099d0.mo2055H(i32);
                        int i33 = iM19342d24;
                        Integer numValueOf = interfaceC4197aMo2099d0.isNull(i33) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(i33));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        Boolean bool = boolValueOf;
                        int i34 = iM19342d25;
                        EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d0.getLong(i34));
                        int i35 = iM19342d26;
                        C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d0.getBlob(i35));
                        int i36 = iM19342d27;
                        boolean z11 = ((int) interfaceC4197aMo2099d0.getLong(i36)) != 0;
                        int i37 = iM19342d28;
                        boolean z12 = ((int) interfaceC4197aMo2099d0.getLong(i37)) != 0;
                        int i38 = iM19342d29;
                        boolean z13 = ((int) interfaceC4197aMo2099d0.getLong(i38)) != 0;
                        iM19342d29 = i38;
                        int i39 = iM19342d30;
                        int i41 = iM19342d31;
                        int i42 = iM19342d32;
                        iM19342d31 = i41;
                        int i43 = iM19342d33;
                        arrayList.add(new C5349r(strMo2055H, enumC13047l0M20421g, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j12, j13, j14, new C13032e(c5652fM20426l, enumC13067zM20419e, z11, z12, z13, ((int) interfaceC4197aMo2099d0.getLong(i39)) != 0, interfaceC4197aMo2099d0.getLong(i41), interfaceC4197aMo2099d0.getLong(i42), AbstractC11121j1.m20416b(interfaceC4197aMo2099d0.getBlob(i43))), i14, enumC13024aM20418d, j15, j16, j17, j18, z9, enumC13039h0M20420f, i24, i26, j19, i29, i31, strMo2055H4, bool));
                        iM19342d28 = i37;
                        iM19342d4 = i22;
                        iM19342d17 = i21;
                        iM19342d18 = i23;
                        iM19342d19 = i25;
                        iM19342d20 = i27;
                        iM19342d23 = i32;
                        iM19342d24 = i33;
                        iM19342d25 = i34;
                        iM19342d26 = i35;
                        iM19342d27 = i36;
                        iM19342d33 = i43;
                        iM19342d32 = i42;
                        iM19342d30 = i39;
                        iM19342d = i15;
                        iM19342d3 = i19;
                        iM19342d13 = i12;
                        iM19342d14 = i13;
                        iM19342d2 = i16;
                        iM19342d16 = i18;
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC4197aMo2099d0.close();
                }
            case 15:
                Configuration.AiSelectVIConfiguration.Builder builder = (Configuration.AiSelectVIConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder, "builder");
                builder.m6844E(j11);
                return builder;
            case 16:
                Configuration.AiSelectVIConfiguration.Builder builder2 = (Configuration.AiSelectVIConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder2, "builder");
                builder2.m6845F(j11);
                return builder2;
            case 17:
                C3409f editSuspend2 = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend2, "$this$editSuspend");
                editSuspend2.m10389b("last_tuf_fetched_at", j11);
                return unit;
            default:
                C3409f editSuspend3 = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend3, "$this$editSuspend");
                editSuspend3.m10389b("last_policy_fetched_at", j11);
                return unit;
        }
    }
}
