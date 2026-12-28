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
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.TensorFlowLite;

/* JADX INFO: loaded from: classes.dex */
public class SerBasicModel extends SerModel {

    /* JADX INFO: renamed from: a */
    public final Boolean f16977a = Boolean.FALSE;

    /* JADX INFO: renamed from: b */
    public Interpreter f16978b = null;

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: d */
    public final void mo8055d() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Interpreter interpreter = this.f16978b;
        if (interpreter != null) {
            interpreter.close();
            this.f16978b = null;
        }
        Log.i("SerBasicModel", "deInit time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: f */
    public final SerModel.Result mo8056f(Bitmap bitmap) {
        boolean z9;
        Log.i("SerBasicModel", "Input Image Dims => W: " + bitmap.getWidth() + " H: " + bitmap.getHeight());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f16978b == null) {
            Log.e("SerBasicModel", "Interpreter not created");
            return new SerModel.Result(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 768, 768, true);
        Log.i("SerBasicModel", "Bitmap Resize time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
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
        int i16 = 0;
        byteBufferAllocateDirect.put(bArr);
        Log.i("SerBasicModel", "Buffer creation time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis3));
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Object[] objArr = {byteBufferAllocateDirect};
        int i17 = 150;
        Class cls = Float.TYPE;
        float[][][] fArr = (float[][][]) Array.newInstance((Class<?>) cls, 1, 150, 4);
        int i18 = 6;
        float[][][] fArr2 = (float[][][]) Array.newInstance((Class<?>) cls, 1, 150, 6);
        HashMap map = new HashMap();
        map.put(0, fArr2);
        map.put(1, fArr);
        Log.i("SerBasicModel", "Model inputs preparation time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis4));
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        try {
            this.f16978b.m17012h(objArr, map);
            Log.i("SerBasicModel", "Model Inference(Only) time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis5));
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            int i19 = 0;
            while (i19 < i17) {
                float[][][] fArr3 = fArr2;
                int i21 = 0;
                int i22 = 0;
                double d11 = 0.0d;
                while (i21 < i18) {
                    double dExp = 1.0d / (Math.exp(fArr3[0][i19][i21] * (-1.0f)) + 1.0d);
                    if (dExp > d11) {
                        i22 = i21;
                        d11 = dExp;
                    }
                    i21++;
                    i18 = 6;
                }
                float[] fArr4 = fArr[0][i19];
                float f11 = fArr4[0];
                float f12 = fArr4[1];
                long j11 = jCurrentTimeMillis6;
                double d12 = f11;
                double d13 = ((double) fArr4[2]) * 0.5d;
                double d14 = d12 - d13;
                double d15 = 768;
                double d16 = d14 * d15;
                double d17 = f12;
                double d18 = ((double) fArr4[3]) * 0.5d;
                double d19 = (d17 - d18) * d15;
                double d21 = (d12 + d13) * d15;
                double d22 = (d17 + d18) * d15;
                Rect rect = new Rect();
                int i23 = i19;
                rect.left = (int) Math.ceil(d16);
                rect.top = (int) Math.ceil(d19);
                rect.right = (int) Math.round(d21);
                rect.bottom = (int) Math.round(d22);
                Rect rectM8059e = SerModel.m8059e(SerModel.m8060h(bitmapCreateScaledBitmap, rect), bitmap);
                if (d11 > 0.4f && i22 < 5) {
                    SerBasicModel$NMSUtil$RectDetails serBasicModel$NMSUtil$RectDetails = new SerBasicModel$NMSUtil$RectDetails();
                    serBasicModel$NMSUtil$RectDetails.f16979a = rectM8059e;
                    serBasicModel$NMSUtil$RectDetails.f16980b = d11;
                    serBasicModel$NMSUtil$RectDetails.f16981c = i22;
                    arrayList.add(serBasicModel$NMSUtil$RectDetails);
                }
                i19 = i23 + 1;
                fArr2 = fArr3;
                jCurrentTimeMillis6 = j11;
                i17 = 150;
                i18 = 6;
            }
            long j12 = jCurrentTimeMillis6;
            Log.i("SerBasicModel", "Postprocessing time taken: " + (System.currentTimeMillis() - j12));
            arrayList.sort(Comparator.comparingDouble(new C2629a()).reversed());
            ArrayList arrayList2 = new ArrayList();
            while (!arrayList.isEmpty()) {
                int i24 = i16;
                Rect rect2 = ((SerBasicModel$NMSUtil$RectDetails) arrayList.get(i24)).f16979a;
                arrayList2.add((SerBasicModel$NMSUtil$RectDetails) arrayList.get(i24));
                arrayList.remove(i24);
                int i25 = 0;
                while (i25 < arrayList.size()) {
                    Rect rect3 = ((SerBasicModel$NMSUtil$RectDetails) arrayList.get(i25)).f16979a;
                    int iMax = Math.max(rect2.left, rect3.left);
                    double dMax = Math.max(0, Math.min(rect2.bottom, rect3.bottom) - Math.max(rect2.top, rect3.top)) * Math.max(0, Math.min(rect2.right, rect3.right) - iMax);
                    if (dMax != 0.0d) {
                        dMax /= (((double) (rect2.height() * rect2.width())) + ((double) (rect3.height() * rect3.width()))) - dMax;
                    }
                    if (dMax > 0.5d) {
                        arrayList.remove(i25);
                    } else {
                        i25++;
                    }
                }
                i16 = 0;
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            int size = arrayList2.size();
            boolean[] zArr = new boolean[size];
            Arrays.fill(zArr, true);
            int i26 = 0;
            while (i26 < arrayList2.size()) {
                if (zArr[i26]) {
                    SerBasicModel$NMSUtil$RectDetails serBasicModel$NMSUtil$RectDetails2 = (SerBasicModel$NMSUtil$RectDetails) arrayList2.get(i26);
                    int i27 = 0;
                    while (i27 < arrayList2.size()) {
                        SerBasicModel$NMSUtil$RectDetails serBasicModel$NMSUtil$RectDetails3 = (SerBasicModel$NMSUtil$RectDetails) arrayList2.get(i27);
                        boolean[] zArr2 = zArr;
                        Rect rect4 = new Rect(serBasicModel$NMSUtil$RectDetails2.f16979a);
                        rect4.left -= 20;
                        rect4.top -= 20;
                        rect4.right += 20;
                        rect4.bottom += 20;
                        Rect rect5 = serBasicModel$NMSUtil$RectDetails3.f16979a;
                        double d23 = serBasicModel$NMSUtil$RectDetails3.f16980b;
                        if (rect4.contains(rect5)) {
                            double d24 = serBasicModel$NMSUtil$RectDetails3.f16981c;
                            double d25 = serBasicModel$NMSUtil$RectDetails2.f16981c;
                            if (d24 >= d25 || d23 >= 0.5d) {
                                z9 = false;
                            } else {
                                zArr2[i27] = false;
                                z9 = false;
                            }
                            double d26 = serBasicModel$NMSUtil$RectDetails2.f16980b;
                            if (d26 >= d23) {
                                if (d26 - d23 > 0.1d) {
                                    zArr2[i27] = z9;
                                }
                            } else if (d23 - d26 < 0.2d && d25 > d24) {
                                Rect rect6 = serBasicModel$NMSUtil$RectDetails3.f16979a;
                                boolean z11 = z9;
                                double dMax2 = Math.max(z11 ? 1 : 0, rect6.height()) * Math.max(z11 ? 1 : 0, rect6.width());
                                Rect rect7 = serBasicModel$NMSUtil$RectDetails2.f16979a;
                                if (dMax2 > ((double) (Math.max(z11 ? 1 : 0, rect7.height()) * Math.max(z11 ? 1 : 0, rect7.width()))) * 0.33d) {
                                    zArr2[i26] = z9;
                                }
                            }
                        } else {
                            i26 = i26;
                        }
                        i27++;
                        i26 = i26;
                        zArr = zArr2;
                    }
                }
                i26++;
                zArr = zArr;
            }
            boolean[] zArr3 = zArr;
            for (int i28 = 0; i28 < size; i28++) {
                if (zArr3[i28]) {
                    SerBasicModel$NMSUtil$RectDetails serBasicModel$NMSUtil$RectDetails4 = (SerBasicModel$NMSUtil$RectDetails) arrayList2.get(i28);
                    int i29 = serBasicModel$NMSUtil$RectDetails4.f16981c;
                    Rect rect8 = serBasicModel$NMSUtil$RectDetails4.f16979a;
                    double d27 = i29;
                    if (d27 == 0.0d || d27 == 1.0d) {
                        arrayList4.add(rect8);
                    } else if (d27 == 2.0d) {
                        arrayList5.add(rect8);
                    } else if (d27 == 3.0d) {
                        arrayList6.add(rect8);
                    } else if (d27 == 4.0d) {
                        arrayList7.add(rect8);
                    }
                }
            }
            Log.i("SerBasicModel", "result before table post processing : " + arrayList4.size() + " images, " + arrayList3.size() + " icons, " + arrayList5.size() + " Tables, " + arrayList6.size() + " rows, " + arrayList7.size() + " columns");
            long jNanoTime = System.nanoTime();
            SerModel.PostProcess.m8064d(arrayList5, arrayList6, arrayList7);
            long jNanoTime2 = System.nanoTime();
            Log.i("SerBasicModel", "result after table post processing : " + arrayList4.size() + " images, " + arrayList3.size() + " icons, " + arrayList5.size() + " Tables, " + arrayList6.size() + " rows, " + arrayList7.size() + " columns");
            StringBuilder sb2 = new StringBuilder("post processing time taken for table labels in micro second : ");
            sb2.append((jNanoTime2 - jNanoTime) / 1000);
            Log.i("SerBasicModel", sb2.toString());
            SerModel.Result result = new SerModel.Result(arrayList3, arrayList4, arrayList5, arrayList6, arrayList7);
            StringBuilder sb3 = new StringBuilder("E2E time taken: ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Log.i("SerBasicModel", sb3.toString());
            if (this.f16977a.booleanValue()) {
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(arrayList4);
                arrayList8.add(arrayList5);
                arrayList8.add(arrayList6);
                arrayList8.add(arrayList7);
                SerModel.m8058c(bitmap, arrayList8);
            }
            return result;
        } catch (Exception e2) {
            Log.e("SerBasicModel", e2.toString());
            return new SerModel.Result(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel
    /* JADX INFO: renamed from: g */
    public final void mo8057g(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TensorFlowLite.m17019a();
            Log.i("SerBasicModel", "Interpreter initialized.");
            TFLiteModelLoader tFLiteModelLoader = TFLiteModelLoader.f17651a;
            TFLiteModelInfo tFLiteModelInfo = TFLiteModelInfo.SerBasic;
            String modelName = tFLiteModelInfo.getModelName();
            boolean isResource = tFLiteModelInfo.getIsResource();
            tFLiteModelLoader.getClass();
            this.f16978b = TFLiteModelLoader.m8306a(context, modelName, false, isResource);
            Log.i("SerBasicModel", "init time taken: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e2) {
            this.f16978b = null;
            Log.e("SerBasicModel", e2.toString());
        }
    }
}
