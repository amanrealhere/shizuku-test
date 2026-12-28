package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import androidx.fragment.app.C0459k;
import androidx.lifecycle.AbstractC0522b1;
import aq.C0731e;
import ch.RunnableC1702a;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.constant.CapsuleConstants;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.button.TranslateButtonClickListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.AiFeatureCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.C2284c;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.CapsuleCreationManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextCopyButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextShareButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.util.BixbyUtils;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.AiAssistCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ExternalSearchCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.GifCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.OtherCategoryCustomCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.QrCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.StickerCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.sticker.StickerCenterManager;
import com.samsung.android.app.smartcapture.aiassist.util.AiDrawingUtil;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.SocialEntityExtractorWrapper;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.sec.spac.core.data.local.p075db.dao.C3360u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import nu.C7654d;
import p004a3.AbstractC0073a;
import p008a7.C0130f0;
import p015ak.C0270e;
import p099dq.C4010a;
import p131ey.C4428y0;
import p474u9.AbstractC10177l0;
import p491v.RunnableC10523f1;
import p526wg.C11450b;
import p526wg.C11455g;
import p545x9.AbstractC11726g0;
import p552xg.C12029f;
import p554xk.C12033a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import p613zg.C13133a;
import p613zg.C13134b;
import p613zg.C13136d;
import p613zg.C13137e;
import q00.AbstractC8471a;
import th.RunnableC9794b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleUiViewModel;", "Landroidx/lifecycle/b1;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleVisibilityCallback;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleUiViewModel extends AbstractC0522b1 implements CapsuleVisibilityCallback {

    /* JADX INFO: renamed from: V1 */
    public static final /* synthetic */ int f10813V1 = 0;

    /* JADX INFO: renamed from: H */
    public Bitmap f10814H;

    /* JADX INFO: renamed from: L */
    public Function1 f10815L;

    /* JADX INFO: renamed from: M */
    public CropBoundaryHolder f10816M;

    /* JADX INFO: renamed from: Q */
    public ScreenAiViewModel f10817Q;

    /* JADX INFO: renamed from: X */
    public final LoggerBase f10818X;

    /* JADX INFO: renamed from: Y */
    public boolean f10819Y;

    /* JADX INFO: renamed from: Z */
    public WeakReference f10820Z;

    /* JADX INFO: renamed from: b */
    public final TextButtonManager f10821b;

    /* JADX INFO: renamed from: c */
    public final DataCollector f10822c;

    /* JADX INFO: renamed from: d */
    public CapsuleController f10823d;

    /* JADX INFO: renamed from: e */
    public CapsuleCreationManager f10824e;

    /* JADX INFO: renamed from: f */
    public TextExtractionViewModel f10825f;

    /* JADX INFO: renamed from: s */
    public ToolbarContainer f10826s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleUiViewModel$Companion;", "", "<init>", "()V", "INTELLIGENT_ANALYTICS_CAPSULE_LIST_EMPTY", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public CapsuleUiViewModel(TextButtonManager textButtonManager, DataCollector dataCollector) {
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        this.f10821b = textButtonManager;
        this.f10822c = dataCollector;
        Logger.f13199a.getClass();
        this.f10818X = Logger.Companion.m6513b("CapsuleUiViewModel");
    }

    /* JADX INFO: renamed from: f */
    public static void m5687f(CapsuleUiViewModel capsuleUiViewModel, boolean z9, ArrayList includedDataList, RectF boundaryRect, TextData textData, SelectedDataType selectedDataType, long j11, int i11) throws Throwable {
        Throwable th2;
        CapsuleUiViewModel capsuleUiViewModel2;
        RectF rectF = new RectF();
        capsuleUiViewModel.getClass();
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        CapsuleController capsuleController = capsuleUiViewModel.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController.f10782m = j11;
        if (selectedDataType == SelectedDataType.OBJECT_CAPTURE && !includedDataList.isEmpty()) {
            Object obj = includedDataList.get(0);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity");
            ClippedImageEntity clippedImageEntity = (ClippedImageEntity) obj;
            int i12 = clippedImageEntity.f16666c;
            if (i12 == -1) {
                rectF.set(new RectF(((OnScreenEntity) includedDataList.get(0)).getF16738a()));
            } else {
                rectF.set(new RectF(clippedImageEntity.f16665b.getObjectResult(i12).getBoundRect()));
            }
        }
        if (SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE != null) {
            capsuleUiViewModel.m5692j().f11890j2 = capsuleUiViewModel.f10821b.m5705a();
            ToolbarContainer.Companion companion = ToolbarContainer.f11253g;
            boolean z11 = capsuleUiViewModel.m5692j().f11890j2;
            boolean zM5942m = capsuleUiViewModel.m5692j().m5942m();
            companion.getClass();
            int iM5807a = ToolbarContainer.Companion.m5807a(selectedDataType, z11, zM5942m);
            ToolbarContainer toolbarContainer = capsuleUiViewModel.f10826s;
            if (toolbarContainer == null) {
                AbstractC6405j.m14283k("toolbarContainer");
                throw null;
            }
            toolbarContainer.f11260e = iM5807a;
            if (iM5807a == 0) {
                Bitmap bitmap = capsuleUiViewModel.f10814H;
                if (bitmap == null) {
                    AbstractC6405j.m14283k("screenshot");
                    throw null;
                }
                capsuleUiViewModel.m5699r(bitmap, boundaryRect, capsuleUiViewModel.m5692j(), textData, includedDataList, new C12029f(capsuleUiViewModel, 2));
                th2 = null;
                capsuleUiViewModel2 = capsuleUiViewModel;
            } else if (iM5807a == ToolbarContainer.f11255i) {
                Bitmap bitmap2 = capsuleUiViewModel.f10814H;
                if (bitmap2 == null) {
                    AbstractC6405j.m14283k("screenshot");
                    throw null;
                }
                th2 = null;
                capsuleUiViewModel2 = capsuleUiViewModel;
                toolbarContainer.m5806d(bitmap2, true, boundaryRect, rectF, capsuleUiViewModel.f10817Q, includedDataList, capsuleUiViewModel.m5692j(), new C12029f(capsuleUiViewModel, 4));
            } else {
                th2 = null;
                capsuleUiViewModel2 = capsuleUiViewModel;
                if (iM5807a == ToolbarContainer.f11254h) {
                    Bitmap bitmap3 = capsuleUiViewModel2.f10814H;
                    if (bitmap3 == null) {
                        AbstractC6405j.m14283k("screenshot");
                        throw null;
                    }
                    if (selectedDataType != SelectedDataType.TEXT_ONLY && selectedDataType != SelectedDataType.TEXT_IMAGE && selectedDataType != SelectedDataType.LAZY_TEXT_ONLY && selectedDataType != SelectedDataType.LAZY_TEXT_WITH_IMAGE && selectedDataType != SelectedDataType.SEGMENTATION_TEXT && selectedDataType != SelectedDataType.OBJECT_ENTITY_TEXT) {
                        SelectedDataType selectedDataType2 = SelectedDataType.MULTIMODAL_TEXT;
                    }
                    toolbarContainer.m5806d(bitmap3, false, boundaryRect, rectF, capsuleUiViewModel2.f10817Q, new ArrayList(), capsuleUiViewModel2.m5692j(), new C12029f(capsuleUiViewModel2, 3));
                }
            }
            CapsuleController capsuleController2 = capsuleUiViewModel2.f10823d;
            if (capsuleController2 == null) {
                AbstractC6405j.m14283k("capsuleController");
                throw th2;
            }
            ToolbarContainer toolbarContainer2 = capsuleUiViewModel2.f10826s;
            if (toolbarContainer2 == null) {
                AbstractC6405j.m14283k("toolbarContainer");
                throw th2;
            }
            capsuleController2.f10780k.m5660a(toolbarContainer2);
        } else {
            th2 = null;
            capsuleUiViewModel2 = capsuleUiViewModel;
        }
        if (!z9) {
            capsuleUiViewModel2.m5689g(includedDataList, boundaryRect, textData, selectedDataType, null, j11);
            return;
        }
        capsuleUiViewModel2.f10818X.mo6509a("Ignore to add capsule operation due to fast selection", new Object[0]);
        CapsuleController capsuleController3 = capsuleUiViewModel2.f10823d;
        if (capsuleController3 != null) {
            capsuleController3.m5681k(false, true);
        } else {
            AbstractC6405j.m14283k("capsuleController");
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m5688p(CapsuleUiViewModel capsuleUiViewModel, boolean z9, CropBoundaryHolder cropBoundaryHolder, RectF boundaryRect, SelectedDataType selectedDataType, TextData textData, long j11, ArrayList includedDataList) throws Throwable {
        capsuleUiViewModel.getClass();
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        CapsuleController capsuleController = capsuleUiViewModel.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController.m5679i(boundaryRect, selectedDataType);
        m5687f(capsuleUiViewModel, z9, includedDataList, boundaryRect, textData, selectedDataType, j11, 128);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x0304  */
    /* JADX WARN: Code duplicated, block: B:107:0x0307  */
    /* JADX WARN: Code duplicated, block: B:112:0x031e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0322  */
    /* JADX WARN: Code duplicated, block: B:118:0x0331  */
    /* JADX WARN: Code duplicated, block: B:130:0x036a A[LOOP:22: B:128:0x0364->B:130:0x036a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0384  */
    /* JADX WARN: Code duplicated, block: B:137:0x038e  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:147:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f3 A[Catch: Exception -> 0x03fa, TryCatch #2 {Exception -> 0x03fa, blocks: (B:152:0x03d5, B:154:0x03f3, B:158:0x03fe, B:160:0x0402, B:161:0x0415, B:163:0x0419, B:164:0x0422), top: B:503:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:160:0x0402 A[Catch: Exception -> 0x03fa, TryCatch #2 {Exception -> 0x03fa, blocks: (B:152:0x03d5, B:154:0x03f3, B:158:0x03fe, B:160:0x0402, B:161:0x0415, B:163:0x0419, B:164:0x0422), top: B:503:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0415 A[Catch: Exception -> 0x03fa, TryCatch #2 {Exception -> 0x03fa, blocks: (B:152:0x03d5, B:154:0x03f3, B:158:0x03fe, B:160:0x0402, B:161:0x0415, B:163:0x0419, B:164:0x0422), top: B:503:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0419 A[Catch: Exception -> 0x03fa, TryCatch #2 {Exception -> 0x03fa, blocks: (B:152:0x03d5, B:154:0x03f3, B:158:0x03fe, B:160:0x0402, B:161:0x0415, B:163:0x0419, B:164:0x0422), top: B:503:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0422 A[Catch: Exception -> 0x03fa, TRY_LEAVE, TryCatch #2 {Exception -> 0x03fa, blocks: (B:152:0x03d5, B:154:0x03f3, B:158:0x03fe, B:160:0x0402, B:161:0x0415, B:163:0x0419, B:164:0x0422), top: B:503:0x03d5 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0447  */
    /* JADX WARN: Code duplicated, block: B:170:0x045d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0460  */
    /* JADX WARN: Code duplicated, block: B:173:0x046e  */
    /* JADX WARN: Code duplicated, block: B:175:0x048a  */
    /* JADX WARN: Code duplicated, block: B:177:0x048e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0492  */
    /* JADX WARN: Code duplicated, block: B:180:0x0498  */
    /* JADX WARN: Code duplicated, block: B:181:0x049a  */
    /* JADX WARN: Code duplicated, block: B:183:0x049e  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:205:0x0514  */
    /* JADX WARN: Code duplicated, block: B:208:0x0541  */
    /* JADX WARN: Code duplicated, block: B:210:0x054b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0555  */
    /* JADX WARN: Code duplicated, block: B:214:0x055a  */
    /* JADX WARN: Code duplicated, block: B:216:0x0564  */
    /* JADX WARN: Code duplicated, block: B:218:0x056e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0585  */
    /* JADX WARN: Code duplicated, block: B:226:0x058a  */
    /* JADX WARN: Code duplicated, block: B:228:0x0592  */
    /* JADX WARN: Code duplicated, block: B:236:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:237:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:242:0x05de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x060e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0618  */
    /* JADX WARN: Code duplicated, block: B:24:0x0120  */
    /* JADX WARN: Code duplicated, block: B:250:0x0632 A[Catch: NameNotFoundException -> 0x065e, TryCatch #7 {NameNotFoundException -> 0x065e, blocks: (B:248:0x0626, B:250:0x0632, B:251:0x063d, B:253:0x0641, B:255:0x0645, B:261:0x0654, B:265:0x065b), top: B:506:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x063d A[Catch: NameNotFoundException -> 0x065e, TryCatch #7 {NameNotFoundException -> 0x065e, blocks: (B:248:0x0626, B:250:0x0632, B:251:0x063d, B:253:0x0641, B:255:0x0645, B:261:0x0654, B:265:0x065b), top: B:506:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0641 A[Catch: NameNotFoundException -> 0x065e, TryCatch #7 {NameNotFoundException -> 0x065e, blocks: (B:248:0x0626, B:250:0x0632, B:251:0x063d, B:253:0x0641, B:255:0x0645, B:261:0x0654, B:265:0x065b), top: B:506:0x0626 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x064c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0651  */
    /* JADX WARN: Code duplicated, block: B:260:0x0653  */
    /* JADX WARN: Code duplicated, block: B:263:0x0658  */
    /* JADX WARN: Code duplicated, block: B:264:0x065a  */
    /* JADX WARN: Code duplicated, block: B:271:0x0679  */
    /* JADX WARN: Code duplicated, block: B:276:0x0693  */
    /* JADX WARN: Code duplicated, block: B:277:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:279:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:280:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:284:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:290:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:299:0x0728  */
    /* JADX WARN: Code duplicated, block: B:304:0x073f  */
    /* JADX WARN: Code duplicated, block: B:310:0x075a  */
    /* JADX WARN: Code duplicated, block: B:317:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:323:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:325:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:333:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:335:0x0808  */
    /* JADX WARN: Code duplicated, block: B:347:0x0837 A[PHI: r0
      0x0837: PHI (r0v56 java.util.List) = (r0v15 java.util.List), (r0v15 java.util.List), (r0v58 java.util.List) binds: [B:334:0x0806, B:336:0x080c, B:564:0x0837] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:351:0x084c  */
    /* JADX WARN: Code duplicated, block: B:357:0x0871  */
    /* JADX WARN: Code duplicated, block: B:359:0x087e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0897  */
    /* JADX WARN: Code duplicated, block: B:367:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:376:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:379:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:384:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:385:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:388:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:393:0x0930 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:394:0x0933  */
    /* JADX WARN: Code duplicated, block: B:396:0x0937  */
    /* JADX WARN: Code duplicated, block: B:398:0x094b  */
    /* JADX WARN: Code duplicated, block: B:39:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:400:0x097a  */
    /* JADX WARN: Code duplicated, block: B:401:0x097f  */
    /* JADX WARN: Code duplicated, block: B:407:0x0995 A[LOOP:16: B:405:0x098f->B:407:0x0995, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:410:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:413:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:419:0x09e0  */
    /* JADX WARN: Code duplicated, block: B:424:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:427:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:431:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:433:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:436:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:438:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:440:0x0aaf  */
    /* JADX WARN: Code duplicated, block: B:442:0x0ab9  */
    /* JADX WARN: Code duplicated, block: B:443:0x0ac6 A[PHI: r15
      0x0ac6: PHI (r15v4 com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter) = 
      (r15v3 com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter)
      (r15v6 com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter)
     binds: [B:439:0x0aad, B:442:0x0ab9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:446:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:447:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:450:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:452:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:453:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:457:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:459:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:463:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:465:0x0b23  */
    /* JADX WARN: Code duplicated, block: B:466:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:470:0x0b2b  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:484:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:487:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:489:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:491:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:493:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:515:0x04fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:519:0x0681 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:522:0x0673 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x06db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x06cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x0704 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:534:0x06e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:538:0x0747 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x0739 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x0770 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x0754 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x07aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x079c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x07e4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x0859 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x0846 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0884 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x08b4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0986 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x08c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x08e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x08d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x090a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:? A[LOOP:15: B:386:0x08f4->B:598:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x09cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x09bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x09ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x09da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0b28 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0b09 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:? A[LOOP:19: B:461:0x0b0f->B:614:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0ace A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x0aed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:? A[LOOP:20: B:448:0x0ad4->B:619:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x02c6  */
    /* JADX WARN: Instruction removed from duplicated block: B:214:0x055a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: g */
    public final void m5689g(ArrayList includedDataList, RectF boundaryRect, TextData textData, SelectedDataType selectedDataType, SelectionMethod selectionMethod, long j11) throws Throwable {
        Throwable th2;
        CapsuleCreationManager capsuleCreationManager;
        boolean z9;
        LoggerBase loggerBase;
        float fWidth;
        WeakReference weakReference;
        Context context;
        float dimension;
        float dimension2;
        int i11;
        float fHeight;
        WeakReference weakReference2;
        Context context2;
        Resources resources;
        Resources resources2;
        int i12;
        ArrayList arrayList;
        boolean zM5997b;
        BasicCapsuleCreator basicCapsuleCreator;
        Context context3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        DataCollector dataCollector;
        ArrayList arrayList4;
        ArrayList arrayList5;
        List listM15712B;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList<MultimodalEntity> arrayList9;
        ArrayList arrayList10;
        Iterator it;
        SelectionMethod selectionMethod2;
        int i13;
        final CapsuleCreationManager capsuleCreationManager2;
        CapsuleController capsuleController;
        EntityCapsuleConverter entityCapsuleConverter;
        Object obj;
        Iterator it2;
        int i14;
        int i15;
        List listM15780j;
        C7654d c7654dM15775e;
        Iterator it3;
        int i16;
        int i17;
        Context context4;
        boolean zM5705a;
        boolean zM5942m;
        Rect rectM19436b;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        Iterator it4;
        boolean z11;
        boolean zM5636q;
        Uri uriM6077b;
        Object multimodalEntityCapsule;
        Classification classification;
        MultimodalEntity multimodalEntity;
        MultimodalEntity multimodalEntity2;
        List list;
        MultimodalEntity multimodalEntity3;
        ArrayList arrayList14;
        ArrayList arrayList15;
        BarcodeEntity barcodeEntity;
        ObjectCaptureViewModel objectCaptureViewModel;
        StickerCenterManager stickerCenterManager;
        LoggerBase loggerBase2;
        ArrayList arrayList16;
        ArrayList arrayList17;
        Object stickerCapsule;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        int i18;
        boolean z12;
        boolean z13;
        Bundle bundle;
        ArrayList arrayList18;
        RectF rectF;
        boolean z14;
        ArrayList arrayList19;
        ArrayList arrayList20;
        Iterator it5;
        Iterator it6;
        RectF rectF2;
        boolean z15;
        OnScreenEntity onScreenEntity;
        boolean z16;
        boolean z17;
        Pair pair;
        Object aiAssistCapsule;
        Uri uriM6081b;
        Resources resourcesForApplication;
        Bundle bundle2;
        Object obj2;
        Throwable th3;
        int i19;
        Throwable th4;
        int i21;
        Throwable th5;
        boolean z18;
        boolean zM21687h;
        Throwable th6;
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        CapsuleCreationManager capsuleCreationManager3 = this.f10824e;
        if (capsuleCreationManager3 == null) {
            AbstractC6405j.m14283k("capsuleCreator");
            throw null;
        }
        Context context5 = capsuleCreationManager3.f10937a;
        BasicCapsuleCreator basicCapsuleCreator2 = new BasicCapsuleCreator(context5, capsuleCreationManager3.f10938b, boundaryRect, includedDataList, capsuleCreationManager3.f10943g, textData, capsuleCreationManager3.f10939c, capsuleCreationManager3.f10940d, capsuleCreationManager3.f10941e, selectedDataType, capsuleCreationManager3.f10944h);
        CapsuleCreationManager capsuleCreationManager4 = this.f10824e;
        if (capsuleCreationManager4 == null) {
            AbstractC6405j.m14283k("capsuleCreator");
            throw null;
        }
        Context context6 = capsuleCreationManager4.f10937a;
        TextExtractionViewModel textExtractionViewModel = capsuleCreationManager4.f10940d;
        ScreenBoundaryInfo screenBoundaryInfo = capsuleCreationManager4.f10947k;
        TextButtonManager textButtonManager = this.f10821b;
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        LoggerBase loggerBase3 = capsuleCreationManager4.f10946j;
        loggerBase3.mo6511c("selected info: selectedDataType = " + selectedDataType, new Object[0]);
        Throwable th7 = null;
        AiFeatureCapsuleCreator aiFeatureCapsuleCreator = new AiFeatureCapsuleCreator(context6, capsuleCreationManager4.f10938b, boundaryRect, includedDataList, capsuleCreationManager4.f10943g, textData, capsuleCreationManager4.f10939c, capsuleCreationManager4.f10940d, capsuleCreationManager4.f10941e, selectedDataType, capsuleCreationManager4.f10944h, capsuleCreationManager4.f10945i);
        ArrayList arrayList21 = new ArrayList();
        boolean zM5997b2 = selectedDataType.m5997b();
        if (zM5997b2) {
            Rune.f13043a.getClass();
            if (Rune.f13044a0) {
                int iM6672a = SepWrapper.UserHandle.m6672a();
                if (boundaryRect.width() < screenBoundaryInfo.m5977g().x * 0.2f || boundaryRect.height() < screenBoundaryInfo.m5977g().y * 0.2f || DeviceUtils.m6331o0(iM6672a) || DeviceUtils.m6305b0(iM6672a) || textButtonManager.m5705a() || Settings.System.getInt(context6.getContentResolver(), "minimal_battery_use", 0) == 1) {
                    float f11 = screenBoundaryInfo.m5977g().x * 0.2f;
                    float fWidth2 = boundaryRect.width();
                    float f12 = screenBoundaryInfo.m5977g().y * 0.2f;
                    float fHeight2 = boundaryRect.height();
                    boolean zM6331o0 = DeviceUtils.m6331o0(SepWrapper.UserHandle.m6672a());
                    boolean zM5705a2 = textButtonManager.m5705a();
                    StringBuilder sbM172x = AbstractC0073a.m172x("Skip add wallpaper capsule : minWidth=", ",currWidth=", ",minHeight=", f11, fWidth2);
                    AbstractC2834b.m8481B(sbM172x, f12, ",currHeight=", fHeight2, ",isSecuredUser=");
                    sbM172x.append(zM6331o0);
                    sbM172x.append(",isTextSelectionOn =");
                    sbM172x.append(zM5705a2);
                    loggerBase3.mo6511c(sbM172x.toString(), new Object[0]);
                } else {
                    String strM19439e = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_decorate_phone, "getString(...)");
                    CapsuleType capsuleType = CapsuleType.SET_AS_WALLPAPER;
                    List listM15779i = AbstractC7333p.m15779i(CapsuleAction.SET_AS_WALLPAPER);
                    CommonUtil.f12429a.getClass();
                    arrayList21.add(new BasicCapsule(strM19439e, capsuleType, listM15779i, CommonUtil.m6081b(R.drawable.ai_select_wallpaper), new C13133a(aiFeatureCapsuleCreator, 3)));
                }
            }
        }
        if (!zM5997b2 || textExtractionViewModel.f11890j2) {
            th2 = null;
        } else {
            Rune.f13043a.getClass();
            if (Rune.f13041Z) {
                CommonUtil.f12429a.getClass();
                if (boundaryRect.width() > 128.0f && boundaryRect.height() > 128.0f && PackageUtils.m6556b(context6, ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME)) {
                    arrayList21.add(new AiAssistCapsule(AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_generate_editor, "getString(...)"), CommonUtil.m6081b(R.drawable.ai_select_generative_edit_icon), CapsuleAction.GENERATIVE_EDIT, new C13133a(aiFeatureCapsuleCreator, 1)));
                }
            }
            if (((Boolean) Rune.f13038X0.getValue()).booleanValue()) {
                BixbyUtils.f11899a.getClass();
                LoggerBase loggerBase4 = BixbyUtils.f11900b;
                try {
                    th3 = null;
                    th7 = null;
                    Throwable th8 = null;
                    th4 = null;
                    try {
                        Bundle bundleCall = context6.getContentResolver().call(Uri.parse("content://com.samsung.android.bixby.agent.launchbixbyprovider"), "getVersion", (String) null, (Bundle) null);
                        String string = bundleCall != null ? bundleCall.getString("version") : null;
                        loggerBase4.mo6511c("I/f version: " + string, new Object[0]);
                        if (string != null) {
                            i21 = Integer.parseInt(string);
                        } else {
                            i21 = -1;
                            th7 = th8;
                        }
                    } catch (NumberFormatException e2) {
                        e = e2;
                        i19 = 0;
                        loggerBase4.mo6511c(AbstractC2834b.m8492i("Wrong Bixby version was parsed. reason = ", e.getMessage()), new Object[i19]);
                        th8 = th4;
                    } catch (Exception e11) {
                        e = e11;
                        loggerBase4.mo6511c(AbstractC2834b.m8492i("Failed to get ask-bixby version: ", e.getMessage()), new Object[0]);
                        th8 = th3;
                    }
                } catch (NumberFormatException e12) {
                    e = e12;
                    i19 = 0;
                    th4 = null;
                } catch (Exception e13) {
                    e = e13;
                    th3 = null;
                }
                int i22 = 2;
                if (i21 >= 2) {
                    try {
                        Cursor cursorQuery = context6.getContentResolver().query(Uri.parse("content://com.samsung.android.bixby.agent.common.settings.public/bixby_provision_completed"), null, null, null, null);
                        try {
                            if (cursorQuery != null) {
                                try {
                                    int columnIndex = cursorQuery.getColumnIndex("bixby_provision_completed");
                                    try {
                                        if (!cursorQuery.moveToFirst() || columnIndex == -1) {
                                            loggerBase4.mo6511c("Bixby onboarding state not found", new Object[0]);
                                            zM21687h = false;
                                        } else {
                                            String string2 = cursorQuery.getString(columnIndex);
                                            loggerBase4.mo6511c("Bixby onboarding completed: " + string2, new Object[0]);
                                            zM21687h = AbstractC12172v.m21687h(string2, "true", true);
                                        }
                                        cursorQuery.close();
                                        th5 = th7;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        Throwable th10 = th;
                                        try {
                                            throw th10;
                                        } catch (Throwable th11) {
                                            AbstractC12417gd.m21935a(cursorQuery, th10);
                                            throw th11;
                                        }
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    th7 = th7;
                                }
                            } else {
                                th6 = th7;
                                zM21687h = false;
                                th5 = th6;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            loggerBase4.mo6511c(AbstractC2834b.m8492i("Failed to get Bixby onboarding state: ", e.getMessage()), new Object[0]);
                            th6 = th7;
                            zM21687h = false;
                            th5 = th6;
                            if (zM21687h) {
                                z18 = true;
                                th2 = th5;
                            } else {
                                z18 = false;
                                th2 = th5;
                            }
                            if (z18) {
                                String strM19439e2 = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_ask_bixby, "getString(...)");
                                ActionType actionType = ActionType.OTHER;
                                List listM15779i2 = AbstractC7333p.m15779i(CapsuleAction.ASK_BIXBY);
                                CommonUtil.f12429a.getClass();
                                arrayList21.add(new ExternalSearchCapsule(strM19439e2, actionType, listM15779i2, CommonUtil.m6081b(R.drawable.ai_select_capsule_icon_ask_bixby), CapsuleType.EXTERNAL_SEARCH_BIXBY, new C13133a(aiFeatureCapsuleCreator, i22)));
                            }
                            if (includedDataList.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            CommonUtil.f12429a.getClass();
                            if (boundaryRect.width() > r7) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (!z14) {
                                z15 = false;
                                break;
                            }
                            arrayList19 = new ArrayList();
                            for (Object obj3 : includedDataList) {
                                onScreenEntity = (OnScreenEntity) obj3;
                                if (!(onScreenEntity instanceof ClippedImageEntity)) {
                                }
                                arrayList19.add(obj3);
                            }
                            List listM15754p0 = AbstractC7332o.m15754p0(arrayList19, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.CapsuleCreationManager$isValidDataForAiDrawing$$inlined$sortedByDescending$1
                                @Override // java.util.Comparator
                                public final int compare(Object obj4, Object obj5) {
                                    Rect f16738a = ((OnScreenEntity) obj5).getF16738a();
                                    Integer numValueOf = Integer.valueOf(f16738a.height() * f16738a.width());
                                    Rect f16738a2 = ((OnScreenEntity) obj4).getF16738a();
                                    return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(f16738a2.height() * f16738a2.width()));
                                }
                            });
                            arrayList20 = new ArrayList(AbstractC7333p.m15774d(listM15754p0, 10));
                            it5 = listM15754p0.iterator();
                            while (it5.hasNext()) {
                                arrayList20.add(new RectF(((OnScreenEntity) it5.next()).getF16738a()));
                            }
                            if (arrayList20.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it6 = arrayList20.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    z15 = false;
                                    break;
                                }
                                rectF2 = (RectF) it6.next();
                                if (rectF2.intersect(boundaryRect)) {
                                    if ((rectF2.height() * rectF2.width()) / (boundaryRect.height() * boundaryRect.width()) > 0.98d) {
                                        z15 = true;
                                        break;
                                    }
                                }
                            }
                            if (z15) {
                                AiDrawingUtil.f12420a.getClass();
                                HashMap map = DeviceUtils.f12964a;
                                if (FeatureUtils.m6379c()) {
                                    z16 = Rune.f13056e0;
                                } else if (Rune.f13056e0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    try {
                                        ApplicationInfo applicationInfo2 = context6.getPackageManager().getApplicationInfo(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME, 128);
                                        AbstractC6405j.m14277e(applicationInfo2, "getApplicationInfo(...)");
                                        resourcesForApplication = context6.getPackageManager().getResourcesForApplication(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME);
                                        AbstractC6405j.m14277e(resourcesForApplication, "getResourcesForApplication(...)");
                                        bundle2 = applicationInfo2.metaData;
                                        if (bundle2 != null) {
                                            obj2 = bundle2.get("sketchbookAppName");
                                        } else {
                                            obj2 = th2;
                                        }
                                        if (obj2 instanceof Integer) {
                                            pair = new Pair(resourcesForApplication.getString(((Number) obj2).intValue()), CapsuleAction.CREATIVE_STUDIO);
                                        } else if (obj2 instanceof String) {
                                            pair = new Pair(obj2, CapsuleAction.CREATIVE_STUDIO);
                                        } else {
                                            pair = new Pair(context6.getResources().getString(R.string.ai_select_capsule_drawing_assist), CapsuleAction.DRAWING_ASSIST);
                                        }
                                    } catch (Exception e15) {
                                        aiFeatureCapsuleCreator.f10916k.mo6510b(AbstractC10177l0.m19440f(e15, "Error in fetching Creative Studio the package name : "), new Object[0]);
                                        pair = th2;
                                    }
                                    if (pair != 0) {
                                        String str = (String) pair.f28131a;
                                        CapsuleIconResolver.f12425a.getClass();
                                        Rune.f13043a.getClass();
                                        if (Rune.m6398q()) {
                                            CommonUtil.f12429a.getClass();
                                            uriM6081b = CommonUtil.m6081b(R.drawable.ic_cir_creative_studio);
                                        } else {
                                            uriM6081b = th2;
                                        }
                                        if (uriM6081b == 0) {
                                            CommonUtil.f12429a.getClass();
                                            uriM6081b = CommonUtil.m6081b(R.drawable.ai_select_generative_draw_icon);
                                        }
                                        aiAssistCapsule = new AiAssistCapsule(str, uriM6081b, (CapsuleAction) pair.f28132b, new C0270e(29, aiFeatureCapsuleCreator, pair));
                                    } else {
                                        aiAssistCapsule = th2;
                                    }
                                    if (aiAssistCapsule != null) {
                                        arrayList21.add(aiAssistCapsule);
                                    }
                                } else {
                                    if (FeatureUtils.m6379c()) {
                                        z17 = false;
                                    } else {
                                        z17 = Rune.f13059f0;
                                    }
                                    if (z17) {
                                        String strM19439e3 = AbstractC10177l0.m19439e(context6, R.string.ai_drawing_label, "getString(...)");
                                        CommonUtil.f12429a.getClass();
                                        arrayList21.add(new AiAssistCapsule(strM19439e3, CommonUtil.m6081b(R.drawable.ai_select_ai_drawing), CapsuleAction.SKETCH_TO_IMAGE, new C13133a(aiFeatureCapsuleCreator, 0)));
                                    }
                                }
                            }
                            Rune.f13043a.getClass();
                            if (Rune.f13047b0) {
                                arrayList18 = new ArrayList();
                                for (Object obj4 : includedDataList) {
                                    if (obj4 instanceof TextEntity) {
                                        arrayList18.add(obj4);
                                    }
                                }
                                rectF = capsuleCreationManager4.f10942f.f11653b;
                                RectSelectionUtils.f12450a.getClass();
                                if (RectSelectionUtils.m6105a(rectF, arrayList18) >= 5) {
                                    String strM19439e4 = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_writing_assist, "getString(...)");
                                    CapsuleType capsuleType2 = CapsuleType.WRITING_ASSIST;
                                    CapsuleAction capsuleAction = CapsuleAction.WRITING_ASSIST;
                                    CommonUtil.f12429a.getClass();
                                    arrayList21.add(new OtherCategoryCustomCapsule(strM19439e4, capsuleType2, capsuleAction, CommonUtil.m6081b(R.drawable.ai_select_writing_toolkit), new C13133a(aiFeatureCapsuleCreator, 4)));
                                }
                            }
                            capsuleCreationManager = this.f10824e;
                            if (capsuleCreationManager != null) {
                                AbstractC6405j.m14283k("capsuleCreator");
                                throw th2;
                            }
                            z9 = m5692j().f11890j2;
                            loggerBase = this.f10818X;
                            if (z9) {
                                if (this.f10819Y) {
                                    fWidth = boundaryRect.width();
                                    weakReference = this.f10820Z;
                                    if (weakReference != null) {
                                        AbstractC6405j.m14283k("weakContext");
                                        throw th2;
                                    }
                                    context = (Context) weakReference.get();
                                    dimension = 0.0f;
                                    if (context != null) {
                                        dimension2 = 0.0f;
                                    } else {
                                        dimension2 = 0.0f;
                                    }
                                    if (fWidth >= dimension2) {
                                        fHeight = boundaryRect.height();
                                        weakReference2 = this.f10820Z;
                                        if (weakReference2 != null) {
                                            AbstractC6405j.m14283k("weakContext");
                                            throw th2;
                                        }
                                        context2 = (Context) weakReference2.get();
                                        if (context2 != null) {
                                            dimension = resources.getDimension(R.dimen.gif_min_crop_size_height);
                                        }
                                        i12 = fHeight >= dimension ? 1 : 0;
                                    }
                                    i11 = 0;
                                    loggerBase.mo6510b("Skip add Gif capsule : Gif rect size is lesser than the minimum size", new Object[0]);
                                } else {
                                    loggerBase.mo6510b("Skip add Gif capsule : Animation is not present on screen", new Object[0]);
                                }
                                i11 = 0;
                                capsuleCreationManager.f10946j.mo6511c("selected info: selectedDataType = " + selectedDataType, new Object[i11]);
                                arrayList = new ArrayList();
                                zM5997b = selectedDataType.m5997b();
                                selectedDataType.m5998c();
                                if (zM5997b) {
                                    basicCapsuleCreator = basicCapsuleCreator2;
                                    context3 = context5;
                                } else {
                                    basicCapsuleCreator = basicCapsuleCreator2;
                                    context3 = context5;
                                }
                                if (selectedDataType == SelectedDataType.OBJECT_CAPTURE) {
                                    objectCaptureViewModel = capsuleCreationManager.f10941e;
                                    AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
                                    stickerCenterManager = new StickerCenterManager(context3);
                                    loggerBase2 = stickerCenterManager.f12249b;
                                    try {
                                        packageInfo = context3.getPackageManager().getPackageInfo(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, 128);
                                        if (packageInfo == null) {
                                            loggerBase2.mo6510b("Package is not found", new Object[0]);
                                            stickerCenterManager.f12250c = false;
                                        } else {
                                            applicationInfo = packageInfo.applicationInfo;
                                            if (applicationInfo != null) {
                                                i18 = -1;
                                            } else {
                                                i18 = -1;
                                            }
                                            if (i18 >= 13) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            stickerCenterManager.f12250c = z12;
                                            if (i18 >= 15) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            stickerCenterManager.f12251d = z13;
                                        }
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        loggerBase2.mo6510b("sticker center is not installed.", new Object[0]);
                                        stickerCenterManager.f12250c = false;
                                    }
                                    arrayList16 = new ArrayList();
                                    for (Object obj5 : basicCapsuleCreator.f10908d) {
                                        if (obj5 instanceof ClippedImageEntity) {
                                            arrayList16.add(obj5);
                                        }
                                    }
                                    arrayList17 = new ArrayList();
                                    AbstractC7332o.m15757s0(arrayList16, arrayList17);
                                    if (arrayList17.isEmpty()) {
                                        basicCapsuleCreator.f10919j.m6514d("There is no objects which is contains, not intersected.", new Object[0]);
                                        stickerCapsule = th2;
                                    } else {
                                        stickerCapsule = new StickerCapsule(AbstractC10177l0.m19439e(context3, R.string.capsule_save_as_sticker, "getString(...)"), ActionType.OTHER, new C0459k(stickerCenterManager, arrayList17, objectCaptureViewModel, basicCapsuleCreator, 6));
                                    }
                                    if (stickerCapsule != null) {
                                        arrayList.add(stickerCapsule);
                                    }
                                } else {
                                    basicCapsuleCreator = basicCapsuleCreator;
                                }
                                arrayList2 = new ArrayList();
                                for (Object obj6 : includedDataList) {
                                    if (obj6 instanceof BarcodeEntity) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                arrayList3 = new ArrayList();
                                while (r0.hasNext()) {
                                    barcodeEntity = (BarcodeEntity) obj;
                                    CapsuleConstants.f10220a.getClass();
                                    if (!CapsuleConstants.f10221b.contains(barcodeEntity.f16651e)) {
                                    }
                                }
                                DataCollector.f12077d.getClass();
                                dataCollector = DataCollector.f12078e;
                                if (dataCollector != null) {
                                    ArrayList arrayList22 = dataCollector.f12079a;
                                    arrayList14 = new ArrayList();
                                    for (Object obj7 : arrayList22) {
                                        if (obj7 instanceof BarcodeEntity) {
                                            arrayList14.add(obj7);
                                        }
                                    }
                                    arrayList15 = new ArrayList();
                                    for (Object obj8 : arrayList14) {
                                        CapsuleConstants.f10220a.getClass();
                                        if (CapsuleConstants.f10221b.contains(((BarcodeEntity) obj8).f16651e)) {
                                            arrayList15.add(obj8);
                                        }
                                    }
                                    BarcodeEntity select = (BarcodeEntity) AbstractC7332o.m15720H(arrayList3);
                                    AbstractC6405j.m14278f(select, "select");
                                    arrayList.add(new QrCapsule("QR", ActionType.OTHER, CapsuleAction.QR_CODE, new C13134b(basicCapsuleCreator, select, 1)));
                                }
                                arrayList4 = new ArrayList();
                                for (Object obj9 : includedDataList) {
                                    if (obj9 instanceof MultimodalEntity) {
                                        arrayList4.add(obj9);
                                    }
                                }
                                arrayList5 = new ArrayList();
                                for (Object obj10 : arrayList4) {
                                    multimodalEntity3 = (MultimodalEntity) obj10;
                                    if (!boundaryRect.contains(new RectF(multimodalEntity3.f16686a))) {
                                    }
                                    arrayList5.add(obj10);
                                }
                                listM15712B = AbstractC7332o.m15712B(arrayList5);
                                arrayList6 = new ArrayList();
                                for (Object obj11 : listM15712B) {
                                    multimodalEntity2 = (MultimodalEntity) obj11;
                                    if (multimodalEntity2.f16688c == Classification.RESERVATION) {
                                        list = listM15712B;
                                        arrayList6.add(obj11);
                                        break;
                                    } else {
                                        list = listM15712B;
                                        arrayList6.add(obj11);
                                        break;
                                        break;
                                    }
                                    listM15712B = list;
                                }
                                arrayList7 = new ArrayList();
                                for (Object obj12 : arrayList6) {
                                    if (((MultimodalEntity) obj12).f16688c == Classification.BOARDING_PASS) {
                                        arrayList7.add(obj12);
                                    }
                                }
                                List listM15755q0 = AbstractC7332o.m15755q0(arrayList7, 1);
                                arrayList8 = new ArrayList();
                                for (Object obj13 : arrayList6) {
                                    multimodalEntity = (MultimodalEntity) obj13;
                                    if (multimodalEntity.f16688c == Classification.BOARDING_PASS) {
                                    }
                                    arrayList8.add(obj13);
                                }
                                arrayList9 = new ArrayList();
                                for (Object obj14 : arrayList8) {
                                    MultimodalEntity multimodalEntity4 = (MultimodalEntity) obj14;
                                    Rune.f13043a.getClass();
                                    if (Rune.m6384c()) {
                                    }
                                    arrayList9.add(obj14);
                                }
                                arrayList10 = new ArrayList();
                                for (MultimodalEntity entity : arrayList9) {
                                    arrayList13 = new ArrayList();
                                    for (Object obj15 : includedDataList) {
                                        if (obj15 instanceof BarcodeEntity) {
                                            arrayList13.add(obj15);
                                        }
                                    }
                                    if (arrayList13.isEmpty()) {
                                        z11 = false;
                                    } else {
                                        it4 = arrayList13.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                z11 = false;
                                            } else if (AbstractC6405j.m14274b(((BarcodeEntity) it4.next()).f16647a, entity.f16686a)) {
                                                z11 = true;
                                            }
                                        }
                                    }
                                    AbstractC6405j.m14278f(entity, "entity");
                                    Rune.f13043a.getClass();
                                    boolean zM6394m = Rune.m6394m();
                                    basicCapsuleCreator.f10911g.getClass();
                                    zM5636q = zM6394m & ScreenAiViewModel.m5636q(context3);
                                    switch (BasicCapsuleCreator.WhenMappings.f10921a[entity.f16688c.ordinal()]) {
                                        case 1:
                                        case 2:
                                        case 3:
                                            multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, false, z11);
                                            break;
                                        case 4:
                                        case 5:
                                            multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, zM5636q, z11);
                                            break;
                                        case 6:
                                            if (Rune.f13016M0) {
                                                String strM19439e5 = AbstractC10177l0.m19439e(context3, R.string.ai_select_capsule_title_music, "getString(...)");
                                                CapsuleIconResolver capsuleIconResolver = CapsuleIconResolver.f12425a;
                                                ActionType actionType2 = ActionType.MULTIMODAL_MUSIC;
                                                capsuleIconResolver.getClass();
                                                uriM6077b = CapsuleIconResolver.m6077b(context3, actionType2);
                                                if (uriM6077b == null) {
                                                    CommonUtil.f12429a.getClass();
                                                    uriM6077b = CommonUtil.m6081b(R.drawable.ic_spotify);
                                                }
                                                Uri uri = uriM6077b;
                                                CapsuleAction capsuleAction2 = CapsuleAction.MUSIC;
                                                C2284c c2284c = new C2284c(basicCapsuleCreator, entity);
                                                ActionType.INSTANCE.getClass();
                                                multimodalEntityCapsule = new MultimodalEntityCapsule(strM19439e5, ActionType.Companion.m5982a(entity), uri, capsuleAction2, new C0130f0(entity, basicCapsuleCreator, c2284c, 12));
                                                break;
                                            }
                                        default:
                                            multimodalEntityCapsule = th2;
                                            break;
                                    }
                                    if (multimodalEntityCapsule != null) {
                                        arrayList10.add(multimodalEntityCapsule);
                                    }
                                }
                                it = arrayList10.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((Capsule) it.next());
                                }
                                Rune.f13043a.getClass();
                                if (((Boolean) Rune.f13051c1.getValue()).booleanValue()) {
                                    rectM19436b = AbstractC10177l0.m19436b(boundaryRect);
                                    arrayList11 = new ArrayList();
                                    for (Object obj16 : includedDataList) {
                                        if (obj16 instanceof TableEntity) {
                                            arrayList11.add(obj16);
                                        }
                                    }
                                    arrayList12 = new ArrayList();
                                    for (Object obj17 : arrayList11) {
                                        if (((TableEntity) obj17).m7908f(rectM19436b)) {
                                            arrayList12.add(obj17);
                                        }
                                    }
                                    if (!arrayList12.isEmpty()) {
                                        String string3 = context3.getString(R.string.ai_select_capsule_copy_table);
                                        AbstractC6405j.m14277e(string3, "getString(...)");
                                        CapsuleType capsuleType3 = CapsuleType.TABLE;
                                        List listM15779i3 = AbstractC7333p.m15779i(CapsuleAction.TABLE);
                                        CommonUtil.f12429a.getClass();
                                        arrayList.add(new BasicCapsule(string3, capsuleType3, listM15779i3, CommonUtil.m6081b(R.drawable.ic_copy_as_table), new C13137e(arrayList12, basicCapsuleCreator)));
                                    }
                                }
                                Rune.f13043a.getClass();
                                if (((Boolean) Rune.f13048b1.getValue()).booleanValue()) {
                                    selectionMethod2 = selectionMethod;
                                    if (selectionMethod2 != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
                                        ToolbarContainer.Companion companion = ToolbarContainer.f11253g;
                                        zM5705a = textButtonManager.m5705a();
                                        zM5942m = m5692j().m5942m();
                                        companion.getClass();
                                        if (ToolbarContainer.Companion.m5807a(selectedDataType, zM5705a, zM5942m) == ToolbarContainer.f11254h) {
                                            i13 = 0;
                                            C12029f c12029f = new C12029f(this, i13);
                                            String strM19439e6 = AbstractC10177l0.m19439e(context3, R.string.preview_edit, "getString(...)");
                                            CapsuleType capsuleType4 = CapsuleType.EDIT;
                                            List listM15779i4 = AbstractC7333p.m15779i(CapsuleAction.EDIT);
                                            CommonUtil.f12429a.getClass();
                                            arrayList.add(new BasicCapsule(strM19439e6, capsuleType4, listM15779i4, CommonUtil.m6081b(R.drawable.ai_select_toolbar_edit_icon), c12029f));
                                        }
                                    }
                                    arrayList21.addAll(arrayList);
                                    m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
                                    Rect rect = new Rect();
                                    boundaryRect.roundOut(rect);
                                    Pair pairM5992d = this.f10822c.m5992d(rect);
                                    capsuleCreationManager2 = this.f10824e;
                                    if (capsuleCreationManager2 != null) {
                                        AbstractC6405j.m14283k("capsuleCreator");
                                        throw th2;
                                    }
                                    capsuleController = this.f10823d;
                                    if (capsuleController != null) {
                                        AbstractC6405j.m14283k("capsuleController");
                                        throw th2;
                                    }
                                    entityCapsuleConverter = capsuleController.f10786q;
                                    if (entityCapsuleConverter == null) {
                                        context4 = (Context) capsuleController.f10779j.get();
                                        obj = th2;
                                        if (context4 != null) {
                                            entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                                            capsuleController.f10786q = entityCapsuleConverter;
                                            obj = entityCapsuleConverter;
                                        }
                                    } else {
                                        obj = entityCapsuleConverter;
                                    }
                                    if (arrayList.isEmpty()) {
                                        i15 = i13;
                                    } else {
                                        it2 = arrayList.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                                                    i14 = 1;
                                                } else {
                                                    i14 = i13;
                                                }
                                                if (i14 != 0) {
                                                    i15 = 1;
                                                }
                                            } else {
                                                i15 = i13;
                                            }
                                        }
                                    }
                                    if (i15 != 0) {
                                        c7654dM15775e = AbstractC7333p.m15775e();
                                        c7654dM15775e.add(ActionType.OTHER);
                                        c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                                        c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                                        if (arrayList.isEmpty()) {
                                            i17 = i13;
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                                        i16 = 1;
                                                    } else {
                                                        i16 = i13;
                                                    }
                                                    if (i16 != 0) {
                                                        i17 = 1;
                                                    }
                                                } else {
                                                    i17 = i13;
                                                }
                                            }
                                        }
                                        if (i17 != 0) {
                                            c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                                        }
                                        listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
                                    } else {
                                        listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
                                    }
                                    final List ignorableActionTypeList = listM15780j;
                                    int i23 = i13;
                                    final C3360u c3360u = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
                                    LoggerBase loggerBase5 = capsuleCreationManager2.f10946j;
                                    AbstractC6405j.m14278f(ignorableActionTypeList, "ignorableActionTypeList");
                                    final long jCurrentTimeMillis = System.currentTimeMillis();
                                    final ArrayList arrayList23 = new ArrayList();
                                    if (textData == null) {
                                    }
                                    loggerBase5.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i23]);
                                    c3360u.invoke(arrayList23);
                                }
                                selectionMethod2 = selectionMethod;
                                i13 = 0;
                                arrayList21.addAll(arrayList);
                                m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
                                Rect rect2 = new Rect();
                                boundaryRect.roundOut(rect2);
                                Pair pairM5992d2 = this.f10822c.m5992d(rect2);
                                capsuleCreationManager2 = this.f10824e;
                                if (capsuleCreationManager2 != null) {
                                    AbstractC6405j.m14283k("capsuleCreator");
                                    throw th2;
                                }
                                capsuleController = this.f10823d;
                                if (capsuleController != null) {
                                    AbstractC6405j.m14283k("capsuleController");
                                    throw th2;
                                }
                                entityCapsuleConverter = capsuleController.f10786q;
                                if (entityCapsuleConverter == null) {
                                    context4 = (Context) capsuleController.f10779j.get();
                                    obj = th2;
                                    if (context4 != null) {
                                        entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                                        capsuleController.f10786q = entityCapsuleConverter;
                                        obj = entityCapsuleConverter;
                                    }
                                } else {
                                    obj = entityCapsuleConverter;
                                }
                                if (arrayList.isEmpty()) {
                                    i15 = i13;
                                } else {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                                                i14 = 1;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (i14 != 0) {
                                                i15 = 1;
                                            }
                                        } else {
                                            i15 = i13;
                                        }
                                    }
                                }
                                if (i15 != 0) {
                                    c7654dM15775e = AbstractC7333p.m15775e();
                                    c7654dM15775e.add(ActionType.OTHER);
                                    c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                                    c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                                    if (arrayList.isEmpty()) {
                                        i17 = i13;
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                                    i16 = 1;
                                                } else {
                                                    i16 = i13;
                                                }
                                                if (i16 != 0) {
                                                    i17 = 1;
                                                }
                                            } else {
                                                i17 = i13;
                                            }
                                        }
                                    }
                                    if (i17 != 0) {
                                        c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                                    }
                                    listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
                                } else {
                                    listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
                                }
                                final List ignorableActionTypeList2 = listM15780j;
                                int i24 = i13;
                                final C3360u c3360u2 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
                                LoggerBase loggerBase6 = capsuleCreationManager2.f10946j;
                                AbstractC6405j.m14278f(ignorableActionTypeList2, "ignorableActionTypeList");
                                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                                final ArrayList arrayList24 = new ArrayList();
                                if (textData == null) {
                                }
                                loggerBase6.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i24]);
                                c3360u2.invoke(arrayList24);
                            }
                            i11 = 0;
                            loggerBase.mo6510b("Skip add Gif capsule : mode is text selection", new Object[0]);
                            i12 = i11;
                            capsuleCreationManager.f10946j.mo6511c("selected info: selectedDataType = " + selectedDataType, new Object[i11]);
                            arrayList = new ArrayList();
                            zM5997b = selectedDataType.m5997b();
                            selectedDataType.m5998c();
                            if (zM5997b) {
                                basicCapsuleCreator = basicCapsuleCreator2;
                                context3 = context5;
                            } else {
                                basicCapsuleCreator = basicCapsuleCreator2;
                                context3 = context5;
                            }
                            if (selectedDataType == SelectedDataType.OBJECT_CAPTURE) {
                                objectCaptureViewModel = capsuleCreationManager.f10941e;
                                AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
                                stickerCenterManager = new StickerCenterManager(context3);
                                loggerBase2 = stickerCenterManager.f12249b;
                                packageInfo = context3.getPackageManager().getPackageInfo(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, 128);
                                if (packageInfo == null) {
                                    loggerBase2.mo6510b("Package is not found", new Object[0]);
                                    stickerCenterManager.f12250c = false;
                                } else {
                                    applicationInfo = packageInfo.applicationInfo;
                                    if (applicationInfo != null) {
                                        i18 = -1;
                                    } else {
                                        i18 = -1;
                                    }
                                    if (i18 >= 13) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    stickerCenterManager.f12250c = z12;
                                    if (i18 >= 15) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    stickerCenterManager.f12251d = z13;
                                }
                                arrayList16 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (obj5 instanceof ClippedImageEntity) {
                                        arrayList16.add(obj5);
                                    }
                                }
                                arrayList17 = new ArrayList();
                                AbstractC7332o.m15757s0(arrayList16, arrayList17);
                                if (arrayList17.isEmpty()) {
                                    basicCapsuleCreator.f10919j.m6514d("There is no objects which is contains, not intersected.", new Object[0]);
                                    stickerCapsule = th2;
                                } else {
                                    stickerCapsule = new StickerCapsule(AbstractC10177l0.m19439e(context3, R.string.capsule_save_as_sticker, "getString(...)"), ActionType.OTHER, new C0459k(stickerCenterManager, arrayList17, objectCaptureViewModel, basicCapsuleCreator, 6));
                                }
                                if (stickerCapsule != null) {
                                    arrayList.add(stickerCapsule);
                                }
                            } else {
                                basicCapsuleCreator = basicCapsuleCreator;
                            }
                            arrayList2 = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj6 instanceof BarcodeEntity) {
                                    arrayList2.add(obj6);
                                }
                            }
                            arrayList3 = new ArrayList();
                            while (r0.hasNext()) {
                                barcodeEntity = (BarcodeEntity) obj;
                                CapsuleConstants.f10220a.getClass();
                                if (!CapsuleConstants.f10221b.contains(barcodeEntity.f16651e)) {
                                }
                            }
                            DataCollector.f12077d.getClass();
                            dataCollector = DataCollector.f12078e;
                            if (dataCollector != null) {
                                ArrayList arrayList25 = dataCollector.f12079a;
                                arrayList14 = new ArrayList();
                                while (r0.hasNext()) {
                                    if (obj7 instanceof BarcodeEntity) {
                                        arrayList14.add(obj7);
                                    }
                                }
                                arrayList15 = new ArrayList();
                                while (r4.hasNext()) {
                                    CapsuleConstants.f10220a.getClass();
                                    if (CapsuleConstants.f10221b.contains(((BarcodeEntity) obj8).f16651e)) {
                                        arrayList15.add(obj8);
                                    }
                                }
                                BarcodeEntity select2 = (BarcodeEntity) AbstractC7332o.m15720H(arrayList3);
                                AbstractC6405j.m14278f(select2, "select");
                                arrayList.add(new QrCapsule("QR", ActionType.OTHER, CapsuleAction.QR_CODE, new C13134b(basicCapsuleCreator, select2, 1)));
                            }
                            arrayList4 = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj9 instanceof MultimodalEntity) {
                                    arrayList4.add(obj9);
                                }
                            }
                            arrayList5 = new ArrayList();
                            while (r0.hasNext()) {
                                multimodalEntity3 = (MultimodalEntity) obj10;
                                if (!boundaryRect.contains(new RectF(multimodalEntity3.f16686a))) {
                                }
                                arrayList5.add(obj10);
                            }
                            listM15712B = AbstractC7332o.m15712B(arrayList5);
                            arrayList6 = new ArrayList();
                            while (r4.hasNext()) {
                                multimodalEntity2 = (MultimodalEntity) obj11;
                                if (multimodalEntity2.f16688c == Classification.RESERVATION) {
                                    list = listM15712B;
                                    arrayList6.add(obj11);
                                    break;
                                    break;
                                } else {
                                    list = listM15712B;
                                    arrayList6.add(obj11);
                                    break;
                                    break;
                                }
                                listM15712B = list;
                            }
                            arrayList7 = new ArrayList();
                            while (r4.hasNext()) {
                                if (((MultimodalEntity) obj12).f16688c == Classification.BOARDING_PASS) {
                                    arrayList7.add(obj12);
                                }
                            }
                            List listM15755q1 = AbstractC7332o.m15755q0(arrayList7, 1);
                            arrayList8 = new ArrayList();
                            while (r1.hasNext()) {
                                multimodalEntity = (MultimodalEntity) obj13;
                                if (multimodalEntity.f16688c == Classification.BOARDING_PASS) {
                                }
                                arrayList8.add(obj13);
                            }
                            arrayList9 = new ArrayList();
                            while (r1.hasNext()) {
                                MultimodalEntity multimodalEntity5 = (MultimodalEntity) obj14;
                                Rune.f13043a.getClass();
                                if (Rune.m6384c()) {
                                }
                                arrayList9.add(obj14);
                            }
                            arrayList10 = new ArrayList();
                            while (r0.hasNext()) {
                                arrayList13 = new ArrayList();
                                while (r7.hasNext()) {
                                    if (obj15 instanceof BarcodeEntity) {
                                        arrayList13.add(obj15);
                                    }
                                }
                                if (arrayList13.isEmpty()) {
                                    z11 = false;
                                } else {
                                    it4 = arrayList13.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            z11 = false;
                                        } else if (AbstractC6405j.m14274b(((BarcodeEntity) it4.next()).f16647a, entity.f16686a)) {
                                            z11 = true;
                                        }
                                    }
                                }
                                AbstractC6405j.m14278f(entity, "entity");
                                Rune.f13043a.getClass();
                                boolean zM6394m2 = Rune.m6394m();
                                basicCapsuleCreator.f10911g.getClass();
                                zM5636q = zM6394m2 & ScreenAiViewModel.m5636q(context3);
                                switch (BasicCapsuleCreator.WhenMappings.f10921a[entity.f16688c.ordinal()]) {
                                    case 1:
                                    case 2:
                                    case 3:
                                        multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, false, z11);
                                        break;
                                    case 4:
                                    case 5:
                                        multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, zM5636q, z11);
                                        break;
                                    case 6:
                                        if (Rune.f13016M0) {
                                            String strM19439e7 = AbstractC10177l0.m19439e(context3, R.string.ai_select_capsule_title_music, "getString(...)");
                                            CapsuleIconResolver capsuleIconResolver2 = CapsuleIconResolver.f12425a;
                                            ActionType actionType3 = ActionType.MULTIMODAL_MUSIC;
                                            capsuleIconResolver2.getClass();
                                            uriM6077b = CapsuleIconResolver.m6077b(context3, actionType3);
                                            if (uriM6077b == null) {
                                                CommonUtil.f12429a.getClass();
                                                uriM6077b = CommonUtil.m6081b(R.drawable.ic_spotify);
                                            }
                                            Uri uri2 = uriM6077b;
                                            CapsuleAction capsuleAction3 = CapsuleAction.MUSIC;
                                            C2284c c2284c2 = new C2284c(basicCapsuleCreator, entity);
                                            ActionType.INSTANCE.getClass();
                                            multimodalEntityCapsule = new MultimodalEntityCapsule(strM19439e7, ActionType.Companion.m5982a(entity), uri2, capsuleAction3, new C0130f0(entity, basicCapsuleCreator, c2284c2, 12));
                                            break;
                                        }
                                    default:
                                        multimodalEntityCapsule = th2;
                                        break;
                                }
                                if (multimodalEntityCapsule != null) {
                                    arrayList10.add(multimodalEntityCapsule);
                                }
                            }
                            it = arrayList10.iterator();
                            while (it.hasNext()) {
                                arrayList.add((Capsule) it.next());
                            }
                            Rune.f13043a.getClass();
                            if (((Boolean) Rune.f13051c1.getValue()).booleanValue()) {
                                rectM19436b = AbstractC10177l0.m19436b(boundaryRect);
                                arrayList11 = new ArrayList();
                                while (r4.hasNext()) {
                                    if (obj16 instanceof TableEntity) {
                                        arrayList11.add(obj16);
                                    }
                                }
                                arrayList12 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (((TableEntity) obj17).m7908f(rectM19436b)) {
                                        arrayList12.add(obj17);
                                    }
                                }
                                if (!arrayList12.isEmpty()) {
                                    String string4 = context3.getString(R.string.ai_select_capsule_copy_table);
                                    AbstractC6405j.m14277e(string4, "getString(...)");
                                    CapsuleType capsuleType5 = CapsuleType.TABLE;
                                    List listM15779i5 = AbstractC7333p.m15779i(CapsuleAction.TABLE);
                                    CommonUtil.f12429a.getClass();
                                    arrayList.add(new BasicCapsule(string4, capsuleType5, listM15779i5, CommonUtil.m6081b(R.drawable.ic_copy_as_table), new C13137e(arrayList12, basicCapsuleCreator)));
                                }
                            }
                            Rune.f13043a.getClass();
                            if (((Boolean) Rune.f13048b1.getValue()).booleanValue()) {
                                selectionMethod2 = selectionMethod;
                                if (selectionMethod2 != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
                                    ToolbarContainer.Companion companion2 = ToolbarContainer.f11253g;
                                    zM5705a = textButtonManager.m5705a();
                                    zM5942m = m5692j().m5942m();
                                    companion2.getClass();
                                    if (ToolbarContainer.Companion.m5807a(selectedDataType, zM5705a, zM5942m) == ToolbarContainer.f11254h) {
                                        i13 = 0;
                                        C12029f c12029f2 = new C12029f(this, i13);
                                        String strM19439e8 = AbstractC10177l0.m19439e(context3, R.string.preview_edit, "getString(...)");
                                        CapsuleType capsuleType6 = CapsuleType.EDIT;
                                        List listM15779i6 = AbstractC7333p.m15779i(CapsuleAction.EDIT);
                                        CommonUtil.f12429a.getClass();
                                        arrayList.add(new BasicCapsule(strM19439e8, capsuleType6, listM15779i6, CommonUtil.m6081b(R.drawable.ai_select_toolbar_edit_icon), c12029f2));
                                    }
                                }
                                arrayList21.addAll(arrayList);
                                m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
                                Rect rect3 = new Rect();
                                boundaryRect.roundOut(rect3);
                                Pair pairM5992d3 = this.f10822c.m5992d(rect3);
                                capsuleCreationManager2 = this.f10824e;
                                if (capsuleCreationManager2 != null) {
                                    AbstractC6405j.m14283k("capsuleCreator");
                                    throw th2;
                                }
                                capsuleController = this.f10823d;
                                if (capsuleController != null) {
                                    AbstractC6405j.m14283k("capsuleController");
                                    throw th2;
                                }
                                entityCapsuleConverter = capsuleController.f10786q;
                                if (entityCapsuleConverter == null) {
                                    context4 = (Context) capsuleController.f10779j.get();
                                    obj = th2;
                                    if (context4 != null) {
                                        entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                                        capsuleController.f10786q = entityCapsuleConverter;
                                        obj = entityCapsuleConverter;
                                    }
                                } else {
                                    obj = entityCapsuleConverter;
                                }
                                if (arrayList.isEmpty()) {
                                    i15 = i13;
                                } else {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                                                i14 = 1;
                                            } else {
                                                i14 = i13;
                                            }
                                            if (i14 != 0) {
                                                i15 = 1;
                                            }
                                        } else {
                                            i15 = i13;
                                        }
                                    }
                                }
                                if (i15 != 0) {
                                    c7654dM15775e = AbstractC7333p.m15775e();
                                    c7654dM15775e.add(ActionType.OTHER);
                                    c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                                    c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                                    if (arrayList.isEmpty()) {
                                        i17 = i13;
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                                    i16 = 1;
                                                } else {
                                                    i16 = i13;
                                                }
                                                if (i16 != 0) {
                                                    i17 = 1;
                                                }
                                            } else {
                                                i17 = i13;
                                            }
                                        }
                                    }
                                    if (i17 != 0) {
                                        c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                                    }
                                    listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
                                } else {
                                    listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
                                }
                                final List ignorableActionTypeList3 = listM15780j;
                                int i25 = i13;
                                final C3360u c3360u3 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
                                LoggerBase loggerBase7 = capsuleCreationManager2.f10946j;
                                AbstractC6405j.m14278f(ignorableActionTypeList3, "ignorableActionTypeList");
                                final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                final ArrayList arrayList26 = new ArrayList();
                                if (textData == null) {
                                }
                                loggerBase7.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i25]);
                                c3360u3.invoke(arrayList26);
                            }
                            selectionMethod2 = selectionMethod;
                            i13 = 0;
                            arrayList21.addAll(arrayList);
                            m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
                            Rect rect4 = new Rect();
                            boundaryRect.roundOut(rect4);
                            Pair pairM5992d4 = this.f10822c.m5992d(rect4);
                            capsuleCreationManager2 = this.f10824e;
                            if (capsuleCreationManager2 != null) {
                                AbstractC6405j.m14283k("capsuleCreator");
                                throw th2;
                            }
                            capsuleController = this.f10823d;
                            if (capsuleController != null) {
                                AbstractC6405j.m14283k("capsuleController");
                                throw th2;
                            }
                            entityCapsuleConverter = capsuleController.f10786q;
                            if (entityCapsuleConverter == null) {
                                context4 = (Context) capsuleController.f10779j.get();
                                obj = th2;
                                if (context4 != null) {
                                    entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                                    capsuleController.f10786q = entityCapsuleConverter;
                                    obj = entityCapsuleConverter;
                                }
                            } else {
                                obj = entityCapsuleConverter;
                            }
                            if (arrayList.isEmpty()) {
                                i15 = i13;
                            } else {
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                                            i14 = 1;
                                        } else {
                                            i14 = i13;
                                        }
                                        if (i14 != 0) {
                                            i15 = 1;
                                        }
                                    } else {
                                        i15 = i13;
                                    }
                                }
                            }
                            if (i15 != 0) {
                                c7654dM15775e = AbstractC7333p.m15775e();
                                c7654dM15775e.add(ActionType.OTHER);
                                c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                                c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                                if (arrayList.isEmpty()) {
                                    i17 = i13;
                                } else {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                                i16 = 1;
                                            } else {
                                                i16 = i13;
                                            }
                                            if (i16 != 0) {
                                                i17 = 1;
                                            }
                                        } else {
                                            i17 = i13;
                                        }
                                    }
                                }
                                if (i17 != 0) {
                                    c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                                }
                                listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
                            } else {
                                listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
                            }
                            final List ignorableActionTypeList4 = listM15780j;
                            int i26 = i13;
                            final C3360u c3360u4 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
                            LoggerBase loggerBase8 = capsuleCreationManager2.f10946j;
                            AbstractC6405j.m14278f(ignorableActionTypeList4, "ignorableActionTypeList");
                            final long jCurrentTimeMillis4 = System.currentTimeMillis();
                            final ArrayList arrayList27 = new ArrayList();
                            if (textData == null) {
                            }
                            loggerBase8.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i26]);
                            c3360u4.invoke(arrayList27);
                        }
                    } catch (Exception e16) {
                        e = e16;
                        th7 = th7;
                    }
                    if (zM21687h) {
                        z18 = true;
                        th2 = th5;
                    }
                    if (z18) {
                        String strM19439e9 = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_ask_bixby, "getString(...)");
                        ActionType actionType4 = ActionType.OTHER;
                        List listM15779i7 = AbstractC7333p.m15779i(CapsuleAction.ASK_BIXBY);
                        CommonUtil.f12429a.getClass();
                        arrayList21.add(new ExternalSearchCapsule(strM19439e9, actionType4, listM15779i7, CommonUtil.m6081b(R.drawable.ai_select_capsule_icon_ask_bixby), CapsuleType.EXTERNAL_SEARCH_BIXBY, new C13133a(aiFeatureCapsuleCreator, i22)));
                    }
                } else {
                    th5 = th7;
                }
                z18 = false;
                th2 = th5;
                if (z18) {
                    String strM19439e10 = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_ask_bixby, "getString(...)");
                    ActionType actionType5 = ActionType.OTHER;
                    List listM15779i8 = AbstractC7333p.m15779i(CapsuleAction.ASK_BIXBY);
                    CommonUtil.f12429a.getClass();
                    arrayList21.add(new ExternalSearchCapsule(strM19439e10, actionType5, listM15779i8, CommonUtil.m6081b(R.drawable.ai_select_capsule_icon_ask_bixby), CapsuleType.EXTERNAL_SEARCH_BIXBY, new C13133a(aiFeatureCapsuleCreator, i22)));
                }
            } else {
                th2 = null;
            }
            if (includedDataList.isEmpty()) {
                z15 = false;
                break;
            }
            CommonUtil.f12429a.getClass();
            if (boundaryRect.width() > r7 || boundaryRect.height() <= 1124073472) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (!z14) {
                z15 = false;
                break;
            }
            arrayList19 = new ArrayList();
            while (r5.hasNext()) {
                onScreenEntity = (OnScreenEntity) obj3;
                if (!(onScreenEntity instanceof ClippedImageEntity) || (onScreenEntity instanceof HeroEntity) || (onScreenEntity instanceof BoundaryEntity) || (onScreenEntity instanceof ObjectEntity)) {
                    arrayList19.add(obj3);
                }
            }
            List listM15754p1 = AbstractC7332o.m15754p0(arrayList19, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.CapsuleCreationManager$isValidDataForAiDrawing$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj18, Object obj19) {
                    Rect f16738a = ((OnScreenEntity) obj19).getF16738a();
                    Integer numValueOf = Integer.valueOf(f16738a.height() * f16738a.width());
                    Rect f16738a2 = ((OnScreenEntity) obj18).getF16738a();
                    return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(f16738a2.height() * f16738a2.width()));
                }
            });
            arrayList20 = new ArrayList(AbstractC7333p.m15774d(listM15754p1, 10));
            it5 = listM15754p1.iterator();
            while (it5.hasNext()) {
                arrayList20.add(new RectF(((OnScreenEntity) it5.next()).getF16738a()));
            }
            if (arrayList20.isEmpty()) {
                z15 = false;
                break;
            }
            it6 = arrayList20.iterator();
            while (true) {
                if (it6.hasNext()) {
                    z15 = false;
                    break;
                }
                rectF2 = (RectF) it6.next();
                if (rectF2.intersect(boundaryRect)) {
                    if ((rectF2.height() * rectF2.width()) / (boundaryRect.height() * boundaryRect.width()) > 0.98d) {
                        z15 = true;
                        break;
                    }
                }
            }
            if (z15) {
                AiDrawingUtil.f12420a.getClass();
                HashMap map2 = DeviceUtils.f12964a;
                if (FeatureUtils.m6379c()) {
                    z16 = Rune.f13056e0;
                } else if (Rune.f13056e0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    ApplicationInfo applicationInfo3 = context6.getPackageManager().getApplicationInfo(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME, 128);
                    AbstractC6405j.m14277e(applicationInfo3, "getApplicationInfo(...)");
                    resourcesForApplication = context6.getPackageManager().getResourcesForApplication(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME);
                    AbstractC6405j.m14277e(resourcesForApplication, "getResourcesForApplication(...)");
                    bundle2 = applicationInfo3.metaData;
                    if (bundle2 != null) {
                        obj2 = bundle2.get("sketchbookAppName");
                    } else {
                        obj2 = th2;
                    }
                    if (obj2 instanceof Integer) {
                        pair = new Pair(resourcesForApplication.getString(((Number) obj2).intValue()), CapsuleAction.CREATIVE_STUDIO);
                    } else if (obj2 instanceof String) {
                        pair = new Pair(obj2, CapsuleAction.CREATIVE_STUDIO);
                    } else {
                        pair = new Pair(context6.getResources().getString(R.string.ai_select_capsule_drawing_assist), CapsuleAction.DRAWING_ASSIST);
                    }
                    if (pair != 0) {
                        String str2 = (String) pair.f28131a;
                        CapsuleIconResolver.f12425a.getClass();
                        Rune.f13043a.getClass();
                        if (Rune.m6398q()) {
                            uriM6081b = th2;
                        } else {
                            CommonUtil.f12429a.getClass();
                            uriM6081b = CommonUtil.m6081b(R.drawable.ic_cir_creative_studio);
                        }
                        if (uriM6081b == 0) {
                            CommonUtil.f12429a.getClass();
                            uriM6081b = CommonUtil.m6081b(R.drawable.ai_select_generative_draw_icon);
                        }
                        aiAssistCapsule = new AiAssistCapsule(str2, uriM6081b, (CapsuleAction) pair.f28132b, new C0270e(29, aiFeatureCapsuleCreator, pair));
                    } else {
                        aiAssistCapsule = th2;
                    }
                    if (aiAssistCapsule != null) {
                        arrayList21.add(aiAssistCapsule);
                    }
                } else {
                    if (FeatureUtils.m6379c()) {
                        z17 = false;
                    } else {
                        z17 = Rune.f13059f0;
                    }
                    if (z17) {
                        String strM19439e11 = AbstractC10177l0.m19439e(context6, R.string.ai_drawing_label, "getString(...)");
                        CommonUtil.f12429a.getClass();
                        arrayList21.add(new AiAssistCapsule(strM19439e11, CommonUtil.m6081b(R.drawable.ai_select_ai_drawing), CapsuleAction.SKETCH_TO_IMAGE, new C13133a(aiFeatureCapsuleCreator, 0)));
                    }
                }
            }
        }
        Rune.f13043a.getClass();
        if (Rune.f13047b0 && textExtractionViewModel.f11890j2 && !DexUtils.m6360i(context6.getDisplay()) && (selectedDataType == SelectedDataType.TEXT_ONLY || selectedDataType == SelectedDataType.TEXT_IMAGE || selectedDataType == SelectedDataType.OBJECT_ENTITY_TEXT)) {
            arrayList18 = new ArrayList();
            while (r5.hasNext()) {
                if (obj4 instanceof TextEntity) {
                    arrayList18.add(obj4);
                }
            }
            rectF = capsuleCreationManager4.f10942f.f11653b;
            RectSelectionUtils.f12450a.getClass();
            if (RectSelectionUtils.m6105a(rectF, arrayList18) >= 5) {
                String strM19439e12 = AbstractC10177l0.m19439e(context6, R.string.ai_select_capsule_writing_assist, "getString(...)");
                CapsuleType capsuleType7 = CapsuleType.WRITING_ASSIST;
                CapsuleAction capsuleAction4 = CapsuleAction.WRITING_ASSIST;
                CommonUtil.f12429a.getClass();
                arrayList21.add(new OtherCategoryCustomCapsule(strM19439e12, capsuleType7, capsuleAction4, CommonUtil.m6081b(R.drawable.ai_select_writing_toolkit), new C13133a(aiFeatureCapsuleCreator, 4)));
            }
        }
        capsuleCreationManager = this.f10824e;
        if (capsuleCreationManager != null) {
            AbstractC6405j.m14283k("capsuleCreator");
            throw th2;
        }
        z9 = m5692j().f11890j2;
        loggerBase = this.f10818X;
        if (z9) {
            if (this.f10819Y) {
                loggerBase.mo6510b("Skip add Gif capsule : Animation is not present on screen", new Object[0]);
            } else {
                fWidth = boundaryRect.width();
                weakReference = this.f10820Z;
                if (weakReference != null) {
                    AbstractC6405j.m14283k("weakContext");
                    throw th2;
                }
                context = (Context) weakReference.get();
                dimension = 0.0f;
                if (context != null || (resources2 = context.getResources()) == null) {
                    dimension2 = 0.0f;
                } else {
                    dimension2 = resources2.getDimension(R.dimen.gif_min_crop_size_width);
                }
                if (fWidth >= dimension2) {
                    fHeight = boundaryRect.height();
                    weakReference2 = this.f10820Z;
                    if (weakReference2 != null) {
                        AbstractC6405j.m14283k("weakContext");
                        throw th2;
                    }
                    context2 = (Context) weakReference2.get();
                    if (context2 != null && (resources = context2.getResources()) != null) {
                        dimension = resources.getDimension(R.dimen.gif_min_crop_size_height);
                    }
                    if (fHeight >= dimension) {
                    }
                }
                i11 = 0;
                loggerBase.mo6510b("Skip add Gif capsule : Gif rect size is lesser than the minimum size", new Object[0]);
            }
            i11 = 0;
            capsuleCreationManager.f10946j.mo6511c("selected info: selectedDataType = " + selectedDataType, new Object[i11]);
            arrayList = new ArrayList();
            zM5997b = selectedDataType.m5997b();
            selectedDataType.m5998c();
            if (zM5997b || i12 == 0) {
                basicCapsuleCreator = basicCapsuleCreator2;
                context3 = context5;
            } else {
                context3 = context5;
                String strM19439e13 = AbstractC10177l0.m19439e(context3, R.string.capsule_gif, "getString(...)");
                CapsuleType capsuleType8 = CapsuleType.GIF;
                CapsuleAction capsuleAction5 = CapsuleAction.CREATE_GIF;
                CommonUtil.f12429a.getClass();
                basicCapsuleCreator = basicCapsuleCreator2;
                arrayList.add(new GifCapsule(strM19439e13, capsuleType8, capsuleAction5, CommonUtil.m6081b(R.drawable.ai_select_capsule_gif), new C13136d(basicCapsuleCreator, 1)));
            }
            if (selectedDataType == SelectedDataType.OBJECT_CAPTURE) {
                objectCaptureViewModel = capsuleCreationManager.f10941e;
                AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
                stickerCenterManager = new StickerCenterManager(context3);
                loggerBase2 = stickerCenterManager.f12249b;
                packageInfo = context3.getPackageManager().getPackageInfo(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, 128);
                if (packageInfo == null) {
                    loggerBase2.mo6510b("Package is not found", new Object[0]);
                    stickerCenterManager.f12250c = false;
                } else {
                    applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo != null || (bundle = applicationInfo.metaData) == null) {
                        i18 = -1;
                    } else {
                        i18 = bundle.getInt("com.samsung.android.stickercenter.api.version");
                    }
                    if (i18 >= 13) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    stickerCenterManager.f12250c = z12;
                    if (i18 >= 15) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    stickerCenterManager.f12251d = z13;
                }
                arrayList16 = new ArrayList();
                while (r1.hasNext()) {
                    if (obj5 instanceof ClippedImageEntity) {
                        arrayList16.add(obj5);
                    }
                }
                arrayList17 = new ArrayList();
                AbstractC7332o.m15757s0(arrayList16, arrayList17);
                if (arrayList17.isEmpty()) {
                    basicCapsuleCreator.f10919j.m6514d("There is no objects which is contains, not intersected.", new Object[0]);
                    stickerCapsule = th2;
                } else {
                    stickerCapsule = new StickerCapsule(AbstractC10177l0.m19439e(context3, R.string.capsule_save_as_sticker, "getString(...)"), ActionType.OTHER, new C0459k(stickerCenterManager, arrayList17, objectCaptureViewModel, basicCapsuleCreator, 6));
                }
                if (stickerCapsule != null) {
                    arrayList.add(stickerCapsule);
                }
            } else {
                basicCapsuleCreator = basicCapsuleCreator;
            }
            arrayList2 = new ArrayList();
            while (r1.hasNext()) {
                if (obj6 instanceof BarcodeEntity) {
                    arrayList2.add(obj6);
                }
            }
            arrayList3 = new ArrayList();
            for (Object obj18 : arrayList2) {
                barcodeEntity = (BarcodeEntity) obj18;
                CapsuleConstants.f10220a.getClass();
                if (!CapsuleConstants.f10221b.contains(barcodeEntity.f16651e) && boundaryRect.contains(new RectF(barcodeEntity.f16647a)) && !barcodeEntity.f16654h.f16655a.isEmpty()) {
                    arrayList3.add(obj18);
                }
            }
            DataCollector.f12077d.getClass();
            dataCollector = DataCollector.f12078e;
            if (dataCollector != null && !arrayList3.isEmpty()) {
                ArrayList arrayList28 = dataCollector.f12079a;
                arrayList14 = new ArrayList();
                while (r0.hasNext()) {
                    if (obj7 instanceof BarcodeEntity) {
                        arrayList14.add(obj7);
                    }
                }
                arrayList15 = new ArrayList();
                while (r4.hasNext()) {
                    CapsuleConstants.f10220a.getClass();
                    if (CapsuleConstants.f10221b.contains(((BarcodeEntity) obj8).f16651e)) {
                        arrayList15.add(obj8);
                    }
                }
                BarcodeEntity select3 = (BarcodeEntity) AbstractC7332o.m15720H(arrayList3);
                AbstractC6405j.m14278f(select3, "select");
                arrayList.add(new QrCapsule("QR", ActionType.OTHER, CapsuleAction.QR_CODE, new C13134b(basicCapsuleCreator, select3, 1)));
            }
            arrayList4 = new ArrayList();
            while (r1.hasNext()) {
                if (obj9 instanceof MultimodalEntity) {
                    arrayList4.add(obj9);
                }
            }
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                multimodalEntity3 = (MultimodalEntity) obj10;
                if (!boundaryRect.contains(new RectF(multimodalEntity3.f16686a)) || (multimodalEntity3.f16688c == Classification.MEDIA && RectF.intersects(boundaryRect, new RectF(multimodalEntity3.f16686a)))) {
                    arrayList5.add(obj10);
                }
            }
            listM15712B = AbstractC7332o.m15712B(arrayList5);
            arrayList6 = new ArrayList();
            while (r4.hasNext()) {
                multimodalEntity2 = (MultimodalEntity) obj11;
                if (multimodalEntity2.f16688c == Classification.RESERVATION || listM15712B.isEmpty()) {
                    list = listM15712B;
                    arrayList6.add(obj11);
                    break;
                    break;
                }
                Iterator it7 = listM15712B.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        list = listM15712B;
                        arrayList6.add(obj11);
                        break;
                        break;
                    } else {
                        MultimodalEntity multimodalEntity6 = (MultimodalEntity) it7.next();
                        list = listM15712B;
                        if (multimodalEntity6.f16688c == Classification.EVENT && AbstractC6405j.m14274b(multimodalEntity6.f16686a, multimodalEntity2.f16686a)) {
                            break;
                        } else {
                            listM15712B = list;
                        }
                    }
                }
                listM15712B = list;
            }
            arrayList7 = new ArrayList();
            while (r4.hasNext()) {
                if (((MultimodalEntity) obj12).f16688c == Classification.BOARDING_PASS) {
                    arrayList7.add(obj12);
                }
            }
            List listM15755q2 = AbstractC7332o.m15755q0(arrayList7, 1);
            arrayList8 = new ArrayList();
            while (r1.hasNext()) {
                multimodalEntity = (MultimodalEntity) obj13;
                if (multimodalEntity.f16688c == Classification.BOARDING_PASS || listM15755q2.contains(multimodalEntity)) {
                    arrayList8.add(obj13);
                }
            }
            arrayList9 = new ArrayList();
            while (r1.hasNext()) {
                MultimodalEntity multimodalEntity7 = (MultimodalEntity) obj14;
                Rune.f13043a.getClass();
                if (Rune.m6384c() || ((classification = multimodalEntity7.f16688c) != Classification.EVENT && classification != Classification.RESERVATION)) {
                    arrayList9.add(obj14);
                }
            }
            arrayList10 = new ArrayList();
            while (r0.hasNext()) {
                arrayList13 = new ArrayList();
                while (r7.hasNext()) {
                    if (obj15 instanceof BarcodeEntity) {
                        arrayList13.add(obj15);
                    }
                }
                if (arrayList13.isEmpty()) {
                    z11 = false;
                } else {
                    it4 = arrayList13.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            z11 = false;
                        } else if (AbstractC6405j.m14274b(((BarcodeEntity) it4.next()).f16647a, entity.f16686a)) {
                            z11 = true;
                        }
                    }
                }
                AbstractC6405j.m14278f(entity, "entity");
                Rune.f13043a.getClass();
                boolean zM6394m3 = Rune.m6394m();
                basicCapsuleCreator.f10911g.getClass();
                zM5636q = zM6394m3 & ScreenAiViewModel.m5636q(context3);
                switch (BasicCapsuleCreator.WhenMappings.f10921a[entity.f16688c.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, false, z11);
                        break;
                    case 4:
                    case 5:
                        multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, zM5636q, z11);
                        break;
                    case 6:
                        if (Rune.f13016M0) {
                            String strM19439e14 = AbstractC10177l0.m19439e(context3, R.string.ai_select_capsule_title_music, "getString(...)");
                            CapsuleIconResolver capsuleIconResolver3 = CapsuleIconResolver.f12425a;
                            ActionType actionType6 = ActionType.MULTIMODAL_MUSIC;
                            capsuleIconResolver3.getClass();
                            uriM6077b = CapsuleIconResolver.m6077b(context3, actionType6);
                            if (uriM6077b == null) {
                                CommonUtil.f12429a.getClass();
                                uriM6077b = CommonUtil.m6081b(R.drawable.ic_spotify);
                            }
                            Uri uri3 = uriM6077b;
                            CapsuleAction capsuleAction6 = CapsuleAction.MUSIC;
                            C2284c c2284c3 = new C2284c(basicCapsuleCreator, entity);
                            ActionType.INSTANCE.getClass();
                            multimodalEntityCapsule = new MultimodalEntityCapsule(strM19439e14, ActionType.Companion.m5982a(entity), uri3, capsuleAction6, new C0130f0(entity, basicCapsuleCreator, c2284c3, 12));
                            break;
                        }
                    default:
                        multimodalEntityCapsule = th2;
                        break;
                }
                if (multimodalEntityCapsule != null) {
                    arrayList10.add(multimodalEntityCapsule);
                }
            }
            it = arrayList10.iterator();
            while (it.hasNext()) {
                arrayList.add((Capsule) it.next());
            }
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13051c1.getValue()).booleanValue()) {
                rectM19436b = AbstractC10177l0.m19436b(boundaryRect);
                arrayList11 = new ArrayList();
                while (r4.hasNext()) {
                    if (obj16 instanceof TableEntity) {
                        arrayList11.add(obj16);
                    }
                }
                arrayList12 = new ArrayList();
                while (r1.hasNext()) {
                    if (((TableEntity) obj17).m7908f(rectM19436b)) {
                        arrayList12.add(obj17);
                    }
                }
                if (!arrayList12.isEmpty()) {
                    String string5 = context3.getString(R.string.ai_select_capsule_copy_table);
                    AbstractC6405j.m14277e(string5, "getString(...)");
                    CapsuleType capsuleType9 = CapsuleType.TABLE;
                    List listM15779i9 = AbstractC7333p.m15779i(CapsuleAction.TABLE);
                    CommonUtil.f12429a.getClass();
                    arrayList.add(new BasicCapsule(string5, capsuleType9, listM15779i9, CommonUtil.m6081b(R.drawable.ic_copy_as_table), new C13137e(arrayList12, basicCapsuleCreator)));
                }
            }
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13048b1.getValue()).booleanValue()) {
                selectionMethod2 = selectionMethod;
                if (selectionMethod2 != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
                    ToolbarContainer.Companion companion3 = ToolbarContainer.f11253g;
                    zM5705a = textButtonManager.m5705a();
                    zM5942m = m5692j().m5942m();
                    companion3.getClass();
                    if (ToolbarContainer.Companion.m5807a(selectedDataType, zM5705a, zM5942m) == ToolbarContainer.f11254h) {
                        i13 = 0;
                        C12029f c12029f3 = new C12029f(this, i13);
                        String strM19439e15 = AbstractC10177l0.m19439e(context3, R.string.preview_edit, "getString(...)");
                        CapsuleType capsuleType10 = CapsuleType.EDIT;
                        List listM15779i10 = AbstractC7333p.m15779i(CapsuleAction.EDIT);
                        CommonUtil.f12429a.getClass();
                        arrayList.add(new BasicCapsule(strM19439e15, capsuleType10, listM15779i10, CommonUtil.m6081b(R.drawable.ai_select_toolbar_edit_icon), c12029f3));
                    }
                }
                arrayList21.addAll(arrayList);
                m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
                Rect rect5 = new Rect();
                boundaryRect.roundOut(rect5);
                Pair pairM5992d5 = this.f10822c.m5992d(rect5);
                capsuleCreationManager2 = this.f10824e;
                if (capsuleCreationManager2 != null) {
                    AbstractC6405j.m14283k("capsuleCreator");
                    throw th2;
                }
                capsuleController = this.f10823d;
                if (capsuleController != null) {
                    AbstractC6405j.m14283k("capsuleController");
                    throw th2;
                }
                entityCapsuleConverter = capsuleController.f10786q;
                if (entityCapsuleConverter == null) {
                    context4 = (Context) capsuleController.f10779j.get();
                    obj = th2;
                    if (context4 != null) {
                        entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                        capsuleController.f10786q = entityCapsuleConverter;
                        obj = entityCapsuleConverter;
                    }
                } else {
                    obj = entityCapsuleConverter;
                }
                if (arrayList.isEmpty()) {
                    i15 = i13;
                } else {
                    it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                                i14 = 1;
                            } else {
                                i14 = i13;
                            }
                            if (i14 != 0) {
                                i15 = 1;
                            }
                        } else {
                            i15 = i13;
                        }
                    }
                }
                if (i15 != 0) {
                    c7654dM15775e = AbstractC7333p.m15775e();
                    c7654dM15775e.add(ActionType.OTHER);
                    c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                    c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                    if (arrayList.isEmpty()) {
                        i17 = i13;
                    } else {
                        it3 = arrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                    i16 = 1;
                                } else {
                                    i16 = i13;
                                }
                                if (i16 != 0) {
                                    i17 = 1;
                                }
                            } else {
                                i17 = i13;
                            }
                        }
                    }
                    if (i17 != 0) {
                        c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                    }
                    listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
                } else {
                    listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
                }
                final List ignorableActionTypeList5 = listM15780j;
                int i27 = i13;
                final C3360u c3360u5 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
                LoggerBase loggerBase9 = capsuleCreationManager2.f10946j;
                AbstractC6405j.m14278f(ignorableActionTypeList5, "ignorableActionTypeList");
                final long jCurrentTimeMillis5 = System.currentTimeMillis();
                final ArrayList arrayList29 = new ArrayList();
                if (textData == null && !textData.getOcrData().getBlockList().isEmpty()) {
                    final int iHashCode = AbstractC7332o.m15727O(textData.getOcrData().getBlockList(), "\n", null, null, new C12033a(15), 30).hashCode();
                    loggerBase9.mo6511c(AbstractC8471a.m17545f(iHashCode, "addBasicCapsule, request entity capsule textHash: "), new Object[i27]);
                    if (obj != null) {
                        Function2 function2 = new Function2() { // from class: zg.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj19, Object obj20) {
                                List capsules = (List) obj19;
                                long jLongValue = ((Long) obj20).longValue();
                                int i28 = CapsuleCreationManager.f10936l;
                                AbstractC6405j.m14278f(capsules, "capsules");
                                LoggerBase loggerBase10 = capsuleCreationManager2.f10946j;
                                StringBuilder sb2 = new StringBuilder("ignorableActionTypes : ");
                                List list2 = ignorableActionTypeList5;
                                sb2.append(list2);
                                loggerBase10.mo6511c(sb2.toString(), new Object[0]);
                                ArrayList arrayList30 = new ArrayList();
                                for (Object obj21 : capsules) {
                                    if (!list2.contains(((EntityCapsule) obj21).f12030f)) {
                                        arrayList30.add(obj21);
                                    }
                                }
                                long j12 = jCurrentTimeMillis5;
                                ArrayList arrayList31 = arrayList29;
                                if (j12 != jLongValue) {
                                    StringBuilder sbM169u = AbstractC0073a.m169u(jLongValue, "timestamp is mismatched!! expected : ", ", actual : ");
                                    sbM169u.append(j12);
                                    loggerBase10.mo6509a(sbM169u.toString(), new Object[0]);
                                } else {
                                    StringBuilder sbM169u2 = AbstractC0073a.m169u(jLongValue, "timestamp is correct, expected : ", ", actual : ");
                                    sbM169u2.append(j12);
                                    loggerBase10.mo6511c(sbM169u2.toString(), new Object[0]);
                                    ArrayList arrayList32 = new ArrayList(AbstractC7333p.m15774d(arrayList30, 10));
                                    Iterator it8 = arrayList30.iterator();
                                    while (it8.hasNext()) {
                                        arrayList32.add(((EntityCapsule) it8.next()).f12030f);
                                    }
                                    loggerBase10.mo6511c("addBasicCapsule, created capsule, textHash: " + iHashCode + ", actionTypes: " + AbstractC7332o.m15712B(arrayList32), new Object[0]);
                                    Iterator it9 = arrayList30.iterator();
                                    while (it9.hasNext()) {
                                        arrayList31.add((EntityCapsule) it9.next());
                                    }
                                }
                                c3360u5.invoke(arrayList31);
                                return Unit.f28134a;
                            }
                        };
                        String string6 = AbstractC12165o.m21669X(AbstractC7332o.m15727O(textData.getOcrData().getBlockList(), "\n\n", null, null, new C12033a(16), 30)).toString();
                        LoggerBase loggerBase10 = EntityCapsuleConverter.f10949h;
                        loggerBase10.mo6511c(AbstractC8471a.m17545f(string6.length(), "createEntityCapsule, text.length: "), new Object[i27]);
                        if (string6.length() != 0) {
                            loggerBase10.mo6511c(AbstractC2834b.m8492i("createEntityCapsule, languageTag: ", Locale.getDefault().toLanguageTag()), new Object[i27]);
                            obj.m5742a(string6, jCurrentTimeMillis5, pairM5992d5, function2);
                            return;
                        }
                        loggerBase10.mo6509a("createEntityCapsule, text is empty, ignore to create capsule", new Object[i27]);
                    }
                }
                loggerBase9.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i27]);
                c3360u5.invoke(arrayList29);
            }
            selectionMethod2 = selectionMethod;
            i13 = 0;
            arrayList21.addAll(arrayList);
            m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
            Rect rect6 = new Rect();
            boundaryRect.roundOut(rect6);
            Pair pairM5992d6 = this.f10822c.m5992d(rect6);
            capsuleCreationManager2 = this.f10824e;
            if (capsuleCreationManager2 != null) {
                AbstractC6405j.m14283k("capsuleCreator");
                throw th2;
            }
            capsuleController = this.f10823d;
            if (capsuleController != null) {
                AbstractC6405j.m14283k("capsuleController");
                throw th2;
            }
            entityCapsuleConverter = capsuleController.f10786q;
            if (entityCapsuleConverter == null) {
                context4 = (Context) capsuleController.f10779j.get();
                obj = th2;
                if (context4 != null) {
                    entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                    capsuleController.f10786q = entityCapsuleConverter;
                    obj = entityCapsuleConverter;
                }
            } else {
                obj = entityCapsuleConverter;
            }
            if (arrayList.isEmpty()) {
                i15 = i13;
            } else {
                it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                            i14 = 1;
                        } else {
                            i14 = i13;
                        }
                        if (i14 != 0) {
                            i15 = 1;
                        }
                    } else {
                        i15 = i13;
                    }
                }
            }
            if (i15 != 0) {
                c7654dM15775e = AbstractC7333p.m15775e();
                c7654dM15775e.add(ActionType.OTHER);
                c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                if (arrayList.isEmpty()) {
                    i17 = i13;
                } else {
                    it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                i16 = 1;
                            } else {
                                i16 = i13;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                        } else {
                            i17 = i13;
                        }
                    }
                }
                if (i17 != 0) {
                    c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                }
                listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
            } else {
                listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
            }
            final List ignorableActionTypeList6 = listM15780j;
            int i28 = i13;
            final C3360u c3360u6 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
            LoggerBase loggerBase11 = capsuleCreationManager2.f10946j;
            AbstractC6405j.m14278f(ignorableActionTypeList6, "ignorableActionTypeList");
            final long jCurrentTimeMillis6 = System.currentTimeMillis();
            final ArrayList arrayList210 = new ArrayList();
            if (textData == null) {
            }
            loggerBase11.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i28]);
            c3360u6.invoke(arrayList210);
        }
        i11 = 0;
        loggerBase.mo6510b("Skip add Gif capsule : mode is text selection", new Object[0]);
        i12 = i11;
        capsuleCreationManager.f10946j.mo6511c("selected info: selectedDataType = " + selectedDataType, new Object[i11]);
        arrayList = new ArrayList();
        zM5997b = selectedDataType.m5997b();
        selectedDataType.m5998c();
        if (zM5997b) {
            basicCapsuleCreator = basicCapsuleCreator2;
            context3 = context5;
        } else {
            basicCapsuleCreator = basicCapsuleCreator2;
            context3 = context5;
        }
        if (selectedDataType == SelectedDataType.OBJECT_CAPTURE) {
            objectCaptureViewModel = capsuleCreationManager.f10941e;
            AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
            stickerCenterManager = new StickerCenterManager(context3);
            loggerBase2 = stickerCenterManager.f12249b;
            packageInfo = context3.getPackageManager().getPackageInfo(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, 128);
            if (packageInfo == null) {
                loggerBase2.mo6510b("Package is not found", new Object[0]);
                stickerCenterManager.f12250c = false;
            } else {
                applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo != null) {
                    i18 = -1;
                } else {
                    i18 = -1;
                }
                if (i18 >= 13) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                stickerCenterManager.f12250c = z12;
                if (i18 >= 15) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                stickerCenterManager.f12251d = z13;
            }
            arrayList16 = new ArrayList();
            while (r1.hasNext()) {
                if (obj5 instanceof ClippedImageEntity) {
                    arrayList16.add(obj5);
                }
            }
            arrayList17 = new ArrayList();
            AbstractC7332o.m15757s0(arrayList16, arrayList17);
            if (arrayList17.isEmpty()) {
                basicCapsuleCreator.f10919j.m6514d("There is no objects which is contains, not intersected.", new Object[0]);
                stickerCapsule = th2;
            } else {
                stickerCapsule = new StickerCapsule(AbstractC10177l0.m19439e(context3, R.string.capsule_save_as_sticker, "getString(...)"), ActionType.OTHER, new C0459k(stickerCenterManager, arrayList17, objectCaptureViewModel, basicCapsuleCreator, 6));
            }
            if (stickerCapsule != null) {
                arrayList.add(stickerCapsule);
            }
        } else {
            basicCapsuleCreator = basicCapsuleCreator;
        }
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            if (obj6 instanceof BarcodeEntity) {
                arrayList2.add(obj6);
            }
        }
        arrayList3 = new ArrayList();
        while (r0.hasNext()) {
            barcodeEntity = (BarcodeEntity) obj18;
            CapsuleConstants.f10220a.getClass();
            if (!CapsuleConstants.f10221b.contains(barcodeEntity.f16651e)) {
            }
        }
        DataCollector.f12077d.getClass();
        dataCollector = DataCollector.f12078e;
        if (dataCollector != null) {
            ArrayList arrayList211 = dataCollector.f12079a;
            arrayList14 = new ArrayList();
            while (r0.hasNext()) {
                if (obj7 instanceof BarcodeEntity) {
                    arrayList14.add(obj7);
                }
            }
            arrayList15 = new ArrayList();
            while (r4.hasNext()) {
                CapsuleConstants.f10220a.getClass();
                if (CapsuleConstants.f10221b.contains(((BarcodeEntity) obj8).f16651e)) {
                    arrayList15.add(obj8);
                }
            }
            BarcodeEntity select4 = (BarcodeEntity) AbstractC7332o.m15720H(arrayList3);
            AbstractC6405j.m14278f(select4, "select");
            arrayList.add(new QrCapsule("QR", ActionType.OTHER, CapsuleAction.QR_CODE, new C13134b(basicCapsuleCreator, select4, 1)));
        }
        arrayList4 = new ArrayList();
        while (r1.hasNext()) {
            if (obj9 instanceof MultimodalEntity) {
                arrayList4.add(obj9);
            }
        }
        arrayList5 = new ArrayList();
        while (r0.hasNext()) {
            multimodalEntity3 = (MultimodalEntity) obj10;
            if (!boundaryRect.contains(new RectF(multimodalEntity3.f16686a))) {
            }
            arrayList5.add(obj10);
        }
        listM15712B = AbstractC7332o.m15712B(arrayList5);
        arrayList6 = new ArrayList();
        while (r4.hasNext()) {
            multimodalEntity2 = (MultimodalEntity) obj11;
            if (multimodalEntity2.f16688c == Classification.RESERVATION) {
                list = listM15712B;
                arrayList6.add(obj11);
                break;
                break;
            } else {
                list = listM15712B;
                arrayList6.add(obj11);
                break;
                break;
            }
            listM15712B = list;
        }
        arrayList7 = new ArrayList();
        while (r4.hasNext()) {
            if (((MultimodalEntity) obj12).f16688c == Classification.BOARDING_PASS) {
                arrayList7.add(obj12);
            }
        }
        List listM15755q3 = AbstractC7332o.m15755q0(arrayList7, 1);
        arrayList8 = new ArrayList();
        while (r1.hasNext()) {
            multimodalEntity = (MultimodalEntity) obj13;
            if (multimodalEntity.f16688c == Classification.BOARDING_PASS) {
            }
            arrayList8.add(obj13);
        }
        arrayList9 = new ArrayList();
        while (r1.hasNext()) {
            MultimodalEntity multimodalEntity8 = (MultimodalEntity) obj14;
            Rune.f13043a.getClass();
            if (Rune.m6384c()) {
            }
            arrayList9.add(obj14);
        }
        arrayList10 = new ArrayList();
        while (r0.hasNext()) {
            arrayList13 = new ArrayList();
            while (r7.hasNext()) {
                if (obj15 instanceof BarcodeEntity) {
                    arrayList13.add(obj15);
                }
            }
            if (arrayList13.isEmpty()) {
                z11 = false;
            } else {
                it4 = arrayList13.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        z11 = false;
                    } else if (AbstractC6405j.m14274b(((BarcodeEntity) it4.next()).f16647a, entity.f16686a)) {
                        z11 = true;
                    }
                }
            }
            AbstractC6405j.m14278f(entity, "entity");
            Rune.f13043a.getClass();
            boolean zM6394m4 = Rune.m6394m();
            basicCapsuleCreator.f10911g.getClass();
            zM5636q = zM6394m4 & ScreenAiViewModel.m5636q(context3);
            switch (BasicCapsuleCreator.WhenMappings.f10921a[entity.f16688c.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, false, z11);
                    break;
                case 4:
                case 5:
                    multimodalEntityCapsule = basicCapsuleCreator.m5741c(entity, zM5636q, z11);
                    break;
                case 6:
                    if (Rune.f13016M0) {
                        String strM19439e16 = AbstractC10177l0.m19439e(context3, R.string.ai_select_capsule_title_music, "getString(...)");
                        CapsuleIconResolver capsuleIconResolver4 = CapsuleIconResolver.f12425a;
                        ActionType actionType7 = ActionType.MULTIMODAL_MUSIC;
                        capsuleIconResolver4.getClass();
                        uriM6077b = CapsuleIconResolver.m6077b(context3, actionType7);
                        if (uriM6077b == null) {
                            CommonUtil.f12429a.getClass();
                            uriM6077b = CommonUtil.m6081b(R.drawable.ic_spotify);
                        }
                        Uri uri4 = uriM6077b;
                        CapsuleAction capsuleAction7 = CapsuleAction.MUSIC;
                        C2284c c2284c4 = new C2284c(basicCapsuleCreator, entity);
                        ActionType.INSTANCE.getClass();
                        multimodalEntityCapsule = new MultimodalEntityCapsule(strM19439e16, ActionType.Companion.m5982a(entity), uri4, capsuleAction7, new C0130f0(entity, basicCapsuleCreator, c2284c4, 12));
                        break;
                    }
                default:
                    multimodalEntityCapsule = th2;
                    break;
            }
            if (multimodalEntityCapsule != null) {
                arrayList10.add(multimodalEntityCapsule);
            }
        }
        it = arrayList10.iterator();
        while (it.hasNext()) {
            arrayList.add((Capsule) it.next());
        }
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13051c1.getValue()).booleanValue()) {
            rectM19436b = AbstractC10177l0.m19436b(boundaryRect);
            arrayList11 = new ArrayList();
            while (r4.hasNext()) {
                if (obj16 instanceof TableEntity) {
                    arrayList11.add(obj16);
                }
            }
            arrayList12 = new ArrayList();
            while (r1.hasNext()) {
                if (((TableEntity) obj17).m7908f(rectM19436b)) {
                    arrayList12.add(obj17);
                }
            }
            if (!arrayList12.isEmpty()) {
                String string7 = context3.getString(R.string.ai_select_capsule_copy_table);
                AbstractC6405j.m14277e(string7, "getString(...)");
                CapsuleType capsuleType11 = CapsuleType.TABLE;
                List listM15779i11 = AbstractC7333p.m15779i(CapsuleAction.TABLE);
                CommonUtil.f12429a.getClass();
                arrayList.add(new BasicCapsule(string7, capsuleType11, listM15779i11, CommonUtil.m6081b(R.drawable.ic_copy_as_table), new C13137e(arrayList12, basicCapsuleCreator)));
            }
        }
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13048b1.getValue()).booleanValue()) {
            selectionMethod2 = selectionMethod;
            if (selectionMethod2 != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
                ToolbarContainer.Companion companion4 = ToolbarContainer.f11253g;
                zM5705a = textButtonManager.m5705a();
                zM5942m = m5692j().m5942m();
                companion4.getClass();
                if (ToolbarContainer.Companion.m5807a(selectedDataType, zM5705a, zM5942m) == ToolbarContainer.f11254h) {
                    i13 = 0;
                    C12029f c12029f4 = new C12029f(this, i13);
                    String strM19439e17 = AbstractC10177l0.m19439e(context3, R.string.preview_edit, "getString(...)");
                    CapsuleType capsuleType12 = CapsuleType.EDIT;
                    List listM15779i12 = AbstractC7333p.m15779i(CapsuleAction.EDIT);
                    CommonUtil.f12429a.getClass();
                    arrayList.add(new BasicCapsule(strM19439e17, capsuleType12, listM15779i12, CommonUtil.m6081b(R.drawable.ai_select_toolbar_edit_icon), c12029f4));
                }
            }
            arrayList21.addAll(arrayList);
            m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
            Rect rect7 = new Rect();
            boundaryRect.roundOut(rect7);
            Pair pairM5992d7 = this.f10822c.m5992d(rect7);
            capsuleCreationManager2 = this.f10824e;
            if (capsuleCreationManager2 != null) {
                AbstractC6405j.m14283k("capsuleCreator");
                throw th2;
            }
            capsuleController = this.f10823d;
            if (capsuleController != null) {
                AbstractC6405j.m14283k("capsuleController");
                throw th2;
            }
            entityCapsuleConverter = capsuleController.f10786q;
            if (entityCapsuleConverter == null) {
                context4 = (Context) capsuleController.f10779j.get();
                obj = th2;
                if (context4 != null) {
                    entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                    capsuleController.f10786q = entityCapsuleConverter;
                    obj = entityCapsuleConverter;
                }
            } else {
                obj = entityCapsuleConverter;
            }
            if (arrayList.isEmpty()) {
                i15 = i13;
            } else {
                it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                            i14 = 1;
                        } else {
                            i14 = i13;
                        }
                        if (i14 != 0) {
                            i15 = 1;
                        }
                    } else {
                        i15 = i13;
                    }
                }
            }
            if (i15 != 0) {
                c7654dM15775e = AbstractC7333p.m15775e();
                c7654dM15775e.add(ActionType.OTHER);
                c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
                c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
                if (arrayList.isEmpty()) {
                    i17 = i13;
                } else {
                    it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                                i16 = 1;
                            } else {
                                i16 = i13;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                        } else {
                            i17 = i13;
                        }
                    }
                }
                if (i17 != 0) {
                    c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
                }
                listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
            } else {
                listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
            }
            final List ignorableActionTypeList7 = listM15780j;
            int i29 = i13;
            final C3360u c3360u7 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
            LoggerBase loggerBase12 = capsuleCreationManager2.f10946j;
            AbstractC6405j.m14278f(ignorableActionTypeList7, "ignorableActionTypeList");
            final long jCurrentTimeMillis7 = System.currentTimeMillis();
            final ArrayList arrayList212 = new ArrayList();
            if (textData == null) {
            }
            loggerBase12.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i29]);
            c3360u7.invoke(arrayList212);
        }
        selectionMethod2 = selectionMethod;
        i13 = 0;
        arrayList21.addAll(arrayList);
        m5690h(includedDataList, boundaryRect, basicCapsuleCreator, arrayList21);
        Rect rect8 = new Rect();
        boundaryRect.roundOut(rect8);
        Pair pairM5992d8 = this.f10822c.m5992d(rect8);
        capsuleCreationManager2 = this.f10824e;
        if (capsuleCreationManager2 != null) {
            AbstractC6405j.m14283k("capsuleCreator");
            throw th2;
        }
        capsuleController = this.f10823d;
        if (capsuleController != null) {
            AbstractC6405j.m14283k("capsuleController");
            throw th2;
        }
        entityCapsuleConverter = capsuleController.f10786q;
        if (entityCapsuleConverter == null) {
            context4 = (Context) capsuleController.f10779j.get();
            obj = th2;
            if (context4 != null) {
                entityCapsuleConverter = new EntityCapsuleConverter(context4, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                capsuleController.f10786q = entityCapsuleConverter;
                obj = entityCapsuleConverter;
            }
        } else {
            obj = entityCapsuleConverter;
        }
        if (arrayList.isEmpty()) {
            i15 = i13;
        } else {
            it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((Capsule) it2.next()).getF12068f() == ActionType.MULTIMODAL_ADD_EVENT) {
                        i14 = 1;
                    } else {
                        i14 = i13;
                    }
                    if (i14 != 0) {
                        i15 = 1;
                    }
                } else {
                    i15 = i13;
                }
            }
        }
        if (i15 != 0) {
            c7654dM15775e = AbstractC7333p.m15775e();
            c7654dM15775e.add(ActionType.OTHER);
            c7654dM15775e.add(ActionType.ENTITY_VIEW_EVENT);
            c7654dM15775e.add(ActionType.ENTITY_ADD_EVENT);
            if (arrayList.isEmpty()) {
                i17 = i13;
            } else {
                it3 = arrayList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((Capsule) it3.next()).getF12068f() == ActionType.MULTIMODAL_ADD_REMINDER) {
                            i16 = 1;
                        } else {
                            i16 = i13;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                    } else {
                        i17 = i13;
                    }
                }
            }
            if (i17 != 0) {
                c7654dM15775e.add(ActionType.ENTITY_ADD_REMINDER);
            }
            listM15780j = AbstractC7333p.m15773c(c7654dM15775e);
        } else {
            listM15780j = AbstractC7333p.m15780j(ActionType.OTHER, ActionType.ENTITY_VIEW_EVENT);
        }
        final List ignorableActionTypeList8 = listM15780j;
        int i210 = i13;
        final C3360u c3360u8 = new C3360u(arrayList21, this, includedDataList, selectionMethod2, j11);
        LoggerBase loggerBase13 = capsuleCreationManager2.f10946j;
        AbstractC6405j.m14278f(ignorableActionTypeList8, "ignorableActionTypeList");
        final long jCurrentTimeMillis8 = System.currentTimeMillis();
        final ArrayList arrayList213 = new ArrayList();
        if (textData == null) {
        }
        loggerBase13.mo6511c("entity capsule is not exist, so drawing capsule immediately", new Object[i210]);
        c3360u8.invoke(arrayList213);
    }

    /* JADX INFO: renamed from: h */
    public final void m5690h(ArrayList arrayList, RectF rectF, BasicCapsuleCreator basicCapsuleCreator, ArrayList arrayList2) {
        List listM8263c;
        WeakReference weakReference = this.f10820Z;
        if (weakReference == null) {
            AbstractC6405j.m14283k("weakContext");
            throw null;
        }
        Context context = (Context) weakReference.get();
        DataCollector dataCollector = this.f10822c;
        ArrayList arrayList3 = dataCollector.f12079a;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (obj instanceof TextEntity) {
                arrayList4.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList4);
        OcrData ocrData = textEntity != null ? textEntity.f16755b : null;
        List listM15762v0 = C7339v.f30921a;
        if (context == null || ocrData == null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (obj2 instanceof NamedTextEntity) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (AbstractC6405j.m14274b(((NamedTextEntity) obj3).f16697c.getType(), "instagram_id")) {
                    arrayList6.add(obj3);
                }
            }
            listM8263c = arrayList6;
        } else {
            ScreenAiViewModel screenAiViewModel = this.f10817Q;
            if (screenAiViewModel != null) {
                Rect rectM19436b = AbstractC10177l0.m19436b(rectF);
                ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(dataCollector.f12079a, dataCollector.f12080b);
                SocialEntityExtractorWrapper socialEntityExtractorWrapper = screenAiViewModel.f10554M;
                socialEntityExtractorWrapper.getClass();
                listM8263c = socialEntityExtractorWrapper.f17616a.m8263c(context, ocrData, rectM19436b, arrayListM15744f0);
            } else {
                listM8263c = listM15762v0;
            }
        }
        Rune.f13043a.getClass();
        if (Rune.m6392k() && !listM8263c.isEmpty()) {
            ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(listM8263c, 10));
            Iterator it = listM8263c.iterator();
            while (it.hasNext()) {
                String strM21655J = AbstractC12165o.m21655J(((NamedTextEntity) it.next()).f16697c.getText(), Log.TAG_SEPARATOR);
                C13137e c13137e = new C13137e(0, basicCapsuleCreator, "https://www.instagram.com/".concat(strM21655J));
                String string = basicCapsuleCreator.f10905a.getString(R.string.ai_select_capsule_title_instagram);
                AbstractC6405j.m14277e(string, "getString(...)");
                ActionType actionType = ActionType.ENTITY_WEBSITE;
                ArrayList arrayListM15782l = AbstractC7333p.m15782l(CapsuleAction.INSTAGRAM);
                CommonUtil.f12429a.getClass();
                arrayList7.add(new EntityCapsule(string, actionType, arrayListM15782l, strM21655J, TextConst.ENTITY_TYPE_URL, strM21655J, CommonUtil.m6081b(R.drawable.ic_instagram), new C13137e(1, basicCapsuleCreator, c13137e), (Icon) null, 768));
            }
            listM15762v0 = AbstractC7332o.m15762v0(arrayList7);
        }
        arrayList2.addAll(listM15762v0);
    }

    /* JADX INFO: renamed from: i */
    public final void m5691i(GestureStateManager gestureStateManager) {
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        CapsuleController capsuleController = this.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        if (gestureStateManager.f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
            return;
        }
        int i11 = CapsuleController.f10768B;
        capsuleController.m5674c(true);
    }

    /* JADX INFO: renamed from: j */
    public final TextExtractionViewModel m5692j() {
        TextExtractionViewModel textExtractionViewModel = this.f10825f;
        if (textExtractionViewModel != null) {
            return textExtractionViewModel;
        }
        AbstractC6405j.m14283k("textExtractionViewModel");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final void m5693k() {
        CapsuleController capsuleController = this.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        CapsuleLayoutManager capsuleLayoutManager = capsuleController.f10780k.f10727m;
        capsuleLayoutManager.f11066b.mo6511c("hideCapsuleLayout", new Object[0]);
        capsuleLayoutManager.f11067c.setVisibility(4);
        capsuleLayoutManager.f11070f = true;
        CapsuleController.m5671d(capsuleController);
    }

    /* JADX INFO: renamed from: l */
    public final void m5694l(Context context, Bitmap bitmap, ScreenAiViewModel screenAiViewModel, TextExtractionViewModel textExtractionViewModel, ObjectCaptureViewModel objectCaptureViewModel, CropBoundaryHolder cropBoundaryHolder, boolean z9, C11450b closingServiceCallback, TextButtonToggleController textButtonToggleController, TranslateButtonClickListener translateButtonClickListener, OverlayViewController overlayViewController, View rootView, C11455g forceShowStatusBarCallback) {
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(closingServiceCallback, "closingServiceCallback");
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(forceShowStatusBarCallback, "forceShowStatusBarCallback");
        CapsuleController capsuleController = new CapsuleController(context, textExtractionViewModel, overlayViewController, new RunnableC9794b(1, closingServiceCallback), rootView, textButtonToggleController, translateButtonClickListener, this.f10821b, screenAiViewModel, new CapsuleUiViewModel$initCapsuleUiViewModel$2(0, 0, CapsuleUiViewModel.class, this, "getTargetAreaBitmap", "getTargetAreaBitmap()Landroid/graphics/Bitmap;"));
        capsuleController.m5674c(true);
        capsuleController.f10794y = new RunnableC10523f1(9, this);
        this.f10823d = capsuleController;
        TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        textExtractionViewHelper.f11856r = capsuleController;
        this.f10824e = new CapsuleCreationManager(context, bitmap, screenAiViewModel, textExtractionViewModel, objectCaptureViewModel, cropBoundaryHolder, closingServiceCallback, this, forceShowStatusBarCallback);
        this.f10820Z = new WeakReference(context);
        ToolbarContainer toolbarContainer = new ToolbarContainer(context, textButtonToggleController);
        this.f10826s = toolbarContainer;
        toolbarContainer.f11261f = new C12029f(this, 5);
        CapsuleController capsuleController2 = this.f10823d;
        if (capsuleController2 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController2.f10781l = toolbarContainer;
        this.f10819Y = z9;
        this.f10825f = textExtractionViewModel;
        this.f10814H = bitmap;
        this.f10815L = closingServiceCallback;
        this.f10817Q = screenAiViewModel;
        this.f10816M = cropBoundaryHolder;
        toolbarContainer.m5804b();
    }

    /* JADX INFO: renamed from: m */
    public final void m5695m(RectF drawingBoundaryRect, SelectedDataType selectedDataType, TextData textData) {
        AbstractC6405j.m14278f(drawingBoundaryRect, "drawingBoundaryRect");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        CapsuleController capsuleController = this.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        int i11 = CapsuleController.f10768B;
        capsuleController.m5674c(true);
        CapsuleController capsuleController2 = this.f10823d;
        if (capsuleController2 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController2.m5674c(true);
        capsuleController2.m5678h(drawingBoundaryRect);
        capsuleController2.f10787r = selectedDataType;
        capsuleController2.f10780k.f10727m.f11067c.bringToFront();
        if (textData == null || this.f10823d != null) {
            return;
        }
        AbstractC6405j.m14283k("capsuleController");
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final void m5696n() {
        CapsuleController capsuleController = this.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        CapsuleLayoutManager capsuleLayoutManager = capsuleController.f10780k.f10727m;
        capsuleLayoutManager.f11066b.mo6511c("recoverCapsuleLayout", new Object[0]);
        if (capsuleLayoutManager.f11070f) {
            capsuleLayoutManager.f11070f = false;
            capsuleLayoutManager.f11067c.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m5697o() {
        EntityCapsuleConverter entityCapsuleConverter;
        CapsuleController capsuleController = this.f10823d;
        EntityCapsuleConverter entityCapsuleConverter2 = null;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        TextExtractionViewModel textExtractionViewModel = capsuleController.f10770a;
        if (AbstractC6405j.m14274b(textExtractionViewModel.f11895s, AbstractC12172v.m21691l(textExtractionViewModel.m5937h(), "\n", " ", false))) {
            capsuleController.f10785p.mo6511c("redrawEntityCapsules : selected text unchanged", new Object[0]);
            return;
        }
        String strM5937h = textExtractionViewModel.m5937h();
        EntityCapsuleConverter entityCapsuleConverter3 = capsuleController.f10786q;
        if (entityCapsuleConverter3 == null) {
            Context context = (Context) capsuleController.f10779j.get();
            if (context != null) {
                entityCapsuleConverter2 = new EntityCapsuleConverter(context, capsuleController.f10777h, capsuleController.f10778i, capsuleController.f10772c);
                capsuleController.f10786q = entityCapsuleConverter2;
            }
            entityCapsuleConverter = entityCapsuleConverter2;
        } else {
            entityCapsuleConverter = entityCapsuleConverter3;
        }
        if (entityCapsuleConverter != null) {
            long j11 = capsuleController.f10782m;
            C0731e c0731e = new C0731e(15, capsuleController);
            EntityCapsuleConverter.Companion companion = EntityCapsuleConverter.f10948g;
            entityCapsuleConverter.m5742a(strM5937h, j11, null, c0731e);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5698q() {
        Rune.f13043a.getClass();
        CapsuleController capsuleController = this.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        CapsuleLayoutManager capsuleLayoutManager = capsuleController.f10780k.f10727m;
        capsuleLayoutManager.f11074j.post(new RunnableC1702a(capsuleLayoutManager, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m5699r(Bitmap screenshot, RectF boundaryRect, TextExtractionViewModel textExtractionViewModel, TextData textData, ArrayList data, Function0 function0) {
        TextData textData2;
        String text;
        C4428y0 c4428y0;
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(data, "data");
        ScreenAiViewModel screenAiViewModel = this.f10817Q;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        WebDataState webDataState = (screenAiViewModel == null || (c4428y0 = screenAiViewModel.f10557X) == null) ? null : (WebDataState) c4428y0.f21943a.getValue();
        WebDataState.Success success = webDataState instanceof WebDataState.Success ? (WebDataState.Success) webDataState : null;
        SmartClipDataExtractor.WebData webData = success != null ? success.f11833a : null;
        ToolbarContainer toolbarContainer = this.f10826s;
        if (toolbarContainer == null) {
            AbstractC6405j.m14283k("toolbarContainer");
            throw null;
        }
        SmartClipDataExtractor.WebData webData2 = webData;
        RectF rectF = new RectF();
        HashMap map = toolbarContainer.f11259d;
        Collection collectionValues = map.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((BasicButton) it.next()).f11102a = false;
        }
        if (textData == null) {
            textData2 = new TextData(new OcrData(null, C7339v.f30921a, null, null, 13, null), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
        } else {
            textData2 = textData;
        }
        Rune.f13043a.getClass();
        if (Rune.m6385d()) {
            if (textExtractionViewModel.f11890j2) {
                OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
                String strM5937h = textExtractionViewModel.m5937h();
                ocrDataUtils.getClass();
                text = OcrDataUtils.m6710d(textData2, strM5937h);
            } else {
                text = AbstractC7332o.m15727O(textData2.getOcrData().getBlockList(), null, null, null, new C4010a(7), 31);
            }
            Object obj = map.get(Integer.valueOf(ToolbarButtonEnum.ADD_TO_MY_COLLECTION_BUTTON.getPosition()));
            ToolbarAddToMyCollectionButton toolbarAddToMyCollectionButton = obj instanceof ToolbarAddToMyCollectionButton ? (ToolbarAddToMyCollectionButton) obj : null;
            if (toolbarAddToMyCollectionButton != null) {
                AbstractC6405j.m14278f(text, "text");
                toolbarAddToMyCollectionButton.f11102a = true;
                toolbarAddToMyCollectionButton.f11107e = new ToolbarAddToMyCollectionButton.MyCollectionShareData.Text(text);
                toolbarAddToMyCollectionButton.f11108f = function0;
            }
        }
        Bitmap bitmapM5803a = toolbarContainer.m5803a(screenshot, boundaryRect, data, textExtractionViewModel);
        Object obj2 = map.get(Integer.valueOf(ToolbarButtonEnum.PIN_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton");
        ((ToolbarPinButton) obj2).m5794j(bitmapM5803a, false, boundaryRect, rectF, function0, textExtractionViewModel, webData2);
        Object obj3 = map.get(Integer.valueOf(ToolbarButtonEnum.TEXT_COPY_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextCopyButton");
        ToolbarTextCopyButton toolbarTextCopyButton = (ToolbarTextCopyButton) obj3;
        toolbarTextCopyButton.f11102a = true;
        toolbarTextCopyButton.f11212f = textExtractionViewModel;
        toolbarTextCopyButton.f11214h = textData2;
        toolbarTextCopyButton.f11213g = function0;
        Object obj4 = map.get(Integer.valueOf(ToolbarButtonEnum.TEXT_SHARE_BUTTON.getPosition()));
        AbstractC6405j.m14276d(obj4, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextShareButton");
        ToolbarTextShareButton toolbarTextShareButton = (ToolbarTextShareButton) obj4;
        toolbarTextShareButton.f11102a = true;
        toolbarTextShareButton.f11225f = textExtractionViewModel;
        toolbarTextShareButton.f11226g = textData2;
    }
}
