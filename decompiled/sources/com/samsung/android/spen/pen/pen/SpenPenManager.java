package com.samsung.android.spen.pen.pen;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.android.spen.SpenLoader;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u0003J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0002\u001a\u00020\u0003J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/SpenPenManager;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", StateHandler.KEY_APP_STATE, "coreImpl", "Lcom/samsung/android/spen/pen/pen/ICoreSpenPenManager;", "penInfoList", "", "Lcom/samsung/android/spen/pen/pen/SpenPenInfo;", "getPenInfoList", "()Ljava/util/List;", "createPen", "Lcom/samsung/android/spen/pen/pen/SpenPen;", "info", SearchIndexablesContract.BaseColumns.COLUMN_CLASS_NAME, "", "destroyPen", "", "pen", "getBrushPenNameList", "convertSizeLevelToDpSize", "", "penName", "sizeLevel", "", "checkPenColor", "", "rawUiPenInfo", "", ExtensionConst.VALUE_SCS_OP_CLOSE, "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPenManager implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SPEN_BEAUTIFY = "com.samsung.android.sdk.pen.pen.preload.Beautify";
    public static final String SPEN_BLUR_PEN = "com.samsung.android.sdk.pen.pen.preload.BlurPen";
    public static final String SPEN_BRUSH = "com.samsung.android.sdk.pen.pen.preload.Brush";
    public static final String SPEN_BRUSH_PEN = "com.samsung.android.sdk.pen.pen.preload.BrushPen";
    public static final String SPEN_COMETPEN = "com.samsung.android.sdk.pen.pen.preload.CometPen";
    public static final String SPEN_ERASER = "com.samsung.android.sdk.pen.pen.preload.Eraser";
    public static final String SPEN_FOUNTAIN_PEN = "com.samsung.android.sdk.pen.pen.preload.FountainPen";
    public static final String SPEN_GLOW_PEN = "com.samsung.android.sdk.pen.pen.preload.GlowPen";
    public static final String SPEN_INK_PEN = "com.samsung.android.sdk.pen.pen.preload.InkPen2";
    public static final String SPEN_INK_PEN2 = "com.samsung.android.sdk.pen.pen.preload.InkPen2";
    public static final String SPEN_MARKER = "com.samsung.android.sdk.pen.pen.preload.Marker4";
    public static final String SPEN_MARKER2 = "com.samsung.android.sdk.pen.pen.preload.Marker2";
    public static final String SPEN_MARKER3 = "com.samsung.android.sdk.pen.pen.preload.Marker3";
    public static final String SPEN_MARKER4 = "com.samsung.android.sdk.pen.pen.preload.Marker4";
    public static final String SPEN_MOSAIC_PEN = "com.samsung.android.sdk.pen.pen.preload.MosaicPen";
    public static final String SPEN_MOSAIC_PEN2 = "com.samsung.android.sdk.pen.pen.preload.MosaicPen2";
    public static final String SPEN_OBLIQUE_PEN = "com.samsung.android.sdk.pen.pen.preload.ObliquePen";
    public static final String SPEN_PATTERN_IMAGE_PEN = "com.samsung.android.sdk.pen.pen.preload.PatternImagePen";
    public static final String SPEN_PENCIL = "com.samsung.android.sdk.pen.pen.preload.Pencil";
    public static final String SPEN_PENCIL2 = "com.samsung.android.sdk.pen.pen.preload.Pencil2";
    public static final String SPEN_SMUDGE = "com.samsung.android.sdk.pen.pen.preload.Smudge";
    public static final String SPEN_STRAIGHT_BLURPEN = "com.samsung.android.sdk.pen.pen.preload.StraightBlurPen";
    public static final String SPEN_STRAIGHT_GLOWPEN = "com.samsung.android.sdk.pen.pen.preload.StraightGlowPen";
    public static final String SPEN_STRAIGHT_HIGHLIGHTER = "com.samsung.android.sdk.pen.pen.preload.StraightHighlighter";
    public static final String SPEN_STRAIGHT_INKPEN2 = "com.samsung.android.sdk.pen.pen.preload.StraightInkPen2";
    public static final String SPEN_STRAIGHT_MOSAICPEN = "com.samsung.android.sdk.pen.pen.preload.StraightMosaicPen";
    public static final String SPEN_STRAIGHT_MOSAICPEN2 = "com.samsung.android.sdk.pen.pen.preload.StraightMosaicPen2";
    private final Context appContext;
    private final ICoreSpenPenManager coreImpl;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/SpenPenManager$Companion;", "", "<init>", "()V", "setPenAttributeEnabled", "", "penName", "", "attribute", "", "enable", "SPEN_INK_PEN2", "SPEN_INK_PEN", "SPEN_MARKER3", "SPEN_MARKER2", "SPEN_MARKER4", "SPEN_MARKER", "SPEN_STRAIGHT_HIGHLIGHTER", "SPEN_OBLIQUE_PEN", "SPEN_FOUNTAIN_PEN", "SPEN_PENCIL", "SPEN_PENCIL2", "SPEN_BRUSH", "SPEN_BRUSH_PEN", "SPEN_BEAUTIFY", "SPEN_ERASER", "SPEN_MOSAIC_PEN", "SPEN_MOSAIC_PEN2", "SPEN_BLUR_PEN", "SPEN_SMUDGE", "SPEN_PATTERN_IMAGE_PEN", "SPEN_STRAIGHT_BLURPEN", "SPEN_GLOW_PEN", "SPEN_STRAIGHT_INKPEN2", "SPEN_STRAIGHT_GLOWPEN", "SPEN_STRAIGHT_MOSAICPEN", "SPEN_STRAIGHT_MOSAICPEN2", "SPEN_COMETPEN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean setPenAttributeEnabled(String penName, int attribute, boolean enable) {
            AbstractC6405j.m14278f(penName, "penName");
            ICoreSpenPenManager iCoreSpenPenManagerCreateSpenPenManager = SpenLoader.INSTANCE.createSpenPenManager();
            if (iCoreSpenPenManagerCreateSpenPenManager == null) {
                iCoreSpenPenManagerCreateSpenPenManager = UnavailableSpenPenManager.INSTANCE;
            }
            try {
                return iCoreSpenPenManagerCreateSpenPenManager.setPenAttributeEnabled(penName, attribute, enable);
            } finally {
                iCoreSpenPenManagerCreateSpenPenManager.close();
            }
        }

        private Companion() {
        }
    }

    public SpenPenManager(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.appContext = context;
        ICoreSpenPenManager iCoreSpenPenManagerCreateSpenPenManager = SpenLoader.INSTANCE.createSpenPenManager(context);
        this.coreImpl = iCoreSpenPenManagerCreateSpenPenManager == null ? UnavailableSpenPenManager.INSTANCE : iCoreSpenPenManagerCreateSpenPenManager;
    }

    public static final boolean setPenAttributeEnabled(String str, int i11, boolean z9) {
        return INSTANCE.setPenAttributeEnabled(str, i11, z9);
    }

    public final boolean checkPenColor(Object rawUiPenInfo) {
        AbstractC6405j.m14278f(rawUiPenInfo, "rawUiPenInfo");
        return this.coreImpl.checkPenColor(rawUiPenInfo);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.coreImpl.close();
    }

    public final float convertSizeLevelToDpSize(Context context, String penName, int sizeLevel) {
        AbstractC6405j.m14278f(context, "context");
        return this.coreImpl.convertSizeLevelToDpSize(context, penName, sizeLevel);
    }

    public final SpenPen createPen(SpenPenInfo info) throws Exception {
        AbstractC6405j.m14278f(info, "info");
        return this.coreImpl.createPen(info);
    }

    public final void destroyPen(SpenPen pen) {
        this.coreImpl.destroyPen(pen);
    }

    public final List<String> getBrushPenNameList(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return this.coreImpl.getBrushPenNameList(context);
    }

    public final List<SpenPenInfo> getPenInfoList() {
        return this.coreImpl.getPenInfoList();
    }

    public final SpenPen createPen(String className) throws Exception {
        return this.coreImpl.createPen(className);
    }

    public final List<SpenPenInfo> getPenInfoList(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return this.coreImpl.getPenInfoList(context);
    }
}
