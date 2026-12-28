package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.os.VibrationEffect;
import android.provider.Settings;
import android.view.View;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DragDropControlUtils {

    /* JADX INFO: renamed from: a */
    public final Context f13448a;

    /* JADX INFO: renamed from: b */
    public final File f13449b;

    /* JADX INFO: renamed from: c */
    public final View f13450c;

    public class DragShadowBuilder extends View.DragShadowBuilder {

        /* JADX INFO: renamed from: a */
        public final BitmapDrawable f13451a;

        /* JADX INFO: renamed from: b */
        public final int f13452b;

        /* JADX INFO: renamed from: c */
        public final int f13453c;

        public DragShadowBuilder(View view, BitmapDrawable bitmapDrawable) {
            super(view);
            this.f13451a = bitmapDrawable;
            this.f13452b = bitmapDrawable.getBitmap().getWidth();
            this.f13453c = bitmapDrawable.getBitmap().getHeight();
        }

        @Override // android.view.View.DragShadowBuilder
        public final void onDrawShadow(Canvas canvas) {
            BitmapDrawable bitmapDrawable = this.f13451a;
            if (bitmapDrawable != null) {
                bitmapDrawable.draw(canvas);
            }
        }

        @Override // android.view.View.DragShadowBuilder
        public final void onProvideShadowMetrics(Point point, Point point2) {
            int i11 = this.f13453c;
            int i12 = this.f13452b;
            BitmapDrawable bitmapDrawable = this.f13451a;
            if (bitmapDrawable == null) {
                Log.m6502b("DragDropControlUtils", "mShadowBitmapDrawable null");
            } else {
                bitmapDrawable.setBounds(0, 0, i12, i11);
            }
            point.set(i12, i11);
            point2.set(i12 / 2, i11 / 2);
        }
    }

    public DragDropControlUtils(Context context, View view, String str) {
        this.f13448a = context;
        this.f13450c = view;
        this.f13449b = new File(str);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6729a(String str, String str2) {
        BitmapDrawable bitmapDrawable;
        int iIntValue;
        List listOf = List.of("com.android.systemui", "com.android.intentresolver", "com.samsung.android.app.contacts");
        Context context = this.f13448a;
        File file = this.f13449b;
        Uri uriM6436f = MediaUtils.m6436f(context, file, listOf);
        if (file == null || !file.exists()) {
            bitmapDrawable = null;
        } else {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile == null) {
                Log.m6504d("DragDropControlUtils", "File failed to decode into Bitmap : filePath = " + file.getAbsolutePath());
                bitmapDrawable = null;
            } else {
                bitmapDrawable = new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmapDecodeFile, (int) (((double) bitmapDecodeFile.getWidth()) * 0.3d), (int) (((double) bitmapDecodeFile.getHeight()) * 0.3d), true));
            }
        }
        if (bitmapDrawable == null) {
            return false;
        }
        ClipData clipData = new ClipData(new ClipDescription(str, new String[]{str2}), new ClipData.Item(uriM6436f));
        View view = this.f13450c;
        View.DragShadowBuilder dragShadowBuilder = new DragShadowBuilder(view, bitmapDrawable);
        Log.m6501a("DragDropControlUtils", "Starting Drag and Drop");
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        try {
            iIntValue = ((Integer) AudioManager.class.getField("SOUND_DETACH").get(null)).intValue();
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            Log.m6502b("DragDropControlUtils", e2.toString());
            iIntValue = 100;
        }
        audioManager.playSoundEffect(iIntValue);
        if (Settings.System.getInt(context.getContentResolver(), "haptic_feedback_enabled", 0) != 0) {
            HapticFeedbackUtils.m6372c(context, VibrationEffect.SemMagnitudeType.TYPE_TOUCH, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, new AudioAttributes.Builder().setContentType(4).setUsage(5).setFlags(64).build());
        }
        return view.startDragAndDrop(clipData, dragShadowBuilder, view, 259);
    }
}
