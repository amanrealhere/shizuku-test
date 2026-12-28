package com.samsung.android.motionphoto.utils.p066ex;

import android.media.ExifInterface;
import android.util.Log;
import aq.C0726b0;
import com.adobe.internal.xmp.XMPMeta;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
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
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\bJ\b\u0010\"\u001a\u00020\u001cH\u0017J\u0018\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\bH\u0016J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0002J0\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0014H\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/JpegXMPComposer;", "Lcom/samsung/android/motionphoto/utils/ex/XmpComposer;", "fd", "Ljava/io/FileDescriptor;", "(Ljava/io/FileDescriptor;)V", "getFd", "()Ljava/io/FileDescriptor;", "hasHDR", "", "getHasHDR", "()Z", "setHasHDR", "(Z)V", "xmpLength", "", "getXmpLength", "()I", "setXmpLength", "(I)V", "xmpPosition", "", "getXmpPosition", "()J", "setXmpPosition", "(J)V", "calculateXmp", "Lcom/samsung/android/motionphoto/utils/ex/XMPInformation;", "completeXmp", "", "timestamp", "getXmpStartPosition", "iStream", "Ljava/io/FileInputStream;", "hasHdr", "removeXmp", "reserveXmp", "xmpSize", "seekToXmpStartPosition", "writeXmp", "primary_itemLength", "primary_itemPadding", "second_itemLength", "second_itemPadding", "duration", "Companion", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class JpegXMPComposer implements XmpComposer {
    public static final int JPEG_LENGTH_SIZE = 2;
    public static final int JPEG_MARKER_SIZE = 2;
    public static final int XMP_HEADER_SIZE = 29;
    public static final int XMP_LENGTH_SIZE = 2;
    public static final int XMP_MARKER_SIZE = 2;
    private final FileDescriptor fd;
    private boolean hasHDR;
    private int xmpLength;
    private long xmpPosition;
    private static final String TAG = "JpegXMPComposer";

    public JpegXMPComposer(FileDescriptor fd2) {
        AbstractC6405j.m14278f(fd2, "fd");
        this.fd = fd2;
    }

    private final long seekToXmpStartPosition(FileInputStream iStream) throws IOException {
        int iIntValue;
        this.xmpPosition = 0L;
        byte[] bArr = new byte[2];
        iStream.getChannel().position(0L);
        iStream.read(bArr, 0, 2);
        while (iStream.read(bArr, 0, 2) > 0) {
            Integer numValueOf = Integer.valueOf(bArr[0] & 255);
            Integer numValueOf2 = Integer.valueOf(bArr[1] & 255);
            if (numValueOf.intValue() != 255) {
                throw new IllegalArgumentException("this is not valid markers");
            }
            if (numValueOf.intValue() == 255 && (208 > (iIntValue = numValueOf2.intValue()) || iIntValue >= 216)) {
                if (numValueOf2.intValue() != 225) {
                    int iIntValue2 = numValueOf2.intValue();
                    if (226 <= iIntValue2 && iIntValue2 < 240) {
                        iStream.read(bArr, 0, 2);
                        int i11 = ((bArr[0] & 255) << 8) | (255 & bArr[1]);
                        long size = iStream.getChannel().size();
                        long jPosition = iStream.getChannel().position();
                        long j11 = i11;
                        if (j11 <= size) {
                            long j12 = (jPosition - ((long) 2)) + j11;
                            if (j12 <= size) {
                                iStream.getChannel().position(j12);
                            }
                        }
                        Log.w(TAG, "marker len: " + i11 + "is larger than fsize: " + size);
                        break;
                    }
                } else {
                    long j13 = 2;
                    long jPosition2 = iStream.getChannel().position() - j13;
                    iStream.read(bArr, 0, 2);
                    int i12 = ((bArr[0] & 255) << 8) | (255 & bArr[1]);
                    String str = TAG;
                    AbstractC10177l0.m19454t(i12, "xmp length = ", str);
                    byte[] bArr2 = new byte[29];
                    iStream.read(bArr2, 0, 29);
                    byte[] bytes = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
                    AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
                    if (Arrays.equals(bArr2, bytes)) {
                        Log.d(str, "found XMP");
                        this.xmpPosition = jPosition2;
                        return jPosition2;
                    }
                    byte[] bArr3 = new byte[XMPComposerKt.EXIF_HEADER.length];
                    System.arraycopy(bArr2, 0, bArr3, 0, XMPComposerKt.EXIF_HEADER.length);
                    if (Arrays.equals(bArr3, XMPComposerKt.EXIF_HEADER)) {
                        Log.d(str, "EXIF, Not XMP");
                        iStream.getChannel().position(jPosition2 + j13 + ((long) i12));
                    } else {
                        Log.d(str, "Not EXIF, Not XMP");
                        iStream.getChannel().position(jPosition2 + 1);
                    }
                }
            }
        }
        Log.e(TAG, "Fail to seek xmp position");
        throw new IllegalStateException("malformed 'JPEG' image");
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public XMPInformation calculateXmp(FileDescriptor fd2) throws IOException {
        AbstractC6405j.m14278f(fd2, "fd");
        MotionPhotoParser motionPhotoParser = new MotionPhotoParser(fd2);
        MotionPhotoParser.DataPosition64 sefTail = motionPhotoParser.parseSefTail();
        if (sefTail == null) {
            return null;
        }
        long offset = sefTail.getOffset();
        sefTail.getLength();
        return new XMPInformation((int) (offset - motionPhotoParser.getSefStartOffset()), motionPhotoParser.getFileSize() - offset);
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void completeXmp(FileDescriptor fd2, long timestamp) throws IOException, C8914b {
        AbstractC6405j.m14278f(fd2, "fd");
        XMPInformation xMPInformationCalculateXmp = calculateXmp(fd2);
        if (xMPInformationCalculateXmp == null) {
            Log.w(TAG, "Fail to get xmpinfo");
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

    public final long getXmpStartPosition(FileInputStream iStream, boolean hasHdr) throws IOException {
        AbstractC6405j.m14278f(iStream, "iStream");
        if (hasHdr) {
            return seekToXmpStartPosition(iStream);
        }
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
        iStream.getChannel().position(0L);
        iStream.read(bArr, 0, 2);
        while (iStream.read(bArr, 0, 2) > 0) {
            Integer numValueOf = Integer.valueOf(bArr[0] & 255);
            Integer numValueOf2 = Integer.valueOf(bArr[1] & 255);
            if (numValueOf.intValue() != 255) {
                throw new IllegalArgumentException("this is not valid markers");
            }
            int iIntValue = numValueOf2.intValue();
            if (208 > iIntValue || iIntValue >= 216) {
                iStream.read(bArr, 0, 2);
                if (numValueOf2.intValue() != 221) {
                    iStream.skip(((long) (((bArr[0] & 255) << 8) | (255 & bArr[1]))) - 2);
                    if (numValueOf2.intValue() == 225) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return iStream.getChannel().position();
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
            this.xmpPosition = getXmpStartPosition(fileInputStream, z9);
            fileInputStream.getChannel().position(this.xmpPosition);
            byte[] bArr = new byte[2];
            fileInputStream.read(bArr);
            if ((bArr[0] & 255) == 255 && (bArr[1] & 255) == 225) {
                byte[] bArr2 = new byte[2];
                fileInputStream.getChannel().read(ByteBuffer.wrap(bArr2));
                int i11 = (bArr2[1] & 255) | ((bArr2[0] & 255) << 8);
                int i12 = i11 + 2;
                Log.d(TAG, "xmp size : " + i12);
                if (z9) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i12);
                    byteBufferAllocate.put((byte) -1);
                    byteBufferAllocate.put((byte) -31);
                    byteBufferAllocate.put((byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER));
                    byteBufferAllocate.put((byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER));
                    XMPMeta xMPMetaRecomposeXMP = xMPMetaHasHdrmap != null ? XMPComposerKt.recomposeXMP(xMPMetaHasHdrmap, MimeType.JPEG) : null;
                    C10051e c10051e = new C10051e();
                    c10051e.m19318g();
                    c10051e.m19319h();
                    byte[] bytes = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
                    AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
                    byteBufferAllocate.put(bytes);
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
                    long j11 = i12;
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) ((fileInputStream.getChannel().size() - this.xmpPosition) - j11));
                    fileInputStream.getChannel().position(this.xmpPosition + j11);
                    int i13 = fileInputStream.getChannel().read(byteBufferAllocateDirect);
                    if (i13 != byteBufferAllocateDirect.capacity()) {
                        throw new IllegalArgumentException(("read bytes(" + i13 + ") differ from buffer size(" + byteBufferAllocateDirect.capacity() + ')').toString());
                    }
                    byteBufferAllocateDirect.rewind();
                    FileChannel channel2 = new FileOutputStream(this.fd).getChannel();
                    try {
                        channel2.position(this.xmpPosition);
                        channel2.write(byteBufferAllocateDirect);
                        channel2.truncate(channel2.size() - j11);
                        channel2.close();
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC12417gd.m21935a(channel2, th4);
                            throw th5;
                        }
                    }
                }
            }
            fileInputStream.close();
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12417gd.m21935a(fileInputStream, th6);
                throw th7;
            }
        }
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void reserveXmp(int xmpSize, boolean hasHdr) throws IOException {
        this.xmpLength = xmpSize;
        this.hasHDR = hasHdr;
        FileInputStream fileInputStream = new FileInputStream(this.fd);
        try {
            this.xmpPosition = getXmpStartPosition(fileInputStream, this.hasHDR);
            fileInputStream.close();
            if (this.hasHDR) {
                return;
            }
            FileInputStream fileInputStream2 = new FileInputStream(this.fd);
            try {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) ((fileInputStream2.getChannel().size() - this.xmpPosition) + ((long) xmpSize)));
                byteBufferAllocateDirect.put((byte) -1);
                byteBufferAllocateDirect.put((byte) -31);
                int i11 = xmpSize - 2;
                byteBufferAllocateDirect.put((byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER));
                byteBufferAllocateDirect.put((byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER));
                byteBufferAllocateDirect.position(xmpSize);
                fileInputStream2.getChannel().position(this.xmpPosition);
                int i12 = fileInputStream2.getChannel().read(byteBufferAllocateDirect);
                Log.v(TAG, "reserveXmp: read bytes: " + i12);
                byteBufferAllocateDirect.rewind();
                fileInputStream2.close();
                FileChannel channel = new FileOutputStream(this.fd).getChannel();
                try {
                    channel.write(byteBufferAllocateDirect, this.xmpPosition);
                    AbstractC12417gd.m21935a(channel, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(channel, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12417gd.m21935a(fileInputStream2, th4);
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

    public final void setHasHDR(boolean z9) {
        this.hasHDR = z9;
    }

    public final void setXmpLength(int i11) {
        this.xmpLength = i11;
    }

    public final void setXmpPosition(long j11) {
        this.xmpPosition = j11;
    }

    /* JADX WARN: Type inference failed for: r6v12, types: [byte[], java.io.Serializable] */
    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void writeXmp(long primary_itemLength, int primary_itemPadding, long second_itemLength, int second_itemPadding, long duration) throws IOException, C8914b {
        if (!this.hasHDR) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.xmpLength);
            byteBufferAllocate.put((byte) -1);
            byteBufferAllocate.put((byte) -31);
            int i11 = this.xmpLength - 2;
            byteBufferAllocate.put((byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER));
            byteBufferAllocate.put((byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER));
            XMPMeta xMPMetaComposeXMP = XMPComposerKt.composeXMP(null, MimeType.JPEG, primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration, false);
            C10051e c10051e = new C10051e();
            c10051e.m19318g();
            c10051e.m19319h();
            byte[] bytes = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.put(AbstractC8915c.m18186a(xMPMetaComposeXMP, c10051e));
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
        byteBufferAllocate2.put((byte) -1);
        byteBufferAllocate2.put((byte) -31);
        int i12 = this.xmpLength - 2;
        byteBufferAllocate2.put((byte) ((i12 >> 8) & ScoverState.TYPE_NFC_SMART_COVER));
        byteBufferAllocate2.put((byte) (i12 & ScoverState.TYPE_NFC_SMART_COVER));
        FileInputStream fileInputStream = new FileInputStream(this.fd);
        try {
            fileInputStream.getChannel().position(0L);
            ?? attributeBytes = new ExifInterface(fileInputStream).getAttributeBytes("Xmp");
            C0726b0 c0726b0 = AbstractC8915c.f37108a;
            XMPMeta xMPMetaComposeXMP2 = XMPComposerKt.composeXMP(AbstractC9420g.m18547b(attributeBytes), MimeType.JPEG, primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration, true);
            fileInputStream.close();
            C10051e c10051e2 = new C10051e();
            c10051e2.m19318g();
            c10051e2.m19319h();
            byte[] bytes2 = Constants.XMP_HEADER.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes2, "this as java.lang.String).getBytes(charset)");
            byteBufferAllocate2.put(bytes2);
            byteBufferAllocate2.put(AbstractC8915c.m18186a(xMPMetaComposeXMP2, c10051e2));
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
