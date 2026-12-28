package p491v;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.C0509x0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p228j.C5951m0;
import p314n3.AbstractC7466c;
import p314n3.InterfaceC7465b;
import p403qr.C8642l;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;

/* JADX INFO: renamed from: v.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10505c0 implements InterfaceC9945i {

    /* JADX INFO: renamed from: b */
    public static final int[] f42024b = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a */
    public Object f42025a;

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    public void mo13587a(MenuC9947k menuC9947k) {
        InterfaceC9945i interfaceC9945i = ((ActionMenuView) this.f42025a).f989q2;
        if (interfaceC9945i != null) {
            interfaceC9945i.mo13587a(menuC9947k);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042 A[RETURN] */
    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        InterfaceC10566o interfaceC10566o = ((ActionMenuView) this.f42025a).f994v2;
        if (interfaceC10566o != null) {
            Toolbar toolbar = ((C10590s3) interfaceC10566o).f42329a;
            Iterator it = ((CopyOnWriteArrayList) toolbar.f1170B2.f179c).iterator();
            while (it.hasNext()) {
                if (((C0509x0) it.next()).f2091a.m1321p(menuItem)) {
                    zOnMenuItemSelected = true;
                    if (zOnMenuItemSelected) {
                        return true;
                    }
                }
            }
            InterfaceC10610w3 interfaceC10610w3 = toolbar.f1172D2;
            zOnMenuItemSelected = interfaceC10610w3 != null ? ((C5951m0) ((C8642l) interfaceC10610w3).f36396b).f26725b.onMenuItemSelected(0, menuItem) : false;
            if (zOnMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public Drawable m19797c(Drawable drawable, boolean z9) {
        if (drawable instanceof InterfaceC7465b) {
            ((AbstractC7466c) ((InterfaceC7465b) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    int id2 = layerDrawable.getId(i11);
                    drawableArr[i11] = m19797c(layerDrawable.getDrawable(i11), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i12 = 0; i12 < numberOfLayers; i12++) {
                    layerDrawable2.setId(i12, layerDrawable.getId(i12));
                    layerDrawable2.setLayerGravity(i12, layerDrawable.getLayerGravity(i12));
                    layerDrawable2.setLayerWidth(i12, layerDrawable.getLayerWidth(i12));
                    layerDrawable2.setLayerHeight(i12, layerDrawable.getLayerHeight(i12));
                    layerDrawable2.setLayerInsetLeft(i12, layerDrawable.getLayerInsetLeft(i12));
                    layerDrawable2.setLayerInsetRight(i12, layerDrawable.getLayerInsetRight(i12));
                    layerDrawable2.setLayerInsetTop(i12, layerDrawable.getLayerInsetTop(i12));
                    layerDrawable2.setLayerInsetBottom(i12, layerDrawable.getLayerInsetBottom(i12));
                    layerDrawable2.setLayerInsetStart(i12, layerDrawable.getLayerInsetStart(i12));
                    layerDrawable2.setLayerInsetEnd(i12, layerDrawable.getLayerInsetEnd(i12));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f42025a) == null) {
                    this.f42025a = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z9 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
