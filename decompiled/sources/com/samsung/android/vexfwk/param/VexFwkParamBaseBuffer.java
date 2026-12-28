package com.samsung.android.vexfwk.param;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0004¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "T", "Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "<init>", "()V", "from", "data", "", "([B)Ljava/lang/Object;", "to", "value", "(Ljava/lang/Object;)[B", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "toBuffer", "(Ljava/lang/Object;)Ljava/nio/ByteBuffer;", "wrapBuffer", "allocateBuffer", CaptureRoutineContract.Tool.PARAM_SIZE, "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkParamBaseBuffer<T> implements IVexFwkMetadataConverter<T> {
    private final ByteBuffer wrapBuffer(byte[] data) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(data).order(ByteOrder.nativeOrder());
        AbstractC6405j.m14277e(byteBufferOrder, "order(...)");
        return byteBufferOrder;
    }

    public final ByteBuffer allocateBuffer(int size) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(new byte[size]).order(ByteOrder.nativeOrder());
        AbstractC6405j.m14277e(byteBufferOrder, "order(...)");
        return byteBufferOrder;
    }

    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    public T from(byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        return fromBuffer(wrapBuffer(data));
    }

    public abstract T fromBuffer(ByteBuffer buffer);

    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    /* JADX INFO: renamed from: to */
    public byte[] mo9746to(T value) {
        Buffer bufferRewind = toBuffer(value).rewind();
        AbstractC6405j.m14276d(bufferRewind, "null cannot be cast to non-null type java.nio.ByteBuffer");
        byte[] bArrArray = ((ByteBuffer) bufferRewind).array();
        AbstractC6405j.m14277e(bArrArray, "array(...)");
        return bArrArray;
    }

    public abstract ByteBuffer toBuffer(T value);
}
