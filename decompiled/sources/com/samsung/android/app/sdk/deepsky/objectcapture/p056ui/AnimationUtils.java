package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p023b0.C0962f;
import p200hv.C5478g;
import p200hv.C5479h;
import p469u4.AbstractC10027d;
import p469u4.AbstractC10030g;
import p469u4.C10024a;
import p469u4.C10025b;
import p469u4.C10026c;
import p469u4.C10028e;
import p469u4.C10029f;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;
import p578y9.AbstractC12601r0;
import p578y9.AbstractC12619s0;
import p578y9.AbstractC12637t0;
import p600z.C12939g;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0014\u0010\f\u001a\u00020\r*\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0011\u001a\u00020\u0005*\u00020\u0012J\f\u0010\u0013\u001a\u00020\u0010*\u00020\u0007H\u0007J\u0014\u0010\u0014\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0007J\n\u0010\u0016\u001a\u00020\u0007*\u00020\u0012J\n\u0010\u0017\u001a\u00020\u0007*\u00020\u0012J\n\u0010\u0018\u001a\u00020\u0007*\u00020\u0010¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/AnimationUtils;", "", "<init>", "()V", "getRoundedPolygonPath", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "x", "y", "path", "Landroid/graphics/Path;", "readRawString", "", "Landroid/content/Context;", "id", "", "checkAndRecycle", "Landroid/graphics/Bitmap;", "convertPaintAlpha", "applyAlpha", "alpha", "halfWidth", "halfHeight", "half", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AnimationUtils {
    public static final AnimationUtils INSTANCE = new AnimationUtils();

    private AnimationUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void getRoundedPolygonPath(float size, float x2, float y6, Path path) {
        int i11;
        int i12;
        int i13;
        float f11;
        List listM15779i;
        C10024a c10024aM22134a;
        AbstractC6405j.m14278f(path, "path");
        C0962f c0962f = new C0962f();
        c0962f.f4039a = 100.0f;
        c0962f.f4040b = 1.0f;
        float[] fArr = new float[16];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 8;
            i12 = 2;
            if (i15 >= 8) {
                break;
            }
            double d11 = (AbstractC10030g.f41050b / 8) * 2 * i15;
            long jM22151g = AbstractC12619s0.m22151g(AbstractC12619s0.m22151g(AbstractC12619s0.m22152h(C12939g.m22436a((float) Math.cos(d11), (float) Math.sin(d11)), size), AbstractC10030g.f41049a), C12939g.m22436a(x2, y6));
            int i17 = i16 + 1;
            fArr[i16] = AbstractC12619s0.m22148d(jM22151g);
            i16 += 2;
            fArr[i17] = AbstractC12619s0.m22149e(jM22151g);
            i15++;
        }
        Float fValueOf = Float.valueOf(1.0f);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i18 = 0;
        while (true) {
            i13 = 1;
            if (i18 >= 8) {
                break;
            }
            int i19 = ((i18 + 7) % 8) * 2;
            int i21 = i18 + 1;
            int i22 = (i21 % 8) * 2;
            ArrayList arrayList3 = arrayList2;
            int i23 = i18 * 2;
            arrayList3.add(new C10028e(C12939g.m22436a(fArr[i19], fArr[i19 + 1]), C12939g.m22436a(fArr[i23], fArr[i23 + 1]), C12939g.m22436a(fArr[i22], fArr[i22 + 1]), c0962f));
            arrayList2 = arrayList3;
            i18 = i21;
        }
        ArrayList arrayList4 = arrayList2;
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, 8);
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
        C5478g it = c5479hM20600g.iterator();
        while (true) {
            f11 = 0.0f;
            if (!it.f25227c) {
                break;
            }
            int iNextInt = it.nextInt();
            int i24 = (iNextInt + 1) % 8;
            float f12 = ((C10028e) arrayList4.get(iNextInt)).f41044h + ((C10028e) arrayList4.get(i24)).f41044h;
            float fM19303c = ((C10028e) arrayList4.get(i24)).m19303c() + ((C10028e) arrayList4.get(iNextInt)).m19303c();
            int i25 = iNextInt * 2;
            float f13 = fArr[i25];
            float f14 = fArr[i25 + 1];
            int i26 = i24 * 2;
            float f15 = f13 - fArr[i26];
            float f16 = f14 - fArr[i26 + 1];
            float f17 = AbstractC10030g.f41050b;
            float fSqrt = (float) Math.sqrt((f16 * f16) + (f15 * f15));
            arrayList5.add(f12 > fSqrt ? new Pair(Float.valueOf(fSqrt / f12), Float.valueOf(0.0f)) : fM19303c > fSqrt ? new Pair(fValueOf, Float.valueOf((fSqrt - f12) / (fM19303c - f12))) : new Pair(fValueOf, fValueOf));
        }
        int i27 = 0;
        while (i27 < i11) {
            float f18 = f11;
            float[] fArrCopyOf = new float[i12];
            int i28 = i14;
            int i29 = i28;
            while (i28 < i12) {
                int i31 = i14;
                Pair pair = (Pair) arrayList5.get(((i27 + 7) + i28) % 8);
                int i32 = i12;
                float fM8484a = AbstractC2834b.m8484a(((C10028e) arrayList4.get(i27)).m19303c(), ((C10028e) arrayList4.get(i27)).f41044h, ((Number) pair.f28132b).floatValue(), ((C10028e) arrayList4.get(i27)).f41044h * ((Number) pair.f28131a).floatValue());
                int i33 = i29 + 1;
                if (fArrCopyOf.length < i33) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i33, (fArrCopyOf.length * 3) / 2));
                    AbstractC6405j.m14277e(fArrCopyOf, "copyOf(...)");
                }
                fArrCopyOf[i29] = fM8484a;
                i28++;
                i29 = i33;
                i14 = i31;
                i12 = i32;
            }
            int i34 = i14;
            int i35 = i12;
            C10028e c10028e = (C10028e) arrayList4.get(i27);
            if (i29 <= 0) {
                throw new IndexOutOfBoundsException("Index must be between 0 and size");
            }
            float f19 = fArrCopyOf[i34];
            if (i13 >= i29) {
                throw new IndexOutOfBoundsException("Index must be between 0 and size");
            }
            float f21 = fArrCopyOf[i13];
            long j11 = c10028e.f41041e;
            int i36 = i13;
            long j12 = c10028e.f41040d;
            float f22 = c10028e.f41042f;
            float[] fArr2 = fArr;
            long j13 = c10028e.f41038b;
            float fMin = Math.min(f19, f21);
            ArrayList arrayList6 = arrayList4;
            float f23 = c10028e.f41044h;
            if (f23 < 1.0E-4f || fMin < 1.0E-4f || f22 < 1.0E-4f) {
                c10028e.f41045i = j13;
                float fM22148d = AbstractC12619s0.m22148d(j13);
                float fM22149e = AbstractC12619s0.m22149e(j13);
                float fM22148d2 = AbstractC12619s0.m22148d(j13);
                float fM22149e2 = AbstractC12619s0.m22149e(j13);
                listM15779i = AbstractC7333p.m15779i(AbstractC12601r0.m22134a(fM22148d, fM22149e, AbstractC10030g.m19305b(fM22148d, fM22148d2, 0.33333334f), AbstractC10030g.m19305b(fM22149e, fM22149e2, 0.33333334f), AbstractC10030g.m19305b(fM22148d, fM22148d2, 0.6666667f), AbstractC10030g.m19305b(fM22149e, fM22149e2, 0.6666667f), fM22148d2, fM22149e2));
            } else {
                float fMin2 = Math.min(fMin, f23);
                float fM19302a = c10028e.m19302a(f19);
                float fM19302a2 = c10028e.m19302a(f21);
                float f24 = (f22 * fMin2) / f23;
                float f25 = AbstractC10030g.f41050b;
                float fSqrt2 = (float) Math.sqrt((fMin2 * fMin2) + (f24 * f24));
                long jM22145a = AbstractC12619s0.m22145a(AbstractC12619s0.m22151g(j12, j11), 2.0f);
                float fM22147c = AbstractC12619s0.m22147c(jM22145a);
                if (fM22147c <= f18) {
                    throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
                }
                c10028e.f41045i = AbstractC12619s0.m22151g(j13, AbstractC12619s0.m22152h(AbstractC12619s0.m22145a(jM22145a, fM22147c), fSqrt2));
                long jM22151g2 = AbstractC12619s0.m22151g(j13, AbstractC12619s0.m22152h(j12, fMin2));
                long jM22151g3 = AbstractC12619s0.m22151g(j13, AbstractC12619s0.m22152h(j11, fMin2));
                C10024a c10024aM19301b = C10028e.m19301b(fMin2, fM19302a, c10028e.f41038b, c10028e.f41037a, jM22151g2, jM22151g3, c10028e.f41045i, f24);
                C10024a c10024aM19301b2 = C10028e.m19301b(fMin2, fM19302a2, c10028e.f41038b, c10028e.f41039c, jM22151g3, jM22151g2, c10028e.f41045i, f24);
                float fM19299a = c10024aM19301b2.m19299a();
                float fM19300b = c10024aM19301b2.m19300b();
                float[] fArr3 = c10024aM19301b2.f41034a;
                C10024a c10024aM22134a2 = AbstractC12601r0.m22134a(fM19299a, fM19300b, fArr3[4], fArr3[5], fArr3[i35], fArr3[3], fArr3[i34], fArr3[i36]);
                float fM22148d3 = AbstractC12619s0.m22148d(c10028e.f41045i);
                float fM22149e3 = AbstractC12619s0.m22149e(c10028e.f41045i);
                float fM19299a2 = c10024aM19301b.m19299a();
                float fM19300b2 = c10024aM19301b.m19300b();
                float[] fArr4 = c10024aM22134a2.f41034a;
                float f26 = fArr4[i34];
                float f27 = fArr4[i36];
                float f28 = fM19299a2 - fM22148d3;
                float f29 = fM19300b2 - fM22149e3;
                long jM19304a = AbstractC10030g.m19304a(f28, f29);
                float f31 = f26 - fM22148d3;
                float f32 = f27 - fM22149e3;
                long jM19304a2 = AbstractC10030g.m19304a(f31, f32);
                long jM22436a = C12939g.m22436a(-AbstractC12619s0.m22149e(jM19304a), AbstractC12619s0.m22148d(jM19304a));
                long jM22436a2 = C12939g.m22436a(-AbstractC12619s0.m22149e(jM19304a2), AbstractC12619s0.m22148d(jM19304a2));
                int i37 = (AbstractC12619s0.m22149e(jM22436a) * f32) + (AbstractC12619s0.m22148d(jM22436a) * f31) >= f18 ? i36 : i34;
                float fM22146b = AbstractC12619s0.m22146b(jM19304a, jM19304a2);
                if (fM22146b > 0.999f) {
                    c10024aM22134a = AbstractC12601r0.m22134a(fM19299a2, fM19300b2, AbstractC10030g.m19305b(fM19299a2, f26, 0.33333334f), AbstractC10030g.m19305b(fM19300b2, f27, 0.33333334f), AbstractC10030g.m19305b(fM19299a2, f26, 0.6666667f), AbstractC10030g.m19305b(fM19300b2, f27, 0.6666667f), f26, f27);
                } else {
                    float f33 = i36;
                    float f34 = f33 - fM22146b;
                    float fSqrt3 = (((((float) Math.sqrt(i35 * f34)) - ((float) Math.sqrt(f33 - (fM22146b * fM22146b)))) * ((((float) Math.sqrt((f29 * f29) + (f28 * f28))) * 4.0f) / 3.0f)) / f34) * (i37 != 0 ? 1.0f : -1.0f);
                    c10024aM22134a = AbstractC12601r0.m22134a(fM19299a2, fM19300b2, (AbstractC12619s0.m22148d(jM22436a) * fSqrt3) + fM19299a2, (AbstractC12619s0.m22149e(jM22436a) * fSqrt3) + fM19300b2, f26 - (AbstractC12619s0.m22148d(jM22436a2) * fSqrt3), f27 - (AbstractC12619s0.m22149e(jM22436a2) * fSqrt3), f26, f27);
                }
                listM15779i = AbstractC7333p.m15780j(c10024aM19301b, c10024aM22134a, c10024aM22134a2);
            }
            arrayList.add(listM15779i);
            i27++;
            f11 = f18;
            i14 = i34;
            fArr = fArr2;
            arrayList4 = arrayList6;
            arrayList5 = arrayList5;
            i13 = 1;
            i11 = 8;
            i12 = 2;
        }
        float f35 = f11;
        float[] fArr5 = fArr;
        int i38 = i14;
        ArrayList arrayList7 = new ArrayList();
        int i39 = i38;
        while (i39 < 8) {
            int i41 = i39 + 1;
            int i42 = i41 % 8;
            int i43 = i39 * 2;
            long jM22436a3 = C12939g.m22436a(fArr5[i43], fArr5[i43 + 1]);
            int i44 = ((i39 + 7) % 8) * 2;
            long jM22436a4 = C12939g.m22436a(fArr5[i44], fArr5[i44 + 1]);
            int i45 = i42 * 2;
            long jM22436a5 = C12939g.m22436a(fArr5[i45], fArr5[i45 + 1]);
            float f36 = AbstractC10030g.f41050b;
            long jM22150f = AbstractC12619s0.m22150f(jM22436a3, jM22436a4);
            long jM22150f2 = AbstractC12619s0.m22150f(jM22436a5, jM22436a3);
            arrayList7.add(new C10025b((List) arrayList.get(i39), (AbstractC12619s0.m22149e(jM22150f2) * AbstractC12619s0.m22148d(jM22150f)) - (AbstractC12619s0.m22148d(jM22150f2) * AbstractC12619s0.m22149e(jM22150f)) > f35 ? 1 : i38));
            float fM19299a3 = ((C10024a) AbstractC7332o.m15729Q((List) arrayList.get(i39))).m19299a();
            float fM19300b3 = ((C10024a) AbstractC7332o.m15729Q((List) arrayList.get(i39))).m19300b();
            float f37 = ((C10024a) AbstractC7332o.m15720H((List) arrayList.get(i42))).f41034a[i38];
            float f38 = ((C10024a) AbstractC7332o.m15720H((List) arrayList.get(i42))).f41034a[1];
            arrayList7.add(new C10026c(AbstractC7333p.m15779i(AbstractC12601r0.m22134a(fM19299a3, fM19300b3, AbstractC10030g.m19305b(fM19299a3, f37, 0.33333334f), AbstractC10030g.m19305b(fM19300b3, f38, 0.33333334f), AbstractC10030g.m19305b(fM19299a3, f37, 0.6666667f), AbstractC10030g.m19305b(fM19300b3, f38, 0.6666667f), f37, f38))));
            i39 = i41;
        }
        long jM22164a = (x2 == Float.MIN_VALUE || y6 == Float.MIN_VALUE) ? AbstractC12637t0.m22164a(fArr5) : C12939g.m22436a(x2, y6);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM22164a >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM22164a & SeslTokenColorPrimitives.basic_token_gray_white));
        if (arrayList7.size() < 2) {
            throw new IllegalArgumentException("Polygons must have at least 2 features");
        }
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            for (C10024a c10024a : ((AbstractC10027d) it2.next()).f41036a) {
                c7654dM15775e.add(Float.valueOf(c10024a.f41034a[i38]));
                c7654dM15775e.add(Float.valueOf(c10024a.f41034a[1]));
            }
        }
        float[] fArrM15758t0 = AbstractC7332o.m15758t0(AbstractC7333p.m15773c(c7654dM15775e));
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (AbstractC12637t0.m22164a(fArrM15758t0) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (AbstractC12637t0.m22164a(fArrM15758t0) & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        C10029f c10029f = new C10029f(arrayList7, C12939g.m22436a(fIntBitsToFloat, fIntBitsToFloat2));
        path.rewind();
        C7654d c7654d = c10029f.f41048c;
        int iMo15650e = c7654d.mo15650e();
        int i46 = 1;
        for (int i47 = i38; i47 < iMo15650e; i47++) {
            C10024a c10024a2 = (C10024a) c7654d.get(i47);
            if (i46 != 0) {
                float[] fArr6 = c10024a2.f41034a;
                path.moveTo(fArr6[i38], fArr6[1]);
                i46 = i38;
            }
            float[] fArr7 = c10024a2.f41034a;
            path.cubicTo(fArr7[2], fArr7[3], fArr7[4], fArr7[5], c10024a2.m19299a(), c10024a2.m19300b());
        }
        path.close();
        Matrix matrix = new Matrix();
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        matrix.postRotate(90.0f, rectF.centerX(), rectF.centerY());
        path.transform(matrix);
    }

    public final int applyAlpha(int i11, int i12) {
        return Color.argb(i12, Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    public final void checkAndRecycle(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final int convertPaintAlpha(float f11) {
        return (int) (f11 * ScoverState.TYPE_NFC_SMART_COVER);
    }

    public final float half(int i11) {
        return i11 / 2.0f;
    }

    public final float halfHeight(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        return bitmap.getHeight() / 2.0f;
    }

    public final float halfWidth(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        return bitmap.getWidth() / 2.0f;
    }

    public final String readRawString(Context context, int i11) throws IOException {
        AbstractC6405j.m14278f(context, "<this>");
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i11);
        AbstractC6405j.m14277e(inputStreamOpenRawResource, "openRawResource(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        try {
            String strM21966a = AbstractC12453id.m21966a(bufferedReader);
            bufferedReader.close();
            return strM21966a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(bufferedReader, th2);
                throw th3;
            }
        }
    }
}
