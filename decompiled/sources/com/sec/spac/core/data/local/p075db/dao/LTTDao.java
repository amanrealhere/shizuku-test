package com.sec.spac.core.data.local.p075db.dao;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p131ey.InterfaceC4387j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u000e\u0010\nJ\u001e\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0010\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0011\u0010\nJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0004\b\u0012\u0010\u0005J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0004\b\u0013\u0010\u0005J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0004\b\u0014\u0010\u0005J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0019\u0010\u0005J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\bH§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\bH§@¢\u0006\u0004\b\u001e\u0010\u001cJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\bH§@¢\u0006\u0004\b \u0010\u001c¨\u0006!"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/LTTDao;", "", "", "Lcom/sec/spac/core/data/local/db/model/LTTModel;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllInternal", "lttModel", "", "insert", "(Lcom/sec/spac/core/data/local/db/model/LTTModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "update", "", "updateAll", "delete", "getFirst", "getNewest", "getFirstInternal", "getNewestInternal", "Ley/j;", "getFirstFlow", "()Ley/j;", "deleteAll", "keepId", "deleteAllExcept", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "deleteById", "currentTimeSeconds", "deleteExpiredLtts", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface LTTDao {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getAll(LTTDao lTTDao, Continuation<? super List<LTTModel>> continuation) {
            C33121 c33121;
            if (continuation instanceof C33121) {
                c33121 = (C33121) continuation;
                int i11 = c33121.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33121.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33121 = new C33121(continuation);
                }
            } else {
                c33121 = new C33121(continuation);
            }
            Object obj = c33121.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33121.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33121.L$0 = lTTDao;
                c33121.label = 1;
                if (lTTDao.deleteExpiredLtts(epochSecond, c33121) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            lTTDao = (LTTDao) c33121.L$0;
            AbstractC11267qe.m20542b(obj);
            c33121.L$0 = null;
            c33121.label = 2;
            Object allInternal = lTTDao.getAllInternal(c33121);
            return allInternal == enumC9174a ? enumC9174a : allInternal;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getFirst(LTTDao lTTDao, Continuation<? super LTTModel> continuation) {
            C33131 c33131;
            if (continuation instanceof C33131) {
                c33131 = (C33131) continuation;
                int i11 = c33131.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33131.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33131 = new C33131(continuation);
                }
            } else {
                c33131 = new C33131(continuation);
            }
            Object obj = c33131.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33131.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33131.L$0 = lTTDao;
                c33131.label = 1;
                if (lTTDao.deleteExpiredLtts(epochSecond, c33131) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            lTTDao = (LTTDao) c33131.L$0;
            AbstractC11267qe.m20542b(obj);
            c33131.L$0 = null;
            c33131.label = 2;
            Object firstInternal = lTTDao.getFirstInternal(c33131);
            return firstInternal == enumC9174a ? enumC9174a : firstInternal;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getNewest(LTTDao lTTDao, Continuation<? super LTTModel> continuation) {
            C33141 c33141;
            if (continuation instanceof C33141) {
                c33141 = (C33141) continuation;
                int i11 = c33141.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33141.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33141 = new C33141(continuation);
                }
            } else {
                c33141 = new C33141(continuation);
            }
            Object obj = c33141.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33141.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33141.L$0 = lTTDao;
                c33141.label = 1;
                if (lTTDao.deleteExpiredLtts(epochSecond, c33141) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            lTTDao = (LTTDao) c33141.L$0;
            AbstractC11267qe.m20542b(obj);
            c33141.L$0 = null;
            c33141.label = 2;
            Object newestInternal = lTTDao.getNewestInternal(c33141);
            return newestInternal == enumC9174a ? enumC9174a : newestInternal;
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.LTTDao$getAll$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.LTTDao$DefaultImpls", m18691f = "LTTDao.kt", m18692l = {16, 17}, m18693m = "getAll")
    public static final class C33121 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33121(Continuation<? super C33121> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getAll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.LTTDao$getFirst$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.LTTDao$DefaultImpls", m18691f = "LTTDao.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER}, m18693m = "getFirst")
    public static final class C33131 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33131(Continuation<? super C33131> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getFirst(null, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.LTTDao$getNewest$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.LTTDao$DefaultImpls", m18691f = "LTTDao.kt", m18692l = {46, 47}, m18693m = "getNewest")
    public static final class C33141 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33141(Continuation<? super C33141> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getNewest(null, this);
        }
    }

    Object delete(LTTModel lTTModel, Continuation<? super Integer> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteAllExcept(long j11, Continuation<? super Integer> continuation);

    Object deleteById(long j11, Continuation<? super Integer> continuation);

    Object deleteExpiredLtts(long j11, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<LTTModel>> continuation);

    Object getAllInternal(Continuation<? super List<LTTModel>> continuation);

    Object getFirst(Continuation<? super LTTModel> continuation);

    InterfaceC4387j getFirstFlow();

    Object getFirstInternal(Continuation<? super LTTModel> continuation);

    Object getNewest(Continuation<? super LTTModel> continuation);

    Object getNewestInternal(Continuation<? super LTTModel> continuation);

    Object insert(LTTModel lTTModel, Continuation<? super Long> continuation);

    Object insertAll(List<LTTModel> list, Continuation<? super List<Long>> continuation);

    Object update(LTTModel lTTModel, Continuation<? super Unit> continuation);

    Object updateAll(List<LTTModel> list, Continuation<? super Integer> continuation);
}
