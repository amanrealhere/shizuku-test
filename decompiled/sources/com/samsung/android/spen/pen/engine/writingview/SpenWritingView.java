package com.samsung.android.spen.pen.engine.writingview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.GPPInterfaceKey;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.SpenSettingRemoverInfo;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.control.ICoreSpenControlObjectManager;
import com.samsung.android.spen.pen.control.SpenControlObjectManager;
import com.samsung.android.spen.pen.document.SpenObjectShape;
import com.samsung.android.spen.pen.document.SpenObjectStroke;
import com.samsung.android.spen.pen.engine.SpenColorPickerListener;
import com.samsung.android.spen.pen.engine.SpenConvertStrokeToShapeListener;
import com.samsung.android.spen.pen.engine.SpenRemoverListener;
import com.samsung.android.spen.pen.engine.SpenToastActionListener;
import com.samsung.android.spen.pen.engine.SpenTouchListener;
import com.samsung.android.spen.pen.engine.deltaZoom.SpenZoomListener;
import com.samsung.android.spen.pen.engine.writingview.document.SpenWritingDocument;
import com.samsung.android.spen.pen.text.SpenSoftInputListener;
import com.samsung.android.spen.pen.view.contextmenu.SpenContextMenuListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0016\u0018\u0000 Ë\u00012\u00020\u0001:\u0002Ë\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rB+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u000eB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0010B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0012\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010!\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\u0006\u0010#\u001a\u00020\u0019J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0007H\u0016J\u0006\u0010&\u001a\u00020\u0007J\u0010\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010)J(\u0010*\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005J(\u00100\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0005J0\u00100\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0007J\u000e\u00102\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u000e\u0010:\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u0010\u0010;\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010<J\u0010\u0010=\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010>J\u0010\u0010?\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010@J\u0010\u0010A\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010BJ\u0010\u0010C\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010DJ\u0010\u0010E\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010FJ\u0016\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0005J\u000e\u0010J\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u0005J\u000e\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0007J\u000e\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0007J\u000e\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u0005J\u000e\u0010R\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J&\u0010S\u001a\u00020\u00192\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020U2\u0006\u0010X\u001a\u00020UJ\u001e\u0010Y\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u0005J\u000e\u0010m\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005J\u000e\u0010n\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007J\u000e\u0010o\u001a\u00020\u00072\u0006\u0010p\u001a\u00020qJ\u000e\u0010r\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007J\u000e\u0010s\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u0007J\u001a\u0010s\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00072\n\u0010t\u001a\u00020u\"\u00020\u0007J\u000e\u0010v\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u000e\u0010w\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u0010\u0010x\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010yJ\u000f\u0010\u0086\u0001\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u0012\u0010\u0087\u0001\u001a\u00020\u00192\t\u0010\u001f\u001a\u0005\u0018\u00010\u0088\u0001J\u0013\u0010\u0089\u0001\u001a\u00020\u00072\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001J\u0010\u0010\u0090\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020UJ\u0010\u0010\u0092\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020UJ\"\u0010\u0093\u0001\u001a\u00020\u00192\u0007\u0010\u0091\u0001\u001a\u00020U2\u0007\u0010\u0094\u0001\u001a\u00020U2\u0007\u0010\u0095\u0001\u001a\u00020UJ0\u0010\u009f\u0001\u001a\u0004\u0018\u00010,2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u00052\u0007\u0010¤\u0001\u001a\u00020\u0005J.\u0010¥\u0001\u001a\u0004\u0018\u00010,2\n\u0010¦\u0001\u001a\u0005\u0018\u00010¡\u00012\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00052\u0007\u0010§\u0001\u001a\u00020\u0005J2\u0010¨\u0001\u001a\u0004\u0018\u00010,2\t\u0010©\u0001\u001a\u0004\u0018\u00010,2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u0005J2\u0010ª\u0001\u001a\u0004\u0018\u00010,2\t\u0010©\u0001\u001a\u0004\u0018\u00010,2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u0005J;\u0010«\u0001\u001a\u0004\u0018\u00010,2\t\u0010©\u0001\u001a\u0004\u0018\u00010,2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u00052\u0007\u0010¬\u0001\u001a\u00020\u0007J'\u0010\u00ad\u0001\u001a\u0004\u0018\u00010,2\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u0005J\"\u0010®\u0001\u001a\u00020\u00192\u000f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010°\u00012\b\u0010±\u0001\u001a\u00030²\u0001J\u0007\u0010³\u0001\u001a\u00020\u0007J1\u0010´\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u00052\u0007\u0010£\u0001\u001a\u00020\u00052\u0007\u0010¤\u0001\u001a\u00020\u0005J\u001b\u0010¶\u0001\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00072\n\u0010t\u001a\u00020u\"\u00020\u0007J\u0010\u0010·\u0001\u001a\u00020\u00192\u0007\u0010¸\u0001\u001a\u00020\u0005J\u0010\u0010¹\u0001\u001a\u00020\u00192\u0007\u0010º\u0001\u001a\u00020\u0005J'\u0010»\u0001\u001a\u00020\u00192\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020U2\u0006\u0010X\u001a\u00020UJ\u000f\u0010¼\u0001\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u0010\u0010½\u0001\u001a\u00020\u00192\u0007\u0010\u0091\u0001\u001a\u00020UJ\"\u0010¾\u0001\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u00052\u0007\u0010¿\u0001\u001a\u00020\u0005J\u0012\u0010À\u0001\u001a\u00020\u00192\u0007\u0010Á\u0001\u001a\u00020\u0007H\u0016J\u0013\u0010Â\u0001\u001a\u00020\u00072\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0016J\u0011\u0010Å\u0001\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010<J\u0013\u0010Æ\u0001\u001a\u00020\u00072\b\u0010Ç\u0001\u001a\u00030È\u0001H\u0002J\u0014\u0010É\u0001\u001a\u00020\u00192\t\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0013H\u0002R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R$\u00106\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010]\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\b^\u0010_R(\u0010a\u001a\u0004\u0018\u00010`2\b\u00105\u001a\u0004\u0018\u00010`8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0011\u0010f\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bg\u0010_R\u0011\u0010h\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bi\u0010_R(\u0010j\u001a\u0004\u0018\u00010`2\b\u00105\u001a\u0004\u0018\u00010`8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010c\"\u0004\bl\u0010eR(\u0010{\u001a\u0004\u0018\u00010z2\b\u00105\u001a\u0004\u0018\u00010z8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR/\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\t\u00105\u001a\u0005\u0018\u00010\u0080\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R'\u0010\u008c\u0001\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0001\u00107\"\u0005\b\u008d\u0001\u00109R'\u0010\u008e\u0001\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u00107\"\u0005\b\u008f\u0001\u00109R-\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00132\b\u00105\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0017\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006Ì\u0001"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/writingview/SpenWritingView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "drawingType", "", "isAsyncDrawing", "", "<init>", "(Landroid/content/Context;IZ)V", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;IIZ)V", "fallbackContentMatrix", "Landroid/graphics/Matrix;", "coreImpl", "Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "setBackgroundColor", "", WiggleAnimationConfig.KEY_COLORINT, "setOnTouchListener", "l", "Landroid/view/View$OnTouchListener;", "addOnLayoutChangeListener", "listener", "Landroid/view/View$OnLayoutChangeListener;", "removeOnLayoutChangeListener", "invalidate", ExtensionConst.VALUE_SCS_OP_CLOSE, "setFocusable", "focusable", "requestWritingViewFocus", "setDocument", "document", "Lcom/samsung/android/spen/pen/engine/writingview/document/SpenWritingDocument;", "setBackgroundBitmap", "bitmap", "Landroid/graphics/Bitmap;", "gravity", "tileModeX", "tileModeY", "setContentBackgroundBitmap", "includeInPage", "setContentBackgroundColor", "setHapticSoundEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "value", "isToolTipEnabled", "()Z", "setToolTipEnabled", "(Z)V", "setStrokeToShapeEnabled", "setPreTouchListener", "Lcom/samsung/android/spen/pen/engine/SpenTouchListener;", "setColorPickerListener", "Lcom/samsung/android/spen/pen/engine/SpenColorPickerListener;", "setRemoverListener", "Lcom/samsung/android/spen/pen/engine/SpenRemoverListener;", "setToastActionListener", "Lcom/samsung/android/spen/pen/engine/SpenToastActionListener;", "setZoomListener", "Lcom/samsung/android/spen/pen/engine/deltaZoom/SpenZoomListener;", "setContextMenuListener", "Lcom/samsung/android/spen/pen/view/contextmenu/SpenContextMenuListener;", "setToolTypeAction", "toolType", CommandContract.KEY_ACTION, "setSelectionType", "type", "setIntersectSelection", "intersect", "setDarkMode", "isDarkMode", "setHighlighterBlendThemeMode", "mode", "setHighlighterAdvancedBlendingEnabled", "setContentRect", "left", "", "top", "right", "bottom", "setStretchContentSize", "enable", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "zoomScale", "getZoomScale", "()F", "Landroid/graphics/PointF;", "delta", "getDelta", "()Landroid/graphics/PointF;", "setDelta", "(Landroid/graphics/PointF;)V", "minZoomScale", "getMinZoomScale", "maxZoomScale", "getMaxZoomScale", "pan", "getPan", "setPan", "getToolTypeAction", "setFrontBufferRenderingEnabled", "setFrontBufferRenderingCaptureWindow", "window", "Landroid/view/Window;", "setInputMethodServiceInkWindowMode", "setPredictionEnabled", "force", "", "setLongPressEnabled", "setHoldLongPressEnabled", "setSoftInputListener", "Lcom/samsung/android/spen/pen/text/SpenSoftInputListener;", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "penSettingInfo", "getPenSettingInfo", "()Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "setPenSettingInfo", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo;)V", "Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "removerSettingInfo", "getRemoverSettingInfo", "()Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "setRemoverSettingInfo", "(Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;)V", "setEdgeEffectEnabled", "setConvertStrokeToShapeListener", "Lcom/samsung/android/spen/pen/engine/SpenConvertStrokeToShapeListener;", "convertStrokeToShape", "stroke", "Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "isZoomable", "setZoomable", "isScrollable", "setScrollable", "setMaxZoomScale", WiggleAnimationConfig.KEY_SCALE, "setMinZoomScale", "setZoomScale", "pivotX", "pivotY", "contentMatrix", "getContentMatrix", "()Landroid/graphics/Matrix;", "setContentMatrix", "(Landroid/graphics/Matrix;)V", "controlObjectManager", "Lcom/samsung/android/spen/pen/control/SpenControlObjectManager;", "getControlObjectManager", "()Lcom/samsung/android/spen/pen/control/SpenControlObjectManager;", "captureView", "src", "Landroid/graphics/Rect;", "dstWidth", "dstHeight", GPPInterfaceKey.JSON_KEY_OPTION, "captureContent", ImageConst.KEY_RECT, "captureType", "captureContentWithStrokeMask", "backgroundBitmap", "captureOriginalContentWithStrokeMask", "captureObject", "isHighlighter", "captureMosaicMask", "appendDoodleObject", "strokes", "", "shape", "Lcom/samsung/android/spen/pen/document/SpenObjectShape;", "startReplay", "captureViewWithRawData", "", "setUnbufferedDispatchEnabled", "setColorTheme", "theme", "onTrimMemory", "level", "setMargin", "setHoverScrollEnabled", "setContentScale", "setContentTransparentBackgroundImage", "tileMode", "onWindowFocusChanged", "hasWindowFocus", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setTouchListener", "shouldFallbackContentMatrix", "throwable", "", "applyFallbackContentMatrix", "matrix", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenWritingView extends FrameLayout {
    public static final int BITMAP_GRAVITY_BOTTOM = 9;
    public static final int BITMAP_GRAVITY_CENTER = 6;
    public static final int BITMAP_GRAVITY_FIT = 0;
    public static final int BITMAP_GRAVITY_LEFT = 5;
    public static final int BITMAP_GRAVITY_LEFT_BOTTOM = 8;
    public static final int BITMAP_GRAVITY_LEFT_TOP = 2;
    public static final int BITMAP_GRAVITY_RIGHT = 7;
    public static final int BITMAP_GRAVITY_RIGHT_BOTTOM = 10;
    public static final int BITMAP_GRAVITY_RIGHT_TOP = 4;
    public static final int BITMAP_GRAVITY_STRETCH = 1;
    public static final int BITMAP_GRAVITY_TOP = 3;
    public static final int BITMAP_TILEMODE_CLAMP = 1;
    public static final int BITMAP_TILEMODE_DISABLE = 0;
    public static final int BITMAP_TILEMODE_MIRROR = 3;
    public static final int BITMAP_TILEMODE_REPEAT = 2;
    public static final int CAPTURE_ALL = 285212689;
    public static final int CAPTURE_BACKGROUND = 16777216;
    public static final int CAPTURE_CONTENT_BACKGROUND = 268435456;
    public static final int CAPTURE_FOREGROUND_ALL = 17;
    public static final int DRAWING_TYPE_NOCACHE_VECTOR = 2;
    public static final int DRAWING_TYPE_RASTER = 0;
    public static final int DRAWING_TYPE_RASTER_WITH_BACKGROUND = 3;
    public static final int DRAWING_TYPE_VECTOR = 1;
    public static final int HIGHLIGHTER_BLEND_THEME_DOCUMENT = 0;
    public static final int HIGHLIGHTER_BLEND_THEME_SYSTEM_UI = 1;
    private static final String TAG = "SpenWritingView";
    private final ICoreSpenWritingView coreImpl;
    private Matrix fallbackContentMatrix;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context, int i11, boolean z9) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenWritingView iCoreSpenWritingViewCreateSpenWritingView = SpenLoader.INSTANCE.createSpenWritingView(context, i11, z9);
        iCoreSpenWritingViewCreateSpenWritingView = iCoreSpenWritingViewCreateSpenWritingView == null ? new UnavailableSpenWritingView(context) : iCoreSpenWritingViewCreateSpenWritingView;
        this.coreImpl = iCoreSpenWritingViewCreateSpenWritingView;
        addView(iCoreSpenWritingViewCreateSpenWritingView.getEmptyView(), new FrameLayout.LayoutParams(-1, -1));
    }

    private final void applyFallbackContentMatrix(Matrix matrix) {
        View view = this.coreImpl.getEmptyView();
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        if (matrix == null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            return;
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        view.setScaleX(fArr[0]);
        view.setScaleY(fArr[4]);
        view.setTranslationX(fArr[2]);
        view.setTranslationY(fArr[5]);
    }

    private final boolean shouldFallbackContentMatrix(Throwable throwable) {
        while (throwable != null) {
            if ((throwable instanceof UnsatisfiedLinkError) || (throwable instanceof NoSuchMethodError) || (throwable instanceof AbstractMethodError)) {
                return true;
            }
            throwable = throwable.getCause();
        }
        return false;
    }

    @Override // android.view.View
    public void addOnLayoutChangeListener(View.OnLayoutChangeListener listener) {
        this.coreImpl.getEmptyView().addOnLayoutChangeListener(listener);
    }

    public final void appendDoodleObject(List<SpenObjectStroke> strokes, SpenObjectShape shape) {
        AbstractC6405j.m14278f(strokes, "strokes");
        AbstractC6405j.m14278f(shape, "shape");
        ICoreSpenWritingView iCoreSpenWritingView = this.coreImpl;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(strokes, 10));
        Iterator<T> it = strokes.iterator();
        while (it.hasNext()) {
            arrayList.add(((SpenObjectStroke) it.next()).getCoreStroke());
        }
        iCoreSpenWritingView.appendDoodleObject(arrayList, shape.getCoreShape());
    }

    public final Bitmap captureContent(Rect rect, int width, int height, int captureType) {
        return this.coreImpl.captureContent(rect, width, height, captureType);
    }

    public final Bitmap captureContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight) {
        return this.coreImpl.captureContentWithStrokeMask(backgroundBitmap, src, dstWidth, dstHeight);
    }

    public final Bitmap captureMosaicMask(Rect src, int dstWidth, int dstHeight) {
        return this.coreImpl.captureMosaicMask(src, dstWidth, dstHeight);
    }

    public final Bitmap captureObject(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight, boolean isHighlighter) {
        return this.coreImpl.captureObject(backgroundBitmap, src, dstWidth, dstHeight, isHighlighter);
    }

    public final Bitmap captureOriginalContentWithStrokeMask(Bitmap backgroundBitmap, Rect src, int dstWidth, int dstHeight) {
        return this.coreImpl.captureOriginalContentWithStrokeMask(backgroundBitmap, src, dstWidth, dstHeight);
    }

    public final Bitmap captureView(Rect src, int dstWidth, int dstHeight, int option) {
        return this.coreImpl.captureView(src, dstWidth, dstHeight, option);
    }

    public final byte[] captureViewWithRawData(Rect src, int dstWidth, int dstHeight, int option) {
        return this.coreImpl.captureViewWithRawData(src, dstWidth, dstHeight, option);
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final boolean convertStrokeToShape(SpenObjectStroke stroke) {
        return this.coreImpl.convertStrokeToShape(stroke != null ? stroke.getCoreStroke() : null);
    }

    public final Matrix getContentMatrix() {
        try {
            return this.coreImpl.getContentMatrix();
        } catch (Throwable th2) {
            if (!shouldFallbackContentMatrix(th2)) {
                throw th2;
            }
            Matrix matrix = this.fallbackContentMatrix;
            if (matrix != null) {
                return new Matrix(matrix);
            }
            return null;
        }
    }

    public final SpenControlObjectManager getControlObjectManager() {
        ICoreSpenControlObjectManager controlObjectManager = this.coreImpl.getControlObjectManager();
        if (controlObjectManager != null) {
            return new SpenControlObjectManager(controlObjectManager);
        }
        return null;
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenWritingView getCoreImpl() {
        return this.coreImpl;
    }

    public final PointF getDelta() {
        return this.coreImpl.getDelta();
    }

    public final float getMaxZoomScale() {
        return this.coreImpl.getMaxZoomScale();
    }

    public final float getMinZoomScale() {
        return this.coreImpl.getMinZoomScale();
    }

    public final PointF getPan() {
        return this.coreImpl.getPan();
    }

    public final SpenSettingPenInfo getPenSettingInfo() {
        ICoreSpenSettingPenInfo penSettingInfo = this.coreImpl.getPenSettingInfo();
        if (penSettingInfo != null) {
            return penSettingInfo instanceof ICoreSpenSettingUIPenInfo ? new SpenSettingUIPenInfo((ICoreSpenSettingUIPenInfo) penSettingInfo) : new SpenSettingPenInfo(penSettingInfo);
        }
        return null;
    }

    public final SpenSettingRemoverInfo getRemoverSettingInfo() {
        ICoreSpenSettingRemoverInfo removerSettingInfo = this.coreImpl.getRemoverSettingInfo();
        if (removerSettingInfo != null) {
            return new SpenSettingRemoverInfo(removerSettingInfo);
        }
        return null;
    }

    public final int getToolTypeAction(int toolType) {
        return this.coreImpl.getToolTypeAction(toolType);
    }

    public final float getZoomScale() {
        return this.coreImpl.getZoomScale();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.coreImpl.getEmptyView().invalidate();
    }

    public final boolean isScrollable() {
        return this.coreImpl.getIsScrollable();
    }

    public final boolean isToolTipEnabled() {
        return this.coreImpl.getIsToolTipEnabled();
    }

    public final boolean isZoomable() {
        return this.coreImpl.getIsZoomable();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        return this.coreImpl.onTouchEvent(event);
    }

    public final void onTrimMemory(int level) {
        this.coreImpl.onTrimMemory(level);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        this.coreImpl.getEmptyView().onWindowFocusChanged(hasWindowFocus);
    }

    @Override // android.view.View
    public void removeOnLayoutChangeListener(View.OnLayoutChangeListener listener) {
        this.coreImpl.getEmptyView().removeOnLayoutChangeListener(listener);
    }

    public final boolean requestWritingViewFocus() {
        return this.coreImpl.requestFocus() || this.coreImpl.getEmptyView().requestFocus();
    }

    public final void setBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY) {
        this.coreImpl.setBackgroundBitmap(bitmap, gravity, tileModeX, tileModeY);
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        super.setBackgroundColor(color);
        this.coreImpl.getEmptyView().setBackgroundColor(color);
    }

    public final void setColorPickerListener(SpenColorPickerListener listener) {
        this.coreImpl.setColorPickerListener(listener);
    }

    public final void setColorTheme(int theme) {
        this.coreImpl.setColorTheme(theme);
    }

    public final void setContentBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY) {
        this.coreImpl.setContentBackgroundBitmap(bitmap, gravity, tileModeX, tileModeY, false);
    }

    public final void setContentBackgroundColor(int color) {
        this.coreImpl.setContentBackgroundColor(color);
    }

    public final void setContentMatrix(Matrix matrix) {
        try {
            this.coreImpl.setContentMatrix(matrix);
            this.fallbackContentMatrix = matrix != null ? new Matrix(matrix) : null;
            applyFallbackContentMatrix(null);
        } catch (Throwable th2) {
            if (!shouldFallbackContentMatrix(th2)) {
                throw th2;
            }
            this.fallbackContentMatrix = matrix != null ? new Matrix(matrix) : null;
            applyFallbackContentMatrix(matrix);
            Log.w(TAG, "Falling back to view transform for contentMatrix", th2);
        }
    }

    public final void setContentRect(float left, float top, float right, float bottom) {
        this.coreImpl.setContentRect(left, top, right, bottom);
    }

    public final void setContentScale(float scale) {
        this.coreImpl.setContentScale(scale);
    }

    public final void setContentTransparentBackgroundImage(Bitmap bitmap, int gravity, int tileMode) {
        this.coreImpl.setContentTransparentBackgroundImage(bitmap, gravity, tileMode);
    }

    public final void setContextMenuListener(SpenContextMenuListener listener) {
        this.coreImpl.setContextMenuListener(listener);
    }

    public final void setConvertStrokeToShapeListener(SpenConvertStrokeToShapeListener listener) {
        this.coreImpl.setConvertStrokeToShapeListener(listener);
    }

    public final void setDarkMode(boolean isDarkMode) {
        this.coreImpl.setDarkMode(isDarkMode);
    }

    public final void setDelta(PointF pointF) {
        this.coreImpl.setDelta(pointF);
    }

    public final boolean setDocument(SpenWritingDocument document) {
        return this.coreImpl.setDocument(document != null ? document.getCoreImpl() : null);
    }

    public final void setEdgeEffectEnabled(boolean enabled) {
        this.coreImpl.setEdgeEffectEnabled(enabled);
    }

    @Override // android.view.View
    public void setFocusable(boolean focusable) {
        super.setFocusable(focusable);
        this.coreImpl.setFocusable(focusable);
        this.coreImpl.getEmptyView().setFocusable(focusable);
    }

    public final boolean setFrontBufferRenderingCaptureWindow(Window window) {
        AbstractC6405j.m14278f(window, "window");
        return this.coreImpl.setFrontBufferRenderingCaptureWindow(window);
    }

    public final boolean setFrontBufferRenderingEnabled(boolean enabled) {
        return this.coreImpl.setFrontBufferRenderingEnabled(enabled);
    }

    public final void setHapticSoundEnabled(boolean enabled) {
        this.coreImpl.setHapticSoundEnabled(enabled);
    }

    public final void setHighlighterAdvancedBlendingEnabled(boolean enabled) {
        this.coreImpl.setHighlighterAdvancedBlendingEnabled(enabled);
    }

    public final void setHighlighterBlendThemeMode(int mode) {
        this.coreImpl.setHighlighterBlendThemeMode(mode);
    }

    public final void setHoldLongPressEnabled(boolean enabled) {
        this.coreImpl.setHoldLongPressEnabled(enabled);
    }

    public final void setHoverScrollEnabled(boolean enabled) {
        this.coreImpl.setHoverScrollEnabled(enabled);
    }

    public final boolean setInputMethodServiceInkWindowMode(boolean enabled) {
        return this.coreImpl.setInputMethodServiceInkWindowMode(enabled);
    }

    public final void setIntersectSelection(boolean intersect) {
        this.coreImpl.setIntersectSelection(intersect);
    }

    public final void setLongPressEnabled(boolean enabled) {
        this.coreImpl.setLongPressEnabled(enabled);
    }

    public final void setMargin(float left, float top, float right, float bottom) {
        this.coreImpl.setMargin(left, top, right, bottom);
    }

    public final boolean setMaxZoomScale(float scale) {
        return this.coreImpl.setMaxZoomScale(scale);
    }

    public final boolean setMinZoomScale(float scale) {
        return this.coreImpl.setMinZoomScale(scale);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l11) {
        this.coreImpl.getEmptyView().setOnTouchListener(l11);
    }

    public final void setPan(PointF pointF) {
        this.coreImpl.setPan(pointF);
    }

    public final void setPenSettingInfo(SpenSettingPenInfo spenSettingPenInfo) {
        ICoreSpenSettingPenInfo iCoreSpenSettingPenInfoEnsureCoreImpl$SPenApi_release;
        ICoreSpenWritingView iCoreSpenWritingView = this.coreImpl;
        if (spenSettingPenInfo instanceof SpenSettingUIPenInfo) {
            iCoreSpenSettingPenInfoEnsureCoreImpl$SPenApi_release = ((SpenSettingUIPenInfo) spenSettingPenInfo).ensureUiCoreImpl$SPenApi_release();
        } else {
            iCoreSpenSettingPenInfoEnsureCoreImpl$SPenApi_release = spenSettingPenInfo == null ? null : spenSettingPenInfo.ensureCoreImpl$SPenApi_release();
        }
        iCoreSpenWritingView.setPenSettingInfo(iCoreSpenSettingPenInfoEnsureCoreImpl$SPenApi_release);
    }

    public final void setPreTouchListener(SpenTouchListener listener) {
        this.coreImpl.setPreTouchListener(listener);
    }

    public final void setPredictionEnabled(boolean enable) {
        this.coreImpl.setPredictionEnabled(enable);
    }

    public final void setRemoverListener(SpenRemoverListener listener) {
        this.coreImpl.setRemoverListener(listener);
    }

    public final void setRemoverSettingInfo(SpenSettingRemoverInfo spenSettingRemoverInfo) {
        this.coreImpl.setRemoverSettingInfo(spenSettingRemoverInfo != null ? spenSettingRemoverInfo.ensureCoreImpl$SPenApi_release() : null);
    }

    public final void setScrollable(boolean z9) {
        this.coreImpl.setScrollable(z9);
    }

    public final void setSelectionType(int type) {
        this.coreImpl.setSelectionType(type);
    }

    public final void setSoftInputListener(SpenSoftInputListener listener) {
        this.coreImpl.setSoftInputListener(listener);
    }

    public final void setStretchContentSize(boolean enable, int width, int height) {
        this.coreImpl.setStretchContentSize(enable, width, height);
    }

    public final void setStrokeToShapeEnabled(boolean enabled) {
        this.coreImpl.setStrokeToShapeEnabled(enabled);
    }

    public final void setToastActionListener(SpenToastActionListener listener) {
        this.coreImpl.setToastActionListener(listener);
    }

    public final void setToolTipEnabled(boolean z9) {
        this.coreImpl.setToolTipEnabled(z9);
    }

    public final void setToolTypeAction(int toolType, int action) {
        this.coreImpl.setToolTypeAction(toolType, action);
    }

    public final void setTouchListener(SpenTouchListener listener) {
        this.coreImpl.setTouchListener(listener);
    }

    public final void setUnbufferedDispatchEnabled(boolean enable, boolean... force) {
        AbstractC6405j.m14278f(force, "force");
        ICoreSpenWritingView iCoreSpenWritingView = this.coreImpl;
        Boolean boolValueOf = force.length == 0 ? null : Boolean.valueOf(force[0]);
        iCoreSpenWritingView.setUnbufferedDispatchEnabled(enable, boolValueOf != null ? boolValueOf.booleanValue() : false);
    }

    public final void setZoomListener(SpenZoomListener listener) {
        this.coreImpl.setZoomListener(listener);
    }

    public final void setZoomScale(float scale, float pivotX, float pivotY) {
        this.coreImpl.setZoomScale(scale, pivotX, pivotY);
    }

    public final void setZoomable(boolean z9) {
        this.coreImpl.setZoomable(z9);
    }

    public final boolean startReplay() {
        return this.coreImpl.startReplay();
    }

    public final void setContentBackgroundBitmap(Bitmap bitmap, int gravity, int tileModeX, int tileModeY, boolean includeInPage) {
        this.coreImpl.setContentBackgroundBitmap(bitmap, gravity, tileModeX, tileModeY, includeInPage);
    }

    public final void setPredictionEnabled(boolean enable, boolean... force) {
        AbstractC6405j.m14278f(force, "force");
        ICoreSpenWritingView iCoreSpenWritingView = this.coreImpl;
        Boolean boolValueOf = force.length == 0 ? null : Boolean.valueOf(force[0]);
        iCoreSpenWritingView.setPredictionEnabled(enable, boolValueOf != null ? boolValueOf.booleanValue() : false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context) {
        this(context, 0, false);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context, AttributeSet attributeSet) {
        this(context, 0, false);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context, AttributeSet attributeSet, int i11, boolean z9) {
        this(context, i11, z9);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context, AttributeSet attributeSet, int i11) {
        this(context, 0, false);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenWritingView(Context context, AttributeSet attributeSet, int i11, int i12, boolean z9) {
        this(context, i12, z9);
        AbstractC6405j.m14278f(context, "context");
    }
}
