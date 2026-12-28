package p099dq;

import android.graphics.Canvas;
import android.view.View;
import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.TextExtractionView;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractor;
import com.samsung.android.vexfwk.sdk.bokeheffect.VexFwkPortraitBokehEffect;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.sec.spac.internal.worker.FetchPolicyWorker;
import com.sec.spac.internal.worker.FptRefreshWorker;
import com.sec.spac.internal.worker.LttRefreshWorker;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.C7323g0;
import p100dr.C4016d;
import p100dr.C4035w;
import p113e6.InterfaceC4197a;
import p187h7.C5349r;
import p213i7.C5652f;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p522w9.AbstractC11121j1;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p559xq.C12073m;
import p566xx.C12161k;
import p566xx.InterfaceC12160j;
import p578y9.AbstractC12365df;
import p606z6.C13025a0;
import p606z6.C13027b0;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: dq.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4010a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20785a;

    public /* synthetic */ C4010a(int i11) {
        this.f20785a = i11;
    }

    /* JADX INFO: renamed from: a */
    private final Object m11447a(Object obj) throws Exception {
        SQLiteConnection _connection = (SQLiteConnection) obj;
        AbstractC6405j.m14278f(_connection, "_connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        try {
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
                int i11 = iM19342d14;
                ArrayList arrayList2 = arrayList;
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
                int i12 = (int) interfaceC4197aMo2099d0.getLong(iM19342d10);
                int i13 = iM19342d2;
                int i14 = iM19342d3;
                EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d0.getLong(iM19342d11));
                long j14 = interfaceC4197aMo2099d0.getLong(iM19342d12);
                long j15 = interfaceC4197aMo2099d0.getLong(iM19342d13);
                long j16 = interfaceC4197aMo2099d0.getLong(i11);
                int i15 = iM19342d15;
                long j17 = interfaceC4197aMo2099d0.getLong(i15);
                int i16 = iM19342d;
                int i17 = iM19342d16;
                boolean z9 = ((int) interfaceC4197aMo2099d0.getLong(i17)) != 0;
                int i18 = iM19342d17;
                int i19 = iM19342d4;
                EnumC13039h0 enumC13039h0M20420f = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d0.getLong(i18));
                int i21 = iM19342d18;
                int i22 = iM19342d5;
                int i23 = (int) interfaceC4197aMo2099d0.getLong(i21);
                int i24 = iM19342d19;
                int i25 = (int) interfaceC4197aMo2099d0.getLong(i24);
                int i26 = iM19342d20;
                long j18 = interfaceC4197aMo2099d0.getLong(i26);
                int i27 = iM19342d21;
                int i28 = (int) interfaceC4197aMo2099d0.getLong(i27);
                int i29 = iM19342d22;
                int i31 = (int) interfaceC4197aMo2099d0.getLong(i29);
                int i32 = iM19342d23;
                Boolean boolValueOf = null;
                String strMo2055H4 = interfaceC4197aMo2099d0.isNull(i32) ? null : interfaceC4197aMo2099d0.mo2055H(i32);
                int i33 = iM19342d24;
                Integer numValueOf = interfaceC4197aMo2099d0.isNull(i33) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(i33));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i34 = iM19342d25;
                Boolean bool = boolValueOf;
                EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d0.getLong(i34));
                int i35 = iM19342d26;
                C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d0.getBlob(i35));
                iM19342d25 = i34;
                iM19342d26 = i35;
                int i36 = iM19342d27;
                boolean z11 = ((int) interfaceC4197aMo2099d0.getLong(i36)) != 0;
                iM19342d27 = i36;
                int i37 = iM19342d28;
                boolean z12 = ((int) interfaceC4197aMo2099d0.getLong(i37)) != 0;
                int i38 = iM19342d29;
                boolean z13 = ((int) interfaceC4197aMo2099d0.getLong(i38)) != 0;
                iM19342d29 = i38;
                int i39 = iM19342d30;
                int i41 = iM19342d31;
                int i42 = iM19342d32;
                int i43 = iM19342d33;
                iM19342d33 = i43;
                arrayList2.add(new C5349r(strMo2055H, enumC13047l0M20421g, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j11, j12, j13, new C13032e(c5652fM20426l, enumC13067zM20419e, z11, z12, z13, ((int) interfaceC4197aMo2099d0.getLong(i39)) != 0, interfaceC4197aMo2099d0.getLong(i41), interfaceC4197aMo2099d0.getLong(i42), AbstractC11121j1.m20416b(interfaceC4197aMo2099d0.getBlob(i43))), i12, enumC13024aM20418d, j14, j15, j16, j17, z9, enumC13039h0M20420f, i23, i25, j18, i28, i31, strMo2055H4, bool));
                iM19342d30 = i39;
                iM19342d4 = i19;
                iM19342d17 = i18;
                iM19342d19 = i24;
                iM19342d22 = i29;
                iM19342d24 = i33;
                iM19342d31 = i41;
                iM19342d32 = i42;
                iM19342d2 = i13;
                iM19342d14 = i11;
                iM19342d3 = i14;
                arrayList = arrayList2;
                iM19342d = i16;
                iM19342d15 = i15;
                iM19342d16 = i17;
                iM19342d20 = i26;
                iM19342d21 = i27;
                iM19342d23 = i32;
                iM19342d28 = i37;
                iM19342d5 = i22;
                iM19342d18 = i21;
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: renamed from: d */
    private final Object m11448d(Object obj) throws Exception {
        SQLiteConnection _connection = (SQLiteConnection) obj;
        AbstractC6405j.m14278f(_connection, "_connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, 200);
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
                int i11 = iM19342d13;
                int i12 = iM19342d14;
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
                int i13 = (int) interfaceC4197aMo2099d0.getLong(iM19342d10);
                int i14 = iM19342d;
                int i15 = iM19342d2;
                EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d0.getLong(iM19342d11));
                long j14 = interfaceC4197aMo2099d0.getLong(iM19342d12);
                long j15 = interfaceC4197aMo2099d0.getLong(i11);
                long j16 = interfaceC4197aMo2099d0.getLong(i12);
                int i16 = iM19342d15;
                long j17 = interfaceC4197aMo2099d0.getLong(i16);
                iM19342d15 = i16;
                int i17 = iM19342d16;
                int i18 = iM19342d3;
                boolean z9 = ((int) interfaceC4197aMo2099d0.getLong(i17)) != 0;
                int i19 = iM19342d17;
                int i21 = iM19342d4;
                EnumC13039h0 enumC13039h0M20420f = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d0.getLong(i19));
                int i22 = iM19342d18;
                int i23 = (int) interfaceC4197aMo2099d0.getLong(i22);
                int i24 = iM19342d19;
                int i25 = (int) interfaceC4197aMo2099d0.getLong(i24);
                int i26 = iM19342d20;
                long j18 = interfaceC4197aMo2099d0.getLong(i26);
                int i27 = iM19342d21;
                int i28 = (int) interfaceC4197aMo2099d0.getLong(i27);
                iM19342d21 = i27;
                iM19342d22 = iM19342d22;
                int i29 = (int) interfaceC4197aMo2099d0.getLong(iM19342d22);
                int i31 = iM19342d23;
                Boolean boolValueOf = null;
                String strMo2055H4 = interfaceC4197aMo2099d0.isNull(i31) ? null : interfaceC4197aMo2099d0.mo2055H(i31);
                int i32 = iM19342d24;
                Integer numValueOf = interfaceC4197aMo2099d0.isNull(i32) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(i32));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i33 = iM19342d25;
                EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d0.getLong(i33));
                int i34 = iM19342d26;
                C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d0.getBlob(i34));
                int i35 = iM19342d27;
                boolean z11 = ((int) interfaceC4197aMo2099d0.getLong(i35)) != 0;
                int i36 = iM19342d28;
                boolean z12 = ((int) interfaceC4197aMo2099d0.getLong(i36)) != 0;
                int i37 = iM19342d29;
                boolean z13 = ((int) interfaceC4197aMo2099d0.getLong(i37)) != 0;
                iM19342d29 = i37;
                int i38 = iM19342d30;
                int i39 = iM19342d31;
                int i41 = iM19342d32;
                iM19342d31 = i39;
                int i42 = iM19342d33;
                arrayList.add(new C5349r(strMo2055H, enumC13047l0M20421g, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j11, j12, j13, new C13032e(c5652fM20426l, enumC13067zM20419e, z11, z12, z13, ((int) interfaceC4197aMo2099d0.getLong(i38)) != 0, interfaceC4197aMo2099d0.getLong(i39), interfaceC4197aMo2099d0.getLong(i41), AbstractC11121j1.m20416b(interfaceC4197aMo2099d0.getBlob(i42))), i13, enumC13024aM20418d, j14, j15, j16, j17, z9, enumC13039h0M20420f, i23, i25, j18, i28, i29, strMo2055H4, bool));
                iM19342d28 = i36;
                iM19342d4 = i21;
                iM19342d17 = i19;
                iM19342d18 = i22;
                iM19342d19 = i24;
                iM19342d20 = i26;
                iM19342d23 = i31;
                iM19342d24 = i32;
                iM19342d25 = i33;
                iM19342d26 = i34;
                iM19342d27 = i35;
                iM19342d33 = i42;
                iM19342d32 = i41;
                iM19342d30 = i38;
                iM19342d = i14;
                iM19342d3 = i18;
                iM19342d13 = i11;
                iM19342d14 = i12;
                iM19342d2 = i15;
                iM19342d16 = i17;
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:250:0x0759 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0767 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0774 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0780 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x078c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0798 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v15 int, still in use, count: 5, list:
      (r1v15 int) from 0x06d5: IF  (r1v15 int) != (178 int)  -> B:208:0x06d7 A[HIDDEN]
      (r1v15 int) from 0x06d9: IF  (r1v15 int) != (179 int)  -> B:210:0x06db A[HIDDEN]
      (r1v15 int) from 0x06dd: IF  (r1v15 int) != (185 int)  -> B:212:0x06df A[HIDDEN]
      (r1v15 int) from 0x06e1: IF  (r1v15 int) != (8304 int)  -> B:214:0x06e3 A[HIDDEN]
      (r1v15 int) from 0x06e6: SWITCH (r1v15 int)
     case 8320: goto B:244:0x0745
     case 8321: goto B:241:0x073b
     case 8322: goto B:238:0x0731
     case 8323: goto B:235:0x0727
     case 8324: goto B:232:0x071d
     case 8325: goto B:229:0x0713
     case 8326: goto B:226:0x0709
     case 8327: goto B:223:0x06ff
     case 8328: goto B:220:0x06f5
     case 8329: goto B:217:0x06eb
     default: goto B:376:? A[RegionRef:SW:215]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object objM20541a;
        Object objM20541a2;
        Object objM20541a3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z9;
        int i11 = this.f20785a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                InterfaceC12160j match = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(match, "match");
                C12161k c12161k = (C12161k) match;
                return ((C7323g0) c12161k.m21635a()).get(1) + ((C7323g0) c12161k.m21635a()).get(2) + "[REDACTED]";
            case 1:
                long jLongValue = ((Long) obj).longValue();
                C4016d c4016d = FetchPolicyWorker.f19148h;
                C12073m c12073m = AbstractC12074n.f45961c;
                C13025a0 c13025a0 = (C13025a0) ((C13025a0) new C13025a0(FetchPolicyWorker.class).m22541e(FetchPolicyWorker.f19149i)).m22542f(jLongValue, TimeUnit.SECONDS);
                EnumC13024a enumC13024a = c12073m.f45956e;
                long j11 = c12073m.f45955d;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                return (C13027b0) ((C13025a0) c13025a0.m22540d(enumC13024a, j11)).m22539a();
            case 2:
                long jLongValue2 = ((Long) obj).longValue();
                C4035w c4035w = FptRefreshWorker.f19150h;
                C12073m c12073m2 = AbstractC12074n.f45960b;
                if (jLongValue2 > 900) {
                    return C4035w.m11460d(jLongValue2, c12073m2, false);
                }
                try {
                    objM20541a = C4035w.m11460d(jLongValue2, c12073m2, true);
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (Result.m14262a(objM20541a) != null) {
                    objM20541a = C4035w.m11460d(jLongValue2, c12073m2, false);
                }
                return (C13027b0) objM20541a;
            case 3:
                long jLongValue3 = ((Long) obj).longValue();
                C4035w c4035w2 = LttRefreshWorker.f19152h;
                C12073m c12073m3 = AbstractC12074n.f45959a;
                if (jLongValue3 > 900) {
                    return C4035w.m11461e(jLongValue3, c12073m3, false);
                }
                try {
                    objM20541a2 = C4035w.m11461e(jLongValue3, c12073m3, true);
                    break;
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                if (Result.m14262a(objM20541a2) != null) {
                    objM20541a2 = C4035w.m11461e(jLongValue3, c12073m3, false);
                }
                return (C13027b0) objM20541a2;
            case 4:
                OcrData.BlockInfo it = (OcrData.BlockInfo) obj;
                AbstractC6405j.m14278f(it, "it");
                return it + "\n";
            case 5:
                String it2 = (String) obj;
                ExcludingScreenCapture excludingScreenCapture = ExcludingScreenCapture.f13454a;
                AbstractC6405j.m14278f(it2, "it");
                try {
                    objM20541a3 = Class.forName(it2);
                    break;
                } catch (Throwable th4) {
                    objM20541a3 = AbstractC11267qe.m20541a(th4);
                }
                return (Class) (objM20541a3 instanceof C6864m ? null : objM20541a3);
            case 6:
                return 100L;
            case 7:
                OcrData.BlockInfo it3 = (OcrData.BlockInfo) obj;
                ToolbarContainer.Companion companion = ToolbarContainer.f11253g;
                AbstractC6405j.m14278f(it3, "it");
                return it3 + "\n";
            case 8:
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 9:
                InterfaceC12160j matchResult = (InterfaceC12160j) obj;
                AbstractC6405j.m14278f(matchResult, "matchResult");
                String strM21637c = ((C12161k) matchResult).m21637c();
                if (iHashCode != 178) {
                    if (iHashCode != 179) {
                        if (iHashCode != 185) {
                            if (iHashCode != 8304) {
                                switch (strM21637c) {
                                    case "⁴":
                                        return "4";
                                    case "⁵":
                                        return "5";
                                    case "⁶":
                                        return "6";
                                    case "⁷":
                                        return "7";
                                    case "⁸":
                                        return "8";
                                    case "⁹":
                                        return "9";
                                    default:
                                        switch (iHashCode) {
                                            case 8320:
                                                if (!strM21637c.equals("₀")) {
                                                    return strM21637c;
                                                }
                                                break;
                                            case 8321:
                                                if (!strM21637c.equals("₁")) {
                                                    return strM21637c;
                                                }
                                                break;
                                            case 8322:
                                                if (!strM21637c.equals("₂")) {
                                                    return strM21637c;
                                                }
                                                break;
                                            case 8323:
                                                if (!strM21637c.equals("₃")) {
                                                    return strM21637c;
                                                }
                                                break;
                                            case 8324:
                                                if (strM21637c.equals("₄")) {
                                                    return "4";
                                                }
                                                return strM21637c;
                                            case 8325:
                                                if (strM21637c.equals("₅")) {
                                                    return "5";
                                                }
                                                return strM21637c;
                                            case 8326:
                                                if (strM21637c.equals("₆")) {
                                                    return "6";
                                                }
                                                return strM21637c;
                                            case 8327:
                                                if (strM21637c.equals("₇")) {
                                                    return "7";
                                                }
                                                return strM21637c;
                                            case 8328:
                                                if (strM21637c.equals("₈")) {
                                                    return "8";
                                                }
                                                return strM21637c;
                                            case 8329:
                                                if (strM21637c.equals("₉")) {
                                                    return "9";
                                                }
                                                return strM21637c;
                                            default:
                                                return strM21637c;
                                        }
                                }
                            } else if (!strM21637c.equals("⁰")) {
                                return strM21637c;
                            }
                            return "0";
                        }
                        if (!strM21637c.equals("¹")) {
                            return strM21637c;
                        }
                        return "1";
                    }
                    if (!strM21637c.equals("³")) {
                        return strM21637c;
                    }
                    return "3";
                }
                if (!strM21637c.equals("²")) {
                    return strM21637c;
                }
                return "2";
            case 10:
                SQLiteConnection _connection = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d0 = _connection.mo2099d0("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC4197aMo2099d0.step()) {
                        arrayList.add(interfaceC4197aMo2099d0.mo2055H(0));
                    }
                    interfaceC4197aMo2099d0.close();
                    return arrayList;
                } catch (Throwable th5) {
                    interfaceC4197aMo2099d0.close();
                    throw th5;
                }
            case 11:
                SQLiteConnection _connection2 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection2, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d1 = _connection2.mo2099d0("DELETE FROM WorkProgress");
                try {
                    interfaceC4197aMo2099d1.step();
                    return unit;
                } finally {
                    interfaceC4197aMo2099d1.close();
                }
            case 12:
                SQLiteConnection _connection3 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection3, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d2 = _connection3.mo2099d0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
                try {
                    int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "id");
                    int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "state");
                    int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "worker_class_name");
                    int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "input_merger_class_name");
                    int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "input");
                    int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "output");
                    int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "initial_delay");
                    int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "interval_duration");
                    int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "flex_duration");
                    int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "run_attempt_count");
                    int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "backoff_policy");
                    int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "backoff_delay_duration");
                    int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "last_enqueue_time");
                    int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "minimum_retention_duration");
                    int iM19342d15 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "schedule_requested_at");
                    int iM19342d16 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "run_in_foreground");
                    int iM19342d17 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "out_of_quota_policy");
                    int iM19342d18 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "period_count");
                    int iM19342d19 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "generation");
                    int iM19342d20 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "next_schedule_time_override");
                    int iM19342d21 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "next_schedule_time_override_generation");
                    int iM19342d22 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "stop_reason");
                    int iM19342d23 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "trace_tag");
                    int iM19342d24 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "backoff_on_system_interruptions");
                    int iM19342d25 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "required_network_type");
                    int iM19342d26 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "required_network_request");
                    int iM19342d27 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "requires_charging");
                    int iM19342d28 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "requires_device_idle");
                    int iM19342d29 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "requires_battery_not_low");
                    int iM19342d30 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "requires_storage_not_low");
                    int iM19342d31 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "trigger_content_update_delay");
                    int iM19342d32 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "trigger_max_content_delay");
                    int iM19342d33 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d2, "content_uri_triggers");
                    ArrayList arrayList2 = new ArrayList();
                    while (interfaceC4197aMo2099d2.step()) {
                        String strMo2055H = interfaceC4197aMo2099d2.mo2055H(iM19342d);
                        int i12 = iM19342d14;
                        int i13 = iM19342d13;
                        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d2.getLong(iM19342d2));
                        String strMo2055H2 = interfaceC4197aMo2099d2.mo2055H(iM19342d3);
                        String strMo2055H3 = interfaceC4197aMo2099d2.mo2055H(iM19342d4);
                        byte[] blob = interfaceC4197aMo2099d2.getBlob(iM19342d5);
                        C13038h c13038h = C13038h.f48185b;
                        C13038h c13038hM21890a = AbstractC12365df.m21890a(blob);
                        C13038h c13038hM21890a2 = AbstractC12365df.m21890a(interfaceC4197aMo2099d2.getBlob(iM19342d6));
                        long j12 = interfaceC4197aMo2099d2.getLong(iM19342d7);
                        long j13 = interfaceC4197aMo2099d2.getLong(iM19342d8);
                        long j14 = interfaceC4197aMo2099d2.getLong(iM19342d9);
                        int i14 = (int) interfaceC4197aMo2099d2.getLong(iM19342d10);
                        int i15 = iM19342d2;
                        int i16 = iM19342d;
                        EnumC13024a enumC13024aM20418d = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d2.getLong(iM19342d11));
                        long j15 = interfaceC4197aMo2099d2.getLong(iM19342d12);
                        long j16 = interfaceC4197aMo2099d2.getLong(i13);
                        long j17 = interfaceC4197aMo2099d2.getLong(i12);
                        int i17 = iM19342d15;
                        long j18 = interfaceC4197aMo2099d2.getLong(i17);
                        iM19342d15 = i17;
                        int i18 = iM19342d16;
                        int i19 = iM19342d3;
                        boolean z11 = ((int) interfaceC4197aMo2099d2.getLong(i18)) != 0;
                        int i21 = iM19342d17;
                        EnumC13039h0 enumC13039h0M20420f = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d2.getLong(i21));
                        iM19342d17 = i21;
                        int i22 = iM19342d18;
                        int i23 = (int) interfaceC4197aMo2099d2.getLong(i22);
                        iM19342d18 = i22;
                        int i24 = iM19342d19;
                        int i25 = (int) interfaceC4197aMo2099d2.getLong(i24);
                        int i26 = iM19342d20;
                        long j19 = interfaceC4197aMo2099d2.getLong(i26);
                        int i27 = iM19342d21;
                        int i28 = (int) interfaceC4197aMo2099d2.getLong(i27);
                        int i29 = iM19342d22;
                        int i31 = (int) interfaceC4197aMo2099d2.getLong(i29);
                        int i32 = iM19342d23;
                        String strMo2055H4 = interfaceC4197aMo2099d2.isNull(i32) ? null : interfaceC4197aMo2099d2.mo2055H(i32);
                        int i33 = iM19342d24;
                        Integer numValueOf = interfaceC4197aMo2099d2.isNull(i33) ? null : Integer.valueOf((int) interfaceC4197aMo2099d2.getLong(i33));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        iM19342d24 = i33;
                        int i34 = iM19342d25;
                        EnumC13067z enumC13067zM20419e = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d2.getLong(i34));
                        int i35 = iM19342d26;
                        C5652f c5652fM20426l = AbstractC11121j1.m20426l(interfaceC4197aMo2099d2.getBlob(i35));
                        iM19342d25 = i34;
                        int i36 = iM19342d27;
                        boolean z12 = ((int) interfaceC4197aMo2099d2.getLong(i36)) != 0;
                        iM19342d27 = i36;
                        int i37 = iM19342d28;
                        boolean z13 = ((int) interfaceC4197aMo2099d2.getLong(i37)) != 0;
                        iM19342d28 = i37;
                        int i38 = iM19342d29;
                        boolean z14 = ((int) interfaceC4197aMo2099d2.getLong(i38)) != 0;
                        iM19342d29 = i38;
                        int i39 = iM19342d30;
                        int i41 = iM19342d31;
                        int i42 = iM19342d32;
                        iM19342d31 = i41;
                        int i43 = iM19342d33;
                        iM19342d33 = i43;
                        arrayList2.add(new C5349r(strMo2055H, enumC13047l0M20421g, strMo2055H2, strMo2055H3, c13038hM21890a, c13038hM21890a2, j12, j13, j14, new C13032e(c5652fM20426l, enumC13067zM20419e, z12, z13, z14, ((int) interfaceC4197aMo2099d2.getLong(i39)) != 0, interfaceC4197aMo2099d2.getLong(i41), interfaceC4197aMo2099d2.getLong(i42), AbstractC11121j1.m20416b(interfaceC4197aMo2099d2.getBlob(i43))), i14, enumC13024aM20418d, j15, j16, j17, j18, z11, enumC13039h0M20420f, i23, i25, j19, i28, i31, strMo2055H4, boolValueOf));
                        iM19342d32 = i42;
                        iM19342d30 = i39;
                        iM19342d = i16;
                        iM19342d13 = i13;
                        iM19342d2 = i15;
                        iM19342d3 = i19;
                        iM19342d16 = i18;
                        iM19342d19 = i24;
                        iM19342d20 = i26;
                        iM19342d21 = i27;
                        iM19342d22 = i29;
                        iM19342d23 = i32;
                        iM19342d26 = i35;
                        iM19342d14 = i12;
                        break;
                    }
                    return arrayList2;
                } finally {
                    interfaceC4197aMo2099d2.close();
                }
            case 13:
                SQLiteConnection _connection4 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection4, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d3 = _connection4.mo2099d0("SELECT * FROM workspec WHERE state=1");
                try {
                    int iM19342d34 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "id");
                    int iM19342d35 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "state");
                    int iM19342d36 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "worker_class_name");
                    int iM19342d37 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "input_merger_class_name");
                    int iM19342d38 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "input");
                    int iM19342d39 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "output");
                    int iM19342d40 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "initial_delay");
                    int iM19342d41 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "interval_duration");
                    int iM19342d42 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "flex_duration");
                    int iM19342d43 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "run_attempt_count");
                    int iM19342d44 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "backoff_policy");
                    int iM19342d45 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "backoff_delay_duration");
                    int iM19342d46 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "last_enqueue_time");
                    int iM19342d47 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "minimum_retention_duration");
                    int iM19342d48 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "schedule_requested_at");
                    int iM19342d49 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "run_in_foreground");
                    int iM19342d50 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "out_of_quota_policy");
                    int iM19342d51 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "period_count");
                    int iM19342d52 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "generation");
                    int iM19342d53 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "next_schedule_time_override");
                    int iM19342d54 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "next_schedule_time_override_generation");
                    int iM19342d55 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "stop_reason");
                    int iM19342d56 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "trace_tag");
                    int iM19342d57 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "backoff_on_system_interruptions");
                    int iM19342d58 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "required_network_type");
                    int iM19342d59 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "required_network_request");
                    int iM19342d60 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "requires_charging");
                    int iM19342d61 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "requires_device_idle");
                    int iM19342d62 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "requires_battery_not_low");
                    int iM19342d63 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "requires_storage_not_low");
                    int iM19342d64 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "trigger_content_update_delay");
                    int iM19342d65 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "trigger_max_content_delay");
                    int iM19342d66 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d3, "content_uri_triggers");
                    ArrayList arrayList3 = new ArrayList();
                    while (interfaceC4197aMo2099d3.step()) {
                        String strMo2055H5 = interfaceC4197aMo2099d3.mo2055H(iM19342d34);
                        int i44 = iM19342d47;
                        int i45 = iM19342d46;
                        EnumC13047l0 enumC13047l0M20421g2 = AbstractC11121j1.m20421g((int) interfaceC4197aMo2099d3.getLong(iM19342d35));
                        String strMo2055H6 = interfaceC4197aMo2099d3.mo2055H(iM19342d36);
                        String strMo2055H7 = interfaceC4197aMo2099d3.mo2055H(iM19342d37);
                        byte[] blob2 = interfaceC4197aMo2099d3.getBlob(iM19342d38);
                        C13038h c13038h2 = C13038h.f48185b;
                        C13038h c13038hM21890a3 = AbstractC12365df.m21890a(blob2);
                        C13038h c13038hM21890a4 = AbstractC12365df.m21890a(interfaceC4197aMo2099d3.getBlob(iM19342d39));
                        long j21 = interfaceC4197aMo2099d3.getLong(iM19342d40);
                        long j22 = interfaceC4197aMo2099d3.getLong(iM19342d41);
                        long j23 = interfaceC4197aMo2099d3.getLong(iM19342d42);
                        int i46 = (int) interfaceC4197aMo2099d3.getLong(iM19342d43);
                        int i47 = iM19342d35;
                        int i48 = iM19342d34;
                        EnumC13024a enumC13024aM20418d2 = AbstractC11121j1.m20418d((int) interfaceC4197aMo2099d3.getLong(iM19342d44));
                        long j24 = interfaceC4197aMo2099d3.getLong(iM19342d45);
                        long j25 = interfaceC4197aMo2099d3.getLong(i45);
                        long j26 = interfaceC4197aMo2099d3.getLong(i44);
                        int i49 = iM19342d48;
                        long j27 = interfaceC4197aMo2099d3.getLong(i49);
                        int i51 = iM19342d36;
                        int i52 = iM19342d49;
                        boolean z15 = ((int) interfaceC4197aMo2099d3.getLong(i52)) != 0;
                        iM19342d49 = i52;
                        int i53 = iM19342d50;
                        EnumC13039h0 enumC13039h0M20420f2 = AbstractC11121j1.m20420f((int) interfaceC4197aMo2099d3.getLong(i53));
                        iM19342d50 = i53;
                        int i54 = iM19342d51;
                        int i55 = (int) interfaceC4197aMo2099d3.getLong(i54);
                        iM19342d51 = i54;
                        int i56 = iM19342d52;
                        int i57 = (int) interfaceC4197aMo2099d3.getLong(i56);
                        long j28 = interfaceC4197aMo2099d3.getLong(iM19342d53);
                        int i58 = iM19342d54;
                        int i59 = (int) interfaceC4197aMo2099d3.getLong(i58);
                        iM19342d52 = i56;
                        iM19342d54 = i58;
                        int i60 = iM19342d55;
                        int i61 = (int) interfaceC4197aMo2099d3.getLong(i60);
                        iM19342d56 = iM19342d56;
                        String strMo2055H8 = interfaceC4197aMo2099d3.isNull(iM19342d56) ? null : interfaceC4197aMo2099d3.mo2055H(iM19342d56);
                        int i62 = iM19342d57;
                        Integer numValueOf2 = interfaceC4197aMo2099d3.isNull(i62) ? null : Integer.valueOf((int) interfaceC4197aMo2099d3.getLong(i62));
                        if (numValueOf2 != null) {
                            boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                        } else {
                            boolValueOf2 = null;
                        }
                        iM19342d57 = i62;
                        iM19342d55 = i60;
                        int i63 = iM19342d58;
                        EnumC13067z enumC13067zM20419e2 = AbstractC11121j1.m20419e((int) interfaceC4197aMo2099d3.getLong(i63));
                        int i64 = iM19342d59;
                        C5652f c5652fM20426l2 = AbstractC11121j1.m20426l(interfaceC4197aMo2099d3.getBlob(i64));
                        iM19342d58 = i63;
                        int i65 = iM19342d60;
                        boolean z16 = ((int) interfaceC4197aMo2099d3.getLong(i65)) != 0;
                        iM19342d59 = i64;
                        iM19342d60 = i65;
                        int i66 = iM19342d61;
                        boolean z17 = ((int) interfaceC4197aMo2099d3.getLong(i66)) != 0;
                        iM19342d61 = i66;
                        int i67 = iM19342d62;
                        boolean z18 = ((int) interfaceC4197aMo2099d3.getLong(i67)) != 0;
                        int i68 = iM19342d63;
                        int i69 = iM19342d64;
                        int i70 = iM19342d65;
                        iM19342d62 = i67;
                        int i71 = iM19342d66;
                        iM19342d66 = i71;
                        arrayList3.add(new C5349r(strMo2055H5, enumC13047l0M20421g2, strMo2055H6, strMo2055H7, c13038hM21890a3, c13038hM21890a4, j21, j22, j23, new C13032e(c5652fM20426l2, enumC13067zM20419e2, z16, z17, z18, ((int) interfaceC4197aMo2099d3.getLong(i68)) != 0, interfaceC4197aMo2099d3.getLong(i69), interfaceC4197aMo2099d3.getLong(i70), AbstractC11121j1.m20416b(interfaceC4197aMo2099d3.getBlob(i71))), i46, enumC13024aM20418d2, j24, j25, j26, j27, z15, enumC13039h0M20420f2, i55, i57, j28, i59, i61, strMo2055H8, boolValueOf2));
                        iM19342d63 = i68;
                        iM19342d64 = i69;
                        iM19342d65 = i70;
                        iM19342d47 = i44;
                        iM19342d34 = i48;
                        iM19342d35 = i47;
                        iM19342d36 = i51;
                        iM19342d48 = i49;
                        iM19342d46 = i45;
                        break;
                    }
                    return arrayList3;
                } finally {
                    interfaceC4197aMo2099d3.close();
                }
            case 14:
                SQLiteConnection _connection5 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection5, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d4 = _connection5.mo2099d0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (interfaceC4197aMo2099d4.step()) {
                        arrayList4.add(interfaceC4197aMo2099d4.mo2055H(0));
                    }
                    interfaceC4197aMo2099d4.close();
                    return arrayList4;
                } catch (Throwable th6) {
                    interfaceC4197aMo2099d4.close();
                    throw th6;
                }
            case 15:
                return m11447a(obj);
            case 16:
                SQLiteConnection _connection6 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection6, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d5 = _connection6.mo2099d0("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    int i72 = interfaceC4197aMo2099d5.step() ? (int) interfaceC4197aMo2099d5.getLong(0) : 0;
                    interfaceC4197aMo2099d5.close();
                    return Integer.valueOf(i72);
                } catch (Throwable th7) {
                    interfaceC4197aMo2099d5.close();
                    throw th7;
                }
            case 17:
                SQLiteConnection _connection7 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection7, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d6 = _connection7.mo2099d0("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    if (interfaceC4197aMo2099d6.step()) {
                        z9 = ((int) interfaceC4197aMo2099d6.getLong(0)) != 0;
                    } else {
                        z9 = false;
                    }
                    interfaceC4197aMo2099d6.close();
                    return Boolean.valueOf(z9);
                } catch (Throwable th8) {
                    interfaceC4197aMo2099d6.close();
                    throw th8;
                }
            case 18:
                return m11448d(obj);
            case 19:
                SQLiteConnection _connection8 = (SQLiteConnection) obj;
                AbstractC6405j.m14278f(_connection8, "_connection");
                InterfaceC4197a interfaceC4197aMo2099d7 = _connection8.mo2099d0("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    interfaceC4197aMo2099d7.step();
                    return Integer.valueOf(AbstractC10078c0.m19333b(_connection8));
                } finally {
                    interfaceC4197aMo2099d7.close();
                }
            case 20:
                InterfaceC12160j it4 = (InterfaceC12160j) obj;
                int i73 = MembershipExtractor.f17459b;
                AbstractC6405j.m14278f(it4, "it");
                return ((C12161k) it4).m21637c();
            case 21:
                InterfaceC12160j it5 = (InterfaceC12160j) obj;
                int i74 = MembershipExtractor.f17459b;
                AbstractC6405j.m14278f(it5, "it");
                return ((C12161k) it5).m21637c();
            case 22:
                return VexFwkPortraitBokehEffect.configure$lambda$1((VexFwkPortraitBokehEffect) obj);
            case 23:
                return VexFwkPortraitBokehEffect.configure$lambda$1$lambda$0((VexFwkSessionConfigRequest.Builder) obj);
            case 24:
                ((Boolean) obj).getClass();
                return unit;
            case 25:
                int i75 = PreInteractionView.f12752v2;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 26:
                int i76 = PreInteractionView.f12752v2;
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 27:
                int i77 = PreInteractionView.f12752v2;
                AbstractC6405j.m14278f((AbstractCapsuleAdaptor) obj, "it");
                return unit;
            case 28:
                View it6 = (View) obj;
                int i78 = TextExtractionView.f12798b;
                AbstractC6405j.m14278f(it6, "it");
                return Boolean.valueOf(it6.getVisibility() == 0);
            default:
                int i79 = TextExtractionView.f12798b;
                AbstractC6405j.m14278f((Canvas) obj, "it");
                return unit;
        }
    }
}
