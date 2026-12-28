package com.sec.spac.core.data.local.p075db.dao;

import ai.C0261d;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1699a;
import cg.C1701c;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p004a3.AbstractC0073a;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10111f0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacTransparencyReportDao_Impl implements SpacTransparencyReportDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfSpacTransparencyReportLogModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.SpacTransparencyReportDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `spac_transparency_report_request_log` (`request_id`,`created_at_epoch_millis`,`completed_at_epoch_millis`,`operation`,`workload_type`,`model`,`stream`,`execution_environment`,`input_json`,`inference_parameters_json`,`status`,`error_code`,`error_message`,`attestations_json`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, SpacTransparencyReportLogModel spacTransparencyReportLogModel) {
            if (spacTransparencyReportLogModel.getRequestId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, spacTransparencyReportLogModel.getRequestId());
            }
            interfaceC4197a.bindLong(2, spacTransparencyReportLogModel.getCreatedAtEpochMillis());
            if (spacTransparencyReportLogModel.getCompletedAtEpochMillis() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.bindLong(3, spacTransparencyReportLogModel.getCompletedAtEpochMillis().longValue());
            }
            if (spacTransparencyReportLogModel.getOperation() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, spacTransparencyReportLogModel.getOperation());
            }
            if (spacTransparencyReportLogModel.getWorkloadType() == null) {
                interfaceC4197a.bindNull(5);
            } else {
                interfaceC4197a.mo2056u(5, spacTransparencyReportLogModel.getWorkloadType());
            }
            if (spacTransparencyReportLogModel.getModel() == null) {
                interfaceC4197a.bindNull(6);
            } else {
                interfaceC4197a.mo2056u(6, spacTransparencyReportLogModel.getModel());
            }
            interfaceC4197a.bindLong(7, spacTransparencyReportLogModel.getStream() ? 1L : 0L);
            if (spacTransparencyReportLogModel.getExecutionEnvironment() == null) {
                interfaceC4197a.bindNull(8);
            } else {
                interfaceC4197a.mo2056u(8, spacTransparencyReportLogModel.getExecutionEnvironment());
            }
            if (spacTransparencyReportLogModel.getInputJson() == null) {
                interfaceC4197a.bindNull(9);
            } else {
                interfaceC4197a.mo2056u(9, spacTransparencyReportLogModel.getInputJson());
            }
            if (spacTransparencyReportLogModel.getInferenceParametersJson() == null) {
                interfaceC4197a.bindNull(10);
            } else {
                interfaceC4197a.mo2056u(10, spacTransparencyReportLogModel.getInferenceParametersJson());
            }
            if (spacTransparencyReportLogModel.getStatus() == null) {
                interfaceC4197a.bindNull(11);
            } else {
                interfaceC4197a.mo2056u(11, spacTransparencyReportLogModel.getStatus());
            }
            if (spacTransparencyReportLogModel.getErrorCode() == null) {
                interfaceC4197a.bindNull(12);
            } else {
                interfaceC4197a.bindLong(12, spacTransparencyReportLogModel.getErrorCode().intValue());
            }
            if (spacTransparencyReportLogModel.getErrorMessage() == null) {
                interfaceC4197a.bindNull(13);
            } else {
                interfaceC4197a.mo2056u(13, spacTransparencyReportLogModel.getErrorMessage());
            }
            if (spacTransparencyReportLogModel.getAttestationsJson() == null) {
                interfaceC4197a.bindNull(14);
            } else {
                interfaceC4197a.mo2056u(14, spacTransparencyReportLogModel.getAttestationsJson());
            }
        }
    };

    public SpacTransparencyReportDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$clear$10(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM spac_transparency_report_request_log");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$deleteExcessRecords$1(int i11, Continuation continuation) {
        return SpacTransparencyReportDao.DefaultImpls.deleteExcessRecords(this, i11, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteExcessRecordsExcept$12(String str, List list, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0(str);
        try {
            Iterator it = list.iterator();
            int i11 = 1;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null) {
                    interfaceC4197aMo2099d0.bindNull(i11);
                } else {
                    interfaceC4197aMo2099d0.mo2056u(i11, str2);
                }
                i11++;
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteOlderThan$11(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM spac_transparency_report_request_log WHERE created_at_epoch_millis <= ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAll$2(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM spac_transparency_report_request_log ORDER BY created_at_epoch_millis DESC");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IParameterKey.REQUEST_ID);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "created_at_epoch_millis");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "completed_at_epoch_millis");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "operation");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "workload_type");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "stream");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "execution_environment");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "input_json");
            int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "inference_parameters_json");
            int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
            int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_code");
            int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_message");
            int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "attestations_json");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                int i11 = iM19342d2;
                int i12 = iM19342d3;
                arrayList.add(new SpacTransparencyReportLogModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3)), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d5), interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6), ((int) interfaceC4197aMo2099d0.getLong(iM19342d7)) != 0, interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d8), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9), interfaceC4197aMo2099d0.isNull(iM19342d10) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d10), interfaceC4197aMo2099d0.isNull(iM19342d11) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d11), interfaceC4197aMo2099d0.isNull(iM19342d12) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(iM19342d12)), interfaceC4197aMo2099d0.isNull(iM19342d13) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d13), interfaceC4197aMo2099d0.isNull(iM19342d14) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d14)));
                iM19342d2 = i11;
                iM19342d3 = i12;
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCount$4(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT COUNT(*) FROM spac_transparency_report_request_log");
        try {
            return (!interfaceC4197aMo2099d0.step() || interfaceC4197aMo2099d0.isNull(0)) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(0));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getLimited$5(int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM spac_transparency_report_request_log ORDER BY created_at_epoch_millis DESC LIMIT ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, i11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IParameterKey.REQUEST_ID);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "created_at_epoch_millis");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "completed_at_epoch_millis");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "operation");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "workload_type");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "stream");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "execution_environment");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "input_json");
            int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "inference_parameters_json");
            int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
            int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_code");
            int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_message");
            int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "attestations_json");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                int i12 = iM19342d;
                int i13 = iM19342d2;
                arrayList.add(new SpacTransparencyReportLogModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3)), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d5), interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6), ((int) interfaceC4197aMo2099d0.getLong(iM19342d7)) != 0, interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d8), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9), interfaceC4197aMo2099d0.isNull(iM19342d10) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d10), interfaceC4197aMo2099d0.isNull(iM19342d11) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d11), interfaceC4197aMo2099d0.isNull(iM19342d12) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(iM19342d12)), interfaceC4197aMo2099d0.isNull(iM19342d13) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d13), interfaceC4197aMo2099d0.isNull(iM19342d14) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d14)));
                iM19342d = i12;
                iM19342d2 = i13;
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getLimitedSince$6(long j11, int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM spac_transparency_report_request_log WHERE created_at_epoch_millis >= ? ORDER BY created_at_epoch_millis DESC LIMIT ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.bindLong(2, i11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IParameterKey.REQUEST_ID);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "created_at_epoch_millis");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "completed_at_epoch_millis");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "operation");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "workload_type");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "stream");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "execution_environment");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "input_json");
            int iM19342d10 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "inference_parameters_json");
            int iM19342d11 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
            int iM19342d12 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_code");
            int iM19342d13 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "error_message");
            int iM19342d14 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "attestations_json");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                int i12 = iM19342d;
                int i13 = iM19342d2;
                arrayList.add(new SpacTransparencyReportLogModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3)), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d5), interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6), ((int) interfaceC4197aMo2099d0.getLong(iM19342d7)) != 0, interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d8), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9), interfaceC4197aMo2099d0.isNull(iM19342d10) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d10), interfaceC4197aMo2099d0.isNull(iM19342d11) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d11), interfaceC4197aMo2099d0.isNull(iM19342d12) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(iM19342d12)), interfaceC4197aMo2099d0.isNull(iM19342d13) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d13), interfaceC4197aMo2099d0.isNull(iM19342d14) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d14)));
                iM19342d = i12;
                iM19342d2 = i13;
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getRecentRequestIds$3(int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT request_id FROM spac_transparency_report_request_log ORDER BY created_at_epoch_millis DESC LIMIT ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, i11);
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(interfaceC4197aMo2099d0.isNull(0) ? null : interfaceC4197aMo2099d0.mo2055H(0));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(SpacTransparencyReportLogModel spacTransparencyReportLogModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfSpacTransparencyReportLogModel.insertAndReturnId(sQLiteConnection, spacTransparencyReportLogModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$markFailed$8(long j11, String str, Integer num, String str2, String str3, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("UPDATE spac_transparency_report_request_log SET completed_at_epoch_millis = ?, status = ?, error_code = ?, error_message = ? WHERE request_id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str);
            }
            if (num == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.bindLong(3, num.intValue());
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(4);
            } else {
                interfaceC4197aMo2099d0.mo2056u(4, str2);
            }
            if (str3 == null) {
                interfaceC4197aMo2099d0.bindNull(5);
            } else {
                interfaceC4197aMo2099d0.mo2056u(5, str3);
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$markSucceeded$7(long j11, String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("UPDATE spac_transparency_report_request_log SET completed_at_epoch_millis = ?, status = ?, error_code = NULL, error_message = NULL WHERE request_id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.mo2056u(3, str2);
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$setAttestations$9(String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("UPDATE spac_transparency_report_request_log SET attestations_json = ? WHERE request_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str2);
            }
            interfaceC4197aMo2099d0.step();
            Integer numValueOf = Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
            interfaceC4197aMo2099d0.close();
            return numValueOf;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object clear(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(28), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object deleteExcessRecords(int i11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19576d(this.__db, new C3361v(i11, 0, this), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object deleteExcessRecordsExcept(List<String> list, Continuation<? super Integer> continuation) {
        StringBuilder sbM170v = AbstractC0073a.m170v("DELETE FROM spac_transparency_report_request_log WHERE request_id NOT IN (");
        AbstractC10111f0.m19353a(list.size(), sbM170v);
        sbM170v.append(")");
        return AbstractC10319z.m19577e(this.__db, false, true, new C3362w(0, sbM170v.toString(), list), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object deleteOlderThan(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(12, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object getAll(Continuation<? super List<SpacTransparencyReportLogModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(26), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object getCount(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(27), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object getLimited(int i11, Continuation<? super List<SpacTransparencyReportLogModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3247b(i11, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object getLimitedSince(final long j11, final int i11, Continuation<? super List<SpacTransparencyReportLogModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new Function1() { // from class: com.sec.spac.core.data.local.db.dao.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpacTransparencyReportDao_Impl.lambda$getLimitedSince$6(j11, i11, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object getRecentRequestIds(int i11, Continuation<? super List<String>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3247b(i11, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object insert(SpacTransparencyReportLogModel spacTransparencyReportLogModel, Continuation<? super Long> continuation) {
        spacTransparencyReportLogModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C0261d(6, this, spacTransparencyReportLogModel), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object markFailed(String str, long j11, String str2, Integer num, String str3, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3360u(j11, str2, num, str3, str), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object markSucceeded(String str, long j11, String str2, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3345f(2, j11, str2, str), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao
    public Object setAttestations(String str, String str2, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1699a(str2, str, 5), continuation);
    }
}
