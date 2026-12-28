package com.samsung.android.imagetranslation.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Environment;
import androidx.fragment.app.C0422a2;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.jni.SceneText;
import gd.C5130a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import p610zc.C13105i;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.C13111o;

/* JADX INFO: loaded from: classes.dex */
public class Dump {
    public static boolean DISABLE_INPAINTING = false;
    public static boolean DUMP_ENABLE = true;
    public static String INPAINTING_MASK_LEVEL = "L";
    public static float INPAINTING_MASK_PADDING = 0.0f;
    private static boolean IS_ANNOTATION_ENABLED = false;
    public static boolean IS_INIT_DUMP_SUCCESS = false;
    public static boolean IS_INPAINTED_FRAME_ENABLED = false;
    public static boolean IS_INPAINTED_UPSCALED_IMAGE_DUMP = false;
    public static boolean IS_INPAINTING_MASK_DUMP_ENABLE = false;
    public static boolean IS_MASK_DUMP_ENABLE = false;
    public static boolean IS_OCR_DUMP_ENABLE = false;
    public static boolean IS_OCR_JSON_DUMP_ENABLED = false;
    public static boolean IS_ORIGINAL_IMAGE_DUMP = false;
    public static boolean IS_ORIGINAL_UPSCALED_IMAGE_DUMP = false;
    public static boolean IS_PADDED_POLY_ENABLED = false;
    public static boolean IS_RENDERED_FRAME_ENABLED = false;
    public static boolean IS_TRANSLATED_DUMP_ENABLED = false;
    public static boolean IS_UNIFORM_FONT_ENABLED = true;
    private static boolean LEVEL_CHAR = false;
    private static boolean LEVEL_LINE = false;
    private static boolean LEVEL_PARAGRAPH = false;
    private static boolean LEVEL_WORD = false;
    private static int LINE_WIDTH = 0;
    private static final String PREF_NAME = "LttEngineSharedPreference";
    public static boolean PRINT_BLOCK_TYPE = false;
    public static String RENDERING_TYPE = "H";
    private static final String TAG = "Dump";
    private static int TEXT_SIZE;

    public enum Key {
        PARAGRAPH,
        LINE,
        WORD,
        CHAR,
        OCR,
        MASK,
        INPAINTING_MASK,
        PADDED,
        ANNOTATION,
        RENDERED_FRAME,
        DUMP_OCR_JSON,
        DUMP_TRANSLATION_STRING,
        DUMP_INPAINTED_FRAME,
        DISABLE_INPAINTING,
        PRINT_BLOCK_TYPE,
        TEXT_RENDERED_FRAME,
        RENDERING_TYPE,
        LINE_WIDTH,
        TEXT_SIZE,
        INPAINTING_MASK_PADDING,
        INPAINTING_MASK_LEVEL,
        IS_UNIFORM_FONT_ENABLED
    }

    private static void annotatePolys(Point[] pointArr, Canvas canvas, Paint paint, float f11, Paint paint2) {
        Point point;
        Point point2;
        int i11 = 1;
        for (int i12 = 0; i12 < pointArr.length; i12++) {
            if (i12 == pointArr.length - 1) {
                point = new Point(pointArr[i12]);
                point2 = new Point(pointArr[0]);
            } else {
                point = new Point(pointArr[i12]);
                point2 = new Point(pointArr[i12 + 1]);
            }
            canvas.drawLine(point.x, point.y, point2.x, point2.y, paint);
            canvas.drawText(i11 + "", point.x, point.y, paint2);
            i11++;
        }
    }

    public static void createFolder(String str) {
        String str2 = TAG;
        LTTLogger.m8354d(str2, "make directory : " + str);
        File file = new File(str);
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        LTTLogger.m8354d(str2, "make directory!!, fail");
    }

    public static void drawOCR(Bitmap bitmap, CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, boolean z9) {
        char c11;
        if (!IS_INIT_DUMP_SUCCESS || !IS_OCR_DUMP_ENABLE) {
            LTTLogger.m8354d(TAG, "OCR Dump is not enabled");
            return;
        }
        char c12 = 1;
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        float f11 = TEXT_SIZE;
        float f12 = LINE_WIDTH;
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        paint2.setColor(-16776961);
        paint2.setStrokeWidth(f12);
        paint.setColor(-65536);
        paint.setTextSize(f11);
        int i11 = 0;
        for (SceneText sceneText : copyOnWriteArrayList) {
            paint2.setColor(-16776961);
            if (LEVEL_PARAGRAPH) {
                Point[] poly = sceneText.getPoly();
                String str = sceneText.isParagraphRendering() ? "H" : "L";
                if (PRINT_BLOCK_TYPE) {
                    Point point = poly[0];
                    c11 = c12;
                    canvas.drawText(str, point.x - 5, point.y - 2, paint);
                    Point point2 = poly[c11];
                    canvas.drawText("B-" + (i11 + 1), point2.x + 5, point2.y - 2, paint);
                } else {
                    c11 = c12;
                }
                if (sceneText.getBlockType() == LttOcrResult.BlockInfo.BLOCK_TYPE.TABULAR.ordinal()) {
                    paint2.setColor(-256);
                }
                drawRect(z9 ? sceneText.getPaddedBoxPoly() : sceneText.getPoly(), paint2, canvas, 15.0f, paint);
            } else {
                c11 = c12;
            }
            for (SceneText sceneText2 : sceneText.getComponents()) {
                paint2.setColor(-16711936);
                if (LEVEL_LINE) {
                    drawRect(sceneText2.getPoly(), paint2, canvas, 15.0f, paint);
                }
                for (SceneText sceneText3 : sceneText2.getComponents()) {
                    paint2.setColor(-65536);
                    if (LEVEL_WORD) {
                        drawRect(sceneText3.getPoly(), paint2, canvas, 15.0f, paint);
                    }
                    for (SceneText sceneText4 : sceneText3.getComponents()) {
                        paint2.setColor(-256);
                        if (LEVEL_CHAR) {
                            drawRect(sceneText4.getPoly(), paint2, canvas, 15.0f, paint);
                        }
                    }
                }
            }
            i11++;
            c12 = c11;
        }
        dumpBitmap(bitmapCopy, "ocr_dump_" + System.currentTimeMillis() + ".png", "OCR");
    }

    private static void drawRect(Point[] pointArr, Paint paint, Canvas canvas, float f11, Paint paint2) {
        Point point;
        Point point2;
        if (pointArr == null) {
            return;
        }
        int i11 = 0;
        while (i11 < pointArr.length) {
            if (i11 == pointArr.length - 1) {
                point = new Point(pointArr[i11]);
                point2 = new Point(pointArr[0]);
            } else {
                point = new Point(pointArr[i11]);
                point2 = new Point(pointArr[i11 + 1]);
            }
            Paint paint3 = paint;
            Canvas canvas2 = canvas;
            canvas2.drawLine(point.x, point.y, point2.x, point2.y, paint3);
            if (IS_ANNOTATION_ENABLED) {
                annotatePolys(pointArr, canvas2, paint3, f11, paint2);
            }
            i11++;
            canvas = canvas2;
            paint = paint3;
        }
    }

    public static void dumpBitmap(Bitmap bitmap, String str, String str2) {
        String str3 = TAG;
        LTTLogger.m8354d(str3, "Dump bitmap");
        if (!IS_INIT_DUMP_SUCCESS) {
            LTTLogger.m8354d(str3, "Dump is not initialized");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(getStoragePath(str2) + str);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                        LTTLogger.m8354d(str3, "bitmap dump success");
                        fileOutputStream2.close();
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        LTTLogger.m8355e(TAG, e.getMessage());
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    public static void dumpFile(String str, String str2, String str3) {
        String str4 = TAG;
        LTTLogger.m8354d(str4, "dumpFile");
        if (!IS_INIT_DUMP_SUCCESS) {
            LTTLogger.m8354d(str4, "Dump is not initialized");
            return;
        }
        try {
            File file = new File(getStoragePath(str3) + str2);
            if (!file.exists() && !file.createNewFile()) {
                throw new IOException("Failed to create file: " + file.getAbsolutePath());
            }
            FileWriter fileWriter = new FileWriter(file, true);
            try {
                fileWriter.write(str);
                fileWriter.close();
            } catch (Throwable th2) {
                try {
                    fileWriter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e2) {
            LTTLogger.m8355e(TAG, e2.getMessage());
        }
    }

    public static void dumpStringListToJsonFile(List<String> list, String str, String str2) {
        C13108l c13108l = new C13108l();
        C13105i c13105i = C13105i.f48275e;
        Objects.requireNonNull(c13105i);
        c13108l.f48310k = c13105i;
        C13107k c13107k = new C13107k(c13108l);
        Type type = new C5130a<List<String>>() { // from class: com.samsung.android.imagetranslation.common.Dump.1
        }.getType();
        StringBuilder sb2 = new StringBuilder();
        try {
            c13107k.m22579l(list, type, c13107k.m22576i(new C0422a2(sb2)));
            String string = sb2.toString();
            try {
                File file = new File(getStoragePath(str2) + str);
                if (!file.exists() && !file.createNewFile()) {
                    throw new IOException("Failed to create file: " + file.getAbsolutePath());
                }
                FileWriter fileWriter = new FileWriter(file, true);
                try {
                    fileWriter.write(string);
                    fileWriter.close();
                } catch (Throwable th2) {
                    try {
                        fileWriter.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Exception e2) {
                LTTLogger.m8355e(TAG, e2.getMessage());
            }
        } catch (IOException e11) {
            throw new C13111o(e11);
        }
    }

    public static SharedPreferences getSharedPreference(Context context) {
        return context.getSharedPreferences(PREF_NAME, 0);
    }

    public static String getStoragePath(String str) {
        String str2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + "/LttDump/" + str + "/";
        createFolder(str2);
        return str2;
    }

    public static void initDump(Context context) {
        if (!Config.IS_USER_DEBUG) {
            LTTLogger.m8354d(TAG, "Dump not supported as device is not userdebug binary");
            return;
        }
        SharedPreferences sharedPreference = getSharedPreference(context);
        Key key = Key.OCR;
        if (!sharedPreference.contains(key.toString()) || !DUMP_ENABLE) {
            IS_INIT_DUMP_SUCCESS = false;
            LTTLogger.m8354d(TAG, "Dump not initialized as dump file is not present");
            return;
        }
        IS_INIT_DUMP_SUCCESS = true;
        String str = TAG;
        LTTLogger.m8354d(str, "Dump initialized");
        if (sharedPreference.contains(key.toString())) {
            IS_OCR_DUMP_ENABLE = sharedPreference.getBoolean(key.toString(), false);
        }
        Key key2 = Key.MASK;
        if (sharedPreference.contains(key2.toString())) {
            IS_MASK_DUMP_ENABLE = sharedPreference.getBoolean(key2.toString(), false);
        }
        Key key3 = Key.INPAINTING_MASK;
        if (sharedPreference.contains(key3.toString())) {
            IS_INPAINTING_MASK_DUMP_ENABLE = sharedPreference.getBoolean(key3.toString(), false);
        }
        Key key4 = Key.PARAGRAPH;
        if (sharedPreference.contains(key4.toString())) {
            LEVEL_PARAGRAPH = sharedPreference.getBoolean(key4.toString(), false);
        }
        Key key5 = Key.LINE;
        if (sharedPreference.contains(key5.toString())) {
            LEVEL_LINE = sharedPreference.getBoolean(key5.toString(), false);
        }
        Key key6 = Key.WORD;
        if (sharedPreference.contains(key6.toString())) {
            LEVEL_WORD = sharedPreference.getBoolean(key6.toString(), false);
        }
        Key key7 = Key.CHAR;
        if (sharedPreference.contains(key7.toString())) {
            LEVEL_CHAR = sharedPreference.getBoolean(key7.toString(), false);
        }
        Key key8 = Key.PADDED;
        if (sharedPreference.contains(key8.toString())) {
            IS_PADDED_POLY_ENABLED = sharedPreference.getBoolean(key8.toString(), false);
        }
        Key key9 = Key.ANNOTATION;
        if (sharedPreference.contains(key9.toString())) {
            IS_ANNOTATION_ENABLED = sharedPreference.getBoolean(key9.toString(), false);
        }
        Key key10 = Key.RENDERED_FRAME;
        if (sharedPreference.contains(key10.toString())) {
            IS_RENDERED_FRAME_ENABLED = sharedPreference.getBoolean(key10.toString(), false);
        }
        Key key11 = Key.DUMP_OCR_JSON;
        if (sharedPreference.contains(key11.toString())) {
            IS_OCR_JSON_DUMP_ENABLED = sharedPreference.getBoolean(key11.toString(), false);
        }
        Key key12 = Key.DUMP_TRANSLATION_STRING;
        if (sharedPreference.contains(key12.toString())) {
            IS_TRANSLATED_DUMP_ENABLED = sharedPreference.getBoolean(key12.toString(), false);
        }
        Key key13 = Key.DUMP_INPAINTED_FRAME;
        if (sharedPreference.contains(key13.toString())) {
            IS_INPAINTED_FRAME_ENABLED = sharedPreference.getBoolean(key13.toString(), false);
        }
        Key key14 = Key.DISABLE_INPAINTING;
        if (sharedPreference.contains(key14.toString())) {
            DISABLE_INPAINTING = sharedPreference.getBoolean(key14.toString(), false);
        }
        Key key15 = Key.PRINT_BLOCK_TYPE;
        if (sharedPreference.contains(key15.toString())) {
            PRINT_BLOCK_TYPE = sharedPreference.getBoolean(key15.toString(), false);
        }
        Key key16 = Key.RENDERING_TYPE;
        if (sharedPreference.contains(key16.toString())) {
            RENDERING_TYPE = sharedPreference.getString(key16.toString(), "H");
        }
        Key key17 = Key.LINE_WIDTH;
        if (sharedPreference.contains(key17.toString())) {
            LINE_WIDTH = sharedPreference.getInt(key17.toString(), 5);
        }
        Key key18 = Key.TEXT_SIZE;
        if (sharedPreference.contains(key18.toString())) {
            TEXT_SIZE = sharedPreference.getInt(key18.toString(), 100);
        }
        Key key19 = Key.INPAINTING_MASK_PADDING;
        if (sharedPreference.contains(key19.toString())) {
            INPAINTING_MASK_PADDING = sharedPreference.getFloat(key19.toString(), 0.0f);
        }
        Key key20 = Key.INPAINTING_MASK_LEVEL;
        if (sharedPreference.contains(key20.toString())) {
            INPAINTING_MASK_LEVEL = sharedPreference.getString(key20.toString(), "L");
        }
        Key key21 = Key.IS_UNIFORM_FONT_ENABLED;
        if (sharedPreference.contains(key21.toString())) {
            IS_UNIFORM_FONT_ENABLED = sharedPreference.getBoolean(key21.toString(), true);
        }
        LTTLogger.m8354d(str, "IS_OCR_DUMP_ENABLE : " + IS_OCR_DUMP_ENABLE + "\nIS_MASK_DUMP_ENABLE : " + IS_MASK_DUMP_ENABLE + "\nIS_INPAINTING_MASK_DUMP_ENABLE : " + IS_INPAINTING_MASK_DUMP_ENABLE + "\nLEVEL_PARAGRAPH : " + LEVEL_PARAGRAPH + "\nLEVEL_LINE : " + LEVEL_LINE + "\nLEVEL_WORD : " + LEVEL_WORD + "\nLEVEL_CHAR : " + LEVEL_CHAR + "\nIS_PADDED_POLY_ENABLED : " + IS_PADDED_POLY_ENABLED + "\nIS_ANNOTATION_ENABLED : " + IS_ANNOTATION_ENABLED + "\nIS_RENDERED_FRAME_ENABLED :" + IS_RENDERED_FRAME_ENABLED + "\nIS_INPAINTED_FRAME_ENABLED :" + IS_INPAINTED_FRAME_ENABLED + "\nDISABLE_INPAINTING :" + DISABLE_INPAINTING + "\nPRINT_BLOCK_TYPE :" + PRINT_BLOCK_TYPE + "\nIS_OCR_JSON_DUMP_ENABLED :" + IS_OCR_JSON_DUMP_ENABLED + "\nTRANSLATED_RESULT_DUMP :" + IS_TRANSLATED_DUMP_ENABLED + "\nRENDERING_TYPE :" + RENDERING_TYPE + "\nLINE_WIDTH : " + LINE_WIDTH + "\nTEXT_SIZE : " + TEXT_SIZE + "\nINPAINTING_MASK_PADDING : " + INPAINTING_MASK_PADDING + "\nINPAINTING_MASK_LEVEL : " + INPAINTING_MASK_LEVEL + "\nIS_UNIFORM_FONT_ENABLED : " + IS_UNIFORM_FONT_ENABLED);
    }

    public static Bitmap intArrayToBitmap(int[] iArr, int i11, int i12) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            bitmapCreateBitmap.setPixel(i13 % i11, i13 / i11, Color.rgb(i14, i14, i14));
        }
        return bitmapCreateBitmap;
    }

    public static boolean isDumpEnabled() {
        return IS_INIT_DUMP_SUCCESS;
    }
}
