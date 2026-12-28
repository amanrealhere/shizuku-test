package com.samsung.android.app.settings.developermenu;

import android.graphics.Bitmap;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/settings/developermenu/ImageCache;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
final class ImageCache {

    /* JADX INFO: renamed from: a */
    public static final ImageCache f10090a = new ImageCache();

    /* JADX INFO: renamed from: b */
    public static final Map f10091b = Collections.synchronizedMap(new LinkedHashMap<Long, Bitmap>() { // from class: com.samsung.android.app.settings.developermenu.ImageCache$cache$1
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof Long) {
                return super.containsKey((Long) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof Bitmap) {
                return super.containsValue((Bitmap) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof Long) {
                return (Bitmap) super.get((Long) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof Long) ? obj2 : (Bitmap) super.getOrDefault((Long) obj, (Bitmap) obj2);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof Long) {
                return (Bitmap) super.remove((Long) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public final boolean removeEldestEntry(Map.Entry<Long, Bitmap> entry) {
            if (super.size() > 50) {
                return true;
            }
            ImageCache.f10090a.getClass();
            Iterator it = ImageCache.f10091b.values().iterator();
            int byteCount = 0;
            while (it.hasNext()) {
                byteCount += ((Bitmap) it.next()).getByteCount();
            }
            return byteCount > 52428800;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof Long) && (obj2 instanceof Bitmap)) {
                return super.remove((Long) obj, (Bitmap) obj2);
            }
            return false;
        }
    });

    private ImageCache() {
    }
}
