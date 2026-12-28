package com.samsung.android.motionphoto.utils.p066ex;

import android.media.ExifInterface;
import android.util.Log;
import aq.C0726b0;
import com.adobe.internal.xmp.XMPMeta;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.media.SemExtendedFormat;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import p004a3.AbstractC0073a;
import p111e4.C4178d;
import p257k3.AbstractC6317a;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9420g;
import p442s7.C9419f;

/* JADX INFO: loaded from: classes2.dex */
public final class MotionPhotoVideoUtils {
    private static final String TAG = "MotionPhotoVideoUtilsEx";
    private static boolean isJpeg;
    private static long xmpPosition;

    public static class MotionPhotoInfo {
        private int isMotionPhotoV2;
        private long length;
        private long offset;

        public MotionPhotoInfo(long j11, long j12, int i11) {
            this.offset = j11;
            this.length = j12;
            this.isMotionPhotoV2 = i11;
        }

        public final long getLength() {
            return this.length;
        }

        public final long getOffset() {
            return this.offset;
        }

        public final int isMotionPhotoV2() {
            return this.isMotionPhotoV2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("MotionPhotoInfo(offset=");
            sb2.append(this.offset);
            sb2.append(", length=");
            sb2.append(this.length);
            sb2.append(", isMotionPhotoV2=");
            return AbstractC6317a.m14169m(sb2, this.isMotionPhotoV2, ")");
        }
    }

    public static class VideoInfo {
        private int isMotionPhotoV2;
        private long videoLength;
        private long videoOffset;

        public VideoInfo(long j11, long j12, int i11) {
            this.videoOffset = j11;
            this.videoLength = j12;
            this.isMotionPhotoV2 = i11;
        }

        public final long getVideoLength() {
            return this.videoLength;
        }

        public final long getVideoOffset() {
            return this.videoOffset;
        }

        public final int isMotionPhotoV2() {
            return this.isMotionPhotoV2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("VideoInfo(videoOffset=");
            sb2.append(this.videoOffset);
            sb2.append(", videoLength=");
            return AbstractC0073a.m157i(this.videoLength, ")", sb2);
        }
    }

    public static class XMPInformation {
        public long offset;
        public long size;
        public byte[] xmpbuffer;

        public XMPInformation(long j11, long j12, byte[] bArr) {
            this.offset = j11;
            this.size = j12;
            this.xmpbuffer = bArr;
        }
    }

    public MotionPhotoVideoUtils() {
        Log.i(TAG, "MotionPhotoVideoUtils[1.3.20]");
        isJpeg = false;
        xmpPosition = 0L;
    }

    public static MotionPhotoInfo getSEFDataPosition(File file) {
        MotionPhotoParser.DataPosition64 sEFTail = new MotionPhotoParser(file).parseSEFTail(isJpeg(file.toString()));
        if (sEFTail == null) {
            Log.w(TAG, "Fail to get sef info");
            return null;
        }
        Log.d(TAG, "MP info - offset:" + sEFTail.getOffset() + " length:" + sEFTail.getLength());
        return new MotionPhotoInfo(sEFTail.getOffset(), sEFTail.getLength(), sEFTail.getIsMPV2());
    }

    public static VideoInfo getVideoDataPosition(File file) {
        long size;
        MotionPhotoInfo sEFDataPosition = getSEFDataPosition(file);
        long videoOffset = 0;
        if (sEFDataPosition != null && sEFDataPosition.getLength() > 0) {
            long offset = sEFDataPosition.getOffset();
            long length = sEFDataPosition.getLength();
            StringBuilder sbM169u = AbstractC0073a.m169u(offset, "Success to get it from SEF, off=", " len=");
            sbM169u.append(length);
            Log.i(TAG, sbM169u.toString());
            return new VideoInfo(offset, length, sEFDataPosition.isMotionPhotoV2());
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                FileDescriptor fd2 = randomAccessFile.getFD();
                if (isJpeg(file.toString())) {
                    FileChannel channel = new FileOutputStream(fd2).getChannel();
                    long[] videoDataPositionFromXMP = getVideoDataPositionFromXMP(fd2);
                    if (videoDataPositionFromXMP != null) {
                        videoOffset = videoDataPositionFromXMP[0];
                        size = videoDataPositionFromXMP[1];
                    } else {
                        size = 0;
                    }
                    channel.close();
                } else {
                    HEIFParser hEIFParser = new HEIFParser();
                    FileInputStream fileInputStream = new FileInputStream(fd2);
                    fileInputStream.getChannel().position(0L);
                    videoOffset = hEIFParser.getVideoOffset(fileInputStream);
                    size = fileInputStream.getChannel().size() - videoOffset;
                }
                long j11 = videoOffset;
                long j12 = size;
                randomAccessFile.close();
                Log.i(TAG, "Success to get it from XMP");
                return new VideoInfo(j11, j12, 0);
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static long[] getVideoDataPositionFromXMP(FileDescriptor fileDescriptor) {
        try {
            XMPMeta xmpMeta = getXmpMeta(fileDescriptor);
            int iMo3552h = xmpMeta != null ? xmpMeta.mo3552h() : 0;
            Log.d(TAG, "arraySize XMP :" + iMo3552h);
            C4178d c4178dMo3553j = null;
            C4178d c4178dMo3553j2 = null;
            for (int i11 = 1; i11 <= iMo3552h; i11++) {
                C4178d c4178dMo3553j3 = xmpMeta.mo3553j("Container:Directory[" + i11 + "]/Container:Item", "Item:Semantic");
                if (c4178dMo3553j3 != null && "Primary".equals(c4178dMo3553j3.m11577a())) {
                    Log.d(TAG, "found primary_item");
                    c4178dMo3553j = xmpMeta.mo3553j("Container:Directory[" + i11 + "]/Container:Item", "Item:Length");
                    c4178dMo3553j2 = xmpMeta.mo3553j("Container:Directory[" + i11 + "]/Container:Item", "Item:Padding");
                }
                if (c4178dMo3553j3 != null && "MotionPhoto".equals(c4178dMo3553j3.m11577a())) {
                    Log.d(TAG, "found motionPhoto_item");
                    C4178d c4178dMo3553j4 = xmpMeta.mo3553j("Container:Directory[" + i11 + "]/Container:Item", "Item:Length");
                    C4178d c4178dMo3553j5 = xmpMeta.mo3553j("Container:Directory[" + i11 + "]/Container:Item", "Item:Padding");
                    if (c4178dMo3553j4 == null) {
                        break;
                    }
                    long[] jArr = new long[2];
                    long j11 = Integer.parseInt(String.valueOf(c4178dMo3553j4.m11577a()));
                    long j12 = Integer.parseInt(String.valueOf(c4178dMo3553j5.m11577a()));
                    if (c4178dMo3553j != null) {
                        Integer.parseInt(String.valueOf(c4178dMo3553j.m11577a()));
                    }
                    if (c4178dMo3553j2 != null) {
                        Integer.parseInt(String.valueOf(c4178dMo3553j2.m11577a()));
                    }
                    FileChannel channel = new FileOutputStream(fileDescriptor).getChannel();
                    if (j11 > 1024) {
                        jArr[0] = channel.size() - j11;
                        jArr[1] = j11 - j12;
                    }
                    return jArr;
                }
            }
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        } catch (C8914b e11) {
            Log.e(TAG, "getVideoDataPositionFromXMP failed. e=" + e11.getMessage());
        }
        Log.w(TAG, "Video position not found");
        return null;
    }

    private static XMPInformation getXmpInfo(FileDescriptor fileDescriptor) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
        if (isJpeg(fileDescriptor)) {
            Log.d(TAG, "//JPEG//");
            try {
                try {
                    XMPInformation coverImageXMPOffsetAndSize = new JPEGParser().getCoverImageXMPOffsetAndSize(fileInputStream);
                    if (coverImageXMPOffsetAndSize == null) {
                        Log.d(TAG, "Fail to get xmp information");
                        return null;
                    }
                    Log.d(TAG, "[JPEG]XMP " + coverImageXMPOffsetAndSize.offset + ArcCommonLog.TAG_COMMA + coverImageXMPOffsetAndSize.size);
                    fileInputStream.close();
                    return coverImageXMPOffsetAndSize;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } finally {
                fileInputStream.close();
            }
        } else {
            Log.d(TAG, "//HEIF//");
            HEIFParser hEIFParser = new HEIFParser();
            try {
                try {
                    fileInputStream.getChannel().position(0L);
                    XMPInformation coverImageXMPOffsetAndSize2 = hEIFParser.getCoverImageXMPOffsetAndSize(fileInputStream);
                    if (coverImageXMPOffsetAndSize2 == null) {
                        Log.d(TAG, "Fail to get xmp information");
                        return null;
                    }
                    Log.d(TAG, "[HEIF]XMP " + coverImageXMPOffsetAndSize2.offset + ArcCommonLog.TAG_COMMA + coverImageXMPOffsetAndSize2.size);
                    fileInputStream.close();
                    return coverImageXMPOffsetAndSize2;
                } finally {
                    fileInputStream.close();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static XMPMeta getXmpMeta(FileDescriptor fileDescriptor) {
        ?? r5;
        try {
            XMPInformation xmpInfo = getXmpInfo(fileDescriptor);
            if (xmpInfo == null || xmpInfo.size <= 0) {
                Log.w(TAG, "Fail to parser xmp");
                return null;
            }
            if (isJpeg(fileDescriptor)) {
                int i11 = (int) ((xmpInfo.size - 4) - ((long) 29));
                byte[] bArr = new byte[i11];
                System.arraycopy(xmpInfo.xmpbuffer, 33, bArr, 0, i11);
                r5 = bArr;
            } else {
                int i12 = (int) xmpInfo.size;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(xmpInfo.xmpbuffer, 0, bArr2, 0, i12);
                r5 = bArr2;
            }
            try {
                C0726b0 c0726b0 = AbstractC8915c.f37108a;
                C9419f c9419fM18547b = AbstractC9420g.m18547b(r5);
                if (c9419fM18547b.mo3554x("http://ns.google.com/photos/1.0/camera/", "MotionPhoto") == null) {
                    return null;
                }
                Log.i(TAG, "Success to find motionphoto");
                return c9419fM18547b;
            } catch (C8914b unused) {
                Log.e(TAG, "XMP parse error");
                return null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static boolean isJpeg(FileDescriptor fileDescriptor) {
        FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
        boolean z9 = false;
        try {
            try {
                fileInputStream.getChannel().position(0L);
                byte[] bArr = new byte[2];
                fileInputStream.read(bArr, 0, 2);
                if ((bArr[0] & 255) == 255 && (bArr[1] & 255) == 216) {
                    z9 = true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return z9;
        } finally {
            try {
                fileInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public final boolean deleteVideo(File file) {
        Log.d(TAG, "deleteVideo");
        try {
            if (!SemExtendedFormat.hasData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                Log.w(TAG, "we only support deleting for motion photo");
                return false;
            }
            VideoInfo videoDataPosition = getVideoDataPosition(file);
            if (videoDataPosition != null && videoDataPosition.getVideoLength() > 0) {
                long videoOffset = videoDataPosition.getVideoOffset();
                long videoLength = videoDataPosition.getVideoLength();
                if (videoDataPosition.isMotionPhotoV2() == 3 || videoDataPosition.isMotionPhotoV2() == 4) {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            long j11 = videoLength + videoOffset;
                            long length = file.length() - j11;
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) length);
                            FileChannel channel = randomAccessFile.getChannel();
                            channel.read(byteBufferAllocate, j11);
                            byteBufferAllocate.flip();
                            long j12 = videoOffset - 8;
                            channel.write(byteBufferAllocate, j12);
                            channel.truncate(j12 + length);
                            channel.close();
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    Log.d(TAG, "Not MotionPhotoV2");
                }
                if (SemExtendedFormat.hasData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                    SemExtendedFormat.deleteData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME);
                }
                if (SemExtendedFormat.hasData(file, "MotionPhoto_Version")) {
                    SemExtendedFormat.deleteData(file, "MotionPhoto_Version");
                }
                if (SemExtendedFormat.hasData(file, "Long_Exposure_Effect_Info")) {
                    SemExtendedFormat.deleteData(file, "Long_Exposure_Effect_Info");
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                if (new ExifInterface(randomAccessFile2.getFD()).getAttributeBytes("Xmp") != null) {
                    XMPParser.INSTANCE.create(randomAccessFile2.getFD()).removeXmp();
                } else {
                    Log.d(TAG, "There is no xmp");
                }
                randomAccessFile2.close();
                Log.d(TAG, "Success to deleteVideo");
                return true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Log.i(TAG, "Fail to deleteVideo");
        return false;
    }

    public String getMPVersion(File file) throws IOException {
        if (!SemExtendedFormat.hasData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
            Log.w(TAG, "we only support for motion photo");
            return null;
        }
        if (SemExtendedFormat.hasData(file, "MotionPhoto_Version")) {
            return new String(SemExtendedFormat.getData(file, "MotionPhoto_Version"));
        }
        Log.w(TAG, "cannot find specific version");
        return null;
    }

    public final boolean saveVideo(File file, File file2) throws Throwable {
        Log.d(TAG, "saveVideo");
        try {
            VideoInfo videoDataPosition = getVideoDataPosition(file);
            if (videoDataPosition != null && videoDataPosition.getVideoLength() > 0) {
                long videoOffset = videoDataPosition.getVideoOffset();
                long videoLength = videoDataPosition.getVideoLength();
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            fileInputStream.getChannel().position(videoOffset);
                            int i11 = (int) videoLength;
                            byte[] bArr = new byte[i11];
                            int i12 = fileInputStream.read(bArr, 0, i11);
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                fileOutputStream2.write(bArr, 0, i12);
                                fileOutputStream2.getChannel().truncate(i12);
                                byte[] data = SemExtendedFormat.getData(file, "Long_Exposure_Effect_Info");
                                if (data != null) {
                                    SemExtendedFormat.addData(file2, "Long_Exposure_Effect_Info", data, 3409, 1);
                                }
                                try {
                                    fileInputStream.close();
                                    fileOutputStream2.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    fileOutputStream = fileOutputStream2;
                                    e.printStackTrace();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = fileOutputStream2;
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th4) {
                                    th.addSuppressed(th4);
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (IOException e11) {
                        e = e11;
                    }
                    Log.d(TAG, "Success to saveVideo");
                    return true;
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        Log.d(TAG, "Fail to saveVideo");
        return false;
    }

    public static boolean isJpeg(String str) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg");
    }

    public final boolean deleteVideo(File file, File file2) {
        Log.i(TAG, "deleteVideo");
        try {
            if (!SemExtendedFormat.hasData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                Log.w(TAG, "we only support deleting for motion photo");
                return false;
            }
            Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            VideoInfo videoDataPosition = getVideoDataPosition(file);
            if (videoDataPosition != null && videoDataPosition.getVideoLength() > 0) {
                long videoOffset = videoDataPosition.getVideoOffset();
                long videoLength = videoDataPosition.getVideoLength();
                if (videoDataPosition.isMotionPhotoV2() != 3 && videoDataPosition.isMotionPhotoV2() != 4) {
                    Log.d(TAG, "Not MotionPhotoV2");
                } else {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                        try {
                            long j11 = videoLength + videoOffset;
                            long length = file2.length() - j11;
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) length);
                            FileChannel channel = randomAccessFile.getChannel();
                            channel.read(byteBufferAllocate, j11);
                            byteBufferAllocate.flip();
                            long j12 = videoOffset - 8;
                            channel.write(byteBufferAllocate, j12);
                            channel.truncate(j12 + length);
                            channel.close();
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (SemExtendedFormat.hasData(file2, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                    SemExtendedFormat.deleteData(file2, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME);
                }
                if (SemExtendedFormat.hasData(file2, "MotionPhoto_Version")) {
                    SemExtendedFormat.deleteData(file2, "MotionPhoto_Version");
                }
                if (SemExtendedFormat.hasData(file2, "Long_Exposure_Effect_Info")) {
                    SemExtendedFormat.deleteData(file2, "Long_Exposure_Effect_Info");
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                if (new ExifInterface(randomAccessFile2.getFD()).getAttributeBytes("Xmp") != null) {
                    XMPParser.INSTANCE.create(randomAccessFile2.getFD()).removeXmp();
                }
                randomAccessFile2.close();
                Log.d(TAG, "Success to deleteVideo");
                return true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Log.d(TAG, "Fail to deleteVideo");
        return false;
    }
}
