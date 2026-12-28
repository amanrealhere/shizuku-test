package com.samsung.android.imagetranslation.geometry;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class AffineTransform extends Matrix {
    static final double ZERO = 1.0E-10d;

    public AffineTransform(float f11, float f12, float f13, float f14, float f15, float f16) {
        convert(f11, f12, f13, f14, f15, f16);
    }

    public static Matrix getRotateInstance(double d11) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d11);
        return affineTransform;
    }

    public static Matrix getTranslateInstance(float f11, float f12) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(f11, f12);
        return matrix;
    }

    public void concatenate(Matrix matrix) {
        preConcat(matrix);
    }

    public void convert(float f11, float f12, float f13, float f14, float f15, float f16) {
        setValues(new float[]{f11, f12, f15, f13, f14, f16, 0.0f, 0.0f, 1.0f});
    }

    public boolean scale(double d11, double d12) {
        return preScale((float) d11, (float) d12);
    }

    public void setToIdentity() {
        reset();
    }

    public void setToRotation(double d11) {
        float f11;
        float f12;
        float fSin = (float) Math.sin(d11);
        float fCos = (float) Math.cos(d11);
        if (Math.abs(fCos) < ZERO) {
            f12 = fSin > 0.0f ? 1.0f : -1.0f;
            f11 = 0.0f;
        } else if (Math.abs(fSin) < ZERO) {
            f11 = fCos > 0.0f ? 1.0f : -1.0f;
            f12 = 0.0f;
        } else {
            f11 = fCos;
            f12 = fSin;
        }
        convert(f11, -f12, f12, f11, 0.0f, 0.0f);
    }

    public void setTransform(Matrix matrix) {
        set(matrix);
    }

    public PointF transform(PointF pointF, PointF pointF2) {
        if (pointF2 == null) {
            pointF2 = new PointF();
        }
        float f11 = pointF.x;
        float f12 = pointF.y;
        float[] fArr = new float[9];
        getValues(fArr);
        pointF2.set((fArr[1] * f12) + (fArr[0] * f11) + fArr[2], (f12 * fArr[4]) + (f11 * fArr[3]) + fArr[5]);
        return pointF2;
    }

    public boolean translate(double d11, double d12) {
        return preTranslate((float) d11, (float) d12);
    }

    public AffineTransform(float[] fArr) {
        convert(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
    }

    public AffineTransform() {
    }
}
