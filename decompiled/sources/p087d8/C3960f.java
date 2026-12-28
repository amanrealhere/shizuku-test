package p087d8;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import az.C0948c;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import java.util.HashMap;
import p143f9.C4679l;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p498v7.C10703i;
import p498v7.C10718w;
import p498v7.C10719x;
import p498v7.InterfaceC10721z;
import p576y7.C12293r;
import p607z7.C13068a;

/* JADX INFO: renamed from: d8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3960f extends AbstractC3957c {

    /* JADX INFO: renamed from: C */
    public final C3967m f20614C;

    /* JADX INFO: renamed from: D */
    public final Rect f20615D;

    /* JADX INFO: renamed from: E */
    public final Rect f20616E;

    /* JADX INFO: renamed from: F */
    public final C10719x f20617F;

    /* JADX INFO: renamed from: G */
    public C12293r f20618G;

    /* JADX INFO: renamed from: H */
    public C12293r f20619H;

    public C3960f(C10718w c10718w, C3963i c3963i) {
        super(c10718w, c3963i);
        this.f20614C = new C3967m(3, 2);
        this.f20615D = new Rect();
        this.f20616E = new Rect();
        String str = c3963i.f20626g;
        C10703i c10703i = c10718w.f42763a;
        this.f20617F = c10703i == null ? null : (C10719x) ((HashMap) c10703i.m20028c()).get(str);
    }

    @Override // p087d8.AbstractC3957c, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        super.mo11384c(rectF, matrix, z9);
        C10719x c10719x = this.f20617F;
        if (c10719x != null) {
            float fM12856c = AbstractC5364g.m12856c();
            rectF.set(0.0f, 0.0f, c10719x.f42789a * fM12856c, c10719x.f42790b * fM12856c);
            this.f20593n.mapRect(rectF);
        }
    }

    @Override // p087d8.AbstractC3957c, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        if (obj == InterfaceC10721z.f42800F) {
            this.f20618G = new C12293r(c4679l, null);
        } else if (obj == InterfaceC10721z.f42803I) {
            this.f20619H = new C12293r(c4679l, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: j */
    public final void mo11388j(Canvas canvas, Matrix matrix, int i11) {
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        Rect rect = this.f20615D;
        C10718w c10718w = this.f20594o;
        Rect rect2 = this.f20616E;
        C3967m c3967m = this.f20614C;
        C10719x c10719x = this.f20617F;
        C12293r c12293r = this.f20619H;
        if (c12293r == null || (bitmap = (Bitmap) c12293r.mo21814f()) == null) {
            String str = this.f20595p.f20626g;
            C13068a c13068a = c10718w.f42755H;
            if (c13068a != null) {
                Drawable.Callback callback = c10718w.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                Context context2 = c13068a.f48234a;
                if (context2 instanceof Application) {
                    context = context.getApplicationContext();
                }
                if (context != context2) {
                    c10718w.f42755H = null;
                }
            }
            if (c10718w.f42755H == null) {
                c10718w.f42755H = new C13068a(c10718w.getCallback(), c10718w.f42756L, c10718w.f42763a.m20028c());
            }
            C13068a c13068a2 = c10718w.f42755H;
            if (c13068a2 != null) {
                String str2 = c13068a2.f48235b;
                C10719x c10719x2 = (C10719x) c13068a2.f48236c.get(str);
                if (c10719x2 != null) {
                    Bitmap bitmap2 = c10719x2.f42794f;
                    if (bitmap2 != null) {
                        bitmap = bitmap2;
                    } else {
                        Context context3 = c13068a2.f48234a;
                        if (context3 == null) {
                            bitmap = null;
                        } else {
                            String str3 = c10719x2.f42792d;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = MOCRLang.GURMUKHI;
                            if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                                try {
                                    if (TextUtils.isEmpty(str2)) {
                                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                    }
                                    try {
                                        bitmapDecodeStream = BitmapFactory.decodeStream(context3.getAssets().open(str2 + str3), null, options);
                                        if (bitmapDecodeStream == null) {
                                            AbstractC5359b.m12837b("Decoded image `" + str + "` is null.");
                                            bitmap = null;
                                        } else {
                                            int i12 = c10719x2.f42789a;
                                            int i13 = c10719x2.f42790b;
                                            C0948c c0948c = AbstractC5364g.f24836a;
                                            if (bitmapDecodeStream.getWidth() != i12 || bitmapDecodeStream.getHeight() != i13) {
                                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i12, i13, true);
                                                bitmapDecodeStream.recycle();
                                                bitmapDecodeStream = bitmapCreateScaledBitmap;
                                            }
                                            synchronized (C13068a.f48233d) {
                                                ((C10719x) c13068a2.f48236c.get(str)).f42794f = bitmapDecodeStream;
                                            }
                                            bitmap = bitmapDecodeStream;
                                        }
                                    } catch (IllegalArgumentException e2) {
                                        AbstractC5359b.m12838c("Unable to decode image `" + str + "`.", e2);
                                    }
                                } catch (IOException e11) {
                                    AbstractC5359b.m12838c("Unable to open asset.", e11);
                                }
                            } else {
                                try {
                                    byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                    bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    synchronized (C13068a.f48233d) {
                                        ((C10719x) c13068a2.f48236c.get(str)).f42794f = bitmapDecodeStream;
                                    }
                                    bitmap = bitmapDecodeStream;
                                } catch (IllegalArgumentException e12) {
                                    AbstractC5359b.m12838c("data URL did not have correct base64 format.", e12);
                                    bitmap = null;
                                }
                            }
                        }
                    }
                } else {
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                bitmap = c10719x != null ? c10719x.f42794f : null;
            }
        }
        if (bitmap == null || bitmap.isRecycled() || c10719x == null) {
            return;
        }
        float fM12856c = AbstractC5364g.m12856c();
        c3967m.setAlpha(i11);
        C12293r c12293r2 = this.f20618G;
        if (c12293r2 != null) {
            c3967m.setColorFilter((ColorFilter) c12293r2.mo21814f());
        }
        canvas.save();
        canvas.concat(matrix);
        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (c10718w.f42762Z) {
            rect2.set(0, 0, (int) (c10719x.f42789a * fM12856c), (int) (c10719x.f42790b * fM12856c));
        } else {
            rect2.set(0, 0, (int) (bitmap.getWidth() * fM12856c), (int) (bitmap.getHeight() * fM12856c));
        }
        canvas.drawBitmap(bitmap, rect, rect2, c3967m);
        canvas.restore();
    }
}
