package com.sec.spac.core.data.local.p075db.dao;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\b\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0097@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u0005H\u0097@¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\tH\u0097@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000e\u001a\u00020\u0003H\u0097@¢\u0006\u0002\u0010\nJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0015\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001a\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\tH§@¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bH§@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\tH§@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\"\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bH§@¢\u0006\u0002\u0010\u001fJ\u0016\u0010#\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\tH§@¢\u0006\u0002\u0010\u001dJ\u0016\u0010$\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010%\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u000e\u0010(\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\n¨\u0006)"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/OTTDao;", "", "deleteExpiredOtts", "", "currentTimeSeconds", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "Lcom/sec/spac/core/data/local/db/model/OTTModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "id", "getFirst", "getCount", "getAllInternal", "getByIdInternal", "getFirstInternal", "getFirstForLttInternal", "lttId", "getCountForLttInternal", "deleteOrphanedOtts", "getFirstForLtt", "getCountForLtt", "getMaxTtlForLttInternal", "getMaxTtlForLtt", "getCountInternal", "insert", "ottModel", "(Lcom/sec/spac/core/data/local/db/model/OTTModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "updateAll", "delete", "deleteById", "deleteByLttId", "deleteAllExceptLtt", "keepLttId", "deleteAll", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface OTTDao {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getAll(OTTDao oTTDao, Continuation<? super List<OTTModel>> continuation) {
            C33181 c33181;
            if (continuation instanceof C33181) {
                c33181 = (C33181) continuation;
                int i11 = c33181.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33181.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33181 = new C33181(continuation);
                }
            } else {
                c33181 = new C33181(continuation);
            }
            Object obj = c33181.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33181.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33181.L$0 = oTTDao;
                c33181.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33181) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            oTTDao = (OTTDao) c33181.L$0;
            AbstractC11267qe.m20542b(obj);
            c33181.L$0 = null;
            c33181.label = 2;
            Object allInternal = oTTDao.getAllInternal(c33181);
            return allInternal == enumC9174a ? enumC9174a : allInternal;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getById(OTTDao oTTDao, long j11, Continuation<? super List<OTTModel>> continuation) {
            C33191 c33191;
            if (continuation instanceof C33191) {
                c33191 = (C33191) continuation;
                int i11 = c33191.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33191.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33191 = new C33191(continuation);
                }
            } else {
                c33191 = new C33191(continuation);
            }
            Object obj = c33191.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33191.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33191.L$0 = oTTDao;
                c33191.J$0 = j11;
                c33191.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33191) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            j11 = c33191.J$0;
            oTTDao = (OTTDao) c33191.L$0;
            AbstractC11267qe.m20542b(obj);
            c33191.L$0 = null;
            c33191.label = 2;
            Object byIdInternal = oTTDao.getByIdInternal(j11, c33191);
            return byIdInternal == enumC9174a ? enumC9174a : byIdInternal;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getCount(OTTDao oTTDao, Continuation<? super Integer> continuation) {
            C33201 c33201;
            if (continuation instanceof C33201) {
                c33201 = (C33201) continuation;
                int i11 = c33201.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33201.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33201 = new C33201(continuation);
                }
            } else {
                c33201 = new C33201(continuation);
            }
            Object obj = c33201.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33201.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33201.L$0 = oTTDao;
                c33201.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33201) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            oTTDao = (OTTDao) c33201.L$0;
            AbstractC11267qe.m20542b(obj);
            c33201.L$0 = null;
            c33201.label = 2;
            Object countInternal = oTTDao.getCountInternal(c33201);
            return countInternal == enumC9174a ? enumC9174a : countInternal;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getCountForLtt(OTTDao oTTDao, long j11, Continuation<? super Integer> continuation) {
            C33211 c33211;
            OTTDao oTTDao2;
            long j12;
            Object countForLttInternal;
            if (continuation instanceof C33211) {
                c33211 = (C33211) continuation;
                int i11 = c33211.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33211.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33211 = new C33211(continuation);
                }
            } else {
                c33211 = new C33211(continuation);
            }
            Object obj = c33211.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33211.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33211.L$0 = oTTDao;
                c33211.J$0 = j11;
                c33211.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33211) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                j11 = c33211.J$0;
                oTTDao = (OTTDao) c33211.L$0;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                j12 = c33211.J$0;
                oTTDao2 = (OTTDao) c33211.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            c33211.L$0 = null;
            c33211.label = 3;
            countForLttInternal = oTTDao2.getCountForLttInternal(j12, c33211);
            if (countForLttInternal != enumC9174a) {
                return enumC9174a;
            }
            return countForLttInternal;
            c33211.L$0 = oTTDao;
            c33211.J$0 = j11;
            c33211.label = 2;
            if (oTTDao.deleteOrphanedOtts(c33211) != enumC9174a) {
                oTTDao2 = oTTDao;
                j12 = j11;
                c33211.L$0 = null;
                c33211.label = 3;
                countForLttInternal = oTTDao2.getCountForLttInternal(j12, c33211);
                if (countForLttInternal != enumC9174a) {
                    return countForLttInternal;
                }
            }
            return enumC9174a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getFirst(OTTDao oTTDao, Continuation<? super OTTModel> continuation) {
            C33221 c33221;
            if (continuation instanceof C33221) {
                c33221 = (C33221) continuation;
                int i11 = c33221.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33221.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33221 = new C33221(continuation);
                }
            } else {
                c33221 = new C33221(continuation);
            }
            Object obj = c33221.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33221.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33221.L$0 = oTTDao;
                c33221.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33221) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            oTTDao = (OTTDao) c33221.L$0;
            AbstractC11267qe.m20542b(obj);
            c33221.L$0 = null;
            c33221.label = 2;
            Object firstInternal = oTTDao.getFirstInternal(c33221);
            return firstInternal == enumC9174a ? enumC9174a : firstInternal;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getFirstForLtt(OTTDao oTTDao, long j11, Continuation<? super OTTModel> continuation) {
            C33231 c33231;
            OTTDao oTTDao2;
            long j12;
            Object firstForLttInternal;
            if (continuation instanceof C33231) {
                c33231 = (C33231) continuation;
                int i11 = c33231.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33231.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33231 = new C33231(continuation);
                }
            } else {
                c33231 = new C33231(continuation);
            }
            Object obj = c33231.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33231.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33231.L$0 = oTTDao;
                c33231.J$0 = j11;
                c33231.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33231) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                j11 = c33231.J$0;
                oTTDao = (OTTDao) c33231.L$0;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                j12 = c33231.J$0;
                oTTDao2 = (OTTDao) c33231.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            c33231.L$0 = null;
            c33231.label = 3;
            firstForLttInternal = oTTDao2.getFirstForLttInternal(j12, c33231);
            if (firstForLttInternal != enumC9174a) {
                return enumC9174a;
            }
            return firstForLttInternal;
            c33231.L$0 = oTTDao;
            c33231.J$0 = j11;
            c33231.label = 2;
            if (oTTDao.deleteOrphanedOtts(c33231) != enumC9174a) {
                oTTDao2 = oTTDao;
                j12 = j11;
                c33231.L$0 = null;
                c33231.label = 3;
                firstForLttInternal = oTTDao2.getFirstForLttInternal(j12, c33231);
                if (firstForLttInternal != enumC9174a) {
                    return firstForLttInternal;
                }
            }
            return enumC9174a;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getMaxTtlForLtt(OTTDao oTTDao, long j11, Continuation<? super Long> continuation) {
            C33241 c33241;
            OTTDao oTTDao2;
            long j12;
            Object maxTtlForLttInternal;
            if (continuation instanceof C33241) {
                c33241 = (C33241) continuation;
                int i11 = c33241.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33241.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33241 = new C33241(continuation);
                }
            } else {
                c33241 = new C33241(continuation);
            }
            Object obj = c33241.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33241.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33241.L$0 = oTTDao;
                c33241.J$0 = j11;
                c33241.label = 1;
                if (oTTDao.deleteExpiredOtts(epochSecond, c33241) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                j11 = c33241.J$0;
                oTTDao = (OTTDao) c33241.L$0;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                j12 = c33241.J$0;
                oTTDao2 = (OTTDao) c33241.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            c33241.L$0 = null;
            c33241.label = 3;
            maxTtlForLttInternal = oTTDao2.getMaxTtlForLttInternal(j12, c33241);
            if (maxTtlForLttInternal != enumC9174a) {
                return enumC9174a;
            }
            return maxTtlForLttInternal;
            c33241.L$0 = oTTDao;
            c33241.J$0 = j11;
            c33241.label = 2;
            if (oTTDao.deleteOrphanedOtts(c33241) != enumC9174a) {
                oTTDao2 = oTTDao;
                j12 = j11;
                c33241.L$0 = null;
                c33241.label = 3;
                maxTtlForLttInternal = oTTDao2.getMaxTtlForLttInternal(j12, c33241);
                if (maxTtlForLttInternal != enumC9174a) {
                    return maxTtlForLttInternal;
                }
            }
            return enumC9174a;
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getAll$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {19, 20}, m18693m = "getAll")
    public static final class C33181 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33181(Continuation<? super C33181> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getAll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getById$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {25, 26}, m18693m = "getById")
    public static final class C33191 extends AbstractC9529c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33191(Continuation<? super C33191> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getById(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getCount$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {37, 38}, m18693m = "getCount")
    public static final class C33201 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33201(Continuation<? super C33201> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getCount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getCountForLtt$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {HeicXMPComposer.HEIC_SEF_XMP_PADDING, 68, Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER}, m18693m = "getCountForLtt")
    public static final class C33211 extends AbstractC9529c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33211(Continuation<? super C33211> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getCountForLtt(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getFirst$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {31, 32}, m18693m = "getFirst")
    public static final class C33221 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33221(Continuation<? super C33221> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getFirst(null, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getFirstForLtt$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER, Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER}, m18693m = "getFirstForLtt")
    public static final class C33231 extends AbstractC9529c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33231(Continuation<? super C33231> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getFirstForLtt(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.OTTDao$getMaxTtlForLtt$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.OTTDao$DefaultImpls", m18691f = "OTTDao.kt", m18692l = {81, 82, 83}, m18693m = "getMaxTtlForLtt")
    public static final class C33241 extends AbstractC9529c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33241(Continuation<? super C33241> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getMaxTtlForLtt(null, 0L, this);
        }
    }

    Object delete(OTTModel oTTModel, Continuation<? super Unit> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteAllExceptLtt(long j11, Continuation<? super Integer> continuation);

    Object deleteById(long j11, Continuation<? super Integer> continuation);

    Object deleteByLttId(long j11, Continuation<? super Integer> continuation);

    Object deleteExpiredOtts(long j11, Continuation<? super Integer> continuation);

    Object deleteOrphanedOtts(Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<OTTModel>> continuation);

    Object getAllInternal(Continuation<? super List<OTTModel>> continuation);

    Object getById(long j11, Continuation<? super List<OTTModel>> continuation);

    Object getByIdInternal(long j11, Continuation<? super List<OTTModel>> continuation);

    Object getCount(Continuation<? super Integer> continuation);

    Object getCountForLtt(long j11, Continuation<? super Integer> continuation);

    Object getCountForLttInternal(long j11, Continuation<? super Integer> continuation);

    Object getCountInternal(Continuation<? super Integer> continuation);

    Object getFirst(Continuation<? super OTTModel> continuation);

    Object getFirstForLtt(long j11, Continuation<? super OTTModel> continuation);

    Object getFirstForLttInternal(long j11, Continuation<? super OTTModel> continuation);

    Object getFirstInternal(Continuation<? super OTTModel> continuation);

    Object getMaxTtlForLtt(long j11, Continuation<? super Long> continuation);

    Object getMaxTtlForLttInternal(long j11, Continuation<? super Long> continuation);

    Object insert(OTTModel oTTModel, Continuation<? super Long> continuation);

    Object insertAll(List<OTTModel> list, Continuation<? super List<Long>> continuation);

    Object update(OTTModel oTTModel, Continuation<? super Unit> continuation);

    Object updateAll(List<OTTModel> list, Continuation<? super Integer> continuation);
}
