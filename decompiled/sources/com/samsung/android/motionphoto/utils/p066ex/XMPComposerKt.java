package com.samsung.android.motionphoto.utils.p066ex;

import android.media.ExifInterface;
import android.util.Log;
import aq.C0726b0;
import com.adobe.internal.xmp.XMPMeta;
import com.samsung.android.settings.external.BuildConfig;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p111e4.C4178d;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9420g;
import p442s7.C9419f;
import p472u7.C10050d;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11674b8;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aL\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a:\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\bH\u0002\u001a\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0003\u001a\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14256d2 = {"EXIF_HEADER", "", "composeXMP", "Lcom/adobe/internal/xmp/XMPMeta;", "meta", "primaryType", "Lcom/samsung/android/motionphoto/utils/ex/MimeType;", "primaryItemLength", "", "primaryItemPadding", "", "secondItemLength", "secondItemPadding", "duration", "hasHDR", "", "getXMPMeta", "hasHdrmap", "iStream", "Ljava/io/FileInputStream;", "recomposeXMP", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 2, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class XMPComposerKt {
    private static final byte[] EXIF_HEADER;

    static {
        byte[] bytes = Constants.EXIF_HEADER.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
        EXIF_HEADER = bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XMPMeta composeXMP(XMPMeta xMPMeta, MimeType mimeType, long j11, int i11, long j12, int i12, long j13, boolean z9) throws C8914b {
        C4178d c4178dMo3553j;
        if (!z9) {
            return getXMPMeta(mimeType, j11, i11, j12, i12, j13);
        }
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/camera/", "GCamera");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/", "Container");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/item/", "Item");
        c0726b0.m2252f0(Constants.HDR_GAINMAP_NAMESPACE, "hdrgm");
        C9419f c9419f = new C9419f();
        C4178d c4178dMo3554x = xMPMeta != null ? xMPMeta.mo3554x(Constants.HDR_GAINMAP_NAMESPACE, "Version") : null;
        if (c4178dMo3554x != null) {
            c9419f.m18544d(Constants.HDR_GAINMAP_NAMESPACE, "Version", c4178dMo3554x.m11577a());
        }
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhoto", 1);
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion", 1);
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs", Long.valueOf(j13));
        C10050d c10050d = new C10050d();
        c10050d.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d2 = new C10050d();
        c10050d2.m19314e(256, true);
        c9419f.m18542a(c10050d, c10050d2);
        C10050d c10050d3 = new C10050d();
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d4 = new C10050d();
        c10050d4.m19314e(256, true);
        c9419f.m18542a(c10050d3, c10050d4);
        C10050d c10050d5 = new C10050d();
        c10050d5.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d6 = new C10050d();
        c10050d6.m19314e(256, true);
        c9419f.m18542a(c10050d5, c10050d6);
        String strM19441g = AbstractC10177l0.m19441g(AbstractC11674b8.m20959a(1), "/Container:Item");
        c9419f.m18545e(strM19441g, "Mime", mimeType.getValue());
        c9419f.m18545e(strM19441g, "Semantic", "Primary");
        if (xMPMeta != null) {
            C4178d c4178dMo3553j2 = xMPMeta.mo3553j(strM19441g, "Length");
            if (c4178dMo3553j2 != null) {
                c9419f.m18545e(strM19441g, "Length", c4178dMo3553j2.m11577a().toString());
            }
            C4178d c4178dMo3553j3 = xMPMeta.mo3553j(strM19441g, "Padding");
            if (c4178dMo3553j3 != null) {
                c9419f.m18545e(strM19441g, "Padding", c4178dMo3553j3.m11577a().toString());
            }
        }
        String str = AbstractC11674b8.m20959a(2) + "/Container:Item";
        c9419f.m18545e(str, "Semantic", "Gainmap");
        c9419f.m18545e(str, "Mime", mimeType.getValue());
        if (xMPMeta != null && (c4178dMo3553j = xMPMeta.mo3553j(str, "Length")) != null) {
            c9419f.m18545e(str, "Length", c4178dMo3553j.m11577a().toString());
        }
        c9419f.m18545e(str, "Padding", String.valueOf(i11));
        String strM19441g2 = AbstractC10177l0.m19441g(AbstractC11674b8.m20959a(3), "/Container:Item");
        c9419f.m18545e(strM19441g2, "Mime", MimeType.MP4.getValue());
        c9419f.m18545e(strM19441g2, "Semantic", "MotionPhoto");
        c9419f.m18545e(strM19441g2, "Length", String.valueOf(j12));
        c9419f.m18545e(strM19441g2, "Padding", "0");
        return c9419f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XMPMeta getXMPMeta(MimeType mimeType, long j11, int i11, long j12, int i12, long j13) throws C8914b {
        Log.d(XMPParser.INSTANCE.getTAG$motionphoto_utils_ex_v1_3_20_release(), "primary-type=" + mimeType + ", primary-padding=" + i11 + ", primary-len=" + j11 + ", motionphoto-len=" + j12 + ", motionphoto-padding=" + i12 + ", duration=" + j13);
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/camera/", "GCamera");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/", "Container");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/item/", "Item");
        C9419f c9419f = new C9419f();
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhoto", 1);
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion", 1);
        c9419f.m18544d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs", Long.valueOf(j13));
        C10050d c10050d = new C10050d();
        c10050d.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d2 = new C10050d();
        c10050d2.m19314e(256, true);
        c9419f.m18542a(c10050d, c10050d2);
        C10050d c10050d3 = new C10050d();
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d4 = new C10050d();
        c10050d4.m19314e(256, true);
        c9419f.m18542a(c10050d3, c10050d4);
        String strM19441g = AbstractC10177l0.m19441g(AbstractC11674b8.m20959a(1), "/Container:Item");
        c9419f.m18545e(strM19441g, "Mime", mimeType.getValue());
        c9419f.m18545e(strM19441g, "Semantic", "Primary");
        c9419f.m18545e(strM19441g, "Length", "0");
        c9419f.m18545e(strM19441g, "Padding", String.valueOf(i11));
        String strM19441g2 = AbstractC10177l0.m19441g(AbstractC11674b8.m20959a(2), "/Container:Item");
        c9419f.m18545e(strM19441g2, "Mime", MimeType.MP4.getValue());
        c9419f.m18545e(strM19441g2, "Semantic", "MotionPhoto");
        c9419f.m18545e(strM19441g2, "Length", String.valueOf(j12));
        c9419f.m18545e(strM19441g2, "Padding", "0");
        return c9419f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v2, types: [byte[], java.io.Serializable] */
    public static final XMPMeta hasHdrmap(FileInputStream fileInputStream) throws IOException {
        fileInputStream.getChannel().position(0L);
        ?? attributeBytes = new ExifInterface(fileInputStream).getAttributeBytes("Xmp");
        if (attributeBytes == 0) {
            Log.w(XMPParser.INSTANCE.getTAG$motionphoto_utils_ex_v1_3_20_release(), "Fail to get xmp buffer");
            return null;
        }
        try {
            C0726b0 c0726b0 = AbstractC8915c.f37108a;
            C9419f c9419fM18547b = AbstractC9420g.m18547b(attributeBytes);
            C4178d c4178dMo3554x = c9419fM18547b.mo3554x(Constants.HDR_GAINMAP_NAMESPACE, "Version");
            AbstractC6405j.m14277e(c4178dMo3554x, "hdrmeta.getProperty(HDR_…MAP_NAMESPACE, \"Version\")");
            if (AbstractC6405j.m14274b(c4178dMo3554x.m11577a().toString(), BuildConfig.VERSION_NAME)) {
                Log.d(XMPParser.INSTANCE.getTAG$motionphoto_utils_ex_v1_3_20_release(), "Success to find gainmap");
                return c9419fM18547b;
            }
            Log.w(XMPParser.INSTANCE.getTAG$motionphoto_utils_ex_v1_3_20_release(), "Fail to get gainmap prop");
            return null;
        } catch (NullPointerException | C8914b unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XMPMeta recomposeXMP(XMPMeta xMPMeta, MimeType mimeType) throws C8914b {
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/camera/", "GCamera");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/", "Container");
        c0726b0.m2252f0("http://ns.google.com/photos/1.0/container/item/", "Item");
        c0726b0.m2252f0(Constants.HDR_GAINMAP_NAMESPACE, "hdrgm");
        C9419f c9419f = new C9419f();
        c9419f.m18544d(Constants.HDR_GAINMAP_NAMESPACE, "Version", xMPMeta.mo3554x(Constants.HDR_GAINMAP_NAMESPACE, "Version").m11577a());
        C10050d c10050d = new C10050d();
        c10050d.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d2 = new C10050d();
        c10050d2.m19314e(256, true);
        c9419f.m18542a(c10050d, c10050d2);
        C10050d c10050d3 = new C10050d();
        c10050d3.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        C10050d c10050d4 = new C10050d();
        c10050d4.m19314e(256, true);
        c9419f.m18542a(c10050d3, c10050d4);
        String strM19441g = AbstractC10177l0.m19441g(AbstractC11674b8.m20959a(1), "/Container:Item");
        c9419f.m18545e(strM19441g, "Mime", mimeType.getValue());
        c9419f.m18545e(strM19441g, "Semantic", "Primary");
        C4178d c4178dMo3553j = xMPMeta.mo3553j(strM19441g, "Length");
        if (c4178dMo3553j != null) {
            c9419f.m18545e(strM19441g, "Length", c4178dMo3553j.m11577a().toString());
        }
        C4178d c4178dMo3553j2 = xMPMeta.mo3553j(strM19441g, "Padding");
        if (c4178dMo3553j2 != null) {
            c9419f.m18545e(strM19441g, "Padding", c4178dMo3553j2.m11577a().toString());
        }
        String str = AbstractC11674b8.m20959a(2) + "/Container:Item";
        c9419f.m18545e(str, "Semantic", "Gainmap");
        c9419f.m18545e(str, "Mime", mimeType.getValue());
        C4178d c4178dMo3553j3 = xMPMeta.mo3553j(str, "Length");
        if (c4178dMo3553j3 != null) {
            c9419f.m18545e(str, "Length", c4178dMo3553j3.m11577a().toString());
        }
        c9419f.m18545e(str, "Padding", "0");
        return c9419f;
    }
}
