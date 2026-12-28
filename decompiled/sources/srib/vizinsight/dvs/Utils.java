package srib.vizinsight.dvs;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.icu.text.SimpleDateFormat;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import android.webkit.MimeTypeMap;
import com.samsung.android.motionphoto.utils.p066ex.MotionPhotoParser;
import com.samsung.android.motionphoto.utils.p066ex.MotionPhotoVideoUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class Utils {
    private static int THRESHOLD = 2868;
    private static int scaleFactor;

    public static Bitmap getDownSizedBitmap(Bitmap bitmap) {
        scaleFactor = 0;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMax = Math.max(width, height);
        if (iMax <= THRESHOLD) {
            return bitmap;
        }
        boolean z9 = height > width;
        float f11 = z9 ? width / height : height / width;
        Log.d("Utils", "getResizedBitmap ratio:" + f11 + " isPortrait:" + z9 + " THRESHOLD:" + THRESHOLD);
        while (iMax > THRESHOLD) {
            iMax /= 2;
            scaleFactor++;
            Log.d("Utils", "getResizedBitmap scaleFactor:" + scaleFactor);
        }
        float f12 = iMax;
        int i11 = (int) (f11 * f12);
        float f13 = z9 ? i11 : f12;
        if (!z9) {
            f12 = i11;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) f13, (int) f12, true);
        Log.d("Utils", "getResizedBitmap final width:" + bitmapCreateScaledBitmap.getWidth() + " height:" + bitmapCreateScaledBitmap.getHeight());
        return bitmapCreateScaledBitmap;
    }

    public static String getFilePath(Context context, Uri uri) throws URISyntaxException {
        Uri uri2;
        String str;
        String[] strArr;
        if (!DocumentsContract.isDocumentUri(context.getApplicationContext(), uri)) {
            uri2 = uri;
            str = null;
            strArr = null;
        } else {
            if (isExternalStorageDocument(uri)) {
                return Environment.getExternalStorageDirectory() + "/" + DocumentsContract.getDocumentId(uri).split(":")[1];
            }
            if (isDownloadsDocument(uri)) {
                uri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue());
            } else if (isMediaDocument(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                String str2 = strArrSplit[0];
                if ("image".equals(str2)) {
                    uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str2)) {
                    uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str2)) {
                    uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                uri2 = uri;
                str = "_id=?";
                strArr = new String[]{strArrSplit[1]};
            }
            uri2 = uri;
            str = null;
            strArr = null;
        }
        if ("content".equalsIgnoreCase(uri2.getScheme())) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_data"}, str, strArr, null);
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(columnIndexOrThrow);
                }
            } catch (Exception unused) {
            }
        } else if ("file".equalsIgnoreCase(uri2.getScheme())) {
            return uri2.getPath();
        }
        return null;
    }

    public static String getGIFORVideoPath(String str, String str2, int i11) {
        AbstractC0073a.m145A("getGIFORVideoPath : inputImagePath : ", str, "Utils");
        if (str == null || str.lastIndexOf("/") == -1) {
            return null;
        }
        String strSubstring = str.substring(str.lastIndexOf(".") + 1);
        String str3 = i11 == 0 ? "gif" : strSubstring;
        return str.replaceAll(AbstractC2834b.m8492i(".", strSubstring), str2 + "." + str3);
    }

    public static int getImageOrientation(String str) {
        ExifInterface exifInterface;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException e2) {
            e2.printStackTrace();
            exifInterface = null;
        }
        return exifInterface.getAttributeInt("Orientation", 0);
    }

    public static String getImagePath(String str, String str2) {
        if (str == null || str.lastIndexOf("/") == -1) {
            return null;
        }
        return str.replaceAll(AbstractC2834b.m8492i(".", str.substring(str.lastIndexOf(".") + 1)), str2 + ".png");
    }

    public static int getIndexFromTime(int i11, int i12, int i13) {
        if (i11 >= i13) {
            return i12 - 1;
        }
        int i14 = i11 % i13;
        if (i14 < 0) {
            i14 += i13;
        }
        return (int) Math.round((((double) (i12 - 1)) / ((double) i13)) * ((double) i14));
    }

    public static Size getLowerResolution(float f11, float f12, int i11, int i12) {
        StringBuilder sbM172x = AbstractC0073a.m172x("getLowerResolution frameWidth:", " frameHeight:", " max_res:", f11, f12);
        sbM172x.append(i12);
        sbM172x.append("orientation:");
        sbM172x.append(i11);
        Log.i("Utils", sbM172x.toString());
        if (i12 != -1) {
            float f13 = i12;
            if (f11 > f13 || f12 > f13) {
                if (f11 > f12) {
                    f12 = (f12 / f11) * f13;
                    f11 = f13;
                } else {
                    f11 = (f11 / f12) * f13;
                    f12 = f13;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("getLowerResolution Final new frameWidth:");
        int i13 = (int) f11;
        sb2.append(i13);
        sb2.append(" new frameHeight:");
        sb2.append(f12);
        Log.i("Utils", sb2.toString());
        return new Size(i13, (int) f12);
    }

    public static String getPath(Context context, Uri uri) {
        String filePath = null;
        if (uri == null) {
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        if (cursorQuery == null) {
            try {
                filePath = getFilePath(context, uri);
            } catch (URISyntaxException e2) {
                e2.printStackTrace();
            }
            AbstractC0073a.m145A("Returning from B ", filePath, "Utils");
            return filePath;
        }
        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(columnIndexOrThrow);
        cursorQuery.close();
        AbstractC0073a.m145A("Returning from A ", string, "Utils");
        return string;
    }

    public static byte[] getRGBA(int i11, int i12, Bitmap bitmap) throws OutOfMemoryError {
        int[] iArr = new int[i11 * i12];
        byte[] bArr = new byte[i11 * 4 * i12];
        bitmap.getPixels(iArr, 0, i11, 0, 0, i11, i12);
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            for (int i16 = 0; i16 < i11; i16++) {
                int i17 = iArr[i14];
                int i18 = ((-16777216) & i17) >> 24;
                int i19 = (16711680 & i17) >> 16;
                int i21 = (65280 & i17) >> 8;
                int i22 = i17 & ScoverState.TYPE_NFC_SMART_COVER;
                int i23 = i13 + 1;
                if (i19 < 0) {
                    i19 = 0;
                } else if (i19 > 255) {
                    i19 = 255;
                }
                bArr[i13] = (byte) i19;
                int i24 = i13 + 2;
                if (i21 < 0) {
                    i21 = 0;
                } else if (i21 > 255) {
                    i21 = 255;
                }
                bArr[i23] = (byte) i21;
                int i25 = i13 + 3;
                if (i22 < 0) {
                    i22 = 0;
                } else if (i22 > 255) {
                    i22 = 255;
                }
                bArr[i24] = (byte) i22;
                i13 += 4;
                if (i18 < 0) {
                    i18 = 0;
                } else if (i18 > 255) {
                    i18 = 255;
                }
                bArr[i25] = (byte) i18;
                i14++;
            }
        }
        return bArr;
    }

    public static String getResultFilePath(Context context, Uri uri) {
        String str = get_video_folder_name();
        Log.d("Utils", "getGifFilePath : gallery_folder_name : " + str);
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        Log.d("Utils", "getGifFilePath : currentDateandTime : " + str2);
        String str3 = "Clipped_image_" + str2 + ".gif";
        Log.d("Utils", "getGifFilePath : image_folder_name : " + str3);
        String str4 = str + str3;
        AbstractC0073a.m145A("getGifFilePath : gif_result_filepath : ", str4, "Utils");
        return str4;
    }

    public static MotionPhotoVideoUtils.MotionPhotoInfo getSEFDataPosition(File file) {
        MotionPhotoParser.DataPosition64 sEFTail = new MotionPhotoParser(file).parseSEFTail(isJpeg(file.toString()));
        if (sEFTail == null) {
            Log.e("Utils getSEFDataPosition", "Fail to get sef info");
            return null;
        }
        Log.d("Utils getSEFDataPosition", "MP info - offset:" + sEFTail.getOffset() + " length:" + sEFTail.getLength());
        return new MotionPhotoVideoUtils.MotionPhotoInfo(sEFTail.getOffset(), sEFTail.getLength(), sEFTail.getIsMPV2());
    }

    public static int getScaleFactor() {
        return scaleFactor;
    }

    public static int getTimeFromIndex(int i11, int i12, int i13, int i14) {
        return Math.max(((int) ((((double) (i13 - 1)) / ((double) i12)) * ((double) i11))) - ((int) ((75.0d / ((double) i14)) * 10.0d)), 0);
    }

    public static Bitmap get_exif_corrected_bitmap(String str) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            Matrix matrix = new Matrix();
            if (attributeInt == 3) {
                matrix.preRotate(180.0f);
            } else if (attributeInt == 6) {
                matrix.preRotate(90.0f);
            } else if (attributeInt == 8) {
                matrix.preRotate(270.0f);
            }
            return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, false);
        } catch (Exception e2) {
            e2.printStackTrace();
            return bitmapDecodeFile;
        }
    }

    public static String get_video_folder_name() {
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        AbstractC0073a.m145A("getGifFilePath : gallery_folder_path : ", absolutePath, "Utils");
        try {
            return absolutePath + "/DCIM/Clipped images/";
        } catch (ArrayIndexOutOfBoundsException unused) {
            return "/sdcard/DCIM/Clipped images/";
        }
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isJpeg(String str) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg");
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isValidImagePath(String str) {
        if (str == null || str.lastIndexOf(".") == -1) {
            return false;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(str.lastIndexOf(".") + 1)).split("/")[0].equals("image");
    }

    public static void list_files(String str, ArrayList<File> arrayList) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                arrayList.add(file);
            } else if (file.isDirectory()) {
                list_files(file.getAbsolutePath(), arrayList);
            }
        }
    }

    public static void list_files_in_first_dir(String str, ArrayList<File> arrayList) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                arrayList.add(file);
            } else {
                file.isDirectory();
            }
        }
    }

    public static Bitmap overlay(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, new Matrix(), null);
        canvas.drawBitmap(bitmap2, new Matrix(), null);
        return bitmapCreateBitmap;
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        switch (i11) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
            default:
                return bitmap;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
