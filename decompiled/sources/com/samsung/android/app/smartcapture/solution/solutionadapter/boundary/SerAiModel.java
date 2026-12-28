package com.samsung.android.app.smartcapture.solution.solutionadapter.boundary;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelInfo;
import com.samsung.android.app.smartcapture.solution.util.TFLiteModelLoader;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.TensorFlowLite;

/* JADX INFO: loaded from: classes.dex */
public class SerAiModel extends SerModel {

    /* JADX INFO: renamed from: a */
    public final Boolean f16975a = Boolean.FALSE;

    /* JADX INFO: renamed from: b */
    public Interpreter f16976b = null;

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: d */
    public final void mo8055d() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Interpreter interpreter = this.f16976b;
        if (interpreter != null) {
            interpreter.close();
            this.f16976b = null;
        }
        Log.i("SerAiModel", "deInit time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: f */
    public final SerModel.Result mo8056f(Bitmap bitmap) {
        ArrayList arrayList;
        long j11;
        long[][] jArr;
        Bitmap bitmap2;
        Log.i("SerAiModel", "Input Image Dims => W: " + bitmap.getWidth() + " H: " + bitmap.getHeight());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f16976b == null) {
            Log.e("SerAiModel", "Interpreter not created");
            return new SerModel.Result(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 768, 768, true);
        Log.i("SerAiModel", "Bitmap Resize time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(7077888);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        int[] iArr = new int[589824];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, 768, 0, 0, 768, 768);
        byte[] bArr = new byte[7077888];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 589824; i11 < i13; i13 = 589824) {
            int i14 = iArr[i11];
            int iFloatToIntBits = Float.floatToIntBits(((i14 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f);
            bArr[i12] = (byte) iFloatToIntBits;
            bArr[i12 + 1] = (byte) (iFloatToIntBits >> 8);
            bArr[i12 + 2] = (byte) (iFloatToIntBits >> 16);
            bArr[i12 + 3] = (byte) (iFloatToIntBits >> 24);
            int iFloatToIntBits2 = Float.floatToIntBits(((i14 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f);
            bArr[i12 + 4] = (byte) iFloatToIntBits2;
            bArr[i12 + 5] = (byte) (iFloatToIntBits2 >> 8);
            bArr[i12 + 6] = (byte) (iFloatToIntBits2 >> 16);
            bArr[i12 + 7] = (byte) (iFloatToIntBits2 >> 24);
            int iFloatToIntBits3 = Float.floatToIntBits((i14 & ScoverState.TYPE_NFC_SMART_COVER) / 255.0f);
            bArr[i12 + 8] = (byte) iFloatToIntBits3;
            bArr[i12 + 9] = (byte) (iFloatToIntBits3 >> 8);
            int i15 = i12 + 11;
            bArr[i12 + 10] = (byte) (iFloatToIntBits3 >> 16);
            i12 += 12;
            bArr[i15] = (byte) (iFloatToIntBits3 >> 24);
            i11++;
        }
        byteBufferAllocateDirect.put(bArr);
        Log.i("SerAiModel", "Buffer creation time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis3));
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Object[] objArr = {byteBufferAllocateDirect};
        int i16 = 150;
        long[][] jArr2 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 1, 150);
        Class cls = Float.TYPE;
        float[][][] fArr = (float[][][]) Array.newInstance((Class<?>) cls, 1, 150, 4);
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, 1, 150);
        HashMap map = new HashMap();
        map.put(0, jArr2);
        map.put(1, fArr);
        map.put(2, fArr2);
        Log.i("SerAiModel", "Model inputs preparation time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis4));
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        try {
            this.f16976b.m17012h(objArr, map);
            Log.i("SerAiModel", "Model Inference(Only) time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis5));
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            int i17 = 0;
            int i18 = 0;
            while (true) {
                if (i17 >= i16) {
                    arrayList = arrayList2;
                    j11 = jCurrentTimeMillis6;
                    break;
                }
                Rect rect = new Rect();
                j11 = jCurrentTimeMillis6;
                rect.left = (int) Math.ceil(fArr[0][i17][0]);
                rect.top = (int) Math.ceil(fArr[0][i17][1]);
                rect.right = Math.round(fArr[0][i17][2]);
                rect.bottom = Math.round(fArr[0][i17][3]);
                Rect rectM8059e = SerModel.m8059e(SerModel.m8060h(bitmapCreateScaledBitmap, rect), bitmap);
                float f11 = fArr2[0][i18];
                if (jArr2[0][i18] == 0 && f11 > 0.2f) {
                    arrayList2.add(rectM8059e);
                }
                if (f11 > 0.3f) {
                    arrayList = arrayList2;
                    jArr = jArr2;
                    bitmap2 = bitmapCreateScaledBitmap;
                    if ((rectM8059e.bottom - rectM8059e.top) * (rectM8059e.right - rectM8059e.left) > ((double) bitmap.getWidth()) * ((double) bitmap.getHeight()) * 0.001d) {
                        long j12 = jArr[0][i18];
                        if (j12 == 1 && f11 > 0.4f) {
                            arrayList3.add(rectM8059e);
                        } else if (j12 == 2) {
                            arrayList4.add(rectM8059e);
                        } else if (j12 == 3 && f11 > 0.4f) {
                            arrayList5.add(rectM8059e);
                        } else if (j12 == 4 && f11 > 0.4f) {
                            arrayList6.add(rectM8059e);
                        }
                    }
                    i18++;
                    i17++;
                    bitmapCreateScaledBitmap = bitmap2;
                    jCurrentTimeMillis6 = j11;
                    arrayList2 = arrayList;
                    jArr2 = jArr;
                    i16 = 150;
                } else {
                    arrayList = arrayList2;
                    jArr = jArr2;
                    bitmap2 = bitmapCreateScaledBitmap;
                }
                if (f11 < 0.2f) {
                    break;
                }
                i18++;
                i17++;
                bitmapCreateScaledBitmap = bitmap2;
                jCurrentTimeMillis6 = j11;
                arrayList2 = arrayList;
                jArr2 = jArr;
                i16 = 150;
            }
            Log.i("SerAiModel", "result before table post processing : " + arrayList3.size() + " images, " + arrayList.size() + " icons, " + arrayList4.size() + " Tables, " + arrayList5.size() + " rows, " + arrayList6.size() + " columns");
            long jNanoTime = System.nanoTime();
            SerModel.PostProcess.m8064d(arrayList4, arrayList5, arrayList6);
            long jNanoTime2 = System.nanoTime();
            StringBuilder sb2 = new StringBuilder("post processing time taken for table labels in micro second : ");
            sb2.append((jNanoTime2 - jNanoTime) / 1000);
            Log.i("SerAiModel", sb2.toString());
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            StringBuilder sb3 = new StringBuilder("Postprocessing time taken: ");
            sb3.append(jCurrentTimeMillis7 - j11);
            Log.i("SerAiModel", sb3.toString());
            Log.i("SerAiModel", "Inference time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            Log.i("SerAiModel", "result after table post processing : " + arrayList3.size() + " images, " + arrayList.size() + " icons, " + arrayList4.size() + " Tables, " + arrayList5.size() + " rows, " + arrayList6.size() + " columns");
            if (this.f16975a.booleanValue()) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(arrayList3);
                arrayList7.add(arrayList4);
                arrayList7.add(arrayList5);
                arrayList7.add(arrayList6);
                SerModel.m8058c(bitmap, arrayList7);
            }
            return new SerModel.Result(arrayList, arrayList3, arrayList4, arrayList5, arrayList6);
        } catch (Exception e2) {
            Log.e("SerAiModel", e2.toString());
            return new SerModel.Result(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: g */
    public final void mo8057g(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TensorFlowLite.m17019a();
            Log.i("SerAiModel", "Interpreter initialized.");
            TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
            TFLiteModelInfo tFLiteModelInfo = TFLiteModelInfo.SerAi;
            String modelName = tFLiteModelInfo.getModelName();
            boolean isResource = tFLiteModelInfo.getIsResource();
            tFLiteModelLoader.getClass();
            this.f16976b = TFLiteModelLoader.m8306a(context, modelName, false, isResource);
            Log.i("SerAiModel", "init time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e2) {
            this.f16976b = null;
            Log.e("SerAiModel", e2.toString());
        }
    }
}
