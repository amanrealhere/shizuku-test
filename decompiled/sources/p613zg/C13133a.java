package p613zg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleVisibilityCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.AiFeatureCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.AskBixbyCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.BasicCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.DecoratePhoneCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.GenerativeEditCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.SketchToImageCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.WritingAssistCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.util.BixbyUtils;
import com.samsung.android.app.smartcapture.aiassist.util.AiDrawingUtil;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: zg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13133a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48338a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiFeatureCapsuleCreator f48339b;

    public /* synthetic */ C13133a(AiFeatureCapsuleCreator aiFeatureCapsuleCreator, int i11) {
        this.f48338a = i11;
        this.f48339b = aiFeatureCapsuleCreator;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0120  */
    /* JADX WARN: Code duplicated, block: B:36:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:8:0x003f  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        Bitmap bitmap;
        String strM6069a;
        Object objM20541a;
        String strM5937h;
        int i11 = this.f48338a;
        int i12 = 1;
        Uri uri = null;
        Unit unit = Unit.f28134a;
        AiFeatureCapsuleCreator aiFeatureCapsuleCreator = this.f48339b;
        switch (i11) {
            case 0:
                SketchToImageCapsuleCommand sketchToImageCapsuleCommand = new SketchToImageCapsuleCommand(aiFeatureCapsuleCreator.f10917l);
                RectF rectFM5749b = sketchToImageCapsuleCommand.m5749b();
                Bitmap bitmap2 = sketchToImageCapsuleCommand.f10995g;
                if (bitmap2 == null) {
                    AbstractC6405j.m14283k("screenshot");
                    throw null;
                }
                if (sketchToImageCapsuleCommand.m5751d().f11889i2 && (bitmap = sketchToImageCapsuleCommand.m5751d().f11891k2) != null) {
                    boolean zIsRecycled = bitmap.isRecycled();
                    LoggerBase loggerBase = sketchToImageCapsuleCommand.f11019i;
                    if (zIsRecycled) {
                        loggerBase.mo6510b("isTranslationMode. the bitmap already is recycled. send original bitmap.", new Object[0]);
                    } else {
                        loggerBase.mo6511c("isTranslationMode. send translatedBitmap to AiDrawing.", new Object[0]);
                        new Canvas(bitmap2).drawBitmap(bitmap, rectFM5749b.left, rectFM5749b.top, (Paint) null);
                    }
                }
                AiDrawingUtil aiDrawingUtil = AiDrawingUtil.f12420a;
                Context contextM5750c = sketchToImageCapsuleCommand.m5750c();
                aiDrawingUtil.getClass();
                float f11 = rectFM5749b.left;
                if (f11 < 0.0f || rectFM5749b.top < 0.0f) {
                    Log.m6502b("AiDrawing", "callAiDrawing : Invalid rect size : " + f11 + ArcCommonLog.TAG_COMMA + rectFM5749b.top);
                } else if (rectFM5749b.width() + f11 > bitmap2.getWidth()) {
                    StringBuilder sbM8502s = AbstractC2834b.m8502s("callAiDrawing : rect size is over than screenshot, screenshot's w, h = ", " x ", ", rect = ", bitmap2.getWidth(), bitmap2.getHeight());
                    sbM8502s.append(rectFM5749b);
                    Log.m6502b("AiDrawing", sbM8502s.toString());
                } else if (rectFM5749b.height() + rectFM5749b.top > bitmap2.getHeight()) {
                    StringBuilder sbM8502s2 = AbstractC2834b.m8502s("callAiDrawing : rect size is over than screenshot, screenshot's w, h = ", " x ", ", rect = ", bitmap2.getWidth(), bitmap2.getHeight());
                    sbM8502s2.append(rectFM5749b);
                    Log.m6502b("AiDrawing", sbM8502s2.toString());
                } else {
                    Intent intent = new Intent().setPackage("com.samsung.android.app.smartcapture");
                    AbstractC6405j.m14277e(intent, "setPackage(...)");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setAction("com.samsung.android.drawing.START_DRAWING_PANEL");
                    intent.setFlags(268468224);
                    intent.putExtra("forceReset", true);
                    intent.putExtra("drawingMode", "SKETCH_GUIDED_EDIT");
                    intent.putExtra("imageRect", rectFM5749b);
                    intent.putExtra("ftu_status", "fromSmartSelect");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, (int) rectFM5749b.left, (int) rectFM5749b.top, (int) rectFM5749b.width(), (int) rectFM5749b.height(), (Matrix) null, false);
                    AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                    intent.putExtra("initialImage", Uri.parse(AiDrawingUtil.m6069a(contextM5750c, bitmapCreateBitmap)));
                    contextM5750c.startActivity(intent);
                    sketchToImageCapsuleCommand.m5748a().invoke(Boolean.FALSE);
                }
                return unit;
            case 1:
                new GenerativeEditCapsuleCommand(aiFeatureCapsuleCreator.f10917l, aiFeatureCapsuleCreator.m5737a()).m5753e();
                return unit;
            case 2:
                AskBixbyCapsuleCommand askBixbyCapsuleCommand = new AskBixbyCapsuleCommand(aiFeatureCapsuleCreator.f10917l, aiFeatureCapsuleCreator.m5737a());
                BixbyUtils bixbyUtils = BixbyUtils.f11899a;
                Context contextM5750c2 = askBixbyCapsuleCommand.m5750c();
                C0153r c0153r = new C0153r(i12, askBixbyCapsuleCommand);
                bixbyUtils.getClass();
                BixbyUtils.m5949a(contextM5750c2, askBixbyCapsuleCommand.f10988i, c0153r);
                return unit;
            case 3:
                int i13 = AiFeatureCapsuleCreator.f10914m;
                DecoratePhoneCapsuleCommand decoratePhoneCapsuleCommand = new DecoratePhoneCapsuleCommand(aiFeatureCapsuleCreator.f10917l, aiFeatureCapsuleCreator.m5737a());
                Uri uriM6259a = SmartClipDataExtractor.m6259a(decoratePhoneCapsuleCommand.m5750c(), AbstractC10177l0.m19436b(decoratePhoneCapsuleCommand.m5749b()), ((Activity) decoratePhoneCapsuleCommand.m5750c()).getWindow().getDecorView().getWindowToken());
                LoggerBase loggerBase2 = decoratePhoneCapsuleCommand.f11007j;
                if (uriM6259a == null) {
                    uri = uriM6259a;
                } else {
                    Bitmap bitmap3 = MediaStore.Images.Media.getBitmap(decoratePhoneCapsuleCommand.m5750c().getContentResolver(), uriM6259a);
                    if (bitmap3 != null) {
                        int width = bitmap3.getWidth();
                        int i14 = DecoratePhoneCapsuleCommand.f11005k;
                        if (width >= i14 && bitmap3.getHeight() >= i14) {
                            uri = uriM6259a;
                        }
                    }
                    loggerBase2.mo6511c("ignore browser image because of invalid size : " + (bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null) + ArcCommonLog.TAG_COMMA + (bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null), new Object[0]);
                }
                if (uri != null) {
                    AiDrawingUtil aiDrawingUtil2 = AiDrawingUtil.f12420a;
                    Context contextM5750c3 = decoratePhoneCapsuleCommand.m5750c();
                    Bitmap bitmap4 = MediaStore.Images.Media.getBitmap(decoratePhoneCapsuleCommand.m5750c().getContentResolver(), uri);
                    aiDrawingUtil2.getClass();
                    strM6069a = AiDrawingUtil.m6069a(contextM5750c3, bitmap4);
                    if (strM6069a == null) {
                        AiDrawingUtil aiDrawingUtil3 = AiDrawingUtil.f12420a;
                        Context contextM5750c4 = decoratePhoneCapsuleCommand.m5750c();
                        aiDrawingUtil3.getClass();
                        strM6069a = AiDrawingUtil.m6069a(contextM5750c4, decoratePhoneCapsuleCommand.f11006i);
                    }
                } else {
                    AiDrawingUtil aiDrawingUtil4 = AiDrawingUtil.f12420a;
                    Context contextM5750c5 = decoratePhoneCapsuleCommand.m5750c();
                    aiDrawingUtil4.getClass();
                    strM6069a = AiDrawingUtil.m6069a(contextM5750c5, decoratePhoneCapsuleCommand.f11006i);
                }
                Uri uriM814d = FileProvider.m814d(decoratePhoneCapsuleCommand.m5750c(), new File(strM6069a), AbstractC10177l0.m19441g(decoratePhoneCapsuleCommand.m5750c().getApplicationContext().getPackageName(), ".fileprovider"));
                decoratePhoneCapsuleCommand.m5750c().grantUriPermission("com.samsung.android.app.dressroom", uriM814d, 65);
                Intent intent2 = new Intent();
                intent2.setAction("com.samsung.android.app.dressroom.action.SET_AS_WALLPAPER");
                intent2.putExtra("which", 3);
                intent2.putExtra("hide_chooser", false);
                intent2.putExtra("from", "smart_select");
                intent2.setDataAndType(uriM814d, "image/*");
                intent2.putExtra("com.sec.intent.extra.FREEZE_TASK_DISPLAY_AREA", true);
                intent2.addFlags(67);
                try {
                    decoratePhoneCapsuleCommand.m5750c().startActivity(intent2);
                    objM20541a = (Unit) decoratePhoneCapsuleCommand.m5748a().invoke(Boolean.FALSE);
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    loggerBase2.mo6510b(AbstractC2834b.m8492i("failed to start activity: ", thM14262a.getMessage()), new Object[0]);
                }
                return unit;
            default:
                int i15 = AiFeatureCapsuleCreator.f10914m;
                BasicCapsuleCommand prototypeCommand = aiFeatureCapsuleCreator.f10917l;
                AbstractC6405j.m14278f(prototypeCommand, "prototypeCommand");
                WritingAssistCapsuleCommand writingAssistCapsuleCommand = new WritingAssistCapsuleCommand(prototypeCommand);
                InputMethodManager inputMethodManager = (InputMethodManager) writingAssistCapsuleCommand.m5750c().getSystemService("input_method");
                TextData textData = writingAssistCapsuleCommand.f10990b;
                if (textData != null) {
                    OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
                    String strM5937h2 = writingAssistCapsuleCommand.m5751d().m5937h();
                    ocrDataUtils.getClass();
                    strM5937h = OcrDataUtils.m6710d(textData, strM5937h2);
                    if (strM5937h == null) {
                        strM5937h = writingAssistCapsuleCommand.m5751d().m5937h();
                    }
                } else {
                    strM5937h = writingAssistCapsuleCommand.m5751d().m5937h();
                }
                if (inputMethodManager != null) {
                    View decorView = ((Activity) writingAssistCapsuleCommand.m5750c()).getWindow().getDecorView();
                    Bundle bundle = new Bundle();
                    bundle.putString("selectedText", strM5937h);
                    inputMethodManager.sendAppPrivateCommand(decorView, "actionShowToolKitHbd", bundle);
                }
                Intent intentPutExtra = new Intent().setAction("com.samsung.android.intent.action.WritingToolkit").setData(Uri.parse("honeyboard://writing-toolkit")).putExtra("toolkitSubject", strM5937h).putExtra("isTextEditable", false);
                AbstractC6405j.m14277e(intentPutExtra, "putExtra(...)");
                intentPutExtra.setFlags(0);
                CapsuleVisibilityCallback capsuleVisibilityCallback = writingAssistCapsuleCommand.f10994f;
                if (capsuleVisibilityCallback != null) {
                    ((CapsuleUiViewModel) capsuleVisibilityCallback).m5693k();
                    return unit;
                }
                AbstractC6405j.m14283k("capsuleVisibilityCallback");
                throw null;
        }
    }
}
