package p261kb;

import android.animation.AnimatorInflater;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.widget.Toast;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.google.android.material.tabs.TabLayout;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonElement;
import com.samsung.android.app.routine.CaptureRoutineActionHandler;
import com.samsung.android.app.settings.updatechecker.OaIdSynchronizer;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$dialog$1;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.control.SCPMPolicyHandler;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorder;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.ScreenRecorderContext;
import com.samsung.android.app.smartcapture.screenrecorder.util.MediaUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.SamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView;
import com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.app.smartcapture.screenrecorder.view.RecordedAreaBoundary;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureMenuProvider;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView;
import com.samsung.android.deviceidservice.IDeviceIdService;
import com.samsung.android.honeyboard.settings.common.search.HighlightablePreferenceGroupAdapter;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import io.grpc.Metadata;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.C6415t;
import p004a3.AbstractC0073a;
import p044c4.C1532c;
import p083d4.C3918x;
import p083d4.C3922z;
import p219ii.C5678c;
import p276l3.AbstractC6550b;
import p288lj.RunnableC6743d;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8635i1;
import p403qr.C8638j1;
import p403qr.C8668t1;
import p403qr.C8674v1;
import p430rr.C9120v0;
import p430rr.RunnableC9043k0;
import p526wg.RunnableC11451c;
import p578y9.AbstractC12580pf;
import p610zc.C13112p;
import p610zc.C13113q;

/* JADX INFO: renamed from: kb.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6343c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27975a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27976b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f27977c;

    public /* synthetic */ RunnableC6343c(int i11, Object obj, Object obj2) {
        this.f27975a = i11;
        this.f27976b = obj;
        this.f27977c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:279:0x057c  */
    /* JADX WARN: Code duplicated, block: B:317:0x067e A[Catch: all -> 0x0555, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0555, blocks: (B:261:0x0522, B:263:0x0528, B:265:0x0538, B:267:0x054f, B:275:0x056c, B:277:0x0574, B:278:0x0576, B:270:0x0559, B:272:0x0561, B:274:0x0569, B:280:0x0581, B:282:0x0585, B:284:0x0589, B:286:0x05a0, B:287:0x05a5, B:289:0x05ad, B:290:0x05af, B:317:0x067e), top: B:358:0x0522 }] */
    /* JADX WARN: Code duplicated, block: B:366:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.samsung.android.deviceidservice.IDeviceIdService] */
    /* JADX WARN: Type inference failed for: r4v43 */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        boolean z9;
        ViewGroup viewGroup;
        int childCount;
        int i11;
        View childAt;
        boolean z11;
        int i12;
        int i13;
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        Uri uri = 0;
        View view2 = null;
        switch (this.f27975a) {
            case 0:
                TabLayout tabLayout = (TabLayout) this.f27976b;
                C6352l c6352l = (C6352l) this.f27977c;
                C1532c c1532c = TabLayout.f7171z3;
                c6352l.setStateListAnimator(AnimatorInflater.loadStateListAnimator(tabLayout.getContext(), R.animator.sesl_recoil_button_selector));
                c6352l.getStateListAnimator().jumpToCurrentState();
                return;
            case 1:
                String str = (String) this.f27976b;
                String str2 = (String) this.f27977c;
                int i14 = GifPreviewActivity.f15862C3;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Log.m6501a("GifPreviewActivity", "original path - src :" + str);
                Log.m6501a("GifPreviewActivity", "copy path - dst :" + str2);
                FileUtils.m6400b(str, str2);
                Log.m6501a("GifPreviewActivity", "file copy Complete time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            case 2:
                ShapePreviewActivity shapePreviewActivity = (ShapePreviewActivity) this.f27976b;
                String str3 = (String) this.f27977c;
                int i15 = ShapePreviewActivity.f16024W3;
                FileUtils.m6400b(shapePreviewActivity.f15952s, str3);
                return;
            case 3:
                ((AbstractC6550b) this.f27976b).mo12207i((Typeface) this.f27977c);
                return;
            case 4:
                ScreenRecorderController screenRecorderController = (ScreenRecorderController) this.f27976b;
                ScreenRecorderController.RecordingStopReason recordingStopReason = (ScreenRecorderController.RecordingStopReason) this.f27977c;
                if (screenRecorderController.f13909V1) {
                    screenRecorderController.m7017f();
                }
                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "removeRecordingUI()");
                CountdownView countdownView = screenRecorderController.f13926e;
                if (countdownView != null) {
                    countdownView.m7220d();
                }
                FloatingButtonView floatingButtonView = screenRecorderController.f13928f;
                if (floatingButtonView != null) {
                    floatingButtonView.m7252p();
                }
                AnnotationView annotationView = screenRecorderController.f13924d;
                if (annotationView != null) {
                    if (!screenRecorderController.f13931h2) {
                        screenRecorderController.f13931h2 = annotationView.f14460l;
                    }
                    annotationView.m7214b();
                }
                RecordedAreaBoundary recordedAreaBoundary = screenRecorderController.f13953s;
                if (recordedAreaBoundary != null && (view = recordedAreaBoundary.f14647b) != null) {
                    recordedAreaBoundary.f14648c.removeView(view);
                }
                PartialRecordingController partialRecordingController = screenRecorderController.f13891H;
                if (partialRecordingController != null) {
                    partialRecordingController.m7057f();
                }
                Handler handler = screenRecorderController.f13945o2;
                if (handler != null && handler.hasMessages(1)) {
                    screenRecorderController.f13945o2.removeMessages(1);
                    screenRecorderController.f13945o2 = null;
                }
                if (recordingStopReason != ScreenRecorderController.RecordingStopReason.NOT_ENOUGH_STORAGE && recordingStopReason != ScreenRecorderController.RecordingStopReason.INTERNAL_ERROR && recordingStopReason != ScreenRecorderController.RecordingStopReason.CODEC_ERROR && recordingStopReason != ScreenRecorderController.RecordingStopReason.RECLAIMED_ERROR && recordingStopReason != ScreenRecorderController.RecordingStopReason.SYSTEM_AUDIO_IS_NOT_SUPPORTED && recordingStopReason != ScreenRecorderController.RecordingStopReason.RECORDING_FILE_DELETED) {
                    ScreenRecorder screenRecorder = screenRecorderController.f13941m2;
                    synchronized (screenRecorder) {
                        try {
                            if (!screenRecorder.m7113d() || screenRecorder.f14228c == null) {
                                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7176b("ScreenRecorder", "stop ignored not recording");
                            } else {
                                screenRecorder.f14238m = true;
                                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7175a("ScreenRecorder", "stop");
                                screenRecorder.m7118i();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                ScreenRecorderUtils.m7208n(screenRecorderController.f13918a, ScreenRecorderUtils.SoundType.RECORDING_STOP);
                ScreenRecorderService screenRecorderService = screenRecorderController.f13920b;
                ScreenRecorderContext screenRecorderContext = screenRecorderController.f13941m2.f14228c;
                if ((screenRecorderContext != null ? screenRecorderContext.f14250e : null) != null) {
                    ContentResolver contentResolver = screenRecorderController.f13918a.getContentResolver();
                    ScreenRecorderContext screenRecorderContext2 = screenRecorderController.f13941m2.f14228c;
                    Cursor cursorQuery = contentResolver.query(screenRecorderContext2 != null ? screenRecorderContext2.f14250e : null, new String[]{"_id"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                String strM7111b = screenRecorderController.f13941m2.m7111b();
                                screenRecorderController.f13922c = strM7111b;
                                if ("".equals(strM7111b)) {
                                    com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "The saved file does not exist : " + recordingStopReason);
                                    if (ScreenRecorderController.RecordingStopReason.ACTION_STOP.equals(recordingStopReason)) {
                                        screenRecorderController.m7032u(ScreenRecorderController.RecordingStopReason.RECORDING_TIME_TOO_SHORT);
                                    } else if (ScreenRecorderController.RecordingStopReason.CODEC_ERROR.equals(recordingStopReason) || ScreenRecorderController.RecordingStopReason.RECLAIMED_ERROR.equals(recordingStopReason)) {
                                        screenRecorderController.m7032u(recordingStopReason);
                                    }
                                    ContextThemeWrapper contextThemeWrapper = screenRecorderController.f13918a;
                                    ScreenRecorderContext screenRecorderContext3 = screenRecorderController.f13941m2.f14228c;
                                    MediaUtil.m7181a(contextThemeWrapper, screenRecorderContext3 != null ? screenRecorderContext3.f14250e : null);
                                    screenRecorderService.stopSelf();
                                } else if (!screenRecorderController.f13897L2 || screenRecorderController.f13899M2) {
                                    cursorQuery.close();
                                    com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "saveInGallery");
                                    new Handler().post(new RunnableC6743d(screenRecorderController, 5));
                                    screenRecorderController.m7032u(recordingStopReason);
                                    SamsungAnalyticsUtil.RecordingVideoSA recordingVideoSA = new SamsungAnalyticsUtil.RecordingVideoSA();
                                    String packageName = DeviceUtils.m6277B(screenRecorderController.f13918a).getPackageName();
                                    HashMap map = recordingVideoSA.f14443a;
                                    map.put("BG app", packageName);
                                    map.put("Play time", Integer.toString(ScreenRecorderController.f13883u3));
                                    ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
                                    map.put("Quality", screenRecorderSharePreference.m7191d(screenRecorderController.f13918a, "video_quality", "1080") + "p");
                                    String strM7191d = screenRecorderSharePreference.m7191d(screenRecorderController.f13918a, "record_sound", "media_sound");
                                    strM7191d.getClass();
                                    map.put("Sound", strM7191d.equals("all_sounds_with_mic") ? "Media and mic" : !strM7191d.equals("mute") ? "Media" : "None");
                                    if (ScreenRecorderUtils.m7202h()) {
                                        map.put("Pointer", screenRecorderController.f13912X ? "ON" : "OFF");
                                        map.put("Draw", screenRecorderController.f13931h2 ? "ON" : "OFF");
                                        map.put("Selfie", screenRecorderController.f13933i2 ? "ON" : "OFF");
                                    }
                                    if (ScreenRecorderUtils.m7203i()) {
                                        SmartCaptureSamsungAnalyticsUtils.m6197c("372", "3721", map);
                                    } else {
                                        SmartCaptureSamsungAnalyticsUtils.m6197c("370", "3721", map);
                                    }
                                } else {
                                    com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7180f("ScreenRecorderController", "Did not click resume button : " + recordingStopReason);
                                    if (ScreenRecorderController.RecordingStopReason.ACTION_STOP.equals(recordingStopReason)) {
                                        screenRecorderController.m7032u(ScreenRecorderController.RecordingStopReason.RECORDING_TIME_TOO_SHORT);
                                    }
                                    ContextThemeWrapper contextThemeWrapper2 = screenRecorderController.f13918a;
                                    ScreenRecorderContext screenRecorderContext4 = screenRecorderController.f13941m2.f14228c;
                                    MediaUtil.m7181a(contextThemeWrapper2, screenRecorderContext4 != null ? screenRecorderContext4.f14250e : 0);
                                    screenRecorderService.stopSelf();
                                }
                                cursorQuery.close();
                            } else {
                                com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "The file does not exist. maybe recording file was deleted or moved.");
                                screenRecorderController.m7032u(ScreenRecorderController.RecordingStopReason.RECORDING_FILE_DELETED);
                                screenRecorderService.stopSelf();
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        } catch (Throwable th3) {
                            if (cursorQuery == null) {
                                throw th3;
                            }
                            try {
                                cursorQuery.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } else {
                        com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "The file does not exist. maybe recording file was deleted or moved.");
                        screenRecorderController.m7032u(ScreenRecorderController.RecordingStopReason.RECORDING_FILE_DELETED);
                        screenRecorderService.stopSelf();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } else {
                    com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7178d("ScreenRecorderController", "The recording file does not exist. maybe it's not created.");
                    screenRecorderService.stopSelf();
                }
                screenRecorderController.m7029r(0);
                HandlerThread handlerThread = screenRecorderController.f13900N2;
                if (handlerThread == null || !handlerThread.isAlive()) {
                    return;
                }
                screenRecorderController.f13900N2.quitSafely();
                return;
            case 5:
                RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) this.f27976b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f27977c;
                String str4 = RemoteWorkManagerClient.f3477j;
                remoteWorkManagerClient.getClass();
                try {
                    listenableFuture.get();
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    remoteWorkManagerClient.m2149c();
                    return;
                }
            case 6:
                ScrollInjector scrollInjector = (ScrollInjector) this.f27976b;
                Handler handler2 = (Handler) this.f27977c;
                scrollInjector.f11501d = null;
                scrollInjector.f11502e = null;
                handler2.getLooper().quitSafely();
                return;
            case 7:
                ((AbstractC8618d) this.f27976b).mo12321z((Metadata) this.f27977c);
                return;
            case 8:
                CaptureRoutineActionHandler.scheduleScreenshotBroadcast$lambda$0((CaptureRoutineActionHandler) this.f27976b, (Context) this.f27977c);
                return;
            case 9:
                SCPMPolicyHandler sCPMPolicyHandler = (SCPMPolicyHandler) this.f27976b;
                PolicyInfo policyInfo = (PolicyInfo) this.f27977c;
                SCPMPolicyHandler.Companion companion = SCPMPolicyHandler.f12899g;
                synchronized (sCPMPolicyHandler) {
                    Log.m6501a("[SCPM_V2] SCPMPolicyHandler", "onPolicyUpdated(): Update received for policy=" + policyInfo.name());
                    if (sCPMPolicyHandler.m6238g(policyInfo)) {
                        Log.m6504d("[SCPM_V2] SCPMPolicyHandler", "onPolicyUpdated(): policy=" + policyInfo.name() + " successfully synced from scpmclient");
                        if (sCPMPolicyHandler.f12903c.contains(policyInfo.getPolicyname())) {
                            sCPMPolicyHandler.getClass();
                            Intent intent = new Intent(policyInfo.getSubscriberIntentAction());
                            Context context = sCPMPolicyHandler.f12901a;
                            intent.setPackage(context.getPackageName());
                            context.sendBroadcast(intent);
                            AbstractC0073a.m148D("notifyPolicySubscriber(): Broadcast sent for policy=", policyInfo.name(), "[SCPM_V2] SCPMPolicyHandler");
                        }
                    }
                    break;
                }
                return;
            case 10:
                SelectionHandler selectionHandler = (SelectionHandler) this.f27976b;
                MotionEvent motionEvent = (MotionEvent) this.f27977c;
                int i16 = SelectionHandler.f11612A;
                selectionHandler.m5886d(motionEvent, SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE, null);
                return;
            case 11:
                final Activity activity = (Activity) this.f27976b;
                File file = (File) this.f27977c;
                String str5 = ObjectCaptureMenuProvider.f17770d;
                MediaScannerConnection.scanFile(activity, new String[]{file.getAbsolutePath()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: pl.b
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str6, Uri uri2) {
                        String str7 = ObjectCaptureMenuProvider.f17770d;
                        Activity activity2 = activity;
                        Toast.makeText(activity2.getApplicationContext(), activity2.getText(R.string.image_clipper_image_saved), 0).show();
                    }
                });
                return;
            case 12:
                HighlightablePreferenceGroupAdapter.requestHighlight$lambda$0((HighlightablePreferenceGroupAdapter) this.f27976b, (RecyclerView) this.f27977c);
                return;
            case 13:
                HighlightablePreferenceGroupAdapter.applyHighlight$lambda$0((View) this.f27976b, (HighlightablePreferenceGroupAdapter) this.f27977c);
                return;
            case 14:
                ((AbstractC8618d) ((RunnableC9043k0) this.f27976b).f37547b).mo17698C((C8638j1) this.f27977c);
                return;
            case 15:
                RunnableC9043k0 runnableC9043k0 = (RunnableC9043k0) this.f27976b;
                IOException iOException = (IOException) this.f27977c;
                AbstractC8618d abstractC8618d = (AbstractC8618d) runnableC9043k0.f37547b;
                C7238b c7238bM17776a = C8638j1.m17776a();
                C8668t1 c8668t1M17840g = C8668t1.f36457m.m17841h("Unable to resolve host " + ((C9120v0) runnableC9043k0.f37548c).f37790o).m17840g(iOException);
                C8674v1 c8674v1 = new C8674v1(c8668t1M17840g, null);
                AbstractC12580pf.m22106c("cannot use OK status: %s", c8668t1M17840g, true ^ c8668t1M17840g.m17839f());
                c7238bM17776a.f30697b = c8674v1;
                abstractC8618d.mo17698C(new C8638j1(c8674v1, (C8606a) c7238bM17776a.f30698c, (C8635i1) c7238bM17776a.f30699d));
                return;
            case 16:
                OaIdSynchronizer oaIdSynchronizer = (OaIdSynchronizer) this.f27976b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f27977c;
                Context context2 = oaIdSynchronizer.f10106a;
                try {
                    try {
                        IDeviceIdService iDeviceIdService = oaIdSynchronizer.f10107b;
                        if (iDeviceIdService != null) {
                            String oaid = iDeviceIdService.getOAID();
                            if (!TextUtils.isEmpty(oaid)) {
                                Log.m6501a("OaIdSynchronizer", "OaId : " + oaid);
                                oaIdSynchronizer.f10111f = oaid;
                                Log.m6501a("OaIdSynchronizer", "retrieve OaId success");
                            }
                        }
                        try {
                            try {
                                if (oaIdSynchronizer.f10110e && oaIdSynchronizer.f10108c != null) {
                                    Log.m6501a("OaIdSynchronizer", "runRetrieveOaIdAndReleaseBinding: unbindService");
                                    context2.unbindService(oaIdSynchronizer.f10108c);
                                }
                            } catch (Exception e2) {
                                Log.m6507g("OaIdSynchronizer", "unbind after getOAID: " + e2.getMessage());
                            }
                        } finally {
                            oaIdSynchronizer.f10110e = false;
                            oaIdSynchronizer.f10107b = null;
                            countDownLatch.countDown();
                        }
                    } catch (Throwable th5) {
                        try {
                            try {
                                if (oaIdSynchronizer.f10110e && oaIdSynchronizer.f10108c != null) {
                                    Log.m6501a("OaIdSynchronizer", "runRetrieveOaIdAndReleaseBinding: unbindService");
                                    context2.unbindService(oaIdSynchronizer.f10108c);
                                }
                            } finally {
                                oaIdSynchronizer.f10110e = false;
                                oaIdSynchronizer.f10107b = null;
                                countDownLatch.countDown();
                            }
                            break;
                        } catch (Exception e11) {
                            Log.m6507g("OaIdSynchronizer", "unbind after getOAID: " + e11.getMessage());
                        }
                        throw th5;
                    }
                    break;
                } catch (RemoteException e12) {
                    Log.m6502b("OaIdSynchronizer", "getOAID failed." + e12.getMessage());
                    try {
                        try {
                            if (oaIdSynchronizer.f10110e && oaIdSynchronizer.f10108c != null) {
                                Log.m6501a("OaIdSynchronizer", "runRetrieveOaIdAndReleaseBinding: unbindService");
                                context2.unbindService(oaIdSynchronizer.f10108c);
                            }
                        } catch (Exception e13) {
                            Log.m6507g("OaIdSynchronizer", "unbind after getOAID: " + e13.getMessage());
                        }
                    } finally {
                        oaIdSynchronizer.f10110e = false;
                        oaIdSynchronizer.f10107b = null;
                        countDownLatch.countDown();
                    }
                    break;
                }
                return;
            case 17:
                CaptureTextExtractionActivity captureTextExtractionActivity = (CaptureTextExtractionActivity) this.f27976b;
                C13113q c13113q = (C13113q) this.f27977c;
                if (c13113q == null) {
                    int i17 = CaptureTextExtractionActivity.f14650R2;
                    captureTextExtractionActivity.getClass();
                    return;
                }
                TextExtractionCustomView textExtractionCustomView = captureTextExtractionActivity.f14652F2;
                textExtractionCustomView.getClass();
                HashMap map2 = DeviceUtils.f12964a;
                if (Rune.f13046b) {
                    JsonElement jsonElementM22587A = c13113q.m22587A("Classification");
                    if (jsonElementM22587A == null || (jsonElementM22587A instanceof C13112p)) {
                        Log.m6504d("TextExtractionCustomView", "Classification is null");
                        return;
                    }
                    String strMo3828t = jsonElementM22587A.mo3828t();
                    if ("Others".equals(strMo3828t) || "The Others".equals(strMo3828t) || C2paManifestList.UNKNOWN_VALUE.equals(strMo3828t)) {
                        AbstractC0073a.m148D("Classification has no action : ", strMo3828t, "TextExtractionCustomView");
                        return;
                    } else {
                        textExtractionCustomView.f17807c.addActionCapsule(textExtractionCustomView.f17810f, c13113q);
                        return;
                    }
                }
                return;
            case 18:
                MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) this.f27976b;
                ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener = (ScrollCaptureManager.OnScrollFinishListener) this.f27977c;
                int i18 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.f14792f.m7405r(null, onScrollFinishListener);
                return;
            case 19:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) this.f27976b;
                ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener2 = (ScrollCaptureManager.OnScrollFinishListener) this.f27977c;
                int i19 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.f14792f.m7405r(null, onScrollFinishListener2);
                return;
            case 20:
                MainUiViewForStandAlone.m7296y((MainUiViewForStandAlone) this.f27976b, (Bitmap) this.f27977c);
                return;
            case 21:
                MainUiViewForStandAlone mainUiViewForStandAlone2 = (MainUiViewForStandAlone) this.f27976b;
                GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState = (GlobalScreenshotFileManager.ScreenshotFileState) this.f27977c;
                int i21 = MainUiViewForStandAlone.f14724b3;
                SmartClipDataExtractor.WebData webDataM6262d = SmartClipDataExtractor.m6262d(mainUiViewForStandAlone2.f14789c, screenshotFileState.f13366b);
                mainUiViewForStandAlone2.f14783L = webDataM6262d;
                if (webDataM6262d == null || webDataM6262d.f12926a == null) {
                    return;
                }
                try {
                    URL url = new URL(mainUiViewForStandAlone2.f14783L.f12926a);
                    url.getHost();
                    url.getPath();
                    return;
                } catch (MalformedURLException e14) {
                    e14.printStackTrace();
                    return;
                }
            case 22:
                ((ScrollCaptureAbstractMainUiView) this.f27976b).f14791e.m7363a((String) this.f27977c);
                return;
            case 23:
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = (ScrollCaptureAbstractMainUiView) this.f27976b;
                Intent intent2 = (Intent) this.f27977c;
                String str6 = ScrollCaptureAbstractMainUiView.f14775F2;
                scrollCaptureAbstractMainUiView.mo7291p(intent2);
                return;
            case 24:
                View view3 = (View) this.f27976b;
                AnimationSet animationSet = (AnimationSet) this.f27977c;
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                view3.findViewById(R.id.scroll_anim_image_center).startAnimation(animationSet);
                return;
            case 25:
                ContextualCapsuleAdaptor contextualCapsuleAdaptor = (ContextualCapsuleAdaptor) this.f27976b;
                C5678c c5678c = (C5678c) this.f27977c;
                int i22 = ContextualLayoutManager.f10255e;
                contextualCapsuleAdaptor.f10241l.displayingStatus = 2;
                c5678c.invoke();
                return;
            case 26:
                Toolbar toolbar = (Toolbar) this.f27976b;
                ViewGroup viewGroup2 = (ViewGroup) this.f27977c;
                int i23 = Toolbar.f1168X2;
                C3922z c3922z = new C3922z(viewGroup2);
                boolean z12 = toolbar.getLayoutDirection() == 1;
                if (toolbar.m730y(toolbar.f1200d)) {
                    int top = toolbar.f1200d.getTop();
                    int height = viewGroup2.getHeight() - toolbar.f1200d.getBottom();
                    if (toolbar.f1196W2) {
                        dimensionPixelOffset = 0;
                        dimensionPixelOffset2 = 0;
                    } else if (z12) {
                        dimensionPixelOffset = toolbar.getResources().getDimensionPixelOffset(R.dimen.sesl_navigation_up_touch_delegate_right);
                        dimensionPixelOffset2 = 0;
                    } else {
                        dimensionPixelOffset2 = toolbar.getResources().getDimensionPixelOffset(R.dimen.sesl_navigation_up_touch_delegate_right);
                        dimensionPixelOffset = 0;
                    }
                    c3922z.m11349a(toolbar.f1200d, C3918x.m11347a(dimensionPixelOffset, top, dimensionPixelOffset2, height));
                    z9 = true;
                } else {
                    z9 = false;
                }
                int childCount2 = viewGroup2.getChildCount();
                for (int i24 = 0; i24 < childCount2; i24++) {
                    View childAt2 = viewGroup2.getChildAt(i24);
                    if (childAt2 instanceof ActionMenuView) {
                        view2 = childAt2;
                        if (view2 != null && view2.getVisibility() == 0) {
                            viewGroup = (ViewGroup) view2;
                            childCount = viewGroup.getChildCount();
                            i11 = 0;
                            z9 = z9;
                            while (i11 < childCount) {
                                childAt = viewGroup.getChildAt(i11);
                                if (childAt.getVisibility() == 0) {
                                    int measuredWidth = childAt.getMeasuredWidth() / 2;
                                    if ((childAt instanceof ActionMenuItemView) || !((ActionMenuItemView) childAt).m626f()) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    if (i11 == 0 || z11) {
                                        i12 = 0;
                                        i13 = 0;
                                    } else if (z12) {
                                        i13 = measuredWidth;
                                        i12 = 0;
                                    } else {
                                        i12 = measuredWidth;
                                        i13 = 0;
                                    }
                                    c3922z.m11349a(childAt, C3918x.m11347a(i12, measuredWidth, i13, measuredWidth));
                                    z9 = true;
                                }
                                i11++;
                                z9 = z9;
                            }
                        }
                        if (z9) {
                            viewGroup2.setTouchDelegate(c3922z);
                            return;
                        }
                        return;
                    }
                }
                if (view2 != null) {
                    viewGroup = (ViewGroup) view2;
                    childCount = viewGroup.getChildCount();
                    i11 = 0;
                    z9 = z9;
                    while (i11 < childCount) {
                        childAt = viewGroup.getChildAt(i11);
                        if (childAt.getVisibility() == 0) {
                            int measuredWidth2 = childAt.getMeasuredWidth() / 2;
                            if (childAt instanceof ActionMenuItemView) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (i11 == 0) {
                                i12 = 0;
                                i13 = 0;
                            } else {
                                i12 = 0;
                                i13 = 0;
                            }
                            c3922z.m11349a(childAt, C3918x.m11347a(i12, measuredWidth2, i13, measuredWidth2));
                            z9 = true;
                        }
                        i11++;
                        z9 = z9;
                    }
                }
                if (z9) {
                    viewGroup2.setTouchDelegate(c3922z);
                    return;
                }
                return;
            case 27:
                EditEventDialog$show$dialog$1.m5571f((Activity) this.f27976b, (EditEventDialog$show$dialog$1) this.f27977c);
                return;
            case 28:
                View view4 = (View) this.f27976b;
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f27977c;
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                view4.postOnAnimation(new RunnableC11451c(4, aiAssistSmartSelectActivity));
                return;
            default:
                ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener3 = (ScrollCaptureManager.OnScrollFinishListener) this.f27976b;
                C6415t c6415t = (C6415t) this.f27977c;
                ScrollCaptureManager.Companion companion3 = ScrollCaptureManager.f14940G;
                if (onScrollFinishListener3 != null) {
                    onScrollFinishListener3.mo7342a((ComposeResult) c6415t.f28155a);
                    return;
                }
                return;
        }
    }
}
