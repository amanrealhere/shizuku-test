package com.samsung.android.app.smartcapture.toolbar.model;

import android.content.SharedPreferences;
import android.graphics.Color;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.pen.SpenPenInfo;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import com.samsung.android.spen.pen.setting.SpenSettingPenUtil;
import java.util.ArrayList;
import java.util.List;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class SettingPenInfoData {

    /* JADX INFO: renamed from: a */
    public final ArrayList f17695a;

    /* JADX INFO: renamed from: b */
    public int f17696b;

    /* JADX INFO: renamed from: c */
    public final SharedPreferences f17697c;

    /* JADX WARN: Code duplicated, block: B:102:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e3 A[EDGE_INSN: B:133:0x01e3->B:48:0x01e3 BREAK  A[LOOP:1: B:38:0x0198->B:47:0x01da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x03ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x012f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0148  */
    /* JADX WARN: Code duplicated, block: B:26:0x0161  */
    /* JADX WARN: Code duplicated, block: B:27:0x0165  */
    /* JADX WARN: Code duplicated, block: B:29:0x016f  */
    /* JADX WARN: Code duplicated, block: B:40:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0380  */
    /* JADX WARN: Code duplicated, block: B:87:0x038b  */
    /* JADX WARN: Code duplicated, block: B:89:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x0498  */
    /* JADX WARN: Code duplicated, block: B:95:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x0530  */
    /* JADX WARN: Code duplicated, block: B:99:0x05a4  */
    public SettingPenInfoData(SpenPenManager spenPenManager, SharedPreferences sharedPreferences) {
        int[] iArr;
        float[] fArr;
        boolean z9;
        String[] strArr;
        String string;
        String[] strArrSplit;
        int i11;
        int i12;
        String[] strArrSplit2;
        SpenSettingUIPenInfo spenSettingUIPenInfo;
        ArrayList arrayList;
        int i13;
        SpenSettingUIPenInfo spenSettingUIPenInfo2;
        SpenSettingUIPenInfo spenSettingUIPenInfo3;
        boolean z11;
        SpenSettingUIPenInfo spenSettingUIPenInfo4;
        String str;
        int i14;
        SpenSettingUIPenInfo spenSettingUIPenInfo5;
        SpenSettingUIPenInfo spenSettingUIPenInfo6;
        this.f17696b = 0;
        this.f17697c = sharedPreferences;
        String string2 = sharedPreferences.getString("KEY_SETTING_PEN_INFO", "");
        boolean zIsEmpty = string2.isEmpty();
        int[] iArr2 = SettingViewDefaultInfo.f17705h;
        float[] fArr2 = SettingViewDefaultInfo.f17704g;
        String[] strArr2 = SettingViewDefaultInfo.f17703f;
        String[] strArr3 = SettingViewDefaultInfo.f17698a;
        int i15 = 6;
        if (zIsEmpty) {
            iArr = iArr2;
            fArr = fArr2;
            z9 = true;
            int i16 = sharedPreferences.getInt("current_spen_draw_data_PEN_NAME", -1);
            int i17 = sharedPreferences.getInt("current_spen_draw_data_PEN_COLOR", -1);
            int i18 = sharedPreferences.getInt("current_spen_draw_data_PEN_SIZE_LEVEL", -1);
            strArr = strArr3;
            if (i16 < 0 || i16 >= 6 || i18 < 0 || i18 >= 6) {
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Load old data pen : ", " colorIndex : ", " size : ", i16, i17);
                sbM8502s.append(i18);
                Log.m6501a("SettingPenInfoData", sbM8502s.toString());
                string = this.f17697c.getString("KEY_SETTING_PEN_INFO", "");
                if (string.isEmpty()) {
                    arrayList = new ArrayList();
                    i13 = 0;
                    while (i13 < 6) {
                        spenSettingUIPenInfo3 = new SpenSettingUIPenInfo();
                        spenSettingUIPenInfo3.setColor(SettingViewDefaultInfo.f17706i[i13]);
                        spenSettingUIPenInfo3.setCurvable(z9);
                        spenSettingUIPenInfo3.setName(strArr[i13]);
                        spenSettingUIPenInfo3.setSize(fArr[i13]);
                        spenSettingUIPenInfo3.setSizeLevel(iArr[i13]);
                        float[] hsv = spenSettingUIPenInfo3.getHsv();
                        float[][] fArr3 = SettingViewDefaultInfo.f17707j;
                        hsv[0] = fArr3[i13][0];
                        spenSettingUIPenInfo3.getHsv()[1] = fArr3[i13][1];
                        spenSettingUIPenInfo3.getHsv()[2] = fArr3[i13][2];
                        spenSettingUIPenInfo3.setFixedWidth(false);
                        if ((spenSettingUIPenInfo3.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo3.getHsv())) {
                            Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                            Color.colorToHSV(spenSettingUIPenInfo3.getColor(), spenSettingUIPenInfo3.getHsv());
                        }
                        spenSettingUIPenInfo3.setColorUIInfo(SettingViewDefaultInfo.f17708k[i13]);
                        spenSettingUIPenInfo3.setParticleSize(SettingViewDefaultInfo.f17709l[i13]);
                        Log.m6504d("SettingPenInfoData", "DefaultPenData name: " + spenSettingUIPenInfo3.getName() + ":" + spenSettingUIPenInfo3.getColor() + ":" + spenSettingUIPenInfo3.getSize() + ":" + spenSettingUIPenInfo3.getSizeLevel() + ":" + spenSettingUIPenInfo3.getParticleSize());
                        arrayList.add(spenSettingUIPenInfo3);
                        i13++;
                        z9 = true;
                    }
                    spenSettingUIPenInfo2 = new SpenSettingUIPenInfo();
                    spenSettingUIPenInfo2.setColor(SettingViewDefaultInfo.f17712o[0]);
                    spenSettingUIPenInfo2.setCurvable(true);
                    spenSettingUIPenInfo2.setName(strArr2[0]);
                    spenSettingUIPenInfo2.setSize(SettingViewDefaultInfo.f17710m[0]);
                    spenSettingUIPenInfo2.setSizeLevel(SettingViewDefaultInfo.f17711n[0]);
                    float[] hsv2 = spenSettingUIPenInfo2.getHsv();
                    float[][] fArr4 = SettingViewDefaultInfo.f17714q;
                    hsv2[0] = fArr4[0][0];
                    spenSettingUIPenInfo2.getHsv()[1] = fArr4[0][1];
                    spenSettingUIPenInfo2.getHsv()[2] = fArr4[0][2];
                    if ((spenSettingUIPenInfo2.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo2.getHsv())) {
                        Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                        Color.colorToHSV(spenSettingUIPenInfo2.getColor(), spenSettingUIPenInfo2.getHsv());
                    }
                    spenSettingUIPenInfo2.setColorUIInfo(SettingViewDefaultInfo.f17715r[0]);
                    spenSettingUIPenInfo2.setParticleSize(SettingViewDefaultInfo.f17713p[0]);
                    Log.m6504d("SettingPenInfoData", "DefaultPenData name: " + spenSettingUIPenInfo2.getName() + ":" + spenSettingUIPenInfo2.getColor() + ":" + spenSettingUIPenInfo2.getSize() + ":" + spenSettingUIPenInfo2.getSizeLevel() + ":" + spenSettingUIPenInfo2.getParticleSize());
                    arrayList.add(spenSettingUIPenInfo2);
                    this.f17695a = arrayList;
                } else {
                    strArrSplit = string.split(";");
                    String[] strArrSplit3 = strArrSplit[0].split(":");
                    i11 = Integer.parseInt(strArrSplit3[0]);
                    this.f17696b = Integer.parseInt(strArrSplit3[1]);
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "penCount = ", " ,  SelectedPenIndex = ");
                    sbM19444j.append(this.f17696b);
                    Log.m6504d("SettingPenInfoData", sbM19444j.toString());
                    this.f17695a = new ArrayList();
                    for (i12 = 1; i12 <= i11; i12++) {
                        strArrSplit2 = strArrSplit[i12].split(":");
                        spenSettingUIPenInfo = new SpenSettingUIPenInfo();
                        spenSettingUIPenInfo.setColor(Integer.parseInt(strArrSplit2[0]));
                        spenSettingUIPenInfo.setCurvable(Boolean.parseBoolean(strArrSplit2[1]));
                        spenSettingUIPenInfo.setName(strArrSplit2[2]);
                        spenSettingUIPenInfo.setSize(Float.parseFloat(strArrSplit2[3]));
                        spenSettingUIPenInfo.setSizeLevel(Integer.parseInt(strArrSplit2[4]));
                        spenSettingUIPenInfo.getHsv()[0] = Float.parseFloat(strArrSplit2[5]);
                        spenSettingUIPenInfo.getHsv()[1] = Float.parseFloat(strArrSplit2[6]);
                        spenSettingUIPenInfo.getHsv()[2] = Float.parseFloat(strArrSplit2[7]);
                        if ((spenSettingUIPenInfo.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo.getHsv())) {
                            Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                            Color.colorToHSV(spenSettingUIPenInfo.getColor(), spenSettingUIPenInfo.getHsv());
                        }
                        spenSettingUIPenInfo.setColorUIInfo(Integer.parseInt(strArrSplit2[8]));
                        spenSettingUIPenInfo.setParticleSize(Float.parseFloat(strArrSplit2[9]));
                        if (strArrSplit2.length > 10) {
                            spenSettingUIPenInfo.setFixedWidth(Boolean.parseBoolean(strArrSplit2[10]));
                        }
                        this.f17695a.add(spenSettingUIPenInfo);
                        Log.m6504d("SettingPenInfoData", "Pendata name: " + spenSettingUIPenInfo.getName() + ":" + spenSettingUIPenInfo.getColor() + ":" + spenSettingUIPenInfo.getSize() + ":" + spenSettingUIPenInfo.getSizeLevel() + ":" + spenSettingUIPenInfo.getParticleSize());
                    }
                }
            } else {
                SpenSettingUIPenInfo spenSettingUIPenInfo7 = new SpenSettingUIPenInfo();
                spenSettingUIPenInfo7.setName(strArr[i16]);
                spenSettingUIPenInfo7.setSize(fArr[i18]);
                spenSettingUIPenInfo7.setSizeLevel(iArr[i18]);
                spenSettingUIPenInfo7.setColor(sharedPreferences.getInt("current_spen_draw_data_PEN_COLOR_PICKER", 0));
                spenSettingUIPenInfo7.setColorUIInfo(sharedPreferences.getInt("current_spen_draw_data_PEN_COLOR_UI_INFO", 0));
                spenSettingUIPenInfo7.getHsv()[0] = sharedPreferences.getFloat("current_spen_draw_data_PEN_COLOR_HUE", -1.0f);
                spenSettingUIPenInfo7.getHsv()[1] = sharedPreferences.getFloat("current_spen_draw_data_PEN_COLOR_SATURATION", 0.0f);
                spenSettingUIPenInfo7.getHsv()[2] = sharedPreferences.getFloat("current_spen_draw_data_PEN_COLOR_VALUE", 0.0f);
                int color = spenSettingUIPenInfo7.getColor() | (-16777216);
                if (color != Color.HSVToColor(spenSettingUIPenInfo7.getHsv())) {
                    Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                    Color.colorToHSV(spenSettingUIPenInfo7.getColor(), spenSettingUIPenInfo7.getHsv());
                }
                StringBuilder sbM8502s2 = AbstractC2834b.m8502s("Load old data pen : ", " colorIndex : ", " size : ", i16, i17);
                sbM8502s2.append(i18);
                sbM8502s2.append(" color : ");
                sbM8502s2.append(color);
                Log.m6504d("SettingPenInfoData", sbM8502s2.toString());
                SpenSettingPenUtil.checkPenColor(spenSettingUIPenInfo7);
                ArrayList arrayList2 = new ArrayList();
                this.f17695a = arrayList2;
                arrayList2.add(spenSettingUIPenInfo7);
            }
        } else {
            String[] strArrSplit4 = string2.split(";");
            String[] strArrSplit5 = strArrSplit4[0].split(":");
            z9 = true;
            int i19 = Integer.parseInt(strArrSplit5[0]);
            this.f17696b = Integer.parseInt(strArrSplit5[1]);
            iArr = iArr2;
            SpenSettingUIPenInfo[] spenSettingUIPenInfoArr = new SpenSettingUIPenInfo[7];
            boolean z12 = false;
            boolean z13 = false;
            int i21 = 1;
            while (true) {
                if (i21 <= i19) {
                    boolean z14 = z12;
                    int i22 = i21;
                    String[] strArrSplit6 = strArrSplit4[i21].split(":");
                    SpenSettingUIPenInfo[] spenSettingUIPenInfoArr2 = spenSettingUIPenInfoArr;
                    int i23 = Integer.parseInt(strArrSplit6[0]);
                    StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(i19, "penCount = ", " ,  data.length = ");
                    fArr = fArr2;
                    sbM19444j2.append(strArrSplit6.length);
                    Log.m6504d("SettingPenInfoData", sbM19444j2.toString());
                    if (strArrSplit6.length == 10) {
                        try {
                            Float.parseFloat(strArrSplit6[3]);
                            while (true) {
                                str = string2;
                                if (i14 < i15) {
                                    break;
                                }
                                spenSettingUIPenInfo6 = spenSettingUIPenInfo4;
                                if (spenSettingUIPenInfo4.getName().equals(strArr3[i14])) {
                                    spenSettingUIPenInfoArr2[i14] = spenSettingUIPenInfo6;
                                    StringBuilder sbM19444j3 = AbstractC10177l0.m19444j(i14, "Pendata index: ", " name: ");
                                    sbM19444j3.append(spenSettingUIPenInfo6.getName());
                                    sbM19444j3.append(": ");
                                    sbM19444j3.append(this.f17696b);
                                    Log.m6504d("SettingPenInfoData", sbM19444j3.toString());
                                    if (z13 && i22 - 1 == this.f17696b) {
                                        this.f17696b = i14;
                                        z13 = true;
                                    }
                                }
                                i14++;
                                string2 = str;
                                spenSettingUIPenInfo4 = spenSettingUIPenInfo6;
                                i15 = 6;
                            }
                        } catch (Exception e2) {
                            Log.m6503c("SettingPenInfoData", "Old data ", e2);
                            z14 = true;
                        }
                        strArr = z14 ? strArr : strArr3;
                        z11 = z14;
                        spenSettingUIPenInfo4 = new SpenSettingUIPenInfo();
                        spenSettingUIPenInfo4.setColor(Integer.parseInt(strArrSplit6[1]));
                        spenSettingUIPenInfo4.setCurvable(Boolean.parseBoolean(strArrSplit6[2]));
                        spenSettingUIPenInfo4.setName(strArrSplit6[3]);
                        spenSettingUIPenInfo4.setSize(Float.parseFloat(strArrSplit6[4]));
                        spenSettingUIPenInfo4.setSizeLevel(Integer.parseInt(strArrSplit6[5]));
                        spenSettingUIPenInfo4.getHsv()[0] = Float.parseFloat(strArrSplit6[i15]);
                        spenSettingUIPenInfo4.getHsv()[1] = Float.parseFloat(strArrSplit6[7]);
                        spenSettingUIPenInfo4.getHsv()[2] = Float.parseFloat(strArrSplit6[8]);
                        if ((spenSettingUIPenInfo4.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo4.getHsv())) {
                            Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                            Color.colorToHSV(spenSettingUIPenInfo4.getColor(), spenSettingUIPenInfo4.getHsv());
                        }
                        spenSettingUIPenInfo4.setColorUIInfo(Integer.parseInt(strArrSplit6[9]));
                        if (!z11) {
                            spenSettingUIPenInfo4.setParticleSize(Float.parseFloat(strArrSplit6[10]));
                        }
                        if (spenSettingUIPenInfo4.getName().equals("com.samsung.android.sdk.pen.pen.preload.InkPen")) {
                            spenSettingUIPenInfo4.setName("com.samsung.android.sdk.pen.pen.preload.InkPen2");
                        } else {
                            str = spenSettingUIPenInfo4.getName().equals("com.samsung.android.sdk.pen.pen.preload.InkPen2") ? string2 : str;
                            i21 = i22 + 1;
                            string2 = str;
                            spenSettingUIPenInfoArr = spenSettingUIPenInfoArr2;
                            fArr2 = fArr;
                            z12 = z11;
                            i15 = 6;
                        }
                        if (spenSettingUIPenInfo4.getName().contains("com.samsung.android.sdk.pen.pen.preload.Marker") && !string2.contains("Marker4") && spenSettingUIPenInfo4.getName().equals("com.samsung.android.sdk.pen.pen.preload.Marker")) {
                            spenSettingUIPenInfo4.setName("com.samsung.android.sdk.pen.pen.preload.Marker4");
                        }
                        i14 = 0;
                        spenSettingUIPenInfo5 = spenSettingUIPenInfo4;
                        while (i14 < 7) {
                            if (spenSettingUIPenInfo5.getName().equals(strArr2[0])) {
                                spenSettingUIPenInfoArr2[i14] = spenSettingUIPenInfo5;
                                if (i22 - 1 == this.f17696b) {
                                    this.f17696b = i14;
                                }
                                StringBuilder sbM19444j4 = AbstractC10177l0.m19444j(i14, "Pendata highlighterIndex: ", " name: ");
                                sbM19444j4.append(spenSettingUIPenInfo5.getName());
                                sbM19444j4.append(":");
                                sbM19444j4.append(spenSettingUIPenInfo5.getColor());
                                sbM19444j4.append(" ");
                                sbM19444j4.append(this.f17696b);
                                Log.m6504d("SettingPenInfoData", sbM19444j4.toString());
                            }
                            i14++;
                        }
                        StringBuilder sbM19444j5 = AbstractC10177l0.m19444j(i23, "Pendata itemCount: ", " name: ");
                        sbM19444j5.append(spenSettingUIPenInfo5.getName());
                        sbM19444j5.append(":");
                        sbM19444j5.append(spenSettingUIPenInfo5.getColor());
                        sbM19444j5.append(":");
                        sbM19444j5.append(spenSettingUIPenInfo5.getSize());
                        sbM19444j5.append(":");
                        sbM19444j5.append(spenSettingUIPenInfo5.isCurvable());
                        sbM19444j5.append(":");
                        sbM19444j5.append(spenSettingUIPenInfo5.getSizeLevel());
                        sbM19444j5.append(":");
                        sbM19444j5.append(spenSettingUIPenInfo5.getParticleSize());
                        Log.m6504d("SettingPenInfoData", sbM19444j5.toString());
                        i21 = i22 + 1;
                        string2 = str;
                        spenSettingUIPenInfoArr = spenSettingUIPenInfoArr2;
                        fArr2 = fArr;
                        z12 = z11;
                        i15 = 6;
                    } else {
                        if (strArrSplit6.length != 11) {
                            Log.m6504d("SettingPenInfoData", "penCount = " + i19 + " ,  itemCount = " + i23);
                        }
                        z11 = z14;
                        spenSettingUIPenInfo4 = new SpenSettingUIPenInfo();
                        spenSettingUIPenInfo4.setColor(Integer.parseInt(strArrSplit6[1]));
                        spenSettingUIPenInfo4.setCurvable(Boolean.parseBoolean(strArrSplit6[2]));
                        spenSettingUIPenInfo4.setName(strArrSplit6[3]);
                        spenSettingUIPenInfo4.setSize(Float.parseFloat(strArrSplit6[4]));
                        spenSettingUIPenInfo4.setSizeLevel(Integer.parseInt(strArrSplit6[5]));
                        spenSettingUIPenInfo4.getHsv()[0] = Float.parseFloat(strArrSplit6[i15]);
                        spenSettingUIPenInfo4.getHsv()[1] = Float.parseFloat(strArrSplit6[7]);
                        spenSettingUIPenInfo4.getHsv()[2] = Float.parseFloat(strArrSplit6[8]);
                        if ((spenSettingUIPenInfo4.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo4.getHsv())) {
                            Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                            Color.colorToHSV(spenSettingUIPenInfo4.getColor(), spenSettingUIPenInfo4.getHsv());
                        }
                        spenSettingUIPenInfo4.setColorUIInfo(Integer.parseInt(strArrSplit6[9]));
                        if (!z11) {
                            spenSettingUIPenInfo4.setParticleSize(Float.parseFloat(strArrSplit6[10]));
                        }
                        if (spenSettingUIPenInfo4.getName().equals("com.samsung.android.sdk.pen.pen.preload.InkPen")) {
                            spenSettingUIPenInfo4.setName("com.samsung.android.sdk.pen.pen.preload.InkPen2");
                        } else {
                            if (spenSettingUIPenInfo4.getName().equals("com.samsung.android.sdk.pen.pen.preload.InkPen2")) {
                            }
                            i21 = i22 + 1;
                            string2 = str;
                            spenSettingUIPenInfoArr = spenSettingUIPenInfoArr2;
                            fArr2 = fArr;
                            z12 = z11;
                            i15 = 6;
                        }
                        if (spenSettingUIPenInfo4.getName().contains("com.samsung.android.sdk.pen.pen.preload.Marker")) {
                            spenSettingUIPenInfo4.setName("com.samsung.android.sdk.pen.pen.preload.Marker4");
                        }
                        i14 = 0;
                        while (true) {
                            str = string2;
                            if (i14 < i15) {
                                break;
                                break;
                            }
                            spenSettingUIPenInfo6 = spenSettingUIPenInfo4;
                            if (spenSettingUIPenInfo4.getName().equals(strArr3[i14])) {
                                spenSettingUIPenInfoArr2[i14] = spenSettingUIPenInfo6;
                                StringBuilder sbM19444j6 = AbstractC10177l0.m19444j(i14, "Pendata index: ", " name: ");
                                sbM19444j6.append(spenSettingUIPenInfo6.getName());
                                sbM19444j6.append(": ");
                                sbM19444j6.append(this.f17696b);
                                Log.m6504d("SettingPenInfoData", sbM19444j6.toString());
                                if (z13) {
                                }
                            }
                            i14++;
                            string2 = str;
                            spenSettingUIPenInfo4 = spenSettingUIPenInfo6;
                            i15 = 6;
                        }
                        spenSettingUIPenInfo5 = spenSettingUIPenInfo4;
                        while (i14 < 7) {
                            if (spenSettingUIPenInfo5.getName().equals(strArr2[0])) {
                                spenSettingUIPenInfoArr2[i14] = spenSettingUIPenInfo5;
                                if (i22 - 1 == this.f17696b) {
                                    this.f17696b = i14;
                                }
                                StringBuilder sbM19444j7 = AbstractC10177l0.m19444j(i14, "Pendata highlighterIndex: ", " name: ");
                                sbM19444j7.append(spenSettingUIPenInfo5.getName());
                                sbM19444j7.append(":");
                                sbM19444j7.append(spenSettingUIPenInfo5.getColor());
                                sbM19444j7.append(" ");
                                sbM19444j7.append(this.f17696b);
                                Log.m6504d("SettingPenInfoData", sbM19444j7.toString());
                            }
                            i14++;
                        }
                        StringBuilder sbM19444j8 = AbstractC10177l0.m19444j(i23, "Pendata itemCount: ", " name: ");
                        sbM19444j8.append(spenSettingUIPenInfo5.getName());
                        sbM19444j8.append(":");
                        sbM19444j8.append(spenSettingUIPenInfo5.getColor());
                        sbM19444j8.append(":");
                        sbM19444j8.append(spenSettingUIPenInfo5.getSize());
                        sbM19444j8.append(":");
                        sbM19444j8.append(spenSettingUIPenInfo5.isCurvable());
                        sbM19444j8.append(":");
                        sbM19444j8.append(spenSettingUIPenInfo5.getSizeLevel());
                        sbM19444j8.append(":");
                        sbM19444j8.append(spenSettingUIPenInfo5.getParticleSize());
                        Log.m6504d("SettingPenInfoData", sbM19444j8.toString());
                        i21 = i22 + 1;
                        string2 = str;
                        spenSettingUIPenInfoArr = spenSettingUIPenInfoArr2;
                        fArr2 = fArr;
                        z12 = z11;
                        i15 = 6;
                    }
                    string = this.f17697c.getString("KEY_SETTING_PEN_INFO", "");
                    if (string.isEmpty()) {
                        arrayList = new ArrayList();
                        i13 = 0;
                        while (i13 < 6) {
                            spenSettingUIPenInfo3 = new SpenSettingUIPenInfo();
                            spenSettingUIPenInfo3.setColor(SettingViewDefaultInfo.f17706i[i13]);
                            spenSettingUIPenInfo3.setCurvable(z9);
                            spenSettingUIPenInfo3.setName(strArr[i13]);
                            spenSettingUIPenInfo3.setSize(fArr[i13]);
                            spenSettingUIPenInfo3.setSizeLevel(iArr[i13]);
                            float[] hsv3 = spenSettingUIPenInfo3.getHsv();
                            float[][] fArr5 = SettingViewDefaultInfo.f17707j;
                            hsv3[0] = fArr5[i13][0];
                            spenSettingUIPenInfo3.getHsv()[1] = fArr5[i13][1];
                            spenSettingUIPenInfo3.getHsv()[2] = fArr5[i13][2];
                            spenSettingUIPenInfo3.setFixedWidth(false);
                            if ((spenSettingUIPenInfo3.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo3.getHsv())) {
                                Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                                Color.colorToHSV(spenSettingUIPenInfo3.getColor(), spenSettingUIPenInfo3.getHsv());
                            }
                            spenSettingUIPenInfo3.setColorUIInfo(SettingViewDefaultInfo.f17708k[i13]);
                            spenSettingUIPenInfo3.setParticleSize(SettingViewDefaultInfo.f17709l[i13]);
                            Log.m6504d("SettingPenInfoData", "DefaultPenData name: " + spenSettingUIPenInfo3.getName() + ":" + spenSettingUIPenInfo3.getColor() + ":" + spenSettingUIPenInfo3.getSize() + ":" + spenSettingUIPenInfo3.getSizeLevel() + ":" + spenSettingUIPenInfo3.getParticleSize());
                            arrayList.add(spenSettingUIPenInfo3);
                            i13++;
                            z9 = true;
                        }
                        spenSettingUIPenInfo2 = new SpenSettingUIPenInfo();
                        spenSettingUIPenInfo2.setColor(SettingViewDefaultInfo.f17712o[0]);
                        spenSettingUIPenInfo2.setCurvable(true);
                        spenSettingUIPenInfo2.setName(strArr2[0]);
                        spenSettingUIPenInfo2.setSize(SettingViewDefaultInfo.f17710m[0]);
                        spenSettingUIPenInfo2.setSizeLevel(SettingViewDefaultInfo.f17711n[0]);
                        float[] hsv4 = spenSettingUIPenInfo2.getHsv();
                        float[][] fArr6 = SettingViewDefaultInfo.f17714q;
                        hsv4[0] = fArr6[0][0];
                        spenSettingUIPenInfo2.getHsv()[1] = fArr6[0][1];
                        spenSettingUIPenInfo2.getHsv()[2] = fArr6[0][2];
                        if ((spenSettingUIPenInfo2.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo2.getHsv())) {
                            Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                            Color.colorToHSV(spenSettingUIPenInfo2.getColor(), spenSettingUIPenInfo2.getHsv());
                        }
                        spenSettingUIPenInfo2.setColorUIInfo(SettingViewDefaultInfo.f17715r[0]);
                        spenSettingUIPenInfo2.setParticleSize(SettingViewDefaultInfo.f17713p[0]);
                        Log.m6504d("SettingPenInfoData", "DefaultPenData name: " + spenSettingUIPenInfo2.getName() + ":" + spenSettingUIPenInfo2.getColor() + ":" + spenSettingUIPenInfo2.getSize() + ":" + spenSettingUIPenInfo2.getSizeLevel() + ":" + spenSettingUIPenInfo2.getParticleSize());
                        arrayList.add(spenSettingUIPenInfo2);
                        this.f17695a = arrayList;
                    } else {
                        strArrSplit = string.split(";");
                        String[] strArrSplit7 = strArrSplit[0].split(":");
                        i11 = Integer.parseInt(strArrSplit7[0]);
                        this.f17696b = Integer.parseInt(strArrSplit7[1]);
                        StringBuilder sbM19444j9 = AbstractC10177l0.m19444j(i11, "penCount = ", " ,  SelectedPenIndex = ");
                        sbM19444j9.append(this.f17696b);
                        Log.m6504d("SettingPenInfoData", sbM19444j9.toString());
                        this.f17695a = new ArrayList();
                        while (i12 <= i11) {
                            strArrSplit2 = strArrSplit[i12].split(":");
                            spenSettingUIPenInfo = new SpenSettingUIPenInfo();
                            spenSettingUIPenInfo.setColor(Integer.parseInt(strArrSplit2[0]));
                            spenSettingUIPenInfo.setCurvable(Boolean.parseBoolean(strArrSplit2[1]));
                            spenSettingUIPenInfo.setName(strArrSplit2[2]);
                            spenSettingUIPenInfo.setSize(Float.parseFloat(strArrSplit2[3]));
                            spenSettingUIPenInfo.setSizeLevel(Integer.parseInt(strArrSplit2[4]));
                            spenSettingUIPenInfo.getHsv()[0] = Float.parseFloat(strArrSplit2[5]);
                            spenSettingUIPenInfo.getHsv()[1] = Float.parseFloat(strArrSplit2[6]);
                            spenSettingUIPenInfo.getHsv()[2] = Float.parseFloat(strArrSplit2[7]);
                            if ((spenSettingUIPenInfo.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo.getHsv())) {
                                Log.m6504d("SettingPenInfoData", "Different with color and hsv");
                                Color.colorToHSV(spenSettingUIPenInfo.getColor(), spenSettingUIPenInfo.getHsv());
                            }
                            spenSettingUIPenInfo.setColorUIInfo(Integer.parseInt(strArrSplit2[8]));
                            spenSettingUIPenInfo.setParticleSize(Float.parseFloat(strArrSplit2[9]));
                            if (strArrSplit2.length > 10) {
                                spenSettingUIPenInfo.setFixedWidth(Boolean.parseBoolean(strArrSplit2[10]));
                            }
                            this.f17695a.add(spenSettingUIPenInfo);
                            Log.m6504d("SettingPenInfoData", "Pendata name: " + spenSettingUIPenInfo.getName() + ":" + spenSettingUIPenInfo.getColor() + ":" + spenSettingUIPenInfo.getSize() + ":" + spenSettingUIPenInfo.getSizeLevel() + ":" + spenSettingUIPenInfo.getParticleSize());
                        }
                    }
                } else {
                    SpenSettingUIPenInfo[] spenSettingUIPenInfoArr3 = spenSettingUIPenInfoArr;
                    this.f17695a = new ArrayList();
                    for (int i24 = 0; i24 < 7; i24++) {
                        SpenSettingUIPenInfo spenSettingUIPenInfo8 = spenSettingUIPenInfoArr3[i24];
                        if (spenSettingUIPenInfo8 != null) {
                            this.f17695a.add(spenSettingUIPenInfo8);
                        }
                    }
                    if (this.f17696b >= this.f17695a.size()) {
                        this.f17696b = 0;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        List<SpenPenInfo> penInfoList = spenPenManager.getPenInfoList() != null ? spenPenManager.getPenInfoList() : new ArrayList<>();
        if (penInfoList == null) {
            Log.m6502b("SettingPenInfoData", "Pen List is null!!");
        } else {
            int size = this.f17695a.size();
            String name = ((SpenSettingUIPenInfo) this.f17695a.get(this.f17696b)).getName();
            for (SpenPenInfo spenPenInfo : penInfoList) {
                for (int i25 = 0; i25 < size; i25++) {
                    SpenSettingUIPenInfo spenSettingUIPenInfo9 = (SpenSettingUIPenInfo) this.f17695a.get(i25);
                    if (spenSettingUIPenInfo9.getName().equals(spenPenInfo.getClassName())) {
                        arrayList3.add(spenSettingUIPenInfo9);
                        break;
                    }
                }
            }
            this.f17695a.clear();
            this.f17695a = arrayList3;
            int size2 = arrayList3.size();
            for (int i26 = 0; i26 < size2; i26++) {
                if (((SpenSettingUIPenInfo) this.f17695a.get(i26)).getName().equals(name)) {
                    this.f17696b = i26;
                    break;
                }
                this.f17696b = 0;
            }
        }
        m8319b();
    }

    /* JADX INFO: renamed from: a */
    public final SpenSettingUIPenInfo m8318a() {
        return (SpenSettingUIPenInfo) this.f17695a.get(this.f17696b);
    }

    /* JADX INFO: renamed from: b */
    public final void m8319b() {
        int size = this.f17695a.size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(size);
        sb2.append(":");
        String strM14169m = AbstractC6317a.m14169m(sb2, this.f17696b, ";");
        StringBuilder sb3 = new StringBuilder();
        for (SpenSettingUIPenInfo spenSettingUIPenInfo : this.f17695a) {
            sb3.append(spenSettingUIPenInfo.getColor());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.isCurvable());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getName());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getSize());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getSizeLevel());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getHsv()[0]);
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getHsv()[1]);
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getHsv()[2]);
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getColorUIInfo());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.getParticleSize());
            sb3.append(':');
            sb3.append(spenSettingUIPenInfo.isFixedWidth());
            sb3.append(":$;");
            if (((SpenSettingUIPenInfo) this.f17695a.get(this.f17696b)).getName().equals(spenSettingUIPenInfo.getName())) {
                Log.m6504d("SettingPenInfoData", "savePenData name:" + spenSettingUIPenInfo.getName() + ":" + spenSettingUIPenInfo.getSizeLevel() + ":" + spenSettingUIPenInfo.getColor() + " " + this.f17696b + " " + size);
            }
        }
        SharedPreferences.Editor editorEdit = this.f17697c.edit();
        editorEdit.putString("KEY_SETTING_PEN_INFO", strM14169m + ((Object) sb3));
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public final void m8320c(SpenSettingUIPenInfo spenSettingUIPenInfo) {
        int size = this.f17695a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((SpenSettingUIPenInfo) this.f17695a.get(i11)).getName().equals(spenSettingUIPenInfo.getName())) {
                this.f17696b = i11;
                this.f17695a.set(i11, new SpenSettingUIPenInfo(spenSettingUIPenInfo));
                return;
            }
        }
    }
}
