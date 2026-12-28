package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.ContextThemeWrapper;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.widget.C0332s;
import bh.ViewOnClickListenerC1132b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.SemMultiWindowManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.FloatingOnAttachStateChangeListener;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.OverflowPanel;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.OverflowPanelViewHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.PopupAnimationHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.PopupMenuHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.ViewUtils;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.reflect.ReflectionContainer;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.reflect.ViewTreeObserverInternalInsetsInfoReflection;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.reflect.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p012ab.ViewOnTouchListenerC0203o;
import p276l3.AbstractC6559k;
import p464u.C9949m;
import p566xx.AbstractC12166p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0002ú\u0001\b\u0000\u0018\u0000 \u0090\u00022\u00020\u0001:\u0002\u0090\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\fJ-\u0010\u001a\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b \u0010!J+\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010\u001dJ)\u0010*\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020\r¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b/\u0010\u0010J\u0017\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u001b\u00107\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J/\u0010=\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010@J\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\u001dJ\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\u001dJ\u0017\u0010D\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0018H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\bH\u0010@J\u0017\u0010I\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\bK\u0010JJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0018H\u0002¢\u0006\u0004\bL\u0010@J\u000f\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010\u001dJ\u000f\u0010N\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010\u001dJ\u000f\u0010O\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010\u001dJ\u000f\u0010P\u001a\u00020\nH\u0002¢\u0006\u0004\bP\u0010\u001dJ\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\bH\u0002¢\u0006\u0004\bR\u0010\fJ\u000f\u0010S\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010\u001dJ\u000f\u0010T\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010\u001dJ\u0017\u0010U\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\nH\u0002¢\u0006\u0004\bW\u0010\u001dJ\u000f\u0010X\u001a\u00020\nH\u0002¢\u0006\u0004\bX\u0010\u001dJ\u000f\u0010Y\u001a\u00020\rH\u0002¢\u0006\u0004\bY\u0010ZJ\u001d\u0010[\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001404H\u0002¢\u0006\u0004\b[\u00108J\u000f\u0010\\\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010\u001dJ\u000f\u0010]\u001a\u00020\nH\u0002¢\u0006\u0004\b]\u0010\u001dJ\u0017\u0010_\u001a\u00020\b2\u0006\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b_\u0010VJ\u000f\u0010`\u001a\u00020\nH\u0002¢\u0006\u0004\b`\u0010\u001dJ\u000f\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\bH\u0002¢\u0006\u0004\bm\u0010nJ\u001f\u0010r\u001a\u00020\r2\u0006\u0010p\u001a\u00020o2\u0006\u0010q\u001a\u00020oH\u0002¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\n2\u0006\u0010p\u001a\u00020\b2\u0006\u0010q\u001a\u00020\bH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\bH\u0002¢\u0006\u0004\bv\u0010nJ\u000f\u0010w\u001a\u00020\nH\u0002¢\u0006\u0004\bw\u0010\u001dJ\u000f\u0010x\u001a\u00020\nH\u0002¢\u0006\u0004\bx\u0010\u001dJ\u000f\u0010y\u001a\u00020\nH\u0002¢\u0006\u0004\by\u0010\u001dJ\u0017\u0010|\u001a\u00020\n2\u0006\u0010{\u001a\u00020zH\u0002¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020\nH\u0002¢\u0006\u0004\b~\u0010\u001dJ\u000f\u0010\u007f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u007f\u0010nJ\u0011\u0010\u0080\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0080\u0001\u0010nJ\u001a\u0010\u0081\u0001\u001a\u00020a2\u0006\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0083\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u001dJ\u001b\u0010\u0089\u0001\u001a\u00020\u00022\u0007\u0010\u0088\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u008b\u0001R\u0015\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u008c\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010\u0095\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0096\u0001R\u0017\u0010\u0098\u0001\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0099\u0001R\u0017\u0010\u009b\u0001\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0017\u0010\u009d\u0001\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010¡\u0001R\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010¦\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010«\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010°\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¶\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R'\u0010¸\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0005\b¸\u0001\u0010Z\"\u0005\bº\u0001\u0010\u0010R'\u0010»\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b»\u0001\u0010¹\u0001\u001a\u0005\b»\u0001\u0010Z\"\u0005\b¼\u0001\u0010\u0010R'\u0010½\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b½\u0001\u0010¹\u0001\u001a\u0005\b½\u0001\u0010Z\"\u0005\b¾\u0001\u0010\u0010R\u0019\u0010¿\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010¹\u0001R\u0019\u0010À\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0096\u0001R\u0019\u0010Á\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010\u0096\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0017\u0010Ä\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0096\u0001R\u0018\u0010Æ\u0001\u001a\u00030Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R(\u0010È\u0001\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÈ\u0001\u0010¹\u0001\u001a\u0005\bÈ\u0001\u0010ZR\u0019\u0010É\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010¹\u0001RH\u0010Ë\u0001\u001a!\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010Ê\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R\u001b\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010®\u0001R\u0019\u0010Ò\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010¹\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010®\u0001R\u0017\u0010Ô\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010®\u0001R\u001d\u0010Ö\u0001\u001a\u00030Õ\u00018\u0006¢\u0006\u0010\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R,\u0010Ú\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010×\u0001\u001a\u0006\bÛ\u0001\u0010Ù\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u001c\u0010Þ\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010×\u0001R\u0019\u0010ß\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010¹\u0001R\u0019\u0010à\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010¹\u0001R\u0017\u0010á\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010®\u0001R\u0019\u0010â\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010\u0096\u0001R\u0019\u0010ã\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010¹\u0001R\u0019\u0010ä\u0001\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010\u008b\u0001R\u0019\u0010å\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010¹\u0001R\u0018\u0010æ\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010¡\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010ê\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010é\u0001R\u0017\u0010ë\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010\u0096\u0001R\u0017\u0010ì\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010\u0096\u0001R\u0017\u0010í\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010\u0096\u0001R\u0017\u0010î\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010\u0096\u0001R\u001f\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0019\u0010ñ\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0019\u0010ó\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ò\u0001R\u0019\u0010ô\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ò\u0001R\u0019\u0010õ\u0001\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ò\u0001R\u0019\u0010ö\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010\u0096\u0001R\u0019\u0010÷\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010\u0096\u0001R\u0017\u0010ø\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010\u0096\u0001R\u0019\u0010ù\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010¹\u0001R\u001a\u0010û\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0017\u0010ý\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010®\u0001R\u0018\u0010þ\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010´\u0001R\u0018\u0010ÿ\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010±\u0001R\u0018\u0010\u0080\u0002\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010±\u0001R\u0019\u0010\u0081\u0002\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010¹\u0001R\u0018\u0010\u0083\u0002\u001a\u00030\u0082\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0013\u0010\u0088\u0002\u001a\u00020\r8F¢\u0006\u0007\u001a\u0005\b\u0088\u0002\u0010ZR\u0013\u0010\u0089\u0002\u001a\u00020\r8F¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010ZR\u0016\u0010\u008a\u0002\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0002\u0010ZR\u0016\u0010\u008c\u0002\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010nR\u0016\u0010\u008d\u0002\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0002\u0010ZR\u0018\u0010{\u001a\u0004\u0018\u00010z8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002¨\u0006\u0091\u0002"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "", "Landroid/content/Context;", "ctx", "Landroid/view/View;", "parent", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "", WiggleAnimationConfig.KEY_COLORINT, "", "setMenuTitleColor", "(I)V", "", "value", "setWidthChanged", "(Z)V", IParameterKey.SRC_WIDTH, "setSuggestedWidth", "", "Landroid/view/MenuItem;", "menuItemList", "Landroid/view/MenuItem$OnMenuItemClickListener;", "menuItemClickListener", "Landroid/graphics/Rect;", "contentRect", "show", "(Ljava/util/List;Landroid/view/MenuItem$OnMenuItemClickListener;Landroid/graphics/Rect;)V", "dismiss", "()V", "hide", "clickListener", "setOnMenuItemClickListener", "(Landroid/view/MenuItem$OnMenuItemClickListener;)V", "menuItems", "toolbarWidth", "layoutMainPanelItems", "(Ljava/util/List;I)Ljava/util/List;", "onDetachFromWindow", "context", "menuItem", "showIcon", "createMenuItemButton", "(Landroid/content/Context;Landroid/view/MenuItem;Z)Landroid/view/View;", "menuItemButton", "updateMenuItemButton", "(Landroid/view/View;Landroid/view/MenuItem;Z)V", "setFlexMode", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionListener;", "listener", "setToolbarActionListener", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionListener;)V", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "list", "setToolbarMenuItem", "(Ljava/util/List;)V", "Landroid/view/MotionEvent;", "event", "onTouchOnWindow", "(Landroid/view/MotionEvent;)V", "layoutMenuItems", "(Ljava/util/List;Landroid/view/MenuItem$OnMenuItemClickListener;I)V", "contentRectOnScreen", "(Landroid/graphics/Rect;)V", "setTouchableSurfaceInsetsComputer", "notifyToolbarPositionChanged", "toolbarRectOnWindow", "isToolbarBelowContent", "(Landroid/graphics/Rect;)Z", "buildViewPortOnWindow", "()Landroid/graphics/Rect;", "updateCoordinates", "refreshXCoordinates", "(Landroid/graphics/Rect;)I", "refreshYCoordinates", "refreshCoordinatesAndOverflowDirection", "cancelOverflowAnimations", "openOverflow", "closeOverflow", "setPanelsStatesAtRestingPosition", "suggestedHeight", "updateOverflowHeight", "updatePopupSize", "refreshViewPort", "getAdjustedToolbarWidth", "(I)I", "setZeroTouchableSurface", "setContentAreaAsTouchableSurface", "hasOverflow", "()Z", "layoutOverflowPanelItems", "preparePopupContent", "clearPanels", "maxItemSize", "calculateOverflowHeight", "maybeComputeTransitionDurationScale", "Landroid/view/ViewGroup;", "createMainPanel", "()Landroid/view/ViewGroup;", "Landroid/widget/ImageButton;", "createOverflowButton", "()Landroid/widget/ImageButton;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanel;", "createOverflowPanel", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanel;", "Landroid/view/animation/Animation$AnimationListener;", "createOverflowAnimationListener", "()Landroid/view/animation/Animation$AnimationListener;", "getViewPortVisibleHeight", "()I", "", "x", "y", "isInsideOfViewPortRect", "(FF)Z", "calculateCoords", "(II)V", "isNeedToChangeDirection", "shiftPopup", "changeOverflowPanelAdapterOrder", "createDividers", "Landroid/view/DisplayCutout;", "displayCutout", "setCutoutMarginValue", "(Landroid/view/DisplayCutout;)V", "recalCoordsOnWindowX", "getVisiblePanelWidth", "getWindowLeftOnScreen", "createContentContainer", "(Landroid/content/Context;)Landroid/view/ViewGroup;", "content", "Landroid/widget/PopupWindow;", "createPopupWindow", "(Landroid/view/ViewGroup;)Landroid/widget/PopupWindow;", "requestAccessibilityFocusForFirstAction", "originalContext", "applyDefaultTheme", "(Landroid/content/Context;)Landroid/content/Context;", "Landroid/view/View;", "Landroid/content/Context;", "popupWindow", "Landroid/widget/PopupWindow;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupAnimationHelper;", "animationHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupAnimationHelper;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupMenuHelper;", "menuHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupMenuHelper;", "marginHorizontal", "I", "marginVertical", "contentContainer", "Landroid/view/ViewGroup;", "mainPanel", "overflowPanel", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanel;", "overflowButton", "Landroid/widget/ImageButton;", "Landroid/graphics/drawable/Drawable;", "arrow", "Landroid/graphics/drawable/Drawable;", "overflow", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "toArrow", "Landroid/graphics/drawable/AnimatedVectorDrawable;", "toOverflow", "Lcom/samsung/android/app/SemMultiWindowManager;", "multiWindowManager", "Lcom/samsung/android/app/SemMultiWindowManager;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanelViewHelper;", "overflowPanelViewHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanelViewHelper;", "viewPortOnScreen", "Landroid/graphics/Rect;", "Landroid/graphics/Point;", "coordsOnWindow", "Landroid/graphics/Point;", "", "tempCoords", "[I", "Landroid/graphics/Region;", "touchableRegion", "Landroid/graphics/Region;", "isMovingStarted", "Z", "setMovingStarted", "isDiscardTouch", "setDiscardTouch", "isScrolling", "setScrolling", "isFlexMode", "cutoutLeftMargin", "cutoutRightMargin", "menuTitleColor", "Ljava/lang/Integer;", "lineHeight", "Ljava/lang/Runnable;", "preparePopupContentRtlHelper", "Ljava/lang/Runnable;", "isDismissed", "isHidden", "Lkotlin/Function3;", "toolbarPositionListener", "Lkotlin/jvm/functions/Function3;", "getToolbarPositionListener", "()Lkotlin/jvm/functions/Function3;", "setToolbarPositionListener", "(Lkotlin/jvm/functions/Function3;)V", "lastNotifiedToolbarRect", "lastNotifiedToolbarBelowContent", "lastNotifiedViewPort", "lastContentRectOnScreen", "Landroid/util/Size;", "overflowButtonSize", "Landroid/util/Size;", "getOverflowButtonSize", "()Landroid/util/Size;", "overflowPanelSize", "getOverflowPanelSize", "setOverflowPanelSize", "(Landroid/util/Size;)V", "mainPanelSize", "openOverflowUpwards", "isOverflowOpen", "previousContentRect", "suggestedWidth", "widthChanged", "parentRoot", "isClosedOpposites", "arrowSem", "Landroid/widget/ImageView;", "dividerVertical", "Landroid/widget/ImageView;", "dividerHorizontal", "menuFirstLastSidePadding", "menuSidePadding", "popupTopMargin", "popupVerticalOffset", "overflowMenuItems", "Ljava/util/List;", "lastTouchDownX", "F", "lastTouchDownY", "prevTouchX", "prevTouchY", "deltaX", "deltaY", "touchSlop", "isMovingFirstTime", "com/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup$accessDelegate$1", "accessDelegate", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup$accessDelegate$1;", "toolbarVisibleRect", "toolbarHiddenArea", "movedPos", "originalPos", "moved", "Landroid/view/View$OnAttachStateChangeListener;", "onAnchorRootDetachedListener", "Landroid/view/View$OnAttachStateChangeListener;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/reflect/ViewTreeObserverOnComputeInternalInsetsListenerReflection;", "insetsComputer", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/reflect/ViewTreeObserverOnComputeInternalInsetsListenerReflection;", "isShowing", "isOverflowAnimating", "isInRtlMode", "getOverflowWidth", "overflowWidth", "isCutoutMarginSet", "getDisplayCutout", "()Landroid/view/DisplayCutout;", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCapturePopup {
    private static final int MAX_MAIN_ITEM_SIZE = 4;
    private static final int MAX_OVERFLOW_SIZE = 4;
    private static final int MIN_OVERFLOW_SIZE = 1;
    private static final int NEED_CHANGE_DIRECTION_ALL = 3;
    private static final int NEED_CHANGE_DIRECTION_HORIZONTAL = 2;
    private static final int NEED_CHANGE_DIRECTION_UPSIDE = 4;
    private static final int NEED_CHANGE_DIRECTION_VERTICAL = 1;
    private static final int NEED_NOT_CHANGE_DIRECTION = 0;
    private ObjectCapturePopup$accessDelegate$1 accessDelegate;
    private final PopupAnimationHelper animationHelper;
    private final Drawable arrow;
    private final Drawable arrowSem;
    private final ViewGroup contentContainer;
    private final Context context;
    private final Point coordsOnWindow;
    private int cutoutLeftMargin;
    private int cutoutRightMargin;
    private int deltaX;
    private int deltaY;
    private ImageView dividerHorizontal;
    private ImageView dividerVertical;
    private final ViewTreeObserverOnComputeInternalInsetsListenerReflection insetsComputer;
    private boolean isClosedOpposites;
    private boolean isDiscardTouch;
    private boolean isDismissed;
    private boolean isFlexMode;
    private boolean isHidden;
    private boolean isMovingFirstTime;
    private boolean isMovingStarted;
    private boolean isOverflowOpen;
    private boolean isScrolling;
    private final Rect lastContentRectOnScreen;
    private boolean lastNotifiedToolbarBelowContent;
    private Rect lastNotifiedToolbarRect;
    private Rect lastNotifiedViewPort;
    private float lastTouchDownX;
    private float lastTouchDownY;
    private final int lineHeight;
    private final ViewGroup mainPanel;
    private Size mainPanelSize;
    private final int marginHorizontal;
    private final int marginVertical;
    private final int menuFirstLastSidePadding;
    private final PopupMenuHelper menuHelper;
    private final int menuSidePadding;
    private Integer menuTitleColor;
    private boolean moved;
    private final Point movedPos;
    private final SemMultiWindowManager multiWindowManager;
    private final View.OnAttachStateChangeListener onAnchorRootDetachedListener;
    private boolean openOverflowUpwards;
    private final Point originalPos;
    private final Drawable overflow;
    private final ImageButton overflowButton;
    private final Size overflowButtonSize;
    private List<MenuItem> overflowMenuItems;
    private final OverflowPanel overflowPanel;
    private Size overflowPanelSize;
    private final OverflowPanelViewHelper overflowPanelViewHelper;
    private final View parent;
    private final View parentRoot;
    private final int popupTopMargin;
    private final int popupVerticalOffset;
    private final PopupWindow popupWindow;
    private final Runnable preparePopupContentRtlHelper;
    private float prevTouchX;
    private float prevTouchY;
    private final Rect previousContentRect;
    private int suggestedWidth;
    private final int[] tempCoords;
    private final AnimatedVectorDrawable toArrow;
    private final AnimatedVectorDrawable toOverflow;
    private final int[] toolbarHiddenArea;
    private Function3 toolbarPositionListener;
    private final Rect toolbarVisibleRect;
    private final int touchSlop;
    private final Region touchableRegion;
    private final Rect viewPortOnScreen;
    private boolean widthChanged;
    private static final String TAG = "ObjectCapturePopup";

    /* JADX WARN: Type inference failed for: r2v3, types: [com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCapturePopup$accessDelegate$1] */
    public ObjectCapturePopup(Context ctx, View parent) {
        AbstractC6405j.m14278f(ctx, "ctx");
        AbstractC6405j.m14278f(parent, "parent");
        this.parent = parent;
        this.viewPortOnScreen = new Rect();
        this.coordsOnWindow = new Point();
        this.tempCoords = new int[2];
        this.touchableRegion = new Region();
        this.isDismissed = true;
        this.lastContentRectOnScreen = new Rect();
        this.previousContentRect = new Rect();
        this.widthChanged = true;
        this.overflowMenuItems = new ArrayList();
        this.accessDelegate = new View.AccessibilityDelegate() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCapturePopup$accessDelegate$1
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                AbstractC6405j.m14278f(host, "host");
                if (action == 16) {
                    return false;
                }
                return super.performAccessibilityAction(host, action, args);
            }
        };
        this.toolbarVisibleRect = new Rect();
        this.toolbarHiddenArea = new int[2];
        this.movedPos = new Point();
        this.originalPos = new Point();
        FloatingOnAttachStateChangeListener floatingOnAttachStateChangeListener = new FloatingOnAttachStateChangeListener(this);
        this.onAnchorRootDetachedListener = floatingOnAttachStateChangeListener;
        this.insetsComputer = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCapturePopup$insetsComputer$1
            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.reflect.ViewTreeObserverOnComputeInternalInsetsListenerReflection
            public void onComputeInternalInsets(Object info) {
                AbstractC6405j.m14278f(info, "info");
                ViewTreeObserverInternalInsetsInfoReflection viewTreeObserverInternalInsetsInfo = ReflectionContainer.getViewTreeObserverInternalInsetsInfo();
                viewTreeObserverInternalInsetsInfo.contentInsetsSetEmpty(info);
                viewTreeObserverInternalInsetsInfo.visibleInsetsSetEmpty(info);
                Region touchableRegion = viewTreeObserverInternalInsetsInfo.getTouchableRegion(info);
                if (touchableRegion != null) {
                    touchableRegion.set(this.this$0.touchableRegion);
                }
                viewTreeObserverInternalInsetsInfo.setTouchableInsets(info, viewTreeObserverInternalInsetsInfo.TOUCHABLE_INSETS_REGION);
            }
        };
        Context contextApplyDefaultTheme = applyDefaultTheme(ctx);
        this.context = contextApplyDefaultTheme;
        ViewGroup viewGroupCreateContentContainer = createContentContainer(contextApplyDefaultTheme);
        this.contentContainer = viewGroupCreateContentContainer;
        PopupWindow popupWindowCreatePopupWindow = createPopupWindow(viewGroupCreateContentContainer);
        this.popupWindow = popupWindowCreatePopupWindow;
        View rootView = parent.getRootView();
        this.parentRoot = rootView;
        PopupAnimationHelper popupAnimationHelper = new PopupAnimationHelper(contextApplyDefaultTheme);
        this.animationHelper = popupAnimationHelper;
        this.menuHelper = new PopupMenuHelper(this);
        this.marginHorizontal = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_horizontal_margin);
        this.marginVertical = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_vertical_margin);
        this.lineHeight = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_height);
        this.multiWindowManager = new SemMultiWindowManager();
        Resources resources = contextApplyDefaultTheme.getResources();
        int i11 = C2139R.drawable.popup_avd_to_overflow;
        Resources.Theme theme = contextApplyDefaultTheme.getTheme();
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        Drawable drawable = resources.getDrawable(i11, theme);
        AbstractC6405j.m14275c(drawable);
        this.arrow = drawable;
        drawable.setAutoMirrored(true);
        Drawable drawable2 = contextApplyDefaultTheme.getResources().getDrawable(C2139R.drawable.popup_avd_to_arrow, contextApplyDefaultTheme.getTheme());
        AbstractC6405j.m14275c(drawable2);
        this.overflow = drawable2;
        drawable2.setAutoMirrored(true);
        Drawable drawable3 = contextApplyDefaultTheme.getResources().getDrawable(C2139R.drawable.popup_avd_to_arrow_animation, contextApplyDefaultTheme.getTheme());
        AbstractC6405j.m14276d(drawable3, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
        this.toArrow = animatedVectorDrawable;
        animatedVectorDrawable.setAutoMirrored(true);
        Drawable drawable4 = contextApplyDefaultTheme.getResources().getDrawable(C2139R.drawable.popup_avd_to_overflow_animation, contextApplyDefaultTheme.getTheme());
        AbstractC6405j.m14276d(drawable4, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
        AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
        this.toOverflow = animatedVectorDrawable2;
        animatedVectorDrawable2.setAutoMirrored(true);
        ImageButton imageButtonCreateOverflowButton = createOverflowButton();
        this.overflowButton = imageButtonCreateOverflowButton;
        this.overflowButtonSize = ViewUtils.measure(imageButtonCreateOverflowButton);
        this.mainPanel = createMainPanel();
        this.overflowPanelViewHelper = new OverflowPanelViewHelper(this, contextApplyDefaultTheme);
        this.overflowPanel = createOverflowPanel();
        popupAnimationHelper.initAnimation(createOverflowAnimationListener(), viewGroupCreateContentContainer, popupWindowCreatePopupWindow, rootView, floatingOnAttachStateChangeListener);
        this.menuFirstLastSidePadding = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_menu_first_last_side_padding);
        this.menuSidePadding = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_menu_button_side_padding);
        this.popupTopMargin = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_top_margin);
        this.popupVerticalOffset = contextApplyDefaultTheme.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_vertical_offset);
        Drawable drawable5 = contextApplyDefaultTheme.getResources().getDrawable(C2139R.drawable.popup_arrow, contextApplyDefaultTheme.getTheme());
        AbstractC6405j.m14275c(drawable5);
        this.arrowSem = drawable5;
        createDividers();
        this.touchSlop = ViewConfiguration.get(contextApplyDefaultTheme).getScaledTouchSlop();
        popupWindowCreatePopupWindow.setTouchInterceptor(new ViewOnTouchListenerC0203o(2, this));
        this.preparePopupContentRtlHelper = new RunnableC2156d(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(ObjectCapturePopup objectCapturePopup, View view, MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        objectCapturePopup.onTouchOnWindow(event);
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(ObjectCapturePopup objectCapturePopup) {
        objectCapturePopup.setPanelsStatesAtRestingPosition();
        objectCapturePopup.setContentAreaAsTouchableSurface();
        objectCapturePopup.contentContainer.setAlpha(1.0f);
        objectCapturePopup.notifyToolbarPositionChanged();
    }

    private final Context applyDefaultTheme(Context originalContext) {
        return new ContextThemeWrapper(originalContext, R.style.Theme.DeviceDefault.DayNight);
    }

    private final Rect buildViewPortOnWindow() {
        Insets insets;
        Insets insets2;
        Rect rect = new Rect(this.viewPortOnScreen);
        rect.bottom = getViewPortVisibleHeight();
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int[] iArr = this.tempCoords;
        int i11 = 0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        int[] iArr2 = this.tempCoords;
        rect.offset(-(i12 - iArr2[0]), -(i13 - iArr2[1]));
        int height = this.parent.getRootView().getHeight() + this.tempCoords[1];
        WindowInsets rootWindowInsets = this.parent.getRootWindowInsets();
        rect.top = Math.max(rect.top, (rootWindowInsets == null || (insets2 = rootWindowInsets.getInsets(WindowInsets.Type.statusBars() | WindowInsets.Type.captionBar())) == null) ? 0 : insets2.top);
        if (rootWindowInsets != null && (insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars())) != null) {
            i11 = insets.bottom;
        }
        rect.bottom = Math.min(rect.bottom, height - i11);
        if (isCutoutMarginSet()) {
            Object systemService = this.context.getSystemService("window");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            if (rotation == 1 && !isInRtlMode()) {
                rect.left = (int) Math.max(rect.left, this.cutoutLeftMargin);
                return rect;
            }
            if (rotation == 3) {
                rect.right = (int) Math.min(rect.right, this.cutoutRightMargin);
            }
        }
        return rect;
    }

    private final void calculateCoords(int x2, int y6) {
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int[] iArr = this.tempCoords;
        int i11 = iArr[0];
        int i12 = iArr[1];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        int[] iArr2 = this.tempCoords;
        int i13 = i11 - iArr2[0];
        int i14 = i12 - iArr2[1];
        Rect rect = new Rect();
        this.parent.getRootView().getDrawingRect(rect);
        int i15 = this.viewPortOnScreen.left;
        int i16 = this.toolbarHiddenArea[0];
        int iMax = (int) Math.max(Math.max(i15 + i16, i16) - ((double) i13), x2);
        int i17 = this.viewPortOnScreen.top;
        int i18 = this.toolbarHiddenArea[1];
        int iMax2 = (int) Math.max(Math.max(i17 + i18, i18) - ((double) i14), y6);
        this.coordsOnWindow.set((int) Math.min(iMax, (((int) Math.min((this.toolbarVisibleRect.width() + iMax) - this.toolbarHiddenArea[0], this.viewPortOnScreen.right - i13)) - this.toolbarVisibleRect.width()) + this.toolbarHiddenArea[0]), (int) Math.min(iMax2, (((int) Math.min(rect.bottom, Math.min((this.toolbarVisibleRect.height() + iMax2) - this.toolbarHiddenArea[1], getViewPortVisibleHeight() - i14))) - this.toolbarVisibleRect.height()) + this.toolbarHiddenArea[1]));
        if (this.moved) {
            Point point = this.movedPos;
            Point point2 = this.originalPos;
            int i19 = point2.x;
            Point point3 = this.coordsOnWindow;
            point.set(i19 - point3.x, point2.y - point3.y);
        }
    }

    private final int calculateOverflowHeight(int maxItemSize) {
        int iMin = (int) Math.min(4.0d, Math.min(Math.max(1.0d, maxItemSize), this.overflowPanel.getCount()));
        return this.overflowButtonSize.getHeight() + (iMin * this.lineHeight) + (iMin < this.overflowPanel.getCount() ? (int) (this.lineHeight * 0.5f) : 0);
    }

    private final void cancelOverflowAnimations() {
        this.contentContainer.clearAnimation();
        this.mainPanel.animate().cancel();
        this.overflowPanel.animate().cancel();
        this.toArrow.stop();
        this.toOverflow.stop();
    }

    private final void changeOverflowPanelAdapterOrder() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.overflowMenuItems);
        if (this.openOverflowUpwards) {
            Collections.reverse(arrayList);
        }
        ListAdapter adapter = this.overflowPanel.getAdapter();
        AbstractC6405j.m14276d(adapter, "null cannot be cast to non-null type android.widget.ArrayAdapter<android.view.MenuItem>");
        ArrayAdapter arrayAdapter = (ArrayAdapter) adapter;
        arrayAdapter.clear();
        arrayAdapter.addAll(arrayList);
        this.overflowPanel.setAdapter((ListAdapter) arrayAdapter);
        if (this.openOverflowUpwards) {
            this.overflowPanel.setSelection(arrayAdapter.getCount() - 1);
        }
    }

    private final void clearPanels() {
        this.overflowPanelSize = null;
        this.mainPanelSize = null;
        this.isOverflowOpen = false;
        this.mainPanel.removeAllViews();
        ListAdapter adapter = this.overflowPanel.getAdapter();
        AbstractC6405j.m14276d(adapter, "null cannot be cast to non-null type android.widget.ArrayAdapter<android.view.MenuItem>");
        ArrayAdapter arrayAdapter = (ArrayAdapter) adapter;
        arrayAdapter.clear();
        this.overflowPanel.setAdapter((ListAdapter) arrayAdapter);
        this.contentContainer.removeAllViews();
    }

    private final void closeOverflow() {
        if (isNeedToChangeDirection() == 2) {
            boolean zIsInRtlMode = isInRtlMode();
            boolean z9 = this.isClosedOpposites;
            if (zIsInRtlMode == z9) {
                this.isClosedOpposites = !z9;
                float x2 = this.contentContainer.getX() + this.coordsOnWindow.x;
                Size size = this.mainPanelSize;
                AbstractC6405j.m14275c(size);
                if (x2 + size.getWidth() > this.viewPortOnScreen.right) {
                    shiftPopup();
                    this.isClosedOpposites = !this.isClosedOpposites;
                }
            } else {
                shiftPopup();
                this.isClosedOpposites = !this.isClosedOpposites;
            }
        }
        ImageView imageView = this.dividerHorizontal;
        AbstractC6405j.m14275c(imageView);
        imageView.setVisibility(4);
        PopupAnimationHelper popupAnimationHelper = this.animationHelper;
        Size size2 = this.mainPanelSize;
        AbstractC6405j.m14275c(size2);
        Size size3 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size3);
        popupAnimationHelper.closeOverflowAnimation(size2, size3, this.contentContainer, this.isClosedOpposites, this.mainPanel, this.overflowPanel, this.overflowButton, this.openOverflowUpwards);
        this.isOverflowOpen = false;
    }

    private final ViewGroup createContentContainer(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C2139R.layout.popup_container, (ViewGroup) null);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        String str = ObjectCaptureToolbar.TAG;
        viewGroup.setTag(str);
        viewGroup.setContentDescription(str);
        viewGroup.setClipToOutline(true);
        return viewGroup;
    }

    private final void createDividers() {
        ImageView imageView = new ImageView(this.context);
        imageView.setImageResource(C2139R.drawable.popup_divider);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        imageView.setImportantForAccessibility(2);
        imageView.setEnabled(false);
        imageView.setFocusable(false);
        imageView.setContentDescription(null);
        this.dividerVertical = imageView;
        ImageView imageView2 = new ImageView(this.context);
        imageView2.setImageResource(C2139R.drawable.popup_divider_horizontal);
        imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        imageView2.setImportantForAccessibility(2);
        imageView2.setEnabled(false);
        imageView2.setFocusable(false);
        imageView2.setContentDescription(null);
        this.dividerHorizontal = imageView2;
    }

    private final ViewGroup createMainPanel() {
        return new LinearLayout(this.context) { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCapturePopup.createMainPanel.1
            @Override // android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent ev2) {
                AbstractC6405j.m14278f(ev2, "ev");
                return ObjectCapturePopup.this.animationHelper.isOverflowAnimating();
            }

            @Override // android.widget.LinearLayout, android.view.View
            public void onMeasure(int widthMeasureSpecRaw, int heightMeasureSpec) {
                if (ObjectCapturePopup.this.animationHelper.isOverflowAnimating()) {
                    Size size = ObjectCapturePopup.this.mainPanelSize;
                    AbstractC6405j.m14275c(size);
                    widthMeasureSpecRaw = View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824);
                }
                super.onMeasure(widthMeasureSpecRaw, heightMeasureSpec);
            }
        };
    }

    private final Animation.AnimationListener createOverflowAnimationListener() {
        return new ObjectCapturePopup$createOverflowAnimationListener$listener$1(this);
    }

    private final ImageButton createOverflowButton() {
        View viewInflate = LayoutInflater.from(this.context).inflate(C2139R.layout.popup_overflow_button, (ViewGroup) null);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.ImageButton");
        ImageButton imageButton = (ImageButton) viewInflate;
        imageButton.setImageDrawable(this.overflow);
        imageButton.semSetHoverPopupType(0);
        imageButton.setAccessibilityDelegate(this.accessDelegate);
        imageButton.setOnClickListener(new ViewOnClickListenerC1132b(1, this, imageButton));
        return imageButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOverflowButton$lambda$3$lambda$2(ObjectCapturePopup objectCapturePopup, ImageButton imageButton, View view) {
        if (objectCapturePopup.isDiscardTouch) {
            return;
        }
        if (objectCapturePopup.isOverflowOpen) {
            imageButton.setImageDrawable(objectCapturePopup.overflow);
            objectCapturePopup.closeOverflow();
        } else {
            imageButton.setImageDrawable(objectCapturePopup.arrowSem);
            objectCapturePopup.openOverflow();
        }
    }

    private final OverflowPanel createOverflowPanel() {
        final OverflowPanel overflowPanel = new OverflowPanel(this.context, this);
        overflowPanel.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        overflowPanel.setDivider(null);
        overflowPanel.setDividerHeight(0);
        final Context context = overflowPanel.getContext();
        overflowPanel.setAdapter((ListAdapter) new ArrayAdapter<MenuItem>(context) { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCapturePopup$createOverflowPanel$1$1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                AbstractC6405j.m14278f(parent, "parent");
                OverflowPanelViewHelper overflowPanelViewHelper = this.this$0.overflowPanelViewHelper;
                MenuItem item = getItem(position);
                AbstractC6405j.m14275c(item);
                Size overflowPanelSize = this.this$0.getOverflowPanelSize();
                AbstractC6405j.m14275c(overflowPanelSize);
                return overflowPanelViewHelper.getView(item, overflowPanelSize.getWidth(), convertView);
            }
        });
        overflowPanel.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.c
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                ObjectCapturePopup.createOverflowPanel$lambda$5$lambda$4(this.f9909a, overflowPanel, adapterView, view, i11, j11);
            }
        });
        return overflowPanel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOverflowPanel$lambda$5$lambda$4(ObjectCapturePopup objectCapturePopup, OverflowPanel overflowPanel, AdapterView adapterView, View view, int i11, long j11) {
        AbstractC6405j.m14278f(view, "view");
        if (objectCapturePopup.isDiscardTouch) {
            return;
        }
        view.setAccessibilityDelegate(overflowPanel.getAccessibilityDelegate());
        Object item = overflowPanel.getAdapter().getItem(i11);
        AbstractC6405j.m14276d(item, "null cannot be cast to non-null type android.view.MenuItem");
        objectCapturePopup.menuHelper.onMenuItemClick((MenuItem) item);
    }

    private final PopupWindow createPopupWindow(ViewGroup content) {
        LinearLayout linearLayout = new LinearLayout(content.getContext());
        linearLayout.setGravity(0);
        PopupWindow popupWindow = new PopupWindow(linearLayout);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        content.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        linearLayout.addView(content);
        return popupWindow;
    }

    private final int getAdjustedToolbarWidth(int width) {
        refreshViewPort();
        int iWidth = this.viewPortOnScreen.width() - (this.context.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_horizontal_margin) * 2);
        if (width <= 0) {
            width = this.context.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_preferred_width);
        }
        return (int) Math.min(width, iWidth);
    }

    private final DisplayCutout getDisplayCutout() {
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        View view = this.parentRoot;
        if (view != null && (rootWindowInsets = view.getRootWindowInsets()) != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
            return displayCutout;
        }
        this.cutoutRightMargin = 0;
        this.cutoutLeftMargin = 0;
        return null;
    }

    private final int getOverflowWidth() {
        int count = this.overflowPanel.getAdapter().getCount();
        int iMax = 0;
        for (int i11 = 0; i11 < count; i11++) {
            Object item = this.overflowPanel.getAdapter().getItem(i11);
            AbstractC6405j.m14276d(item, "null cannot be cast to non-null type android.view.MenuItem");
            iMax = (int) Math.max(this.overflowPanelViewHelper.calculateWidth((MenuItem) item), iMax);
        }
        return (int) Math.min(iMax, this.viewPortOnScreen.width() - (this.marginHorizontal * 2));
    }

    private final int getViewPortVisibleHeight() {
        if (this.multiWindowManager.getMode() == 2) {
            return this.viewPortOnScreen.bottom;
        }
        int i11 = this.context.getResources().getDisplayMetrics().heightPixels;
        return this.multiWindowManager.getMode() != 0 ? i11 + this.viewPortOnScreen.top : i11;
    }

    private final int getVisiblePanelWidth() {
        Size size = this.isOverflowOpen ? this.overflowPanelSize : this.mainPanelSize;
        return size != null ? size.getWidth() : this.popupWindow.getWidth();
    }

    private final int getWindowLeftOnScreen() {
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int i11 = this.tempCoords[0];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        return i11 - this.tempCoords[0];
    }

    private final boolean hasOverflow() {
        return this.overflowPanelSize != null;
    }

    private final boolean isCutoutMarginSet() {
        return (this.cutoutLeftMargin == 0 && this.cutoutRightMargin == 0) ? false : true;
    }

    private final boolean isInRtlMode() {
        return this.context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    private final boolean isInsideOfViewPortRect(float x2, float y6) {
        refreshViewPort();
        Rect rect = this.viewPortOnScreen;
        return ((float) rect.left) <= x2 && ((float) rect.right) >= x2 && ((float) rect.top) <= y6 && ((float) rect.bottom) >= y6;
    }

    private final int isNeedToChangeDirection() {
        Rect rect = new Rect(0, 0, this.popupWindow.getWidth(), this.popupWindow.getHeight());
        Rect rect2 = new Rect(0, 0, this.popupWindow.getWidth(), this.popupWindow.getHeight());
        Size size = this.mainPanelSize;
        AbstractC6405j.m14275c(size);
        int width = size.getWidth();
        Size size2 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size2);
        int iAbs = (int) Math.abs(width - size2.getWidth());
        Size size3 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size3);
        int height = size3.getHeight();
        Size size4 = this.mainPanelSize;
        AbstractC6405j.m14275c(size4);
        int height2 = height - size4.getHeight();
        if (this.openOverflowUpwards) {
            rect.bottom -= height2;
            rect2.top += height2;
        } else {
            rect.top += height2;
            rect2.bottom -= height2;
        }
        int i11 = rect.top;
        int i12 = this.marginVertical;
        rect.top = i11 + i12;
        rect.bottom -= i12;
        rect2.top += i12;
        rect2.bottom -= i12;
        if (isInRtlMode() != this.isClosedOpposites) {
            int i13 = rect.left;
            int i14 = this.marginHorizontal;
            rect.left = iAbs + i14 + i13;
            rect.right -= i14;
            rect2.left = iAbs + i14 + rect2.left;
            rect2.right -= i14;
        } else {
            int i15 = rect.left;
            int i16 = this.marginHorizontal;
            rect.left = i15 + i16;
            rect.right -= iAbs + i16;
            rect2.left += i16;
            rect2.right -= iAbs + i16;
        }
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int[] iArr = this.tempCoords;
        int i17 = iArr[0];
        int i18 = iArr[1];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        int[] iArr2 = this.tempCoords;
        int i19 = i17 - iArr2[0];
        int i21 = i18 - iArr2[1];
        Point point = this.coordsOnWindow;
        rect.offset(point.x, point.y);
        rect.offset(i19, i21);
        Point point2 = this.coordsOnWindow;
        rect2.offset(point2.x, point2.y);
        rect2.offset(i19, i21);
        Rect rect3 = new Rect();
        rect3.set(this.viewPortOnScreen);
        rect3.bottom = getViewPortVisibleHeight();
        if (rect3.contains(rect)) {
            return 0;
        }
        if (rect3.left > rect.left || rect3.right < rect.right) {
            return (rect3.top > rect.top || rect3.bottom < rect.bottom) ? 3 : 2;
        }
        if (rect3.contains(rect2)) {
            return 1;
        }
        if (rect3.bottom >= rect.bottom) {
            return 0;
        }
        LibLogger.m5249d(TAG, "to prevent displaying overflow menu with bottom direction, force changing popup's overflow direction to upside");
        return 4;
    }

    private final boolean isToolbarBelowContent(Rect toolbarRectOnWindow) {
        if (this.lastContentRectOnScreen.isEmpty()) {
            return false;
        }
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int i11 = this.tempCoords[1];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        return toolbarRectOnWindow.centerY() + (i11 - this.tempCoords[1]) >= this.lastContentRectOnScreen.centerY();
    }

    private final void layoutMenuItems(List<MenuItem> menuItemList, MenuItem.OnMenuItemClickListener menuItemClickListener, int width) {
        cancelOverflowAnimations();
        clearPanels();
        this.menuHelper.updateMenuItems(menuItemList, menuItemClickListener);
        List<MenuItem> listLayoutMainPanelItems = layoutMainPanelItems(menuItemList, getAdjustedToolbarWidth(width));
        if (!listLayoutMainPanelItems.isEmpty()) {
            layoutOverflowPanelItems(listLayoutMainPanelItems);
        }
        updatePopupSize();
    }

    private final void layoutOverflowPanelItems(List<? extends MenuItem> menuItems) {
        this.overflowMenuItems.clear();
        this.overflowMenuItems.addAll(menuItems);
        ListAdapter adapter = this.overflowPanel.getAdapter();
        AbstractC6405j.m14276d(adapter, "null cannot be cast to non-null type android.widget.ArrayAdapter<android.view.MenuItem>");
        ArrayAdapter arrayAdapter = (ArrayAdapter) adapter;
        arrayAdapter.clear();
        int size = menuItems.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayAdapter.add(menuItems.get(i11));
        }
        this.overflowPanel.setAdapter((ListAdapter) arrayAdapter);
        if (this.openOverflowUpwards) {
            this.overflowPanel.setY(0.0f);
        } else {
            this.overflowPanel.setY(this.overflowButtonSize.getHeight());
        }
        Size size2 = new Size((int) Math.max(getOverflowWidth(), this.overflowButtonSize.getWidth()), calculateOverflowHeight(4));
        this.overflowPanelSize = size2;
        ViewUtils.setSize(this.overflowPanel, size2);
    }

    private final void maybeComputeTransitionDurationScale() {
        Size size = this.mainPanelSize;
        if (size == null || this.overflowPanelSize == null) {
            return;
        }
        AbstractC6405j.m14275c(size);
        int width = size.getWidth();
        Size size2 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size2);
        int width2 = width - size2.getWidth();
        Size size3 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size3);
        int height = size3.getHeight();
        Size size4 = this.mainPanelSize;
        AbstractC6405j.m14275c(size4);
        int height2 = height - size4.getHeight();
        this.animationHelper.setTransitionDurationScale((int) (Math.sqrt((height2 * height2) + (width2 * width2)) / ((double) this.contentContainer.getContext().getResources().getDisplayMetrics().density)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyToolbarPositionChanged() {
        Function3 function3 = this.toolbarPositionListener;
        if (function3 == null) {
            return;
        }
        Size size = this.mainPanelSize;
        if (!isShowing() || !this.popupWindow.isShowing() || this.isOverflowOpen || this.animationHelper.isOverflowAnimating() || size == null) {
            if (this.lastNotifiedToolbarRect != null) {
                this.lastNotifiedToolbarRect = null;
                function3.invoke(null, null, Boolean.FALSE);
                return;
            }
            return;
        }
        int x2 = this.coordsOnWindow.x + ((int) this.contentContainer.getX());
        int y6 = this.coordsOnWindow.y + ((int) this.contentContainer.getY());
        Rect rect = new Rect(x2, y6, size.getWidth() + x2, size.getHeight() + y6);
        boolean zIsToolbarBelowContent = isToolbarBelowContent(rect);
        Rect rectBuildViewPortOnWindow = buildViewPortOnWindow();
        if (rect.equals(this.lastNotifiedToolbarRect) && zIsToolbarBelowContent == this.lastNotifiedToolbarBelowContent && AbstractC6405j.m14274b(rectBuildViewPortOnWindow, this.lastNotifiedViewPort)) {
            return;
        }
        this.lastNotifiedToolbarRect = rect;
        this.lastNotifiedToolbarBelowContent = zIsToolbarBelowContent;
        this.lastNotifiedViewPort = rectBuildViewPortOnWindow;
        function3.invoke(rect, rectBuildViewPortOnWindow, Boolean.valueOf(zIsToolbarBelowContent));
    }

    private final void onTouchOnWindow(MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.lastTouchDownX = event.getRawX();
            float rawY = event.getRawY();
            this.lastTouchDownY = rawY;
            this.prevTouchX = this.lastTouchDownX;
            this.prevTouchY = rawY;
            this.isDiscardTouch = false;
            this.isScrolling = false;
            this.isMovingFirstTime = false;
            return;
        }
        if (action != 2) {
            return;
        }
        this.moved = true;
        if (this.isScrolling) {
            return;
        }
        float rawX = event.getRawX();
        float rawY2 = event.getRawY();
        this.deltaX = (int) (rawX - this.prevTouchX);
        this.deltaY = (int) (rawY2 - this.prevTouchY);
        int i11 = (int) (rawX - this.lastTouchDownX);
        int i12 = (int) (rawY2 - this.lastTouchDownY);
        boolean z9 = this.isMovingFirstTime;
        int i13 = (i12 * i12) + (i11 * i11);
        int i14 = this.touchSlop;
        if (i13 >= i14 * i14) {
            this.isDiscardTouch = true;
            this.isMovingStarted = true;
            this.isMovingFirstTime = true;
        }
        if (z9 != this.isMovingFirstTime) {
            String str = TAG;
            StringBuilder sbM8502s = AbstractC2834b.m8502s("\n                                FloatingToolbar will be start to move, moved deltaX, deltaY : ", ArcCommonLog.TAG_COMMA, "\n                                mTouchSlop = ", i11, i12);
            sbM8502s.append(i14);
            sbM8502s.append("\n                                ");
            LibLogger.m5249d(str, AbstractC12166p.m21682c(sbM8502s.toString()));
        }
        if (this.isDiscardTouch) {
            if (isInsideOfViewPortRect(rawX, rawY2)) {
                Point point = this.coordsOnWindow;
                calculateCoords(point.x + this.deltaX, point.y + this.deltaY);
            }
            recalCoordsOnWindowX();
            PopupWindow popupWindow = this.popupWindow;
            Point point2 = this.coordsOnWindow;
            popupWindow.update(point2.x, point2.y, popupWindow.getWidth(), this.popupWindow.getHeight());
            notifyToolbarPositionChanged();
            this.prevTouchX = rawX;
            this.prevTouchY = rawY2;
        }
    }

    private final void openOverflow() {
        int iIsNeedToChangeDirection = isNeedToChangeDirection();
        if (iIsNeedToChangeDirection == 1 || iIsNeedToChangeDirection == 3) {
            this.openOverflowUpwards = !this.openOverflowUpwards;
        } else if (iIsNeedToChangeDirection == 4) {
            this.openOverflowUpwards = true;
        }
        LibLogger.m5249d(TAG, "overflow menu upwards : " + this.openOverflowUpwards);
        if (iIsNeedToChangeDirection == 2 || iIsNeedToChangeDirection == 3) {
            boolean zIsInRtlMode = isInRtlMode();
            boolean z9 = this.isClosedOpposites;
            if (zIsInRtlMode == z9) {
                this.isClosedOpposites = !z9;
                float x2 = this.contentContainer.getX() + this.coordsOnWindow.x;
                Size size = this.overflowPanelSize;
                AbstractC6405j.m14275c(size);
                if (x2 + size.getWidth() > this.viewPortOnScreen.right) {
                    shiftPopup();
                    this.isClosedOpposites = !this.isClosedOpposites;
                }
            } else {
                shiftPopup();
                this.isClosedOpposites = !this.isClosedOpposites;
            }
        }
        changeOverflowPanelAdapterOrder();
        PopupAnimationHelper popupAnimationHelper = this.animationHelper;
        Size size2 = this.mainPanelSize;
        AbstractC6405j.m14275c(size2);
        Size size3 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size3);
        popupAnimationHelper.openOverflowAnimation(size2, size3, this.contentContainer, this.isClosedOpposites, this.mainPanel, this.overflowPanel, this.overflowButton, this.openOverflowUpwards);
        this.isOverflowOpen = true;
        notifyToolbarPositionChanged();
    }

    private final void preparePopupContent() {
        this.contentContainer.removeAllViews();
        if (hasOverflow()) {
            this.contentContainer.addView(this.overflowPanel);
        }
        this.contentContainer.addView(this.mainPanel);
        if (hasOverflow()) {
            this.contentContainer.addView(this.overflowButton);
            this.contentContainer.addView(this.dividerHorizontal);
        }
        setPanelsStatesAtRestingPosition();
        setContentAreaAsTouchableSurface();
        if (isInRtlMode()) {
            this.contentContainer.setAlpha(0.0f);
            this.contentContainer.post(this.preparePopupContentRtlHelper);
        }
    }

    private final void recalCoordsOnWindowX() {
        DisplayCutout displayCutout = getDisplayCutout();
        if (displayCutout != null) {
            setCutoutMarginValue(displayCutout);
        }
        if (isCutoutMarginSet()) {
            Object systemService = this.context.getSystemService("window");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            if (rotation == 1) {
                if (isInRtlMode()) {
                    return;
                }
                int iMax = Math.max(this.coordsOnWindow.x, this.cutoutLeftMargin);
                int x2 = ((((int) this.contentContainer.getX()) + iMax) + getVisiblePanelWidth()) - (this.viewPortOnScreen.right - getWindowLeftOnScreen());
                Point point = this.coordsOnWindow;
                if (x2 > 0) {
                    iMax = Math.max(point.x, iMax - x2);
                }
                point.x = iMax;
                return;
            }
            if (rotation != 3) {
                return;
            }
            int width = this.popupWindow.getWidth();
            if (hasOverflow()) {
                Size size = this.overflowPanelSize;
                AbstractC6405j.m14275c(size);
                width = (size.getWidth() + width) / 2;
            }
            Point point2 = this.coordsOnWindow;
            int i11 = point2.x;
            int i12 = i11 + width;
            int i13 = this.cutoutRightMargin;
            if (i12 > i13) {
                i11 = i13 - width;
            }
            point2.x = i11;
        }
    }

    private final void refreshCoordinatesAndOverflowDirection(Rect contentRectOnScreen) {
        int width;
        refreshViewPort();
        this.lastContentRectOnScreen.set(contentRectOnScreen);
        Rect rect = this.lastContentRectOnScreen;
        Rect rect2 = this.viewPortOnScreen;
        rect.offset(rect2.left, rect2.top);
        if (this.isMovingStarted) {
            LibLogger.m5253w(TAG, "refresh fails : isMovingStarted");
            return;
        }
        int i11 = contentRectOnScreen.top;
        Rect rect3 = this.viewPortOnScreen;
        contentRectOnScreen.top = i11 + rect3.top;
        contentRectOnScreen.left += rect3.left;
        contentRectOnScreen.right += rect3.left;
        contentRectOnScreen.bottom += rect3.top;
        int iRefreshXCoordinates = refreshXCoordinates(contentRectOnScreen);
        int iRefreshYCoordinates = refreshYCoordinates(contentRectOnScreen);
        LibLogger.m5249d(TAG, "refreshCoordinatesAndOverflowDirection " + iRefreshXCoordinates + ArcCommonLog.TAG_COMMA + iRefreshYCoordinates);
        int height = this.popupVerticalOffset;
        if (hasOverflow()) {
            if (isInRtlMode()) {
                Size size = this.mainPanelSize;
                AbstractC6405j.m14275c(size);
                int width2 = size.getWidth();
                Size size2 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size2);
                width = 0 - (width2 - size2.getWidth());
            } else {
                width = 0;
            }
            if (!this.openOverflowUpwards) {
                Size size3 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size3);
                int height2 = size3.getHeight();
                Size size4 = this.mainPanelSize;
                AbstractC6405j.m14275c(size4);
                height -= height2 - size4.getHeight();
            }
        } else {
            width = 0;
        }
        this.parent.getRootView().getLocationOnScreen(this.tempCoords);
        int[] iArr = this.tempCoords;
        int i12 = iArr[0];
        int i13 = iArr[1];
        this.parent.getRootView().getLocationInWindow(this.tempCoords);
        int[] iArr2 = this.tempCoords;
        int i14 = i12 - iArr2[0];
        int i15 = i13 - iArr2[1];
        this.coordsOnWindow.x = (int) Math.max(Math.max(this.viewPortOnScreen.left, 0.0d) - ((double) i14), iRefreshXCoordinates - i14);
        this.coordsOnWindow.y = (int) Math.max(Math.max(this.viewPortOnScreen.top, 0.0d) - ((double) i15), iRefreshYCoordinates - i15);
        this.coordsOnWindow.offset(width, height);
        if (this.moved) {
            return;
        }
        this.movedPos.set(0, 0);
        Point point = this.originalPos;
        Point point2 = this.coordsOnWindow;
        point.set(point2.x, point2.y);
    }

    private final void refreshViewPort() {
        this.parent.getWindowVisibleDisplayFrame(this.viewPortOnScreen);
        int[] iArr = new int[2];
        this.parent.getLocationOnScreen(iArr);
        Rect rect = this.viewPortOnScreen;
        rect.top = iArr[1];
        rect.left = iArr[0];
    }

    private final int refreshXCoordinates(Rect contentRectOnScreen) {
        double dMin;
        if (hasOverflow()) {
            int width = this.popupWindow.getWidth();
            Size size = this.overflowPanelSize;
            AbstractC6405j.m14275c(size);
            int width2 = (size.getWidth() + width) / 2;
            dMin = Math.min(contentRectOnScreen.centerX() - (width2 / 2), (this.viewPortOnScreen.right - width2) - this.marginHorizontal);
        } else {
            dMin = Math.min(contentRectOnScreen.centerX() - (this.popupWindow.getWidth() / 2), this.viewPortOnScreen.right - this.popupWindow.getWidth());
        }
        return (int) dMin;
    }

    private final int refreshYCoordinates(Rect contentRectOnScreen) {
        Insets insets = this.parent.getRootWindowInsets().getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insets, "getInsets(...)");
        int i11 = contentRectOnScreen.top;
        Rect rect = this.viewPortOnScreen;
        int i12 = (i11 - rect.top) - insets.top;
        int i13 = (rect.bottom - contentRectOnScreen.bottom) - insets.bottom;
        int i14 = this.marginVertical * 2;
        int i15 = this.lineHeight + i14;
        String str = TAG;
        LibLogger.m5249d(str, "refreshYCoordinates inset " + insets);
        LibLogger.m5249d(str, "refreshYCoordinates viewPortOnScreen " + this.viewPortOnScreen);
        LibLogger.m5249d(str, "refreshYCoordinates contentRectOnScreen " + contentRectOnScreen);
        LibLogger.m5249d(str, "refreshYCoordinates toolbarHeightWithVerticalMargin " + i15);
        if (!hasOverflow()) {
            if (i12 >= i15 || this.isFlexMode) {
                return contentRectOnScreen.top - i15;
            }
            if (i13 >= i15) {
                return contentRectOnScreen.bottom;
            }
            return i13 >= this.lineHeight ? contentRectOnScreen.bottom - this.marginVertical : (int) Math.max(this.viewPortOnScreen.top, contentRectOnScreen.top - i15);
        }
        int iCalculateOverflowHeight = calculateOverflowHeight(1) + i14;
        Rect rect2 = this.viewPortOnScreen;
        int i16 = (rect2.bottom - contentRectOnScreen.top) + i15;
        int i17 = (contentRectOnScreen.bottom - rect2.top) + i15;
        int height = this.popupWindow.getHeight();
        Size size = this.overflowPanelSize;
        AbstractC6405j.m14275c(size);
        int height2 = size.getHeight();
        Size size2 = this.mainPanelSize;
        AbstractC6405j.m14275c(size2);
        int height3 = height - (height2 - size2.getHeight());
        LibLogger.m5249d(str, "refreshYCoordinates minimumOverflowHeightWithMargin " + iCalculateOverflowHeight);
        LibLogger.m5249d(str, "refreshYCoordinates availableHeightThroughContentDown " + i16);
        LibLogger.m5249d(str, "refreshYCoordinates availableHeightThroughContentUp " + i17);
        if (i12 >= iCalculateOverflowHeight || this.isFlexMode) {
            if (i12 >= i16) {
                updateOverflowHeight(i12 - i14);
                this.openOverflowUpwards = true;
                return contentRectOnScreen.top - height3;
            }
            updateOverflowHeight(i16 - i14);
            this.openOverflowUpwards = false;
            return contentRectOnScreen.top - i15;
        }
        if (i12 >= i15 && i16 >= iCalculateOverflowHeight) {
            updateOverflowHeight(i16 - i14);
            this.openOverflowUpwards = false;
            return contentRectOnScreen.top - i15;
        }
        if (i13 >= iCalculateOverflowHeight) {
            if (i13 >= i17) {
                this.openOverflowUpwards = false;
                updateOverflowHeight(i13 - i14);
                return contentRectOnScreen.bottom;
            }
            updateOverflowHeight(i17 - i14);
            this.openOverflowUpwards = true;
            return (contentRectOnScreen.bottom + i15) - height3;
        }
        if (i13 < i15 || this.viewPortOnScreen.height() < iCalculateOverflowHeight) {
            updateOverflowHeight(this.viewPortOnScreen.height() - i14);
            this.openOverflowUpwards = false;
            return this.viewPortOnScreen.top + insets.top;
        }
        updateOverflowHeight(i17 - i14);
        this.openOverflowUpwards = true;
        return (contentRectOnScreen.bottom + i15) - height3;
    }

    private final void requestAccessibilityFocusForFirstAction() {
        Object systemService = this.context.getSystemService("accessibility");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (((AccessibilityManager) systemService).isTouchExplorationEnabled()) {
            View childAt = this.mainPanel.getChildAt(0);
            if (childAt == null) {
                childAt = this.overflowButton;
            }
            childAt.post(new RunnableC0129f(10, this, childAt));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAccessibilityFocusForFirstAction$lambda$11(ObjectCapturePopup objectCapturePopup, View view) {
        if (objectCapturePopup.popupWindow.isShowing() && view.isShown()) {
            view.performAccessibilityAction(64, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentAreaAsTouchableSurface() {
        int width;
        int height;
        Objects.requireNonNull(this.mainPanelSize);
        if (this.isOverflowOpen) {
            Objects.requireNonNull(this.overflowPanelSize);
            Size size = this.overflowPanelSize;
            AbstractC6405j.m14275c(size);
            width = size.getWidth();
            Size size2 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size2);
            height = size2.getHeight();
        } else {
            Size size3 = this.mainPanelSize;
            AbstractC6405j.m14275c(size3);
            width = size3.getWidth();
            Size size4 = this.mainPanelSize;
            AbstractC6405j.m14275c(size4);
            height = size4.getHeight();
        }
        this.toolbarVisibleRect.set(0, 0, width, height);
        this.touchableRegion.set((int) this.contentContainer.getX(), (int) this.contentContainer.getY(), ((int) this.contentContainer.getX()) + width, ((int) this.contentContainer.getY()) + height);
        Rect bounds = this.touchableRegion.getBounds();
        AbstractC6405j.m14277e(bounds, "getBounds(...)");
        int[] iArr = this.toolbarHiddenArea;
        Rect rect = this.toolbarVisibleRect;
        iArr[0] = rect.left - bounds.left;
        iArr[1] = rect.top - bounds.top;
    }

    private final void setCutoutMarginValue(DisplayCutout displayCutout) {
        List<Rect> boundingRects = displayCutout.getBoundingRects();
        AbstractC6405j.m14277e(boundingRects, "getBoundingRects(...)");
        if (boundingRects.isEmpty()) {
            return;
        }
        Rect rect = new Rect();
        View view = this.parentRoot;
        AbstractC6405j.m14275c(view);
        view.getWindowVisibleDisplayFrame(rect);
        for (Rect rect2 : boundingRects) {
            int i11 = rect2.right;
            int i12 = rect2.left;
            int i13 = i11 - i12;
            if (i12 == 0) {
                this.cutoutLeftMargin = i13;
                this.cutoutRightMargin = rect.right;
            } else {
                int i14 = rect.right;
                if (i11 == i14) {
                    this.cutoutLeftMargin = 0;
                    this.cutoutRightMargin = i14 - i13;
                } else {
                    this.cutoutRightMargin = 0;
                    this.cutoutLeftMargin = 0;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:14:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:17:0x011b  */
    /* JADX WARN: Code duplicated, block: B:19:0x015f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0246  */
    /* JADX WARN: Code duplicated, block: B:33:0x0256  */
    /* JADX WARN: Code duplicated, block: B:36:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x02ba  */
    public final void setPanelsStatesAtRestingPosition() {
        int width;
        int width2;
        int i11;
        int width3;
        int i12;
        int width4;
        this.overflowButton.setEnabled(true);
        this.overflowPanel.awakenScrollBars();
        if (!this.isOverflowOpen) {
            Size size = this.mainPanelSize;
            ViewGroup viewGroup = this.contentContainer;
            AbstractC6405j.m14275c(size);
            ViewUtils.setSize(viewGroup, size);
            this.mainPanel.setAlpha(1.0f);
            this.mainPanel.setVisibility(0);
            this.overflowPanel.setAlpha(0.0f);
            this.overflowPanel.setVisibility(4);
            this.overflowButton.setImageDrawable(this.overflow);
            this.overflowButton.setContentDescription(this.context.getString(C2139R.string.object_capture_popup_open_overflow_description));
            ImageView imageView = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView);
            imageView.setVisibility(4);
            if (!hasOverflow()) {
                this.contentContainer.setX(this.marginHorizontal);
                this.contentContainer.setY(this.popupTopMargin);
                this.mainPanel.setX(0.0f);
                this.mainPanel.setY(0.0f);
                return;
            }
            Size size2 = this.mainPanelSize;
            AbstractC6405j.m14275c(size2);
            int width5 = size2.getWidth();
            Size size3 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size3);
            int width6 = width5 - size3.getWidth();
            if (width6 >= 0) {
                int width7 = this.popupWindow.getWidth() - width6;
                Size size4 = this.mainPanelSize;
                AbstractC6405j.m14275c(size4);
                width = (width7 - size4.getWidth()) - this.marginHorizontal;
                if (isInRtlMode() != this.isClosedOpposites) {
                    int width8 = this.popupWindow.getWidth();
                    Size size5 = this.mainPanelSize;
                    AbstractC6405j.m14275c(size5);
                    width2 = width8 - size5.getWidth();
                    i11 = this.marginHorizontal;
                }
                this.contentContainer.setX(width);
                if (isInRtlMode()) {
                    this.mainPanel.setX(0.0f);
                    this.overflowButton.setX(0.0f);
                    this.overflowPanel.setX(0.0f);
                } else {
                    this.mainPanel.setX(0.0f);
                    this.overflowButton.setX(size.getWidth() - this.overflowButtonSize.getWidth());
                    OverflowPanel overflowPanel = this.overflowPanel;
                    int width9 = size.getWidth();
                    Size size6 = this.overflowPanelSize;
                    AbstractC6405j.m14275c(size6);
                    overflowPanel.setX(width9 - size6.getWidth());
                }
                ViewGroup viewGroup2 = this.contentContainer;
                int i13 = this.popupTopMargin;
                Size size7 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size7);
                viewGroup2.setY((size7.getHeight() + i13) - size.getHeight());
                this.mainPanel.setY(0.0f);
                this.overflowButton.setY(0.0f);
                if (this.openOverflowUpwards) {
                    this.overflowPanel.setY(this.overflowButtonSize.getHeight());
                    return;
                }
                OverflowPanel overflowPanel2 = this.overflowPanel;
                int height = size.getHeight();
                Size size8 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size8);
                overflowPanel2.setY(height - size8.getHeight());
                return;
            }
            int width10 = this.popupWindow.getWidth();
            Size size9 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size9);
            width2 = width10 - size9.getWidth();
            i11 = this.marginHorizontal;
            width = width2 - i11;
            this.contentContainer.setX(width);
            if (isInRtlMode()) {
                this.mainPanel.setX(0.0f);
                this.overflowButton.setX(0.0f);
                this.overflowPanel.setX(0.0f);
            } else {
                this.mainPanel.setX(0.0f);
                this.overflowButton.setX(size.getWidth() - this.overflowButtonSize.getWidth());
                OverflowPanel overflowPanel3 = this.overflowPanel;
                int width11 = size.getWidth();
                Size size10 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size10);
                overflowPanel3.setX(width11 - size10.getWidth());
            }
            ViewGroup viewGroup3 = this.contentContainer;
            int i14 = this.popupTopMargin;
            Size size11 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size11);
            viewGroup3.setY((size11.getHeight() + i14) - size.getHeight());
            this.mainPanel.setY(0.0f);
            this.overflowButton.setY(0.0f);
            if (this.openOverflowUpwards) {
                this.overflowPanel.setY(this.overflowButtonSize.getHeight());
                return;
            }
            OverflowPanel overflowPanel4 = this.overflowPanel;
            int height2 = size.getHeight();
            Size size12 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size12);
            overflowPanel4.setY(height2 - size12.getHeight());
            return;
        }
        Size size13 = this.overflowPanelSize;
        ViewGroup viewGroup4 = this.contentContainer;
        AbstractC6405j.m14275c(size13);
        ViewUtils.setSize(viewGroup4, size13);
        this.mainPanel.setAlpha(0.0f);
        this.mainPanel.setVisibility(4);
        this.overflowPanel.setAlpha(1.0f);
        this.overflowPanel.setVisibility(0);
        ImageView imageView2 = this.dividerHorizontal;
        AbstractC6405j.m14275c(imageView2);
        imageView2.setVisibility(0);
        this.overflowButton.setImageDrawable(this.arrowSem);
        this.overflowButton.setContentDescription(this.context.getString(C2139R.string.object_capture_popup_close_overflow_description));
        Size size14 = this.mainPanelSize;
        AbstractC6405j.m14275c(size14);
        int width12 = size14.getWidth();
        Size size15 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size15);
        int width13 = width12 - size15.getWidth();
        if (width13 < 0) {
            int width14 = this.popupWindow.getWidth() - ((int) Math.abs(width13));
            Size size16 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size16);
            width4 = (width14 - size16.getWidth()) - this.marginHorizontal;
            if (isInRtlMode() != this.isClosedOpposites) {
                int width15 = this.popupWindow.getWidth();
                Size size17 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size17);
                width3 = width15 - size17.getWidth();
                i12 = this.marginHorizontal;
            }
            this.contentContainer.setX(width4);
            ImageView imageView3 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView3);
            ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
            Size size18 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size18);
            layoutParams.width = size18.getWidth();
            ImageView imageView4 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView4);
            imageView4.setLayoutParams(layoutParams);
            if (isInRtlMode()) {
                this.mainPanel.setX(0.0f);
                this.overflowButton.setX(size13.getWidth() - this.overflowButtonSize.getWidth());
                this.overflowPanel.setX(0.0f);
                ImageView imageView5 = this.dividerHorizontal;
                AbstractC6405j.m14275c(imageView5);
                imageView5.setX(0.0f);
            } else {
                this.mainPanel.setX(-this.contentContainer.getX());
                this.overflowButton.setX(0.0f);
                this.overflowPanel.setX(0.0f);
                ImageView imageView6 = this.dividerHorizontal;
                AbstractC6405j.m14275c(imageView6);
                imageView6.setX(0.0f);
            }
            if (this.openOverflowUpwards) {
                this.contentContainer.setY(this.popupTopMargin);
                this.mainPanel.setY(size13.getHeight() - this.contentContainer.getHeight());
                this.overflowButton.setY(size13.getHeight() - this.overflowButtonSize.getHeight());
                this.overflowPanel.setY(0.0f);
                ImageView imageView7 = this.dividerHorizontal;
                AbstractC6405j.m14275c(imageView7);
                imageView7.setY(size13.getHeight() - this.overflowButtonSize.getHeight());
                return;
            }
            ViewGroup viewGroup5 = this.contentContainer;
            int i15 = this.popupTopMargin;
            Size size19 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size19);
            int height3 = size19.getHeight();
            Size size20 = this.mainPanelSize;
            AbstractC6405j.m14275c(size20);
            viewGroup5.setY((height3 - size20.getHeight()) + i15);
            this.mainPanel.setY(0.0f);
            this.overflowButton.setY(0.0f);
            this.overflowPanel.setY(this.overflowButtonSize.getHeight());
            ImageView imageView8 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView8);
            imageView8.setY(this.overflowButtonSize.getHeight());
        }
        int width16 = this.popupWindow.getWidth();
        Size size21 = this.mainPanelSize;
        AbstractC6405j.m14275c(size21);
        width3 = width16 - size21.getWidth();
        i12 = this.marginHorizontal;
        width4 = width3 - i12;
        this.contentContainer.setX(width4);
        ImageView imageView9 = this.dividerHorizontal;
        AbstractC6405j.m14275c(imageView9);
        ViewGroup.LayoutParams layoutParams2 = imageView9.getLayoutParams();
        Size size110 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size110);
        layoutParams2.width = size110.getWidth();
        ImageView imageView10 = this.dividerHorizontal;
        AbstractC6405j.m14275c(imageView10);
        imageView10.setLayoutParams(layoutParams2);
        if (isInRtlMode()) {
            this.mainPanel.setX(0.0f);
            this.overflowButton.setX(size13.getWidth() - this.overflowButtonSize.getWidth());
            this.overflowPanel.setX(0.0f);
            ImageView imageView11 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView11);
            imageView11.setX(0.0f);
        } else {
            this.mainPanel.setX(-this.contentContainer.getX());
            this.overflowButton.setX(0.0f);
            this.overflowPanel.setX(0.0f);
            ImageView imageView12 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView12);
            imageView12.setX(0.0f);
        }
        if (this.openOverflowUpwards) {
            this.contentContainer.setY(this.popupTopMargin);
            this.mainPanel.setY(size13.getHeight() - this.contentContainer.getHeight());
            this.overflowButton.setY(size13.getHeight() - this.overflowButtonSize.getHeight());
            this.overflowPanel.setY(0.0f);
            ImageView imageView13 = this.dividerHorizontal;
            AbstractC6405j.m14275c(imageView13);
            imageView13.setY(size13.getHeight() - this.overflowButtonSize.getHeight());
            return;
        }
        ViewGroup viewGroup6 = this.contentContainer;
        int i16 = this.popupTopMargin;
        Size size111 = this.overflowPanelSize;
        AbstractC6405j.m14275c(size111);
        int height4 = size111.getHeight();
        Size size22 = this.mainPanelSize;
        AbstractC6405j.m14275c(size22);
        viewGroup6.setY((height4 - size22.getHeight()) + i16);
        this.mainPanel.setY(0.0f);
        this.overflowButton.setY(0.0f);
        this.overflowPanel.setY(this.overflowButtonSize.getHeight());
        ImageView imageView14 = this.dividerHorizontal;
        AbstractC6405j.m14275c(imageView14);
        imageView14.setY(this.overflowButtonSize.getHeight());
    }

    private final void setTouchableSurfaceInsetsComputer() {
        ViewTreeObserver viewTreeObserver = this.popupWindow.getContentView().getRootView().getViewTreeObserver();
        AbstractC6405j.m14277e(viewTreeObserver, "getViewTreeObserver(...)");
        try {
            ReflectionContainer.getViewTreeObserver().removeOnComputeInternalInsetsListener(viewTreeObserver, this.insetsComputer.getProxyInstance());
        } catch (Exception e2) {
            Log.e(ObjectCaptureToolbar.TAG, e2.toString());
        }
        ReflectionContainer.getViewTreeObserver().addOnComputeInternalInsetsListener(viewTreeObserver, this.insetsComputer.getProxyInstance());
    }

    private final void setZeroTouchableSurface() {
        this.touchableRegion.setEmpty();
    }

    private final void shiftPopup() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.coordsOnWindow.x, this.viewPortOnScreen.left - this.marginHorizontal);
        valueAnimatorOfInt.addUpdateListener(new C0332s(1, this));
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shiftPopup$lambda$6(ObjectCapturePopup objectCapturePopup, ValueAnimator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        Point point = objectCapturePopup.coordsOnWindow;
        Object animatedValue = animation.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        point.x = ((Integer) animatedValue).intValue();
        objectCapturePopup.recalCoordsOnWindowX();
        PopupWindow popupWindow = objectCapturePopup.popupWindow;
        Point point2 = objectCapturePopup.coordsOnWindow;
        popupWindow.update(point2.x, point2.y, popupWindow.getWidth(), objectCapturePopup.popupWindow.getHeight());
        objectCapturePopup.notifyToolbarPositionChanged();
    }

    private final void updateCoordinates(Rect contentRectOnScreen) {
        if (isShowing() && this.popupWindow.isShowing()) {
            cancelOverflowAnimations();
            refreshCoordinatesAndOverflowDirection(contentRectOnScreen);
            preparePopupContent();
            recalCoordsOnWindowX();
            PopupWindow popupWindow = this.popupWindow;
            Point point = this.coordsOnWindow;
            popupWindow.update(point.x, point.y, popupWindow.getWidth(), this.popupWindow.getHeight());
            notifyToolbarPositionChanged();
        }
    }

    private final void updateOverflowHeight(int suggestedHeight) {
        if (hasOverflow()) {
            int iCalculateOverflowHeight = calculateOverflowHeight((suggestedHeight - this.overflowButtonSize.getHeight()) / this.lineHeight);
            if (iCalculateOverflowHeight <= suggestedHeight) {
                suggestedHeight = iCalculateOverflowHeight;
            }
            Size size = this.overflowPanelSize;
            AbstractC6405j.m14275c(size);
            if (size.getHeight() != suggestedHeight) {
                Size size2 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size2);
                this.overflowPanelSize = new Size(size2.getWidth(), suggestedHeight);
            }
            OverflowPanel overflowPanel = this.overflowPanel;
            Size size3 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size3);
            ViewUtils.setSize(overflowPanel, size3);
            if (this.isOverflowOpen) {
                ViewGroup viewGroup = this.contentContainer;
                Size size4 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size4);
                ViewUtils.setSize(viewGroup, size4);
                if (this.openOverflowUpwards) {
                    Size size5 = this.overflowPanelSize;
                    AbstractC6405j.m14275c(size5);
                    int height = size5.getHeight() - suggestedHeight;
                    ViewGroup viewGroup2 = this.contentContainer;
                    float f11 = height;
                    viewGroup2.setY(viewGroup2.getY() + f11);
                    ImageButton imageButton = this.overflowButton;
                    imageButton.setY(imageButton.getY() - f11);
                }
            } else {
                ViewGroup viewGroup3 = this.contentContainer;
                Size size6 = this.mainPanelSize;
                AbstractC6405j.m14275c(size6);
                ViewUtils.setSize(viewGroup3, size6);
            }
            updatePopupSize();
        }
    }

    private final void updatePopupSize() {
        int iMax;
        Size size = this.mainPanelSize;
        int iMax2 = 0;
        if (size != null) {
            double d11 = 0;
            AbstractC6405j.m14275c(size);
            int iMax3 = (int) Math.max(d11, size.getWidth());
            Size size2 = this.mainPanelSize;
            AbstractC6405j.m14275c(size2);
            int iMax4 = (int) Math.max(d11, size2.getHeight());
            iMax2 = iMax3;
            iMax = iMax4;
        } else {
            iMax = 0;
        }
        Size size3 = this.overflowPanelSize;
        if (size3 != null) {
            AbstractC6405j.m14275c(size3);
            iMax2 = (int) Math.max(iMax2, size3.getWidth());
            double d12 = iMax;
            Size size4 = this.overflowPanelSize;
            AbstractC6405j.m14275c(size4);
            iMax = (int) Math.max(d12, size4.getHeight());
            Size size5 = this.mainPanelSize;
            if (size5 != null) {
                AbstractC6405j.m14275c(size5);
                int width = size5.getWidth();
                Size size6 = this.overflowPanelSize;
                AbstractC6405j.m14275c(size6);
                iMax2 += (int) Math.abs(width - size6.getWidth());
                Size size7 = this.mainPanelSize;
                AbstractC6405j.m14275c(size7);
                iMax = (iMax * 2) - size7.getHeight();
            }
        }
        this.popupWindow.setWidth((this.marginHorizontal * 2) + iMax2);
        this.popupWindow.setHeight((this.marginVertical * 2) + iMax);
        maybeComputeTransitionDurationScale();
    }

    public final View createMenuItemButton(Context context, MenuItem menuItem, boolean showIcon) {
        View viewInflate = LayoutInflater.from(context).inflate(C2139R.layout.popup_menu_button, (ViewGroup) null);
        if (menuItem != null) {
            AbstractC6405j.m14275c(viewInflate);
            updateMenuItemButton(viewInflate, menuItem, showIcon);
        }
        viewInflate.semSetHoverPopupType(0);
        return viewInflate;
    }

    public final void dismiss() {
        if (this.isDismissed) {
            return;
        }
        this.isHidden = false;
        this.isDismissed = true;
        this.animationHelper.runDismissAnimation();
        setZeroTouchableSurface();
        notifyToolbarPositionChanged();
    }

    public final Size getOverflowButtonSize() {
        return this.overflowButtonSize;
    }

    public final Size getOverflowPanelSize() {
        return this.overflowPanelSize;
    }

    public final Function3 getToolbarPositionListener() {
        return this.toolbarPositionListener;
    }

    public final void hide() {
        if (isShowing()) {
            this.isHidden = true;
            this.animationHelper.runHideAnimation();
            setZeroTouchableSurface();
            notifyToolbarPositionChanged();
        }
    }

    /* JADX INFO: renamed from: isDiscardTouch, reason: from getter */
    public final boolean getIsDiscardTouch() {
        return this.isDiscardTouch;
    }

    /* JADX INFO: renamed from: isDismissed, reason: from getter */
    public final boolean getIsDismissed() {
        return this.isDismissed;
    }

    /* JADX INFO: renamed from: isMovingStarted, reason: from getter */
    public final boolean getIsMovingStarted() {
        return this.isMovingStarted;
    }

    public final boolean isOverflowAnimating() {
        return this.animationHelper.isOverflowAnimating();
    }

    /* JADX INFO: renamed from: isScrolling, reason: from getter */
    public final boolean getIsScrolling() {
        return this.isScrolling;
    }

    public final boolean isShowing() {
        return (this.isDismissed || this.isHidden) ? false : true;
    }

    public final List<MenuItem> layoutMainPanelItems(List<MenuItem> menuItems, int toolbarWidth) {
        AbstractC6405j.m14278f(menuItems, "menuItems");
        this.mainPanel.removeAllViews();
        this.mainPanel.setPaddingRelative(0, 0, 0, 0);
        int i11 = toolbarWidth;
        int i12 = 0;
        int i13 = 0;
        while (i12 < menuItems.size() && menuItems.size() > i12) {
            C9949m c9949m = (C9949m) menuItems.get(i12);
            if (4 > i13) {
                AbstractC6405j.m14275c(c9949m);
                int i14 = c9949m.f40787y;
                if ((i14 & 2) == 2 || (i14 & 1) == 1) {
                    View viewCreateMenuItemButton = createMenuItemButton(this.context, c9949m, true);
                    int i15 = this.menuSidePadding;
                    if (i13 == 0) {
                        i15 = this.menuFirstLastSidePadding;
                    }
                    viewCreateMenuItemButton.setPaddingRelative(i15, viewCreateMenuItemButton.getPaddingTop(), viewCreateMenuItemButton.getPaddingEnd(), viewCreateMenuItemButton.getPaddingBottom());
                    boolean z9 = menuItems.size() == 1;
                    if (z9) {
                        viewCreateMenuItemButton.setPaddingRelative(viewCreateMenuItemButton.getPaddingStart(), viewCreateMenuItemButton.getPaddingTop(), this.menuFirstLastSidePadding, viewCreateMenuItemButton.getPaddingBottom());
                    }
                    viewCreateMenuItemButton.measure(0, 0);
                    int iMin = (int) Math.min(viewCreateMenuItemButton.getMeasuredWidth(), toolbarWidth);
                    boolean z11 = iMin <= i11 - this.overflowButtonSize.getWidth();
                    boolean z12 = z9 && iMin <= i11;
                    if (!z11 && !z12) {
                        break;
                    }
                    this.menuHelper.setButtonTagAndClickListener(viewCreateMenuItemButton, c9949m);
                    viewCreateMenuItemButton.setTooltipText(c9949m.f40780r);
                    this.mainPanel.addView(viewCreateMenuItemButton);
                    ViewGroup.LayoutParams layoutParams = viewCreateMenuItemButton.getLayoutParams();
                    layoutParams.width = iMin;
                    viewCreateMenuItemButton.setLayoutParams(layoutParams);
                    i11 -= iMin;
                    menuItems.remove(i12);
                    i13++;
                } else {
                    i12++;
                }
            } else {
                break;
            }
        }
        if (!menuItems.isEmpty()) {
            ViewGroup viewGroup = this.mainPanel;
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (childAt != null) {
                int paddingEnd = childAt.getPaddingEnd();
                childAt.setPaddingRelative(childAt.getPaddingStart(), childAt.getPaddingTop(), paddingEnd * 2, childAt.getPaddingBottom());
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                layoutParams2.width += paddingEnd;
                childAt.setLayoutParams(layoutParams2);
                this.mainPanel.addView(this.dividerVertical);
            }
            this.mainPanel.setPaddingRelative(0, 0, this.overflowButtonSize.getWidth(), 0);
        }
        this.mainPanelSize = ViewUtils.measure(this.mainPanel);
        return menuItems;
    }

    public final void onDetachFromWindow() {
        this.animationHelper.cancelAnimation();
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
        this.lastNotifiedToolbarRect = null;
        Function3 function3 = this.toolbarPositionListener;
        if (function3 != null) {
            function3.invoke(null, null, Boolean.FALSE);
        }
    }

    public final void setDiscardTouch(boolean z9) {
        this.isDiscardTouch = z9;
    }

    public final void setFlexMode(boolean value) {
        this.isFlexMode = value;
    }

    public final void setMenuTitleColor(int color) {
        this.menuTitleColor = Integer.valueOf(color);
    }

    public final void setMovingStarted(boolean z9) {
        this.isMovingStarted = z9;
    }

    public final void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener clickListener) {
        this.menuHelper.setOnMenuItemClickListener(clickListener);
    }

    public final void setOverflowPanelSize(Size size) {
        this.overflowPanelSize = size;
    }

    public final void setScrolling(boolean z9) {
        this.isScrolling = z9;
    }

    public final void setSuggestedWidth(int width) {
        this.widthChanged = ((double) ((int) Math.abs((double) (width - this.suggestedWidth)))) > ((double) this.suggestedWidth) * 0.2d;
        this.suggestedWidth = width;
    }

    public final void setToolbarActionListener(ToolbarActionListener listener) {
        this.menuHelper.setToolbarActionListener(listener);
    }

    public final void setToolbarMenuItem(List<ToolbarMenuItem> list) {
        AbstractC6405j.m14278f(list, "list");
        this.menuHelper.setToolbarMenuItem(list);
    }

    public final void setToolbarPositionListener(Function3 function3) {
        this.toolbarPositionListener = function3;
    }

    public final void setWidthChanged(boolean value) {
        this.widthChanged = value;
    }

    public final void show(List<MenuItem> menuItemList, MenuItem.OnMenuItemClickListener menuItemClickListener, Rect contentRect) {
        AbstractC6405j.m14278f(menuItemList, "menuItemList");
        AbstractC6405j.m14278f(contentRect, "contentRect");
        if (this.menuHelper.isLayoutRequired(menuItemList) || this.widthChanged) {
            dismiss();
            layoutMenuItems(menuItemList, menuItemClickListener, this.suggestedWidth);
        } else {
            this.menuHelper.updateMenuItems(menuItemList, menuItemClickListener);
        }
        if (!isShowing()) {
            show(contentRect);
        } else if (!AbstractC6405j.m14274b(this.previousContentRect, contentRect)) {
            updateCoordinates(contentRect);
        }
        this.widthChanged = false;
        this.previousContentRect.set(contentRect);
    }

    public final void updateMenuItemButton(View menuItemButton, MenuItem menuItem, boolean showIcon) {
        AbstractC6405j.m14278f(menuItemButton, "menuItemButton");
        AbstractC6405j.m14278f(menuItem, "menuItem");
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_icon_text_spacing);
        TextView textView = (TextView) menuItemButton.findViewById(C2139R.id.floating_toolbar_menu_item_text);
        textView.setEllipsize(null);
        if (TextUtils.isEmpty(menuItem.getTitle())) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(menuItem.getTitle());
            Integer num = this.menuTitleColor;
            if (num != null) {
                AbstractC6405j.m14275c(num);
                textView.setTextColor(num.intValue());
            }
        }
        ImageView imageView = (ImageView) menuItemButton.findViewById(C2139R.id.floating_toolbar_menu_item_image);
        if (menuItem.getIcon() == null || !showIcon) {
            imageView.setVisibility(8);
            textView.setPaddingRelative(0, 0, 0, 0);
        } else {
            imageView.setVisibility(0);
            imageView.setImageDrawable(menuItem.getIcon());
            textView.setPaddingRelative(dimensionPixelSize, 0, 0, 0);
        }
        CharSequence contentDescription = menuItem.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            menuItemButton.setContentDescription(menuItem.getTitle());
        } else {
            menuItemButton.setContentDescription(contentDescription);
        }
    }

    private final void show(Rect contentRectOnScreen) {
        View view = this.parentRoot;
        if (view != null) {
            view.addOnAttachStateChangeListener(this.onAnchorRootDetachedListener);
        }
        this.isHidden = false;
        this.isDismissed = false;
        cancelOverflowAnimations();
        this.animationHelper.runShowAnimation();
        refreshCoordinatesAndOverflowDirection(contentRectOnScreen);
        preparePopupContent();
        recalCoordsOnWindowX();
        PopupWindow popupWindow = this.popupWindow;
        View view2 = this.parent;
        Point point = this.coordsOnWindow;
        popupWindow.showAtLocation(view2, 0, point.x, point.y);
        setTouchableSurfaceInsetsComputer();
        requestAccessibilityFocusForFirstAction();
        notifyToolbarPositionChanged();
    }
}
