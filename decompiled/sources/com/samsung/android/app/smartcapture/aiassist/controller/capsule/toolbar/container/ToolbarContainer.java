package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.provider.Settings;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarCopyButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarEditButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarShareButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextCopyButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextSearchButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextShareButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextToggleButton;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.util.PackageHelper;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p127eq.C4291c;
import p131ey.C4428y0;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/ToolbarContainer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarContainer {

    /* JADX INFO: renamed from: g */
    public static final Companion f11253g = new Companion(0);

    /* JADX INFO: renamed from: h */
    public static final int f11254h = 1;

    /* JADX INFO: renamed from: i */
    public static final int f11255i = 2;

    /* JADX INFO: renamed from: a */
    public final Context f11256a;

    /* JADX INFO: renamed from: b */
    public final TextButtonToggleController f11257b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11258c;

    /* JADX INFO: renamed from: d */
    public final HashMap f11259d;

    /* JADX INFO: renamed from: e */
    public int f11260e;

    /* JADX INFO: renamed from: f */
    public Function0 f11261f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/ToolbarContainer$Companion;", "", "<init>", "()V", "", "DISPLAYED_CAPSULE_COUNT_WHEN_TEXT_MODE", "I", "DISPLAYED_CAPSULE_COUNT_WHEN_IMAGE_MODE", "DISPLAYED_CAPSULE_COUNT_WITH_TEXT_BUTTON_WHEN_IMAGE_MODE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11262a;

            static {
                int[] iArr = new int[SelectedDataType.values().length];
                try {
                    iArr[SelectedDataType.OBJECT_CAPTURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SelectedDataType.TEXT_ONLY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SelectedDataType.LAZY_TEXT_ONLY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SelectedDataType.MULTIMODAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SelectedDataType.MULTIMODAL_TEXT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SelectedDataType.TEXT_IMAGE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[SelectedDataType.OBJECT_ENTITY_TEXT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[SelectedDataType.LAZY_TEXT_WITH_IMAGE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f11262a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static int m5807a(SelectedDataType type, boolean z9, boolean z11) {
            AbstractC6405j.m14278f(type, "type");
            switch (WhenMappings.f11262a[type.ordinal()]) {
                case 1:
                    return ToolbarContainer.f11255i;
                case 2:
                    Companion companion = ToolbarContainer.f11253g;
                    return 0;
                case 3:
                    if (!z11 || !z9) {
                        return ToolbarContainer.f11254h;
                    }
                    Companion companion2 = ToolbarContainer.f11253g;
                    return 0;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    if (!z9) {
                        return ToolbarContainer.f11254h;
                    }
                    Companion companion3 = ToolbarContainer.f11253g;
                    return 0;
                default:
                    return ToolbarContainer.f11254h;
            }
        }

        private Companion() {
        }
    }

    public ToolbarContainer(Context context, TextButtonToggleController textButtonToggleController) {
        this.f11256a = context;
        this.f11257b = textButtonToggleController;
        Logger.f13199a.getClass();
        this.f11258c = Logger.Companion.m6513b("ToolbarContainer");
        this.f11259d = new HashMap();
        this.f11260e = f11254h;
        this.f11261f = new C4291c(2);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m5803a(Bitmap bitmap, RectF rectF, ArrayList arrayList, TextExtractionViewModel textExtractionViewModel) {
        Bitmap bitmap2;
        if (!arrayList.isEmpty() && (arrayList.get(0) instanceof ClippedImageEntity)) {
            Object obj = arrayList.get(0);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity");
            ClippedImageEntity clippedImageEntity = (ClippedImageEntity) obj;
            ObjectResult objectResult = clippedImageEntity.f16665b;
            int i11 = clippedImageEntity.f16666c;
            return i11 == -1 ? objectResult.getOutput().getObjBitmap() : objectResult.getObjectResult(i11).getObjBitmap();
        }
        LoggerBase loggerBase = this.f11258c;
        if (textExtractionViewModel != null && textExtractionViewModel.f11889i2 && (bitmap2 = textExtractionViewModel.f11891k2) != null) {
            loggerBase.m6514d("mode is translation, and there is translate bitmap", new Object[0]);
            return bitmap2;
        }
        loggerBase.mo6511c("getTargetBitmap : " + rectF + ArcCommonLog.TAG_COMMA + bitmap.getWidth() + ArcCommonLog.TAG_COMMA + bitmap.getHeight(), new Object[0]);
        Rect rect = new Rect(AbstractC10177l0.m19436b(rectF));
        rect.sort();
        rect.left = Math.max(rect.left, 0);
        rect.top = Math.max(rect.top, 0);
        rect.right = Math.min(rect.right, bitmap.getWidth());
        rect.bottom = Math.min(rect.bottom, bitmap.getHeight());
        if (rect.width() <= 0 || rect.height() <= 0) {
            loggerBase.mo6510b("No proper rect to crop, return same bitmap", new Object[0]);
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public final void m5804b() {
        HashMap map = this.f11259d;
        map.clear();
        Integer numValueOf = Integer.valueOf(ToolbarButtonEnum.COPY_BUTTON.getPosition());
        Context context = this.f11256a;
        map.put(numValueOf, new ToolbarCopyButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.EDIT_BUTTON.getPosition()), new ToolbarEditButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.PIN_BUTTON.getPosition()), new ToolbarPinButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.SAVE_BUTTON.getPosition()), new ToolbarSaveButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.SHARE_BUTTON.getPosition()), new ToolbarShareButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.TEXT_COPY_BUTTON.getPosition()), new ToolbarTextCopyButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.TEXT_SHARE_BUTTON.getPosition()), new ToolbarTextShareButton(context));
        map.put(Integer.valueOf(ToolbarButtonEnum.TEXT_TOGGLE_BUTTON.getPosition()), new ToolbarTextToggleButton(context, this.f11257b));
        map.put(Integer.valueOf(ToolbarButtonEnum.TEXT_SEARCH_BUTTON.getPosition()), new ToolbarTextSearchButton(context));
        Rune.f13043a.getClass();
        if (Rune.m6385d()) {
            String str = FeatureUtils.m6379c() ? "com.samsung.android.onetouch" : "com.samsung.android.app.memory";
            boolean z9 = true;
            if (FeatureUtils.m6379c()) {
                try {
                    if (Settings.Secure.getInt(context.getContentResolver(), "collection_feature_enabled", 1) != 1) {
                        z9 = false;
                    }
                } catch (SecurityException e2) {
                    Log.m6502b("FeatureUtils", "Missing READ_SECURE_SETTINGS permission,  collection feature enable: " + e2);
                }
            }
            PackageHelper.f12446a.getClass();
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || packageManager.getPackageInfo(str, 128) == null || !z9) {
                    return;
                }
                CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new ToolbarContainer$initToolbarContainer$2(this, null)).m6492d(new ToolbarContainer$initToolbarContainer$3(this, null)), null, null, 15);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5805c() {
        Rune.f13043a.getClass();
        return ((Boolean) Rune.f13048b1.getValue()).booleanValue() && this.f11260e == f11254h && !((Boolean) this.f11261f.invoke()).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m5806d(Bitmap screenshot, boolean z9, RectF boundaryRect, RectF rectF, ScreenAiViewModel screenAiViewModel, ArrayList includedDataList, TextExtractionViewModel textExtractionViewModel, Function0 function0) {
        C4428y0 c4428y0;
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        Bitmap bitmap = m5803a(screenshot, boundaryRect, includedDataList, null);
        HashMap map = this.f11259d;
        Collection collectionValues = map.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BasicButton) it.next()).f11102a = false;
        }
        Rune.f13043a.getClass();
        if (Rune.m6385d()) {
            Object obj = map.get(Integer.valueOf(ToolbarButtonEnum.ADD_TO_MY_COLLECTION_BUTTON.getPosition()));
            ToolbarAddToMyCollectionButton toolbarAddToMyCollectionButton = obj instanceof ToolbarAddToMyCollectionButton ? (ToolbarAddToMyCollectionButton) obj : null;
            if (toolbarAddToMyCollectionButton != null) {
                AbstractC6405j.m14278f(bitmap, "bitmap");
                toolbarAddToMyCollectionButton.f11102a = true;
                toolbarAddToMyCollectionButton.f11107e = new ToolbarAddToMyCollectionButton.MyCollectionShareData.Images(AbstractC7333p.m15779i(bitmap), z9);
                toolbarAddToMyCollectionButton.f11108f = function0;
            }
        }
        Object obj2 = map.get(Integer.valueOf(ToolbarButtonEnum.COPY_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarCopyButton");
        ToolbarCopyButton toolbarCopyButton = (ToolbarCopyButton) obj2;
        AbstractC6405j.m14278f(bitmap, "bitmap");
        toolbarCopyButton.f11102a = true;
        toolbarCopyButton.f11123f = bitmap;
        toolbarCopyButton.f11125h = z9;
        toolbarCopyButton.f11126i = textExtractionViewModel;
        toolbarCopyButton.f11124g = function0;
        Object obj3 = map.get(Integer.valueOf(ToolbarButtonEnum.EDIT_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarEditButton");
        ToolbarEditButton toolbarEditButton = (ToolbarEditButton) obj3;
        toolbarEditButton.f11102a = true;
        toolbarEditButton.f11139h = bitmap;
        toolbarEditButton.f11140i = boundaryRect;
        toolbarEditButton.f11141j = function0;
        toolbarEditButton.f11142k = textExtractionViewModel;
        if (m5805c()) {
            toolbarEditButton.f11102a = false;
        }
        Object obj4 = map.get(Integer.valueOf(ToolbarButtonEnum.SHARE_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarShareButton");
        ToolbarShareButton toolbarShareButton = (ToolbarShareButton) obj4;
        toolbarShareButton.f11102a = true;
        toolbarShareButton.f11196g = bitmap;
        toolbarShareButton.f11197h = z9;
        toolbarShareButton.f11198i = textExtractionViewModel;
        Object obj5 = map.get(Integer.valueOf(ToolbarButtonEnum.SAVE_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj5, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton");
        ToolbarSaveButton toolbarSaveButton = (ToolbarSaveButton) obj5;
        toolbarSaveButton.f11102a = true;
        toolbarSaveButton.f11173f = bitmap;
        toolbarSaveButton.f11175h = z9;
        toolbarSaveButton.f11176i = screenAiViewModel;
        toolbarSaveButton.f11174g = function0;
        toolbarSaveButton.f11177j = textExtractionViewModel;
        WebDataState webDataState = (screenAiViewModel == null || (c4428y0 = screenAiViewModel.f10557X) == null) ? null : (WebDataState) c4428y0.f21943a.getValue();
        WebDataState.Success success = webDataState instanceof WebDataState.Success ? (WebDataState.Success) webDataState : null;
        SmartClipDataExtractor.WebData webData = success != null ? success.f11833a : null;
        Object obj6 = map.get(Integer.valueOf(ToolbarButtonEnum.PIN_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj6, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton");
        ((ToolbarPinButton) obj6).m5794j(bitmap, z9, boundaryRect, rectF, function0, textExtractionViewModel, webData);
    }
}
