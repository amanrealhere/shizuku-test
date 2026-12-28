package com.samsung.android.motionphoto.utils.p066ex;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0001J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\t\u0010\u000f\u001a\u00020\tH\u0096\u0001J\u0019\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH\u0096\u0001J1\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/XMPParser;", "Lcom/samsung/android/motionphoto/utils/ex/XmpComposer;", "handler", "(Lcom/samsung/android/motionphoto/utils/ex/XmpComposer;)V", "calculateXmp", "Lcom/samsung/android/motionphoto/utils/ex/XMPInformation;", "fd", "Ljava/io/FileDescriptor;", "completeXmp", "", "timestamp", "", "hasHeic", "", "hasJpeg", "removeXmp", "reserveXmp", "xmpSize", "", "hasHdr", "writeXmp", "primary_itemLength", "primary_itemPadding", "second_itemLength", "second_itemPadding", "duration", "Companion", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class XMPParser implements XmpComposer {
    private static final int SIGNATURE_CHECK_SIZE = 5000;
    private final XmpComposer handler;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "XMPParser";
    private static final byte[] JPEG_SIGNATURE = {-1, -40, -1};
    private static final byte[] HEIF_TYPE_FTYP = {102, 116, 121, 112};
    private static final byte[] HEIF_BRAND_MIF1 = {109, 105, 102, 49};
    private static final byte[] HEIF_BRAND_HEIC = {104, 101, 105, 99};

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/XMPParser$Companion;", "", "()V", "HEIF_BRAND_HEIC", "", "HEIF_BRAND_MIF1", "HEIF_TYPE_FTYP", "JPEG_SIGNATURE", "SIGNATURE_CHECK_SIZE", "", "TAG", "", "getTAG$motionphoto_utils_ex_v1_3_20_release", "()Ljava/lang/String;", "create", "Lcom/samsung/android/motionphoto/utils/ex/XMPParser;", "fd", "Ljava/io/FileDescriptor;", "isHeifFormat", "", "signatureCheckBytes", "isJpegFormat", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isHeifFormat(byte[] signatureCheckBytes) throws Throwable {
            long j11;
            ByteOrderedDataInputStream byteOrderedDataInputStream = null;
            try {
                try {
                    ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(signatureCheckBytes);
                    try {
                        ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
                        AbstractC6405j.m14277e(BIG_ENDIAN, "BIG_ENDIAN");
                        byteOrderedDataInputStream2.setByteOrder(BIG_ENDIAN);
                        long length = byteOrderedDataInputStream2.readInt();
                        byte[] bArr = new byte[4];
                        byteOrderedDataInputStream2.read(bArr);
                        if (!Arrays.equals(bArr, XMPParser.HEIF_TYPE_FTYP)) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                        if (length == 1) {
                            length = byteOrderedDataInputStream2.readLong();
                            if (length < 16) {
                                byteOrderedDataInputStream2.close();
                                return false;
                            }
                            j11 = ((long) 8) + 8;
                        } else {
                            j11 = 8;
                        }
                        if (length > signatureCheckBytes.length) {
                            length = signatureCheckBytes.length;
                        }
                        long j12 = length - j11;
                        if (j12 < 8) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                        byte[] bArr2 = new byte[4];
                        long j13 = j12 / ((long) 4);
                        boolean z9 = false;
                        boolean z11 = false;
                        for (long j14 = 0; j14 < j13; j14++) {
                            if (byteOrderedDataInputStream2.read(bArr2) != 4) {
                                byteOrderedDataInputStream2.close();
                                return false;
                            }
                            if (j14 != 1) {
                                if (Arrays.equals(bArr2, XMPParser.HEIF_BRAND_MIF1)) {
                                    z9 = true;
                                } else if (Arrays.equals(bArr2, XMPParser.HEIF_BRAND_HEIC)) {
                                    z11 = true;
                                }
                                if (z9 && z11) {
                                    byteOrderedDataInputStream2.close();
                                    return true;
                                }
                            }
                        }
                        byteOrderedDataInputStream2.close();
                        return false;
                    } catch (Exception e2) {
                        e = e2;
                        byteOrderedDataInputStream = byteOrderedDataInputStream2;
                        Log.d(getTAG$motionphoto_utils_ex_v1_3_20_release(), "Exception parsing HEIF file type box.", e);
                        if (byteOrderedDataInputStream != null) {
                            byteOrderedDataInputStream.close();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        byteOrderedDataInputStream = byteOrderedDataInputStream2;
                        if (byteOrderedDataInputStream != null) {
                            byteOrderedDataInputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean isJpegFormat(byte[] signatureCheckBytes) {
            int length = XMPParser.JPEG_SIGNATURE.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (signatureCheckBytes[i11] != XMPParser.JPEG_SIGNATURE[i11]) {
                    return false;
                }
            }
            return true;
        }

        public final XMPParser create(FileDescriptor fd2) throws IOException {
            XmpComposer heicXMPComposer;
            AbstractC6405j.m14278f(fd2, "fd");
            FileInputStream fileInputStream = new FileInputStream(fd2);
            try {
                fileInputStream.getChannel().position(0L);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, XMPParser.SIGNATURE_CHECK_SIZE);
                bufferedInputStream.mark(XMPParser.SIGNATURE_CHECK_SIZE);
                byte[] bArr = new byte[XMPParser.SIGNATURE_CHECK_SIZE];
                bufferedInputStream.read(bArr);
                bufferedInputStream.reset();
                Companion companion = XMPParser.INSTANCE;
                if (companion.isJpegFormat(bArr)) {
                    heicXMPComposer = new JpegXMPComposer(fd2);
                } else {
                    if (!companion.isHeifFormat(bArr)) {
                        throw new IllegalArgumentException("supports JPEG and HEIF image formats only");
                    }
                    heicXMPComposer = new HeicXMPComposer(fd2);
                }
                fileInputStream.close();
                return new XMPParser(heicXMPComposer);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(fileInputStream, th2);
                    throw th3;
                }
            }
        }

        public final String getTAG$motionphoto_utils_ex_v1_3_20_release() {
            return XMPParser.TAG;
        }

        private Companion() {
        }
    }

    public XMPParser(XmpComposer handler) {
        AbstractC6405j.m14278f(handler, "handler");
        this.handler = handler;
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public XMPInformation calculateXmp(FileDescriptor fd2) {
        AbstractC6405j.m14278f(fd2, "fd");
        return this.handler.calculateXmp(fd2);
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void completeXmp(FileDescriptor fd2, long timestamp) {
        AbstractC6405j.m14278f(fd2, "fd");
        this.handler.completeXmp(fd2, timestamp);
    }

    public final boolean hasHeic() {
        return this.handler instanceof HeicXMPComposer;
    }

    public final boolean hasJpeg() {
        return this.handler instanceof JpegXMPComposer;
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void removeXmp() {
        this.handler.removeXmp();
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void reserveXmp(int xmpSize, boolean hasHdr) {
        this.handler.reserveXmp(xmpSize, hasHdr);
    }

    @Override // com.samsung.android.motionphoto.utils.p066ex.XmpComposer
    public void writeXmp(long primary_itemLength, int primary_itemPadding, long second_itemLength, int second_itemPadding, long duration) {
        this.handler.writeXmp(primary_itemLength, primary_itemPadding, second_itemLength, second_itemPadding, duration);
    }
}
