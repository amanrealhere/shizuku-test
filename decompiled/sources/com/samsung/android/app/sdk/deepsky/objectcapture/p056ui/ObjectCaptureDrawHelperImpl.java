package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.view.Display;
import android.view.HapticFeedbackConstants;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.FileProvider;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.MaskedObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.multi.MultiObjectViewManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.data.ImageInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.data.SelectableObject;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DeviceType;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.BitmapUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.RectUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.GPPServiceSession;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.IPServiceSession;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.MotionClipperData;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.MotionClipperListener;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.VideoClipper;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.VideoData;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7333p;
import p015ak.C0270e;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 Þ\u00012\u00020\u0001:\u0002Þ\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u0007H\u0016J\u0010\u0010]\u001a\u00020[2\u0006\u0010^\u001a\u000201H\u0016J\u0010\u0010_\u001a\u00020[2\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010`\u001a\u00020[2\u0006\u00104\u001a\u000203H\u0016J\b\u0010a\u001a\u00020[H\u0002J\u0010\u0010b\u001a\u00020[2\u0006\u0010c\u001a\u000201H\u0002J\b\u0010d\u001a\u00020\u0016H\u0017J\u0010\u0010e\u001a\u00020[2\u0006\u0010c\u001a\u000201H\u0002J\u0018\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020h2\u0006\u0010c\u001a\u000201H\u0002J\b\u0010i\u001a\u00020jH\u0002J\u0018\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u0002032\u0006\u0010n\u001a\u000203H\u0002J\u0018\u0010o\u001a\u0002032\u0006\u0010m\u001a\u0002032\u0006\u0010n\u001a\u000203H\u0002J\b\u0010p\u001a\u00020\u000fH\u0016J\u0018\u0010p\u001a\u0002032\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0016J\u0018\u0010q\u001a\u00020\u000f2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0002J0\u0010r\u001a\u00020[2\u0006\u0010s\u001a\u00020j2\u0006\u0010t\u001a\u00020j2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u0002012\u0006\u0010u\u001a\u00020lH\u0002J\b\u0010v\u001a\u00020[H\u0002J\u0018\u0010w\u001a\u00020\u000f2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0016J\u0018\u0010x\u001a\u00020[2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0002J\u0018\u0010y\u001a\u00020[2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0002J \u0010w\u001a\u00020\u000f2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u0002012\u0006\u0010z\u001a\u00020\u000fH\u0002J\b\u0010{\u001a\u00020[H\u0002J\b\u0010|\u001a\u00020[H\u0003J\b\u0010}\u001a\u00020\u000fH\u0016J\u0018\u0010}\u001a\u00020\u000f2\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0016J+\u0010~\u001a\u00020[2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u0002032\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020\u0018H\u0016J\u0019\u0010\u0083\u0001\u001a\u0002032\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0016J\u0012\u0010\u0084\u0001\u001a\u00020[2\u0007\u0010\u0085\u0001\u001a\u00020\u000fH\u0016J\t\u0010\u0086\u0001\u001a\u00020[H\u0002J\u0013\u0010\u0087\u0001\u001a\u00020[2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0017J\u0012\u0010\u008a\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020AH\u0016J\t\u0010\u008c\u0001\u001a\u00020[H\u0002J\u0013\u0010\u008d\u0001\u001a\u00020[2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0002J\u0013\u0010\u0090\u0001\u001a\u00020\u000f2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0002J\t\u0010\u0091\u0001\u001a\u00020[H\u0002J\u0013\u0010\u0092\u0001\u001a\u00020\u000f2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\u001b\u0010\u0093\u0001\u001a\u0002032\u0007\u0010\u0094\u0001\u001a\u00020 2\u0007\u0010\u0095\u0001\u001a\u00020 H\u0002J\t\u0010\u0096\u0001\u001a\u00020\u000fH\u0002J\u0011\u0010\u0097\u0001\u001a\u00020[2\u0006\u0010z\u001a\u00020\u000fH\u0002J\u0007\u0010\u0098\u0001\u001a\u00020[J\t\u0010\u0099\u0001\u001a\u00020[H\u0002J\t\u0010\u009a\u0001\u001a\u00020[H\u0002J\t\u0010\u009b\u0001\u001a\u00020[H\u0002J\t\u0010\u009c\u0001\u001a\u00020[H\u0016J\t\u0010\u009d\u0001\u001a\u00020[H\u0016J\t\u0010\u009e\u0001\u001a\u00020[H\u0016J\u0011\u0010\u009f\u0001\u001a\u00020[2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000b\u0010 \u0001\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u009f\u0001\u001a\u00020[2\u0007\u0010¡\u0001\u001a\u00020$H\u0016J\u0010\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020$0£\u0001H\u0016J!\u0010¤\u0001\u001a\u00020[2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010m\u001a\u0002012\u0006\u0010n\u001a\u000201H\u0002J\u001b\u0010¥\u0001\u001a\u00020[2\u0007\u0010¦\u0001\u001a\u00020\u00162\u0007\u0010§\u0001\u001a\u00020\u000fH\u0017J\u0012\u0010¥\u0001\u001a\u00020[2\u0007\u0010¦\u0001\u001a\u00020\u0016H\u0016J\u001c\u0010¥\u0001\u001a\u00020[2\u0007\u0010¦\u0001\u001a\u00020\u00162\b\u0010X\u001a\u0004\u0018\u00010YH\u0016J\u0012\u0010¨\u0001\u001a\u00020[2\u0007\u0010©\u0001\u001a\u00020jH\u0016J\u0012\u0010ª\u0001\u001a\u00020[2\u0007\u0010«\u0001\u001a\u00020\u000fH\u0016J\u0011\u0010¬\u0001\u001a\u00020[2\u0006\u0010+\u001a\u00020\u000fH\u0016J\u0011\u0010\u00ad\u0001\u001a\u00020[2\u0006\u0010z\u001a\u00020\u000fH\u0002J\u0012\u0010®\u0001\u001a\u00020[2\u0007\u0010©\u0001\u001a\u00020jH\u0016J\t\u0010¯\u0001\u001a\u00020[H\u0002J\t\u0010°\u0001\u001a\u00020[H\u0016J\t\u0010±\u0001\u001a\u00020[H\u0016J\t\u0010²\u0001\u001a\u00020[H\u0016J\t\u0010³\u0001\u001a\u00020\u0018H\u0016J\u0011\u0010´\u0001\u001a\u00020[2\u0006\u0010z\u001a\u00020\u000fH\u0002J\u0013\u0010µ\u0001\u001a\u00020[2\b\u0010¶\u0001\u001a\u00030·\u0001H\u0002J\u001c\u0010¸\u0001\u001a\u0004\u0018\u00010Y2\b\u0010¶\u0001\u001a\u00030·\u0001H\u0082@¢\u0006\u0003\u0010¹\u0001J\t\u0010º\u0001\u001a\u00020[H\u0002J\t\u0010½\u0001\u001a\u00020[H\u0002J\n\u0010¾\u0001\u001a\u00030¿\u0001H\u0016J\u0013\u0010À\u0001\u001a\u00020[2\b\u0010Á\u0001\u001a\u00030Â\u0001H\u0016J\u0013\u0010Ã\u0001\u001a\u00020[2\b\u0010Ä\u0001\u001a\u00030Å\u0001H\u0016J\u0012\u0010Æ\u0001\u001a\u00020[2\u0007\u0010Ç\u0001\u001a\u000203H\u0016J\u0010\u0010)\u001a\u00020[2\u0006\u0010)\u001a\u00020\u000fH\u0016J\u0012\u0010È\u0001\u001a\u00020[2\u0007\u0010É\u0001\u001a\u00020\u000bH\u0016J\u0012\u0010Ê\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020\rH\u0016J\b\u0010*\u001a\u00020\u000fH\u0016J\u0013\u0010Ë\u0001\u001a\u00020[2\b\u0010\u008b\u0001\u001a\u00030Ì\u0001H\u0016J\t\u0010Í\u0001\u001a\u00020[H\u0016J'\u0010Î\u0001\u001a\u00020[2\u0016\u0010Ï\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030Ñ\u00010Ð\u0001\"\u00030Ñ\u0001H\u0016¢\u0006\u0003\u0010Ò\u0001J\u001d\u0010Ó\u0001\u001a\u00020[2\b\u0010Ô\u0001\u001a\u00030Õ\u00012\b\u0010Ö\u0001\u001a\u00030×\u0001H\u0016J'\u0010Ø\u0001\u001a\u00020[2\b\u0010Ô\u0001\u001a\u00030Õ\u00012\b\u0010Ù\u0001\u001a\u00030Ú\u00012\b\u0010Û\u0001\u001a\u00030×\u0001H\u0002J\t\u0010Ü\u0001\u001a\u00020\u000fH\u0016J\u0012\u0010Ý\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020CH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010»\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001¨\u0006ß\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureDrawHelperImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "view", "Landroid/view/ViewGroup;", "objectCaptureToolbar", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureToolbar;", "customMenu", "Landroid/view/Menu;", "customMenuItemClickListener", "Landroid/view/MenuItem$OnMenuItemClickListener;", "needToInit", "", "paintFillClear", "Landroid/graphics/Paint;", "objectResult", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "hitObject", "objectCaptureBitmap", "Landroid/graphics/Bitmap;", "objectInitRect", "Landroid/graphics/Rect;", "objectRectForDndInScreen", "scaledObjectRectInScreen", "objectCaptureBitmapDrawable", "Landroid/graphics/drawable/BitmapDrawable;", "imageInfo", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/data/ImageInfo;", "centerOffset", "Landroid/graphics/Point;", "viewRect", "maskedObjects", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "ArcSoftResult", "selectionStarted", "dimRemoving", "isImageScale", "useDefaultMenu", "isSelectAll", "isFlexMode", "isSelectionMode", "useOutGlowLayerView", "useParticleLayerView", "underLinePaint", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "", "scaleState", "", "translationState", "onScaleOrTranslation", "lastTouchPoint", "longDownPoint", "toolbarTouchPoint", "lastTranslatePoint", "dragTouchSlopSquare", "dragStarted", "objectCaptureView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureView;", "dimView", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/DimView;", "dragListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnStartDragListener;", "moveClipListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper$OnMoveClipListener;", "videoClipper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoClipper;", "gppServiceSession", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/GPPServiceSession;", "ipServiceSession", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/IPServiceSession;", "multiObjectViewManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/multi/MultiObjectViewManager;", "toolbarMenuManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuManager;", "toolbarActionManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionManager;", "showToolbarImmediately", "toolbarMaxWidth", "generateStickersCapsule", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/capsule/GenerateStickersCapsule;", "toolbarContentRect", "selectedObjectIndex", "selectableObject", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/data/SelectableObject;", "sourceUriForC2pa", "Landroid/net/Uri;", "init", "", "parentView", "setScaleFactor", WiggleAnimationConfig.KEY_SCALE, "setOnScaleState", "setOnTranslationState", "initInternal", "setInitialSelection", "ratio", "getObjectCaptureBitmap", "createObjectList", "makeSelectableObject", "objectInfo", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "calcTransformedRect", "Landroid/graphics/RectF;", "calcTransformedTouchPoint", "", "x", "y", "setNewSelectObject", "isObjectSelected", "isValidObject", "pointTransform", "src", "dst", "out", "calcObjectRectForDnd", "startObjectCaptureByLongClick", "startMergedObjectCapture", "updateScaledObject", "byButton", "updateScaledObjectRectInScreen", "playDndFeedbacks", "startObjectCaptureByButton", "startObjectCaptureByResult", "index", "point", "Landroid/graphics/PointF;", "cropRect", "startObjectCaptureByTap", "setShowToolbarImmediately", "immediately", "setDimView", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "setOnStartDragListener", "listener", "calcCaptureImageScaleFactor", "initTouchVariables", "event", "Landroid/view/MotionEvent;", "onTouchDown", "clearSelection", "handleTouchEvent", "getDistance", TextConst.KEY_PARAM_SOURCE, "target", "isOnScaleOrTranslation", "showObjectCaptureResult", "clearObjectCaptureView", "resetToolbar", "clearView", "clearMembersToHandleTouch", "clearObjectCapture", "clearMaskedObjectResult", "clearDimView", "setObjectResult", "getObjectResult", "maskedObjectResult", "getMaskedObjectResult", "", "updateObjectResult", "setBitmap", "bitmap", "isScale", "setBitmapRect", ImageConst.KEY_RECT, "setAnimatedBitmapInfo", "isAnimated", "setFlexMode", "initObjectSelection", "updateObjectRect", "updateImageInfo", "dismissToolbar", "hideToolbar", "showToolbar", "getObjectCaptureViewRect", "showToolbarInternal", "prepareGenerateStickersCapsule", "activity", "Landroid/app/Activity;", "createSourceImageUriForDesignStudio", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareObjectCaptureToolbar", "isEnableSelectAllMenu", "()Z", "prepareToolbarActionManager", "createToolbarMenuBuilder", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu$Builder;", "setToolbarMenu", "toolbarMenu", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu;", "setDeviceType", EternalContract.EXTRA_DEVICE_TYPE, "Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DeviceType;", "setToolbarMaxWidth", IParameterKey.SRC_WIDTH, "addToolbarMenu", ExternalSettingsProvider.EXTRA_MENU, "setToolbarOnMenuItemClickListener", "connectMotionClipperSession", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperListener;", "disconnectMotionClipperSession", "setLayerView", "type", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/LayerType;", "([Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/LayerType;)V", "generateGif", "data", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperData;", "stickerPath", "", "runMotionClipper", "videoData", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "stickerID", "isVideoClippingSupported", "setOnMoveClipListener", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCaptureDrawHelperImpl implements ObjectCaptureDrawHelper {
    public static final int SCALE_STATE_NONE = 0;
    public static final int SCALE_STATE_PROGRESS = 1;
    private static final String TAG = "ObjectCaptureDrawHelperImpl";
    private ObjectResult ArcSoftResult;
    private final Point centerOffset;
    private final Context context;
    private Menu customMenu;
    private MenuItem.OnMenuItemClickListener customMenuItemClickListener;
    private boolean dimRemoving;
    private DimView dimView;
    private ObjectCaptureDrawHelper.OnStartDragListener dragListener;
    private boolean dragStarted;
    private float dragTouchSlopSquare;
    private GenerateStickersCapsule generateStickersCapsule;
    private GPPServiceSession gppServiceSession;
    private boolean hitObject;
    private ImageInfo imageInfo;
    private IPServiceSession ipServiceSession;
    private boolean isFlexMode;
    private boolean isImageScale;
    private boolean isSelectAll;
    private boolean isSelectionMode;
    private final Point lastTouchPoint;
    private final Point lastTranslatePoint;
    private final Point longDownPoint;
    private List<MaskedObjectResult> maskedObjects;
    private ObjectCaptureDrawHelper.OnMoveClipListener moveClipListener;
    private MultiObjectViewManager multiObjectViewManager;
    private boolean needToInit;
    private Bitmap objectCaptureBitmap;
    private final BitmapDrawable objectCaptureBitmapDrawable;
    private ObjectCaptureToolbar objectCaptureToolbar;
    private ObjectCaptureView objectCaptureView;
    private Rect objectInitRect;
    private Rect objectRectForDndInScreen;
    private ObjectResult objectResult;
    private boolean onScaleOrTranslation;
    private final Paint paintFillClear;
    private float scaleFactor;
    private int scaleState;
    private Rect scaledObjectRectInScreen;
    private SelectableObject selectableObject;
    private int selectedObjectIndex;
    private boolean selectionStarted;
    private boolean showToolbarImmediately;
    private Uri sourceUriForC2pa;
    private ToolbarActionManager toolbarActionManager;
    private Rect toolbarContentRect;
    private int toolbarMaxWidth;
    private ToolbarMenuManager toolbarMenuManager;
    private final Point toolbarTouchPoint;
    private int translationState;
    private Paint underLinePaint;
    private boolean useDefaultMenu;
    private boolean useOutGlowLayerView;
    private boolean useParticleLayerView;
    private final VideoClipper videoClipper;
    private ViewGroup view;
    private final Rect viewRect;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static float captureImageScaleFactor = 0.5f;

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCaptureDrawHelperImpl$Companion;", "", "<init>", "()V", "TAG", "", "SCALE_STATE_NONE", "", "getSCALE_STATE_NONE$annotations", "SCALE_STATE_PROGRESS", "getSCALE_STATE_PROGRESS$annotations", "captureImageScaleFactor", "", "applyRatioAndOffsetToPoints", "", "Landroid/graphics/Point;", "points", "ratio", "offset", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Point> applyRatioAndOffsetToPoints(List<? extends Point> points, float ratio, Point offset) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(points, 10));
            for (Point point : points) {
                arrayList.add(new Point((int) ((point.x * ratio) + offset.x + 0.5f), (int) ((point.y * ratio) + offset.y + 0.5f)));
            }
            return arrayList;
        }

        @InterfaceC6854c
        public static /* synthetic */ void getSCALE_STATE_NONE$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getSCALE_STATE_PROGRESS$annotations() {
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayerType.values().length];
            try {
                iArr[LayerType.OUT_GLOW_LAYER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayerType.PARTICLE_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl$createSourceImageUriForDesignStudio$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl", m18691f = "ObjectCaptureDrawHelperImpl.kt", m18692l = {1351}, m18693m = "createSourceImageUriForDesignStudio")
    public static final class C21451 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21451(Continuation<? super C21451> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ObjectCaptureDrawHelperImpl.this.createSourceImageUriForDesignStudio(null, this);
        }
    }

    public ObjectCaptureDrawHelperImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.needToInit = true;
        this.paintFillClear = new Paint(1);
        this.objectRectForDndInScreen = new Rect();
        this.imageInfo = new ImageInfo(null, null, 0, 0, 0.0f, 31, null);
        this.centerOffset = new Point(0, 0);
        this.viewRect = new Rect();
        this.maskedObjects = new ArrayList();
        this.isImageScale = true;
        this.useDefaultMenu = true;
        this.scaleFactor = 1.0f;
        this.lastTouchPoint = new Point(0, 0);
        this.longDownPoint = new Point(0, 0);
        this.toolbarTouchPoint = new Point(0, 0);
        this.lastTranslatePoint = new Point(0, 0);
        this.dragTouchSlopSquare = 2500.0f;
        this.videoClipper = new VideoClipper();
        this.showToolbarImmediately = true;
        this.selectedObjectIndex = -1;
        LibLogger.m5249d(TAG, "create ObjectCaptureDrawHelperImpl context=" + context);
        this.context = context;
    }

    private final void calcCaptureImageScaleFactor() {
        int i11;
        int i12;
        float f11;
        float f12;
        float f13;
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        Object systemService = viewGroup.getContext().getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getRealSize(point);
        defaultDisplay.getSize(point2);
        Rect rect = this.scaledObjectRectInScreen;
        AbstractC6405j.m14275c(rect);
        int iWidth = rect.width();
        Rect rect2 = this.scaledObjectRectInScreen;
        AbstractC6405j.m14275c(rect2);
        int iHeight = rect2.height();
        captureImageScaleFactor = 0.99f;
        if (defaultDisplay.getRotation() == 0 || defaultDisplay.getRotation() == 2) {
            i11 = point.x / 2;
            i12 = (int) (point2.y * 0.25f);
            f11 = point.y;
            f12 = 0.2f;
        } else {
            f12 = 0.4f;
            i11 = (int) (point.x * 0.4f);
            i12 = (int) (point2.y * 0.4f);
            f11 = point.y;
        }
        int i13 = (int) (f11 * f12);
        if (i13 > iHeight) {
            i13 = iHeight;
        }
        if (iHeight > i12) {
            if (i12 < i13) {
                f13 = i13 / iHeight;
                LibLogger.m5252i(TAG, "1. captureImageScaleFactor: " + f13);
            } else {
                f13 = i12 / iHeight;
                LibLogger.m5252i(TAG, "2. captureImageScaleFactor: " + f13);
            }
            int i14 = (int) (iWidth * f13);
            if (i14 > i11) {
                float f14 = (i11 / i14) * f13;
                captureImageScaleFactor = f14;
                LibLogger.m5252i(TAG, "3. captureImageScaleFactor: " + f14);
            } else {
                captureImageScaleFactor = f13;
                LibLogger.m5252i(TAG, "4. captureImageScaleFactor: " + f13);
            }
        } else if (iWidth > i11) {
            float f15 = i11 / iWidth;
            captureImageScaleFactor = f15;
            LibLogger.m5252i(TAG, "5. captureImageScaleFactor: " + f15);
        }
        if (captureImageScaleFactor == 1.0f) {
            captureImageScaleFactor = 0.99f;
        }
    }

    private final void calcObjectRectForDnd() {
        int[] iArr = new int[2];
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        LibLogger.m5252i(TAG, AbstractC6317a.m14167k("calcObjectRectForDnd: view.getLocationInWindow = [", ArcCommonLog.TAG_COMMA, "]", i11, i12));
        LibLogger.m5252i(TAG, "calcObjectRectForDnd: objectInitRect = " + this.objectInitRect);
        RectUtil rectUtil = RectUtil.INSTANCE;
        Rect rect = this.objectInitRect;
        AbstractC6405j.m14275c(rect);
        Rect scaledRect = rectUtil.getScaledRect(rect, this.scaleFactor, i11 + 0.5f, i12 + 0.5f);
        this.objectRectForDndInScreen = scaledRect;
        LibLogger.m5252i(TAG, "calcObjectRectForDnd: #1 objectRectForDndInScreen = " + scaledRect);
        Context context = this.context;
        if (context instanceof Activity) {
            View decorView = ((Activity) context).getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            int dimensionPixelSize = ((Activity) this.context).getResources().getDimensionPixelSize(C2139R.dimen.extra_space_for_shadow);
            int[] iArr2 = new int[2];
            decorView.getLocationOnScreen(iArr2);
            LibLogger.m5252i(TAG, AbstractC6317a.m14167k("calcObjectRectForDnd: decor.getLocationOnScreen = [", ArcCommonLog.TAG_COMMA, "]", iArr2[0], iArr2[1]));
            Rect rect2 = this.objectRectForDndInScreen;
            int i13 = rect2.left;
            int i14 = iArr2[0];
            float f11 = dimensionPixelSize;
            float f12 = this.scaleFactor;
            float f13 = 2;
            rect2.left = (i14 - ((int) (((f11 * f12) / f13) + 0.5f))) + i13;
            int i15 = rect2.top;
            int i16 = iArr2[1];
            rect2.top = (i16 - ((int) (((f11 * f12) / f13) + 0.5f))) + i15;
            rect2.right = i14 + ((int) (((f11 * f12) / f13) + 0.5f)) + rect2.right;
            rect2.bottom = i16 + ((int) (((f11 * f12) / f13) + 0.5f)) + rect2.bottom;
            LibLogger.m5252i(TAG, "calcObjectRectForDnd: #2 objectRectForDndInScreen = " + rect2);
        }
    }

    private final RectF calcTransformedRect() {
        int[] iArr = new int[2];
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int imageHeight = this.imageInfo.getImageHeight();
        float imageRatio = this.imageInfo.getImageRatio();
        RectF bitmapRectInScreen = this.imageInfo.getBitmapRectInScreen();
        RectF rectF = new RectF(0.0f, 0.0f, bitmapRectInScreen.width() / imageRatio, ((2 * bitmapRectInScreen.bottom) / imageRatio) + imageHeight);
        ViewGroup viewGroup2 = this.view;
        AbstractC6405j.m14275c(viewGroup2);
        float left = viewGroup2.getLeft();
        ViewGroup viewGroup3 = this.view;
        AbstractC6405j.m14275c(viewGroup3);
        float top = viewGroup3.getTop();
        ViewGroup viewGroup4 = this.view;
        AbstractC6405j.m14275c(viewGroup4);
        float right = viewGroup4.getRight();
        ViewGroup viewGroup5 = this.view;
        AbstractC6405j.m14275c(viewGroup5);
        RectF rectF2 = new RectF(left, top, right, viewGroup5.getBottom());
        RectUtil rectUtil = RectUtil.INSTANCE;
        float f11 = i11;
        float f12 = i12;
        RectF scaledRect = rectUtil.getScaledRect(bitmapRectInScreen, this.scaleFactor, f11, f12);
        RectF scaledRect2 = rectUtil.getScaledRect(rectF2, this.scaleFactor, f11, f12);
        RectF rectF3 = new RectF();
        rectF3.setIntersect(rectF2, scaledRect);
        float[] fArr = new float[2];
        float[] fArr2 = new float[2];
        pointTransform(scaledRect2, rectF, rectF3.left, rectF3.top, fArr);
        pointTransform(scaledRect2, rectF, rectF3.right, rectF3.bottom, fArr2);
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = bitmapRectInScreen.bottom;
        return new RectF(f13, f14 - (f15 / imageRatio), f13, fArr2[1] - (f15 / imageRatio));
    }

    private final float[] calcTransformedTouchPoint(int x2, int y6) {
        float[] fArr = new float[2];
        pointTransform(this.imageInfo.getBitmapRectInScreen(), new RectF(0.0f, 0.0f, this.imageInfo.getImageWidth(), this.imageInfo.getImageHeight()), x2, y6, fArr);
        return fArr;
    }

    private final void clearMembersToHandleTouch() {
        this.selectionStarted = false;
        this.lastTranslatePoint.set(0, 0);
    }

    private final void clearSelection() {
        clearObjectCaptureView();
        this.selectedObjectIndex = -1;
        this.selectionStarted = false;
        this.hitObject = false;
    }

    private final void clearView() {
        if (this.objectCaptureView == null || this.view == null) {
            return;
        }
        LibLogger.m5252i(TAG, "clearObjectCaptureView: removeView objectCaptureView");
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14276d(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        viewGroup.removeView(this.objectCaptureView);
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.recycleBitmap();
        }
        this.objectCaptureView = null;
    }

    private final void createObjectList(float ratio) {
        Bitmap bitmap;
        SelectableObject selectableObject = this.selectableObject;
        if (selectableObject != null && (bitmap = selectableObject.getBitmap()) != null) {
            bitmap.recycle();
        }
        this.selectableObject = null;
        ObjectResult objectResult = this.objectResult;
        if (objectResult != null) {
            updateObjectResult(objectResult, -1.0f, -1.0f);
            makeSelectableObject(objectResult.getOutput(), ratio);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createSourceImageUriForDesignStudio(Activity activity, Continuation<? super Uri> continuation) throws Throwable {
        C21451 c21451;
        SelectableObject selectableObject;
        String str;
        if (continuation instanceof C21451) {
            c21451 = (C21451) continuation;
            int i11 = c21451.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21451.label = i11 - Integer.MIN_VALUE;
            } else {
                c21451 = new C21451(continuation);
            }
        } else {
            c21451 = new C21451(continuation);
        }
        Object objM2355M = c21451.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c21451.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            Bitmap bitmap = this.objectCaptureBitmap;
            if (bitmap == null) {
                selectableObject = this.selectableObject;
                if (selectableObject != null || (bitmap = selectableObject.getBitmap()) == null || bitmap.isRecycled()) {
                    bitmap = null;
                }
            } else {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap == null) {
                    selectableObject = this.selectableObject;
                    if (selectableObject != null) {
                        bitmap = null;
                    } else {
                        bitmap = null;
                    }
                }
            }
            if (bitmap == null) {
                LibLogger.m5250e(TAG, "createSourceImageUriForDesignStudio: no clipped bitmap");
                return null;
            }
            ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
            if (toolbarMenuManager == null) {
                LibLogger.m5250e(TAG, "createSourceImageUriForDesignStudio: no toolbarMenuManager");
                return null;
            }
            String fileProviderAuthority = toolbarMenuManager.getFileProviderAuthority();
            if (fileProviderAuthority.length() == 0) {
                LibLogger.m5250e(TAG, "createSourceImageUriForDesignStudio: no FileProvider authority");
                return null;
            }
            Uri uri = this.sourceUriForC2pa;
            C6237f c6237f = AbstractC0899k0.f3948a;
            C2146xc6dae5e8 c2146xc6dae5e8 = new C2146xc6dae5e8(toolbarMenuManager, bitmap, uri, null);
            c21451.L$0 = activity;
            c21451.L$1 = fileProviderAuthority;
            c21451.label = 1;
            objM2355M = AbstractC0878d0.m2355M(c6237f, c2146xc6dae5e8, c21451);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
            str = fileProviderAuthority;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c21451.L$1;
            activity = (Activity) c21451.L$0;
            AbstractC11267qe.m20542b(objM2355M);
        }
        String str2 = (String) objM2355M;
        if (str2.length() == 0) {
            return null;
        }
        try {
            return FileProvider.m814d(activity, new File(str2), str);
        } catch (IllegalArgumentException e2) {
            LibLogger.m5250e(TAG, "createSourceImageUriForDesignStudio error : " + e2.getMessage());
            return null;
        }
    }

    private final int getDistance(Point source, Point target) {
        int i11 = source.x - target.x;
        int i12 = source.y - target.y;
        return (i12 * i12) + (i11 * i11);
    }

    private static final Unit handleTouchEvent$lambda$5(ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl, int i11, int i12, int i13, int i14) {
        objectCaptureDrawHelperImpl.longDownPoint.set(i11, i12);
        objectCaptureDrawHelperImpl.toolbarTouchPoint.set(i13, i14);
        return Unit.f28134a;
    }

    private final void initInternal() {
        if (!this.needToInit) {
            LibLogger.m5249d(TAG, hashCode() + "/init_skip");
            return;
        }
        LibLogger.m5249d(TAG, hashCode() + "/init");
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.setWillNotDraw(false);
        ViewGroup viewGroup2 = this.view;
        AbstractC6405j.m14275c(viewGroup2);
        viewGroup2.setLayerType(2, null);
        ViewGroup viewGroup3 = this.view;
        AbstractC6405j.m14275c(viewGroup3);
        viewGroup3.setLayoutDirection(0);
        this.paintFillClear.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paintFillClear.setStrokeJoin(Paint.Join.ROUND);
        this.paintFillClear.setStrokeCap(Paint.Cap.ROUND);
        this.paintFillClear.setAntiAlias(true);
        this.needToInit = false;
        Paint paint = new Paint();
        this.underLinePaint = paint;
        paint.setFlags(1);
    }

    private final void initObjectSelection(boolean byButton) {
        updateImageInfo();
        if (this.selectionStarted) {
            return;
        }
        if (!byButton) {
            this.selectionStarted = true;
        }
        setInitialSelection(this.imageInfo.getImageRatio());
    }

    private final void initTouchVariables(MotionEvent event) {
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        Point point = this.lastTouchPoint;
        point.x = x2;
        point.y = y6;
        Point point2 = this.longDownPoint;
        point2.x = x2;
        point2.y = y6;
        Point point3 = this.toolbarTouchPoint;
        point3.x = rawX;
        point3.y = rawY;
        Point point4 = this.lastTranslatePoint;
        point4.x = 0;
        point4.y = 0;
        this.dragStarted = false;
        this.onScaleOrTranslation = false;
    }

    private final boolean isEnableSelectAllMenu() {
        ObjectResult objectResult;
        boolean z9 = this.isSelectAll;
        ObjectResult objectResult2 = this.objectResult;
        LibLogger.m5249d(TAG, "isSelectAll : " + z9 + ", isSingleObject : " + (objectResult2 != null ? Boolean.valueOf(objectResult2.isSingleObject()) : null));
        return (this.isSelectAll || (objectResult = this.objectResult) == null || objectResult.isSingleObject()) ? false : true;
    }

    private final boolean isOnScaleOrTranslation() {
        return this.scaleState == 1 || this.translationState == 1;
    }

    private final boolean isValidObject(float x2, float y6) {
        RectF rectFCalcTransformedRect = calcTransformedRect();
        float[] fArrCalcTransformedTouchPoint = calcTransformedTouchPoint((int) x2, (int) y6);
        ObjectResult objectResult = this.objectResult;
        return (objectResult != null ? objectResult.findObjectIndexByPosition((int) fArrCalcTransformedTouchPoint[0], (int) fArrCalcTransformedTouchPoint[1], rectFCalcTransformedRect) : -1) != -1;
    }

    private final void makeSelectableObject(ObjectInfo objectInfo, float ratio) {
        Rect boundRect = objectInfo.getBoundRect();
        LibLogger.m5252i(TAG, "createObjectList: objectRect = " + boundRect);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Point());
        arrayList.add(new Point());
        ((Point) arrayList.get(0)).x = boundRect.left;
        ((Point) arrayList.get(0)).y = boundRect.top;
        ((Point) arrayList.get(1)).x = boundRect.right;
        ((Point) arrayList.get(1)).y = boundRect.bottom;
        Point[] pointArr = (Point[]) INSTANCE.applyRatioAndOffsetToPoints(arrayList, ratio, this.centerOffset).toArray(new Point[0]);
        Point point = pointArr[0];
        int i11 = point.x;
        int i12 = point.y;
        Point point2 = pointArr[1];
        Rect rect = new Rect(i11, i12, point2.x, point2.y);
        LibLogger.m5252i(TAG, "createObjectList: adjustedRect = " + rect);
        Bitmap objBitmap = objectInfo.getObjBitmap();
        Bitmap.Config config = objBitmap.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCopy = objBitmap.copy(config, true);
        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
        this.selectableObject = new SelectableObject(0, rect, bitmapCopy);
    }

    private final boolean onTouchDown(MotionEvent event) {
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("handleTouchEvent ACTION_DOWN x: ", " y: ", ", view : ", x2, y6);
        sbM8502s.append(objectCaptureView);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        initTouchVariables(event);
        resetToolbar();
        ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
        if (objectCaptureView2 != null) {
            objectCaptureView2.setTouchProcessing(true);
        }
        if (!isObjectSelected() || !isValidObject(event.getX(), event.getY())) {
            LibLogger.m5252i(TAG, "Object not selected");
            clearSelection();
            return false;
        }
        LibLogger.m5252i(TAG, "It's valid object");
        ObjectCaptureView objectCaptureView3 = this.objectCaptureView;
        if (objectCaptureView3 != null && objectCaptureView3.getDragging()) {
            LibLogger.m5252i(TAG, "Tap & Hold continues");
            this.selectedObjectIndex = -1;
            this.selectionStarted = false;
            this.hitObject = false;
            return false;
        }
        if (!this.isSelectAll && isObjectSelected(event.getX(), event.getY()) != this.selectedObjectIndex) {
            LibLogger.m5252i(TAG, "Other object selected");
            clearSelection();
            return false;
        }
        LibLogger.m5252i(TAG, "Already selected, same object is selected: " + this.selectedObjectIndex);
        updateScaledObject(event.getX(), event.getY());
        this.hitObject = true;
        this.selectionStarted = true;
        return true;
    }

    private final void playDndFeedbacks() {
        Object systemService = this.context.getSystemService("audio");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        ((AudioManager) systemService).playSoundEffect(106);
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.performHapticFeedback(HapticFeedbackConstants.semGetVibrationIndex(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC));
    }

    private final void pointTransform(RectF src, RectF dst, float x2, float y6, float[] out) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(src, dst, Matrix.ScaleToFit.CENTER);
        float[] fArr = {x2, y6};
        matrix.mapPoints(fArr);
        out[0] = fArr[0];
        out[1] = fArr[1];
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    private final void prepareGenerateStickersCapsule(Activity activity) {
        boolean z9;
        ToolbarMenuManager toolbarMenuManager;
        if (Rune.INSTANCE.getSUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR() && (toolbarMenuManager = this.toolbarMenuManager) != null) {
            z9 = toolbarMenuManager.isGenerateStickersEnabled() && DesignStudioLauncher.INSTANCE.isAvailable(activity);
        }
        if (z9 && this.generateStickersCapsule == null) {
            View decorView = activity.getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView, "getDecorView(...)");
            GenerateStickersCapsule generateStickersCapsule = new GenerateStickersCapsule(activity, decorView, new C0270e(2, activity, this));
            this.generateStickersCapsule = generateStickersCapsule;
            ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
            if (objectCaptureToolbar != null) {
                objectCaptureToolbar.setGenerateStickersCapsule(generateStickersCapsule);
                return;
            }
            return;
        }
        if (z9 || this.generateStickersCapsule == null) {
            return;
        }
        LibLogger.m5252i(TAG, "Generate stickers capsule is no longer available");
        ObjectCaptureToolbar objectCaptureToolbar2 = this.objectCaptureToolbar;
        if (objectCaptureToolbar2 != null) {
            objectCaptureToolbar2.setGenerateStickersCapsule(null);
        }
        this.generateStickersCapsule = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareGenerateStickersCapsule$lambda$7(Activity activity, ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl) {
        DesignStudioLauncher.INSTANCE.launchDesignStudio(activity, objectCaptureDrawHelperImpl.toolbarContentRect, new ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1(objectCaptureDrawHelperImpl, activity, null));
        return Unit.f28134a;
    }

    private final void prepareObjectCaptureToolbar() {
        ToolbarMenuManager toolbarMenuManager;
        ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
        if (objectCaptureToolbar != null) {
            objectCaptureToolbar.useDefaultMenu(this.useDefaultMenu);
            objectCaptureToolbar.updateFlexMode(this.isFlexMode);
            boolean z9 = this.useDefaultMenu;
            ToolbarMenuManager toolbarMenuManager2 = this.toolbarMenuManager;
            LibLogger.m5249d(TAG, "useDefaultMenu : " + z9 + ", toolbarMenuManager : " + toolbarMenuManager2 + ", hasToolbarMenu : " + (toolbarMenuManager2 != null ? Boolean.valueOf(toolbarMenuManager2.hasToolbarMenu()) : null));
            if (!this.useDefaultMenu && (toolbarMenuManager = this.toolbarMenuManager) != null) {
                toolbarMenuManager.init(this.videoClipper);
                if (toolbarMenuManager.hasToolbarMenu()) {
                    prepareToolbarActionManager();
                    toolbarMenuManager.updateToolbarMenu(5, isEnableSelectAllMenu());
                    objectCaptureToolbar.setToolbarMenuList(toolbarMenuManager.getToolbarMenuList());
                }
                Integer titleColor = toolbarMenuManager.getTitleColor();
                if (titleColor != null) {
                    objectCaptureToolbar.setMenuTitleColor(titleColor.intValue());
                }
                ToolbarActionManager toolbarActionManager = this.toolbarActionManager;
                AbstractC6405j.m14275c(toolbarActionManager);
                ObjectResult objectResult = this.objectResult;
                AbstractC6405j.m14275c(objectResult);
                toolbarActionManager.setObjectResult(objectResult);
                ToolbarActionManager toolbarActionManager2 = this.toolbarActionManager;
                AbstractC6405j.m14275c(toolbarActionManager2);
                objectCaptureToolbar.setToolbarActionListener(toolbarActionManager2.getToolbarActionListener(getObjectCaptureViewRect()));
            }
            Menu menu = this.customMenu;
            if (menu != null) {
                objectCaptureToolbar.addMenu(menu);
            }
            objectCaptureToolbar.setSuggestedWidth(this.toolbarMaxWidth);
            objectCaptureToolbar.setOnMenuItemClickListener(this.customMenuItemClickListener);
        }
    }

    private final void prepareToolbarActionManager() {
        if (this.toolbarActionManager == null) {
            ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
            AbstractC6405j.m14275c(toolbarMenuManager);
            this.toolbarActionManager = new ToolbarActionManager(toolbarMenuManager, new C2154b(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareToolbarActionManager$lambda$13(ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl) {
        objectCaptureDrawHelperImpl.clearView();
        objectCaptureDrawHelperImpl.isSelectAll = true;
        ToolbarMenuManager toolbarMenuManager = objectCaptureDrawHelperImpl.toolbarMenuManager;
        AbstractC6405j.m14275c(toolbarMenuManager);
        toolbarMenuManager.updateToolbarMenu(5, false);
        VideoClipper videoClipper = objectCaptureDrawHelperImpl.videoClipper;
        Bitmap bitmap = objectCaptureDrawHelperImpl.imageInfo.getBitmap();
        AbstractC6405j.m14275c(bitmap);
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
        videoClipper.updateClippedImageInformation(bitmapCopy, -1.0f, -1.0f);
        ToolbarMenuManager toolbarMenuManager2 = objectCaptureDrawHelperImpl.toolbarMenuManager;
        AbstractC6405j.m14275c(toolbarMenuManager2);
        toolbarMenuManager2.updateToolbarMenu(6, objectCaptureDrawHelperImpl.videoClipper.getIsSupportedPoint());
        objectCaptureDrawHelperImpl.startObjectCaptureByButton();
        return Unit.f28134a;
    }

    private final void resetToolbar() {
        ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
        if (objectCaptureToolbar != null) {
            objectCaptureToolbar.dismiss();
        }
        this.objectCaptureToolbar = null;
        this.generateStickersCapsule = null;
        Point point = this.toolbarTouchPoint;
        point.x = -1;
        point.y = -1;
    }

    private final void runMotionClipper(MotionClipperData data, VideoData videoData, String stickerID) {
        if (Rune.INSTANCE.getSUPPORT_MOTION_CLIPPER_VIA_IPSERVICE()) {
            IPServiceSession iPServiceSession = this.ipServiceSession;
            AbstractC6405j.m14275c(iPServiceSession);
            iPServiceSession.runPP(data, videoData, stickerID);
        } else {
            GPPServiceSession gPPServiceSession = this.gppServiceSession;
            AbstractC6405j.m14275c(gPPServiceSession);
            gPPServiceSession.runPP(data, videoData, stickerID);
        }
    }

    private final void setDimView() {
        if (this.dimView == null) {
            ViewGroup viewGroup = this.view;
            AbstractC6405j.m14275c(viewGroup);
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                ViewGroup viewGroup2 = this.view;
                AbstractC6405j.m14275c(viewGroup2);
                if (viewGroup2.getChildAt(i11) instanceof DimView) {
                    ViewGroup viewGroup3 = this.view;
                    AbstractC6405j.m14275c(viewGroup3);
                    View childAt = viewGroup3.getChildAt(i11);
                    AbstractC6405j.m14276d(childAt, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.objectcapture.ui.DimView");
                    this.dimView = (DimView) childAt;
                }
            }
            ViewGroup viewGroup4 = this.view;
            AbstractC6405j.m14275c(viewGroup4);
            Object systemService = viewGroup4.getContext().getSystemService("layout_inflater");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(C2139R.layout.dim_layout, (ViewGroup) null);
            AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.objectcapture.ui.DimView");
            this.dimView = (DimView) viewInflate;
        }
        RectF bitmapRectInScreen = this.imageInfo.getBitmapRectInScreen();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) bitmapRectInScreen.width(), (int) bitmapRectInScreen.height());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) bitmapRectInScreen.left;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) bitmapRectInScreen.top;
        DimView dimView = this.dimView;
        AbstractC6405j.m14275c(dimView);
        dimView.setLayoutParams(layoutParams);
    }

    private final void setInitialSelection(float ratio) {
        this.objectResult = getObjectResult();
        createObjectList(ratio);
    }

    private final int setNewSelectObject(int x2, int y6) {
        float f11 = this.scaleFactor;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("setNewSelectObject: (", ArcCommonLog.TAG_COMMA, "), scaleFactor = ", x2, y6);
        sbM8502s.append(f11);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        RectF rectFCalcTransformedRect = calcTransformedRect();
        LibLogger.m5252i(TAG, "setNewSelectObject: transformedVisibleRect = " + rectFCalcTransformedRect);
        float[] fArrCalcTransformedTouchPoint = calcTransformedTouchPoint(x2, y6);
        LibLogger.m5252i(TAG, "setNewSelectObject: transformedX = " + fArrCalcTransformedTouchPoint[0] + " transformedY = " + fArrCalcTransformedTouchPoint[1]);
        ObjectResult objectResult = this.objectResult;
        if (objectResult == null || !objectResult.isSingleObject()) {
            VideoClipper videoClipper = this.videoClipper;
            Bitmap bitmap = this.imageInfo.getBitmap();
            AbstractC6405j.m14275c(bitmap);
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
            videoClipper.updateClippedImageInformation(bitmapCopy, fArrCalcTransformedTouchPoint[0], fArrCalcTransformedTouchPoint[1]);
        } else {
            VideoClipper videoClipper2 = this.videoClipper;
            Bitmap bitmap2 = this.imageInfo.getBitmap();
            AbstractC6405j.m14275c(bitmap2);
            Bitmap bitmapCopy2 = bitmap2.copy(Bitmap.Config.ARGB_8888, true);
            AbstractC6405j.m14277e(bitmapCopy2, "copy(...)");
            videoClipper2.updateClippedImageInformation(bitmapCopy2, -1.0f, -1.0f);
        }
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        if (toolbarMenuManager != null) {
            toolbarMenuManager.updateToolbarMenu(6, this.videoClipper.getIsSupportedPoint());
        }
        ObjectResult objectResult2 = this.objectResult;
        if (objectResult2 == null) {
            return -1;
        }
        AbstractC6405j.m14275c(objectResult2);
        int iFindObjectIndexByPosition = objectResult2.findObjectIndexByPosition((int) fArrCalcTransformedTouchPoint[0], (int) fArrCalcTransformedTouchPoint[1], rectFCalcTransformedRect);
        this.selectedObjectIndex = iFindObjectIndexByPosition;
        LibLogger.m5252i(TAG, "objectIndex = " + iFindObjectIndexByPosition);
        ObjectResult objectResult3 = this.objectResult;
        AbstractC6405j.m14275c(objectResult3);
        updateObjectResult(objectResult3, (int) fArrCalcTransformedTouchPoint[0], (int) fArrCalcTransformedTouchPoint[1]);
        ObjectResult objectResult4 = this.objectResult;
        AbstractC6405j.m14275c(objectResult4);
        makeSelectableObject(objectResult4.getObjectResult(iFindObjectIndexByPosition), this.imageInfo.getImageRatio());
        return iFindObjectIndexByPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showObjectCaptureResult(boolean byButton) {
        showToolbarInternal(byButton);
        DimView dimView = this.dimView;
        if (dimView != null) {
            dimView.startDarkDimAnimation();
        }
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.setTranslationX(0.0f);
        }
        ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
        if (objectCaptureView2 != null) {
            objectCaptureView2.setTranslationY(0.0f);
        }
        ObjectCaptureView objectCaptureView3 = this.objectCaptureView;
        if (objectCaptureView3 != null) {
            objectCaptureView3.setScaleX(1.0f);
        }
        ObjectCaptureView objectCaptureView4 = this.objectCaptureView;
        if (objectCaptureView4 != null) {
            objectCaptureView4.setScaleY(1.0f);
        }
        ObjectCaptureView objectCaptureView5 = this.objectCaptureView;
        if (objectCaptureView5 != null) {
            objectCaptureView5.setAlpha(1.0f);
        }
    }

    private final void showToolbarInternal(boolean byButton) {
        Point point;
        int i11;
        int i12;
        if (this.showToolbarImmediately) {
            int i13 = this.scaleState;
            if (i13 == 1 || this.view == null) {
                LibLogger.m5250e(TAG, "Cancel showing popup. scaleState = " + i13 + " view = " + this.view);
                return;
            }
            if (this.objectCaptureView == null) {
                LibLogger.m5250e(TAG, "Cancel showing popup. objectCaptureView is null");
                return;
            }
            if (!(this.context instanceof Activity)) {
                LibLogger.m5250e(TAG, "Context is not Activity");
                return;
            }
            if (this.objectCaptureToolbar == null) {
                Window window = ((Activity) this.context).getWindow();
                AbstractC6405j.m14277e(window, "getWindow(...)");
                this.objectCaptureToolbar = new ObjectCaptureToolbar(window);
            }
            prepareGenerateStickersCapsule((Activity) this.context);
            prepareObjectCaptureToolbar();
            int[] iArr = new int[2];
            ViewGroup viewGroup = this.view;
            AbstractC6405j.m14275c(viewGroup);
            viewGroup.getLocationInWindow(iArr);
            int i14 = iArr[0];
            int i15 = iArr[1];
            RectUtil rectUtil = RectUtil.INSTANCE;
            Rect rect = this.objectInitRect;
            AbstractC6405j.m14275c(rect);
            Rect scaledRect = rectUtil.getScaledRect(rect, this.scaleFactor, i14, i15);
            float f11 = this.scaleFactor;
            Point point2 = this.toolbarTouchPoint;
            int i16 = point2.x;
            int i17 = point2.y;
            StringBuilder sbM8502s = AbstractC2834b.m8502s("showPopupMenu: view location x=", " y=", " scale = ", i14, i15);
            sbM8502s.append(f11);
            sbM8502s.append(" adjustedRect = ");
            sbM8502s.append(scaledRect);
            sbM8502s.append(", x = ");
            AbstractC6317a.m14178v(sbM8502s, i16, ", y = ", i17, " byButton = ");
            sbM8502s.append(byButton);
            LibLogger.m5249d(TAG, sbM8502s.toString());
            Point point3 = new Point(0, 0);
            if (byButton || (i11 = (point = this.toolbarTouchPoint).x) == -1 || (i12 = point.y) == -1) {
                point3.set(scaledRect.centerX(), scaledRect.centerY());
            } else {
                point3.set(i11, i12);
            }
            this.toolbarContentRect = scaledRect;
            ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
            if (objectCaptureToolbar != null) {
                objectCaptureToolbar.setContentRect(scaledRect);
                objectCaptureToolbar.show();
            }
        }
    }

    private final void startMergedObjectCapture(float x2, float y6) {
        LibLogger.m5252i(TAG, "startMergedObjectCapture: (" + x2 + ArcCommonLog.TAG_COMMA + y6 + ")");
        this.selectionStarted = true;
        LibLogger.m5252i(TAG, "startMergedObjectCapture: #2 hit a object");
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.performHapticFeedback(HapticFeedbackConstants.semGetVibrationIndex(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC));
        if (this.objectResult == null) {
            LibLogger.m5252i(TAG, "startMergedObjectCapture: #2 hit no object");
            this.hitObject = false;
        } else {
            updateScaledObject(x2, y6);
            this.hitObject = true;
            this.dimRemoving = false;
        }
    }

    private final void updateImageInfo() {
        int imageWidth = this.imageInfo.getImageWidth();
        int imageHeight = this.imageInfo.getImageHeight();
        RectF bitmapRectInScreen = this.imageInfo.getBitmapRectInScreen();
        LibLogger.m5252i(TAG, "getImageInfo: bitmap width = " + imageWidth + " height = " + imageHeight);
        if (imageWidth <= 0 || imageHeight <= 0) {
            return;
        }
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        int width = viewGroup.getWidth();
        ViewGroup viewGroup2 = this.view;
        AbstractC6405j.m14275c(viewGroup2);
        int height = viewGroup2.getHeight();
        ViewGroup viewGroup3 = this.view;
        AbstractC6405j.m14275c(viewGroup3);
        viewGroup3.getGlobalVisibleRect(this.viewRect);
        float fMin = this.isImageScale ? (float) Math.min(width / imageWidth, height / imageHeight) : 1.0f;
        Point point = this.centerOffset;
        point.x = (int) bitmapRectInScreen.left;
        point.y = (int) bitmapRectInScreen.top;
        Rect rect = this.viewRect;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("getImageInfo: imageWidth = ", " imageHeight = ", " rawWidth = ", imageWidth, imageHeight);
        AbstractC6317a.m14178v(sbM8502s, width, " rawHeight = ", height, " imageRatio = ");
        sbM8502s.append(fMin);
        sbM8502s.append(" centerOffset = ");
        sbM8502s.append(point);
        sbM8502s.append(" imageRect = ");
        sbM8502s.append(bitmapRectInScreen);
        sbM8502s.append(" view rect = ");
        sbM8502s.append(rect);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        this.imageInfo.setImageRatio(fMin);
    }

    private final void updateObjectResult(ObjectResult objectResult, float x2, float y6) {
        objectResult.setOutput((x2 == -1.0f || y6 == -1.0f || this.isSelectAll) ? objectResult.getSingleOutput() : objectResult.getObjectResult(objectResult.findObjectIndexByPosition((int) x2, (int) y6)));
        this.objectResult = objectResult;
    }

    private final void updateScaledObject(float x2, float y6) {
        Bitmap bitmap;
        if (this.selectableObject == null || (bitmap = this.objectCaptureBitmap) == null || this.objectCaptureView == null) {
            return;
        }
        int i11 = (int) (x2 + 0.5f);
        int i12 = (int) (y6 + 0.5f);
        AbstractC6405j.m14275c(bitmap);
        int width = bitmap.getWidth();
        Bitmap bitmap2 = this.objectCaptureBitmap;
        AbstractC6405j.m14275c(bitmap2);
        LibLogger.m5252i(TAG, "updateScaledObject: #2 setCapturedInfo bitmap w = " + width + " h = " + bitmap2.getHeight());
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.getLastTouchPoint().x = i11;
            objectCaptureView.getLastTouchPoint().y = i12;
            updateScaledObjectRectInScreen();
            calcCaptureImageScaleFactor();
            calcObjectRectForDnd();
            LibLogger.m5252i(TAG, "scaledObjectRectInScreen: " + this.scaledObjectRectInScreen);
            Rect rect = this.scaledObjectRectInScreen;
            ViewGroup viewGroup = this.view;
            AbstractC6405j.m14275c(viewGroup);
            float translationX = viewGroup.getTranslationX();
            ViewGroup viewGroup2 = this.view;
            AbstractC6405j.m14275c(viewGroup2);
            objectCaptureView.setDistanceOfTouchFromCenter(rect, translationX, viewGroup2.getTranslationY());
            objectCaptureView.getLastTouchPoint().x = this.lastTouchPoint.x;
            objectCaptureView.getLastTouchPoint().y = this.lastTouchPoint.y;
            objectCaptureView.startAnimation();
        }
    }

    private final void updateScaledObjectRectInScreen() {
        Bitmap bitmap = this.objectCaptureBitmap;
        AbstractC6405j.m14275c(bitmap);
        float f11 = 1;
        float width = (this.scaleFactor - f11) * bitmap.getWidth();
        float f12 = 2;
        int i11 = (int) (width / f12);
        Bitmap bitmap2 = this.objectCaptureBitmap;
        AbstractC6405j.m14275c(bitmap2);
        int height = (int) (((this.scaleFactor - f11) * bitmap2.getHeight()) / f12);
        Rect rect = this.objectInitRect;
        AbstractC6405j.m14275c(rect);
        float f13 = rect.left - i11;
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        int translationX = (int) (viewGroup.getTranslationX() + f13);
        Rect rect2 = this.objectInitRect;
        AbstractC6405j.m14275c(rect2);
        float f14 = rect2.top - height;
        ViewGroup viewGroup2 = this.view;
        AbstractC6405j.m14275c(viewGroup2);
        int translationY = (int) (viewGroup2.getTranslationY() + f14);
        Rect rect3 = this.objectInitRect;
        AbstractC6405j.m14275c(rect3);
        float f15 = rect3.right + i11;
        ViewGroup viewGroup3 = this.view;
        AbstractC6405j.m14275c(viewGroup3);
        int translationX2 = (int) (viewGroup3.getTranslationX() + f15);
        Rect rect4 = this.objectInitRect;
        AbstractC6405j.m14275c(rect4);
        float f16 = rect4.bottom + height;
        ViewGroup viewGroup4 = this.view;
        AbstractC6405j.m14275c(viewGroup4);
        this.scaledObjectRectInScreen = new Rect(translationX, translationY, translationX2, (int) (viewGroup4.getTranslationY() + f16));
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void addToolbarMenu(Menu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        this.customMenu = menu;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void clearDimView() {
        DimView dimView = this.dimView;
        if (dimView == null || !dimView.isShowing()) {
            return;
        }
        LibLogger.m5252i(TAG, "clearDimView");
        DimView dimView2 = this.dimView;
        if (dimView2 != null) {
            dimView2.startRemoveDimAnimation();
        }
        this.dimRemoving = true;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void clearMaskedObjectResult() {
        LibLogger.m5252i(TAG, "clear MaskedObjects");
        ObjectResult objectResult = this.ArcSoftResult;
        AbstractC6405j.m14275c(objectResult);
        this.objectResult = objectResult.copy();
        this.maskedObjects.clear();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void clearObjectCapture() {
        Bitmap bitmap;
        LibLogger.m5252i(TAG, "clearObjectCapture");
        this.objectResult = null;
        this.dragListener = null;
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.setOnStartDragListener(null);
        }
        ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
        if (objectCaptureView2 != null) {
            objectCaptureView2.setOnMoveClipListener(null);
        }
        clearObjectCaptureView();
        Bitmap bitmap2 = this.objectCaptureBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.objectCaptureBitmap = null;
        SelectableObject selectableObject = this.selectableObject;
        if (selectableObject != null && (bitmap = selectableObject.getBitmap()) != null) {
            bitmap.recycle();
        }
        this.selectableObject = null;
        clearMembersToHandleTouch();
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        if (toolbarMenuManager != null) {
            toolbarMenuManager.unbindPhotoEditor();
        }
        this.videoClipper.finish();
    }

    public final void clearObjectCaptureView() {
        clearView();
        this.isSelectAll = false;
        this.isSelectionMode = false;
        ViewGroup viewGroup = this.view;
        if (viewGroup != null) {
            viewGroup.removeView(this.dimView);
        }
        MultiObjectViewManager multiObjectViewManager = this.multiObjectViewManager;
        if (multiObjectViewManager != null) {
            multiObjectViewManager.clearViewList();
        }
        ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
        if (objectCaptureToolbar != null) {
            objectCaptureToolbar.updateFlexMode(false);
        }
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        if (toolbarMenuManager != null) {
            toolbarMenuManager.updateToolbarMenu(5, true);
        }
        resetToolbar();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void connectMotionClipperSession(MotionClipperListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        if (Rune.INSTANCE.getSUPPORT_MOTION_CLIPPER_VIA_IPSERVICE()) {
            if (this.ipServiceSession == null) {
                this.ipServiceSession = new IPServiceSession(this.context);
            }
            IPServiceSession iPServiceSession = this.ipServiceSession;
            AbstractC6405j.m14275c(iPServiceSession);
            iPServiceSession.connect(listener);
            return;
        }
        if (this.gppServiceSession == null) {
            this.gppServiceSession = new GPPServiceSession(this.context);
        }
        GPPServiceSession gPPServiceSession = this.gppServiceSession;
        AbstractC6405j.m14275c(gPPServiceSession);
        gPPServiceSession.connect(listener);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public ToolbarMenu.Builder createToolbarMenuBuilder() {
        if (this.toolbarMenuManager == null) {
            this.toolbarMenuManager = new ToolbarMenuManager(this.context, new C2154b(this, 1));
        }
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        AbstractC6405j.m14275c(toolbarMenuManager);
        return toolbarMenuManager.createToolbarMenuBuilder();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void disconnectMotionClipperSession() {
        if (Rune.INSTANCE.getSUPPORT_MOTION_CLIPPER_VIA_IPSERVICE()) {
            IPServiceSession iPServiceSession = this.ipServiceSession;
            if (iPServiceSession != null) {
                iPServiceSession.disconnect();
                return;
            }
            return;
        }
        GPPServiceSession gPPServiceSession = this.gppServiceSession;
        if (gPPServiceSession != null) {
            gPPServiceSession.disconnect();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void dismissToolbar() {
        LibLogger.m5252i(TAG, "dismissToolbar");
        resetToolbar();
        DimView dimView = this.dimView;
        if (dimView == null || !dimView.isShowing()) {
            return;
        }
        DimView dimView2 = this.dimView;
        if (dimView2 != null) {
            dimView2.startRemoveDimAnimation();
        }
        clearObjectCaptureView();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    @InterfaceC6854c
    public void dispatchDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void generateGif(MotionClipperData data, String stickerPath) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(stickerPath, "stickerPath");
        if (this.isSelectAll) {
            VideoClipper videoClipper = this.videoClipper;
            Bitmap bitmap = this.imageInfo.getBitmap();
            AbstractC6405j.m14275c(bitmap);
            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
            videoClipper.updateClippedImageInformation(bitmapCopy, -1.0f, -1.0f);
        }
        if (!this.videoClipper.getIsSupportedPoint()) {
            LibLogger.m5250e(TAG, "generateGif is fail. this object is not supported.");
            return;
        }
        boolean z9 = stickerPath.length() == 0;
        VideoData videoData = this.videoClipper.getVideoData();
        if (videoData != null) {
            if (!z9) {
                LibLogger.m5249d(TAG, "generateGif, stickerPath: " + stickerPath + ")");
                runMotionClipper(data, videoData, stickerPath);
                return;
            }
            ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
            AbstractC6405j.m14275c(toolbarMenuManager);
            LibLogger.m5249d(TAG, "generateGif, stickerId: " + toolbarMenuManager.getStickerID());
            ToolbarMenuManager toolbarMenuManager2 = this.toolbarMenuManager;
            AbstractC6405j.m14275c(toolbarMenuManager2);
            runMotionClipper(data, videoData, toolbarMenuManager2.getStickerID());
            ToolbarMenuManager toolbarMenuManager3 = this.toolbarMenuManager;
            if (toolbarMenuManager3 != null) {
                toolbarMenuManager3.clearStickerId();
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public List<MaskedObjectResult> getMaskedObjectResult() {
        return this.maskedObjects;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    @InterfaceC6854c
    public Bitmap getObjectCaptureBitmap() {
        Bitmap bitmap = this.objectCaptureBitmap;
        AbstractC6405j.m14275c(bitmap);
        return bitmap;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public Rect getObjectCaptureViewRect() {
        Rect rect = new Rect();
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        AbstractC6405j.m14275c(objectCaptureView);
        objectCaptureView.getGlobalVisibleRect(rect);
        return rect;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public ObjectResult getObjectResult() {
        return this.objectResult;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean handleTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            return onTouchDown(event);
        }
        if (actionMasked == 1) {
            LibLogger.m5252i(TAG, "handleTouchEvent ACTION_UP. selectionStarted: " + this.selectionStarted + " hitObject: " + this.hitObject + " dragStarted: " + this.dragStarted + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            ObjectCaptureView objectCaptureView = this.objectCaptureView;
            if (objectCaptureView != null && objectCaptureView.getDragging()) {
                return true;
            }
            ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
            if (objectCaptureView2 != null) {
                objectCaptureView2.setTouchProcessing(false);
            }
            if (this.hitObject || this.onScaleOrTranslation) {
                showObjectCaptureResult(false);
                this.hitObject = false;
                this.dragStarted = false;
                this.selectionStarted = false;
                this.lastTranslatePoint.set(0, 0);
                return true;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                return false;
            }
            if (actionMasked == 5) {
                LibLogger.m5252i(TAG, "Multi touch down - clear oc view");
                clearObjectCaptureView();
                return true;
            }
        } else {
            if (this.dimRemoving) {
                this.longDownPoint.set(x2, y6);
                this.lastTouchPoint.set(x2, y6);
                this.toolbarTouchPoint.set(rawX, rawY);
                return false;
            }
            ObjectCaptureView objectCaptureView3 = this.objectCaptureView;
            if (objectCaptureView3 != null) {
                if (this.dragStarted) {
                    objectCaptureView3.getCurrentPoint().set(x2, y6);
                } else {
                    int distance = getDistance(new Point(x2, y6), this.longDownPoint);
                    Point point = this.lastTranslatePoint;
                    int i11 = point.x + x2;
                    Point point2 = this.lastTouchPoint;
                    int i12 = i11 - point2.x;
                    point.x = i12;
                    point.y = (point.y + y6) - point2.y;
                    objectCaptureView3.setTranslationX(i12);
                    objectCaptureView3.setTranslationY(this.lastTranslatePoint.y);
                    if (distance > this.dragTouchSlopSquare) {
                        this.dragStarted = true;
                        objectCaptureView3.getCurrentPoint().x = x2;
                        objectCaptureView3.getCurrentPoint().y = y6;
                        objectCaptureView3.getLastTouchPoint().x = x2;
                        objectCaptureView3.getLastTouchPoint().y = y6;
                        objectCaptureView3.getLastTranslatePoint().x = this.lastTranslatePoint.x;
                        objectCaptureView3.getLastTranslatePoint().y = this.lastTranslatePoint.y;
                        objectCaptureView3.startScaleDownAnimation(this.scaleFactor, this.objectRectForDndInScreen);
                        if (!this.onScaleOrTranslation) {
                            this.onScaleOrTranslation = isOnScaleOrTranslation();
                        }
                    }
                }
            }
            this.lastTouchPoint.set(x2, y6);
            if (this.selectionStarted && this.objectCaptureBitmapDrawable != null) {
                ViewGroup viewGroup = this.view;
                AbstractC6405j.m14275c(viewGroup);
                viewGroup.invalidate();
            }
            if (this.selectionStarted && this.objectCaptureView != null) {
                return true;
            }
        }
        ViewGroup viewGroup2 = this.view;
        if (viewGroup2 != null) {
            viewGroup2.invalidate();
        }
        return false;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void hideToolbar() {
        ObjectCaptureToolbar objectCaptureToolbar = this.objectCaptureToolbar;
        if (objectCaptureToolbar != null) {
            objectCaptureToolbar.hide();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void init(ViewGroup parentView) {
        AbstractC6405j.m14278f(parentView, "parentView");
        this.view = parentView;
        initInternal();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean isObjectSelected() {
        return this.objectCaptureView != null;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    /* JADX INFO: renamed from: isSelectAll, reason: from getter */
    public boolean getIsSelectAll() {
        return this.isSelectAll;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean isVideoClippingSupported() {
        boolean zIsSupportedPoint = this.videoClipper.getIsSupportedPoint();
        LibLogger.m5249d(TAG, "isVideoClippingSupported, isSupported: " + zIsSupportedPoint);
        return zIsSupportedPoint;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setAnimatedBitmapInfo(boolean isAnimated) {
        this.videoClipper.updateAnimatedBitmapInfo(isAnimated);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    @InterfaceC6854c
    public void setBitmap(Bitmap bitmap, boolean isScale) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        setBitmap(bitmap);
        this.isImageScale = isScale;
        LibLogger.m5252i(TAG, "setBitmap: scale = " + isScale);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setBitmapRect(RectF rect) {
        AbstractC6405j.m14278f(rect, "rect");
        this.imageInfo.setBitmapRectInScreen(rect);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setDeviceType(DeviceType deviceType) {
        AbstractC6405j.m14278f(deviceType, "deviceType");
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        if (toolbarMenuManager != null) {
            toolbarMenuManager.setDeviceType(deviceType);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setFlexMode(boolean isFlexMode) {
        this.isFlexMode = isFlexMode;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setLayerView(LayerType... type) {
        AbstractC6405j.m14278f(type, "type");
        for (LayerType layerType : type) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[layerType.ordinal()];
            if (i11 == 1) {
                this.useOutGlowLayerView = true;
            } else {
                if (i11 != 2) {
                    throw new C0436e0(7);
                }
                this.useParticleLayerView = true;
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setObjectResult(ObjectResult objectResult) {
        AbstractC6405j.m14278f(objectResult, "objectResult");
        LibLogger.m5252i(TAG, "set objectResult");
        this.objectResult = objectResult;
        this.ArcSoftResult = objectResult.copy();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setOnMoveClipListener(ObjectCaptureDrawHelper.OnMoveClipListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.moveClipListener = listener;
        MultiObjectViewManager multiObjectViewManager = this.multiObjectViewManager;
        if (multiObjectViewManager != null) {
            multiObjectViewManager.setOnMoveClipListener(listener);
        }
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.setOnMoveClipListener(listener);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setOnScaleState(int scaleState) {
        this.scaleState = scaleState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setOnStartDragListener(ObjectCaptureDrawHelper.OnStartDragListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.dragListener = listener;
        MultiObjectViewManager multiObjectViewManager = this.multiObjectViewManager;
        if (multiObjectViewManager != null) {
            multiObjectViewManager.setOnStartDragListener(listener);
        }
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if (objectCaptureView != null) {
            objectCaptureView.setOnStartDragListener(listener);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setOnTranslationState(int translationState) {
        this.translationState = translationState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setScaleFactor(float scale) {
        this.scaleFactor = scale;
        this.dragTouchSlopSquare = 2500.0f / (scale * scale);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setShowToolbarImmediately(boolean immediately) {
        this.showToolbarImmediately = immediately;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setToolbarMaxWidth(int width) {
        this.toolbarMaxWidth = width;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setToolbarMenu(ToolbarMenu toolbarMenu) {
        AbstractC6405j.m14278f(toolbarMenu, "toolbarMenu");
        ToolbarMenuManager toolbarMenuManager = this.toolbarMenuManager;
        if (toolbarMenuManager != null) {
            toolbarMenuManager.setToolbarMenu(toolbarMenu);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setToolbarOnMenuItemClickListener(MenuItem.OnMenuItemClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.customMenuItemClickListener = listener;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void showToolbar() {
        showToolbarInternal(false);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean startObjectCaptureByButton() {
        boolean zStartObjectCaptureByLongClick;
        LibLogger.m5252i(TAG, "startObjectCaptureByButton");
        if (isObjectSelected() && !this.isSelectAll) {
            return true;
        }
        initObjectSelection(true);
        if (this.selectableObject != null) {
            LibLogger.m5252i(TAG, "find a valid object");
            zStartObjectCaptureByLongClick = startObjectCaptureByLongClick(-2.14748365E9f, -2.14748365E9f, true);
            if (this.imageInfo.getBitmap() != null) {
                VideoClipper videoClipper = this.videoClipper;
                Bitmap bitmap = this.imageInfo.getBitmap();
                AbstractC6405j.m14275c(bitmap);
                Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
                videoClipper.updateClippedImageInformation(bitmapCopy, -1.0f, -1.0f);
            }
        } else {
            zStartObjectCaptureByLongClick = false;
        }
        if (zStartObjectCaptureByLongClick) {
            showObjectCaptureResult(true);
        }
        return zStartObjectCaptureByLongClick;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean startObjectCaptureByLongClick(float x2, float y6) {
        LibLogger.m5252i(TAG, "startObjectCaptureByLongClick: (" + x2 + ArcCommonLog.TAG_COMMA + y6 + ")");
        ObjectCaptureView objectCaptureView = this.objectCaptureView;
        if ((objectCaptureView != null && objectCaptureView.getDragging()) || (isObjectSelected() && !this.isSelectAll)) {
            return true;
        }
        if (!this.isSelectAll) {
            return startObjectCaptureByLongClick(x2, y6, false);
        }
        if (isValidObject(x2, y6)) {
            startMergedObjectCapture(x2, y6);
            return true;
        }
        DimView dimView = this.dimView;
        AbstractC6405j.m14275c(dimView);
        dimView.startRemoveDimAnimation();
        clearObjectCaptureView();
        this.dimRemoving = true;
        this.hitObject = false;
        return true;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void startObjectCaptureByResult(ObjectResult objectResult, int index, PointF point, Rect cropRect) {
        AbstractC6405j.m14278f(objectResult, "objectResult");
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(cropRect, "cropRect");
        Point point2 = new Point((int) (((double) point.x) + 0.5d), (int) (((double) point.y) + 0.5d));
        MultiObjectViewManager multiObjectViewManager = this.multiObjectViewManager;
        if (multiObjectViewManager == null) {
            Context context = this.context;
            float imageRatio = this.imageInfo.getImageRatio();
            Point point3 = this.centerOffset;
            ViewGroup viewGroup = this.view;
            AbstractC6405j.m14275c(viewGroup);
            this.multiObjectViewManager = new MultiObjectViewManager(context, imageRatio, point3, viewGroup, objectResult, this.isSelectionMode, true, true, false, this.dragListener, this.moveClipListener, index, point2, cropRect);
        } else {
            AbstractC6405j.m14275c(multiObjectViewManager);
            multiObjectViewManager.clearViewList();
            MultiObjectViewManager multiObjectViewManager2 = this.multiObjectViewManager;
            AbstractC6405j.m14275c(multiObjectViewManager2);
            multiObjectViewManager2.updateObjectView(objectResult, index, point2, cropRect);
        }
        playDndFeedbacks();
        MultiObjectViewManager multiObjectViewManager3 = this.multiObjectViewManager;
        AbstractC6405j.m14275c(multiObjectViewManager3);
        this.objectCaptureView = multiObjectViewManager3.getObjectCaptureViewList().get(0);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public int startObjectCaptureByTap(float x2, float y6) {
        int i11;
        Point point = new Point((int) (x2 + 0.5f), (int) (y6 + 0.5f));
        initObjectSelection(true);
        int newSelectObject = setNewSelectObject(point.x, point.y);
        if (this.objectCaptureView != null) {
            ViewGroup viewGroup = this.view;
            AbstractC6405j.m14275c(viewGroup);
            viewGroup.removeView(this.objectCaptureView);
        }
        if (newSelectObject < 0) {
            return newSelectObject;
        }
        if (this.multiObjectViewManager == null) {
            Context context = this.context;
            float imageRatio = this.imageInfo.getImageRatio();
            Point point2 = this.centerOffset;
            ViewGroup viewGroup2 = this.view;
            AbstractC6405j.m14275c(viewGroup2);
            ObjectResult objectResult = this.objectResult;
            AbstractC6405j.m14275c(objectResult);
            i11 = newSelectObject;
            this.multiObjectViewManager = new MultiObjectViewManager(context, imageRatio, point2, viewGroup2, objectResult, this.isSelectionMode, this.useOutGlowLayerView, this.useParticleLayerView, true, this.dragListener, this.moveClipListener, -1, point, new Rect());
        } else {
            i11 = newSelectObject;
        }
        this.isSelectAll = false;
        MultiObjectViewManager multiObjectViewManager = this.multiObjectViewManager;
        int i12 = i11;
        if (multiObjectViewManager == null) {
            return i12;
        }
        multiObjectViewManager.startAnimation(i12);
        return i12;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void updateObjectRect(RectF rect) {
        SelectableObject selectableObject;
        AbstractC6405j.m14278f(rect, "rect");
        LibLogger.m5252i(TAG, "updateObjectRect c = " + this.imageInfo.getImageRatio() + " bitmap rect = " + rect);
        setBitmapRect(rect);
        updateImageInfo();
        float imageRatio = this.imageInfo.getImageRatio();
        setInitialSelection(imageRatio);
        DimView dimView = this.dimView;
        if (dimView != null && dimView.isShowing() && (selectableObject = this.selectableObject) != null && this.selectedObjectIndex != -1) {
            AbstractC6405j.m14275c(selectableObject);
            Bitmap bitmap = selectableObject.getBitmap();
            SelectableObject selectableObject2 = this.selectableObject;
            AbstractC6405j.m14275c(selectableObject2);
            ObjectInfo objectInfo = new ObjectInfo(bitmap, selectableObject2.getRect());
            Rect rect2 = new Rect(objectInfo.getBoundRect());
            this.objectInitRect = rect2;
            rect2.set(objectInfo.getBoundRect().left, objectInfo.getBoundRect().top, objectInfo.getBoundRect().right, objectInfo.getBoundRect().bottom);
            BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
            Bitmap bitmapCopy = objectInfo.getObjBitmap().copy(Bitmap.Config.ARGB_8888, true);
            AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
            Bitmap bitmapResizeBitmapByScale = bitmapUtil.resizeBitmapByScale(bitmapCopy, imageRatio);
            this.objectCaptureBitmap = bitmapResizeBitmapByScale;
            if (bitmapResizeBitmapByScale != null) {
                AbstractC6405j.m14275c(bitmapResizeBitmapByScale);
                int width = bitmapResizeBitmapByScale.getWidth();
                Bitmap bitmap2 = this.objectCaptureBitmap;
                AbstractC6405j.m14275c(bitmap2);
                LibLogger.m5252i(TAG, "update position and size of ObjectCaptureView. objectCaptureBitmap size: w = " + width + " h = " + bitmap2.getHeight());
                ObjectCaptureView objectCaptureView = this.objectCaptureView;
                AbstractC6405j.m14275c(objectCaptureView);
                Bitmap bitmap3 = this.objectCaptureBitmap;
                AbstractC6405j.m14275c(bitmap3);
                Rect rect3 = this.objectInitRect;
                AbstractC6405j.m14275c(rect3);
                int i11 = rect3.left;
                Rect rect4 = this.objectInitRect;
                AbstractC6405j.m14275c(rect4);
                objectCaptureView.setCapturedInfo(bitmap3, i11, rect4.top, Boolean.valueOf(this.isSelectionMode), this.useOutGlowLayerView, this.useParticleLayerView, this.isSelectAll);
                setDimView();
                ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
                AbstractC6405j.m14275c(objectCaptureView2);
                objectCaptureView2.invalidate();
            }
            this.toolbarTouchPoint.set(-1, -1);
            showToolbarInternal(false);
        }
        ViewGroup viewGroup = this.view;
        AbstractC6405j.m14275c(viewGroup);
        viewGroup.invalidate();
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void useDefaultMenu(boolean useDefaultMenu) {
        this.useDefaultMenu = useDefaultMenu;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public int isObjectSelected(float x2, float y6) {
        RectF rectFCalcTransformedRect = calcTransformedRect();
        float[] fArrCalcTransformedTouchPoint = calcTransformedTouchPoint((int) x2, (int) y6);
        ObjectResult objectResult = this.objectResult;
        if (objectResult != null) {
            return objectResult.findObjectIndexByPosition((int) fArrCalcTransformedTouchPoint[0], (int) fArrCalcTransformedTouchPoint[1], rectFCalcTransformedRect);
        }
        return -1;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setBitmap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.sourceUriForC2pa = null;
        this.imageInfo.setImageWidth(bitmap.getWidth());
        this.imageInfo.setImageHeight(bitmap.getHeight());
        this.imageInfo.setBitmap(bitmap);
        LibLogger.m5252i(TAG, "setBitmap: bitmap = " + bitmap);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setObjectResult(MaskedObjectResult maskedObjectResult) {
        AbstractC6405j.m14278f(maskedObjectResult, "maskedObjectResult");
        LibLogger.m5252i(TAG, "set MaskedObjectResult");
        if (maskedObjectResult.isCaptured()) {
            LibLogger.m5252i(TAG, "set Vex objectResult");
            this.maskedObjects.add(maskedObjectResult);
            Bitmap maskedObject = maskedObjectResult.getMaskedObject();
            AbstractC6405j.m14275c(maskedObject);
            Rect boundingBox = maskedObjectResult.getBoundingBox();
            AbstractC6405j.m14275c(boundingBox);
            ObjectInfo objectInfo = new ObjectInfo(maskedObject, boundingBox);
            ArrayList arrayList = new ArrayList();
            ObjectResult objectResult = this.objectResult;
            AbstractC6405j.m14275c(objectResult);
            if (!objectResult.isCaptured()) {
                LibLogger.m5252i(TAG, "Empty objectResult, So maskedObjectResult is new objectResult");
                arrayList.add(objectInfo);
                this.objectResult = new ObjectResult(true, objectInfo, objectInfo, arrayList, maskedObjectResult.getErrorCode(), maskedObjectResult.getSolutionInfo());
                return;
            }
            LibLogger.m5252i(TAG, "Add maskedObjectResult in objectResult's list");
            ObjectResult objectResult2 = this.objectResult;
            AbstractC6405j.m14275c(objectResult2);
            arrayList.addAll(objectResult2.getObjects());
            arrayList.add(objectInfo);
            ObjectResult objectResult3 = this.objectResult;
            AbstractC6405j.m14275c(objectResult3);
            objectResult3.setOutput(objectInfo);
            ObjectResult objectResult4 = this.objectResult;
            AbstractC6405j.m14275c(objectResult4);
            objectResult4.setObjects(arrayList);
            return;
        }
        LibLogger.m5252i(TAG, "MaskedObjectResult is fail");
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public void setBitmap(Bitmap bitmap, Uri sourceUriForC2pa) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        setBitmap(bitmap);
        this.sourceUriForC2pa = sourceUriForC2pa;
        LibLogger.m5252i(TAG, "setBitmap: sourceUriForC2pa = " + (sourceUriForC2pa != null ? sourceUriForC2pa.getScheme() : null));
    }

    private final boolean startObjectCaptureByLongClick(float x2, float y6, boolean byButton) {
        int i11 = (int) (x2 + 0.5f);
        int i12 = (int) (y6 + 0.5f);
        if (!byButton) {
            initObjectSelection(false);
        }
        if ((!byButton ? setNewSelectObject(i11, i12) : -1) != -1 || (byButton && this.selectableObject != null)) {
            LibLogger.m5252i(TAG, "startObjectCaptureByLongClick: #2 hit a object");
            playDndFeedbacks();
            if (!byButton) {
                this.hitObject = true;
            }
            if (this.view != null && this.objectCaptureView == null && this.objectResult != null) {
                ObjectCaptureView objectCaptureView = new ObjectCaptureView(this.context);
                objectCaptureView.setViewListener(new ObjectCaptureViewListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl$startObjectCaptureByLongClick$1$1
                    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureViewListener
                    public void clearObjectCaptureView() {
                        this.this$0.clearObjectCaptureView();
                    }

                    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureViewListener
                    public void showObjectCaptureResult(boolean byButton2) {
                        this.this$0.showObjectCaptureResult(byButton2);
                        this.this$0.selectionStarted = false;
                    }
                });
                objectCaptureView.setOnStartDragListener(this.dragListener);
                objectCaptureView.setOnMoveClipListener(this.moveClipListener);
                this.objectCaptureView = objectCaptureView;
                setDimView();
                ObjectCaptureView objectCaptureView2 = this.objectCaptureView;
                AbstractC6405j.m14275c(objectCaptureView2);
                objectCaptureView2.setDimView(this.dimView);
                SelectableObject selectableObject = this.selectableObject;
                if (selectableObject != null) {
                    AbstractC6405j.m14275c(selectableObject);
                    Bitmap bitmap = selectableObject.getBitmap();
                    SelectableObject selectableObject2 = this.selectableObject;
                    AbstractC6405j.m14275c(selectableObject2);
                    ObjectInfo objectInfo = new ObjectInfo(bitmap, selectableObject2.getRect());
                    Rect rect = this.objectInitRect;
                    if (rect == null) {
                        this.objectInitRect = new Rect(objectInfo.getBoundRect());
                    } else {
                        AbstractC6405j.m14275c(rect);
                        rect.set(objectInfo.getBoundRect().left, objectInfo.getBoundRect().top, objectInfo.getBoundRect().right, objectInfo.getBoundRect().bottom);
                    }
                    BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
                    Bitmap bitmapCopy = objectInfo.getObjBitmap().copy(Bitmap.Config.ARGB_8888, true);
                    AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
                    Bitmap bitmapResizeBitmapByScale = bitmapUtil.resizeBitmapByScale(bitmapCopy, this.imageInfo.getImageRatio());
                    this.objectCaptureBitmap = bitmapResizeBitmapByScale;
                    if (bitmapResizeBitmapByScale != null) {
                        AbstractC6405j.m14275c(bitmapResizeBitmapByScale);
                        int width = bitmapResizeBitmapByScale.getWidth();
                        Bitmap bitmap2 = this.objectCaptureBitmap;
                        AbstractC6405j.m14275c(bitmap2);
                        LibLogger.m5252i(TAG, "startObjectCaptureByLongClick: #2 setCapturedInfo bitmap w = " + width + " h = " + bitmap2.getHeight());
                        if (!byButton) {
                            ObjectCaptureView objectCaptureView3 = this.objectCaptureView;
                            AbstractC6405j.m14275c(objectCaptureView3);
                            objectCaptureView3.getLastTouchPoint().set(i11, i12);
                        }
                        updateScaledObjectRectInScreen();
                        ObjectCaptureView objectCaptureView4 = this.objectCaptureView;
                        AbstractC6405j.m14275c(objectCaptureView4);
                        Rect rect2 = this.scaledObjectRectInScreen;
                        ViewGroup viewGroup = this.view;
                        AbstractC6405j.m14275c(viewGroup);
                        float translationX = viewGroup.getTranslationX();
                        ViewGroup viewGroup2 = this.view;
                        AbstractC6405j.m14275c(viewGroup2);
                        objectCaptureView4.setDistanceOfTouchFromCenter(rect2, translationX, viewGroup2.getTranslationY());
                        ObjectCaptureView objectCaptureView5 = this.objectCaptureView;
                        AbstractC6405j.m14275c(objectCaptureView5);
                        Bitmap bitmap3 = this.objectCaptureBitmap;
                        AbstractC6405j.m14275c(bitmap3);
                        Rect rect3 = this.objectInitRect;
                        AbstractC6405j.m14275c(rect3);
                        int i13 = rect3.left;
                        Rect rect4 = this.objectInitRect;
                        AbstractC6405j.m14275c(rect4);
                        objectCaptureView5.setCapturedInfo(bitmap3, i13, rect4.top, Boolean.valueOf(this.isSelectionMode), this.useOutGlowLayerView, this.useParticleLayerView, this.isSelectAll);
                        ViewGroup viewGroup3 = this.view;
                        AbstractC6405j.m14275c(viewGroup3);
                        if (viewGroup3.indexOfChild(this.dimView) == -1) {
                            ViewGroup viewGroup4 = this.view;
                            AbstractC6405j.m14275c(viewGroup4);
                            viewGroup4.addView(this.dimView);
                        }
                        ViewGroup viewGroup5 = this.view;
                        AbstractC6405j.m14275c(viewGroup5);
                        viewGroup5.addView(this.objectCaptureView);
                        calcCaptureImageScaleFactor();
                        LibLogger.m5252i(TAG, "scaledObjectRectInScreen : " + this.scaledObjectRectInScreen);
                        calcObjectRectForDnd();
                        if (!byButton) {
                            ObjectCaptureView objectCaptureView6 = this.objectCaptureView;
                            AbstractC6405j.m14275c(objectCaptureView6);
                            Point lastTouchPoint = objectCaptureView6.getLastTouchPoint();
                            Point point = this.lastTouchPoint;
                            lastTouchPoint.set(point.x, point.y);
                        }
                    }
                }
            }
            this.dimRemoving = false;
            return true;
        }
        LibLogger.m5252i(TAG, "startObjectCaptureByLongClick: #2 hit no object");
        this.hitObject = false;
        return false;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper
    public boolean startObjectCaptureByButton(float x2, float y6) {
        LibLogger.m5252i(TAG, "startObjectCaptureByButton with (" + x2 + ArcCommonLog.TAG_COMMA + y6 + ")");
        if (isObjectSelected() && !this.isSelectAll) {
            return true;
        }
        initObjectSelection(true);
        boolean zStartObjectCaptureByLongClick = false;
        if (this.selectableObject != null) {
            LibLogger.m5252i(TAG, "find a valid object");
            zStartObjectCaptureByLongClick = startObjectCaptureByLongClick(x2, y6, false);
            if (this.imageInfo.getBitmap() != null) {
                VideoClipper videoClipper = this.videoClipper;
                Bitmap bitmap = this.imageInfo.getBitmap();
                AbstractC6405j.m14275c(bitmap);
                Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
                videoClipper.updateClippedImageInformation(bitmapCopy, -1.0f, -1.0f);
            }
        }
        if (zStartObjectCaptureByLongClick) {
            showObjectCaptureResult(true);
        }
        return zStartObjectCaptureByLongClick;
    }
}
