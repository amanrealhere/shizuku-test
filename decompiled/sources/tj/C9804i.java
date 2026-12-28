package tj;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.Display;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.tagservice.TagServiceController;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.GalleryStarterActivity;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.io.File;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: tj.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9804i implements ImageFileManager.PrepareListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainUiViewForStandAlone f40225b;

    public /* synthetic */ C9804i(MainUiViewForStandAlone mainUiViewForStandAlone, int i11) {
        this.f40224a = i11;
        this.f40225b = mainUiViewForStandAlone;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public final void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap) {
        int i11 = this.f40224a;
        MainUiViewForStandAlone mainUiViewForStandAlone = this.f40225b;
        switch (i11) {
            case 0:
                int i12 = MainUiViewForStandAlone.f14724b3;
                Context context = mainUiViewForStandAlone.f14789c;
                DeviceUtils.m6306c(context);
                mainUiViewForStandAlone.setProgressVisibility(false);
                TagServiceController tagServiceController = mainUiViewForStandAlone.f14744a3;
                SmartClipDataExtractor.WebData webData = mainUiViewForStandAlone.f14783L;
                GlobalScreenshotParams globalScreenshotParams = mainUiViewForStandAlone.f14794i2;
                tagServiceController.getClass();
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                String str2 = webData != null ? webData.f12926a : null;
                String strM6280E = DeviceUtils.m6280E(context);
                String strM6282G = DeviceUtils.m6282G(context);
                Uri uriM6432b = MediaUtils.m6432b(context, str);
                Intent intent = new Intent();
                intent.setClassName("com.samsung.android.service.tagservice", "com.samsung.android.service.tagservice.ui.tageditor.TagEditorActivity");
                intent.putExtra("app_name", strM6280E);
                intent.putExtra(TextConst.KEY_PARAM_SOURCE, strM6282G);
                intent.putExtra("web_url", str2);
                intent.putExtra("globalScreenshotParams", globalScreenshotParams != null ? globalScreenshotParams.m6688i() : null);
                intent.putExtra("calling_package", "smartcapture");
                if (uriM6432b != null) {
                    AbstractC6405j.m14275c(intent.putExtra("media_uri", uriM6432b.toString()));
                } else {
                    Log.m6502b("TagServiceController", "startTagEditorActivity : Could not get URI!.");
                }
                intent.addFlags(268730368);
                if (DeviceUtils.m6337r0()) {
                    MainUiViewForStandAlone.setLaunchOverFocusedTask(intent);
                }
                context.startActivity(intent);
                mainUiViewForStandAlone.m7301D(bitmap, str);
                mainUiViewForStandAlone.m7330c(true);
                break;
            case 1:
                int i13 = MainUiViewForStandAlone.f14724b3;
                Context context2 = mainUiViewForStandAlone.f14789c;
                DeviceUtils.m6306c(context2);
                mainUiViewForStandAlone.setProgressVisibility(false);
                Intent intent2 = new Intent();
                intent2.setClassName(context2.getPackageName(), "com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity");
                intent2.setFlags(268730368);
                intent2.putExtra("AI_SELECT_CALLER_APP_NAME", "SMART_CAPTURE");
                intent2.putExtra("camera_preview_mode", DeviceUtils.m6288M());
                context2.startActivity(intent2);
                mainUiViewForStandAlone.m7301D(bitmap, str);
                mainUiViewForStandAlone.m7330c(true);
                break;
            case 2:
                int i14 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.setProgressVisibility(false);
                mainUiViewForStandAlone.m7301D(bitmap, str);
                Context context3 = mainUiViewForStandAlone.f14789c;
                if (MediaUtils.m6432b(context3, str) != null) {
                    DeviceUtils.m6306c(context3);
                    try {
                        Intent intent3 = new Intent(context3, (Class<?>) GalleryStarterActivity.class);
                        intent3.setFlags(335544320);
                        intent3.putExtra("filePathName", str);
                        ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone.f14732O2;
                        RevealImageView revealImageView = screenshotToolbarContainerController.f15259w;
                        intent3.putExtra("activityOptions", ActivityOptions.makeScaleUpAnimation(revealImageView, (int) revealImageView.getDrawableRect().left, (int) screenshotToolbarContainerController.f15259w.getDrawableRect().top, (int) screenshotToolbarContainerController.f15259w.getDrawableRect().width(), (int) screenshotToolbarContainerController.f15259w.getDrawableRect().height()).toBundle());
                        context3.startActivity(intent3);
                    } catch (ActivityNotFoundException unused) {
                        Log.m6502b("MainUiViewForStandAlone", "onClickThumbnail : ActivityNotFoundException occurred.");
                        mainUiViewForStandAlone.f14728K2.m7352a(mainUiViewForStandAlone.getResources().getDimensionPixelSize(R.dimen.toast_margin_bottom), context3.getString(R.string.install_an_image_viewer_to_see_this_screenshot));
                    }
                } else {
                    Log.m6502b("MainUiViewForStandAlone", "onClickThumbnail : Could not get URI!. Path = " + str);
                }
                mainUiViewForStandAlone.m7330c(true);
                break;
            default:
                int i15 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.setProgressVisibility(false);
                Context context4 = mainUiViewForStandAlone.f14789c;
                if (MediaUtils.m6432b(context4, str) != null) {
                    Log.m6504d("MainUiViewForStandAlone", "onClickShare : Uri exists, Path = " + str);
                    DeviceUtils.m6306c(context4);
                    context4.sendBroadcast(new Intent("com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED"), "com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED_PERMISSION");
                    context4.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                    GlobalScreenshotParams globalScreenshotParams2 = mainUiViewForStandAlone.f14794i2;
                    boolean z9 = globalScreenshotParams2 != null && globalScreenshotParams2.m6685f();
                    File file = new File(context4.getCacheDir(), new File(str).getName());
                    String absolutePath = file.getAbsolutePath();
                    SharedPreferences sharedPreferences = context4.getSharedPreferences("scroll_capture_guided_tour_popup", 0);
                    String[] strArrSplit = sharedPreferences.getString("cacheFileOrderList", "").split(";");
                    StringBuilder sb2 = new StringBuilder(absolutePath);
                    if (strArrSplit.length >= 3) {
                        FileUtils.m6404f(strArrSplit[2]);
                    }
                    for (int i16 = 0; i16 < strArrSplit.length && i16 < 2; i16++) {
                        sb2.append(";");
                        sb2.append(strArrSplit[i16]);
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("cacheFileOrderList", sb2.toString());
                    editorEdit.apply();
                    FileUtils.m6400b(str, file.getPath());
                    Log.m6501a("StandAloneForShare", "child  " + file.getPath());
                    Uri uriM6435e = MediaUtils.m6435e(context4, file);
                    String strM6431a = MediaUtils.m6431a(str);
                    ShareUtils.f13322a.getClass();
                    Intent intentM6562b = ShareUtils.Companion.m6562b(uriM6435e, strM6431a, 268435459);
                    if (!DeviceUtils.m6303a0(context4)) {
                        intentM6562b.putExtra("more_actions_quick_connect", 1);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("originalImageFilePath", str);
                    Intent intentM6561a = ShareUtils.Companion.m6561a(intentM6562b, context4.getString(R.string.share_title), "scroll_capture", bundle, FileUtils.m6411m(context4, uriM6435e));
                    intentM6561a.setFlags(268435456);
                    intentM6561a.addFlags(67371008);
                    try {
                        if (DexUtils.m6358g(context4, z9)) {
                            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                            Display displayM6353b = DexUtils.m6353b(context4, -1);
                            if (displayM6353b != null) {
                                activityOptionsMakeBasic.setLaunchDisplayId(displayM6353b.getDisplayId());
                            }
                            context4.startActivity(intentM6561a, activityOptionsMakeBasic.toBundle());
                        } else {
                            context4.startActivity(intentM6561a);
                        }
                    } catch (Exception e2) {
                        AbstractC6317a.m14175s(e2, "onClickShare, Exception occurred : ", "StandAloneForShare");
                    }
                } else {
                    Log.m6502b("MainUiViewForStandAlone", "onClickShare : Could not get URI!. Path = " + str);
                }
                mainUiViewForStandAlone.m7301D(bitmap, str);
                if (SmartCaptureSettingsUtils.m6695a(context4, 0, "delete_shared_screenshots") == 1) {
                    mainUiViewForStandAlone.f14731N2 = false;
                }
                mainUiViewForStandAlone.m7330c(true);
                break;
        }
    }
}
