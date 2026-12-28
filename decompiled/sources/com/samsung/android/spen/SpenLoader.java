package com.samsung.android.spen;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.C0436e0;
import cg.C1701c;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.android.spen.handwriting.ICoreHandwritingRecognizer;
import com.samsung.android.spen.pdf.ISpenPdfView;
import com.samsung.android.spen.pdf.SpenPdfCoreLoadResult;
import com.samsung.android.spen.pen.ICoreSpen;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.document.ISpenFillColorEffect;
import com.samsung.android.spen.pen.document.ISpenLineColorEffect;
import com.samsung.android.spen.pen.document.ISpenLineStyleEffect;
import com.samsung.android.spen.pen.document.ISpenNoteDoc;
import com.samsung.android.spen.pen.document.ISpenObjectBase;
import com.samsung.android.spen.pen.document.ISpenObjectContainer;
import com.samsung.android.spen.pen.document.ISpenObjectShape;
import com.samsung.android.spen.pen.document.ISpenObjectStroke;
import com.samsung.android.spen.pen.document.ISpenPageDoc;
import com.samsung.android.spen.pen.document.ISpenPaintingDoc;
import com.samsung.android.spen.pen.document.ISpenPath;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.ICoreSpenCapturePage;
import com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView;
import com.samsung.android.spen.pen.engine.writingview.document.ICoreSpenWritingDocument;
import com.samsung.android.spen.pen.painting.ICoreSpenPaintingSurfaceView;
import com.samsung.android.spen.pen.pen.ICoreSpenPenManager;
import com.samsung.android.spen.pen.recogengine.ICoreSpenRecognizer;
import com.samsung.android.spen.pen.recogengine.ICoreSpenRecognizerManager;
import com.samsung.android.spen.pen.recogengine.ICoreSpenTextRecognizer;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenSettingLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenTypeLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerPopup;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.ICoreSpenEyedropperLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingBrushLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingFavoritePenLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingPenLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingRemoverLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingSelectionLayout;
import com.samsung.android.spen.pen.setting.SpenBrushLayoutInfo;
import com.samsung.android.spen.pen.setting.SpenPenLayoutInfo;
import com.samsung.android.spen.pen.setting.color.ICoreSpenColorPaletteProvider;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import dalvik.system.PathClassLoader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p083d4.C3903p0;
import p257k3.AbstractC6317a;
import p534wx.AbstractC11564l;
import p534wx.C11553a;
import p534wx.C11569q;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u008a\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006ç\u0001è\u0001é\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0012J\u0010\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\u0012J\b\u0010#\u001a\u0004\u0018\u00010$J\b\u0010%\u001a\u0004\u0018\u00010&J\b\u0010'\u001a\u0004\u0018\u00010(J\b\u0010)\u001a\u0004\u0018\u00010*J\b\u0010+\u001a\u0004\u0018\u00010,J\b\u0010-\u001a\u0004\u0018\u00010.J\b\u0010/\u001a\u0004\u0018\u000100J\b\u00101\u001a\u0004\u0018\u000102J\b\u00103\u001a\u0004\u0018\u000104J\b\u00105\u001a\u0004\u0018\u000106J;\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u00010\u00052\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>¢\u0006\u0002\u0010?JW\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u00010\u00052\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010<2\b\u0010A\u001a\u0004\u0018\u00010<2\u0006\u0010B\u001a\u00020C¢\u0006\u0002\u0010DJ\u0018\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020CJ\b\u0010I\u001a\u0004\u0018\u00010JJ\u0010\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010B\u001a\u00020CJ$\u0010I\u001a\u0004\u0018\u00010J2\u001a\u0010K\u001a\u0016\u0012\u0004\u0012\u00020M\u0018\u00010Lj\n\u0012\u0004\u0012\u00020M\u0018\u0001`NJ,\u0010I\u001a\u0004\u0018\u00010J2\u001a\u0010K\u001a\u0016\u0012\u0004\u0012\u00020M\u0018\u00010Lj\n\u0012\u0004\u0012\u00020M\u0018\u0001`N2\u0006\u0010B\u001a\u00020CJ \u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u0010J(\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u0010J0\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u00102\u0006\u0010T\u001a\u00020CJ(\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u0010J(\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\u0006\u0010W\u001a\u00020X2\u0006\u0010V\u001a\u00020\u0010J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00052\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u0010J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00052\u0006\u0010W\u001a\u00020X2\u0006\u0010V\u001a\u00020\u0010J0\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020CJ:\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00052\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020CJ*\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u00102\b\u0010U\u001a\u0004\u0018\u00010\u0005J4\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u0010 \u001a\u00020\u00122\b\u0010U\u001a\u0004\u0018\u00010\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00052\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u0010J\u0010\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u0010]\u001a\u00020\u0001J\u0010\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010 \u001a\u00020\u0012J\u0010\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020cJ \u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u00102\u0006\u0010g\u001a\u00020CJ\u0010\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010 \u001a\u00020\u0012J\b\u0010h\u001a\u0004\u0018\u00010iJ.\u0010j\u001a\u0004\u0018\u00010k2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020n\u0018\u00010\u000f2\u0006\u0010o\u001a\u00020CJ\b\u0010p\u001a\u0004\u0018\u00010qJ\b\u0010r\u001a\u0004\u0018\u00010sJ\u0018\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010v\u001a\u00020wJ\u0016\u0010x\u001a\u00020y2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010z\u001a\u00020CJ\u0018\u0010{\u001a\u0004\u0018\u00010|2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010}\u001a\u00020CJ\b\u0010~\u001a\u0004\u0018\u00010\u007fJ\u0012\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0006\u0010 \u001a\u00020\u0012J*\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0006\u0010 \u001a\u00020\u00122\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0007\u0010\u0085\u0001\u001a\u00020\u0010J\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001J#\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u00012\u0006\u0010 \u001a\u00020\u00122\u0006\u0010V\u001a\u00020\u00102\u0007\u0010\u008a\u0001\u001a\u00020\u0010J6\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0006\u0010 \u001a\u00020\u00122\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020n\u0018\u00010\u000f2\u0007\u0010\u008d\u0001\u001a\u00020C2\t\b\u0002\u0010\u008e\u0001\u001a\u00020CJ-\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u00012\u0006\u0010 \u001a\u00020\u00122\u0006\u0010V\u001a\u00020\u00102\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010<2\u0006\u0010o\u001a\u00020CJ-\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u0091\u0001\u001a\u00020<2\u0007\u0010\u008d\u0001\u001a\u00020CJ.\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u00012\u0006\u0010 \u001a\u00020\u00122\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u00020\u0010J\u001b\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009c\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010\u0094\u0001\u001a\u00020\u0010J\u001b\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010\u009f\u0001\u001a\u00020CJ8\u0010 \u0001\u001a\u0005\u0018\u00010¡\u00012\u0006\u0010 \u001a\u00020\u00122\b\u0010¢\u0001\u001a\u00030£\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020n0\u000fJ\u0012\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u00012\u0006\u0010 \u001a\u00020\u0012J\u001b\u0010¦\u0001\u001a\u0005\u0018\u00010§\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010¨\u0001\u001a\u00020CJ\u001b\u0010©\u0001\u001a\u0005\u0018\u00010ª\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010¨\u0001\u001a\u00020CJ\u0012\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00012\u0006\u0010 \u001a\u00020\u0012J\u0012\u0010\u00ad\u0001\u001a\u0004\u0018\u00010c2\u0007\u0010®\u0001\u001a\u00020\u0001J\u0017\u0010¯\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010°\u00012\u0007\u0010±\u0001\u001a\u00020\u0005J\u0014\u0010²\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010±\u0001\u001a\u00020\u0005H\u0002J9\u0010³\u0001\u001a\u0004\u0018\u00010\u00012\r\u0010´\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b2\u0017\u0010µ\u0001\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000109\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0003\u0010¶\u0001J\u001a\u0010·\u0001\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00122\u0007\u0010¸\u0001\u001a\u00020\u0005H\u0002J\u000f\u0010¹\u0001\u001a\u00020C2\u0006\u0010 \u001a\u00020\u0012J\u0017\u0010º\u0001\u001a\u00020y2\u0006\u0010 \u001a\u00020\u0012H\u0000¢\u0006\u0003\b»\u0001J\u001a\u0010¼\u0001\u001a\u00020C2\u0006\u0010 \u001a\u00020\u00122\u0007\u0010½\u0001\u001a\u00020CH\u0002J\u001c\u0010¾\u0001\u001a\u00020C2\b\u0010¿\u0001\u001a\u00030À\u00012\u0007\u0010Á\u0001\u001a\u00020CH\u0002J\u001b\u0010Â\u0001\u001a\u00020y2\u0006\u0010 \u001a\u00020\u00122\b\u0010¿\u0001\u001a\u00030À\u0001H\u0002J\u0012\u0010Ã\u0001\u001a\u00020y2\u0007\u0010Ä\u0001\u001a\u00020\u0005H\u0002J\u000b\u0010Å\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J\u0015\u0010Æ\u0001\u001a\u0004\u0018\u00010\u001d2\b\u0010Ç\u0001\u001a\u00030È\u0001H\u0002J\u0016\u0010É\u0001\u001a\u00020C2\r\u0010Ê\u0001\u001a\b0Ë\u0001j\u0003`Ì\u0001J\t\u0010Í\u0001\u001a\u00020\u0012H\u0002J\u0014\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00012\u0006\u0010 \u001a\u00020\u0012H\u0002J\u0012\u0010Ð\u0001\u001a\u00030Ñ\u00012\u0006\u0010 \u001a\u00020\u0012H\u0002J\u001d\u0010Ò\u0001\u001a\u00020C2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010Ô\u0001\u001a\u00020\u0010H\u0002J\u0014\u0010Õ\u0001\u001a\u0005\u0018\u00010Ö\u00012\u0006\u0010 \u001a\u00020\u0012H\u0002J\u0013\u0010×\u0001\u001a\u00020y2\b\u0010Ø\u0001\u001a\u00030Ö\u0001H\u0002J\u001a\u0010Ù\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u00010\u000f2\b\u0010Ø\u0001\u001a\u00030Ö\u0001H\u0002J\u0013\u0010Û\u0001\u001a\u00020\u00052\b\u0010Ü\u0001\u001a\u00030Ú\u0001H\u0002J\t\u0010Ý\u0001\u001a\u00020\u0010H\u0002J\n\u0010Þ\u0001\u001a\u00030ß\u0001H\u0002J\u0014\u0010à\u0001\u001a\u00030á\u00012\b\u0010Ø\u0001\u001a\u00030Ö\u0001H\u0002J\u001c\u0010â\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\t\u0010ã\u0001\u001a\u0004\u0018\u00010\u0005H\u0002J#\u0010ä\u0001\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00100\u000f2\r\u0010å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\u0002J\u000f\u0010æ\u0001\u001a\u00030À\u0001*\u00030Ï\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ê\u0001"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader;", "", "<init>", "()V", "TAG", "", "SPEN_CORE_PACKAGE", "GALAXY_STORE_PRODUCT_DETAIL_URI", "SPEN_PDF_VIEW_IMPL_CLASS", "SPEN_CORE_FACTORY_SERVICE", "MIN_SUPPORTED_CLIENT_VERSION_METADATA", "MAX_SUPPORTED_CLIENT_VERSION_METADATA", "trustedCoreSignatureDigests", "", "requiredCoreVersion", "", "", "cachedCoreContext", "Landroid/content/Context;", "cachedAppContext", "cachedClassLoader", "Ldalvik/system/PathClassLoader;", "cachedCoreSourceDir", "cachedCoreVersionCode", "Ljava/lang/Integer;", "cachedConstructors", "", "Ljava/lang/reflect/Constructor;", "coreFactory", "Lcom/samsung/android/spen/SpenCoreFactory;", "loadSpenPdfView", "Lcom/samsung/android/spen/pdf/SpenPdfCoreLoadResult;", StateHandler.KEY_APP_STATE, "createSpenPdfView", "Lcom/samsung/android/spen/pdf/ISpenPdfView;", "createSpenPath", "Lcom/samsung/android/spen/pen/document/ISpenPath;", "createSpenLineStyleEffect", "Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "createSpenFillColorEffect", "Lcom/samsung/android/spen/pen/document/ISpenFillColorEffect;", "createSpenLineColorEffect", "Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;", "createSpenSettingPenInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "createSpenSettingUIPenInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "createSpenSettingRemoverInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "createSpen", "Lcom/samsung/android/spen/pen/ICoreSpen;", "createHandwritingRecognizer", "Lcom/samsung/android/spen/handwriting/ICoreHandwritingRecognizer;", "createSpenObjectStroke", "Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "penName", "points", "", "Landroid/graphics/PointF;", "pressures", "", "timeStamps", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I)Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "tilts", "orientations", "isTemplateObject", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I[F[FZ)Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "createSpenObjectShape", "Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "type", "hasStroke", "createSpenObjectContainer", "Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;", "objectList", "Ljava/util/ArrayList;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "Lkotlin/collections/ArrayList;", "createSpenNoteDoc", "Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, IParameterKey.SRC_ORIENT, "isSaveHistory", "filePath", "mode", "rotation", "", "password", "discardUnsavedData", "createSpenPaintingDoc", "Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "rawPaintingDoc", "createSpenPaintingSurfaceView", "Lcom/samsung/android/spen/pen/painting/ICoreSpenPaintingSurfaceView;", "createSpenWritingDocument", "Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "pageDoc", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "createSpenWritingView", "Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "drawingType", "isAsyncDrawing", "createSpenPenManager", "Lcom/samsung/android/spen/pen/pen/ICoreSpenPenManager;", "createSpenPenLayoutInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "paletteList", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "supportEyedropper", "createSpenColorSettingInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "createSpenColorPaletteProvider", "Lcom/samsung/android/spen/pen/setting/color/ICoreSpenColorPaletteProvider;", "createSpenSettingPenLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingPenLayout;", "layoutInfo", "Lcom/samsung/android/spen/pen/setting/SpenPenLayoutInfo;", "enableDynamicSettingWorkaround", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "createSpenSettingRemoverLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingRemoverLayout;", "supportHighlighterOnly", "createSpenSettingSelectionInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "createSpenSettingSelectionLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout;", "createSpenColorSettingPopup", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingPopup;", "swatchList", "maxSelectCount", "createSpenBrushLayoutInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "createSpenSettingFavoritePenLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingFavoritePenLayout;", "penCount", "createSpenColorLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "isSupportEyedropper", "isUseForBrush", "createSpenColorPickerLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerLayout;", "hsvColor", "createSpenColorPickerPopup", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerPopup;", "viewMode", "createSpenEyedropperLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenEyedropperLayout;", "canvasLayout", "Landroid/view/ViewGroup;", "startMargin", "topMargin", "createSpenBrushPenTypeLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenTypeLayout;", "createSpenBrushPenSettingLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenSettingLayout;", "needSeekBarStroke", "createSpenSettingBrushLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingBrushLayout;", "childInfo", "Lcom/samsung/android/spen/pen/setting/SpenBrushLayoutInfo;", "createSpenRecognizerManager", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizerManager;", "createSpenRecognizer", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;", "createPluginObject", "createSpenTextRecognizer", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer;", "createSpenCapturePage", "Lcom/samsung/android/spen/pen/engine/ICoreSpenCapturePage;", "createSpenPageDoc", "rawPageDoc", "loadOtherClass", "Ljava/lang/Class;", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "newCoreInstance", "invokeCoreConstructor", "constructor", "args", "(Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Ljava/lang/Object;", "createCoreInstance", "implClassName", "ensureCoreRuntime", "requireCoreRuntime", "requireCoreRuntime$SPenApi_release", "ensureCoreRuntimeInternal", "throwCompatibilityException", "handleCompatibilityFailure", "exception", "Lcom/samsung/android/spen/SpenCompatibilityException;", "shouldThrow", "handleCoreResolution", "clearCoreRuntimeCache", "reason", "coreContextOrNull", "loadCoreFactory", "classLoader", "Ljava/lang/ClassLoader;", "isCoreCompatibilityError", "error", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "requireAppContext", "ensureCoreAvailable", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "readSupportedClientVersionRange", "Lcom/samsung/android/spen/SpenLoader$SupportedClientVersionRange;", "isCoreUpdateRequired", "installedVersionName", "installedVersionCode", "getInstalledCorePackageInfo", "Landroid/content/pm/PackageInfo;", "verifyCorePackageSignature", "packageInfo", "extractSignatures", "Landroid/content/pm/Signature;", "sha256Digest", "signature", "packageInfoFlags", "coreGalaxyStoreUri", "Landroid/net/Uri;", "getLongVersionCode", "", "parseVersionName", "versionName", "compareTo", "other", "toCompatibilityException", "SpenCoreClassLoader", "VersionCheckResult", "SupportedClientVersionRange", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenLoader {
    private static final String GALAXY_STORE_PRODUCT_DETAIL_URI = "samsungapps://ProductDetail/";
    public static final SpenLoader INSTANCE = new SpenLoader();
    private static final String MAX_SUPPORTED_CLIENT_VERSION_METADATA = "com.samsung.android.spen.core.MAX_SUPPORTED_CLIENT_VERSION";
    private static final String MIN_SUPPORTED_CLIENT_VERSION_METADATA = "com.samsung.android.spen.core.MIN_SUPPORTED_CLIENT_VERSION";
    private static final String SPEN_CORE_FACTORY_SERVICE = "META-INF/services/com.samsung.android.spen.SpenCoreFactory";
    private static final String SPEN_CORE_PACKAGE = "com.samsung.android.spen.core";
    private static final String SPEN_PDF_VIEW_IMPL_CLASS = "com.samsung.android.spen.core.SpenPdfViewImpl";
    private static final String TAG = "SpenLoader";
    private static Context cachedAppContext;
    private static PathClassLoader cachedClassLoader;
    private static final Map<String, Constructor<?>> cachedConstructors;
    private static Context cachedCoreContext;
    private static String cachedCoreSourceDir;
    private static Integer cachedCoreVersionCode;
    private static SpenCoreFactory coreFactory;
    private static final List<Integer> requiredCoreVersion;
    private static final Set<String> trustedCoreSignatureDigests;

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$SpenCoreClassLoader;", "Ldalvik/system/PathClassLoader;", "dexPath", "", "librarySearchPath", "parent", "Ljava/lang/ClassLoader;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)V", "parentFirstClasses", "", "childFirstPrefixes", "", "parentFirstPrefixes", "loadClass", "Ljava/lang/Class;", "name", "resolve", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class SpenCoreClassLoader extends PathClassLoader {
        private final List<String> childFirstPrefixes;
        private final Set<String> parentFirstClasses;
        private final List<String> parentFirstPrefixes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpenCoreClassLoader(String dexPath, String str, ClassLoader parent) {
            super(dexPath, str, parent);
            AbstractC6405j.m14278f(dexPath, "dexPath");
            AbstractC6405j.m14278f(parent, "parent");
            this.parentFirstClasses = AbstractC7329l.m15683Q(new String[]{"com.samsung.android.sdk.SsdkUnsupportedException", "com.samsung.android.spen.SpenCompatibilityException", "com.samsung.android.spen.SpenCompatibilityException$Reason"});
            this.childFirstPrefixes = AbstractC7333p.m15780j("com.samsung.android.sdk.", "com.samsung.android.spen.", "kotlin.", "kotlinx.", "androidx.annotation.", "androidx.core.", "androidx.constraintlayout.", "androidx.collection.", "androidx.recyclerview.", "androidx.appcompat.", "androidx.graphics.");
            this.parentFirstPrefixes = AbstractC7333p.m15780j("android.", "androidx.", "java.", "javax.", "dalvik.");
        }

        @Override // java.lang.ClassLoader
        public Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            AbstractC6405j.m14278f(name, "name");
            if (this.parentFirstClasses.contains(name)) {
                Class<?> clsLoadClass = super.loadClass(name, resolve);
                AbstractC6405j.m14277e(clsLoadClass, "loadClass(...)");
                return clsLoadClass;
            }
            List<String> list = this.childFirstPrefixes;
            if (list == null || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC12172v.m21694o(name, (String) it.next(), false)) {
                        Class<?> clsFindLoadedClass = findLoadedClass(name);
                        if (clsFindLoadedClass == null) {
                            try {
                                Class<?> clsFindClass = findClass(name);
                                if (resolve) {
                                    resolveClass(clsFindClass);
                                }
                                AbstractC6405j.m14275c(clsFindClass);
                                return clsFindClass;
                            } catch (ClassNotFoundException unused) {
                                break;
                            }
                        }
                        if (resolve) {
                            resolveClass(clsFindLoadedClass);
                        }
                        return clsFindLoadedClass;
                    }
                }
            }
            List<String> list2 = this.parentFirstPrefixes;
            if (list2 == null || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC12172v.m21694o(name, (String) it2.next(), false)) {
                        Class<?> clsLoadClass2 = super.loadClass(name, resolve);
                        AbstractC6405j.m14277e(clsLoadClass2, "loadClass(...)");
                        return clsLoadClass2;
                    }
                }
            }
            Class<?> clsLoadClass3 = super.loadClass(name, resolve);
            AbstractC6405j.m14277e(clsLoadClass3, "loadClass(...)");
            return clsLoadClass3;
        }
    }

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$SupportedClientVersionRange;", "", "minVersionName", "", "maxVersionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMinVersionName", "()Ljava/lang/String;", "getMaxVersionName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SupportedClientVersionRange {
        private final String maxVersionName;
        private final String minVersionName;

        public SupportedClientVersionRange(String str, String str2) {
            this.minVersionName = str;
            this.maxVersionName = str2;
        }

        public static /* synthetic */ SupportedClientVersionRange copy$default(SupportedClientVersionRange supportedClientVersionRange, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = supportedClientVersionRange.minVersionName;
            }
            if ((i11 & 2) != 0) {
                str2 = supportedClientVersionRange.maxVersionName;
            }
            return supportedClientVersionRange.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMinVersionName() {
            return this.minVersionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMaxVersionName() {
            return this.maxVersionName;
        }

        public final SupportedClientVersionRange copy(String minVersionName, String maxVersionName) {
            return new SupportedClientVersionRange(minVersionName, maxVersionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SupportedClientVersionRange)) {
                return false;
            }
            SupportedClientVersionRange supportedClientVersionRange = (SupportedClientVersionRange) other;
            return AbstractC6405j.m14274b(this.minVersionName, supportedClientVersionRange.minVersionName) && AbstractC6405j.m14274b(this.maxVersionName, supportedClientVersionRange.maxVersionName);
        }

        public final String getMaxVersionName() {
            return this.maxVersionName;
        }

        public final String getMinVersionName() {
            return this.minVersionName;
        }

        public int hashCode() {
            String str = this.minVersionName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.maxVersionName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SupportedClientVersionRange(minVersionName=");
            sb2.append(this.minVersionName);
            sb2.append(", maxVersionName=");
            return AbstractC8471a.m17550k(sb2, this.maxVersionName, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "", "<init>", "()V", "Installed", "UpdateRequired", "ClientUpdateRequired", "CoreVersionNotSupported", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$ClientUpdateRequired;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$CoreVersionNotSupported;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$Installed;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$UpdateRequired;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class VersionCheckResult {

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$ClientUpdateRequired;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "installedVersionCode", "", "installedVersionName", "", "clientVersionName", "minSupportedClientVersionName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "getClientVersionName", "getMinSupportedClientVersionName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class ClientUpdateRequired extends VersionCheckResult {
            private final String clientVersionName;
            private final int installedVersionCode;
            private final String installedVersionName;
            private final String minSupportedClientVersionName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClientUpdateRequired(int i11, String str, String clientVersionName, String minSupportedClientVersionName) {
                super(null);
                AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
                AbstractC6405j.m14278f(minSupportedClientVersionName, "minSupportedClientVersionName");
                this.installedVersionCode = i11;
                this.installedVersionName = str;
                this.clientVersionName = clientVersionName;
                this.minSupportedClientVersionName = minSupportedClientVersionName;
            }

            public static /* synthetic */ ClientUpdateRequired copy$default(ClientUpdateRequired clientUpdateRequired, int i11, String str, String str2, String str3, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    i11 = clientUpdateRequired.installedVersionCode;
                }
                if ((i12 & 2) != 0) {
                    str = clientUpdateRequired.installedVersionName;
                }
                if ((i12 & 4) != 0) {
                    str2 = clientUpdateRequired.clientVersionName;
                }
                if ((i12 & 8) != 0) {
                    str3 = clientUpdateRequired.minSupportedClientVersionName;
                }
                return clientUpdateRequired.copy(i11, str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getClientVersionName() {
                return this.clientVersionName;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getMinSupportedClientVersionName() {
                return this.minSupportedClientVersionName;
            }

            public final ClientUpdateRequired copy(int installedVersionCode, String installedVersionName, String clientVersionName, String minSupportedClientVersionName) {
                AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
                AbstractC6405j.m14278f(minSupportedClientVersionName, "minSupportedClientVersionName");
                return new ClientUpdateRequired(installedVersionCode, installedVersionName, clientVersionName, minSupportedClientVersionName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ClientUpdateRequired)) {
                    return false;
                }
                ClientUpdateRequired clientUpdateRequired = (ClientUpdateRequired) other;
                return this.installedVersionCode == clientUpdateRequired.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, clientUpdateRequired.installedVersionName) && AbstractC6405j.m14274b(this.clientVersionName, clientUpdateRequired.clientVersionName) && AbstractC6405j.m14274b(this.minSupportedClientVersionName, clientUpdateRequired.minSupportedClientVersionName);
            }

            public final String getClientVersionName() {
                return this.clientVersionName;
            }

            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public final String getMinSupportedClientVersionName() {
                return this.minSupportedClientVersionName;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.installedVersionCode) * 31;
                String str = this.installedVersionName;
                return this.minSupportedClientVersionName.hashCode() + AbstractC6317a.m14159c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.clientVersionName);
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("ClientUpdateRequired(installedVersionCode=");
                sb2.append(this.installedVersionCode);
                sb2.append(", installedVersionName=");
                sb2.append(this.installedVersionName);
                sb2.append(", clientVersionName=");
                sb2.append(this.clientVersionName);
                sb2.append(", minSupportedClientVersionName=");
                return AbstractC8471a.m17550k(sb2, this.minSupportedClientVersionName, ')');
            }
        }

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$CoreVersionNotSupported;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "installedVersionCode", "", "installedVersionName", "", "clientVersionName", "maxSupportedClientVersionName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "getClientVersionName", "getMaxSupportedClientVersionName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class CoreVersionNotSupported extends VersionCheckResult {
            private final String clientVersionName;
            private final int installedVersionCode;
            private final String installedVersionName;
            private final String maxSupportedClientVersionName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CoreVersionNotSupported(int i11, String str, String clientVersionName, String maxSupportedClientVersionName) {
                super(null);
                AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
                AbstractC6405j.m14278f(maxSupportedClientVersionName, "maxSupportedClientVersionName");
                this.installedVersionCode = i11;
                this.installedVersionName = str;
                this.clientVersionName = clientVersionName;
                this.maxSupportedClientVersionName = maxSupportedClientVersionName;
            }

            public static /* synthetic */ CoreVersionNotSupported copy$default(CoreVersionNotSupported coreVersionNotSupported, int i11, String str, String str2, String str3, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    i11 = coreVersionNotSupported.installedVersionCode;
                }
                if ((i12 & 2) != 0) {
                    str = coreVersionNotSupported.installedVersionName;
                }
                if ((i12 & 4) != 0) {
                    str2 = coreVersionNotSupported.clientVersionName;
                }
                if ((i12 & 8) != 0) {
                    str3 = coreVersionNotSupported.maxSupportedClientVersionName;
                }
                return coreVersionNotSupported.copy(i11, str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getClientVersionName() {
                return this.clientVersionName;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getMaxSupportedClientVersionName() {
                return this.maxSupportedClientVersionName;
            }

            public final CoreVersionNotSupported copy(int installedVersionCode, String installedVersionName, String clientVersionName, String maxSupportedClientVersionName) {
                AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
                AbstractC6405j.m14278f(maxSupportedClientVersionName, "maxSupportedClientVersionName");
                return new CoreVersionNotSupported(installedVersionCode, installedVersionName, clientVersionName, maxSupportedClientVersionName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CoreVersionNotSupported)) {
                    return false;
                }
                CoreVersionNotSupported coreVersionNotSupported = (CoreVersionNotSupported) other;
                return this.installedVersionCode == coreVersionNotSupported.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, coreVersionNotSupported.installedVersionName) && AbstractC6405j.m14274b(this.clientVersionName, coreVersionNotSupported.clientVersionName) && AbstractC6405j.m14274b(this.maxSupportedClientVersionName, coreVersionNotSupported.maxSupportedClientVersionName);
            }

            public final String getClientVersionName() {
                return this.clientVersionName;
            }

            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public final String getMaxSupportedClientVersionName() {
                return this.maxSupportedClientVersionName;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.installedVersionCode) * 31;
                String str = this.installedVersionName;
                return this.maxSupportedClientVersionName.hashCode() + AbstractC6317a.m14159c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.clientVersionName);
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("CoreVersionNotSupported(installedVersionCode=");
                sb2.append(this.installedVersionCode);
                sb2.append(", installedVersionName=");
                sb2.append(this.installedVersionName);
                sb2.append(", clientVersionName=");
                sb2.append(this.clientVersionName);
                sb2.append(", maxSupportedClientVersionName=");
                return AbstractC8471a.m17550k(sb2, this.maxSupportedClientVersionName, ')');
            }
        }

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$Installed;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "installedVersionCode", "", "installedVersionName", "", "<init>", "(ILjava/lang/String;)V", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Installed extends VersionCheckResult {
            private final int installedVersionCode;
            private final String installedVersionName;

            public Installed(int i11, String str) {
                super(null);
                this.installedVersionCode = i11;
                this.installedVersionName = str;
            }

            public static /* synthetic */ Installed copy$default(Installed installed, int i11, String str, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    i11 = installed.installedVersionCode;
                }
                if ((i12 & 2) != 0) {
                    str = installed.installedVersionName;
                }
                return installed.copy(i11, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public final Installed copy(int installedVersionCode, String installedVersionName) {
                return new Installed(installedVersionCode, installedVersionName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Installed)) {
                    return false;
                }
                Installed installed = (Installed) other;
                return this.installedVersionCode == installed.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, installed.installedVersionName);
            }

            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.installedVersionCode) * 31;
                String str = this.installedVersionName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("Installed(installedVersionCode=");
                sb2.append(this.installedVersionCode);
                sb2.append(", installedVersionName=");
                return AbstractC8471a.m17550k(sb2, this.installedVersionName, ')');
            }
        }

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/spen/SpenLoader$VersionCheckResult$UpdateRequired;", "Lcom/samsung/android/spen/SpenLoader$VersionCheckResult;", "installedVersionCode", "", "installedVersionName", "", "<init>", "(ILjava/lang/String;)V", "getInstalledVersionCode", "()I", "getInstalledVersionName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class UpdateRequired extends VersionCheckResult {
            private final int installedVersionCode;
            private final String installedVersionName;

            public UpdateRequired(int i11, String str) {
                super(null);
                this.installedVersionCode = i11;
                this.installedVersionName = str;
            }

            public static /* synthetic */ UpdateRequired copy$default(UpdateRequired updateRequired, int i11, String str, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    i11 = updateRequired.installedVersionCode;
                }
                if ((i12 & 2) != 0) {
                    str = updateRequired.installedVersionName;
                }
                return updateRequired.copy(i11, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public final UpdateRequired copy(int installedVersionCode, String installedVersionName) {
                return new UpdateRequired(installedVersionCode, installedVersionName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateRequired)) {
                    return false;
                }
                UpdateRequired updateRequired = (UpdateRequired) other;
                return this.installedVersionCode == updateRequired.installedVersionCode && AbstractC6405j.m14274b(this.installedVersionName, updateRequired.installedVersionName);
            }

            public final int getInstalledVersionCode() {
                return this.installedVersionCode;
            }

            public final String getInstalledVersionName() {
                return this.installedVersionName;
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.installedVersionCode) * 31;
                String str = this.installedVersionName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("UpdateRequired(installedVersionCode=");
                sb2.append(this.installedVersionCode);
                sb2.append(", installedVersionName=");
                return AbstractC8471a.m17550k(sb2, this.installedVersionName, ')');
            }
        }

        public /* synthetic */ VersionCheckResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private VersionCheckResult() {
        }
    }

    static {
        List listM21660O = AbstractC12165o.m21660O(BuildConfig.TRUSTED_CORE_SIGNATURE_DIGESTS, new char[]{';'});
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21660O, 10));
        Iterator it = listM21660O.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21669X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        trustedCoreSignatureDigests = AbstractC7332o.m15711A0(arrayList2);
        requiredCoreVersion = INSTANCE.parseVersionName(BuildConfig.REQUIRED_CORE_VERSION_NAME);
        cachedConstructors = new LinkedHashMap();
    }

    private SpenLoader() {
    }

    private final void clearCoreRuntimeCache(String reason) {
        if (cachedCoreContext == null && cachedClassLoader == null && coreFactory == null && cachedConstructors.isEmpty() && cachedCoreSourceDir == null && cachedCoreVersionCode == null) {
            return;
        }
        Log.i(TAG, "Clearing SPen core runtime cache: " + reason);
        cachedCoreContext = null;
        cachedClassLoader = null;
        coreFactory = null;
        cachedConstructors.clear();
        cachedCoreSourceDir = null;
        cachedCoreVersionCode = null;
    }

    private final int compareTo(List<Integer> list, List<Integer> list2) {
        AbstractC6405j.m14278f(list, "<this>");
        int iMax = Math.max(list.size(), list2.size());
        int i11 = 0;
        while (i11 < iMax) {
            int iIntValue = ((i11 < 0 || i11 >= list.size()) ? 0 : list.get(i11)).intValue();
            int iIntValue2 = ((i11 < 0 || i11 >= list2.size()) ? 0 : list2.get(i11)).intValue();
            if (iIntValue != iIntValue2) {
                return AbstractC6405j.m14279g(iIntValue, iIntValue2);
            }
            i11++;
        }
        return 0;
    }

    private final Context coreContextOrNull() {
        return cachedCoreContext;
    }

    private final Uri coreGalaxyStoreUri() {
        Uri uri = Uri.parse("samsungapps://ProductDetail/com.samsung.android.spen.core");
        AbstractC6405j.m14277e(uri, "parse(...)");
        return uri;
    }

    private final Object createCoreInstance(Context appContext, String implClassName) throws NoSuchMethodException {
        if (!ensureCoreRuntime(appContext)) {
            throw new IllegalStateException("SPen core runtime is not available");
        }
        Map<String, Constructor<?>> map = cachedConstructors;
        Constructor<?> constructor = map.get(implClassName);
        if (constructor == null) {
            PathClassLoader pathClassLoader = cachedClassLoader;
            AbstractC6405j.m14275c(pathClassLoader);
            constructor = pathClassLoader.loadClass(implClassName).getConstructor(Context.class, Context.class);
            AbstractC6405j.m14277e(constructor, "getConstructor(...)");
            map.put(implClassName, constructor);
        }
        Object objInvokeCoreConstructor = invokeCoreConstructor(constructor, cachedCoreContext, appContext);
        if (objInvokeCoreConstructor != null) {
            return objInvokeCoreConstructor;
        }
        throw new IllegalStateException(AbstractC2834b.m8492i("Failed to load SPen core implementation: ", implClassName));
    }

    public static /* synthetic */ ICoreSpenColorLayout createSpenColorLayout$default(SpenLoader spenLoader, Context context, List list, boolean z9, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return spenLoader.createSpenColorLayout(context, list, z9, z11);
    }

    private final VersionCheckResult ensureCoreAvailable(Context appContext) throws NoSuchAlgorithmException {
        PackageInfo installedCorePackageInfo = getInstalledCorePackageInfo(appContext);
        if (installedCorePackageInfo == null) {
            return null;
        }
        verifyCorePackageSignature(installedCorePackageInfo);
        int longVersionCode = (int) getLongVersionCode(installedCorePackageInfo);
        String str = installedCorePackageInfo.versionName;
        SupportedClientVersionRange supportedClientVersionRange = readSupportedClientVersionRange(appContext);
        ClientCompatibilityDecision clientCompatibilityDecisionEvaluateClientVersion = CoreCompatibilityPolicy.INSTANCE.evaluateClientVersion(BuildConfig.CLIENT_API_VERSION_NAME, supportedClientVersionRange.getMinVersionName(), supportedClientVersionRange.getMaxVersionName());
        if (clientCompatibilityDecisionEvaluateClientVersion instanceof ClientCompatibilityDecision.Compatible) {
            return isCoreUpdateRequired(str, longVersionCode) ? new VersionCheckResult.UpdateRequired(longVersionCode, str) : new VersionCheckResult.Installed(longVersionCode, str);
        }
        if (clientCompatibilityDecisionEvaluateClientVersion instanceof ClientCompatibilityDecision.ClientUpdateRequired) {
            ClientCompatibilityDecision.ClientUpdateRequired clientUpdateRequired = (ClientCompatibilityDecision.ClientUpdateRequired) clientCompatibilityDecisionEvaluateClientVersion;
            return new VersionCheckResult.ClientUpdateRequired(longVersionCode, str, clientUpdateRequired.getClientVersionName(), clientUpdateRequired.getMinSupportedClientVersionName());
        }
        if (clientCompatibilityDecisionEvaluateClientVersion instanceof ClientCompatibilityDecision.CoreUpdateRequired) {
            ClientCompatibilityDecision.CoreUpdateRequired coreUpdateRequired = (ClientCompatibilityDecision.CoreUpdateRequired) clientCompatibilityDecisionEvaluateClientVersion;
            return new VersionCheckResult.CoreVersionNotSupported(longVersionCode, str, coreUpdateRequired.getClientVersionName(), coreUpdateRequired.getMaxSupportedClientVersionName());
        }
        if (!(clientCompatibilityDecisionEvaluateClientVersion instanceof ClientCompatibilityDecision.InvalidConfiguration)) {
            throw new C0436e0(7);
        }
        throw new IllegalStateException("SPen core compatibility metadata is invalid: " + ((ClientCompatibilityDecision.InvalidConfiguration) clientCompatibilityDecisionEvaluateClientVersion).getMessage());
    }

    private final boolean ensureCoreRuntimeInternal(Context appContext, boolean throwCompatibilityException) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        Integer num;
        VersionCheckResult versionCheckResultEnsureCoreAvailable = ensureCoreAvailable(appContext);
        if (versionCheckResultEnsureCoreAvailable == null) {
            clearCoreRuntimeCache("core not installed");
            Log.e(TAG, "SPen core is not installed.");
            return handleCompatibilityFailure(new SpenCompatibilityException(SpenCompatibilityException.Reason.CORE_NOT_INSTALLED, null, "SPen core is not installed.", 2, null), throwCompatibilityException);
        }
        if (versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.UpdateRequired) {
            clearCoreRuntimeCache("core update required");
            StringBuilder sb2 = new StringBuilder("SPen core update required. Installed=");
            VersionCheckResult.UpdateRequired updateRequired = (VersionCheckResult.UpdateRequired) versionCheckResultEnsureCoreAvailable;
            sb2.append(updateRequired.getInstalledVersionCode());
            sb2.append('(');
            sb2.append(updateRequired.getInstalledVersionName());
            sb2.append("), Required=1.0.12.0");
            Log.e(TAG, sb2.toString());
            SpenCompatibilityException compatibilityException = toCompatibilityException(versionCheckResultEnsureCoreAvailable);
            handleCoreResolution(appContext, compatibilityException);
            return handleCompatibilityFailure(compatibilityException, throwCompatibilityException);
        }
        if (versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.ClientUpdateRequired) {
            clearCoreRuntimeCache("client version not supported");
            StringBuilder sb3 = new StringBuilder("Client API version is no longer supported. Client=");
            VersionCheckResult.ClientUpdateRequired clientUpdateRequired = (VersionCheckResult.ClientUpdateRequired) versionCheckResultEnsureCoreAvailable;
            sb3.append(clientUpdateRequired.getClientVersionName());
            sb3.append(", Minimum=");
            sb3.append(clientUpdateRequired.getMinSupportedClientVersionName());
            Log.e(TAG, sb3.toString());
            return handleCompatibilityFailure(toCompatibilityException(versionCheckResultEnsureCoreAvailable), throwCompatibilityException);
        }
        if (versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.CoreVersionNotSupported) {
            clearCoreRuntimeCache("core version not supported");
            StringBuilder sb4 = new StringBuilder("SPen core does not support this client API version. Client=");
            VersionCheckResult.CoreVersionNotSupported coreVersionNotSupported = (VersionCheckResult.CoreVersionNotSupported) versionCheckResultEnsureCoreAvailable;
            sb4.append(coreVersionNotSupported.getClientVersionName());
            sb4.append(", Maximum=");
            sb4.append(coreVersionNotSupported.getMaxSupportedClientVersionName());
            Log.e(TAG, sb4.toString());
            return handleCompatibilityFailure(toCompatibilityException(versionCheckResultEnsureCoreAvailable), throwCompatibilityException);
        }
        if (!(versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.Installed)) {
            throw new C0436e0(7);
        }
        cachedAppContext = appContext.getApplicationContext();
        PackageInfo installedCorePackageInfo = getInstalledCorePackageInfo(appContext);
        if (installedCorePackageInfo != null) {
            int longVersionCode = (int) getLongVersionCode(installedCorePackageInfo);
            try {
                String str = appContext.getPackageManager().getApplicationInfo(SPEN_CORE_PACKAGE, 0).sourceDir;
                if (cachedCoreContext != null && cachedClassLoader != null && coreFactory != null) {
                    if (AbstractC6405j.m14274b(cachedCoreSourceDir, str) && (num = cachedCoreVersionCode) != null && num.intValue() == longVersionCode) {
                        return true;
                    }
                    StringBuilder sb5 = new StringBuilder("core package changed (sourceDir/versionCode: ");
                    sb5.append(cachedCoreSourceDir);
                    sb5.append('/');
                    sb5.append(cachedCoreVersionCode);
                    sb5.append(" -> ");
                    sb5.append(str);
                    sb5.append('/');
                    clearCoreRuntimeCache(AbstractC0073a.m166r(sb5, longVersionCode, ')'));
                }
                Context contextCreatePackageContext = appContext.createPackageContext(SPEN_CORE_PACKAGE, 0);
                cachedCoreContext = contextCreatePackageContext;
                AbstractC6405j.m14275c(contextCreatePackageContext);
                ApplicationInfo applicationInfo = contextCreatePackageContext.getApplicationInfo();
                String strM15727O = AbstractC7332o.m15727O(AbstractC7333p.m15780j(applicationInfo.nativeLibraryDir, applicationInfo.sourceDir + "!/lib/" + Build.SUPPORTED_ABIS[0]), ":", null, null, null, 62);
                long jNanoTime = System.nanoTime();
                String sourceDir = applicationInfo.sourceDir;
                AbstractC6405j.m14277e(sourceDir, "sourceDir");
                ClassLoader classLoader = appContext.getClassLoader();
                AbstractC6405j.m14277e(classLoader, "getClassLoader(...)");
                cachedClassLoader = new SpenCoreClassLoader(sourceDir, strM15727O, classLoader);
                Log.i(TAG, "PathClassLoader created in " + String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf((System.nanoTime() - jNanoTime) / 1000000.0d)}, 1)) + " ms");
                PathClassLoader pathClassLoader = cachedClassLoader;
                AbstractC6405j.m14275c(pathClassLoader);
                SpenCoreFactory spenCoreFactoryLoadCoreFactory = loadCoreFactory(pathClassLoader);
                coreFactory = spenCoreFactoryLoadCoreFactory;
                if (spenCoreFactoryLoadCoreFactory == null) {
                    clearCoreRuntimeCache("core factory missing");
                    Log.e(TAG, "SPen core factory implementation not found. Please check if the spen-core module has a service provider for com.samsung.android.spen.SpenCoreFactory.");
                    return false;
                }
                cachedCoreSourceDir = str;
                cachedCoreVersionCode = Integer.valueOf(longVersionCode);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    private final List<Signature> extractSignatures(PackageInfo packageInfo) {
        List<Signature> listM15681O;
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            throw new IllegalStateException("SPen core signingInfo is unavailable.");
        }
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            AbstractC6405j.m14277e(apkContentsSigners, "getApkContentsSigners(...)");
            listM15681O = AbstractC7329l.m15681O(apkContentsSigners);
        } else {
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            AbstractC6405j.m14277e(signingCertificateHistory, "getSigningCertificateHistory(...)");
            listM15681O = AbstractC7329l.m15681O(signingCertificateHistory);
        }
        if (listM15681O.isEmpty()) {
            throw new IllegalStateException("SPen core signature data is empty.");
        }
        return listM15681O;
    }

    private final PackageInfo getInstalledCorePackageInfo(Context appContext) {
        try {
            return appContext.getPackageManager().getPackageInfo(SPEN_CORE_PACKAGE, packageInfoFlags());
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final long getLongVersionCode(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    private final boolean handleCompatibilityFailure(SpenCompatibilityException exception, boolean shouldThrow) {
        if (shouldThrow) {
            throw exception;
        }
        return false;
    }

    private final void handleCoreResolution(Context appContext, SpenCompatibilityException exception) {
        if (exception.resolve(appContext)) {
            return;
        }
        Log.e(TAG, "SPen Core resolution is not available.");
    }

    private final Object invokeCoreConstructor(Constructor<?> constructor, Object... args) {
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(Arrays.copyOf(args, args.length));
        } catch (ReflectiveOperationException e2) {
            Log.e(TAG, "Failed to invoke constructor: ".concat(constructor.getDeclaringClass().getName()), e2);
            return null;
        }
    }

    private final boolean isCoreUpdateRequired(String installedVersionName, int installedVersionCode) {
        List<Integer> list;
        List<Integer> versionName = parseVersionName(installedVersionName);
        if (versionName != null && (list = requiredCoreVersion) != null) {
            return compareTo(versionName, list) < 0;
        }
        if (requiredCoreVersion == null) {
            Log.w(TAG, "Required SPen core versionName '1.0.12.0' is not numeric. Falling back to versionCode comparison.");
        } else if (installedVersionName == null || AbstractC12165o.m21648C(installedVersionName)) {
            Log.w(TAG, "Installed SPen core versionName is missing. Falling back to versionCode comparison.");
        } else if (versionName == null) {
            Log.w(TAG, "Installed SPen core versionName '" + installedVersionName + "' is not numeric. Falling back to versionCode comparison.");
        }
        return installedVersionCode < 11200;
    }

    private final SpenCoreFactory loadCoreFactory(ClassLoader classLoader) {
        Object objInvoke;
        try {
            InputStream resourceAsStream = classLoader.getResourceAsStream(SPEN_CORE_FACTORY_SERVICE);
            if (resourceAsStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                try {
                    C11569q c11569qM20817j = AbstractC11564l.m20817j(new C11553a(new C3903p0(7, bufferedReader)), new C1701c(11));
                    Iterator it = c11569qM20817j.f44686a.iterator();
                    do {
                        if (!it.hasNext()) {
                            objInvoke = null;
                            break;
                        }
                        objInvoke = c11569qM20817j.f44687b.invoke(it.next());
                    } while (((String) objInvoke).length() <= 0);
                    String str = (String) objInvoke;
                    bufferedReader.close();
                    if (str != null) {
                        Object objNewInstance = classLoader.loadClass(str).getDeclaredConstructor(null).newInstance(null);
                        if (objNewInstance instanceof SpenCoreFactory) {
                            return (SpenCoreFactory) objNewInstance;
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
            Log.e(TAG, "SpenCoreFactory service file not found: META-INF/services/com.samsung.android.spen.SpenCoreFactory");
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to load SpenCoreFactory", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadCoreFactory$lambda$10$lambda$8(String it) {
        AbstractC6405j.m14278f(it, "it");
        return AbstractC12165o.m21669X(AbstractC12165o.m21667V(it, '#')).toString();
    }

    private final Object newCoreInstance(String className) {
        Class<?> clsLoadOtherClass = loadOtherClass(className);
        if (clsLoadOtherClass == null) {
            return null;
        }
        try {
            return clsLoadOtherClass.getDeclaredConstructor(null).newInstance(null);
        } catch (ReflectiveOperationException e2) {
            Log.e(TAG, "Failed to instantiate: " + className, e2);
            return null;
        }
    }

    private final int packageInfoFlags() {
        return 134217728;
    }

    private final List<Integer> parseVersionName(String versionName) {
        if (versionName == null || AbstractC12165o.m21648C(versionName)) {
            return null;
        }
        List listM21660O = AbstractC12165o.m21660O(versionName, new char[]{'.'});
        if (listM21660O.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21660O, 10));
        Iterator it = listM21660O.iterator();
        while (it.hasNext()) {
            Integer numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21669X((String) it.next()).toString());
            if (numM21695p == null) {
                return null;
            }
            arrayList.add(numM21695p);
        }
        return arrayList;
    }

    private final SupportedClientVersionRange readSupportedClientVersionRange(Context appContext) {
        try {
            ApplicationInfo applicationInfo = appContext.getPackageManager().getApplicationInfo(SPEN_CORE_PACKAGE, 128);
            AbstractC6405j.m14275c(applicationInfo);
            Bundle bundle = applicationInfo.metaData;
            return new SupportedClientVersionRange(bundle != null ? bundle.getString(MIN_SUPPORTED_CLIENT_VERSION_METADATA) : null, bundle != null ? bundle.getString(MAX_SUPPORTED_CLIENT_VERSION_METADATA) : null);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalStateException("SPen core is not installed.", e2);
        }
    }

    private final Context requireAppContext() {
        Context context = cachedAppContext;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Core runtime is not initialized. Call a context-based SPen API first.");
    }

    private final String sha256Digest(Signature signature) throws NoSuchAlgorithmException {
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(signature.toByteArray());
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        return AbstractC7329l.m15670D(bArrDigest, "", new C1701c(12), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256Digest$lambda$14(byte b9) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1));
    }

    private final SpenCompatibilityException toCompatibilityException(VersionCheckResult versionCheckResult) {
        if (versionCheckResult instanceof VersionCheckResult.UpdateRequired) {
            return new SpenCompatibilityException(SpenCompatibilityException.Reason.CORE_UPDATE_REQUIRED, coreGalaxyStoreUri(), "SPen core 1.0.12.0 or later is required.");
        }
        if (versionCheckResult instanceof VersionCheckResult.ClientUpdateRequired) {
            SpenCompatibilityException.Reason reason = SpenCompatibilityException.Reason.VERSION_NOT_SUPPORTED;
            StringBuilder sb2 = new StringBuilder("SPen API ");
            VersionCheckResult.ClientUpdateRequired clientUpdateRequired = (VersionCheckResult.ClientUpdateRequired) versionCheckResult;
            sb2.append(clientUpdateRequired.getClientVersionName());
            sb2.append(" is below the minimum supported version ");
            sb2.append(clientUpdateRequired.getMinSupportedClientVersionName());
            return new SpenCompatibilityException(reason, null, sb2.toString(), 2, null);
        }
        if (!(versionCheckResult instanceof VersionCheckResult.CoreVersionNotSupported)) {
            if (versionCheckResult instanceof VersionCheckResult.Installed) {
                throw new IllegalStateException("Installed Core is compatible.");
            }
            throw new C0436e0(7);
        }
        SpenCompatibilityException.Reason reason2 = SpenCompatibilityException.Reason.VERSION_NOT_SUPPORTED;
        StringBuilder sb3 = new StringBuilder("SPen API ");
        VersionCheckResult.CoreVersionNotSupported coreVersionNotSupported = (VersionCheckResult.CoreVersionNotSupported) versionCheckResult;
        sb3.append(coreVersionNotSupported.getClientVersionName());
        sb3.append(" is above the maximum supported version ");
        sb3.append(coreVersionNotSupported.getMaxSupportedClientVersionName());
        return new SpenCompatibilityException(reason2, null, sb3.toString(), 2, null);
    }

    private final void verifyCorePackageSignature(PackageInfo packageInfo) throws NoSuchAlgorithmException {
        List<Signature> listExtractSignatures = extractSignatures(packageInfo);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listExtractSignatures, 10));
        Iterator<T> it = listExtractSignatures.iterator();
        while (it.hasNext()) {
            arrayList.add(sha256Digest((Signature) it.next()));
        }
        Set<String> set = trustedCoreSignatureDigests;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (set.contains((String) it2.next())) {
                    return;
                }
            }
        }
        throw new IllegalStateException("SPen core signature verification failed for com.samsung.android.spen.core. Found=" + AbstractC7332o.m15727O(arrayList, null, null, null, null, 63));
    }

    public final ICoreHandwritingRecognizer createHandwritingRecognizer() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createHandwritingRecognizer();
        }
        return null;
    }

    public final ICoreSpen createSpen() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpen();
        }
        return null;
    }

    public final ICoreSpenBrushLayoutInfo createSpenBrushLayoutInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenBrushLayoutInfo();
        }
        return null;
    }

    public final ICoreSpenBrushPenSettingLayout createSpenBrushPenSettingLayout(Context appContext, boolean needSeekBarStroke) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenBrushPenSettingLayout(contextCoreContextOrNull, appContext, needSeekBarStroke);
    }

    public final ICoreSpenBrushPenTypeLayout createSpenBrushPenTypeLayout(Context appContext, int viewMode) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenBrushPenTypeLayout(contextCoreContextOrNull, appContext, viewMode);
    }

    public final ICoreSpenCapturePage createSpenCapturePage(Context appContext) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenCapturePage(contextCoreContextOrNull, appContext);
    }

    public final ICoreSpenColorLayout createSpenColorLayout(Context appContext, List<SpenHSVColor> recentList, boolean isSupportEyedropper, boolean isUseForBrush) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenColorLayout(contextCoreContextOrNull, appContext, recentList, isSupportEyedropper, isUseForBrush);
    }

    public final ICoreSpenColorPaletteProvider createSpenColorPaletteProvider() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenColorPaletteProvider();
        }
        return null;
    }

    public final ICoreSpenColorPickerLayout createSpenColorPickerLayout(Context appContext, int mode, float[] hsvColor, boolean supportEyedropper) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenColorPickerLayout(contextCoreContextOrNull, appContext, mode, hsvColor, supportEyedropper);
    }

    public final ICoreSpenColorPickerPopup createSpenColorPickerPopup(Context appContext, int viewMode, float[] hsvColor, boolean isSupportEyedropper) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(hsvColor, "hsvColor");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenColorPickerPopup(contextCoreContextOrNull, appContext, viewMode, hsvColor, isSupportEyedropper);
    }

    public final ICoreSpenColorSettingInfo createSpenColorSettingInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenColorSettingInfo();
        }
        return null;
    }

    public final ICoreSpenColorSettingPopup createSpenColorSettingPopup(Context appContext, List<Integer> swatchList, int maxSelectCount) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(swatchList, "swatchList");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenColorSettingPopup(contextCoreContextOrNull, appContext, swatchList, maxSelectCount);
    }

    public final ICoreSpenEyedropperLayout createSpenEyedropperLayout(Context appContext, ViewGroup canvasLayout, int startMargin, int topMargin) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(canvasLayout, "canvasLayout");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenEyedropperLayout(contextCoreContextOrNull, appContext, canvasLayout, startMargin, topMargin);
    }

    public final ISpenFillColorEffect createSpenFillColorEffect() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenFillColorEffect();
        }
        return null;
    }

    public final ISpenLineColorEffect createSpenLineColorEffect() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenLineColorEffect();
        }
        return null;
    }

    public final ISpenLineStyleEffect createSpenLineStyleEffect() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenLineStyleEffect();
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, int width, int height) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, width, height);
        }
        return null;
    }

    public final ISpenObjectContainer createSpenObjectContainer() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectContainer();
        }
        return null;
    }

    public final ISpenObjectShape createSpenObjectShape(int type, boolean hasStroke) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectShape(type, hasStroke);
        }
        return null;
    }

    public final ISpenObjectStroke createSpenObjectStroke() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectStroke();
        }
        return null;
    }

    public final SpenPageDoc createSpenPageDoc(Object rawPageDoc) {
        AbstractC6405j.m14278f(rawPageDoc, "rawPageDoc");
        SpenCoreFactory spenCoreFactory = coreFactory;
        ISpenPageDoc iSpenPageDocCreateSpenPageDoc = spenCoreFactory != null ? spenCoreFactory.createSpenPageDoc(rawPageDoc) : null;
        if (iSpenPageDocCreateSpenPageDoc != null) {
            return new SpenPageDoc(iSpenPageDocCreateSpenPageDoc);
        }
        return null;
    }

    public final ISpenPaintingDoc createSpenPaintingDoc(Context appContext, int width, int height, String filePath) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenPaintingDoc(appContext, width, height, filePath);
        }
        return null;
    }

    public final ICoreSpenPaintingSurfaceView createSpenPaintingSurfaceView(Context appContext) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenPaintingSurfaceView(contextCoreContextOrNull, appContext);
    }

    public final ISpenPath createSpenPath() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenPath();
        }
        return null;
    }

    public final ISpenPdfView createSpenPdfView(Context appContext) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(appContext, "appContext");
        SpenPdfCoreLoadResult spenPdfCoreLoadResultLoadSpenPdfView = loadSpenPdfView(appContext);
        if (spenPdfCoreLoadResultLoadSpenPdfView instanceof SpenPdfCoreLoadResult.Success) {
            return ((SpenPdfCoreLoadResult.Success) spenPdfCoreLoadResultLoadSpenPdfView).getSpenPdfView();
        }
        if ((spenPdfCoreLoadResultLoadSpenPdfView instanceof SpenPdfCoreLoadResult.NotInstalled) || (spenPdfCoreLoadResultLoadSpenPdfView instanceof SpenPdfCoreLoadResult.UpdateRequired) || (spenPdfCoreLoadResultLoadSpenPdfView instanceof SpenPdfCoreLoadResult.LoadFailed)) {
            return null;
        }
        throw new C0436e0(7);
    }

    public final ICoreSpenPenLayoutInfo createSpenPenLayoutInfo(List<Integer> paletteList, List<SpenHSVColor> recentList, boolean supportEyedropper) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(paletteList, "paletteList");
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenPenLayoutInfo(paletteList, recentList, supportEyedropper);
        }
        return null;
    }

    public final ICoreSpenPenManager createSpenPenManager(Context appContext) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenPenManager(contextCoreContextOrNull, appContext);
    }

    public final ICoreSpenRecognizer createSpenRecognizer(Context appContext, boolean createPluginObject) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenRecognizer(contextCoreContextOrNull, appContext, createPluginObject);
    }

    public final ICoreSpenRecognizerManager createSpenRecognizerManager(Context appContext) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenRecognizerManager(contextCoreContextOrNull, appContext);
    }

    public final ICoreSpenSettingBrushLayout createSpenSettingBrushLayout(Context appContext, SpenBrushLayoutInfo childInfo, List<Integer> paletteList, List<SpenHSVColor> recentList) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(childInfo, "childInfo");
        AbstractC6405j.m14278f(paletteList, "paletteList");
        AbstractC6405j.m14278f(recentList, "recentList");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenSettingBrushLayout(contextCoreContextOrNull, appContext, childInfo.getCoreImpl().getRawObject(), paletteList, recentList);
    }

    public final ICoreSpenSettingFavoritePenLayout createSpenSettingFavoritePenLayout(Context appContext, int mode, int penCount) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenSettingFavoritePenLayout(contextCoreContextOrNull, appContext, mode, penCount);
    }

    public final ICoreSpenSettingPenInfo createSpenSettingPenInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        Context context = cachedAppContext;
        if (context != null) {
            INSTANCE.ensureCoreRuntime(context);
            SpenCoreFactory spenCoreFactory = coreFactory;
            if (spenCoreFactory != null) {
                return spenCoreFactory.createSpenSettingPenInfo();
            }
        }
        return null;
    }

    public final ICoreSpenSettingPenLayout createSpenSettingPenLayout(Context appContext, SpenPenLayoutInfo layoutInfo) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(layoutInfo, "layoutInfo");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenSettingPenLayout(contextCoreContextOrNull, appContext, layoutInfo.getCoreImpl().getRawObject());
    }

    public final ICoreSpenSettingRemoverInfo createSpenSettingRemoverInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        Context context = cachedAppContext;
        if (context != null) {
            INSTANCE.ensureCoreRuntime(context);
            SpenCoreFactory spenCoreFactory = coreFactory;
            if (spenCoreFactory != null) {
                return spenCoreFactory.createSpenSettingRemoverInfo();
            }
        }
        return null;
    }

    public final ICoreSpenSettingRemoverLayout createSpenSettingRemoverLayout(Context appContext, boolean supportHighlighterOnly) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenSettingRemoverLayout(contextCoreContextOrNull, appContext, supportHighlighterOnly);
    }

    public final ICoreSpenSettingSelectionInfo createSpenSettingSelectionInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        Context context = cachedAppContext;
        if (context != null) {
            INSTANCE.ensureCoreRuntime(context);
            SpenCoreFactory spenCoreFactory = coreFactory;
            if (spenCoreFactory != null) {
                return spenCoreFactory.createSpenSettingSelectionInfo();
            }
        }
        return null;
    }

    public final ICoreSpenSettingSelectionLayout createSpenSettingSelectionLayout(Context appContext) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenSettingSelectionLayout(contextCoreContextOrNull, appContext);
    }

    public final ICoreSpenSettingUIPenInfo createSpenSettingUIPenInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        Context context = cachedAppContext;
        if (context != null) {
            INSTANCE.ensureCoreRuntime(context);
            SpenCoreFactory spenCoreFactory = coreFactory;
            if (spenCoreFactory != null) {
                return spenCoreFactory.createSpenSettingUIPenInfo();
            }
        }
        return null;
    }

    public final ICoreSpenTextRecognizer createSpenTextRecognizer(Context appContext, boolean createPluginObject) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenTextRecognizer(contextCoreContextOrNull, appContext, createPluginObject);
    }

    public final ICoreSpenWritingDocument createSpenWritingDocument(SpenPageDoc pageDoc) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(pageDoc, "pageDoc");
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenWritingDocument(pageDoc.getCoreImpl().getRawObject());
        }
        return null;
    }

    public final ICoreSpenWritingView createSpenWritingView(Context appContext, int drawingType, boolean isAsyncDrawing) {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntime(appContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenWritingView(contextCoreContextOrNull, appContext, drawingType, isAsyncDrawing);
    }

    public final void enableDynamicSettingWorkaround(Context appContext, boolean enabled) {
        AbstractC6405j.m14278f(appContext, "appContext");
    }

    public final boolean ensureCoreRuntime(Context appContext) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        return ensureCoreRuntimeInternal(appContext, false);
    }

    public final boolean isCoreCompatibilityError(IllegalStateException error) {
        AbstractC6405j.m14278f(error, "error");
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        return AbstractC12172v.m21694o(message, "SPen core", false);
    }

    public final Class<?> loadOtherClass(String className) {
        AbstractC6405j.m14278f(className, "className");
        try {
            PathClassLoader pathClassLoader = cachedClassLoader;
            if (pathClassLoader != null) {
                return pathClassLoader.loadClass(className);
            }
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to load class: ".concat(className), e2);
            return null;
        }
    }

    public final SpenPdfCoreLoadResult loadSpenPdfView(Context appContext) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(appContext, "appContext");
        VersionCheckResult versionCheckResultEnsureCoreAvailable = ensureCoreAvailable(appContext);
        if (versionCheckResultEnsureCoreAvailable == null) {
            return new SpenPdfCoreLoadResult.LoadFailed(new SpenCompatibilityException(SpenCompatibilityException.Reason.CORE_NOT_INSTALLED, null, "SPen core is not installed.", 2, null));
        }
        if (versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.UpdateRequired) {
            clearCoreRuntimeCache("core update required");
            handleCoreResolution(appContext, toCompatibilityException(versionCheckResultEnsureCoreAvailable));
            VersionCheckResult.UpdateRequired updateRequired = (VersionCheckResult.UpdateRequired) versionCheckResultEnsureCoreAvailable;
            return new SpenPdfCoreLoadResult.UpdateRequired(updateRequired.getInstalledVersionCode(), updateRequired.getInstalledVersionName(), BuildConfig.REQUIRED_CORE_VERSION_CODE, BuildConfig.REQUIRED_CORE_VERSION_NAME);
        }
        if ((versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.ClientUpdateRequired) || (versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.CoreVersionNotSupported)) {
            return new SpenPdfCoreLoadResult.LoadFailed(toCompatibilityException(versionCheckResultEnsureCoreAvailable));
        }
        if (!(versionCheckResultEnsureCoreAvailable instanceof VersionCheckResult.Installed)) {
            throw new C0436e0(7);
        }
        try {
            Object objCreateCoreInstance = createCoreInstance(appContext, SPEN_PDF_VIEW_IMPL_CLASS);
            AbstractC6405j.m14276d(objCreateCoreInstance, "null cannot be cast to non-null type com.samsung.android.spen.pdf.ISpenPdfView");
            return new SpenPdfCoreLoadResult.Success((ISpenPdfView) objCreateCoreInstance, ((VersionCheckResult.Installed) versionCheckResultEnsureCoreAvailable).getInstalledVersionCode(), ((VersionCheckResult.Installed) versionCheckResultEnsureCoreAvailable).getInstalledVersionName());
        } catch (Exception e2) {
            Log.e(TAG, "Failed to load SpenPdfView dynamically", e2);
            return new SpenPdfCoreLoadResult.LoadFailed(e2);
        }
    }

    public final void requireCoreRuntime$SPenApi_release(Context appContext) throws SpenCompatibilityException {
        AbstractC6405j.m14278f(appContext, "appContext");
        if (!ensureCoreRuntimeInternal(appContext, true)) {
            throw new IllegalStateException("SPen core runtime is not available.");
        }
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, int orientation, int width, int height) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, orientation, width, height);
        }
        return null;
    }

    public final ISpenObjectContainer createSpenObjectContainer(boolean isTemplateObject) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectContainer(isTemplateObject);
        }
        return null;
    }

    public final ISpenObjectStroke createSpenObjectStroke(String penName, PointF[] points, float[] pressures, int[] timeStamps) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectStroke(penName, points, pressures, timeStamps);
        }
        return null;
    }

    public final ISpenPaintingDoc createSpenPaintingDoc(Context appContext, String filePath, String password, int width, int mode) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenPaintingDoc(appContext, filePath, password, width, mode);
        }
        return null;
    }

    public final ICoreSpenPenManager createSpenPenManager() {
        Context contextCoreContextOrNull;
        SpenCoreFactory spenCoreFactory;
        Context contextRequireAppContext = requireAppContext();
        if (!ensureCoreRuntime(contextRequireAppContext) || (contextCoreContextOrNull = coreContextOrNull()) == null || (spenCoreFactory = coreFactory) == null) {
            return null;
        }
        return spenCoreFactory.createSpenPenManager(contextCoreContextOrNull, contextRequireAppContext);
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, int orientation, int width, int height, boolean isSaveHistory) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, orientation, width, height, isSaveHistory);
        }
        return null;
    }

    public final ISpenObjectContainer createSpenObjectContainer(ArrayList<ISpenObjectBase> objectList) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectContainer(objectList);
        }
        return null;
    }

    public final ISpenObjectStroke createSpenObjectStroke(String penName, PointF[] points, float[] pressures, int[] timeStamps, float[] tilts, float[] orientations, boolean isTemplateObject) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectStroke(penName, points, pressures, timeStamps, tilts, orientations, isTemplateObject);
        }
        return null;
    }

    public final ISpenPaintingDoc createSpenPaintingDoc(Object rawPaintingDoc) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(rawPaintingDoc, "rawPaintingDoc");
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenPaintingDoc(rawPaintingDoc);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, int width, int mode) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, width, mode);
        }
        return null;
    }

    public final ISpenObjectContainer createSpenObjectContainer(ArrayList<ISpenObjectBase> objectList, boolean isTemplateObject) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ensureCoreRuntime(requireAppContext());
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenObjectContainer(objectList, isTemplateObject);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, double rotation, int mode) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, rotation, mode);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, int width, int mode) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, password, width, mode);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, double rotation, int mode) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, password, rotation, mode);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, int width, int mode, boolean discardUnsavedData) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, width, mode, discardUnsavedData);
        }
        return null;
    }

    public final ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, int width, int mode, boolean discardUnsavedData) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(filePath, "filePath");
        ensureCoreRuntime(appContext);
        SpenCoreFactory spenCoreFactory = coreFactory;
        if (spenCoreFactory != null) {
            return spenCoreFactory.createSpenNoteDoc(appContext, filePath, password, width, mode, discardUnsavedData);
        }
        return null;
    }
}
