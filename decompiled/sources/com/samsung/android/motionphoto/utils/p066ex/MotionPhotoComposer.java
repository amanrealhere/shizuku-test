package com.samsung.android.motionphoto.utils.p066ex;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.util.Log;
import aq.C0726b0;
import com.samsung.android.media.SemExtendedFormat;
import com.samsung.android.media.SemHEIFCodec;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.settings.external.BuildConfig;
import com.samsung.android.sume.core.Def;
import com.samsung.android.sume.core.UniExifInterface;
import com.samsung.android.sume.core.buffer.MediaBuffer;
import com.samsung.android.sume.core.buffer.MutableMediaBuffer;
import com.samsung.android.sume.core.controller.SumeClient;
import com.samsung.android.sume.core.format.MediaFormat;
import com.samsung.android.sume.core.format.MutableMediaFormat;
import com.samsung.android.sume.core.format.Shape;
import com.samsung.android.sume.core.message.Response;
import com.samsung.android.sume.core.service.ServiceProxy;
import com.samsung.android.sume.core.types.CodecType;
import com.samsung.android.sume.core.types.ColorFormat;
import com.samsung.android.sume.core.types.DataType;
import com.samsung.android.sume.core.types.MediaType;
import com.samsung.android.sume.solution.Option;
import com.samsung.android.sume.solution.filter.UniImgp;
import com.samsung.android.sume.solution.service.NNDirector;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import p111e4.C4178d;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9420g;

/* JADX INFO: loaded from: classes2.dex */
public class MotionPhotoComposer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "MotionPhotoComposer";

    public static class XMPData {
        private final boolean hasHdr;
        private final int xmpSize;

        public XMPData(int i11, boolean z9) {
            this.xmpSize = i11;
            this.hasHdr = z9;
        }

        public int getXmpSize() {
            return this.xmpSize;
        }

        public boolean hasHdr() {
            return this.hasHdr;
        }
    }

    public MotionPhotoComposer() {
        Log.i(TAG, "MotionPhotoComposer[1.3.20]");
    }

    private static void copyAllExifTagsToSaveImage(File file, File file2) {
        try {
            if (Constants.AllExifTags.length <= 0) {
                return;
            }
            ExifInterface exifInterface = new ExifInterface(file);
            ExifInterface exifInterface2 = new ExifInterface(file2);
            for (String str : Constants.AllExifTags) {
                String attribute = exifInterface.getAttribute(str);
                if (attribute != null) {
                    exifInterface2.setAttribute(str, attribute);
                }
            }
            exifInterface2.setAttribute("Orientation", String.valueOf(1));
            exifInterface2.saveAttributes();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static byte[] copyExifBuffer(File file) throws IOException {
        File fileCreateTempFile;
        if (MotionPhotoVideoUtils.isJpeg(file.toString())) {
            return JPEGParser.getExifData(file);
        }
        byte[] exifData = SemHEIFCodec.getExifData(file.toString());
        byte[] bArr = new byte[exifData.length + 8];
        System.arraycopy(new byte[]{-1, -40}, 0, bArr, 0, 2);
        System.arraycopy(new byte[]{-1, -31}, 0, bArr, 2, 2);
        bArr[4] = (byte) (((exifData.length + 2) >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        bArr[5] = (byte) ((exifData.length + 2) & ScoverState.TYPE_NFC_SMART_COVER);
        System.arraycopy(exifData, 0, bArr, 6, exifData.length);
        System.arraycopy(new byte[]{-1, -39}, 0, bArr, exifData.length + 6, 2);
        try {
            fileCreateTempFile = File.createTempFile("tempJpeg", "tmp");
        } catch (IOException e2) {
            e2.printStackTrace();
            fileCreateTempFile = null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        fileOutputStream.write(bArr);
        fileOutputStream.close();
        byte[] allBytes = Files.readAllBytes(fileCreateTempFile.toPath());
        int length = allBytes.length - 8;
        byte[] bArr2 = new byte[length];
        System.arraycopy(allBytes, 6, bArr2, 0, length);
        fileCreateTempFile.delete();
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static XMPData hasGainmap(File file) throws IOException {
        ?? r5;
        byte[] attributeBytes = new ExifInterface(file).getAttributeBytes("Xmp");
        if (attributeBytes == null) {
            Log.i(TAG, "No xmp");
            return new XMPData(Constants.XMP_RESERVED_SIZE, false);
        }
        byte[] bArr = new byte[29];
        int length = attributeBytes.length;
        Log.i(TAG, "xmp length : : " + length);
        System.arraycopy(attributeBytes, 0, bArr, 0, 29);
        if (new String(bArr, "UTF-8").equals(Constants.XMP_HEADER)) {
            Log.i(TAG, "Remove header");
            int i11 = length - 29;
            byte[] bArr2 = new byte[i11];
            System.arraycopy(attributeBytes, 29, bArr2, 0, i11);
            r5 = bArr2;
        } else {
            Log.i(TAG, "no header");
            byte[] bArr3 = new byte[length];
            System.arraycopy(attributeBytes, 0, bArr3, 0, attributeBytes.length);
            r5 = bArr3;
            if (MotionPhotoVideoUtils.isJpeg(file.toString())) {
                length += 33;
                r5 = bArr3;
            }
        }
        try {
            C0726b0 c0726b0 = AbstractC8915c.f37108a;
            C4178d c4178dMo3554x = AbstractC9420g.m18547b(r5).mo3554x(Constants.HDR_GAINMAP_NAMESPACE, "Version");
            if (c4178dMo3554x == null || !c4178dMo3554x.m11577a().toString().equals(BuildConfig.VERSION_NAME)) {
                Log.d(TAG, "no gainmap");
                return new XMPData(Constants.XMP_RESERVED_SIZE, false);
            }
            Log.d(TAG, "found gainmap");
            return new XMPData(length, true);
        } catch (C8914b unused) {
            Log.e(TAG, "No gainmap_");
            return new XMPData(Constants.XMP_RESERVED_SIZE, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static MediaBuffer upscale(Context context, MediaBuffer mediaBuffer) throws Throwable {
        SumeClient sumeClientNewMotionPhotoVSWUpscaler;
        SumeClient sumeClient = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            sumeClientNewMotionPhotoVSWUpscaler = new NNDirector(ServiceProxy.of(context)).newMotionPhotoVSWUpscaler(new Option());
            try {
                try {
                    List metaDataBuffers = mediaBuffer.getMetaDataBuffers();
                    List list = metaDataBuffers != null ? (List) metaDataBuffers.stream().map(new C2831a()).collect(Collectors.toList()) : null;
                    Response response = (Response) ((Future) sumeClientNewMotionPhotoVSWUpscaler.run(mediaBuffer, MediaBuffer.mutableImageOf(new Object[]{ColorFormat.BGR}))).get();
                    Def.check(!response.isError());
                    MediaBuffer buffer = response.getBuffer();
                    Objects.requireNonNull(buffer);
                    MediaBuffer mediaBuffer2 = buffer;
                    if (metaDataBuffers != null) {
                        list.add(0, buffer);
                        buffer = MediaBuffer.groupOf(buffer, list);
                    }
                    Log.d(TAG, "upscale [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
                    try {
                        sumeClientNewMotionPhotoVSWUpscaler.release();
                        return buffer;
                    } catch (Error | Exception e2) {
                        Log.e(TAG, "release failed. e=" + e2.getMessage());
                        return buffer;
                    }
                } catch (Error | Exception e11) {
                    e = e11;
                    Log.e(TAG, "upscale failed. e=" + e.getMessage());
                    if (sumeClientNewMotionPhotoVSWUpscaler != null) {
                        try {
                            sumeClientNewMotionPhotoVSWUpscaler.release();
                        } catch (Error | Exception e12) {
                            Log.e(TAG, "release failed. e=" + e12.getMessage());
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                sumeClient = sumeClientNewMotionPhotoVSWUpscaler;
                if (sumeClient != null) {
                    try {
                        sumeClient.release();
                    } catch (Error | Exception e13) {
                        Log.e(TAG, "release failed. e=" + e13.getMessage());
                    }
                }
                throw th;
            }
        } catch (Error | Exception e14) {
            e = e14;
            sumeClientNewMotionPhotoVSWUpscaler = null;
        } catch (Throwable th3) {
            th = th3;
            if (sumeClient != null) {
                sumeClient.release();
            }
            throw th;
        }
    }

    public static Bitmap upscale_backup(Context context, Bitmap bitmap) {
        SumeClient sumeClientNewMotionPhotoVSWUpscaler = null;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MutableMediaFormat mutableMediaFormatMutableImageOf = MediaFormat.mutableImageOf(new Object[]{Shape.rectOf(bitmap.getWidth(), bitmap.getHeight())});
                mutableMediaFormatMutableImageOf.setDataType(DataType.U8C4);
                mutableMediaFormatMutableImageOf.setColorFormat(ColorFormat.RGBA);
                MediaBuffer mediaBufferOf = MediaBuffer.of(mutableMediaFormatMutableImageOf, bitmap);
                sumeClientNewMotionPhotoVSWUpscaler = new NNDirector(ServiceProxy.of(context)).newMotionPhotoVSWUpscaler(new Option());
                Response response = (Response) ((Future) sumeClientNewMotionPhotoVSWUpscaler.run(mediaBufferOf)).get();
                Def.check(!response.isError());
                MediaBuffer buffer = response.getBuffer();
                Objects.requireNonNull(buffer);
                MediaBuffer mediaBuffer = buffer;
                Bitmap bitmap2 = (Bitmap) buffer.getTypedData(Bitmap.class);
                Log.d(TAG, "upscale [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
                try {
                    sumeClientNewMotionPhotoVSWUpscaler.release();
                    return bitmap2;
                } catch (Error | Exception e2) {
                    Log.e(TAG, "release failed. e=" + e2.getMessage());
                    return bitmap2;
                }
            } catch (Error | Exception e11) {
                Log.e(TAG, "upscale failed. e=" + e11.getMessage());
                if (sumeClientNewMotionPhotoVSWUpscaler != null) {
                    try {
                        sumeClientNewMotionPhotoVSWUpscaler.release();
                    } catch (Error | Exception e12) {
                        Log.e(TAG, "release failed. e=" + e12.getMessage());
                    }
                }
                return bitmap;
            }
        } catch (Throwable th2) {
            if (sumeClientNewMotionPhotoVSWUpscaler != null) {
                try {
                    sumeClientNewMotionPhotoVSWUpscaler.release();
                } catch (Error | Exception e13) {
                    Log.e(TAG, "release failed. e=" + e13.getMessage());
                }
            }
            throw th2;
        }
    }

    public boolean compose(Context context, File file, MediaBuffer mediaBuffer, Map<String, byte[]> map, File file2, long j11) throws Throwable {
        int i11;
        int i12;
        byte[] bArr;
        int length;
        boolean z9;
        if (!map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
            Log.e(TAG, "not supported since there is no MotionPhoto");
            return false;
        }
        MediaBuffer mediaBufferUpscale = upscale(context, mediaBuffer);
        if (mediaBufferUpscale == null) {
            Log.e(TAG, "Fail to upscale");
            return false;
        }
        boolean zIsJpeg = MotionPhotoVideoUtils.isJpeg(file2.toString());
        if (!encodeImage(file, mediaBufferUpscale, zIsJpeg, file2)) {
            Log.e(TAG, "Fail to encodeImage");
            return false;
        }
        XMPData xMPDataHasGainmap = hasGainmap(file2);
        Log.d(TAG, "hasHDR: " + xMPDataHasGainmap.hasHdr + " xmp: " + xMPDataHasGainmap.xmpSize);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        if (zIsJpeg) {
            XMPParser xMPParserCreate = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            randomAccessFile.length();
            try {
                if (map.containsKey("Long_Exposure_Effect_Info")) {
                    SemExtendedFormat.addData(file2, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, 1);
                }
                if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                    SemExtendedFormat.addData(file2, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME), 2608, 1);
                }
                xMPParserCreate.completeXmp(randomAccessFile.getFD(), j11);
                randomAccessFile = randomAccessFile;
                z9 = true;
            } catch (IOException unused) {
                Log.e(TAG, "Fail to add Data for MotionPhoto Data");
                randomAccessFile.close();
                return false;
            }
        } else {
            XMPParser xMPParserCreate2 = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate2.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            long length2 = file2.length();
            int i13 = ((int) length2) + 8;
            if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                byte[] bArr2 = map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME);
                i11 = 0;
                FileOutputStream fileOutputStream = new FileOutputStream(file2.toString(), true);
                length = bArr2.length;
                i12 = 1;
                int i14 = length + 8;
                fileOutputStream.write(new byte[]{(byte) (i14 >> 24), (byte) (i14 >> 16), (byte) (i14 >> 8), (byte) i14});
                fileOutputStream.write("mpvd".getBytes(StandardCharsets.UTF_8));
                fileOutputStream.write(bArr2);
                fileOutputStream.getChannel().truncate(length2 + ((long) i14));
                fileOutputStream.close();
                bArr = bArr2;
            } else {
                i11 = 0;
                i12 = 1;
                bArr = null;
                length = 0;
            }
            if (map.containsKey("Long_Exposure_Effect_Info")) {
                SemExtendedFormat.addData(file2, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, i12);
            }
            if (bArr != null) {
                int i15 = i11;
                byte[] bArr3 = {0, 0, 0, 0, (byte) (i13 >> 24), (byte) (i13 >> 16), (byte) (i13 >> 8), (byte) i13, (byte) (length >> 24), (byte) (length >> 16), (byte) (length >> 8), (byte) length};
                System.arraycopy(Constants.MOTION_PHOTO_V2_SIGNATURE.getBytes(StandardCharsets.UTF_8), i15, bArr3, i15, 4);
                z9 = true;
                SemExtendedFormat.addData(file2, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, bArr3, 2608, 1);
            } else {
                z9 = true;
            }
            xMPParserCreate2.completeXmp(randomAccessFile.getFD(), j11);
        }
        randomAccessFile.close();
        return z9;
    }

    public boolean encodeImage(File file, MediaBuffer mediaBuffer, boolean z9, File file2) throws IOException {
        ExifInterface exifInterface = new ExifInterface(file);
        int attributeInt = exifInterface.getAttributeInt("ImageWidth", 0);
        int attributeInt2 = exifInterface.getAttributeInt("ImageLength", 0);
        Log.i(TAG, " src width= " + attributeInt + " src height= " + attributeInt2);
        UniImgp.Option option = new UniImgp.Option();
        option.setPersistentInputFormat(MediaFormat.imageOf(new Object[0]));
        MutableMediaFormat mutableMediaFormatMutableOf = MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]);
        FileOutputStream fileOutputStream = new FileOutputStream(file2.toString());
        FileDescriptor fd2 = fileOutputStream.getFD();
        byte[] bArrCopyExifBuffer = copyExifBuffer(file);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrCopyExifBuffer.length);
        byteBufferAllocateDirect.put(bArrCopyExifBuffer);
        ArrayList arrayList = new ArrayList();
        arrayList.add(MediaBuffer.metadataBufferOf(1, byteBufferAllocateDirect));
        MediaBuffer mediaBufferGroupOf = MediaBuffer.groupOf(MediaBuffer.imageOf(new Object[]{DataType.U8C3, ColorFormat.BGR, Shape.of(mediaBuffer.getRows(), mediaBuffer.getCols()), mediaBuffer.getTypedData(ByteBuffer.class)}), arrayList);
        option.setPreferredColorFormat(ColorFormat.NV12);
        mutableMediaFormatMutableOf.set("encode-hdr", Boolean.TRUE);
        if (z9) {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.JPEG_QURAM);
        } else {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.HEIF);
        }
        mutableMediaFormatMutableOf.setShape(Shape.of(attributeInt2, attributeInt));
        option.setPersistentOutputFormat(mutableMediaFormatMutableOf);
        try {
            UniImgp.of(option).newOperator().run(mediaBufferGroupOf, MediaBuffer.mutableOf(MediaBuffer.of(MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]), fd2)));
            return true;
        } catch (Exception e2) {
            Log.e(TAG, "Fail to encoding, e = " + e2.getMessage());
            fileOutputStream.close();
            return false;
        } finally {
            fileOutputStream.close();
        }
    }

    public Bitmap getResizedBitmap(Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i11 / width, i12 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static MediaBuffer upscale(Context context, Bitmap bitmap) throws Throwable {
        SumeClient sumeClientNewMotionPhotoVSWUpscaler;
        SumeClient sumeClient = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MutableMediaFormat mutableMediaFormatMutableImageOf = MediaFormat.mutableImageOf(new Object[]{Shape.rectOf(bitmap.getWidth(), bitmap.getHeight())});
            mutableMediaFormatMutableImageOf.setDataType(DataType.U8C4);
            mutableMediaFormatMutableImageOf.setColorFormat(ColorFormat.RGBA);
            MediaBuffer mediaBufferOf = MediaBuffer.of(mutableMediaFormatMutableImageOf, bitmap);
            sumeClientNewMotionPhotoVSWUpscaler = new NNDirector(ServiceProxy.of(context)).newMotionPhotoVSWUpscaler(new Option());
            try {
                try {
                    Response response = (Response) ((Future) sumeClientNewMotionPhotoVSWUpscaler.run(mediaBufferOf, MediaBuffer.mutableImageOf(new Object[]{ColorFormat.BGR}))).get();
                    Def.check(!response.isError());
                    MediaBuffer buffer = response.getBuffer();
                    Objects.requireNonNull(buffer);
                    MediaBuffer mediaBuffer = buffer;
                    Log.d(TAG, "upscale [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
                    try {
                        sumeClientNewMotionPhotoVSWUpscaler.release();
                        return buffer;
                    } catch (Error | Exception e2) {
                        Log.e(TAG, "release failed. e=" + e2.getMessage());
                        return buffer;
                    }
                } catch (Error | Exception e11) {
                    e = e11;
                    Log.e(TAG, "upscale failed. e=" + e.getMessage());
                    if (sumeClientNewMotionPhotoVSWUpscaler != null) {
                        try {
                            sumeClientNewMotionPhotoVSWUpscaler.release();
                        } catch (Error | Exception e12) {
                            Log.e(TAG, "release failed. e=" + e12.getMessage());
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                sumeClient = sumeClientNewMotionPhotoVSWUpscaler;
                if (sumeClient != null) {
                    try {
                        sumeClient.release();
                    } catch (Error | Exception e13) {
                        Log.e(TAG, "release failed. e=" + e13.getMessage());
                    }
                }
                throw th;
            }
        } catch (Error | Exception e14) {
            e = e14;
            sumeClientNewMotionPhotoVSWUpscaler = null;
        } catch (Throwable th3) {
            th = th3;
            if (sumeClient != null) {
                sumeClient.release();
            }
            throw th;
        }
    }

    public boolean encodeImage(MediaBuffer mediaBuffer, boolean z9, File file) throws IOException {
        int attributeInt;
        int attributeInt2;
        MediaBuffer exifBuffer = mediaBuffer.getExifBuffer();
        if (exifBuffer == null) {
            Log.e(TAG, "No exif");
            attributeInt = 0;
            attributeInt2 = 0;
        } else {
            UniExifInterface uniExifInterface = (UniExifInterface) exifBuffer.getTypedData(UniExifInterface.class);
            attributeInt2 = uniExifInterface.getAttributeInt("ImageWidth", 0);
            attributeInt = uniExifInterface.getAttributeInt("ImageLength", 0);
            Log.i(TAG, "width=" + attributeInt2 + "height=" + attributeInt);
        }
        UniImgp.Option option = new UniImgp.Option();
        option.setPersistentInputFormat(MediaFormat.imageOf(new Object[0]));
        FileOutputStream fileOutputStream = new FileOutputStream(file.toString());
        FileDescriptor fd2 = fileOutputStream.getFD();
        MutableMediaFormat mutableMediaFormatMutableOf = MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]);
        option.setPreferredColorFormat(ColorFormat.NV12);
        if (z9) {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.JPEG_QURAM);
        } else {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.HEIF);
        }
        mutableMediaFormatMutableOf.setShape(Shape.of(attributeInt, attributeInt2));
        option.setPersistentOutputFormat(mutableMediaFormatMutableOf);
        try {
            UniImgp.of(option).newOperator().run(mediaBuffer, MediaBuffer.mutableOf(MediaBuffer.of(MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]), fd2)));
            return true;
        } catch (Exception e2) {
            Log.e(TAG, "Fail to encoding, e = " + e2.getMessage());
            fileOutputStream.close();
            return false;
        } finally {
            fileOutputStream.close();
        }
    }

    public boolean compose(Context context, MediaBuffer mediaBuffer, Map<String, byte[]> map, File file) throws Throwable {
        int i11;
        int i12;
        byte[] bArr;
        int length;
        boolean z9;
        if (!map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
            Log.e(TAG, "not supported since there is no MotionPhoto");
            return false;
        }
        MediaBuffer mediaBufferUpscale = upscale(context, mediaBuffer);
        if (mediaBufferUpscale == null) {
            Log.e(TAG, "Fail to upscale");
            return false;
        }
        boolean zIsJpeg = MotionPhotoVideoUtils.isJpeg(file.toString());
        if (!encodeImage(mediaBufferUpscale, zIsJpeg, file)) {
            Log.e(TAG, "Fail to encodeImage");
            return false;
        }
        XMPData xMPDataHasGainmap = hasGainmap(file);
        Log.d(TAG, "hasHDR: " + xMPDataHasGainmap.hasHdr + " xmp: " + xMPDataHasGainmap.xmpSize);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        if (zIsJpeg) {
            XMPParser xMPParserCreate = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            randomAccessFile.length();
            try {
                if (map.containsKey("Long_Exposure_Effect_Info")) {
                    SemExtendedFormat.addData(file, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, 1);
                }
                if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                    SemExtendedFormat.addData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME), 2608, 1);
                }
                xMPParserCreate.completeXmp(randomAccessFile.getFD(), 0L);
                randomAccessFile = randomAccessFile;
                z9 = true;
            } catch (IOException unused) {
                Log.e(TAG, "Fail to add Data for MotionPhoto Data");
                randomAccessFile.close();
                return false;
            }
        } else {
            XMPParser xMPParserCreate2 = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate2.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            long length2 = file.length();
            int i13 = ((int) length2) + 8;
            if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                byte[] bArr2 = map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME);
                FileOutputStream fileOutputStream = new FileOutputStream(file.toString(), true);
                length = bArr2.length;
                i11 = 0;
                int i14 = length + 8;
                i12 = 1;
                fileOutputStream.write(new byte[]{(byte) (i14 >> 24), (byte) (i14 >> 16), (byte) (i14 >> 8), (byte) i14});
                fileOutputStream.write("mpvd".getBytes(StandardCharsets.UTF_8));
                fileOutputStream.write(bArr2);
                fileOutputStream.getChannel().truncate(length2 + ((long) i14));
                fileOutputStream.close();
                bArr = bArr2;
            } else {
                i11 = 0;
                i12 = 1;
                bArr = null;
                length = 0;
            }
            if (map.containsKey("Long_Exposure_Effect_Info")) {
                SemExtendedFormat.addData(file, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, i12);
            }
            if (bArr != null) {
                int i15 = i11;
                byte[] bArr3 = {0, 0, 0, 0, (byte) (i13 >> 24), (byte) (i13 >> 16), (byte) (i13 >> 8), (byte) i13, (byte) (length >> 24), (byte) (length >> 16), (byte) (length >> 8), (byte) length};
                System.arraycopy(Constants.MOTION_PHOTO_V2_SIGNATURE.getBytes(StandardCharsets.UTF_8), i15, bArr3, i15, 4);
                z9 = true;
                SemExtendedFormat.addData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, bArr3, 2608, 1);
            } else {
                z9 = true;
            }
            xMPParserCreate2.completeXmp(randomAccessFile.getFD(), 0L);
        }
        randomAccessFile.close();
        return z9;
    }

    public boolean encodeImage(File file, Bitmap bitmap, File file2) throws IOException {
        ExifInterface exifInterface = new ExifInterface(file);
        int attributeInt = exifInterface.getAttributeInt("ImageWidth", 0);
        int attributeInt2 = exifInterface.getAttributeInt("ImageLength", 0);
        Log.i(TAG, " src width= " + attributeInt + " src height= " + attributeInt2);
        FileOutputStream fileOutputStream = new FileOutputStream(file2.toString());
        FileDescriptor fd2 = fileOutputStream.getFD();
        byte[] bArrCopyExifBuffer = copyExifBuffer(file);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrCopyExifBuffer.length);
        byteBufferAllocateDirect.put(bArrCopyExifBuffer);
        ArrayList arrayList = new ArrayList();
        arrayList.add(MediaBuffer.metadataBufferOf(1, byteBufferAllocateDirect));
        MediaBuffer mediaBufferOf = MediaBuffer.of(MediaType.IMAGE, new Object[]{bitmap, arrayList});
        MutableMediaFormat mutableMediaFormatMutableOf = MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]);
        if (MotionPhotoVideoUtils.isJpeg(file.toString())) {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.JPEG_QURAM);
        } else {
            mutableMediaFormatMutableOf.set("codec-type", CodecType.HEIF);
        }
        MutableMediaBuffer mutableMediaBufferMutableOf = MediaBuffer.mutableOf(MediaBuffer.of(MediaFormat.mutableOf(MediaType.COMPRESSED_IMAGE, new Object[0]), fd2));
        mutableMediaFormatMutableOf.setShape(Shape.of(attributeInt2, attributeInt));
        UniImgp.Option option = new UniImgp.Option();
        option.setPersistentInputFormat(MediaFormat.imageOf(new Object[0]));
        option.setPreferredColorFormat(ColorFormat.NV12);
        option.setPersistentOutputFormat(mutableMediaFormatMutableOf);
        try {
            UniImgp.of(option).newOperator().run(mediaBufferOf, mutableMediaBufferMutableOf);
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            Log.e(TAG, "Fail to encoding, e = " + e2.getMessage());
            fileOutputStream.close();
            return false;
        }
    }

    public boolean compose(Context context, MediaBuffer mediaBuffer, Map<String, byte[]> map, File file, long j11) throws Throwable {
        int i11;
        int i12;
        byte[] bArr;
        int length;
        boolean z9;
        if (!map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
            Log.e(TAG, "not supported since there is no MotionPhoto");
            return false;
        }
        MediaBuffer mediaBufferUpscale = upscale(context, mediaBuffer);
        if (mediaBufferUpscale == null) {
            Log.e(TAG, "Fail to upscale");
            return false;
        }
        boolean zIsJpeg = MotionPhotoVideoUtils.isJpeg(file.toString());
        if (!encodeImage(mediaBufferUpscale, zIsJpeg, file)) {
            Log.e(TAG, "Fail to encodeImage");
            return false;
        }
        XMPData xMPDataHasGainmap = hasGainmap(file);
        Log.d(TAG, "hasHDR: " + xMPDataHasGainmap.hasHdr + " xmp: " + xMPDataHasGainmap.xmpSize);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        if (zIsJpeg) {
            XMPParser xMPParserCreate = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            randomAccessFile.length();
            try {
                if (map.containsKey("Long_Exposure_Effect_Info")) {
                    SemExtendedFormat.addData(file, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, 1);
                }
                if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                    SemExtendedFormat.addData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME), 2608, 1);
                }
                xMPParserCreate.completeXmp(randomAccessFile.getFD(), j11);
                randomAccessFile = randomAccessFile;
                z9 = true;
            } catch (IOException unused) {
                Log.e(TAG, "Fail to add Data for MotionPhoto Data");
                randomAccessFile.close();
                return false;
            }
        } else {
            XMPParser xMPParserCreate2 = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate2.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            long length2 = file.length();
            int i13 = ((int) length2) + 8;
            if (map.containsKey(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME)) {
                byte[] bArr2 = map.get(MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME);
                i11 = 0;
                FileOutputStream fileOutputStream = new FileOutputStream(file.toString(), true);
                length = bArr2.length;
                i12 = 1;
                int i14 = length + 8;
                fileOutputStream.write(new byte[]{(byte) (i14 >> 24), (byte) (i14 >> 16), (byte) (i14 >> 8), (byte) i14});
                fileOutputStream.write("mpvd".getBytes(StandardCharsets.UTF_8));
                fileOutputStream.write(bArr2);
                fileOutputStream.getChannel().truncate(length2 + ((long) i14));
                fileOutputStream.close();
                bArr = bArr2;
            } else {
                i11 = 0;
                i12 = 1;
                bArr = null;
                length = 0;
            }
            if (map.containsKey("Long_Exposure_Effect_Info")) {
                SemExtendedFormat.addData(file, "Long_Exposure_Effect_Info", map.get("Long_Exposure_Effect_Info"), 3409, i12);
            }
            if (bArr != null) {
                int i15 = i11;
                byte[] bArr3 = {0, 0, 0, 0, (byte) (i13 >> 24), (byte) (i13 >> 16), (byte) (i13 >> 8), (byte) i13, (byte) (length >> 24), (byte) (length >> 16), (byte) (length >> 8), (byte) length};
                System.arraycopy(Constants.MOTION_PHOTO_V2_SIGNATURE.getBytes(StandardCharsets.UTF_8), i15, bArr3, i15, 4);
                z9 = true;
                SemExtendedFormat.addData(file, MotionPhotoParser.MOTION_PHOTO_DATA_KEY_NAME, bArr3, 2608, 1);
            } else {
                z9 = true;
            }
            xMPParserCreate2.completeXmp(randomAccessFile.getFD(), j11);
        }
        randomAccessFile.close();
        return z9;
    }

    public boolean compose(Context context, File file, Bitmap bitmap, File file2, long j11) throws Throwable {
        MediaBuffer mediaBufferUpscale = upscale(context, bitmap);
        if (mediaBufferUpscale == null) {
            Log.e(TAG, "Fail to upscale");
            return false;
        }
        if (!encodeImage(file, mediaBufferUpscale, MotionPhotoVideoUtils.isJpeg(file2.toString()), file2)) {
            Log.e(TAG, "Fail to encodeImage");
            return false;
        }
        XMPData xMPDataHasGainmap = hasGainmap(file2);
        Log.d(TAG, "hasHDR: " + xMPDataHasGainmap.hasHdr + " xmp: " + xMPDataHasGainmap.xmpSize);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        if (MotionPhotoVideoUtils.isJpeg(file.toString())) {
            XMPParser xMPParserCreate = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            randomAccessFile.length();
            int dataCount = SemExtendedFormat.getDataCount(file);
            String[] keyNameArray = SemExtendedFormat.getKeyNameArray(file);
            if (dataCount <= 0 || keyNameArray == null) {
                Log.e(TAG, "No sef in file");
            }
            for (String str : keyNameArray) {
                Log.i(TAG, "numSef : " + dataCount + " SEF Key : " + str);
                SemExtendedFormat.addData(file2, str, SemExtendedFormat.getData(file, str), SemExtendedFormat.getDataType(file, str), 1);
            }
            xMPParserCreate.completeXmp(randomAccessFile.getFD(), 0L);
        } else {
            XMPParser xMPParserCreate2 = XMPParser.INSTANCE.create(randomAccessFile.getFD());
            xMPParserCreate2.reserveXmp(xMPDataHasGainmap.xmpSize, xMPDataHasGainmap.hasHdr);
            MotionPhotoVideoUtils.VideoInfo videoDataPosition = MotionPhotoVideoUtils.getVideoDataPosition(file);
            if (videoDataPosition != null && videoDataPosition.getVideoLength() > 0) {
                long videoOffset = videoDataPosition.getVideoOffset();
                videoDataPosition.getVideoLength();
                int iIsMotionPhotoV2 = videoDataPosition.isMotionPhotoV2();
                if (iIsMotionPhotoV2 == 3 || iIsMotionPhotoV2 == 4) {
                    Log.d(TAG, "MotionPhotoV2");
                    long j12 = videoOffset - 8;
                    long length = file.length() - j12;
                    byte[] bArr = new byte[(int) length];
                    FileInputStream fileInputStream = new FileInputStream(file.toString());
                    fileInputStream.getChannel().position(j12);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    long length2 = file2.length();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2.toString(), true);
                    fileOutputStream.write(bArr);
                    fileOutputStream.getChannel().truncate(length2 + length);
                    fileOutputStream.close();
                    xMPParserCreate2.completeXmp(randomAccessFile.getFD(), 0L);
                } else {
                    Log.d(TAG, "Not MotionPhotoV2");
                }
            }
        }
        randomAccessFile.close();
        return true;
    }
}
