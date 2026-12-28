package com.samsung.android.motionphoto.utils.p066ex;

import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class JPEGParser {
    private static final String TAG = "JPEGParser";

    public static byte[] getExifData(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[2];
        try {
            fileInputStream.getChannel().position(0L);
            fileInputStream.read(bArr, 0, 2);
            long j11 = 2;
            while (fileInputStream.read(bArr, 0, 2) > 0) {
                long j12 = j11 + 2;
                Pair pair = new Pair(Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255));
                if (((Number) pair.first).intValue() != 255) {
                    Log.i(TAG, "this is not valid markers");
                    fileInputStream.close();
                    return null;
                }
                if ((208 > ((Number) pair.second).intValue() || 215 < ((Number) pair.second).intValue()) && ((Number) pair.second).intValue() == 225) {
                    int i11 = (fileInputStream.read() << 8) | fileInputStream.read();
                    byte[] bArr2 = new byte[4];
                    if (fileInputStream.read(bArr2) < 4) {
                        Log.e(TAG, "Fail to read exif Tag");
                        fileInputStream.close();
                        return null;
                    }
                    long j13 = 8 + j11;
                    if (new String(bArr2, "UTF-8").equals("Exif")) {
                        int i12 = i11 - 2;
                        byte[] bArr3 = new byte[i12];
                        fileInputStream.getChannel().position(j11 + 4);
                        fileInputStream.read(bArr3, 0, i12);
                        fileInputStream.close();
                        return bArr3;
                    }
                    Log.i(TAG, "Not exif " + i11);
                    long j14 = (long) (i11 + (-6));
                    fileInputStream.skip(j14);
                    j11 = j14 + j13;
                } else {
                    j11 = j12;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        fileInputStream.close();
        return null;
    }

    public MotionPhotoVideoUtils.XMPInformation getCoverImageXMPOffsetAndSize(FileInputStream fileInputStream) throws IOException {
        int i11 = 2;
        byte[] bArr = new byte[2];
        long size = fileInputStream.getChannel().size();
        try {
            fileInputStream.getChannel().position(0L);
            fileInputStream.read(bArr, 0, 2);
            while (fileInputStream.read(bArr, 0, i11) > 0) {
                Pair pair = new Pair(Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255));
                if (((Number) pair.first).intValue() != 255) {
                    Log.i(TAG, "this is not valid markers");
                    return null;
                }
                if (208 > ((Number) pair.second).intValue() || 215 < ((Number) pair.second).intValue()) {
                    if (((Number) pair.second).intValue() != 225) {
                        if (((Number) pair.second).intValue() == 226 || ((Number) pair.second).intValue() == 227 || ((Number) pair.second).intValue() == 228) {
                            Log.d(TAG, "Found data:" + pair.second);
                            int i12 = (fileInputStream.read() << 8) | fileInputStream.read();
                            long jPosition = fileInputStream.getChannel().position();
                            long j11 = (long) i12;
                            if (j11 <= size) {
                                long j12 = (jPosition - 2) + j11;
                                if (j12 <= size) {
                                    fileInputStream.getChannel().position(j12);
                                }
                            }
                            Log.w(TAG, "marker len:" + i12 + " is larger than fsize:" + size);
                            break;
                        }
                    } else {
                        int i13 = (fileInputStream.read() << 8) | fileInputStream.read();
                        long jPosition2 = fileInputStream.getChannel().position();
                        byte[] bArr2 = new byte[29];
                        fileInputStream.read(bArr2, 0, 29);
                        try {
                            byte[] bArr3 = new byte[29];
                            System.arraycopy(bArr2, 0, bArr3, 0, 29);
                            if (new String(bArr3, "UTF-8").equals(Constants.XMP_HEADER)) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("xmp offset: ");
                                long j13 = jPosition2 - 4;
                                sb2.append(j13);
                                sb2.append(" size: ");
                                int i14 = i13 + 2;
                                sb2.append(i14);
                                Log.i(TAG, sb2.toString());
                                fileInputStream.getChannel().position(j13);
                                byte[] bArr4 = new byte[i14];
                                fileInputStream.read(bArr4, 0, i14);
                                return new MotionPhotoVideoUtils.XMPInformation(j13, i14, bArr4);
                            }
                            byte[] bArr5 = new byte[5];
                            System.arraycopy(bArr2, 0, bArr5, 0, 5);
                            if (new String(bArr5, "UTF-8").equals(Constants.EXIF_HEADER)) {
                                fileInputStream.getChannel().position((jPosition2 - 2) + ((long) i13));
                            } else {
                                Log.i(TAG, "Not exif, not xmp");
                            }
                        } catch (UnsupportedEncodingException e2) {
                            Log.e(TAG, "hasXMPHeader:\n" + e2.getMessage());
                        }
                    }
                    i11 = 2;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }
}
