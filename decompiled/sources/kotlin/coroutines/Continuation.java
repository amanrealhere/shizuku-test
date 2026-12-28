package kotlin.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lkotlin/coroutines/Continuation;", "T", "", "kotlin-stdlib"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface Continuation<T> {
    CoroutineContext getContext();

    void resumeWith(Object obj);
}
