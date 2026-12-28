package com.samsung.android.motionphoto.utils.p066ex;

import android.util.Log;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0003+,-B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\r\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0006\u0010\u001c\u001a\u00020\u0012J\u0006\u0010\u001d\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u0004\u0018\u00010\u001fJ\b\u0010#\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0018¨\u0006."}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser;", "", "filePath", "", "(Ljava/lang/String;)V", "file", "Ljava/io/File;", "(Ljava/io/File;)V", "fd", "Ljava/io/FileDescriptor;", "(Ljava/io/FileDescriptor;)V", "inStream", "Ljava/io/FileInputStream;", "(Ljava/io/FileInputStream;)V", "TAG", "f", "Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$SefFile$SefFileStream;", "fileSize", "", "getFileSize", "()J", "sefStartOffset", "getSefStartOffset", "setSefStartOffset", "(J)V", "sefTailStartOffset", "getSefTailStartOffset", "setSefTailStartOffset", "getSEFHStartOffset", "getSEFStartOffset", "parseSEFTail", "Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$DataPosition64;", "isJpeg", "", "parseSefTail", "parseSefTail_Heic", "read", "n", "", "order", "readBuffer", "", "readString", "Companion", "DataPosition64", "SefFile", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class MotionPhotoParser {
    public static final String CAMERA_CAPTURE_MODE_INFO_KEY_NAME = "Camera_Capture_Mode_Info";
    public static final int CAMERA_CAPTURE_MODE_INFO_TYPE = 3169;
    public static final String COLOR_DISPLAY_P3_KEY_NAME = "Color_Display_P3";
    public static final int COLOR_DISPLAY_P3_TYPE = 3265;
    public static final String IMAGE_UTC_DATA_KEY_NAME = "Image_UTC_Data";
    public static final int IMAGE_UTC_DATA_TYPE = 2561;
    public static final String MOTION_PHOTO_DATA_KEY_NAME = "MotionPhoto_Data";
    public static final int MOTION_PHOTO_DATA_TYPE = 2608;
    private final String TAG;
    private final SefFile.SefFileStream f;
    private long sefStartOffset;
    private long sefTailStartOffset;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$DataPosition64;", "", "offset", "", "length", "isMPV2", "", "(JJI)V", "()I", "getLength", "()J", "getOffset", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public static final class DataPosition64 {
        private final int isMPV2;
        private final long length;
        private final long offset;

        public DataPosition64(long j11, long j12, int i11) {
            this.offset = j11;
            this.length = j12;
            this.isMPV2 = i11;
        }

        public final long getLength() {
            return this.length;
        }

        public final long getOffset() {
            return this.offset;
        }

        /* JADX INFO: renamed from: isMPV2, reason: from getter */
        public final int getIsMPV2() {
            return this.isMPV2;
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$SefFile;", "", WiggleAnimationConfig.KEY_POSITION, "", "read", "", "bytes", "", "offset", "", "length", "seek", "l", CaptureRoutineContract.Tool.PARAM_SIZE, "write", "buffer", "Ljava/nio/ByteBuffer;", "SefFileStream", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
    public interface SefFile {

        @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$SefFile$SefFileStream;", "Lcom/samsung/android/motionphoto/utils/ex/MotionPhotoParser$SefFile;", "stream", "Ljava/io/FileInputStream;", "(Ljava/io/FileInputStream;)V", "getStream", "()Ljava/io/FileInputStream;", "setStream", WiggleAnimationConfig.KEY_POSITION, "", "read", "", "bytes", "", "offset", "", "length", "seek", "l", CaptureRoutineContract.Tool.PARAM_SIZE, "write", "buffer", "Ljava/nio/ByteBuffer;", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
        public static final class SefFileStream implements SefFile {
            private FileInputStream stream;

            public SefFileStream(FileInputStream stream) {
                AbstractC6405j.m14278f(stream, "stream");
                this.stream = stream;
            }

            public final FileInputStream getStream() {
                return this.stream;
            }

            @Override // com.samsung.android.motionphoto.utils.ex.MotionPhotoParser.SefFile
            public long position() {
                return this.stream.getChannel().position();
            }

            @Override // com.samsung.android.motionphoto.utils.ex.MotionPhotoParser.SefFile
            public void read(byte[] bytes, int offset, int length) throws IOException {
                AbstractC6405j.m14278f(bytes, "bytes");
                int i11 = length + offset;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
                this.stream.getChannel().read(byteBufferAllocate);
                for (int i12 = 0; i12 < i11; i12++) {
                    bytes[i12] = byteBufferAllocate.get(offset + i12);
                }
            }

            @Override // com.samsung.android.motionphoto.utils.ex.MotionPhotoParser.SefFile
            public void seek(long l11) throws IOException {
                this.stream.getChannel().position(l11);
            }

            public final void setStream(FileInputStream fileInputStream) {
                AbstractC6405j.m14278f(fileInputStream, "<set-?>");
                this.stream = fileInputStream;
            }

            @Override // com.samsung.android.motionphoto.utils.ex.MotionPhotoParser.SefFile
            public long size() {
                return this.stream.getChannel().size();
            }

            @Override // com.samsung.android.motionphoto.utils.ex.MotionPhotoParser.SefFile
            public void write(ByteBuffer buffer, int offset, int length) throws IOException {
                AbstractC6405j.m14278f(buffer, "buffer");
                this.stream.getChannel().write(new ByteBuffer[]{buffer}, offset, length);
            }
        }

        long position();

        void read(byte[] bytes, int offset, int length);

        void seek(long l11);

        long size();

        void write(ByteBuffer buffer, int offset, int length);
    }

    public MotionPhotoParser(FileInputStream inStream) {
        AbstractC6405j.m14278f(inStream, "inStream");
        this.TAG = "MotionPhotoParser";
        this.f = new SefFile.SefFileStream(inStream);
    }

    private final long read(int n9) throws IOException {
        byte[] buffer = readBuffer(n9);
        long j11 = 0;
        for (int i11 = n9 - 1; -1 < i11; i11--) {
            j11 = (j11 << 8) | ((long) (buffer[i11] & 255));
        }
        return j11;
    }

    private final byte[] readBuffer(int n9) throws IOException {
        if (n9 < 1 || n9 > 16) {
            throw new IndexOutOfBoundsException("support size in range 1 to 8");
        }
        byte[] bArr = new byte[16];
        this.f.read(bArr, 0, n9);
        return bArr;
    }

    private final String readString(int n9) {
        return new String(readBuffer(n9), 0, n9, AbstractC12151a.f46090a);
    }

    public final long getFileSize() {
        return this.f.size();
    }

    /* JADX INFO: renamed from: getSEFHStartOffset, reason: from getter */
    public final long getSefTailStartOffset() {
        return this.sefTailStartOffset;
    }

    /* JADX INFO: renamed from: getSEFStartOffset, reason: from getter */
    public final long getSefStartOffset() {
        return this.sefStartOffset;
    }

    public final long getSefStartOffset() {
        return this.sefStartOffset;
    }

    public final long getSefTailStartOffset() {
        return this.sefTailStartOffset;
    }

    public final DataPosition64 parseSEFTail(boolean isJpeg) {
        return isJpeg ? parseSefTail() : parseSefTail_Heic();
    }

    public final DataPosition64 parseSefTail() throws IOException {
        long j11 = 0;
        this.sefStartOffset = 0L;
        this.sefTailStartOffset = 0L;
        long j12 = 4;
        long size = this.f.size() - j12;
        this.f.seek(size);
        if (!AbstractC6405j.m14274b(readString(4), "SEFT")) {
            Log.w(this.TAG, "no SEFT");
            return null;
        }
        long j13 = size - j12;
        this.f.seek(j13);
        long j14 = j13 - read(4);
        this.f.seek(j14);
        if (!AbstractC6405j.m14274b(readString(4), "SEFH")) {
            Log.w(this.TAG, "no SEFH");
            return null;
        }
        this.sefTailStartOffset = j14;
        read(4);
        long j15 = read(4);
        long j16 = 0;
        while (j16 < j15) {
            read(2);
            int i11 = (int) read(2);
            long j17 = read(4);
            long j18 = read(4);
            if (j16 == j11 && i11 != 2608) {
                this.sefStartOffset = j14 - j17;
            } else if (i11 == 2608) {
                this.f.seek(j14 - j17);
                read(2);
                if (i11 == ((int) read(2))) {
                    int i12 = (int) read(4);
                    String string = readString(i12);
                    long j19 = j18 - ((long) (8 + i12));
                    if (AbstractC6405j.m14274b(string, MOTION_PHOTO_DATA_KEY_NAME)) {
                        return new DataPosition64(this.f.position(), j19, 0);
                    }
                    Log.w(this.TAG, "invalid keyname[" + string + ']');
                }
                return null;
            }
            j16++;
            j11 = 0;
        }
        return null;
    }

    public final DataPosition64 parseSefTail_Heic() throws IOException {
        this.sefStartOffset = 0L;
        this.sefTailStartOffset = 0L;
        long j11 = 4;
        long size = this.f.size() - j11;
        this.f.seek(size);
        if (!AbstractC6405j.m14274b(readString(4), "SEFT")) {
            Log.w(this.TAG, "no SEFT");
            return null;
        }
        long j12 = size - j11;
        this.f.seek(j12);
        long j13 = j12 - read(4);
        this.f.seek(j13);
        if (!AbstractC6405j.m14274b(readString(4), "SEFH")) {
            Log.w(this.TAG, "no SEFH");
            return null;
        }
        this.sefTailStartOffset = j13;
        read(4);
        long j14 = read(4);
        for (long j15 = 0; j15 < j14; j15++) {
            read(2);
            int i11 = (int) read(2);
            long j16 = read(4);
            read(4);
            if (i11 == 2561) {
                this.sefStartOffset = j13 - j16;
            } else if (i11 == 2608) {
                this.f.seek(j13 - j16);
                read(2);
                if (i11 != ((int) read(2)) || !AbstractC6405j.m14274b(readString((int) read(4)), MOTION_PHOTO_DATA_KEY_NAME)) {
                    break;
                    break;
                }
                if (AbstractC6405j.m14274b(readString(4), Constants.MOTION_PHOTO_V2_SIGNATURE)) {
                    return new DataPosition64(read(4, 1), read(4, 1), 3);
                }
                Log.w(this.TAG, "cannot find mpv2");
                return null;
            }
        }
        return null;
    }

    public final void setSefStartOffset(long j11) {
        this.sefStartOffset = j11;
    }

    public final void setSefTailStartOffset(long j11) {
        this.sefTailStartOffset = j11;
    }

    private final long read(int n9, int order) throws IOException {
        byte[] buffer = readBuffer(n9);
        long j11 = 0;
        for (int i11 = n9 - 1; -1 < i11; i11--) {
            j11 = (j11 << 8) | ((long) (buffer[i11] & 255));
        }
        return order == 1 ? ByteBuffer.wrap(buffer, 0, n9).order(ByteOrder.BIG_ENDIAN).getInt() : j11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MotionPhotoParser(String filePath) {
        this(new File(filePath));
        AbstractC6405j.m14278f(filePath, "filePath");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MotionPhotoParser(File file) {
        this(new FileInputStream(file));
        AbstractC6405j.m14278f(file, "file");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MotionPhotoParser(FileDescriptor fd2) {
        this(new FileInputStream(fd2));
        AbstractC6405j.m14278f(fd2, "fd");
    }
}
