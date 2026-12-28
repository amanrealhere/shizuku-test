package com.samsung.android.motionphoto.utils.p066ex;

import android.media.ExifInterface;
import android.util.Log;
import aq.C0726b0;
import com.adobe.internal.xmp.XMPMeta;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9420g;
import p472u7.C10051e;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bJ\u0011\u0010#\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003H\u0083 J\u0019\u0010$\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u000eH\u0083 J\b\u0010&\u001a\u00020\u001cH\u0017J\u0018\u0010'\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\bH\u0016J0\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0014H\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/HeicXMPComposer;", "Lcom/samsung/android/motionphoto/utils/ex/XmpComposer;", "fd", "Ljava/io/FileDescriptor;", "(Ljava/io/FileDescriptor;)V", "getFd", "()Ljava/io/FileDescriptor;", "hasHDR", "", "getHasHDR", "()Z", "setHasHDR", "(Z)V", "xmpLength", "", "getXmpLength", "()I", "setXmpLength", "(I)V", "xmpPosition", "", "getXmpPosition", "()J", "setXmpPosition", "(J)V", "calculateXmp", "Lcom/samsung/android/motionphoto/utils/ex/XMPInformation;", "completeXmp", "", "timestamp", "getXmpStartPosition", "Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoVideoUtils$XMPInformation;", "iStream", "Ljava/io/FileInputStream;", "hasHdr", "native_remove_xmp_on_heic", "native_reserve_xmp_on_heic", "xmpSize", "removeXmp", "reserveXmp", "writeXmp", "primary_itemLength", "primary_itemPadding", "second_itemLength", "second_itemPadding", "duration", "Companion", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class HeicXMPComposer implements XmpComposer {
    public static final int HEIC_SEF_XMP_PADDING = 67;
    private final FileDescriptor fd;
    private boolean hasHDR;
    private int xmpLength;
    private long xmpPosition;
    private static final String TAG = "HeicXMPComposer";

    static {
        System.loadLibrary("apex_motionphoto_utils_jni.media.samsung");
    }

    public HeicXMPComposer(FileDescriptor fd2) {
        AbstractC6405j.m14278f(fd2, "fd");
        this.fd = fd2;
    }

    private final native void native_remove_xmp_on_heic(FileDescriptor fd2);

    private final native long native_reserve_xmp_on_heic(FileDescriptor fd2, int xmpSize);

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public XMPInformation calculateXmp(FileDescriptor fd2) throws IOException {
        AbstractC6405j.m14278f(fd2, "fd");
        HEIFParser hEIFParser = new HEIFParser();
        FileInputStream fileInputStream = new FileInputStream(fd2);
        fileInputStream.getChannel().position(0L);
        long videoOffset = hEIFParser.getVideoOffset(fileInputStream);
        long size = fileInputStream.getChannel().size();
        long j11 = 8;
        if (size <= videoOffset + j11) {
            return null;
        }
        return new XMPInformation((int) (videoOffset - (videoOffset - j11)), size - videoOffset);
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void completeXmp(FileDescriptor fd2, long timestamp) throws IOException, C8914b {
        AbstractC6405j.m14278f(fd2, "fd");
        XMPInformation xMPInformationCalculateXmp = calculateXmp(fd2);
        if (xMPInformationCalculateXmp == null) {
            Log.w(TAG, "Fail to get motionphoto length");
            return;
        }
        int primaryPadding = xMPInformationCalculateXmp.getPrimaryPadding();
        long motionphotoLength = xMPInformationCalculateXmp.getMotionphotoLength();
        Log.d(TAG, "primary padding:" + primaryPadding + " mpLen:" + motionphotoLength + "ts:" + timestamp);
        writeXmp(0L, primaryPadding, motionphotoLength, 0, timestamp);
    }

    public final FileDescriptor getFd() {
        return this.fd;
    }

    public final boolean getHasHDR() {
        return this.hasHDR;
    }

    public final int getXmpLength() {
        return this.xmpLength;
    }

    public final long getXmpPosition() {
        return this.xmpPosition;
    }

    public final MotionPhotoVideoUtils.XMPInformation getXmpStartPosition(FileInputStream iStream, boolean hasHdr) throws IOException {
        AbstractC6405j.m14278f(iStream, "iStream");
        HEIFParser hEIFParser = new HEIFParser();
        iStream.getChannel().position(0L);
        MotionPhotoVideoUtils.XMPInformation xmpInfo = hEIFParser.getCoverImageXMPOffsetAndSize(iStream);
        if (xmpInfo == null) {
            AbstractC6405j.m14277e(xmpInfo, "xmpInfo");
            return xmpInfo;
        }
        Log.d(TAG, "[HEIF]xmp " + xmpInfo.offset + ',' + xmpInfo.size);
        return xmpInfo;
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void removeXmp() throws IOException {
        boolean z9;
        FileInputStream fileInputStream = new FileInputStream(this.fd);
        try {
            XMPMeta xMPMetaHasHdrmap = XMPComposerKt.hasHdrmap(fileInputStream);
            if (xMPMetaHasHdrmap != null) {
                Log.d(TAG, "Found hdr");
                z9 = true;
            } else {
                z9 = false;
            }
            MotionPhotoVideoUtils.XMPInformation xmpStartPosition = getXmpStartPosition(fileInputStream, z9);
            this.xmpPosition = xmpStartPosition.offset;
            fileInputStream.getChannel().position(this.xmpPosition);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) xmpStartPosition.size);
            if (z9) {
                XMPMeta xMPMetaRecomposeXMP = xMPMetaHasHdrmap != null ? XMPComposerKt.recomposeXMP(xMPMetaHasHdrmap, MimeType.HEIC) : null;
                C10051e c10051e = new C10051e();
                c10051e.m19318g();
                c10051e.m19319h();
                byteBufferAllocate.put(AbstractC8915c.m18186a(xMPMetaRecomposeXMP, c10051e));
                while (byteBufferAllocate.hasRemaining()) {
                    byteBufferAllocate.put((byte) 32);
                }
                byteBufferAllocate.rewind();
                FileChannel channel = new FileOutputStream(this.fd).getChannel();
                try {
                    channel.position(this.xmpPosition);
                    channel.write(byteBufferAllocate);
                    channel.truncate(channel.size());
                    channel.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(channel, th2);
                        throw th3;
                    }
                }
            } else {
                native_remove_xmp_on_heic(this.fd);
            }
            fileInputStream.close();
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(fileInputStream, th4);
                throw th5;
            }
        }
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void reserveXmp(int xmpSize, boolean hasHdr) throws IOException {
        this.xmpLength = xmpSize;
        this.hasHDR = hasHdr;
        if (!hasHdr) {
            this.xmpPosition = native_reserve_xmp_on_heic(this.fd, xmpSize);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(this.fd);
        try {
            long j11 = getXmpStartPosition(fileInputStream, this.hasHDR).offset;
            this.xmpPosition = j11;
            if (j11 == 0) {
                Log.e(TAG, "[HEIC] reserveXmp, Fail to get xmp position");
            }
            fileInputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public final void setHasHDR(boolean z9) {
        this.hasHDR = z9;
    }

    public final void setXmpLength(int i11) {
        this.xmpLength = i11;
    }

    public final void setXmpPosition(long j11) {
        this.xmpPosition = j11;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [byte[], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [byte[], java.io.Serializable, java.lang.Object] */
    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void writeXmp(long primary_itemLength, int primary_itemPadding, long second_itemLength, int second_itemPadding, long duration) throws IOException, C8914b {
        XMPMeta xMPMetaComposeXMP;
        if (this.xmpPosition == 0) {
            Log.w(TAG, "xmpPosition is 0, do nothing");
            return;
        }
        if (!this.hasHDR) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.xmpLength);
            XMPMeta xMPMetaComposeXMP2 = XMPComposerKt.composeXMP(null, MimeType.HEIC, primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration, false);
            C10051e c10051e = new C10051e();
            c10051e.m19318g();
            c10051e.m19319h();
            byteBufferAllocate.put(AbstractC8915c.m18186a(xMPMetaComposeXMP2, c10051e));
            while (byteBufferAllocate.hasRemaining()) {
                byteBufferAllocate.put((byte) 32);
            }
            byteBufferAllocate.rewind();
            FileChannel channel = new FileOutputStream(this.fd).getChannel();
            try {
                channel.position(this.xmpPosition);
                channel.write(byteBufferAllocate);
                channel.close();
                return;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(channel, th2);
                    throw th3;
                }
            }
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(this.xmpLength);
        FileInputStream fileInputStream = new FileInputStream(this.fd);
        try {
            fileInputStream.getChannel().position(0L);
            ?? attributeBytes = new ExifInterface(fileInputStream).getAttributeBytes("Xmp");
            if (attributeBytes == 0) {
                Log.e(TAG, "Fail to get xmp from heic");
                fileInputStream.close();
                return;
            }
            if (attributeBytes.length > this.xmpLength) {
                Log.e(TAG, "xmp size:" + attributeBytes.length + " xmplen:" + this.xmpLength);
                fileInputStream.close();
                return;
            }
            String str = TAG;
            Log.d(str, "xmp size >" + attributeBytes.length + " xmplen >" + this.xmpLength);
            byte[] bArr = new byte[29];
            System.arraycopy(attributeBytes, 0, bArr, 0, 29);
            byte[] bytes = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
            if (Arrays.equals(bArr, bytes)) {
                Log.d(str, "contain xmp header, remove it");
                int length = attributeBytes.length - 29;
                ?? r11 = new byte[length];
                System.arraycopy(attributeBytes, 29, r11, 0, length);
                C0726b0 c0726b0 = AbstractC8915c.f37108a;
                xMPMetaComposeXMP = XMPComposerKt.composeXMP(AbstractC9420g.m18547b(r11), MimeType.HEIC, primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration, true);
            } else {
                C0726b0 c0726b1 = AbstractC8915c.f37108a;
                xMPMetaComposeXMP = XMPComposerKt.composeXMP(AbstractC9420g.m18547b(attributeBytes), MimeType.HEIC, primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration, true);
            }
            fileInputStream.close();
            C10051e c10051e2 = new C10051e();
            c10051e2.m19318g();
            c10051e2.m19319h();
            byteBufferAllocate2.put(AbstractC8915c.m18186a(xMPMetaComposeXMP, c10051e2));
            while (byteBufferAllocate2.hasRemaining()) {
                byteBufferAllocate2.put((byte) 32);
            }
            byteBufferAllocate2.rewind();
            FileChannel channel2 = new FileOutputStream(this.fd).getChannel();
            try {
                channel2.position(this.xmpPosition);
                channel2.write(byteBufferAllocate2);
                channel2.close();
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12417gd.m21935a(channel2, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12417gd.m21935a(fileInputStream, th6);
                throw th7;
            }
        }
    }
}
