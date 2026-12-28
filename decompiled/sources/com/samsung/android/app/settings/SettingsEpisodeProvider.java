package com.samsung.android.app.settings;

import com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenrecorder.setting.ScreenRecorderBnRManager;
import com.samsung.android.lib.episode.EpisodeProvider;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.lib.episode.Scene;
import com.samsung.android.lib.episode.SceneResult;
import com.samsung.android.lib.episode.SourceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SettingsEpisodeProvider extends EpisodeProvider {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10007a;

    public SettingsEpisodeProvider() {
        ArrayList arrayList = new ArrayList();
        this.f10007a = arrayList;
        arrayList.add(new SettingsBnRManager());
        arrayList.add(new ScreenRecorderBnRManager());
        arrayList.add(new AiDrawingBnRManager());
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final List getKeySet() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f10007a.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((BackupNRestoreManager) it.next()).mo5468a());
        }
        return arrayList;
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final List getTestScenes(String str) {
        byte b9 = 0;
        ArrayList arrayList = new ArrayList();
        str.getClass();
        switch (str.hashCode()) {
            case -1822143532:
                if (!str.equals("/SamsungCapture/ScreenRecorder/ShowTapsAndTouches")) {
                    b9 = -1;
                }
                break;
            case -1679329758:
                b9 = !str.equals("/SamsungCapture/Screenshots/FavPenInfo") ? (byte) -1 : (byte) 1;
                break;
            case -1522826871:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/PenSize") ? (byte) -1 : (byte) 2;
                break;
            case -1362968599:
                b9 = !str.equals("/SamsungCapture/Screenshots/SaveOriginalScreenshots") ? (byte) -1 : (byte) 3;
                break;
            case -915708419:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/ScreenRecorderSavePath") ? (byte) -1 : (byte) 4;
                break;
            case -666678489:
                b9 = !str.equals("/SamsungCapture/Screenshots/DeleteSharedScreenshots") ? (byte) -1 : (byte) 5;
                break;
            case -310260587:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/VideoQuality") ? (byte) -1 : (byte) 6;
                break;
            case -242031405:
                b9 = !str.equals("/SamsungCapture/Screenshots/ScreenshotFormat") ? (byte) -1 : (byte) 7;
                break;
            case 96181665:
                b9 = !str.equals("/SamsungCapture/Screenshots/HideStatusAndNavigationBars") ? (byte) -1 : (byte) 8;
                break;
            case 148263599:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/RecordTopFlexMode") ? (byte) -1 : (byte) 9;
                break;
            case 258220131:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/SelfieVideoSize") ? (byte) -1 : (byte) 10;
                break;
            case 624310815:
                b9 = !str.equals("/SamsungCapture/Screenshots/ScreenshotToolbar") ? (byte) -1 : (byte) 11;
                break;
            case 1048480439:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/PenColorIndex") ? (byte) -1 : (byte) 12;
                break;
            case 1084209438:
                b9 = !str.equals("/SamsungCapture/Screenshots/ScreenshotSavePath") ? (byte) -1 : (byte) 13;
                break;
            case 1203724702:
                b9 = !str.equals("/SamsungCapture/ScreenRecorder/Sound") ? (byte) -1 : (byte) 14;
                break;
            case 1236954321:
                b9 = !str.equals("/SamsungCapture/Screenshots/PenInfo") ? (byte) -1 : (byte) 15;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
            case 3:
            case 5:
            case 8:
            case 9:
            case 11:
                Scene.Builder builder = new Scene.Builder(str);
                Boolean bool = Boolean.TRUE;
                builder.setValue(bool);
                builder.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool);
                arrayList.add(builder.build());
                Scene.Builder builder2 = new Scene.Builder(str);
                builder2.setValue(Boolean.FALSE);
                builder2.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool);
                arrayList.add(builder2.build());
                break;
            case 1:
                Scene.Builder builder3 = new Scene.Builder(str);
                builder3.setValue("");
                builder3.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.FALSE);
                arrayList.add(builder3.build());
                break;
            case 2:
                Scene.Builder builder4 = new Scene.Builder(str);
                builder4.setValue(0);
                builder4.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.TRUE);
                arrayList.add(builder4.build());
                break;
            case 4:
                Scene.Builder builder5 = new Scene.Builder(str);
                builder5.setValue("external_primary:DCIM/Screen recordings");
                builder5.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.TRUE);
                arrayList.add(builder5.build());
                break;
            case 6:
                Scene.Builder builder6 = new Scene.Builder(str);
                builder6.setValue("1080");
                Boolean bool2 = Boolean.TRUE;
                builder6.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool2);
                arrayList.add(builder6.build());
                Scene.Builder builder7 = new Scene.Builder(str);
                builder7.setValue("720");
                builder7.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool2);
                arrayList.add(builder7.build());
                Scene.Builder builder8 = new Scene.Builder(str);
                builder8.setValue("480");
                builder8.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool2);
                arrayList.add(builder8.build());
                break;
            case 7:
                Scene.Builder builder9 = new Scene.Builder(str);
                builder9.setValue("JPG");
                Boolean bool3 = Boolean.TRUE;
                builder9.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool3);
                arrayList.add(builder9.build());
                Scene.Builder builder10 = new Scene.Builder(str);
                builder10.setValue("PNG");
                builder10.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool3);
                arrayList.add(builder10.build());
                break;
            case 10:
                Scene.Builder builder11 = new Scene.Builder(str);
                builder11.setValue(1);
                builder11.addAttribute("max", 4);
                Boolean bool4 = Boolean.TRUE;
                builder11.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool4);
                arrayList.add(builder11.build());
                Scene.Builder builder12 = new Scene.Builder(str);
                builder12.setValue(2);
                builder12.addAttribute("max", 4);
                builder12.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool4);
                arrayList.add(builder12.build());
                Scene.Builder builder13 = new Scene.Builder(str);
                builder13.setValue(5);
                builder13.addAttribute("max", 4);
                builder13.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool4);
                arrayList.add(builder13.build());
                break;
            case 12:
                Scene.Builder builder14 = new Scene.Builder(str);
                builder14.setValue(0);
                builder14.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.TRUE);
                arrayList.add(builder14.build());
                break;
            case 13:
                Scene.Builder builder15 = new Scene.Builder(str);
                builder15.setValue("external_primary:DCIM/Screenshots");
                builder15.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.TRUE);
                arrayList.add(builder15.build());
                break;
            case 14:
                Scene.Builder builder16 = new Scene.Builder(str);
                builder16.setValue("mute");
                Boolean bool5 = Boolean.TRUE;
                builder16.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool5);
                arrayList.add(builder16.build());
                Scene.Builder builder17 = new Scene.Builder(str);
                builder17.setValue("media_sound");
                builder17.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool5);
                arrayList.add(builder17.build());
                Scene.Builder builder18 = new Scene.Builder(str);
                builder18.setValue("all_sounds_with_mic");
                builder18.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, bool5);
                arrayList.add(builder18.build());
                break;
            case 15:
                Scene.Builder builder19 = new Scene.Builder(str);
                builder19.setValue("");
                builder19.addAttribute(EternalContract.EXTRA_EXPECTED_RESULT, Boolean.TRUE);
                arrayList.add(builder19.build());
                break;
        }
        return arrayList;
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final String getUID() {
        return "SamsungCapture";
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final List getValues(List list) {
        Log.m6501a("SettingsEpisodeProvider", "getValues : start backup");
        if (list == null || list.isEmpty()) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = this.f10007a.iterator();
            while (it2.hasNext()) {
                Scene.Builder builderMo5469b = ((BackupNRestoreManager) it2.next()).mo5469b(getContext(), str);
                if (builderMo5469b != null) {
                    Scene sceneBuild = builderMo5469b.build();
                    if (sceneBuild == null) {
                        break;
                    }
                    arrayList.add(sceneBuild);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final String getVersion() {
        return "1.0.00";
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final boolean isValid(Scene scene, Scene scene2) {
        return false;
    }

    @Override // com.samsung.android.lib.episode.EpisodeProvider
    public final List setValues(SourceInfo sourceInfo, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Scene scene = (Scene) it.next();
            Iterator it2 = this.f10007a.iterator();
            while (it2.hasNext()) {
                SceneResult.Builder builderMo5470c = ((BackupNRestoreManager) it2.next()).mo5470c(getContext(), scene);
                if (builderMo5470c != null) {
                    SceneResult sceneResultBuild = builderMo5470c.build();
                    if (sceneResultBuild == null) {
                        break;
                    }
                    arrayList.add(sceneResultBuild);
                    break;
                }
            }
        }
        return arrayList;
    }
}
