package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.FPTModel;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\ba\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003H§@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/FPTDao;", "", "getFirst", "Lcom/sec/spac/core/data/local/db/model/FPTModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirstInternal", "insert", "", "fptModel", "(Lcom/sec/spac/core/data/local/db/model/FPTModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "", "deleteExpiredFpts", "currentTimeSeconds", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface FPTDao {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static Object getFirst(FPTDao fPTDao, Continuation<? super FPTModel> continuation) {
            C33071 c33071;
            if (continuation instanceof C33071) {
                c33071 = (C33071) continuation;
                int i11 = c33071.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c33071.label = i11 - Integer.MIN_VALUE;
                } else {
                    c33071 = new C33071(continuation);
                }
            } else {
                c33071 = new C33071(continuation);
            }
            Object obj = c33071.result;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c33071.label;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                long epochSecond = Instant.now().getEpochSecond();
                c33071.L$0 = fPTDao;
                c33071.label = 1;
                if (fPTDao.deleteExpiredFpts(epochSecond, c33071) != enumC9174a) {
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            fPTDao = (FPTDao) c33071.L$0;
            AbstractC11267qe.m20542b(obj);
            c33071.L$0 = null;
            c33071.label = 2;
            Object firstInternal = fPTDao.getFirstInternal(c33071);
            return firstInternal == enumC9174a ? enumC9174a : firstInternal;
        }
    }

    /* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.FPTDao$getFirst$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.db.dao.FPTDao$DefaultImpls", m18691f = "FPTDao.kt", m18692l = {20, 21}, m18693m = "getFirst")
    public static final class C33071 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C33071(Continuation<? super C33071> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.getFirst(null, this);
        }
    }

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteExpiredFpts(long j11, Continuation<? super Integer> continuation);

    Object getFirst(Continuation<? super FPTModel> continuation);

    Object getFirstInternal(Continuation<? super FPTModel> continuation);

    Object insert(FPTModel fPTModel, Continuation<? super Long> continuation);
}
