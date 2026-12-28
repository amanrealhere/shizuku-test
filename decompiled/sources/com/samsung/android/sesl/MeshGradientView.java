package com.samsung.android.sesl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import com.samsung.android.graphics.SemGfxImageFilter;
import com.samsung.android.sdk.cover.ScoverState;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7329l;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0018\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B?\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0018\u0010<\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010\u000e2\u0006\u0010>\u001a\u00020?H\u0002J\u0006\u0010@\u001a\u00020AJ\u0010\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020\u0005H\u0002J\b\u0010D\u001a\u00020:H\u0002J\b\u0010E\u001a\u00020:H\u0002J\u0010\u0010F\u001a\u00020:2\u0006\u0010C\u001a\u00020\u0005H\u0002J\u0010\u0010G\u001a\u00020:2\u0006\u0010C\u001a\u00020\u0005H\u0002J\u0010\u0010H\u001a\u00020:2\u0006\u0010I\u001a\u00020JH\u0014J\u0016\u0010K\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tJ\u001e\u0010M\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\t2\u0006\u0010O\u001a\u00020\tJ\u0016\u0010P\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tJ\u0016\u0010Q\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010R\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tJ\u0016\u0010S\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tJ\u0016\u0010T\u001a\u00020:2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tJ\u0010\u0010U\u001a\u00020:2\u0006\u0010L\u001a\u00020\u0005H\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086.¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR8\u0010\u001f\u001a*\u0012\f\u0012\n  *\u0004\u0018\u00010\u000e0\u000e\u0018\u0001  *\u0014\u0012\u000e\b\u0001\u0012\n  *\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u001a\u0010-\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\"\u00100\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086.¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\u0010\u00103\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00106\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086.¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001d¨\u0006V"}, m14256d2 = {"Lcom/samsung/android/sesl/MeshGradientView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "w", "", "h", "pos", "", "Landroid/graphics/PointF;", "col", "", "(Landroid/content/Context;II[Landroid/graphics/PointF;[I)V", "applyMeshGradientMethod", "Ljava/lang/reflect/Method;", "applyToBitmapMethod", "colors", "getColors", "()[I", "setColors", "([I)V", "imageFilter", "", "imageFilterClass", "Ljava/lang/Class;", "leadingControlPoints", "getLeadingControlPoints", "()[Landroid/graphics/PointF;", "setLeadingControlPoints", "([Landroid/graphics/PointF;)V", "[Landroid/graphics/PointF;", "methods", "kotlin.jvm.PlatformType", "[Ljava/lang/reflect/Method;", "numHeightPoints", "numWidthPoints", "pointColorUpdated", "", "getPointColorUpdated", "()[Z", "setPointColorUpdated", "([Z)V", "pointHandleUpdated", "getPointHandleUpdated", "setPointHandleUpdated", "pointPositionUpdated", "getPointPositionUpdated", "setPointPositionUpdated", "positions", "getPositions", "setPositions", "setIndexedColorMethod", "setIndexedMeshHandlesMethod", "setIndexedPointMethod", "topControlPoints", "getTopControlPoints", "setTopControlPoints", "checkIndexBounds", "", "index", "checkInitBounds", "findMethod", "name", "", "getBitmap", "Landroid/graphics/Bitmap;", "initControlPoints", "numPoints", "initGfxImageFilterMethods", "initNativeMeshGradient", "initNormalPositions", "initRandomColors", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setBottomControlPointPos", "idx", "setHandlesPos", "leftPos", "upPos", "setLeadingControlPointPos", "setPointColor", "setPointPos", "setTailingControlPointPos", "setTopContolPointPos", "updateNativePoint", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class MeshGradientView extends View {
    private Method applyMeshGradientMethod;
    private Method applyToBitmapMethod;
    public int[] colors;
    private final Object imageFilter;
    private final Class<?> imageFilterClass;
    public PointF[] leadingControlPoints;
    private final Method[] methods;
    private int numHeightPoints;
    private int numWidthPoints;
    public boolean[] pointColorUpdated;
    public boolean[] pointHandleUpdated;
    public boolean[] pointPositionUpdated;
    public PointF[] positions;
    private Method setIndexedColorMethod;
    private Method setIndexedMeshHandlesMethod;
    private Method setIndexedPointMethod;
    public PointF[] topControlPoints;

    public MeshGradientView(Context context, int i11, int i12, PointF[] pointFArr, int[] iArr) throws Exception {
        Object objM20541a;
        Object objNewInstance;
        super(context);
        try {
            objM20541a = Class.forName("com.samsung.android.graphics.SemGfxImageFilter");
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Class<?> cls = (Class) (objM20541a instanceof C6864m ? null : objM20541a);
        this.imageFilterClass = cls;
        if (cls != null) {
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e2) {
                Log.e("MeshGradientView", "Failed to create Instance for SemGfxImageFilter", e2);
                throw e2;
            }
        } else {
            objNewInstance = null;
        }
        this.imageFilter = objNewInstance;
        this.methods = cls != null ? cls.getDeclaredMethods() : null;
        initGfxImageFilterMethods();
        try {
            Method declaredMethod = View.class.getDeclaredMethod("semSetGfxImageFilter", SemGfxImageFilter.class);
            AbstractC6405j.m14275c(declaredMethod);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, objNewInstance);
            checkInitBounds(i11, i12);
            this.numWidthPoints = i11;
            this.numHeightPoints = i12;
            int i13 = i11 * i12;
            if (pointFArr == null) {
                initNormalPositions(i13);
            } else {
                if (pointFArr.length != i13) {
                    throw new IllegalArgumentException("The size of 'pos' array must be equal to the number of points (w * h).");
                }
                setPositions((PointF[]) pointFArr.clone());
            }
            if (iArr == null) {
                initRandomColors(i13);
            } else {
                if (iArr.length != i13) {
                    throw new IllegalArgumentException("The size of 'col' array must be equal to the number of points (w * h).");
                }
                setColors((int[]) iArr.clone());
            }
            initControlPoints(i13);
            initNativeMeshGradient();
            boolean[] zArr = new boolean[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                zArr[i14] = false;
            }
            setPointPositionUpdated(zArr);
            boolean[] zArr2 = new boolean[i13];
            for (int i15 = 0; i15 < i13; i15++) {
                zArr2[i15] = false;
            }
            setPointColorUpdated(zArr2);
            boolean[] zArr3 = new boolean[i13];
            for (int i16 = 0; i16 < i13; i16++) {
                zArr3[i16] = false;
            }
            setPointHandleUpdated(zArr3);
        } catch (Exception e11) {
            Log.e("MeshGradientView", "Failed to call semSetGfxImageFilter using reflection", e11);
            throw e11;
        }
    }

    private final void checkIndexBounds(int index) {
        if (index < 0 || index >= this.numWidthPoints * this.numHeightPoints) {
            throw new IllegalArgumentException("The index must be between 0 and (w * h)- 1.");
        }
    }

    private final void checkInitBounds(int w3, int h11) {
        if (w3 < 2 || w3 > 6 || h11 < 2 || h11 > 6) {
            throw new IllegalArgumentException("The width and height must be between [2 , 6].");
        }
    }

    private final Method findMethod(String name) {
        Method[] methodArr = this.methods;
        Method method = null;
        if (methodArr != null) {
            for (Method method2 : methodArr) {
                if (AbstractC6405j.m14274b(method2.getName(), name)) {
                    method = method2;
                    break;
                }
            }
        }
        if (method != null) {
            method.setAccessible(true);
            return method;
        }
        Log.w("MeshGradientView", name + " method not found");
        return method;
    }

    private final void initControlPoints(int numPoints) {
        PointF[] pointFArr = new PointF[numPoints];
        for (int i11 = 0; i11 < numPoints; i11++) {
            pointFArr[i11] = new PointF(0.0f, (-1.0f) / ((this.numHeightPoints - 1) * 3.0f));
        }
        setTopControlPoints(pointFArr);
        PointF[] pointFArr2 = new PointF[numPoints];
        for (int i12 = 0; i12 < numPoints; i12++) {
            pointFArr2[i12] = new PointF((-1.0f) / ((this.numWidthPoints - 1) * 3.0f), 0.0f);
        }
        setLeadingControlPoints(pointFArr2);
    }

    private final void initGfxImageFilterMethods() {
        this.applyMeshGradientMethod = findMethod("applyMeshGradient");
        this.setIndexedPointMethod = findMethod("setIndexedPoint");
        this.setIndexedColorMethod = findMethod("setIndexedColor");
        this.setIndexedMeshHandlesMethod = findMethod("setIndexedMeshHandles");
        this.applyToBitmapMethod = findMethod("applyToBitmap");
    }

    private final void initNativeMeshGradient() throws IllegalAccessException, InvocationTargetException {
        Method method = this.applyMeshGradientMethod;
        if (method != null) {
            Object obj = this.imageFilter;
            Integer numValueOf = Integer.valueOf(this.numWidthPoints);
            Integer numValueOf2 = Integer.valueOf(this.numHeightPoints);
            int[] colors = getColors();
            PointF[] positions = getPositions();
            ArrayList arrayList = new ArrayList();
            AbstractC7329l.m15679M(positions, arrayList);
            method.invoke(obj, numValueOf, numValueOf2, colors, arrayList);
        }
        int i11 = this.numWidthPoints * this.numHeightPoints;
        for (int i12 = 0; i12 < i11; i12++) {
            Method method2 = this.setIndexedMeshHandlesMethod;
            AbstractC6405j.m14275c(method2);
            Object obj2 = this.imageFilter;
            Integer numValueOf3 = Integer.valueOf(i12);
            PointF pointF = getTopControlPoints()[i12];
            PointF pointF2 = new PointF(pointF.x * 2.0f, pointF.y * 2.0f);
            PointF pointF3 = getLeadingControlPoints()[i12];
            method2.invoke(obj2, numValueOf3, pointF2, new PointF(pointF3.x * 2.0f, pointF3.y * 2.0f));
        }
    }

    private final void initNormalPositions(int numPoints) {
        float f11 = 1.0f / (this.numWidthPoints - 1);
        float f12 = 1.0f / (this.numHeightPoints - 1);
        PointF[] pointFArr = new PointF[numPoints];
        for (int i11 = 0; i11 < numPoints; i11++) {
            int i12 = this.numWidthPoints;
            pointFArr[i11] = new PointF((i11 % i12) * f11, (i11 / i12) * f12);
        }
        setPositions(pointFArr);
    }

    private final void initRandomColors(int numPoints) {
        int[] iArr = new int[numPoints];
        for (int i11 = 0; i11 < numPoints; i11++) {
            Random random = new Random();
            iArr[i11] = Color.argb(ScoverState.TYPE_NFC_SMART_COVER, random.nextInt(256), random.nextInt(256), random.nextInt(256));
        }
        setColors(iArr);
    }

    private final void updateNativePoint(int idx) throws IllegalAccessException, InvocationTargetException {
        if (getPointPositionUpdated()[idx]) {
            Method method = this.setIndexedPointMethod;
            if (method != null) {
                method.invoke(this.imageFilter, Integer.valueOf(idx), getPositions()[idx]);
            }
            getPointPositionUpdated()[idx] = false;
        }
        if (getPointColorUpdated()[idx]) {
            Method method2 = this.setIndexedColorMethod;
            if (method2 != null) {
                method2.invoke(this.imageFilter, Integer.valueOf(idx), Integer.valueOf(getColors()[idx]));
            }
            getPointColorUpdated()[idx] = false;
        }
        if (getPointHandleUpdated()[idx]) {
            Method method3 = this.setIndexedMeshHandlesMethod;
            AbstractC6405j.m14275c(method3);
            Object obj = this.imageFilter;
            Integer numValueOf = Integer.valueOf(idx);
            PointF pointF = getTopControlPoints()[idx];
            PointF pointF2 = new PointF(pointF.x * 2.0f, pointF.y * 2.0f);
            PointF pointF3 = getLeadingControlPoints()[idx];
            method3.invoke(obj, numValueOf, pointF2, new PointF(pointF3.x * 2.0f, pointF3.y * 2.0f));
            getPointHandleUpdated()[idx] = false;
        }
    }

    public final Bitmap getBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Method method = this.applyToBitmapMethod;
        Object objInvoke = method != null ? method.invoke(this.imageFilter, bitmapCreateBitmap) : null;
        AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type android.graphics.Bitmap");
        return (Bitmap) objInvoke;
    }

    public final int[] getColors() {
        int[] iArr = this.colors;
        if (iArr != null) {
            return iArr;
        }
        AbstractC6405j.m14283k("colors");
        throw null;
    }

    public final PointF[] getLeadingControlPoints() {
        PointF[] pointFArr = this.leadingControlPoints;
        if (pointFArr != null) {
            return pointFArr;
        }
        AbstractC6405j.m14283k("leadingControlPoints");
        throw null;
    }

    public final boolean[] getPointColorUpdated() {
        boolean[] zArr = this.pointColorUpdated;
        if (zArr != null) {
            return zArr;
        }
        AbstractC6405j.m14283k("pointColorUpdated");
        throw null;
    }

    public final boolean[] getPointHandleUpdated() {
        boolean[] zArr = this.pointHandleUpdated;
        if (zArr != null) {
            return zArr;
        }
        AbstractC6405j.m14283k("pointHandleUpdated");
        throw null;
    }

    public final boolean[] getPointPositionUpdated() {
        boolean[] zArr = this.pointPositionUpdated;
        if (zArr != null) {
            return zArr;
        }
        AbstractC6405j.m14283k("pointPositionUpdated");
        throw null;
    }

    public final PointF[] getPositions() {
        PointF[] pointFArr = this.positions;
        if (pointFArr != null) {
            return pointFArr;
        }
        AbstractC6405j.m14283k("positions");
        throw null;
    }

    public final PointF[] getTopControlPoints() {
        PointF[] pointFArr = this.topControlPoints;
        if (pointFArr != null) {
            return pointFArr;
        }
        AbstractC6405j.m14283k("topControlPoints");
        throw null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws IllegalAccessException, InvocationTargetException {
        AbstractC6405j.m14278f(canvas, "canvas");
        int i11 = this.numWidthPoints * this.numHeightPoints;
        for (int i12 = 0; i12 < i11; i12++) {
            updateNativePoint(i12);
        }
        super.onDraw(canvas);
    }

    public final void setBottomControlPointPos(int idx, PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        checkIndexBounds(idx);
        PointF pointF = getLeadingControlPoints()[idx];
        getTopControlPoints()[idx] = new PointF(-pos.x, -pos.y);
        getPointHandleUpdated()[idx] = true;
    }

    public final void setColors(int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<set-?>");
        this.colors = iArr;
    }

    public final void setHandlesPos(int idx, PointF leftPos, PointF upPos) {
        AbstractC6405j.m14278f(leftPos, "leftPos");
        AbstractC6405j.m14278f(upPos, "upPos");
        checkIndexBounds(idx);
        getTopControlPoints()[idx] = upPos;
        getLeadingControlPoints()[idx] = leftPos;
        getPointHandleUpdated()[idx] = true;
    }

    public final void setLeadingControlPointPos(int idx, PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        checkIndexBounds(idx);
        PointF pointF = getTopControlPoints()[idx];
        getLeadingControlPoints()[idx] = pos;
        getPointHandleUpdated()[idx] = true;
    }

    public final void setLeadingControlPoints(PointF[] pointFArr) {
        AbstractC6405j.m14278f(pointFArr, "<set-?>");
        this.leadingControlPoints = pointFArr;
    }

    public final void setPointColor(int idx, int col) {
        checkIndexBounds(idx);
        getColors()[idx] = col;
        getPointColorUpdated()[idx] = true;
    }

    public final void setPointColorUpdated(boolean[] zArr) {
        AbstractC6405j.m14278f(zArr, "<set-?>");
        this.pointColorUpdated = zArr;
    }

    public final void setPointHandleUpdated(boolean[] zArr) {
        AbstractC6405j.m14278f(zArr, "<set-?>");
        this.pointHandleUpdated = zArr;
    }

    public final void setPointPos(int idx, PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        checkIndexBounds(idx);
        getPositions()[idx] = pos;
        getPointPositionUpdated()[idx] = true;
    }

    public final void setPointPositionUpdated(boolean[] zArr) {
        AbstractC6405j.m14278f(zArr, "<set-?>");
        this.pointPositionUpdated = zArr;
    }

    public final void setPositions(PointF[] pointFArr) {
        AbstractC6405j.m14278f(pointFArr, "<set-?>");
        this.positions = pointFArr;
    }

    public final void setTailingControlPointPos(int idx, PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        checkIndexBounds(idx);
        PointF pointF = getTopControlPoints()[idx];
        getLeadingControlPoints()[idx] = new PointF(-pos.x, -pos.y);
        getPointHandleUpdated()[idx] = true;
    }

    public final void setTopContolPointPos(int idx, PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        checkIndexBounds(idx);
        PointF pointF = getLeadingControlPoints()[idx];
        getTopControlPoints()[idx] = pos;
        getPointHandleUpdated()[idx] = true;
    }

    public final void setTopControlPoints(PointF[] pointFArr) {
        AbstractC6405j.m14278f(pointFArr, "<set-?>");
        this.topControlPoints = pointFArr;
    }

    public /* synthetic */ MeshGradientView(Context context, int i11, int i12, PointF[] pointFArr, int[] iArr, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i11, i12, (i13 & 8) != 0 ? null : pointFArr, (i13 & 16) != 0 ? null : iArr);
    }
}
