package com.samsung.android.vexfwk.sdk.imagetagger;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorKO;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao_Impl;
import com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao_Impl;
import java.util.ArrayList;
import java.util.List;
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

/* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.b */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3247b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18709a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18710b;

    public /* synthetic */ C3247b(int i11, int i12) {
        this.f18709a = i12;
        this.f18710b = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC4197a interfaceC4197a;
        Boolean boolValueOf;
        int i11 = this.f18709a;
        int i12 = this.f18710b;
        switch (i11) {
            case 0:
                return VexFwkImageTagger.detectImageTagsImpl$lambda$10$lambda$2(i12, (VexFwkMetadataNative) obj);
            case 1:
                return SpacTransparencyReportDao_Impl.lambda$getLimited$5(i12, (SQLiteConnection) obj);
            case 2:
                return SpacTransparencyReportDao_Impl.lambda$getRecentRequestIds$3(i12, (SQLiteConnection) obj);
            case 3:
                return TiledLogTileCacheDao_Impl.lambda$getOldestTileUrls$4(i12, (SQLiteConnection) obj);
            case 4:
                TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.setSelectionAreaColor(i12);
                return Unit.f28134a;
            case 5:
                List text = (List) obj;
                int i13 = CouponExtractorKO.f17345f;
                AbstractC6405j.m14278f(text, "text");
                if (text.size() <= i12) {
                    text = null;
                }
                return String.valueOf(text != null ? (String) text.get(i12) : null);
            case 6:
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                try {
                    interfaceC4197aMo2099d0.bindLong(1, i12);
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
                        ArrayList arrayList2 = arrayList;
                        int i14 = iM19342d;
                        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d0.getLong(iM19342d2));
                        String strMo2055H2 = interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                        String strMo2055H3 = interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                        byte[] blob = interfaceC4197aMo2099d0.getBlob(iM19342d5);
                        C13038h c13038h = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        C13038h c13038hM21890a2 = AbstractC12365df.m21890a(interfaceC4197aMo2099d0.getBlob(iM19342d6));
                        long j11 = interfaceC4197aMo2099d0.getLong(iM19342d7);
                        long j12 = interfaceC4197aMo2099d0.getLong(iM19342d8);
                        long j13 = interfaceC4197aMo2099d0.getLong(iM19342d9);
                        int i15 = (int) interfaceC4197aMo2099d0.getLong(iM19342d10);
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d0.getLong(iM19342d11));
                        long j14 = interfaceC4197aMo2099d0.getLong(iM19342d12);
                        long j15 = interfaceC4197aMo2099d0.getLong(iM19342d13);
                        long j16 = interfaceC4197aMo2099d0.getLong(iM19342d14);
                        int i16 = iM19342d15;
                        long j17 = interfaceC4197aMo2099d0.getLong(i16);
                        int i17 = iM19342d2;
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
                        long j18 = interfaceC4197aMo2099d0.getLong(i27);
                        int i28 = iM19342d14;
                        int i29 = iM19342d21;
                        int i31 = (int) interfaceC4197aMo2099d0.getLong(i29);
                        int i32 = iM19342d22;
                        int i33 = (int) interfaceC4197aMo2099d0.getLong(i32);
                        int i34 = iM19342d23;
                        String strMo2055H4 = interfaceC4197aMo2099d0.isNull(i34) ? null : interfaceC4197aMo2099d0.mo2055H(i34);
                        int i35 = iM19342d24;
                        Integer numValueOf = interfaceC4197aMo2099d0.isNull(i35) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(i35));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        int i36 = iM19342d25;
                        EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d0.getLong(i36));
                        int i37 = iM19342d26;
                        C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d0.getBlob(i37));
                        iM19342d25 = i36;
                        iM19342d26 = i37;
                        int i38 = iM19342d27;
                        boolean z11 = ((int) interfaceC4197aMo2099d0.getLong(i38)) != 0;
                        iM19342d27 = i38;
                        int i39 = iM19342d28;
                        boolean z12 = ((int) interfaceC4197aMo2099d0.getLong(i39)) != 0;
                        int i41 = iM19342d29;
                        boolean z13 = ((int) interfaceC4197aMo2099d0.getLong(i41)) != 0;
                        iM19342d29 = i41;
                        int i42 = iM19342d30;
                        int i43 = iM19342d31;
                        int i44 = iM19342d32;
                        int i45 = iM19342d33;
                        iM19342d33 = i45;
                        interfaceC4197a = interfaceC4197aMo2099d0;
                        try {
                            arrayList2.add(new C5349r(strMo2055H, enumC13047l0M20421g, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j11, j12, j13, new C13032e(c5652fM20426l, enumC13067zM20419e, z11, z12, z13, ((int) interfaceC4197aMo2099d0.getLong(i42)) != 0, interfaceC4197aMo2099d0.getLong(i43), interfaceC4197aMo2099d0.getLong(i44), AbstractC11121j1.m20416b(interfaceC4197aMo2099d0.getBlob(i45))), i15, enumC13024aM20418d, j14, j15, j16, j17, z9, enumC13039h0M20420f, i24, i26, j18, i31, i33, strMo2055H4, boolValueOf));
                            arrayList = arrayList2;
                            interfaceC4197aMo2099d0 = interfaceC4197a;
                            iM19342d31 = i43;
                            iM19342d32 = i44;
                            iM19342d14 = i28;
                            iM19342d20 = i27;
                            iM19342d22 = i32;
                            iM19342d24 = i35;
                            iM19342d = i14;
                            iM19342d30 = i42;
                            iM19342d2 = i17;
                            iM19342d15 = i16;
                            iM19342d4 = i22;
                            iM19342d17 = i21;
                            iM19342d19 = i25;
                            iM19342d21 = i29;
                            iM19342d23 = i34;
                            iM19342d28 = i39;
                            iM19342d3 = i19;
                            iM19342d16 = i18;
                            iM19342d18 = i23;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC4197a.close();
                            throw th;
                        }
                        break;
                    }
                    InterfaceC4197a interfaceC4197a2 = interfaceC4197aMo2099d0;
                    ArrayList arrayList3 = arrayList;
                    interfaceC4197a2.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC4197a = interfaceC4197aMo2099d0;
                }
                break;
            case 7:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i12 + '.');
            case 8:
                Configuration.AiSelectConfiguration.Builder builder = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder, "builder");
                builder.m6824L(i12);
                return builder;
            default:
                Configuration.AiSelectConfiguration.Builder builder2 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder2, "builder");
                builder2.m6816C(i12);
                return builder2;
        }
    }
}
