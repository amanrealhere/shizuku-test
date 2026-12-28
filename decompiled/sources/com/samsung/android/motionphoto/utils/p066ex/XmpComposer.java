package com.samsung.android.motionphoto.utils.p066ex;

import java.io.FileDescriptor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0007H&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J0\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH&¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/XmpComposer;", "", "calculateXmp", "Lcom/samsung/android/motionphoto/utils/ex/XMPInformation;", "fd", "Ljava/io/FileDescriptor;", "completeXmp", "", "timestamp", "", "removeXmp", "reserveXmp", "xmpSize", "", "hasHdr", "", "writeXmp", "primary_itemLength", "primary_itemPadding", "second_itemLength", "second_itemPadding", "duration", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public interface XmpComposer {
    XMPInformation calculateXmp(FileDescriptor fd2);

    void completeXmp(FileDescriptor fd2, long timestamp);

    void removeXmp();

    void reserveXmp(int xmpSize, boolean hasHdr);

    void writeXmp(long primary_itemLength, int primary_itemPadding, long second_itemLength, int second_itemPadding, long duration);
}
