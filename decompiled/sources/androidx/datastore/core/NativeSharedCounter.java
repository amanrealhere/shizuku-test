package androidx.datastore.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m14256d2 = {"Landroidx/datastore/core/NativeSharedCounter;", "", "", "fd", "nativeTruncateFile", "(I)I", "", "nativeCreateSharedCounter", "(I)J", "address", "nativeGetCounterValue", "(J)I", "nativeIncrementAndGetCounterValue", "datastore-core"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class NativeSharedCounter {
    public final native long nativeCreateSharedCounter(int fd2);

    public final native int nativeGetCounterValue(long address);

    public final native int nativeIncrementAndGetCounterValue(long address);

    public final native int nativeTruncateFile(int fd2);
}
