package com.samsung.android.sesl.outerGlow;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;
import bv.InterfaceC1205a;
import bv.InterfaceC1209e;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5479h;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001c\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001f\u0010\rJ\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u001dJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\u001dJ\u000f\u0010&\u001a\u00020\u000bH\u0007¢\u0006\u0004\b&\u0010\u001dJ\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u001dJ\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b(\u0010#J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b)\u0010#J\u000f\u0010*\u001a\u00020\u000bH\u0007¢\u0006\u0004\b*\u0010\u001dJ\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u001dJ/\u00100\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u000eH\u0007¢\u0006\u0004\b0\u00101J7\u00108\u001a\u00020\u000b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0007¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u000202¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000202H\u0007¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u000202H$¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u00020\u000bH\u0005¢\u0006\u0004\b>\u0010\u001dJ\u000f\u0010?\u001a\u00020\u000bH\u0014¢\u0006\u0004\b?\u0010\u001dJ\u0019\u0010B\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010@H\u0007¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000bH\u0014¢\u0006\u0004\bD\u0010\u001dJ\u000f\u0010(\u001a\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010\u001dJ\r\u0010)\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010E\u001a\u00020\u000bH\u0007¢\u0006\u0004\bE\u0010\u001dJ\r\u0010F\u001a\u000202¢\u0006\u0004\bF\u0010;J\r\u0010G\u001a\u00020\t¢\u0006\u0004\bG\u0010HJ\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010P¢\u0006\u0004\bR\u0010LJ\u0011\u0010T\u001a\u0004\u0018\u00010SH\u0007¢\u0006\u0004\bT\u0010UJ'\u0010Z\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u000eH\u0007¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\\\u0010\u001dJ#\u0010_\u001a\u0004\u0018\u00010S2\b\u0010]\u001a\u0004\u0018\u00010M2\u0006\u0010^\u001a\u00020QH\u0003¢\u0006\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\u001bR\"\u0010g\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010c\u001a\u0004\bh\u0010e\"\u0004\bi\u0010\u001bR\"\u0010j\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010c\u001a\u0004\bk\u0010e\"\u0004\bl\u0010\u001bR\"\u0010m\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bm\u0010;\"\u0004\bo\u0010pR$\u0010r\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010x\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010n\u001a\u0004\by\u0010;\"\u0004\bz\u0010pR)\u0010}\u001a\u0004\u0018\u00010{2\b\u0010|\u001a\u0004\u0018\u00010{8\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R(\u0010A\u001a\u0004\u0018\u00010@8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\bA\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010CR'\u0010\u0085\u0001\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010H\"\u0005\b\u0088\u0001\u0010\rR'\u0010\u0089\u0001\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u0089\u0001\u0010\u0086\u0001\u001a\u0005\b\u008a\u0001\u0010H\"\u0005\b\u008b\u0001\u0010\rR\u0019\u0010\u008c\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001R'\u0010\u008d\u0001\u001a\u00020\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u008d\u0001\u0010\u0086\u0001\u001a\u0005\b\u008e\u0001\u0010H\"\u0005\b\u008f\u0001\u0010\rR&\u0010\u0090\u0001\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010n\u001a\u0005\b\u0091\u0001\u0010;\"\u0005\b\u0092\u0001\u0010pR&\u0010\u0093\u0001\u001a\u0002028\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0093\u0001\u0010n\u001a\u0005\b\u0094\u0001\u0010;\"\u0005\b\u0095\u0001\u0010pR&\u0010\u0096\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010n\u001a\u0005\b\u0097\u0001\u0010;\"\u0005\b\u0098\u0001\u0010pR.\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020J0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010L\"\u0006\b\u009c\u0001\u0010\u009d\u0001R0\u0010 \u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009f\u00010I0\u009e\u00018\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R:\u0010¤\u0001\u001a\u001d\u0012\u0004\u0012\u00020\u0010\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u00010\u009e\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010¡\u0001\u001a\u0006\b¥\u0001\u0010£\u0001R \u0010§\u0001\u001a\u00030¦\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R8\u0010¬\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u000202\u0018\u00010«\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010¡\u0001\u001a\u0006\b\u00ad\u0001\u0010£\u0001\"\u0006\b®\u0001\u0010¯\u0001R8\u0010°\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u000202\u0018\u00010«\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010¡\u0001\u001a\u0006\b±\u0001\u0010£\u0001\"\u0006\b²\u0001\u0010¯\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010³\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010µ\u0001\u001a\u0006\b»\u0001\u0010·\u0001\"\u0006\b¼\u0001\u0010¹\u0001R&\u0010½\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b½\u0001\u0010n\u001a\u0005\b½\u0001\u0010;\"\u0005\b¾\u0001\u0010pR&\u0010¿\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¿\u0001\u0010c\u001a\u0005\bÀ\u0001\u0010e\"\u0005\bÁ\u0001\u0010\u001bR&\u0010Â\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÂ\u0001\u0010n\u001a\u0005\bÃ\u0001\u0010;\"\u0005\bÄ\u0001\u0010p¨\u0006Å\u0001"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/AGSLShaderBase;", "Landroidx/lifecycle/e;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "", "fps", "", "setFrameRate", "(J)V", "", "resourceId", "", "loadJSONFromRaw", "(Landroid/content/Context;I)Ljava/lang/String;", "jsonString", "parseCanvasData", "(Ljava/lang/String;)V", "initWithRaw", "(Landroid/content/Context;I)V", "", "iTime", "updateITime", "(F)V", "startInitAnimation", "()V", "duration", "startSlowDownAnimation", "Landroidx/lifecycle/LifecycleOwner;", "owner", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "startUpdateRunnable", "stopUpdateRunnable", "stopWithClear", "startWithClear", "onResume", "onPause", "onAttachedToWindow", "onDetachedFromWindow", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "resetDrawStatus", "()Z", "requestInvalidate", "canDrawCheck", "initShader", "onShaderCreated", "Lcom/samsung/android/sesl/outerGlow/CanvasLayer;", "canvasData", "initWithCanvasData", "(Lcom/samsung/android/sesl/outerGlow/CanvasLayer;)V", "onResetForNewCanvas", "updateDynamicUniforms", "isStopAnimation", "getFrameRate", "()J", "", "Lcom/samsung/android/sesl/outerGlow/LayerShaderPair;", "getRuntimeShaderList", "()Ljava/util/List;", "Landroid/graphics/RuntimeShader;", "getRuntimeShader", "()Landroid/graphics/RuntimeShader;", "", "Lcom/samsung/android/sesl/outerGlow/ShaderLayer;", "getShaders", "Landroid/graphics/RenderEffect;", "createRenderEffect", "()Landroid/graphics/RenderEffect;", "Landroid/graphics/Canvas;", "canvas", "viewWidth", "viewHeight", "applyShaderEffect", "(Landroid/graphics/Canvas;II)V", "initUpdateRunnable", "shader", "layer", "createRenderEffectForLayer", "(Landroid/graphics/RuntimeShader;Lcom/samsung/android/sesl/outerGlow/ShaderLayer;)Landroid/graphics/RenderEffect;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "F", "getITime", "()F", "setITime", "iStartAnimationProgress", "getIStartAnimationProgress", "setIStartAnimationProgress", "iSlowdownAnimationProgress", "getISlowdownAnimationProgress", "setISlowdownAnimationProgress", "isCanvasDraw", "Z", "setCanvasDraw", "(Z)V", "Landroid/animation/ValueAnimator;", "startValueAnimator", "Landroid/animation/ValueAnimator;", "getStartValueAnimator", "()Landroid/animation/ValueAnimator;", "setStartValueAnimator", "(Landroid/animation/ValueAnimator;)V", "autoStartAnimation", "getAutoStartAnimation", "setAutoStartAnimation", "Landroid/graphics/Paint;", "<set-?>", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "Lcom/samsung/android/sesl/outerGlow/CanvasLayer;", "getCanvasData", "()Lcom/samsung/android/sesl/outerGlow/CanvasLayer;", "setCanvasData", "initFrameTimeNanos", "J", "getInitFrameTimeNanos", "setInitFrameTimeNanos", "lastFrameTimeNanos", "getLastFrameTimeNanos", "setLastFrameTimeNanos", "frameRate", "frameIntervalNanos", "getFrameIntervalNanos", "setFrameIntervalNanos", "stopAnimation", "getStopAnimation", "setStopAnimation", "needInitDraw", "getNeedInitDraw", "setNeedInitDraw", "readyDraw", "getReadyDraw", "setReadyDraw", "shaderList", "Ljava/util/List;", "getShaderList", "setShaderList", "(Ljava/util/List;)V", "", "", "uniformKeyList", "Ljava/util/Map;", "getUniformKeyList", "()Ljava/util/Map;", "staticUniformMap", "getStaticUniformMap", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "", "hasStartAnimationUniform", "getHasStartAnimationUniform", "setHasStartAnimationUniform", "(Ljava/util/Map;)V", "hasSlowdownAnimationUniform", "getHasSlowdownAnimationUniform", "setHasSlowdownAnimationUniform", "Ljava/lang/Runnable;", "updateRunnable", "Ljava/lang/Runnable;", "getUpdateRunnable", "()Ljava/lang/Runnable;", "setUpdateRunnable", "(Ljava/lang/Runnable;)V", "slowStopRunnable", "getSlowStopRunnable", "setSlowStopRunnable", "isUpdateRunnableWorking", "setUpdateRunnableWorking", "lastStopTime", "getLastStopTime", "setLastStopTime", "clearRenderEffect", "getClearRenderEffect", "setClearRenderEffect", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public abstract class AGSLShaderBase implements InterfaceC0529e {
    private boolean autoStartAnimation;
    private CanvasLayer canvasData;
    private boolean clearRenderEffect;
    private long frameIntervalNanos;
    private long frameRate;
    private final Handler handler;
    private Map<String, Boolean> hasSlowdownAnimationUniform;
    private Map<String, Boolean> hasStartAnimationUniform;
    private float iSlowdownAnimationProgress;
    private float iStartAnimationProgress;
    private float iTime;
    private long initFrameTimeNanos;
    private boolean isCanvasDraw;
    private boolean isUpdateRunnableWorking;
    private long lastFrameTimeNanos;
    private float lastStopTime;
    private LifecycleOwner lifecycleOwner;
    private boolean needInitDraw;
    private Paint paint;
    private boolean readyDraw;
    private List<LayerShaderPair> shaderList;
    private Runnable slowStopRunnable;
    private ValueAnimator startValueAnimator;
    private final Map<String, Map<String, Object>> staticUniformMap;
    private boolean stopAnimation;
    private final Map<String, List<Object>> uniformKeyList;
    private Runnable updateRunnable;

    public AGSLShaderBase(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.autoStartAnimation = true;
        this.frameRate = 60L;
        this.frameIntervalNanos = 1000000000 / 60;
        this.needInitDraw = true;
        this.shaderList = new ArrayList();
        this.uniformKeyList = new LinkedHashMap();
        this.staticUniformMap = new LinkedHashMap();
        this.handler = new Handler(Looper.getMainLooper());
    }

    private final RenderEffect createRenderEffectForLayer(RuntimeShader shader, ShaderLayer layer) {
        if (layer.isBlur() && layer.getRadiusX() == 0.0f && layer.getRadiusY() == 0.0f) {
            return null;
        }
        if (layer.isBlur()) {
            return RenderEffect.createBlurEffect(layer.getRadiusX() * 500.0f, layer.getRadiusY() * 500.0f, Shader.TileMode.CLAMP);
        }
        AbstractC6405j.m14275c(shader);
        return RenderEffect.createRuntimeShaderEffect(shader, "composable");
    }

    private final void initUpdateRunnable() {
        this.updateRunnable = new Runnable() { // from class: com.samsung.android.sesl.outerGlow.AGSLShaderBase.initUpdateRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                AGSLShaderBase.this.requestInvalidate();
                AGSLShaderBase.this.getHandler().postDelayed(this, AGSLShaderBase.this.getFrameIntervalNanos() / ((long) 1000000));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInitAnimation$lambda$9$lambda$6(AGSLShaderBase this$0, ValueAnimator it) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.iStartAnimationProgress = ((Float) animatedValue).floatValue();
        this$0.requestInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSlowDownAnimation$lambda$12$lambda$10(AGSLShaderBase this$0, ValueAnimator it) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = it.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.iSlowdownAnimationProgress = ((Float) animatedValue).floatValue();
        this$0.requestInvalidate();
    }

    public final void applyShaderEffect(Canvas canvas, int viewWidth, int viewHeight) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (this.shaderList.isEmpty() || !this.readyDraw) {
            return;
        }
        updateDynamicUniforms();
        if (this.shaderList.size() == 1 && this.isCanvasDraw) {
            if (this.paint == null) {
                Paint paint = new Paint();
                paint.setShader(this.shaderList.get(0).getShader());
                paint.setAntiAlias(true);
                this.paint = paint;
            }
            Paint paint2 = this.paint;
            AbstractC6405j.m14275c(paint2);
            paint2.setShader(this.shaderList.get(0).getShader());
            Paint paint3 = this.paint;
            AbstractC6405j.m14275c(paint3);
            canvas.drawRect(0.0f, 0.0f, viewWidth, viewHeight, paint3);
        } else {
            RenderEffect renderEffectCreateRenderEffect = createRenderEffect();
            if (renderEffectCreateRenderEffect != null) {
                getView().setRenderEffect(renderEffectCreateRenderEffect);
            }
        }
        this.readyDraw = false;
    }

    public abstract boolean canDrawCheck();

    public final RenderEffect createRenderEffect() {
        if (this.shaderList.isEmpty()) {
            return null;
        }
        List<LayerShaderPair> list = this.shaderList;
        ArrayList arrayList = new ArrayList();
        for (LayerShaderPair layerShaderPair : list) {
            RenderEffect renderEffectCreateRenderEffectForLayer = createRenderEffectForLayer(layerShaderPair.getShader(), layerShaderPair.getData());
            if (renderEffectCreateRenderEffectForLayer != null) {
                arrayList.add(renderEffectCreateRenderEffectForLayer);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == 1) {
            return (RenderEffect) arrayList.get(0);
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = RenderEffect.createChainEffect((RenderEffect) it.next(), (RenderEffect) next);
            AbstractC6405j.m14277e(next, "createChainEffect(...)");
        }
        return (RenderEffect) next;
    }

    public final boolean getAutoStartAnimation() {
        return this.autoStartAnimation;
    }

    public final CanvasLayer getCanvasData() {
        return this.canvasData;
    }

    public final boolean getClearRenderEffect() {
        return this.clearRenderEffect;
    }

    public final long getFrameIntervalNanos() {
        return this.frameIntervalNanos;
    }

    public final long getFrameRate() {
        return this.frameRate;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final Map<String, Boolean> getHasSlowdownAnimationUniform() {
        return this.hasSlowdownAnimationUniform;
    }

    public final Map<String, Boolean> getHasStartAnimationUniform() {
        return this.hasStartAnimationUniform;
    }

    public final float getISlowdownAnimationProgress() {
        return this.iSlowdownAnimationProgress;
    }

    public final float getIStartAnimationProgress() {
        return this.iStartAnimationProgress;
    }

    public final float getITime() {
        return this.iTime;
    }

    public final long getInitFrameTimeNanos() {
        return this.initFrameTimeNanos;
    }

    public final long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos;
    }

    public final float getLastStopTime() {
        return this.lastStopTime;
    }

    public final boolean getNeedInitDraw() {
        return this.needInitDraw;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final boolean getReadyDraw() {
        return this.readyDraw;
    }

    public final RuntimeShader getRuntimeShader() {
        return this.shaderList.get(0).getShader();
    }

    public final List<LayerShaderPair> getRuntimeShaderList() {
        return this.shaderList;
    }

    public final List<LayerShaderPair> getShaderList() {
        return this.shaderList;
    }

    public final List<ShaderLayer> getShaders() {
        CanvasLayer canvasLayer = this.canvasData;
        AbstractC6405j.m14275c(canvasLayer);
        return canvasLayer.getShaders();
    }

    public final Runnable getSlowStopRunnable() {
        return this.slowStopRunnable;
    }

    public final ValueAnimator getStartValueAnimator() {
        return this.startValueAnimator;
    }

    public final Map<String, Map<String, Object>> getStaticUniformMap() {
        return this.staticUniformMap;
    }

    public final boolean getStopAnimation() {
        return this.stopAnimation;
    }

    public final Map<String, List<Object>> getUniformKeyList() {
        return this.uniformKeyList;
    }

    public final Runnable getUpdateRunnable() {
        return this.updateRunnable;
    }

    public abstract View getView();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01dd A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0257 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:117:0x025f A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0267 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:120:0x026b A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0280 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0288 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:126:0x028b  */
    /* JADX WARN: Code duplicated, block: B:128:0x028e A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0297  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a3 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02a7 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02b6 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02bc A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c2 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ce A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:150:0x02dc A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0310 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0318 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0320 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0324 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0339 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0341 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0344  */
    /* JADX WARN: Code duplicated, block: B:171:0x0347 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0350  */
    /* JADX WARN: Code duplicated, block: B:176:0x035c A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0360 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:180:0x036f A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0375 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0378  */
    /* JADX WARN: Code duplicated, block: B:185:0x037b A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0384  */
    /* JADX WARN: Code duplicated, block: B:188:0x0387 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0392  */
    /* JADX WARN: Code duplicated, block: B:193:0x0395 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:200:0x03c8 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:201:0x03ee A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03f6 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:204:0x03fe A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0402 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:209:0x0417 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:211:0x041f A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0422  */
    /* JADX WARN: Code duplicated, block: B:214:0x0425 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:215:0x042e  */
    /* JADX WARN: Code duplicated, block: B:219:0x043a A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:221:0x043e A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:223:0x044d A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0453 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0456  */
    /* JADX WARN: Code duplicated, block: B:228:0x0459 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0462  */
    /* JADX WARN: Code duplicated, block: B:231:0x0465 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0470  */
    /* JADX WARN: Code duplicated, block: B:236:0x0473 A[Catch: Exception -> 0x0194, TryCatch #6 {Exception -> 0x0194, blocks: (B:70:0x017b, B:74:0x018a, B:115:0x0257, B:117:0x025f, B:150:0x02dc, B:152:0x02df, B:154:0x02f1, B:118:0x0267, B:120:0x026b, B:121:0x027a, B:123:0x0280, B:125:0x0288, B:128:0x028e, B:131:0x029a, B:132:0x029e, B:133:0x02a3, B:135:0x02a7, B:137:0x02b6, B:139:0x02bc, B:142:0x02c2, B:145:0x02ce, B:146:0x02d1, B:147:0x02d4, B:79:0x0197, B:158:0x0310, B:160:0x0318, B:193:0x0395, B:195:0x0399, B:197:0x03ab, B:161:0x0320, B:163:0x0324, B:164:0x0333, B:166:0x0339, B:168:0x0341, B:171:0x0347, B:174:0x0353, B:175:0x0357, B:176:0x035c, B:178:0x0360, B:180:0x036f, B:182:0x0375, B:185:0x037b, B:188:0x0387, B:189:0x038a, B:190:0x038d, B:82:0x01a1, B:201:0x03ee, B:203:0x03f6, B:236:0x0473, B:238:0x0477, B:240:0x0489, B:204:0x03fe, B:206:0x0402, B:207:0x0411, B:209:0x0417, B:211:0x041f, B:214:0x0425, B:217:0x0431, B:218:0x0435, B:219:0x043a, B:221:0x043e, B:223:0x044d, B:225:0x0453, B:228:0x0459, B:231:0x0465, B:232:0x0468, B:233:0x046b, B:85:0x01ab, B:100:0x01dd, B:102:0x01e5, B:104:0x01f7, B:88:0x01b5, B:91:0x01bf, B:94:0x01c9, B:97:0x01d3, B:105:0x0211, B:107:0x0219, B:109:0x0221, B:111:0x0233, B:112:0x024d, B:155:0x0306, B:198:0x03c0, B:200:0x03c8), top: B:326:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:354:0x04bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x04bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x04bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0431 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x0411 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x0468 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x02a7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x0360, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x03c8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x043e, please report this as an issue */
    public final void initShader() {
        List<ShaderLayer> shaders;
        LayerShaderPair layerShaderPair;
        Map<String, Object> map;
        Map<String, Object> map2;
        Object value;
        float[] fArrM15758t0;
        Object[] objArr;
        ArrayList arrayList;
        int i11;
        Number number;
        Float fValueOf;
        ArrayList arrayList2;
        Number number2;
        Float fValueOf2;
        Map<String, Object> map3;
        Object value2;
        float[] fArrM15758t1;
        Object[] objArr2;
        ArrayList arrayList3;
        int i12;
        Number number3;
        Float fValueOf3;
        ArrayList arrayList4;
        Number number4;
        Float fValueOf4;
        Map<String, Object> map4;
        Object value3;
        float[] fArrM15758t2;
        Object[] objArr3;
        ArrayList arrayList5;
        int i13;
        Number number5;
        Float fValueOf5;
        ArrayList arrayList6;
        Number number6;
        Float fValueOf6;
        Map<String, Object> map5;
        List<ShaderLayer> shaders2;
        this.uniformKeyList.clear();
        this.hasStartAnimationUniform = new LinkedHashMap();
        this.hasSlowdownAnimationUniform = new LinkedHashMap();
        CanvasLayer canvasLayer = this.canvasData;
        if (canvasLayer != null && (shaders2 = canvasLayer.getShaders()) != null) {
            for (ShaderLayer shaderLayer : shaders2) {
                if (shaderLayer.getAgslShaderCode() != null && shaderLayer.getEnabled()) {
                    this.uniformKeyList.put(String.valueOf(shaderLayer.getId()), new ArrayList());
                    List<Uniform> uniforms = shaderLayer.getUniforms();
                    if (uniforms != null) {
                        for (Uniform uniform : uniforms) {
                            List<Object> list = this.uniformKeyList.get(String.valueOf(shaderLayer.getId()));
                            AbstractC6405j.m14275c(list);
                            list.add(uniform.getName());
                        }
                    }
                    this.staticUniformMap.put(String.valueOf(shaderLayer.getId()), new LinkedHashMap());
                }
            }
        }
        CanvasLayer canvasLayer2 = this.canvasData;
        if (canvasLayer2 == null || (shaders = canvasLayer2.getShaders()) == null) {
            return;
        }
        for (ShaderLayer shaderLayer2 : shaders) {
            if (shaderLayer2.getAgslShaderCode() != null && shaderLayer2.getEnabled()) {
                if (shaderLayer2.isBlur()) {
                    layerShaderPair = new LayerShaderPair(shaderLayer2, null);
                } else {
                    String agslShaderCode = shaderLayer2.getAgslShaderCode();
                    AbstractC6405j.m14275c(agslShaderCode);
                    layerShaderPair = new LayerShaderPair(shaderLayer2, new RuntimeShader(agslShaderCode));
                }
                LayerShaderPair layerShaderPair2 = layerShaderPair;
                this.shaderList.add(layerShaderPair2);
                Map<String, Object> map6 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()));
                if (map6 != null) {
                    map6.clear();
                }
                Map<String, Boolean> map7 = this.hasStartAnimationUniform;
                if (map7 == null || ((map7 instanceof InterfaceC1205a) && !(map7 instanceof InterfaceC1209e))) {
                    map7 = null;
                }
                if (map7 != null) {
                    map7.put(String.valueOf(shaderLayer2.getId()), Boolean.valueOf(this.uniformKeyList.containsKey("iStartAnimationProgress")));
                }
                Map<String, Boolean> map8 = this.hasSlowdownAnimationUniform;
                if (map8 == null || ((map8 instanceof InterfaceC1205a) && !(map8 instanceof InterfaceC1209e))) {
                    map8 = null;
                }
                if (map8 != null) {
                    map8.put(String.valueOf(shaderLayer2.getId()), Boolean.valueOf(this.uniformKeyList.containsKey("iSlowdownAnimationProgress")));
                }
                for (Uniform uniform2 : shaderLayer2.getUniforms()) {
                    if (AbstractC6405j.m14274b(uniform2.isCustom(), Boolean.TRUE) && !AbstractC6405j.m14274b(uniform2.getName(), "iStartAnimationProgress") && !AbstractC6405j.m14274b(uniform2.getName(), "iSlowdownAnimationProgress")) {
                        try {
                            String type = uniform2.getType();
                            switch (type.hashCode()) {
                                case -1271649962:
                                    if (type.equals("float2")) {
                                        value = uniform2.getValue();
                                        if (value instanceof float[]) {
                                            fArrM15758t0 = (float[]) uniform2.getValue();
                                        } else if (value instanceof List) {
                                            Iterable iterable = (Iterable) uniform2.getValue();
                                            arrayList2 = new ArrayList();
                                            for (Object obj : iterable) {
                                                if (obj instanceof Number) {
                                                    number2 = (Number) obj;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    fValueOf2 = Float.valueOf(number2.floatValue());
                                                } else {
                                                    fValueOf2 = null;
                                                }
                                                if (fValueOf2 != null) {
                                                    arrayList2.add(fValueOf2);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList2);
                                        } else if (value instanceof Object[]) {
                                            objArr = (Object[]) uniform2.getValue();
                                            arrayList = new ArrayList();
                                            for (Object obj2 : objArr) {
                                                if (obj2 instanceof Number) {
                                                    number = (Number) obj2;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    fValueOf = Float.valueOf(number.floatValue());
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (fValueOf != null) {
                                                    arrayList.add(fValueOf);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList);
                                        } else {
                                            fArrM15758t0 = null;
                                        }
                                        if (fArrM15758t0 == null && fArrM15758t0.length >= 2 && (map3 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()))) != null) {
                                            map3.put(uniform2.getName(), AbstractC7329l.m15676J(fArrM15758t0, new C5479h(0, 1, 1)));
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case -1271649961:
                                    if (type.equals("float3")) {
                                        value2 = uniform2.getValue();
                                        if (value2 instanceof float[]) {
                                            fArrM15758t1 = (float[]) uniform2.getValue();
                                        } else if (value2 instanceof List) {
                                            Iterable iterable2 = (Iterable) uniform2.getValue();
                                            arrayList4 = new ArrayList();
                                            for (Object obj3 : iterable2) {
                                                if (obj3 instanceof Number) {
                                                    number4 = (Number) obj3;
                                                } else {
                                                    number4 = null;
                                                }
                                                if (number4 != null) {
                                                    fValueOf4 = Float.valueOf(number4.floatValue());
                                                } else {
                                                    fValueOf4 = null;
                                                }
                                                if (fValueOf4 != null) {
                                                    arrayList4.add(fValueOf4);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList4);
                                        } else if (value2 instanceof Object[]) {
                                            objArr2 = (Object[]) uniform2.getValue();
                                            arrayList3 = new ArrayList();
                                            for (Object obj4 : objArr2) {
                                                if (obj4 instanceof Number) {
                                                    number3 = (Number) obj4;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    fValueOf3 = Float.valueOf(number3.floatValue());
                                                } else {
                                                    fValueOf3 = null;
                                                }
                                                if (fValueOf3 != null) {
                                                    arrayList3.add(fValueOf3);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList3);
                                        } else {
                                            fArrM15758t1 = null;
                                        }
                                        if (fArrM15758t1 == null && fArrM15758t1.length >= 3 && (map4 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()))) != null) {
                                            map4.put(uniform2.getName(), AbstractC7329l.m15676J(fArrM15758t1, new C5479h(0, 2, 1)));
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case -1271649960:
                                    if (type.equals("float4")) {
                                        value3 = uniform2.getValue();
                                        if (value3 instanceof float[]) {
                                            fArrM15758t2 = (float[]) uniform2.getValue();
                                        } else if (value3 instanceof List) {
                                            Iterable iterable3 = (Iterable) uniform2.getValue();
                                            arrayList6 = new ArrayList();
                                            for (Object obj5 : iterable3) {
                                                if (obj5 instanceof Number) {
                                                    number6 = (Number) obj5;
                                                } else {
                                                    number6 = null;
                                                }
                                                if (number6 != null) {
                                                    fValueOf6 = Float.valueOf(number6.floatValue());
                                                } else {
                                                    fValueOf6 = null;
                                                }
                                                if (fValueOf6 != null) {
                                                    arrayList6.add(fValueOf6);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList6);
                                        } else if (value3 instanceof Object[]) {
                                            objArr3 = (Object[]) uniform2.getValue();
                                            arrayList5 = new ArrayList();
                                            for (Object obj6 : objArr3) {
                                                if (obj6 instanceof Number) {
                                                    number5 = (Number) obj6;
                                                } else {
                                                    number5 = null;
                                                }
                                                if (number5 != null) {
                                                    fValueOf5 = Float.valueOf(number5.floatValue());
                                                } else {
                                                    fValueOf5 = null;
                                                }
                                                if (fValueOf5 != null) {
                                                    arrayList5.add(fValueOf5);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList5);
                                        } else {
                                            fArrM15758t2 = null;
                                        }
                                        if (fArrM15758t2 == null && fArrM15758t2.length >= 4 && (map5 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()))) != null) {
                                            map5.put(uniform2.getName(), AbstractC7329l.m15676J(fArrM15758t2, new C5479h(0, 3, 1)));
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 104431:
                                    if (!type.equals("int")) {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    } else if ((uniform2.getValue() instanceof Number) && (map = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()))) != null) {
                                        String name = uniform2.getName();
                                        Object value4 = uniform2.getValue();
                                        AbstractC6405j.m14276d(value4, "null cannot be cast to non-null type kotlin.Number");
                                        map.put(name, Integer.valueOf(((Number) value4).intValue()));
                                    }
                                    break;
                                case 3194931:
                                    if (!type.equals("half")) {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    } else if (!(uniform2.getValue() instanceof Number) && (map2 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()))) != null) {
                                        String name2 = uniform2.getName();
                                        Object value5 = uniform2.getValue();
                                        AbstractC6405j.m14276d(value5, "null cannot be cast to non-null type kotlin.Number");
                                        map2.put(name2, Float.valueOf(((Number) value5).floatValue()));
                                    }
                                    break;
                                case 3615518:
                                    if (type.equals("vec2")) {
                                        value = uniform2.getValue();
                                        if (value instanceof float[]) {
                                            fArrM15758t0 = (float[]) uniform2.getValue();
                                        } else if (value instanceof List) {
                                            Iterable iterable4 = (Iterable) uniform2.getValue();
                                            arrayList2 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj instanceof Number) {
                                                    number2 = (Number) obj;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    fValueOf2 = Float.valueOf(number2.floatValue());
                                                } else {
                                                    fValueOf2 = null;
                                                }
                                                if (fValueOf2 != null) {
                                                    arrayList2.add(fValueOf2);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList2);
                                        } else if (value instanceof Object[]) {
                                            objArr = (Object[]) uniform2.getValue();
                                            arrayList = new ArrayList();
                                            while (i11 < r10) {
                                                if (obj2 instanceof Number) {
                                                    number = (Number) obj2;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    fValueOf = Float.valueOf(number.floatValue());
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (fValueOf != null) {
                                                    arrayList.add(fValueOf);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList);
                                        } else {
                                            fArrM15758t0 = null;
                                        }
                                        if (fArrM15758t0 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 3615519:
                                    if (type.equals("vec3")) {
                                        value2 = uniform2.getValue();
                                        if (value2 instanceof float[]) {
                                            fArrM15758t1 = (float[]) uniform2.getValue();
                                        } else if (value2 instanceof List) {
                                            Iterable iterable5 = (Iterable) uniform2.getValue();
                                            arrayList4 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj3 instanceof Number) {
                                                    number4 = (Number) obj3;
                                                } else {
                                                    number4 = null;
                                                }
                                                if (number4 != null) {
                                                    fValueOf4 = Float.valueOf(number4.floatValue());
                                                } else {
                                                    fValueOf4 = null;
                                                }
                                                if (fValueOf4 != null) {
                                                    arrayList4.add(fValueOf4);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList4);
                                        } else if (value2 instanceof Object[]) {
                                            objArr2 = (Object[]) uniform2.getValue();
                                            arrayList3 = new ArrayList();
                                            while (i12 < r10) {
                                                if (obj4 instanceof Number) {
                                                    number3 = (Number) obj4;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    fValueOf3 = Float.valueOf(number3.floatValue());
                                                } else {
                                                    fValueOf3 = null;
                                                }
                                                if (fValueOf3 != null) {
                                                    arrayList3.add(fValueOf3);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList3);
                                        } else {
                                            fArrM15758t1 = null;
                                        }
                                        if (fArrM15758t1 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 3615520:
                                    if (type.equals("vec4")) {
                                        value3 = uniform2.getValue();
                                        if (value3 instanceof float[]) {
                                            fArrM15758t2 = (float[]) uniform2.getValue();
                                        } else if (value3 instanceof List) {
                                            Iterable iterable6 = (Iterable) uniform2.getValue();
                                            arrayList6 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj5 instanceof Number) {
                                                    number6 = (Number) obj5;
                                                } else {
                                                    number6 = null;
                                                }
                                                if (number6 != null) {
                                                    fValueOf6 = Float.valueOf(number6.floatValue());
                                                } else {
                                                    fValueOf6 = null;
                                                }
                                                if (fValueOf6 != null) {
                                                    arrayList6.add(fValueOf6);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList6);
                                        } else if (value3 instanceof Object[]) {
                                            objArr3 = (Object[]) uniform2.getValue();
                                            arrayList5 = new ArrayList();
                                            while (i13 < r11) {
                                                if (obj6 instanceof Number) {
                                                    number5 = (Number) obj6;
                                                } else {
                                                    number5 = null;
                                                }
                                                if (number5 != null) {
                                                    fValueOf5 = Float.valueOf(number5.floatValue());
                                                } else {
                                                    fValueOf5 = null;
                                                }
                                                if (fValueOf5 != null) {
                                                    arrayList5.add(fValueOf5);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList5);
                                        } else {
                                            fArrM15758t2 = null;
                                        }
                                        if (fArrM15758t2 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 97526364:
                                    if (!type.equals("float")) {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    } else if (!(uniform2.getValue() instanceof Number)) {
                                    }
                                    break;
                                case 99042911:
                                    if (type.equals("half2")) {
                                        value = uniform2.getValue();
                                        if (value instanceof float[]) {
                                            fArrM15758t0 = (float[]) uniform2.getValue();
                                        } else if (value instanceof List) {
                                            Iterable iterable7 = (Iterable) uniform2.getValue();
                                            arrayList2 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj instanceof Number) {
                                                    number2 = (Number) obj;
                                                } else {
                                                    number2 = null;
                                                }
                                                if (number2 != null) {
                                                    fValueOf2 = Float.valueOf(number2.floatValue());
                                                } else {
                                                    fValueOf2 = null;
                                                }
                                                if (fValueOf2 != null) {
                                                    arrayList2.add(fValueOf2);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList2);
                                        } else if (value instanceof Object[]) {
                                            objArr = (Object[]) uniform2.getValue();
                                            arrayList = new ArrayList();
                                            while (i11 < r10) {
                                                if (obj2 instanceof Number) {
                                                    number = (Number) obj2;
                                                } else {
                                                    number = null;
                                                }
                                                if (number != null) {
                                                    fValueOf = Float.valueOf(number.floatValue());
                                                } else {
                                                    fValueOf = null;
                                                }
                                                if (fValueOf != null) {
                                                    arrayList.add(fValueOf);
                                                }
                                            }
                                            fArrM15758t0 = AbstractC7332o.m15758t0(arrayList);
                                        } else {
                                            fArrM15758t0 = null;
                                        }
                                        if (fArrM15758t0 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 99042912:
                                    if (type.equals("half3")) {
                                        value2 = uniform2.getValue();
                                        if (value2 instanceof float[]) {
                                            fArrM15758t1 = (float[]) uniform2.getValue();
                                        } else if (value2 instanceof List) {
                                            Iterable iterable8 = (Iterable) uniform2.getValue();
                                            arrayList4 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj3 instanceof Number) {
                                                    number4 = (Number) obj3;
                                                } else {
                                                    number4 = null;
                                                }
                                                if (number4 != null) {
                                                    fValueOf4 = Float.valueOf(number4.floatValue());
                                                } else {
                                                    fValueOf4 = null;
                                                }
                                                if (fValueOf4 != null) {
                                                    arrayList4.add(fValueOf4);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList4);
                                        } else if (value2 instanceof Object[]) {
                                            objArr2 = (Object[]) uniform2.getValue();
                                            arrayList3 = new ArrayList();
                                            while (i12 < r10) {
                                                if (obj4 instanceof Number) {
                                                    number3 = (Number) obj4;
                                                } else {
                                                    number3 = null;
                                                }
                                                if (number3 != null) {
                                                    fValueOf3 = Float.valueOf(number3.floatValue());
                                                } else {
                                                    fValueOf3 = null;
                                                }
                                                if (fValueOf3 != null) {
                                                    arrayList3.add(fValueOf3);
                                                }
                                            }
                                            fArrM15758t1 = AbstractC7332o.m15758t0(arrayList3);
                                        } else {
                                            fArrM15758t1 = null;
                                        }
                                        if (fArrM15758t1 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                case 99042913:
                                    if (type.equals("half4")) {
                                        value3 = uniform2.getValue();
                                        if (value3 instanceof float[]) {
                                            fArrM15758t2 = (float[]) uniform2.getValue();
                                        } else if (value3 instanceof List) {
                                            Iterable iterable9 = (Iterable) uniform2.getValue();
                                            arrayList6 = new ArrayList();
                                            while (r0.hasNext()) {
                                                if (obj5 instanceof Number) {
                                                    number6 = (Number) obj5;
                                                } else {
                                                    number6 = null;
                                                }
                                                if (number6 != null) {
                                                    fValueOf6 = Float.valueOf(number6.floatValue());
                                                } else {
                                                    fValueOf6 = null;
                                                }
                                                if (fValueOf6 != null) {
                                                    arrayList6.add(fValueOf6);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList6);
                                        } else if (value3 instanceof Object[]) {
                                            objArr3 = (Object[]) uniform2.getValue();
                                            arrayList5 = new ArrayList();
                                            while (i13 < r11) {
                                                if (obj6 instanceof Number) {
                                                    number5 = (Number) obj6;
                                                } else {
                                                    number5 = null;
                                                }
                                                if (number5 != null) {
                                                    fValueOf5 = Float.valueOf(number5.floatValue());
                                                } else {
                                                    fValueOf5 = null;
                                                }
                                                if (fValueOf5 != null) {
                                                    arrayList5.add(fValueOf5);
                                                }
                                            }
                                            fArrM15758t2 = AbstractC7332o.m15758t0(arrayList5);
                                        } else {
                                            fArrM15758t2 = null;
                                        }
                                        if (fArrM15758t2 == null) {
                                        }
                                    } else {
                                        Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    }
                                    break;
                                default:
                                    Log.w("JSONShaderComponentView", "Unsupported uniform type: " + uniform2.getType() + " for " + uniform2.getName());
                                    break;
                            }
                        } catch (Exception e2) {
                            Log.e("JSONShaderComponentView", "Error precomputing uniform " + uniform2.getName() + ": " + e2.getMessage());
                        }
                    }
                }
                Map<String, Object> map9 = this.staticUniformMap.get(String.valueOf(shaderLayer2.getId()));
                if (map9 != null) {
                    for (Map.Entry<String, Object> entry : map9.entrySet()) {
                        String key = entry.getKey();
                        Object value6 = entry.getValue();
                        try {
                            if (value6 instanceof Integer) {
                                RuntimeShader shader = layerShaderPair2.getShader();
                                if (shader != null) {
                                    shader.setIntUniform(key, ((Number) value6).intValue());
                                }
                            } else if (value6 instanceof Float) {
                                RuntimeShader shader2 = layerShaderPair2.getShader();
                                if (shader2 != null) {
                                    shader2.setFloatUniform(key, ((Number) value6).floatValue());
                                }
                            } else if (value6 instanceof float[]) {
                                int length = ((float[]) value6).length;
                                if (length == 2) {
                                    RuntimeShader shader3 = layerShaderPair2.getShader();
                                    if (shader3 != null) {
                                        try {
                                            try {
                                                shader3.setFloatUniform(key, ((float[]) value6)[0], ((float[]) value6)[1]);
                                            } catch (Exception e11) {
                                                e = e11;
                                                Log.e("JSONShaderComponentView", "Error setting static uniform " + key + ": " + e.getMessage());
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            Log.e("JSONShaderComponentView", "Error setting static uniform " + key + ": " + e.getMessage());
                                        }
                                    }
                                } else if (length == 3) {
                                    RuntimeShader shader4 = layerShaderPair2.getShader();
                                    if (shader4 != null) {
                                        try {
                                            shader4.setFloatUniform(key, ((float[]) value6)[0], ((float[]) value6)[1], ((float[]) value6)[2]);
                                        } catch (Exception e13) {
                                            e = e13;
                                            Log.e("JSONShaderComponentView", "Error setting static uniform " + key + ": " + e.getMessage());
                                        }
                                    }
                                } else if (length != 4) {
                                    Log.w("JSONShaderComponentView", "Unsupported uniform array size for " + key);
                                } else {
                                    try {
                                        RuntimeShader shader5 = layerShaderPair2.getShader();
                                        if (shader5 != null) {
                                            try {
                                                try {
                                                    shader5.setFloatUniform(key, ((float[]) value6)[0], ((float[]) value6)[1], ((float[]) value6)[2], ((float[]) value6)[3]);
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    key = key;
                                                    Log.e("JSONShaderComponentView", "Error setting static uniform " + key + ": " + e.getMessage());
                                                }
                                            } catch (Exception e15) {
                                                e = e15;
                                            }
                                        }
                                    } catch (Exception e16) {
                                        e = e16;
                                    }
                                }
                            } else {
                                Log.w("JSONShaderComponentView", "Unsupported uniform value type for " + key);
                            }
                        } catch (Exception e17) {
                            e = e17;
                        }
                    }
                }
            }
            onShaderCreated();
            requestInvalidate();
        }
    }

    public final void initWithCanvasData(CanvasLayer canvasData) {
        List<ShaderLayer> shaders;
        String agslShaderCode;
        this.stopAnimation = false;
        stopUpdateRunnable();
        Runnable runnable = this.slowStopRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.uniformKeyList.clear();
        this.staticUniformMap.clear();
        this.hasStartAnimationUniform = null;
        this.hasSlowdownAnimationUniform = null;
        this.iStartAnimationProgress = 0.0f;
        this.iSlowdownAnimationProgress = 0.0f;
        this.shaderList.clear();
        onResetForNewCanvas();
        this.canvasData = canvasData;
        if (canvasData == null) {
            this.readyDraw = true;
            getView().invalidate();
            return;
        }
        if (canvasData.getShaders() == null && (agslShaderCode = canvasData.getAgslShaderCode()) != null && agslShaderCode.length() > 0) {
            List<Uniform> uniforms = canvasData.getUniforms();
            AbstractC6405j.m14275c(uniforms);
            List listM15779i = AbstractC7333p.m15779i(new ShaderLayer(1, uniforms, true, canvasData.getAgslShaderCode(), this.isCanvasDraw, false, 0.0f, 0.0f, null, 480, null));
            CanvasLayer canvasLayer = this.canvasData;
            this.canvasData = canvasLayer != null ? CanvasLayer.copy$default(canvasLayer, null, 0, 0, false, false, false, 0, 0, listM15779i, null, null, 1791, null) : null;
        }
        boolean zM21672s = AbstractC12165o.m21672s(String.valueOf(canvasData.getAgslShaderCode()), "composable.eval", false);
        CanvasLayer canvasLayer2 = this.canvasData;
        if (canvasLayer2 == null || (shaders = canvasLayer2.getShaders()) == null || shaders.size() != 1 || !zM21672s) {
            this.isCanvasDraw = false;
        } else {
            this.isCanvasDraw = true;
        }
        initShader();
        CanvasLayer canvasLayer3 = this.canvasData;
        if (canvasLayer3 != null) {
            setFrameRate(canvasLayer3.getFrameRate());
        }
        requestInvalidate();
    }

    public final void initWithRaw(Context context, int resourceId) {
        AbstractC6405j.m14278f(context, "context");
        String strLoadJSONFromRaw = loadJSONFromRaw(context, resourceId);
        if (strLoadJSONFromRaw != null) {
            parseCanvasData(strLoadJSONFromRaw);
        }
    }

    /* JADX INFO: renamed from: isCanvasDraw, reason: from getter */
    public final boolean getIsCanvasDraw() {
        return this.isCanvasDraw;
    }

    public final boolean isStopAnimation() {
        if (this.frameRate == 0) {
            return true;
        }
        return this.stopAnimation;
    }

    /* JADX INFO: renamed from: isUpdateRunnableWorking, reason: from getter */
    public final boolean getIsUpdateRunnableWorking() {
        return this.isUpdateRunnableWorking;
    }

    public final String loadJSONFromRaw(Context context, int resourceId) {
        AbstractC6405j.m14278f(context, "context");
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resourceId);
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
        } catch (Exception e2) {
            Log.e("AGSLShaderView", "Error loading JSON from raw resource: " + e2.getMessage());
            return null;
        }
    }

    public final void onAttachedToWindow() {
        this.stopAnimation = false;
        this.needInitDraw = true;
        long jNanoTime = System.nanoTime();
        this.lastFrameTimeNanos = jNanoTime;
        this.initFrameTimeNanos = jNanoTime;
        requestInvalidate();
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    public final void onDetachedFromWindow() {
        AbstractC0557q lifecycle;
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.mo1513b(this);
        }
        Runnable runnable = this.slowStopRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
    }

    public final void onLayout(boolean changed, int left, int top, int right, int bottom) {
        this.needInitDraw = true;
        this.readyDraw = true;
        requestInvalidate();
    }

    public final void onPause() {
    }

    public void onResetForNewCanvas() {
        this.paint = null;
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public void onResume(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
        startUpdateRunnable();
        onResume();
    }

    public void onShaderCreated() {
        this.paint = null;
    }

    public final void onSizeChanged(int w3, int h11, int oldw, int oldh) {
        this.needInitDraw = true;
        this.readyDraw = true;
        requestInvalidate();
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void parseCanvasData(String jsonString) {
        AbstractC6405j.m14278f(jsonString, "jsonString");
        try {
            initWithCanvasData((CanvasLayer) new C13107k().m22571d(jsonString, CanvasLayer.class));
        } catch (Exception e2) {
            Log.e("AGSLShaderView", "Error parsing direct canvas data: " + e2.getMessage());
        }
    }

    public final boolean requestInvalidate() {
        if (this.clearRenderEffect) {
            getView().setRenderEffect(null);
            getView().invalidate();
            return false;
        }
        if (this.stopAnimation || !canDrawCheck()) {
            return false;
        }
        if (this.frameRate == 0 && !this.needInitDraw) {
            return false;
        }
        long jNanoTime = System.nanoTime();
        long j11 = jNanoTime - this.lastFrameTimeNanos;
        if (this.needInitDraw || j11 >= this.frameIntervalNanos) {
            if (canDrawCheck()) {
                this.needInitDraw = false;
            }
            float f11 = (jNanoTime - this.initFrameTimeNanos) / 1.0E9f;
            if (this.isUpdateRunnableWorking) {
                updateITime(f11);
            }
            this.lastFrameTimeNanos = jNanoTime;
            this.readyDraw = true;
            getView().invalidate();
        }
        return true;
    }

    public final boolean resetDrawStatus() {
        this.needInitDraw = true;
        this.readyDraw = true;
        getView().invalidate();
        return true;
    }

    public final void setAutoStartAnimation(boolean z9) {
        this.autoStartAnimation = z9;
    }

    public final void setCanvasData(CanvasLayer canvasLayer) {
        this.canvasData = canvasLayer;
    }

    public final void setCanvasDraw(boolean z9) {
        this.isCanvasDraw = z9;
    }

    public final void setClearRenderEffect(boolean z9) {
        this.clearRenderEffect = z9;
    }

    public final void setFrameIntervalNanos(long j11) {
        this.frameIntervalNanos = j11;
    }

    public final void setFrameRate(long fps) {
        CanvasLayer canvasLayer = this.canvasData;
        if (canvasLayer != null) {
            this.frameRate = fps;
            this.frameIntervalNanos = 1000000000 / (fps == 0 ? 1L : fps);
            if (fps > 0) {
                initUpdateRunnable();
                if (canvasLayer.getNeedInitAnimation() && this.autoStartAnimation) {
                    startInitAnimation(canvasLayer.getInitAnimationDuration());
                }
                if (canvasLayer.getNeedStopAfterDelay()) {
                    Runnable runnable = new Runnable() { // from class: com.samsung.android.sesl.outerGlow.AGSLShaderBase$setFrameRate$1$1
                        @Override // java.lang.Runnable
                        public void run() {
                            CanvasLayer canvasData = this.this$0.getCanvasData();
                            if (canvasData != null) {
                                this.this$0.startSlowDownAnimation(canvasData.getStopAnimationDuration());
                            }
                        }
                    };
                    this.slowStopRunnable = runnable;
                    this.handler.postDelayed(runnable, canvasLayer.getStopAfterDelay());
                }
            } else {
                Runnable runnable2 = this.updateRunnable;
                if (runnable2 != null) {
                    Handler handler = this.handler;
                    AbstractC6405j.m14275c(runnable2);
                    handler.removeCallbacks(runnable2);
                }
                this.iStartAnimationProgress = 1.0f;
                this.iSlowdownAnimationProgress = 1.0f;
            }
        }
        requestInvalidate();
    }

    public final void setHasSlowdownAnimationUniform(Map<String, Boolean> map) {
        this.hasSlowdownAnimationUniform = map;
    }

    public final void setHasStartAnimationUniform(Map<String, Boolean> map) {
        this.hasStartAnimationUniform = map;
    }

    public final void setISlowdownAnimationProgress(float f11) {
        this.iSlowdownAnimationProgress = f11;
    }

    public final void setIStartAnimationProgress(float f11) {
        this.iStartAnimationProgress = f11;
    }

    public final void setITime(float f11) {
        this.iTime = f11;
    }

    public final void setInitFrameTimeNanos(long j11) {
        this.initFrameTimeNanos = j11;
    }

    public final void setLastFrameTimeNanos(long j11) {
        this.lastFrameTimeNanos = j11;
    }

    public final void setLastStopTime(float f11) {
        this.lastStopTime = f11;
    }

    public final void setLifecycleOwner(LifecycleOwner owner) {
        AbstractC0557q lifecycle;
        AbstractC6405j.m14278f(owner, "owner");
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.mo1513b(this);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().mo1512a(this);
    }

    public final void setNeedInitDraw(boolean z9) {
        this.needInitDraw = z9;
    }

    public final void setReadyDraw(boolean z9) {
        this.readyDraw = z9;
    }

    public final void setShaderList(List<LayerShaderPair> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.shaderList = list;
    }

    public final void setSlowStopRunnable(Runnable runnable) {
        this.slowStopRunnable = runnable;
    }

    public final void setStartValueAnimator(ValueAnimator valueAnimator) {
        this.startValueAnimator = valueAnimator;
    }

    public final void setStopAnimation(boolean z9) {
        this.stopAnimation = z9;
    }

    public final void setUpdateRunnable(Runnable runnable) {
        this.updateRunnable = runnable;
    }

    public final void setUpdateRunnableWorking(boolean z9) {
        this.isUpdateRunnableWorking = z9;
    }

    public final void startInitAnimation() {
        CanvasLayer canvasLayer = this.canvasData;
        if (canvasLayer != null) {
            startInitAnimation(canvasLayer.getInitAnimationDuration());
        }
    }

    public final void startSlowDownAnimation(long duration) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.addUpdateListener(new C3082a(this, 1));
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.outerGlow.AGSLShaderBase$startSlowDownAnimation$lambda$12$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.setStopAnimation(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void startUpdateRunnable() {
        this.initFrameTimeNanos = System.nanoTime() - ((long) (this.lastStopTime * 1.0E9f));
        Runnable runnable = this.updateRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.updateRunnable;
        if (runnable2 != null) {
            this.isUpdateRunnableWorking = true;
            this.handler.post(runnable2);
        }
    }

    public final void startWithClear() {
        this.clearRenderEffect = false;
        startUpdateRunnable();
    }

    public final void stopUpdateRunnable() {
        this.lastStopTime = this.iTime;
        this.lastFrameTimeNanos = System.nanoTime();
        this.isUpdateRunnableWorking = false;
        Runnable runnable = this.updateRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
    }

    public final void stopWithClear() {
        this.clearRenderEffect = true;
        stopUpdateRunnable();
        requestInvalidate();
    }

    public final void updateDynamicUniforms() {
        int i11 = 0;
        for (Object obj : this.shaderList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            LayerShaderPair layerShaderPair = (LayerShaderPair) obj;
            RuntimeShader shader = layerShaderPair.getShader();
            if (shader != null) {
                shader.setFloatUniform("iTime", this.iTime);
            }
            RuntimeShader shader2 = layerShaderPair.getShader();
            if (shader2 != null) {
                shader2.setFloatUniform("iResolution", getView().getWidth(), getView().getHeight());
            }
            i11 = i12;
        }
    }

    public final void updateITime(float iTime) {
        this.iTime = iTime;
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public void onPause(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
        stopUpdateRunnable();
        onPause();
    }

    public final void onResume() {
        this.stopAnimation = false;
        this.needInitDraw = true;
        requestInvalidate();
    }

    public final void startInitAnimation(long duration) {
        ValueAnimator valueAnimator = this.startValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        this.stopAnimation = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.addUpdateListener(new C3082a(this, 0));
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.outerGlow.AGSLShaderBase$startInitAnimation$lambda$9$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CanvasLayer canvasData = this.this$0.getCanvasData();
                if (canvasData == null || !canvasData.getNeedStopAfterInitAnimation()) {
                    return;
                }
                this.this$0.setStopAnimation(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfFloat.start();
        this.startValueAnimator = valueAnimatorOfFloat;
    }
}
