package com.samsung.android.app.smartcapture.screenwriter.widget;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView;
import com.samsung.android.app.smartcapture.toolbar.model.SettingColorPaletteData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingColorRecentData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingFavoritePenData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingPenInfoData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingViewDefaultInfo;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.SpenSettingRemoverInfo;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import com.samsung.android.spen.pen.setting.SpenPenLayoutInfo;
import com.samsung.android.spen.pen.setting.SpenSelfClosedListener;
import com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout;
import com.samsung.android.spen.pen.setting.SpenSettingPenLayout;
import com.samsung.android.spen.pen.setting.color.SpenColorPaletteProvider;
import com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener;
import com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup;
import com.samsung.android.spen.pen.setting.common.SpenColorSource;
import com.samsung.android.spen.pen.setting.common.SpenLayoutOrientation;
import com.samsung.android.spen.pen.setting.eyedropper.SpenEyedropperLayout;
import java.util.ArrayList;
import java.util.Collections;
import p175gk.C5138a;

/* JADX INFO: loaded from: classes.dex */
public class DrawSettingView {

    /* JADX INFO: renamed from: a */
    public final SpenWritingView f15662a;

    /* JADX INFO: renamed from: b */
    public final Context f15663b;

    /* JADX INFO: renamed from: c */
    public final RelativeLayout f15664c;

    /* JADX INFO: renamed from: d */
    public final int f15665d;

    /* JADX INFO: renamed from: e */
    public final SettingColorPaletteData f15666e;

    /* JADX INFO: renamed from: f */
    public final SettingPenInfoData f15667f;

    /* JADX INFO: renamed from: g */
    public final SettingColorRecentData f15668g;

    /* JADX INFO: renamed from: h */
    public final SettingFavoritePenData f15669h;

    /* JADX INFO: renamed from: i */
    public int f15670i = 1;

    /* JADX INFO: renamed from: j */
    public SpenSettingUIPenInfo f15671j;

    /* JADX INFO: renamed from: k */
    public final SpenSettingPenLayout f15672k;

    /* JADX INFO: renamed from: l */
    public final SpenSettingPenLayout f15673l;

    /* JADX INFO: renamed from: m */
    public final SpenSettingFavoritePenLayout f15674m;

    /* JADX INFO: renamed from: n */
    public SpenEyedropperLayout f15675n;

    /* JADX INFO: renamed from: o */
    public SpenColorSettingPopup f15676o;

    /* JADX INFO: renamed from: p */
    public SpenColorPickerPopup f15677p;

    /* JADX INFO: renamed from: q */
    public Bitmap f15678q;

    /* JADX INFO: renamed from: r */
    public SpenSettingPenLayout f15679r;

    /* JADX INFO: renamed from: s */
    public SpenSettingUIPenInfo f15680s;

    /* JADX INFO: renamed from: t */
    public boolean f15681t;

    /* JADX INFO: renamed from: u */
    public boolean f15682u;

    /* JADX INFO: renamed from: v */
    public int f15683v;

    /* JADX INFO: renamed from: w */
    public int f15684w;

    /* JADX INFO: renamed from: x */
    public ToolbarController f15685x;

    /* JADX INFO: renamed from: y */
    public ArrayList f15686y;

    public DrawSettingView(View view, SpenWritingView spenWritingView) {
        final int i11 = 1;
        SettingFavoritePenData.FavoritePenInfoChangeListener favoritePenInfoChangeListener = new SettingFavoritePenData.FavoritePenInfoChangeListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.1
            @Override // com.samsung.android.app.smartcapture.toolbar.model.SettingFavoritePenData.FavoritePenInfoChangeListener
            /* JADX INFO: renamed from: a */
            public final void mo7608a(ArrayList arrayList) {
                Log.m6501a("DrawSettingView", "onFavoritePenInfoChanged : " + arrayList.size());
                SpenSettingFavoritePenLayout spenSettingFavoritePenLayout = DrawSettingView.this.f15674m;
                if (spenSettingFavoritePenLayout != null) {
                    spenSettingFavoritePenLayout.setFavoriteList(arrayList);
                }
            }
        };
        final int i12 = 0;
        this.f15682u = false;
        Log.m6504d("DrawSettingView", "DrawSettingView constructor: layout dimensions - width=" + view.getWidth() + ", height=" + view.getHeight());
        Context context = view.getContext();
        this.f15663b = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("drawingSettingView", 0);
        if (!(view instanceof RelativeLayout)) {
            throw new ClassCastException();
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        this.f15664c = relativeLayout;
        this.f15662a = spenWritingView;
        SpenSettingRemoverInfo removerSettingInfo = spenWritingView.getRemoverSettingInfo();
        if (removerSettingInfo != null) {
            removerSettingInfo.setType(1);
            spenWritingView.setRemoverSettingInfo(removerSettingInfo);
        }
        this.f15665d = context.getResources().getDimensionPixelSize(R.dimen.toolbar_settings_spoid_height);
        SpenPenManager spenPenManager = new SpenPenManager(context);
        this.f15666e = new SettingColorPaletteData(sharedPreferences);
        SettingPenInfoData settingPenInfoData = new SettingPenInfoData(spenPenManager, sharedPreferences);
        this.f15667f = settingPenInfoData;
        this.f15668g = new SettingColorRecentData(sharedPreferences);
        SettingFavoritePenData settingFavoritePenData = new SettingFavoritePenData(sharedPreferences);
        this.f15669h = settingFavoritePenData;
        Log.m6504d("DrawSettingView", "initPenLayout() called - mPenParent dimensions: width=" + relativeLayout.getWidth() + ", height=" + relativeLayout.getHeight());
        SpenSettingPenLayout spenSettingPenLayoutM7595e = m7595e();
        this.f15672k = spenSettingPenLayoutM7595e;
        ArrayList arrayList = settingPenInfoData.f17695a;
        spenSettingPenLayoutM7595e.setPenInfoList(arrayList);
        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a = settingPenInfoData.m8318a();
        this.f15672k.setInfo(spenSettingUIPenInfoM8318a);
        m7600j(spenSettingUIPenInfoM8318a.getName());
        m7603m(spenSettingUIPenInfoM8318a.getColor());
        spenWritingView.setPenSettingInfo(spenSettingUIPenInfoM8318a);
        spenWritingView.onWindowFocusChanged(true);
        final SpenSettingPenLayout spenSettingPenLayout = this.f15672k;
        spenSettingPenLayout.setPaletteActionButtonListener(new SpenPaletteActionButtonListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.3
            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onColorSettingButtonClick() {
                DrawSettingView.this.m7605o(spenSettingPenLayout);
            }

            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onEyedropperButtonClick() {
                DrawSettingView.this.m7606p(spenSettingPenLayout);
            }

            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onPickerButtonClick() {
                final DrawSettingView drawSettingView = DrawSettingView.this;
                final SpenSettingPenLayout spenSettingPenLayout2 = spenSettingPenLayout;
                drawSettingView.f15679r = spenSettingPenLayout2;
                final boolean z9 = spenSettingPenLayout2 == drawSettingView.f15673l;
                SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = z9 ? drawSettingView.f15680s : drawSettingView.f15667f.m8318a();
                SpenColorPickerPopup spenColorPickerPopup = new SpenColorPickerPopup(drawSettingView.f15663b, 2, spenSettingUIPenInfoM8318a2 != null ? spenSettingUIPenInfoM8318a2.getHsv() : new float[]{0.0f, 0.0f, 0.0f}, true);
                drawSettingView.f15677p = spenColorPickerPopup;
                spenColorPickerPopup.setColorPickerChangeListener(new SpenColorPickerPopup.ColorPickerChangedListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.4
                    @Override // com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup.ColorPickerChangedListener
                    public final void onColorChanged(int i13, float[] fArr) {
                        spenSettingPenLayout2.setCurrentColor(SpenColorSource.PICKER, fArr);
                        DrawSettingView drawSettingView2 = DrawSettingView.this;
                        drawSettingView2.f15677p = null;
                        if (z9) {
                            return;
                        }
                        drawSettingView2.f15672k.setVisibility(8);
                    }

                    @Override // com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup.ColorPickerChangedListener
                    public final void onViewModeChanged(int i13) {
                    }
                });
                drawSettingView.f15677p.setColorPickerEyedropperButtonListener(new C2115b(4, drawSettingView, spenSettingPenLayout2));
                drawSettingView.f15677p.show();
            }
        });
        this.f15672k.setSelfClosedListener(new SpenSelfClosedListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.7
            @Override // com.samsung.android.spen.pen.setting.SpenSelfClosedListener
            public final void onSelfClosed() {
                DrawSettingView.this.m7592b();
            }
        });
        final int i13 = 4;
        this.f15672k.setRecentColorChangedListener(new C5138a(this, i13));
        this.f15672k.setPenInfoChangedListener(new C5138a(this, 5));
        final int i14 = 2;
        this.f15672k.setFavoriteButton(new View.OnClickListener(this) { // from class: gk.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DrawSettingView f24081b;

            {
                this.f24081b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i15 = i14;
                DrawSettingView drawSettingView = this.f24081b;
                switch (i15) {
                    case 0:
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 1:
                        drawSettingView.m7591a(drawSettingView.f15680s);
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 2:
                        SettingFavoritePenData settingFavoritePenData2 = drawSettingView.f15669h;
                        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = drawSettingView.f15667f.m8318a();
                        if (spenSettingUIPenInfoM8318a2 == null) {
                            Log.m6501a("DrawSettingView", "penInfo is null");
                        } else if (settingFavoritePenData2.m8316a(spenSettingUIPenInfoM8318a2)) {
                            int size = settingFavoritePenData2.f17692a.size();
                            for (int i16 = 0; i16 < size; i16++) {
                                if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) settingFavoritePenData2.f17692a.get(i16), spenSettingUIPenInfoM8318a2)) {
                                    settingFavoritePenData2.f17692a.remove(i16);
                                    settingFavoritePenData2.m8317b();
                                    drawSettingView.f15672k.setFavoriteButtonChecked(false);
                                }
                                break;
                            }
                            Log.m6502b("SettingFavoritePenData", "removeFavoriteInfo : There is no SpenSettingUIPenInfo data in FavoritePenInfoList!!");
                            drawSettingView.f15672k.setFavoriteButtonChecked(false);
                        } else {
                            drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.m7591a(spenSettingUIPenInfoM8318a2));
                            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3656");
                        }
                        break;
                    case 3:
                        drawSettingView.f15674m.setVisibility(8);
                        drawSettingView.f15672k.setVisibility(0);
                        drawSettingView.f15672k.setPalette(drawSettingView.f15666e.f17688a);
                        break;
                    default:
                        drawSettingView.f15674m.setVisibility(0);
                        drawSettingView.f15672k.setVisibility(8);
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3655");
                        break;
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        relativeLayout.addView(this.f15672k, layoutParams);
        SpenSettingFavoritePenLayout spenSettingFavoritePenLayout = new SpenSettingFavoritePenLayout(context, 1, 9);
        this.f15674m = spenSettingFavoritePenLayout;
        spenSettingFavoritePenLayout.setFavoriteList(settingFavoritePenData.f17692a);
        settingFavoritePenData.f17693b.add(favoritePenInfoChangeListener);
        this.f15674m.setOnFavoriteDataChangedListener(new C5138a(this, 6));
        this.f15674m.setOnButtonClickListener(new SpenSettingFavoritePenLayout.OnButtonClickListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.2
            @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnButtonClickListener
            public final void onAddButtonClick() {
                DrawSettingView drawSettingView = DrawSettingView.this;
                if (drawSettingView.f15669h.f17692a.size() >= 9) {
                    Context context2 = drawSettingView.f15663b;
                    Toast.makeText(context2, context2.getResources().getString(R.string.toolbar_list_full_favorite_pen), 0).show();
                } else {
                    drawSettingView.f15672k.setVisibility(8);
                    drawSettingView.f15674m.setVisibility(8);
                    drawSettingView.f15673l.setVisibility(0);
                }
            }

            @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnButtonClickListener
            public final void onCloseButtonClick() {
                DrawSettingView.this.f15674m.setVisibility(8);
            }

            @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnButtonClickListener
            public final void onDeleteButtonClick() {
            }

            @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnButtonClickListener
            public final void onEditCancelButtonClick() {
            }

            @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnButtonClickListener
            public final void onEditDoneButtonClick() {
            }
        });
        this.f15674m.setOnViewItemClickListener(new C5138a(this, 7));
        final int i15 = 3;
        this.f15674m.setPenSettingButton(new View.OnClickListener(this) { // from class: gk.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DrawSettingView f24081b;

            {
                this.f24081b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = i15;
                DrawSettingView drawSettingView = this.f24081b;
                switch (i16) {
                    case 0:
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 1:
                        drawSettingView.m7591a(drawSettingView.f15680s);
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 2:
                        SettingFavoritePenData settingFavoritePenData2 = drawSettingView.f15669h;
                        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = drawSettingView.f15667f.m8318a();
                        if (spenSettingUIPenInfoM8318a2 == null) {
                            Log.m6501a("DrawSettingView", "penInfo is null");
                        } else if (settingFavoritePenData2.m8316a(spenSettingUIPenInfoM8318a2)) {
                            int size = settingFavoritePenData2.f17692a.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) settingFavoritePenData2.f17692a.get(i17), spenSettingUIPenInfoM8318a2)) {
                                    settingFavoritePenData2.f17692a.remove(i17);
                                    settingFavoritePenData2.m8317b();
                                    drawSettingView.f15672k.setFavoriteButtonChecked(false);
                                }
                                break;
                            }
                            Log.m6502b("SettingFavoritePenData", "removeFavoriteInfo : There is no SpenSettingUIPenInfo data in FavoritePenInfoList!!");
                            drawSettingView.f15672k.setFavoriteButtonChecked(false);
                        } else {
                            drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.m7591a(spenSettingUIPenInfoM8318a2));
                            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3656");
                        }
                        break;
                    case 3:
                        drawSettingView.f15674m.setVisibility(8);
                        drawSettingView.f15672k.setVisibility(0);
                        drawSettingView.f15672k.setPalette(drawSettingView.f15666e.f17688a);
                        break;
                    default:
                        drawSettingView.f15674m.setVisibility(0);
                        drawSettingView.f15672k.setVisibility(8);
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3655");
                        break;
                }
            }
        });
        relativeLayout.addView(this.f15674m, (RelativeLayout.LayoutParams) this.f15672k.getLayoutParams());
        this.f15672k.setChangeViewModeButtonListener(new View.OnClickListener(this) { // from class: gk.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DrawSettingView f24081b;

            {
                this.f24081b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = i13;
                DrawSettingView drawSettingView = this.f24081b;
                switch (i16) {
                    case 0:
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 1:
                        drawSettingView.m7591a(drawSettingView.f15680s);
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 2:
                        SettingFavoritePenData settingFavoritePenData2 = drawSettingView.f15669h;
                        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = drawSettingView.f15667f.m8318a();
                        if (spenSettingUIPenInfoM8318a2 == null) {
                            Log.m6501a("DrawSettingView", "penInfo is null");
                        } else if (settingFavoritePenData2.m8316a(spenSettingUIPenInfoM8318a2)) {
                            int size = settingFavoritePenData2.f17692a.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) settingFavoritePenData2.f17692a.get(i17), spenSettingUIPenInfoM8318a2)) {
                                    settingFavoritePenData2.f17692a.remove(i17);
                                    settingFavoritePenData2.m8317b();
                                    drawSettingView.f15672k.setFavoriteButtonChecked(false);
                                }
                                break;
                            }
                            Log.m6502b("SettingFavoritePenData", "removeFavoriteInfo : There is no SpenSettingUIPenInfo data in FavoritePenInfoList!!");
                            drawSettingView.f15672k.setFavoriteButtonChecked(false);
                        } else {
                            drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.m7591a(spenSettingUIPenInfoM8318a2));
                            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3656");
                        }
                        break;
                    case 3:
                        drawSettingView.f15674m.setVisibility(8);
                        drawSettingView.f15672k.setVisibility(0);
                        drawSettingView.f15672k.setPalette(drawSettingView.f15666e.f17688a);
                        break;
                    default:
                        drawSettingView.f15674m.setVisibility(0);
                        drawSettingView.f15672k.setVisibility(8);
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3655");
                        break;
                }
            }
        });
        SpenSettingPenLayout spenSettingPenLayoutM7595e2 = m7595e();
        this.f15673l = spenSettingPenLayoutM7595e2;
        spenSettingPenLayoutM7595e2.setPenInfoList(arrayList);
        this.f15673l.setInfo(settingPenInfoData.m8318a());
        this.f15680s = settingPenInfoData.m8318a();
        this.f15673l.setPenInfoChangedListener(new C5138a(this, 8));
        final SpenSettingPenLayout spenSettingPenLayout2 = this.f15673l;
        spenSettingPenLayout2.setPaletteActionButtonListener(new SpenPaletteActionButtonListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.3
            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onColorSettingButtonClick() {
                DrawSettingView.this.m7605o(spenSettingPenLayout2);
            }

            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onEyedropperButtonClick() {
                DrawSettingView.this.m7606p(spenSettingPenLayout2);
            }

            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener
            public final void onPickerButtonClick() {
                final DrawSettingView drawSettingView = DrawSettingView.this;
                final SpenSettingPenLayout spenSettingPenLayout3 = spenSettingPenLayout2;
                drawSettingView.f15679r = spenSettingPenLayout3;
                final boolean z9 = spenSettingPenLayout3 == drawSettingView.f15673l;
                SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = z9 ? drawSettingView.f15680s : drawSettingView.f15667f.m8318a();
                SpenColorPickerPopup spenColorPickerPopup = new SpenColorPickerPopup(drawSettingView.f15663b, 2, spenSettingUIPenInfoM8318a2 != null ? spenSettingUIPenInfoM8318a2.getHsv() : new float[]{0.0f, 0.0f, 0.0f}, true);
                drawSettingView.f15677p = spenColorPickerPopup;
                spenColorPickerPopup.setColorPickerChangeListener(new SpenColorPickerPopup.ColorPickerChangedListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.4
                    @Override // com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup.ColorPickerChangedListener
                    public final void onColorChanged(int i16, float[] fArr) {
                        spenSettingPenLayout3.setCurrentColor(SpenColorSource.PICKER, fArr);
                        DrawSettingView drawSettingView2 = DrawSettingView.this;
                        drawSettingView2.f15677p = null;
                        if (z9) {
                            return;
                        }
                        drawSettingView2.f15672k.setVisibility(8);
                    }

                    @Override // com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup.ColorPickerChangedListener
                    public final void onViewModeChanged(int i16) {
                    }
                });
                drawSettingView.f15677p.setColorPickerEyedropperButtonListener(new C2115b(4, drawSettingView, spenSettingPenLayout3));
                drawSettingView.f15677p.show();
            }
        });
        this.f15673l.setSelfClosedListener(new C5138a(this, i11));
        this.f15673l.setRecentColorChangedListener(new C5138a(this, i14));
        this.f15673l.setHeaderVisibility(false);
        this.f15673l.addActionButton(context.getResources().getString(R.string.cancel), new View.OnClickListener(this) { // from class: gk.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DrawSettingView f24081b;

            {
                this.f24081b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = i12;
                DrawSettingView drawSettingView = this.f24081b;
                switch (i16) {
                    case 0:
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 1:
                        drawSettingView.m7591a(drawSettingView.f15680s);
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 2:
                        SettingFavoritePenData settingFavoritePenData2 = drawSettingView.f15669h;
                        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = drawSettingView.f15667f.m8318a();
                        if (spenSettingUIPenInfoM8318a2 == null) {
                            Log.m6501a("DrawSettingView", "penInfo is null");
                        } else if (settingFavoritePenData2.m8316a(spenSettingUIPenInfoM8318a2)) {
                            int size = settingFavoritePenData2.f17692a.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) settingFavoritePenData2.f17692a.get(i17), spenSettingUIPenInfoM8318a2)) {
                                    settingFavoritePenData2.f17692a.remove(i17);
                                    settingFavoritePenData2.m8317b();
                                    drawSettingView.f15672k.setFavoriteButtonChecked(false);
                                }
                                break;
                            }
                            Log.m6502b("SettingFavoritePenData", "removeFavoriteInfo : There is no SpenSettingUIPenInfo data in FavoritePenInfoList!!");
                            drawSettingView.f15672k.setFavoriteButtonChecked(false);
                        } else {
                            drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.m7591a(spenSettingUIPenInfoM8318a2));
                            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3656");
                        }
                        break;
                    case 3:
                        drawSettingView.f15674m.setVisibility(8);
                        drawSettingView.f15672k.setVisibility(0);
                        drawSettingView.f15672k.setPalette(drawSettingView.f15666e.f17688a);
                        break;
                    default:
                        drawSettingView.f15674m.setVisibility(0);
                        drawSettingView.f15672k.setVisibility(8);
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3655");
                        break;
                }
            }
        });
        this.f15673l.addActionButton(context.getResources().getString(R.string.done), new View.OnClickListener(this) { // from class: gk.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DrawSettingView f24081b;

            {
                this.f24081b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = i11;
                DrawSettingView drawSettingView = this.f24081b;
                switch (i16) {
                    case 0:
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 1:
                        drawSettingView.m7591a(drawSettingView.f15680s);
                        drawSettingView.f15673l.setVisibility(8);
                        drawSettingView.f15674m.setVisibility(0);
                        break;
                    case 2:
                        SettingFavoritePenData settingFavoritePenData2 = drawSettingView.f15669h;
                        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a2 = drawSettingView.f15667f.m8318a();
                        if (spenSettingUIPenInfoM8318a2 == null) {
                            Log.m6501a("DrawSettingView", "penInfo is null");
                        } else if (settingFavoritePenData2.m8316a(spenSettingUIPenInfoM8318a2)) {
                            int size = settingFavoritePenData2.f17692a.size();
                            for (int i17 = 0; i17 < size; i17++) {
                                if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) settingFavoritePenData2.f17692a.get(i17), spenSettingUIPenInfoM8318a2)) {
                                    settingFavoritePenData2.f17692a.remove(i17);
                                    settingFavoritePenData2.m8317b();
                                    drawSettingView.f15672k.setFavoriteButtonChecked(false);
                                }
                                break;
                            }
                            Log.m6502b("SettingFavoritePenData", "removeFavoriteInfo : There is no SpenSettingUIPenInfo data in FavoritePenInfoList!!");
                            drawSettingView.f15672k.setFavoriteButtonChecked(false);
                        } else {
                            drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.m7591a(spenSettingUIPenInfoM8318a2));
                            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3656");
                        }
                        break;
                    case 3:
                        drawSettingView.f15674m.setVisibility(8);
                        drawSettingView.f15672k.setVisibility(0);
                        drawSettingView.f15672k.setPalette(drawSettingView.f15666e.f17688a);
                        break;
                    default:
                        drawSettingView.f15674m.setVisibility(0);
                        drawSettingView.f15672k.setVisibility(8);
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3655");
                        break;
                }
            }
        });
        this.f15674m.setVisibility(8);
        relativeLayout.addView(this.f15673l, (RelativeLayout.LayoutParams) this.f15672k.getLayoutParams());
        m7602l(context.getResources().getConfiguration().orientation);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7591a(SpenSettingUIPenInfo spenSettingUIPenInfo) {
        if (spenSettingUIPenInfo == null) {
            Log.m6501a("DrawSettingView", "Pen Info is Null");
            return false;
        }
        SettingFavoritePenData settingFavoritePenData = this.f15669h;
        boolean zM8316a = settingFavoritePenData.m8316a(spenSettingUIPenInfo);
        Context context = this.f15663b;
        if (zM8316a) {
            Toast.makeText(context, context.getResources().getString(R.string.toolbar_already_saved_favorite_pen), 0).show();
            return false;
        }
        if (settingFavoritePenData.f17692a.size() >= 9) {
            Toast.makeText(context, context.getResources().getString(R.string.toolbar_list_full_favorite_pen), 0).show();
            return false;
        }
        if (settingFavoritePenData.m8316a(spenSettingUIPenInfo)) {
            Log.m6502b("SettingFavoritePenData", "setFavoriteInfo : Duplicated SpenSettingUIPenInfo!!");
            return true;
        }
        settingFavoritePenData.f17692a.size();
        settingFavoritePenData.f17692a.add(new SpenSettingUIPenInfo(spenSettingUIPenInfo));
        settingFavoritePenData.m8317b();
        this.f15673l.setInfo(spenSettingUIPenInfo);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m7592b() {
        SettingPenInfoData settingPenInfoData = this.f15667f;
        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a = settingPenInfoData.m8318a();
        if (spenSettingUIPenInfoM8318a != null) {
            this.f15672k.setFavoriteButtonChecked(this.f15669h.m8316a(spenSettingUIPenInfoM8318a));
            m7600j(spenSettingUIPenInfoM8318a.getName());
            m7603m(spenSettingUIPenInfoM8318a.getColor());
            this.f15662a.setPenSettingInfo(spenSettingUIPenInfoM8318a);
            settingPenInfoData.m8320c(spenSettingUIPenInfoM8318a);
            settingPenInfoData.m8319b();
            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3657");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m7593c() {
        SpenSettingPenLayout spenSettingPenLayout;
        SpenEyedropperLayout spenEyedropperLayout = this.f15675n;
        if (spenEyedropperLayout == null || (spenSettingPenLayout = this.f15679r) == null) {
            return;
        }
        boolean z9 = spenSettingPenLayout == this.f15673l;
        float[] fArr = new float[3];
        Color.colorToHSV(spenEyedropperLayout.getColor(), fArr);
        this.f15679r.setCurrentColor(SpenColorSource.EYEDROPPER, fArr);
        SettingPenInfoData settingPenInfoData = this.f15667f;
        settingPenInfoData.m8320c(z9 ? this.f15680s : settingPenInfoData.m8318a());
        settingPenInfoData.m8319b();
    }

    /* JADX INFO: renamed from: d */
    public final void m7594d() {
        if (this.f15672k.getVisibility() == 0) {
            m7592b();
        }
        this.f15672k.setVisibility(8);
        this.f15673l.setVisibility(8);
        this.f15674m.setVisibility(8);
        m7599i(false, false);
        m7598h(false, false);
    }

    /* JADX INFO: renamed from: e */
    public final SpenSettingPenLayout m7595e() {
        SpenPenLayoutInfo spenPenLayoutInfo = new SpenPenLayoutInfo(this.f15666e.f17688a, this.f15668g.m8314a(), true);
        spenPenLayoutInfo.setSupportFixedOpacity(true);
        ArrayList arrayList = this.f15686y;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f15686y = arrayList2;
            Collections.addAll(arrayList2, SettingViewDefaultInfo.f17698a);
            this.f15686y.add(SettingViewDefaultInfo.f17703f[0]);
            arrayList = this.f15686y;
        }
        spenPenLayoutInfo.setCustomizedPenList(arrayList);
        return new SpenSettingPenLayout(this.f15663b, spenPenLayoutInfo);
    }

    /* JADX INFO: renamed from: f */
    public final int m7596f() {
        View view;
        if (this.f15672k.getVisibility() == 0) {
            view = this.f15672k;
        } else if (this.f15673l.getVisibility() == 0) {
            view = this.f15673l;
        } else {
            view = this.f15674m.getVisibility() == 0 ? this.f15674m : this.f15672k;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: g */
    public final void m7597g() {
        boolean z9 = this.f15672k.getVisibility() == 0;
        if ((z9 || this.f15673l.getVisibility() == 0 || this.f15674m.getVisibility() == 0) && this.f15670i != 3) {
            if (z9) {
                m7592b();
            }
            this.f15672k.setVisibility(8);
            this.f15673l.setVisibility(8);
            this.f15674m.setVisibility(8);
        }
        SpenSettingUIPenInfo spenSettingUIPenInfoM8318a = this.f15667f.m8318a();
        if (this.f15670i != 1 || spenSettingUIPenInfoM8318a == null) {
            return;
        }
        this.f15672k.addRecentColor(spenSettingUIPenInfoM8318a.getHsv());
    }

    /* JADX INFO: renamed from: h */
    public final void m7598h(boolean z9, boolean z11) {
        if (z9) {
            m7606p(z11 ? this.f15673l : this.f15672k);
            return;
        }
        SpenEyedropperLayout spenEyedropperLayout = this.f15675n;
        if (spenEyedropperLayout != null) {
            spenEyedropperLayout.hide(false);
        }
        if (this.f15670i == 3) {
            m7593c();
            Bitmap bitmap = this.f15678q;
            if (bitmap != null) {
                bitmap.recycle();
                this.f15678q = null;
            }
            m7601k(1);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7599i(boolean z9, boolean z11) {
        if (z9) {
            m7605o(z11 ? this.f15673l : this.f15672k);
            return;
        }
        SpenColorSettingPopup spenColorSettingPopup = this.f15676o;
        if (spenColorSettingPopup != null) {
            spenColorSettingPopup.dismiss();
        }
        this.f15676o = null;
    }

    /* JADX INFO: renamed from: j */
    public final void m7600j(String str) {
        String[] strArr;
        String[] strArr2;
        int i11;
        int i12;
        ToolbarController toolbarController = this.f15685x;
        if (toolbarController != null) {
            int i13 = 0;
            while (true) {
                strArr = SettingViewDefaultInfo.f17698a;
                strArr2 = SettingViewDefaultInfo.f17703f;
                if (i13 >= 1) {
                    int i14 = 0;
                    while (true) {
                        int[] iArr = SettingViewDefaultInfo.f17699b;
                        if (i14 >= 6) {
                            i11 = iArr[0];
                            break;
                        } else {
                            if (str.contains(strArr[i14])) {
                                i11 = iArr[i14];
                                break;
                            }
                            i14++;
                        }
                    }
                } else {
                    if (str.contains(strArr2[i13])) {
                        i11 = SettingViewDefaultInfo.f17701d[i13];
                        break;
                    }
                    i13++;
                }
            }
            for (int i15 = 0; i15 < 1; i15++) {
                if (str.contains(strArr2[i15])) {
                    i12 = SettingViewDefaultInfo.f17702e[i15];
                    toolbarController.f15634v2.setImageResource(i11);
                    toolbarController.f15635w2.setImageResource(i12);
                }
            }
            int i16 = 0;
            while (true) {
                int[] iArr2 = SettingViewDefaultInfo.f17700c;
                if (i16 >= 6) {
                    i12 = iArr2[0];
                    break;
                } else {
                    if (str.contains(strArr[i16])) {
                        i12 = iArr2[i16];
                        break;
                    }
                    i16++;
                }
            }
            toolbarController.f15634v2.setImageResource(i11);
            toolbarController.f15635w2.setImageResource(i12);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7601k(int i11) {
        this.f15670i = i11;
        m7607q(i11);
    }

    /* JADX INFO: renamed from: l */
    public final void m7602l(int i11) {
        if (DeviceUtils.m6337r0()) {
            i11 = 1;
        }
        SpenLayoutOrientation spenLayoutOrientationFromValue = SpenLayoutOrientation.fromValue(i11);
        if (spenLayoutOrientationFromValue == null) {
            spenLayoutOrientationFromValue = SpenLayoutOrientation.PORTRAIT;
        }
        this.f15672k.setLayoutOrientation(spenLayoutOrientationFromValue);
        this.f15673l.setLayoutOrientation(spenLayoutOrientationFromValue);
        this.f15674m.setLayoutOrientation(spenLayoutOrientationFromValue);
        SpenColorPickerPopup spenColorPickerPopup = this.f15677p;
        if (spenColorPickerPopup != null) {
            spenColorPickerPopup.setOrientationMode(i11);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7603m(int i11) {
        Drawable drawable;
        ToolbarController toolbarController = this.f15685x;
        if (toolbarController == null || (drawable = toolbarController.f15635w2.getDrawable()) == null) {
            return;
        }
        drawable.setTint(i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m7604n(boolean z9) {
        if (!z9 && this.f15672k.getVisibility() == 0) {
            m7592b();
        }
        this.f15672k.setVisibility(z9 ? 0 : 8);
        if (z9) {
            this.f15672k.setPalette(this.f15666e.f17688a);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7605o(SpenSettingPenLayout spenSettingPenLayout) {
        this.f15679r = spenSettingPenLayout;
        SettingColorPaletteData settingColorPaletteData = this.f15666e;
        settingColorPaletteData.getClass();
        SpenColorPaletteProvider spenColorPaletteProvider = new SpenColorPaletteProvider();
        ArrayList arrayList = new ArrayList(spenColorPaletteProvider.getSupportedIds());
        spenColorPaletteProvider.close();
        SpenColorSettingPopup spenColorSettingPopup = new SpenColorSettingPopup(this.f15663b, arrayList, 4);
        this.f15676o = spenColorSettingPopup;
        spenColorSettingPopup.setSelectPaletteList(new ArrayList(settingColorPaletteData.f17688a));
        this.f15676o.setOnColorSetChangedListener(new C5138a(this, 3));
        this.f15676o.setOnSelectItemListener(new SpenColorSettingPopup.OnSelectItemListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.6
            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup.OnSelectItemListener
            public final void onSelectItemChanged(int i11, boolean z9) {
            }

            @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup.OnSelectItemListener
            public final void onSelectItemUnchanged(int i11, SpenColorSettingPopup.OnSelectItemListener.UnchangedReason unchangedReason) {
                SpenColorSettingPopup.OnSelectItemListener.UnchangedReason unchangedReason2 = SpenColorSettingPopup.OnSelectItemListener.UnchangedReason.MIN_VALUE_LIMIT;
                DrawSettingView drawSettingView = DrawSettingView.this;
                if (unchangedReason == unchangedReason2) {
                    Context context = drawSettingView.f15663b;
                    Toast.makeText(context, context.getString(R.string.toast_select_at_least_one_color_set), 0).show();
                } else if (unchangedReason == SpenColorSettingPopup.OnSelectItemListener.UnchangedReason.MAX_VALUE_LIMIT) {
                    drawSettingView.f15666e.getClass();
                    Context context2 = drawSettingView.f15663b;
                    Toast.makeText(context2, context2.getResources().getQuantityString(R.plurals.toast_cant_show_more_than_pd_colors, 4, 4), 0).show();
                }
            }
        });
        this.f15676o.show();
    }

    /* JADX INFO: renamed from: p */
    public final void m7606p(final SpenSettingPenLayout spenSettingPenLayout) {
        this.f15679r = spenSettingPenLayout;
        final boolean z9 = spenSettingPenLayout == this.f15673l;
        SpenColorPickerPopup spenColorPickerPopup = this.f15677p;
        if (spenColorPickerPopup != null) {
            spenColorPickerPopup.dismiss();
            this.f15677p = null;
        }
        SpenColorSettingPopup spenColorSettingPopup = this.f15676o;
        if (spenColorSettingPopup != null) {
            spenColorSettingPopup.dismiss();
            this.f15676o = null;
        }
        this.f15672k.setVisibility(8);
        this.f15673l.setVisibility(8);
        this.f15674m.setVisibility(8);
        SpenEyedropperLayout spenEyedropperLayout = new SpenEyedropperLayout(this.f15663b, this.f15664c, this.f15683v, this.f15684w);
        this.f15675n = spenEyedropperLayout;
        spenEyedropperLayout.setActionListener(new SpenEyedropperLayout.ActionListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView.5
            @Override // com.samsung.android.spen.pen.setting.eyedropper.SpenEyedropperLayout.ActionListener
            public final void onCloseButtonClicked() {
                DrawSettingView drawSettingView = DrawSettingView.this;
                drawSettingView.f15675n.hide(true);
                drawSettingView.m7593c();
                Bitmap bitmap = drawSettingView.f15678q;
                if (bitmap != null) {
                    bitmap.recycle();
                    drawSettingView.f15678q = null;
                }
                if (z9) {
                    spenSettingPenLayout.setVisibility(0);
                }
                drawSettingView.m7601k(1);
            }

            @Override // com.samsung.android.spen.pen.setting.eyedropper.SpenEyedropperLayout.ActionListener
            public final void onHandlerTapped() {
            }
        });
        Bitmap bitmap = this.f15678q;
        if (bitmap != null) {
            bitmap.recycle();
            this.f15678q = null;
        }
        SpenWritingView spenWritingView = this.f15662a;
        int width = spenWritingView.getWidth();
        int height = spenWritingView.getHeight();
        if (width > 0 && height > 0) {
            try {
                this.f15678q = spenWritingView.captureContent(new Rect(0, 0, width, height), width, height, SpenWritingView.CAPTURE_ALL);
            } catch (Throwable th2) {
                Log.m6503c("DrawSettingView", "captureEyedropperCanvasBitmap failed", th2);
                this.f15678q = null;
            }
        }
        spenWritingView.setColorPickerListener(new C5138a(this, 0));
        this.f15675n.show();
        m7601k(3);
    }

    /* JADX INFO: renamed from: q */
    public final void m7607q(int i11) {
        SpenWritingView spenWritingView = this.f15662a;
        if (spenWritingView == null) {
            return;
        }
        spenWritingView.setToolTypeAction(0, 1);
        if (i11 != 1) {
            if (i11 == 2) {
                spenWritingView.setToolTypeAction(1, this.f15681t ? 1 : 8);
                spenWritingView.setToolTypeAction(2, 8);
                spenWritingView.setToolTypeAction(3, 8);
                spenWritingView.setToolTypeAction(6, 8);
                return;
            }
            if (i11 != 3) {
                return;
            }
            spenWritingView.setToolTypeAction(1, this.f15681t ? 1 : 9);
            spenWritingView.setToolTypeAction(2, 9);
            spenWritingView.setToolTypeAction(3, 9);
            spenWritingView.setToolTypeAction(6, 8);
            return;
        }
        SpenSettingPenInfo penSettingInfo = spenWritingView.getPenSettingInfo();
        if (penSettingInfo == null || !penSettingInfo.getName().contains("MosaicPen")) {
            spenWritingView.setToolTypeAction(1, this.f15681t ? 1 : 2);
            spenWritingView.setToolTypeAction(2, 2);
            spenWritingView.setToolTypeAction(3, 2);
            spenWritingView.setToolTypeAction(6, 2);
            return;
        }
        spenWritingView.setToolTypeAction(1, this.f15681t ? 1 : 5);
        spenWritingView.setToolTypeAction(2, 5);
        spenWritingView.setToolTypeAction(3, 5);
        spenWritingView.setToolTypeAction(6, 5);
    }
}
