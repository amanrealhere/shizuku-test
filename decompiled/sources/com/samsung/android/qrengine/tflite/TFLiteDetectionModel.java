package com.samsung.android.qrengine.tflite;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Vector;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes2.dex */
public class TFLiteDetectionModel implements Classifier {
    private static final float IMAGE_MEAN = 128.0f;
    private static final float IMAGE_STD = 128.0f;
    private static final int NUM_DETECTIONS = 10;
    private static final int NUM_THREADS = 2;
    private static final double THRESHOLD = 0.3d;
    private ByteBuffer imgData;
    private int inputSize;
    private int[] intValues;
    private boolean isModelQuantized;
    private Vector<String> labels = new Vector<>();
    private float[] numDetections;
    private float[][] outputClasses;
    private float[][][] outputLocations;
    private float[][] outputScores;
    private Interpreter tfLite;

    private TFLiteDetectionModel() {
    }

    private boolean checkSame(int[] iArr, int[][] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < 4; i13++) {
                if (iArr[i13] != iArr2[i12][i13]) {
                }
            }
            return true;
        }
        return false;
    }

    public static Classifier create(AssetManager assetManager, String str, String str2, int i11, boolean z9) throws IOException {
        TFLiteDetectionModel tFLiteDetectionModel = new TFLiteDetectionModel();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(str2.split("file:///android_asset/")[1])));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            tFLiteDetectionModel.labels.add(line);
        }
        bufferedReader.close();
        tFLiteDetectionModel.inputSize = i11;
        try {
            tFLiteDetectionModel.tfLite = new Interpreter(loadModelFile(assetManager, str));
            tFLiteDetectionModel.isModelQuantized = z9;
            int i12 = z9 ? 1 : 4;
            int i13 = tFLiteDetectionModel.inputSize;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i13 * i13 * 3 * i12);
            tFLiteDetectionModel.imgData = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            int i14 = tFLiteDetectionModel.inputSize;
            tFLiteDetectionModel.intValues = new int[i14 * i14];
            tFLiteDetectionModel.tfLite.setNumThreads(2);
            Class cls = Float.TYPE;
            tFLiteDetectionModel.outputLocations = (float[][][]) Array.newInstance((Class<?>) cls, 1, 10, 4);
            tFLiteDetectionModel.outputClasses = (float[][]) Array.newInstance((Class<?>) cls, 1, 10);
            tFLiteDetectionModel.outputScores = (float[][]) Array.newInstance((Class<?>) cls, 1, 10);
            tFLiteDetectionModel.numDetections = new float[1];
            return tFLiteDetectionModel;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static MappedByteBuffer loadModelFile(AssetManager assetManager, String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = assetManager.openFd(str);
        return new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public void close() {
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public void enableStatLogging(boolean z9) {
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public String getStatString() {
        return "";
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public int recognizeImage(Bitmap bitmap, byte[] bArr, int i11, int i12, int[] iArr, RectF[] rectFArr) {
        bitmap.getPixels(this.intValues, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.imgData.rewind();
        for (int i13 = 0; i13 < this.inputSize; i13++) {
            int i14 = 0;
            while (true) {
                int i15 = this.inputSize;
                if (i14 < i15) {
                    int i16 = this.intValues[(i15 * i13) + i14];
                    if (this.isModelQuantized) {
                        this.imgData.put((byte) ((i16 >> 16) & ScoverState.TYPE_NFC_SMART_COVER));
                        this.imgData.put((byte) ((i16 >> 8) & ScoverState.TYPE_NFC_SMART_COVER));
                        this.imgData.put((byte) (i16 & ScoverState.TYPE_NFC_SMART_COVER));
                    } else {
                        this.imgData.putFloat((((i16 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) - 128.0f) / 128.0f);
                        this.imgData.putFloat((((i16 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) - 128.0f) / 128.0f);
                        this.imgData.putFloat(((i16 & ScoverState.TYPE_NFC_SMART_COVER) - 128.0f) / 128.0f);
                    }
                    i14++;
                }
            }
        }
        Class cls = Float.TYPE;
        this.outputLocations = (float[][][]) Array.newInstance((Class<?>) cls, 1, 10, 4);
        this.outputClasses = (float[][]) Array.newInstance((Class<?>) cls, 1, 10);
        this.outputScores = (float[][]) Array.newInstance((Class<?>) cls, 1, 10);
        this.numDetections = new float[1];
        Object[] objArr = {this.imgData};
        HashMap map = new HashMap();
        map.put(0, this.outputLocations);
        map.put(1, this.outputClasses);
        map.put(2, this.outputScores);
        map.put(3, this.numDetections);
        this.tfLite.m17012h(objArr, map);
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 4);
        int i17 = 0;
        for (int i18 = 0; i18 < 10; i18++) {
            if (Math.abs(this.outputScores[0][i18] - 0.0f) >= THRESHOLD) {
                float[] fArr = this.outputLocations[0][i18];
                float f11 = fArr[1];
                float f12 = this.inputSize;
                RectF rectF = new RectF(f11 * f12, fArr[0] * f12, fArr[3] * f12, fArr[2] * f12);
                int i19 = this.inputSize;
                float f13 = i19;
                float[] fArr2 = this.outputLocations[0][i18];
                int i21 = (int) (fArr2[1] * f13);
                int i22 = (int) (fArr2[0] * f13);
                int i23 = (int) (fArr2[3] * f13);
                int i24 = (int) (f13 * fArr2[2]);
                if (i21 < 0) {
                    i21 = 0;
                }
                if (i22 < 0) {
                    i22 = 0;
                }
                int[] iArr3 = {i21, i22, i23, i24};
                if (i21 >= 0 && i21 <= i19 && i23 >= 0 && i23 <= i19 && i22 >= 0 && i22 <= i19 && i24 >= 0 && i24 <= i19 && i21 <= i23 && i22 <= i24 && !checkSame(iArr3, iArr2, i17)) {
                    iArr[i17] = ((int) this.outputClasses[0][i18]) + 1;
                    rectFArr[i17] = rectF;
                    int[] iArr4 = iArr2[i17];
                    iArr4[0] = i21;
                    iArr4[1] = i22;
                    iArr4[2] = i23;
                    iArr4[3] = i24;
                    i17++;
                }
            }
        }
        return i17;
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public void setNumThreads(int i11) {
        Interpreter interpreter = this.tfLite;
        if (interpreter != null) {
            interpreter.setNumThreads(i11);
        }
    }

    @Override // com.samsung.android.qrengine.tflite.Classifier
    public void setUseNNAPI(boolean z9) {
        Interpreter interpreter = this.tfLite;
        if (interpreter != null) {
            interpreter.setUseNNAPI(z9);
        }
    }
}
