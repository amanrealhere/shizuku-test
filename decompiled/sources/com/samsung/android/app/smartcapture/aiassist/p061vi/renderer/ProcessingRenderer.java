package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.BackgroundShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/ProcessingRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ProcessingRenderer {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f12641h = 0;

    /* JADX INFO: renamed from: a */
    public final WeakReference f12642a;

    /* JADX INFO: renamed from: b */
    public int f12643b;

    /* JADX INFO: renamed from: c */
    public final long f12644c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    public final BackgroundShader f12645d;

    /* JADX INFO: renamed from: e */
    public boolean f12646e;

    /* JADX INFO: renamed from: f */
    public Bitmap f12647f;

    /* JADX INFO: renamed from: g */
    public Bitmap f12648g;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/ProcessingRenderer$Companion;", "", "<init>", "()V", "BACKGROUND_FADE_OUT_DURATION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ProcessingRenderer(OverlayView overlayView) {
        this.f12642a = new WeakReference(overlayView);
        BackgroundShader backgroundShader = new BackgroundShader();
        this.f12645d = backgroundShader;
        Paint paint = new Paint();
        paint.setShader(backgroundShader);
        PaintUtil.f12664a.getClass();
        paint.setAlpha(PaintUtil.m6138a(0.2f));
        ConfigurationRepository.f12930a.getClass();
        AbstractC6405j.m14277e(ConfigurationRepository.m6266d().m6775P(), "getAiSelectVIConfiguration(...)");
        Resources resources = overlayView.getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        this.f12647f = BitmapFactory.decodeResource(resources, R.drawable.bg, options);
        Resources resources2 = overlayView.getResources();
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources2, R.drawable.lightmap, options2);
        AbstractC6405j.m14277e(bitmapDecodeResource, "decodeResource(...)");
        Shader.TileMode tileMode = Shader.TileMode.DECAL;
        backgroundShader.setInputBuffer("spotLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        backgroundShader.setFloatUniform("uLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        Context context = overlayView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m6135a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m6135a(Context context) {
        Bitmap bitmapCreateScaledBitmap;
        Rect rectM6336r = DeviceUtils.m6336r(context);
        this.f12643b = rectM6336r.width();
        int iHeight = rectM6336r.height();
        if (this.f12648g == null) {
            Bitmap bitmap = this.f12647f;
            if (bitmap != null) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.f12643b, iHeight, true);
                AbstractC6405j.m14275c(bitmapCreateScaledBitmap);
                BackgroundShader backgroundShader = this.f12645d;
                backgroundShader.getClass();
                Shader.TileMode tileMode = Shader.TileMode.DECAL;
                backgroundShader.setInputBuffer("imageGradientShader", new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
            } else {
                bitmapCreateScaledBitmap = null;
            }
            this.f12648g = bitmapCreateScaledBitmap;
        }
    }
}
