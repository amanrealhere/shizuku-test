package p291ln;

import com.google.protobuf.C1757a4;
import com.google.protobuf.C1890l4;
import com.google.protobuf.C1964r6;

/* JADX INFO: renamed from: ln.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6788y {

    /* JADX INFO: renamed from: a */
    public static final C1757a4 f29517a;

    /* JADX INFO: renamed from: b */
    public static final C1964r6 f29518b;

    /* JADX INFO: renamed from: c */
    public static final C1757a4 f29519c;

    /* JADX INFO: renamed from: d */
    public static final C1964r6 f29520d;

    /* JADX INFO: renamed from: e */
    public static final C1757a4 f29521e;

    /* JADX INFO: renamed from: f */
    public static final C1964r6 f29522f;

    /* JADX INFO: renamed from: g */
    public static final C1757a4 f29523g;

    /* JADX INFO: renamed from: h */
    public static final C1964r6 f29524h;

    /* JADX INFO: renamed from: i */
    public static final C1757a4 f29525i;

    /* JADX INFO: renamed from: j */
    public static final C1964r6 f29526j;

    /* JADX INFO: renamed from: k */
    public static final C1757a4 f29527k;

    /* JADX INFO: renamed from: l */
    public static final C1964r6 f29528l;

    /* JADX INFO: renamed from: m */
    public static final C1757a4 f29529m;

    /* JADX INFO: renamed from: n */
    public static final C1964r6 f29530n;

    /* JADX INFO: renamed from: o */
    public static final C1757a4 f29531o;

    /* JADX INFO: renamed from: p */
    public static final C1964r6 f29532p;

    /* JADX INFO: renamed from: q */
    public static final C1757a4 f29533q;

    /* JADX INFO: renamed from: r */
    public static final C1964r6 f29534r;

    /* JADX INFO: renamed from: s */
    public static final C1757a4 f29535s;

    /* JADX INFO: renamed from: t */
    public static final C1964r6 f29536t;

    /* JADX INFO: renamed from: u */
    public static final C1757a4 f29537u;

    /* JADX INFO: renamed from: v */
    public static final C1964r6 f29538v;

    /* JADX INFO: renamed from: w */
    public static final C1757a4 f29539w;

    /* JADX INFO: renamed from: x */
    public static final C1964r6 f29540x;

    static {
        C1890l4 c1890l4M4261n = C1890l4.m4261n(new String[]{"\n\u0010scs_vision.proto\u0012\nscs.vision\"°\u0003\n\u0010ScsVisionRequest\u0012.\n\u0007editing\u0018\u0001 \u0001(\u000b2\u001b.scs.vision.EditDataRequestH\u0000\u00123\n\tupscaling\u0018\u0002 \u0001(\u000b2\u001e.scs.vision.UpScaleDataRequestH\u0000\u00123\n\nscribbling\u0018\u0004 \u0001(\u000b2\u001d.scs.vision.ScribblingRequestH\u0000\u00122\n\bportrait\u0018\u0005 \u0001(\u000b2\u001e.scs.vision.GenPortraitRequestH\u0000\u0012.\n\u0007drawing\u0018\u0006 \u0001(\u000b2\u001b.scs.vision.DrawDataRequestH\u0000\u0012G\n\u0015sketch_guided_editing\u0018\n \u0001(\u000b2&.scs.vision.SketchGuidedEditingRequestH\u0000\u0012;\n\u000fsketch_to_image\u0018\u000b \u0001(\u000b2 .scs.vision.SketchToImageRequestH\u0000\u0012\u0010\n\u0006cancel\u0018\u0003 \u0001(\bH\u0000B\u0006\n\u0004type\"\u008b\u0002\n\u0014SketchToImageRequest\u0012'\n\fsketch_image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012.\n\u0013prompt_sketch_image\u0018\u0003 \u0001(\u000b2\u0011.scs.vision.Image\u0012:\n\u0016follow_sketch_strength\u0018\u0007 \u0001(\u000e2\u001a.scs.vision.SketchStrength\u0012\r\n\u0005style\u0018\u0002 \u0001(\t\u0012\u0019\n\fsample_count\u0018\u0005 \u0001(\u0005H\u0000\u0088\u0001\u0001\u0012#\n\u0004type\u0018\u0006 \u0001(\u000e2\u0015.scs.vision.LevelTypeB\u000f\n\r_sample_count\"\u0082\u0003\n\u001aSketchGuidedEditingRequest\u0012'\n\fsketch_image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012%\n\nbase_image\u0018\u0002 \u0001(\u000b2\u0011.scs.vision.Image\u0012%\n\nmask_image\u0018\u0003 \u0001(\u000b2\u0011.scs.vision.Image\u00127\n\u0017assistance_sketch_image\u0018\u0004 \u0001(\u000b2\u0011.scs.vision.ImageH\u0000\u0088\u0001\u0001\u00121\n\u0011safety_full_image\u0018\u0007 \u0001(\u000b2\u0011.scs.vision.ImageH\u0001\u0088\u0001\u0001\u0012\u0019\n\fsample_count\u0018\u0005 \u0001(\u0005H\u0002\u0088\u0001\u0001\u0012#\n\u0004type\u0018\u0006 \u0001(\u000e2\u0015.scs.vision.LevelTypeB\u001a\n\u0018_assistance_sketch_imageB\u0014\n\u0012_safety_full_imageB\u000f\n\r_sample_count\"D\n\u0011ScsVisionResponse\u0012/\n\rdata_response\u0018\u0001 \u0001(\u000b2\u0018.scs.vision.DataResponse\"¶\u0001\n\u000fEditDataRequest\u0012%\n\nbase_image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012%\n\nmask_image\u0018\u0002 \u0001(\u000b2\u0011.scs.vision.Image\u0012\u0019\n\fsample_count\u0018\u0003 \u0001(\u0005H\u0000\u0088\u0001\u0001\u0012)\n\nedit_debug\u0018\u0004 \u0003(\u000b2\u0015.scs.vision.EditDebugB\u000f\n\r_sample_count\"D\n\tEditDebug\u0012#\n\u0004mode\u0018\u0001 \u0001(\u000e2\u0015.scs.vision.DebugMode\u0012\u0012\n\nparameters\u0018\u0002 \u0001(\t\"p\n\u0012UpScaleDataRequest\u0012 \n\u0005image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012\f\n\u0004mode\u0018\u0002 \u0001(\t\u0012\u0019\n\fsample_count\u0018\u0003 \u0001(\u0005H\u0000\u0088\u0001\u0001B\u000f\n\r_sample_count\"Ì\u0001\n\u0011ScribblingRequest\u0012 \n\u0005image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012\r\n\u0005style\u0018\u0002 \u0001(\t\u0012:\n\u0016follow_sketch_strength\u0018\u0005 \u0001(\u000e2\u001a.scs.vision.SketchStrength\u0012\u0013\n\u0006prompt\u0018\u0003 \u0001(\tH\u0000\u0088\u0001\u0001\u0012\u0019\n\fsample_count\u0018\u0004 \u0001(\u0005H\u0001\u0088\u0001\u0001B\t\n\u0007_promptB\u000f\n\r_sample_count\"E\n\u0012GenPortraitRequest\u0012 \n\u0005image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012\r\n\u0005style\u0018\u0002 \u0001(\t\"Ö\u0001\n\u000fDrawDataRequest\u0012%\n\nbase_image\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u0012%\n\nmask_image\u0018\u0002 \u0001(\u000b2\u0011.scs.vision.Image\u0012\u0013\n\u0006prompt\u0018\u0003 \u0001(\tH\u0000\u0088\u0001\u0001\u0012\u0019\n\fsample_count\u0018\u0004 \u0001(\u0005H\u0001\u0088\u0001\u0001\u0012)\n\nedit_debug\u0018\u0005 \u0003(\u000b2\u0015.scs.vision.EditDebugB\t\n\u0007_promptB\u000f\n\r_sample_count\"Ð\u0001\n\fDataResponse\u0012!\n\u0006result\u0018\u0001 \u0001(\u000b2\u0011.scs.vision.Image\u00123\n\u0013patching_mask_image\u0018\u0003 \u0001(\u000b2\u0011.scs.vision.ImageH\u0000\u0088\u0001\u0001\u0012\u0019\n\fimage_number\u0018\u0002 \u0001(\u0005H\u0001\u0088\u0001\u0001\u0012\u0016\n\tdebug_log\u0018\n \u0001(\tH\u0002\u0088\u0001\u0001B\u0016\n\u0014_patching_mask_imageB\u000f\n\r_image_numberB\f\n\n_debug_log\"|\n\u0005Image\u0012\u000e\n\u0004data\u0018\u0001 \u0001(\tH\u0000\u0012\u0013\n\tbyte_data\u0018\u0004 \u0001(\fH\u0000\u0012\u0012\n\u0005index\u0018\u0002 \u0001(\u0005H\u0001\u0088\u0001\u0001\u0012\u0018\n\u000btotal_index\u0018\u0003 \u0001(\u0005H\u0002\u0088\u0001\u0001B\u0006\n\u0004typeB\b\n\u0006_indexB\u000e\n\f_total_index*&\n\u000eSketchStrength\u0012\n\n\u0006STRONG\u0010\u0000\u0012\b\n\u0004WEAK\u0010\u0001*'\n\tLevelType\u0012\r\n\tIN_DETAIL\u0010\u0000\u0012\u000b\n\u0007BRIEFLY\u0010\u0001*,\n\tDebugMode\u0012\u0007\n\u0003ADD\u0010\u0000\u0012\n\n\u0006APPEND\u0010\u0001\u0012\n\n\u0006REMOVE\u0010\u00022®\u0001\n\tScsVision\u0012R\n\u000fScsVisionStream\u0012\u001c.scs.vision.ScsVisionRequest\u001a\u001d.scs.vision.ScsVisionResponse(\u00010\u0001\u0012M\n\u000eScsVisionUnary\u0012\u001c.scs.vision.ScsVisionRequest\u001a\u001d.scs.vision.ScsVisionResponseB\u001a\n\u0016com.samsung.scs.visionP\u0001b\u0006proto3"}, new C1890l4[0]);
        C1757a4 c1757a4 = (C1757a4) c1890l4M4261n.m4263m().get(0);
        f29517a = c1757a4;
        f29518b = new C1964r6(c1757a4, new String[]{"Editing", "Upscaling", "Scribbling", "Portrait", "Drawing", "SketchGuidedEditing", "SketchToImage", "Cancel", "Type"});
        C1757a4 c1757a5 = (C1757a4) c1890l4M4261n.m4263m().get(1);
        f29519c = c1757a5;
        f29520d = new C1964r6(c1757a5, new String[]{"SketchImage", "PromptSketchImage", "FollowSketchStrength", "Style", "SampleCount", "Type"});
        C1757a4 c1757a6 = (C1757a4) c1890l4M4261n.m4263m().get(2);
        f29521e = c1757a6;
        f29522f = new C1964r6(c1757a6, new String[]{"SketchImage", "BaseImage", "MaskImage", "AssistanceSketchImage", "SafetyFullImage", "SampleCount", "Type"});
        C1757a4 c1757a7 = (C1757a4) c1890l4M4261n.m4263m().get(3);
        f29523g = c1757a7;
        f29524h = new C1964r6(c1757a7, new String[]{"DataResponse"});
        C1757a4 c1757a8 = (C1757a4) c1890l4M4261n.m4263m().get(4);
        f29525i = c1757a8;
        f29526j = new C1964r6(c1757a8, new String[]{"BaseImage", "MaskImage", "SampleCount", "EditDebug"});
        C1757a4 c1757a9 = (C1757a4) c1890l4M4261n.m4263m().get(5);
        f29527k = c1757a9;
        f29528l = new C1964r6(c1757a9, new String[]{"Mode", "Parameters"});
        C1757a4 c1757a10 = (C1757a4) c1890l4M4261n.m4263m().get(6);
        f29529m = c1757a10;
        f29530n = new C1964r6(c1757a10, new String[]{"Image", "Mode", "SampleCount"});
        C1757a4 c1757a11 = (C1757a4) c1890l4M4261n.m4263m().get(7);
        f29531o = c1757a11;
        f29532p = new C1964r6(c1757a11, new String[]{"Image", "Style", "FollowSketchStrength", "Prompt", "SampleCount"});
        C1757a4 c1757a12 = (C1757a4) c1890l4M4261n.m4263m().get(8);
        f29533q = c1757a12;
        f29534r = new C1964r6(c1757a12, new String[]{"Image", "Style"});
        C1757a4 c1757a13 = (C1757a4) c1890l4M4261n.m4263m().get(9);
        f29535s = c1757a13;
        f29536t = new C1964r6(c1757a13, new String[]{"BaseImage", "MaskImage", "Prompt", "SampleCount", "EditDebug"});
        C1757a4 c1757a14 = (C1757a4) c1890l4M4261n.m4263m().get(10);
        f29537u = c1757a14;
        f29538v = new C1964r6(c1757a14, new String[]{"Result", "PatchingMaskImage", "ImageNumber", "DebugLog"});
        C1757a4 c1757a15 = (C1757a4) c1890l4M4261n.m4263m().get(11);
        f29539w = c1757a15;
        f29540x = new C1964r6(c1757a15, new String[]{"Data", "ByteData", "Index", "TotalIndex", "Type"});
    }
}
