package com.samsung.android.sesl.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.REImageFilter;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.sesl.widget.filters.Shaders;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0001'\b\u0007\u0018\u00002\u00020\u0001:\u0001DB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ \u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0002J \u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0018H\u0002J\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u0002002\u0006\u00102\u001a\u000203H\u0015J(\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0014J\u0010\u00109\u001a\u0002002\u0006\u0010:\u001a\u00020\u000eH\u0016J\u000e\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020\u000eJ\u0014\u0010=\u001a\u0002002\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010?\u001a\u0002002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010@\u001a\u0002002\u0006\u0010A\u001a\u00020\u000eJ\b\u0010B\u001a\u000200H\u0002J\b\u0010C\u001a\u000200H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u000e\u0010)\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/TurbulentView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "MAXCIRCLENUM", "TAG", "", "blurRadius", "", "circles", "", "Lcom/samsung/android/sesl/widget/TurbulentView$CircleData;", "colors", "", "declareCode", "dirty", "", "frameRate", "", "handler", "Landroid/os/Handler;", "isRunning", "mainShaderCode", "positions", "radii", "reImageFilter", "Lcom/samsung/android/sesl/REImageFilter;", "runtimeShader", "Landroid/graphics/RuntimeShader;", "shaderCode", "speedFactor", "startTime", "timerRunnable", "com/samsung/android/sesl/widget/TurbulentView$timerRunnable$1", "Lcom/samsung/android/sesl/widget/TurbulentView$timerRunnable$1;", "uEdgeWidth", "warping", "clamp", "value", "min", "max", ExtensionConst.VALUE_SCS_OP_CLEAR, "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "setAlpha", "alpha", "setBlurRadius", "radius", "setCircles", "circleList", "setFrameRate", "setSpeedFactor", "speed", "update", "updateShaderUniforms", "CircleData", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class TurbulentView extends View {
    private final int MAXCIRCLENUM;
    private final String TAG;
    private float blurRadius;
    private List<CircleData> circles;
    private float[] colors;
    private final String declareCode;
    private boolean dirty;
    private long frameRate;
    private final Handler handler;
    private boolean isRunning;
    private final String mainShaderCode;
    private float[] positions;
    private float[] radii;
    private final REImageFilter reImageFilter;
    private final RuntimeShader runtimeShader;
    private final String shaderCode;
    private float speedFactor;
    private long startTime;
    private final TurbulentView$timerRunnable$1 timerRunnable;
    private float uEdgeWidth;
    private float[] warping;

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/TurbulentView$CircleData;", "", "x", "", "y", "radius", WiggleAnimationConfig.KEY_COLORINT, "", "warping", "(FFF[FF)V", "getColor", "()[F", "getRadius", "()F", "getWarping", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
    public static final /* data */ class CircleData {
        private final float[] color;
        private final float radius;
        private final float warping;
        private final float x;
        private final float y;

        public CircleData(float f11, float f12, float f13, float[] color, float f14) {
            AbstractC6405j.m14278f(color, "color");
            this.x = f11;
            this.y = f12;
            this.radius = f13;
            this.color = color;
            this.warping = f14;
        }

        public static /* synthetic */ CircleData copy$default(CircleData circleData, float f11, float f12, float f13, float[] fArr, float f14, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                f11 = circleData.x;
            }
            if ((i11 & 2) != 0) {
                f12 = circleData.y;
            }
            if ((i11 & 4) != 0) {
                f13 = circleData.radius;
            }
            if ((i11 & 8) != 0) {
                fArr = circleData.color;
            }
            if ((i11 & 16) != 0) {
                f14 = circleData.warping;
            }
            float f15 = f14;
            float f16 = f13;
            return circleData.copy(f11, f12, f16, fArr, f15);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float[] getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getWarping() {
            return this.warping;
        }

        public final CircleData copy(float x2, float y6, float radius, float[] color, float warping) {
            AbstractC6405j.m14278f(color, "color");
            return new CircleData(x2, y6, radius, color, warping);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CircleData)) {
                return false;
            }
            CircleData circleData = (CircleData) other;
            return Float.compare(this.x, circleData.x) == 0 && Float.compare(this.y, circleData.y) == 0 && Float.compare(this.radius, circleData.radius) == 0 && AbstractC6405j.m14274b(this.color, circleData.color) && Float.compare(this.warping, circleData.warping) == 0;
        }

        public final float[] getColor() {
            return this.color;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final float getWarping() {
            return this.warping;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return Float.hashCode(this.warping) + ((Arrays.hashCode(this.color) + AbstractC0073a.m149a(this.radius, AbstractC0073a.m149a(this.y, Float.hashCode(this.x) * 31, 31), 31)) * 31);
        }

        public String toString() {
            float f11 = this.x;
            float f12 = this.y;
            float f13 = this.radius;
            String string = Arrays.toString(this.color);
            float f14 = this.warping;
            StringBuilder sbM172x = AbstractC0073a.m172x("CircleData(x=", ", y=", ", radius=", f11, f12);
            sbM172x.append(f13);
            sbM172x.append(", color=");
            sbM172x.append(string);
            sbM172x.append(", warping=");
            sbM172x.append(f14);
            sbM172x.append(")");
            return sbM172x.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.samsung.android.sesl.widget.TurbulentView$timerRunnable$1] */
    public TurbulentView(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.MAXCIRCLENUM = 5;
        this.circles = C7339v.f30921a;
        this.uEdgeWidth = 0.001f;
        this.blurRadius = 500.0f;
        this.speedFactor = 5.0f;
        this.frameRate = 60L;
        this.positions = new float[10];
        this.radii = new float[5];
        this.colors = new float[20];
        this.warping = new float[5];
        this.reImageFilter = new REImageFilter();
        this.handler = new Handler(Looper.getMainLooper());
        this.TAG = "TurbulentView";
        String strM21682c = AbstractC12166p.m21682c("\n        uniform float2 uResolution;\n        uniform float uTime;\n        uniform float uEdgeWidth;\n        uniform float uColorAlpha;\n        uniform int uCircleCount;\n        uniform float2 uPositions[5];\n        uniform float uRadii[5];\n        uniform float4 uColors[5];\n        uniform float uWarping[5];\n    ");
        this.declareCode = strM21682c;
        String strM21682c2 = AbstractC12166p.m21682c("\n        vec4 main(vec2 fragCoord) {\n            vec2 st = fragCoord.xy / uResolution;\n            st -= 0.5;\n            float aspectRatioX = uResolution.x / uResolution.y;            \n            float aspectRatio = aspectRatioX;         \n            st.x *= aspectRatio;\n            \n            vec4 color = vec4(0.0);\n            float circleSet = 0.0;\n            for(int i = 0; i < 5; i++) {\n                if(i >= uCircleCount) break;\n                vec2 warpedSt = warp(st, uWarping[i]);\n                vec2 center = uPositions[i];\n                float radius = uRadii[i];   \n\n                center.x *= aspectRatio;                \n                float dist = length(warpedSt - center);\n                float circle = smoothstep(radius + uEdgeWidth, radius - uEdgeWidth, dist);\n                circleSet += circle;\n                float alpha = circle * uColors[i].a;\n                color.rgb = mix(color.rgb, uColors[i].rgb, alpha);\n            }\n            color.a = uColorAlpha * clamp(0.0, 1.0, circleSet);            \n            return color;\n        }\n    ");
        this.mainShaderCode = strM21682c2;
        Shaders.Companion companion = Shaders.INSTANCE;
        String n31Code = companion.getN31Code();
        String warpingCode = companion.getWarpingCode();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("\n        ", strM21682c, "\n        ", n31Code, "\n        ");
        sbM17555p.append(warpingCode);
        sbM17555p.append("\n        ");
        sbM17555p.append(strM21682c2);
        sbM17555p.append("\n    ");
        String strM21682c3 = AbstractC12166p.m21682c(sbM17555p.toString());
        this.shaderCode = strM21682c3;
        this.runtimeShader = new RuntimeShader(strM21682c3);
        this.startTime = System.currentTimeMillis();
        this.timerRunnable = new Runnable() { // from class: com.samsung.android.sesl.widget.TurbulentView$timerRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.frameRate <= 0) {
                    this.this$0.isRunning = false;
                    return;
                }
                this.this$0.isRunning = true;
                this.this$0.handler.postDelayed(this, ((long) 1000) / this.this$0.frameRate);
                this.this$0.invalidate();
            }
        };
        post(new RunnableC0272g(14, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(TurbulentView this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        this$0.reImageFilter.setBlurRadius(this$0.blurRadius);
        this$0.runtimeShader.setFloatUniform("uResolution", this$0.getWidth(), this$0.getHeight());
        this$0.runtimeShader.setFloatUniform("uColorAlpha", 0.8f);
        this$0.updateShaderUniforms();
        this$0.handler.post(this$0.timerRunnable);
    }

    private final float clamp(float value, float min, float max) {
        return Math.min(Math.max(value, min), max);
    }

    private final void update() {
        setRenderEffect(this.reImageFilter.build(getWidth(), getHeight()));
        invalidate();
    }

    private final void updateShaderUniforms() {
        this.runtimeShader.setIntUniform("uCircleCount", this.circles.size());
        int i11 = 0;
        for (Object obj : this.circles) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            CircleData circleData = (CircleData) obj;
            int i13 = i11 * 2;
            this.positions[i13] = circleData.getX();
            this.positions[i13 + 1] = circleData.getY();
            this.radii[i11] = clamp(circleData.getRadius(), 0.0f, 1.0f);
            this.warping[i11] = clamp(circleData.getWarping() / 2.0f, 0.0f, 0.5f);
            int i14 = i11 * 4;
            this.colors[i14] = circleData.getColor()[0];
            this.colors[i14 + 1] = circleData.getColor()[1];
            this.colors[i14 + 2] = circleData.getColor()[2];
            this.colors[i14 + 3] = circleData.getColor()[3];
            i11 = i12;
        }
        this.runtimeShader.setFloatUniform("uPositions", this.positions);
        this.runtimeShader.setFloatUniform("uRadii", this.radii);
        this.runtimeShader.setFloatUniform("uColors", this.colors);
        this.runtimeShader.setFloatUniform("uWarping", this.warping);
        this.runtimeShader.setFloatUniform("uEdgeWidth", this.uEdgeWidth);
    }

    public final void clear() {
        this.uEdgeWidth = 0.001f;
        this.blurRadius = 500.0f;
        this.speedFactor = 5.0f;
        this.frameRate = 0L;
        this.circles = C7339v.f30921a;
        int i11 = this.MAXCIRCLENUM;
        this.positions = new float[i11 * 2];
        this.radii = new float[i11];
        this.colors = new float[i11 * 4];
        this.warping = new float[i11];
        this.dirty = true;
        update();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.dirty) {
            canvas.drawColor(0);
            this.dirty = false;
            return;
        }
        this.runtimeShader.setFloatUniform("uTime", ((System.currentTimeMillis() - this.startTime) / 1000.0f) * this.speedFactor);
        Paint paint = new Paint();
        paint.setShader(this.runtimeShader);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w3, int h11, int oldw, int oldh) {
        super.onSizeChanged(w3, h11, oldw, oldh);
        this.runtimeShader.setFloatUniform("uResolution", getWidth(), getHeight());
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
        this.runtimeShader.setFloatUniform("uColorAlpha", alpha);
        update();
    }

    public final void setBlurRadius(float radius) {
        this.reImageFilter.setBlurRadius(radius);
        update();
    }

    public final void setCircles(List<CircleData> circleList) {
        AbstractC6405j.m14278f(circleList, "circleList");
        this.circles = circleList;
        updateShaderUniforms();
        update();
    }

    public final void setFrameRate(long frameRate) {
        this.frameRate = clamp(frameRate, 0L, 120L);
        if (!this.isRunning) {
            this.handler.post(this.timerRunnable);
        }
        update();
    }

    public final void setSpeedFactor(float speed) {
        this.speedFactor = speed;
        update();
    }

    private final long clamp(long value, long min, long max) {
        return Math.min(Math.max(value, min), max);
    }

    public /* synthetic */ TurbulentView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TurbulentView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
