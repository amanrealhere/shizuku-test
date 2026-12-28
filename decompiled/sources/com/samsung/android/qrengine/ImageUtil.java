package com.samsung.android.qrengine;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.Image;
import android.os.Environment;
import android.util.Log;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class ImageUtil {
    static final int kMaxChannelValue = 262143;

    public static Bitmap ARGB8888bytes2Bitmap(byte[] bArr, int i11, int i12) {
        removeAlpha(bArr);
        return RGB888bytes2Bitmap(bArr, i11, i12);
    }

    public static Bitmap RGB888bytes2Bitmap(byte[] bArr, int i11, int i12) {
        int[] iArr = new int[i11 * i12];
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = (i13 * i11) + i14;
                int i16 = i15 * 3;
                iArr[i15] = (bArr[i16 + 2] & 255) | ((bArr[i16] << 16) & 16711680) | (-16777216) | ((bArr[i16 + 1] << 8) & 65280);
            }
        }
        return Bitmap.createBitmap(iArr, i11, i12, Bitmap.Config.ARGB_8888);
    }

    private static int YUV2RGB(int i11, int i12, int i13) {
        int i14 = i11 - 16;
        int i15 = 0;
        if (i14 < 0) {
            i14 = 0;
        }
        int i16 = i12 - 128;
        int i17 = i13 - 128;
        int i18 = i14 * 1192;
        int i19 = (i17 * 1634) + i18;
        int i21 = (i18 - (i17 * 833)) - (i16 * SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
        int i22 = (i16 * 2066) + i18;
        if (i19 > kMaxChannelValue) {
            i19 = kMaxChannelValue;
        } else if (i19 < 0) {
            i19 = 0;
        }
        if (i21 > kMaxChannelValue) {
            i21 = kMaxChannelValue;
        } else if (i21 < 0) {
            i21 = 0;
        }
        if (i22 > kMaxChannelValue) {
            i15 = kMaxChannelValue;
        } else if (i22 >= 0) {
            i15 = i22;
        }
        return ((i19 << 6) & 16711680) | (-16777216) | ((i21 >> 2) & 65280) | ((i15 >> 10) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    public static void YUV_420P_bytes_2_ARGB_8888_bytes(byte[] bArr, byte[] bArr2, int i11, int i12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = i11 * i12;
        int i14 = i11 / 2;
        int i15 = (i13 / 4) + i13;
        int i16 = 0;
        for (int i17 = 0; i17 < i12; i17++) {
            for (int i18 = 0; i18 < i11; i18++) {
                int i19 = (bArr2[(i17 * i11) + i18] & 255) - 16;
                if (i19 < 0) {
                    i19 = 0;
                }
                int i21 = (i18 / 4) + ((i17 / 2) * i14);
                int i22 = (bArr2[i21 + i15] & 255) - 128;
                int i23 = (bArr2[i21 + i13] & 255) - 128;
                int i24 = i19 * 1192;
                int i25 = (i22 * 1634) + i24;
                int i26 = (i24 - (i22 * 833)) - (i23 * SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
                int i27 = (i23 * 2066) + i24;
                if (i25 < 0) {
                    i25 = 0;
                } else if (i25 > kMaxChannelValue) {
                    i25 = kMaxChannelValue;
                }
                if (i26 < 0) {
                    i26 = 0;
                } else if (i26 > kMaxChannelValue) {
                    i26 = kMaxChannelValue;
                }
                if (i27 < 0) {
                    i27 = 0;
                } else if (i27 > kMaxChannelValue) {
                    i27 = kMaxChannelValue;
                }
                bArr[i16] = (byte) (i25 >> 10);
                bArr[i16 + 1] = (byte) (i26 >> 10);
                int i28 = i16 + 3;
                bArr[i16 + 2] = (byte) (i27 >> 10);
                i16 += 4;
                bArr[i28] = -1;
            }
        }
        System.out.println("YUV420PToARGB8888 cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static Bitmap adjustPhotoRotation(Bitmap bitmap, int i11) {
        float height;
        float width;
        Matrix matrix = new Matrix();
        matrix.setRotate(i11, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        if (i11 == 90) {
            height = bitmap.getHeight();
            width = 0.0f;
        } else {
            height = bitmap.getHeight();
            width = bitmap.getWidth();
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        matrix.postTranslate(height - fArr[2], width - fArr[5]);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, new Paint());
        return bitmapCreateBitmap;
    }

    public static byte[] argbIntArray_to_rgbByteArray(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 3];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            byte b9 = (byte) ((16711680 & i12) >> 16);
            byte b11 = (byte) ((65280 & i12) >> 8);
            byte b12 = (byte) (i12 & ScoverState.TYPE_NFC_SMART_COVER);
            int i13 = i11 * 3;
            bArr[i13] = b9;
            bArr[i13 + 1] = b11;
            bArr[i13 + 2] = b12;
        }
        return bArr;
    }

    public static byte[] bitmapToRGBbytes(Bitmap bitmap) {
        int height = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr = new int[height];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        System.out.println("temp size :" + height);
        Log.i("ImageUtil", "bitmap size :" + bitmap.getWidth() + ": " + bitmap.getHeight());
        return argbIntArray_to_rgbByteArray(iArr);
    }

    public static void convertYUV420SPToARGB8888(byte[] bArr, int i11, int i12, int[] iArr) {
        int i13 = i11 * i12;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = ((i15 >> 1) * i11) + i13;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < i11) {
                int i21 = bArr[i14] & 255;
                if ((i17 & 1) == 0) {
                    int i22 = i16 + 1;
                    i19 = bArr[i16] & 255;
                    i16 += 2;
                    i18 = bArr[i22] & 255;
                }
                iArr[i14] = YUV2RGB(i21, i18, i19);
                i17++;
                i14++;
            }
        }
    }

    public static Bitmap enlarge(Bitmap bitmap, float f11, float f12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f11 / width, f12 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static byte[] fixedYuv420pImage2_ARGB_8888__Bytes(Image image) {
        int length = image.getPlanes().length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            ByteBuffer buffer = image.getPlanes()[i11].getBuffer();
            if (buffer != null) {
                System.out.println("byte buffer size: " + buffer.remaining());
                iArr[i11] = buffer.remaining();
            }
        }
        int i12 = iArr[0];
        byte[] bArr = new byte[i12 * 4];
        int i13 = i12 / iArr[1];
        System.out.println("ratio: " + i13);
        Image.Plane[] planes = image.getPlanes();
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = (planes[0].getBuffer().get(i15) & 255) - 16;
            if (i16 < 0) {
                i16 = 0;
            }
            int i17 = i15 / i13;
            int i18 = planes[1].getBuffer().remaining() > i17 ? (planes[1].getBuffer().get(i17) & 255) - 128 : 0;
            int i19 = planes[2].getBuffer().remaining() > i17 ? (planes[2].getBuffer().get(i17) & 255) - 128 : 0;
            if (i15 % 2 == 1) {
                int i21 = i19;
                i19 = i18;
                i18 = i21;
            }
            int i22 = i16 * 1192;
            int i23 = (i18 * 1634) + i22;
            int i24 = (i22 - (i18 * 833)) - (i19 * SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
            int i25 = (i19 * 2066) + i22;
            if (i23 < 0) {
                i23 = 0;
            } else if (i23 > kMaxChannelValue) {
                i23 = kMaxChannelValue;
            }
            if (i24 < 0) {
                i24 = 0;
            } else if (i24 > kMaxChannelValue) {
                i24 = kMaxChannelValue;
            }
            if (i25 < 0) {
                i25 = 0;
            } else if (i25 > kMaxChannelValue) {
                i25 = kMaxChannelValue;
            }
            bArr[i14] = (byte) (i23 >> 10);
            bArr[i14 + 1] = (byte) (i24 >> 10);
            int i26 = i14 + 3;
            bArr[i14 + 2] = (byte) (i25 >> 10);
            i14 += 4;
            bArr[i26] = -1;
        }
        image.close();
        return bArr;
    }

    public static Matrix getTransformationMatrix(int i11, int i12, int i13, int i14, int i15, boolean z9) {
        Matrix matrix = new Matrix();
        if (i15 != 0) {
            if (i15 % 90 != 0) {
                Log.d("ImageUtil", "Rotation of %d % 90 != 0");
            }
            matrix.postTranslate((-i11) / 2.0f, (-i12) / 2.0f);
            matrix.postRotate(i15);
        }
        boolean z11 = (Math.abs(i15) + 90) % 180 == 0;
        int i16 = z11 ? i12 : i11;
        if (!z11) {
            i11 = i12;
        }
        if (i16 != i13 || i11 != i14) {
            float f11 = i13 / i16;
            float f12 = i14 / i11;
            if (z9) {
                float fMax = Math.max(f11, f12);
                matrix.postScale(fMax, fMax);
            } else {
                matrix.postScale(f11, f12);
            }
        }
        if (i15 != 0) {
            matrix.postTranslate(i13 / 2.0f, i14 / 2.0f);
        }
        return matrix;
    }

    public static Bitmap jpegBytesToBitmap(byte[] bArr) {
        if (bArr != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    public static Bitmap rectBitmap(Bitmap bitmap, int i11, int i12, int i13, int i14) {
        return Bitmap.createBitmap(bitmap, i11, i12, i13 - i11, i14 - i12, (Matrix) null, false);
    }

    public static void removeAlpha(byte[] bArr) {
        int length = bArr.length;
        int i11 = 0;
        for (int i12 = 1; i12 <= length; i12++) {
            if (i12 % 4 != 0) {
                bArr[i11] = bArr[i12 - 1];
                i11++;
            }
        }
    }

    public static String save(Bitmap bitmap, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStorageDirectory().toString());
        sb2.append("/");
        String strM168t = AbstractC0073a.m168t(sb2, Environment.DIRECTORY_PICTURES, "/", str, ".png");
        System.out.println(strM168t);
        try {
            File file = new File(strM168t);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return strM168t;
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.d("SRCB/ImageUtil", "save file fail");
            return null;
        }
    }

    public static byte[] yuv420pImage2Bytes(Image image) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((image.getHeight() * image.getWidth()) * 3) / 2);
        int[] iArr = new int[image.getPlanes().length];
        for (int i11 = 0; i11 < image.getPlanes().length; i11++) {
            ByteBuffer buffer = image.getPlanes()[i11].getBuffer();
            if (buffer != null) {
                System.out.println("byte buffer size: " + buffer.remaining());
                iArr[i11] = buffer.remaining();
                if (i11 == 0) {
                    byteBufferAllocate.put(buffer);
                } else {
                    int i12 = iArr[0];
                    int i13 = iArr[1];
                    if (i12 == i13 * 2) {
                        for (int i14 = 0; i14 < buffer.remaining(); i14 += 2) {
                            byteBufferAllocate.put(buffer.get(i14));
                        }
                    } else if (i12 == i13 * 4) {
                        byteBufferAllocate.put(buffer);
                    }
                }
            }
        }
        image.close();
        System.out.println(byteBufferAllocate.array().length);
        return byteBufferAllocate.array();
    }
}
