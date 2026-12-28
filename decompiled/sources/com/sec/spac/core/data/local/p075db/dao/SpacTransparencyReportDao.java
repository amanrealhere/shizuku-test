package com.sec.spac.core.data.local.p075db.dao;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u0010J:\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH§@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u001d\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\u00020\u000b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\bH§@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010#\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0097@¢\u0006\u0002\u0010\u001eJ\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010%\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\u001eJ$\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u000bH§@¢\u0006\u0002\u0010(¨\u0006)"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/SpacTransparencyReportDao;", "", "insert", "", "model", "Lcom/sec/spac/core/data/local/db/model/SpacTransparencyReportLogModel;", "(Lcom/sec/spac/core/data/local/db/model/SpacTransparencyReportLogModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markSucceeded", "", "requestId", "", "completedAtEpochMillis", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "(Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markFailed", "errorCode", "errorMessage", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAttestations", "attestationsJson", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExtensionConst.VALUE_SCS_OP_CLEAR, "deleteOlderThan", "cutoffTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentRequestIds", "maxCount", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExcessRecordsExcept", "recentIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCount", "deleteExcessRecords", "getLimited", "limit", "getLimitedSince", "sinceEpochMillis", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpacTransparencyReportDao {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:29:0x0072  */
        /* JADX WARN: Code duplicated, block: B:32:0x007e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object deleteExcessRecords(SpacTransparencyReportDao spacTransparencyReportDao, int i11, Continuation<? super Integer> continuation) {
            C33311 c33311;
            List<String> list;
            Object objDeleteExcessRecordsExcept;
            if (continuation instanceof C33311) {
                c33311 = (C33311) continuation;
                int i12 = c33311.label;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    c33311.label = i12 - Integer.MIN_VALUE;
                } else {
                    c33311 = new C33311(continuation);
                }
            } else {
                c33311 = new C33311(continuation);
            }
            Object count = c33311.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i13 = c33311.label;
            if (i13 == 0) {
                AbstractC11267qe.m20542b(count);
                c33311.L$0 = spacTransparencyReportDao;
                c33311.I$0 = i11;
                c33311.label = 1;
                count = spacTransparencyReportDao.getCount(c33311);
                if (count != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i13 == 1) {
                i11 = c33311.I$0;
                spacTransparencyReportDao = (SpacTransparencyReportDao) c33311.L$0;
                AbstractC11267qe.m20542b(count);
            } else {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(count);
                    return count;
                }
                spacTransparencyReportDao = (SpacTransparencyReportDao) c33311.L$0;
                AbstractC11267qe.m20542b(count);
            }
            list = (List) count;
            if (!list.isEmpty()) {
                c33311.L$0 = null;
                c33311.label = 3;
                objDeleteExcessRecordsExcept = spacTransparencyReportDao.deleteExcessRecordsExcept(list, c33311);
                if (objDeleteExcessRecordsExcept != enumC9174a) {
                    return enumC9174a;
                }
                return objDeleteExcessRecordsExcept;
            }
            return new Integer(0);
            if (((Number) count).intValue() > i11) {
                c33311.L$0 = spacTransparencyReportDao;
                c33311.label = 2;
                count = spacTransparencyReportDao.getRecentRequestIds(i11, c33311);
                if (count != enumC9174a) {
                    list = (List) count;
                    if (!list.isEmpty()) {
                        c33311.L$0 = null;
                        c33311.label = 3;
                        objDeleteExcessRecordsExcept = spacTransparencyReportDao.deleteExcessRecordsExcept(list, c33311);
                        if (objDeleteExcessRecordsExcept != enumC9174a) {
                            return objDeleteExcessRecordsExcept;
                        }
                    }
                }
                return enumC9174a;
            }
            return new Integer(0);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.SpacTransparencyReportDao$deleteExcessRecords$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.SpacTransparencyReportDao$DefaultImpls", m18691f = "SpacTransparencyReportDao.kt", m18692l = {74, 76, 78}, m18693m = "deleteExcessRecords")
    public static final class C33311 extends AbstractC9529c {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33311(Continuation<? super C33311> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.deleteExcessRecords(null, 0, this);
        }
    }

    Object clear(Continuation<? super Integer> continuation);

    Object deleteExcessRecords(int i11, Continuation<? super Integer> continuation);

    Object deleteExcessRecordsExcept(List<String> list, Continuation<? super Integer> continuation);

    Object deleteOlderThan(long j11, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<SpacTransparencyReportLogModel>> continuation);

    Object getCount(Continuation<? super Integer> continuation);

    Object getLimited(int i11, Continuation<? super List<SpacTransparencyReportLogModel>> continuation);

    Object getLimitedSince(long j11, int i11, Continuation<? super List<SpacTransparencyReportLogModel>> continuation);

    Object getRecentRequestIds(int i11, Continuation<? super List<String>> continuation);

    Object insert(SpacTransparencyReportLogModel spacTransparencyReportLogModel, Continuation<? super Long> continuation);

    Object markFailed(String str, long j11, String str2, Integer num, String str3, Continuation<? super Integer> continuation);

    Object markSucceeded(String str, long j11, String str2, Continuation<? super Integer> continuation);

    Object setAttestations(String str, String str2, Continuation<? super Integer> continuation);
}
