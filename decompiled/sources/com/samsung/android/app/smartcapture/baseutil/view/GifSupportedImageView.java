package com.samsung.android.app.smartcapture.baseutil.view;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.widget.ImageView;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class GifSupportedImageView extends ImageView {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f13457c = 0;

    /* JADX INFO: renamed from: a */
    public AnimatedImageDrawable f13458a;

    /* JADX INFO: renamed from: b */
    public final int f13459b;

    public class ImageHandler extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference f13460a;

        public ImageHandler(GifSupportedImageView gifSupportedImageView) {
            this.f13460a = new WeakReference(gifSupportedImageView);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj = message.obj;
            boolean z9 = obj instanceof BitmapDrawable;
            WeakReference weakReference = this.f13460a;
            if (z9) {
                ((GifSupportedImageView) weakReference.get()).setImageDrawable((BitmapDrawable) message.obj);
                return;
            }
            GifSupportedImageView gifSupportedImageView = GifSupportedImageView.this;
            gifSupportedImageView.f13458a = (AnimatedImageDrawable) obj;
            ((GifSupportedImageView) weakReference.get()).setImageDrawable(gifSupportedImageView.f13458a);
            int i11 = gifSupportedImageView.f13459b;
            if (i11 > -1) {
                gifSupportedImageView.f13458a.setRepeatCount(i11);
            }
            gifSupportedImageView.getClass();
            gifSupportedImageView.f13458a.start();
        }
    }

    public GifSupportedImageView(Context context, final String str) {
        super(context);
        this.f13459b = -1;
        final ImageHandler imageHandler = new ImageHandler(this);
        setLayerType(2, null);
        new Thread(new Runnable() { // from class: com.samsung.android.app.smartcapture.baseutil.view.a
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                GifSupportedImageView.ImageHandler imageHandler2 = imageHandler;
                int i11 = GifSupportedImageView.f13457c;
                try {
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(new File(str2));
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = ImageDecoder.decodeDrawable(sourceCreateSource);
                    imageHandler2.sendMessage(messageObtain);
                } catch (IOException | UnsupportedOperationException e2) {
                    AbstractC6317a.m14175s(e2, "gif movie decoder, Exception occurred : ", "GifSupportedImageView");
                }
            }
        }).start();
    }
}
