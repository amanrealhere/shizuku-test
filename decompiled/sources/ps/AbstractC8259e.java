package ps;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import io.ktor.utils.p222io.internal.C5764i;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6843a;
import mt.C7308b;
import p247jt.AbstractC6191b;
import p268kt.AbstractC6436a;
import p404qs.AbstractC8695i;
import p522w9.AbstractC11151kc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import p522w9.AbstractC11391xa;
import p566xx.AbstractC12151a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ps.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8259e {

    /* JADX INFO: renamed from: a */
    public static final C8255a f34803a = new C8255a(SpenSettingSelectionInfo.FIND_TYPE_TABLE);

    /* JADX INFO: renamed from: b */
    public static final byte[] f34804b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f34805c;

    static {
        byte[] bArrM14322c;
        byte[] bArrM14322c2;
        Charset charset = AbstractC12151a.f46090a;
        if (AbstractC6405j.m14274b(charset, charset)) {
            bArrM14322c = "\r\n".getBytes(charset);
            AbstractC6405j.m14277e(bArrM14322c, "getBytes(...)");
        } else {
            CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
            AbstractC6405j.m14277e(charsetEncoderNewEncoder, "charset.newEncoder()");
            bArrM14322c = AbstractC6436a.m14322c(charsetEncoderNewEncoder, "\r\n", 2);
        }
        f34804b = bArrM14322c;
        if (AbstractC6405j.m14274b(charset, charset)) {
            bArrM14322c2 = "0\r\n\r\n".getBytes(charset);
            AbstractC6405j.m14277e(bArrM14322c2, "getBytes(...)");
        } else {
            CharsetEncoder charsetEncoderNewEncoder2 = charset.newEncoder();
            AbstractC6405j.m14277e(charsetEncoderNewEncoder2, "charset.newEncoder()");
            bArrM14322c2 = AbstractC6436a.m14322c(charsetEncoderNewEncoder2, "0\r\n\r\n", 5);
        }
        f34805c = bArrM14322c2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de A[Catch: all -> 0x0047, PHI: r1 r3 r8 r11 r13 r15 r16
      0x00de: PHI (r1v6 ps.b) = (r1v7 ps.b), (r1v2 ps.b) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r3v5 java.lang.StringBuilder) = (r3v6 java.lang.StringBuilder), (r3v14 java.lang.StringBuilder) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r8v3 long) = (r8v5 long), (r8v11 long) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r11v3 long) = (r11v5 long), (r11v11 long) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r13v2 io.ktor.utils.io.h0) = (r13v3 io.ktor.utils.io.h0), (r13v7 io.ktor.utils.io.h0) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r15v2 io.ktor.utils.io.k0) = (r15v3 io.ktor.utils.io.k0), (r15v7 io.ktor.utils.io.k0) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r16v2 long) = (r16v3 long), (r16v7 long) binds: [B:45:0x00db, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5 A[Catch: all -> 0x0047, PHI: r1 r3 r8 r11 r13 r15 r16
      0x00e5: PHI (r1v4 ps.b) = (r1v6 ps.b), (r1v7 ps.b) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r3v3 java.lang.StringBuilder) = (r3v5 java.lang.StringBuilder), (r3v6 java.lang.StringBuilder) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r8v1 long) = (r8v3 long), (r8v5 long) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r11v1 long) = (r11v4 long), (r11v5 long) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r13v0 io.ktor.utils.io.h0) = (r13v2 io.ktor.utils.io.h0), (r13v3 io.ktor.utils.io.h0) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r15v1 io.ktor.utils.io.k0) = (r15v2 io.ktor.utils.io.k0), (r15v3 io.ktor.utils.io.k0) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r16v1 long) = (r16v2 long), (r16v3 long) binds: [B:47:0x00de, B:43:0x00c9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0116 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #0 {all -> 0x0135, blocks: (B:52:0x010e, B:54:0x0116, B:28:0x0086, B:61:0x012d, B:62:0x0134, B:65:0x0139, B:66:0x0154), top: B:76:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:52:0x010e, B:54:0x0116, B:28:0x0086, B:61:0x012d, B:62:0x0134, B:65:0x0139, B:66:0x0154), top: B:76:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0139 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:52:0x010e, B:54:0x0116, B:28:0x0086, B:61:0x012d, B:62:0x0134, B:65:0x0139, B:66:0x0154), top: B:76:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155 A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015d A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:14:0x003a, B:32:0x00a4, B:34:0x00ac, B:36:0x00b2, B:38:0x00b8, B:44:0x00cb, B:47:0x00de, B:48:0x00e5, B:41:0x00c3, B:67:0x0155, B:68:0x015c, B:69:0x015d, B:70:0x0164, B:22:0x005e, B:25:0x006d), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0107 -> B:16:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m17352a(io.ktor.utils.p222io.InterfaceC5753h0 r20, io.ktor.utils.p222io.C5743c0 r21, su.AbstractC9529c r22) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ps.AbstractC8259e.m17352a(io.ktor.utils.io.h0, io.ktor.utils.io.c0, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00be A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #2 {all -> 0x0125, blocks: (B:59:0x00d6, B:62:0x00eb), top: B:96:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b A[Catch: all -> 0x00d2, TRY_ENTER, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0151 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x016c A[Catch: all -> 0x00d2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d2, blocks: (B:43:0x00a3, B:45:0x00b1, B:53:0x00ca, B:55:0x00ce, B:48:0x00b9, B:49:0x00be, B:80:0x014b, B:82:0x0151, B:86:0x016c), top: B:94:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011e, code lost:
    
        if (r0 == r2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0162, code lost:
    
        if (r0 == r2) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [ps.c, su.c] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v1, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [ps.c] */
    /* JADX WARN: Type inference failed for: r1v14, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ps.c] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ps.c] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [io.ktor.utils.io.h0] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [lt.a] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v6, types: [lt.a] */
    /* JADX WARN: Type inference failed for: r3v7, types: [ps.c, su.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x011e -> B:29:0x0064). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m17353b(InterfaceC5793k0 interfaceC5793k0, C5743c0 c5743c0, AbstractC9529c abstractC9529c) throws Throwable {
        ?? c8257c;
        ?? r5;
        ?? r13;
        InterfaceC5753h0 interfaceC5753h0;
        InterfaceC5753h0 interfaceC5753h1;
        InterfaceC5753h0 interfaceC5753h2;
        ?? r1;
        ?? r14;
        InterfaceC5753h0 interfaceC5753h3;
        InterfaceC5753h0 interfaceC5753h4;
        AbstractC6843a abstractC6843a;
        ?? r11;
        int iIntValue;
        InterfaceC5753h0 interfaceC5753h5;
        InterfaceC5753h0 interfaceC5753h6;
        ?? r12;
        ?? r15;
        AbstractC6843a abstractC6843a2;
        AbstractC6843a abstractC6843a3;
        ByteBuffer byteBuffer;
        long j11;
        long j12;
        C5743c0 c5743c1;
        C5764i c5764i;
        Object objM20652b;
        C7308b c7308bM13354b;
        Throwable thM13337u;
        ?? r16;
        InterfaceC5753h0 interfaceC5753h7;
        ?? r17;
        ?? r18;
        if (abstractC9529c instanceof C8257c) {
            C8257c c8257c2 = (C8257c) abstractC9529c;
            int i11 = c8257c2.f34792M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8257c2.f34792M = i11 - Integer.MIN_VALUE;
                c8257c = c8257c2;
            } else {
                c8257c = new C8257c(abstractC9529c);
            }
        } else {
            c8257c = new C8257c(abstractC9529c);
        }
        Object objM17354c = c8257c.f34791L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r19 = c8257c.f34792M;
        int i12 = 1;
        try {
            try {
                if (r19 == 0) {
                    AbstractC11267qe.m20542b(objM17354c);
                    interfaceC5753h2 = c5743c0;
                    r1 = c8257c;
                    c8257c = interfaceC5793k0;
                    c5743c1 = (C5743c0) interfaceC5753h2;
                    if (c5743c1.m13339v()) {
                        thM13337u = c5743c1.m13337u();
                        if (thM13337u == null) {
                            throw thM13337u;
                        }
                        byte[] bArr = f34805c;
                        r1.f34793e = c8257c;
                        r1.f34794f = c5743c1;
                        r1.f34795s = null;
                        r1.f34790H = null;
                        r1.f34792M = 5;
                        Object objM20602b = AbstractC11355va.m20602b(c8257c, bArr, r1);
                        r18 = c8257c;
                    } else {
                        r1.f34793e = c8257c;
                        r1.f34794f = c5743c1;
                        r1.f34795s = c5743c1;
                        r1.f34790H = null;
                        r1.f34792M = i12;
                        c5764i = c5743c1.f26058g;
                        if (c5764i == null) {
                            objM20652b = AbstractC11391xa.m20652b(c5743c1, i12, r1);
                        } else {
                            c7308bM13354b = c5764i.m13354b(i12);
                            if (c7308bM13354b != null) {
                                objM20652b = c7308bM13354b;
                            } else {
                                objM20652b = AbstractC11391xa.m20653c(c5764i, i12, r1);
                            }
                        }
                        if (objM20652b == enumC9174a) {
                            Object obj = objM20652b;
                            r12 = r1;
                            objM17354c = obj;
                            interfaceC5753h5 = c5743c1;
                            r15 = c8257c;
                            interfaceC5753h6 = c5743c1;
                            abstractC6843a2 = (AbstractC6843a) objM17354c;
                            if (abstractC6843a2 == null) {
                                abstractC6843a2 = C7308b.f30891l;
                            }
                            abstractC6843a3 = abstractC6843a2;
                            byteBuffer = abstractC6843a3.f29794a;
                            j11 = abstractC6843a3.f29795b;
                            j12 = abstractC6843a3.f29796c;
                            if (j12 == j11) {
                                r13 = r15;
                                c8257c = r12;
                                r19 = abstractC6843a3;
                                InterfaceC5753h0 interfaceC5753h8 = interfaceC5753h5;
                                interfaceC5753h0 = interfaceC5753h6;
                                interfaceC5753h1 = interfaceC5753h8;
                                iIntValue = 0;
                                c8257c.f34793e = r13;
                                c8257c.f34794f = interfaceC5753h0;
                                c8257c.f34795s = interfaceC5753h1;
                                c8257c.f34790H = r19;
                                c8257c.f34792M = 3;
                                Object objM20651a = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                r17 = c8257c;
                                interfaceC5753h7 = interfaceC5753h0;
                                r16 = r13;
                            } else {
                                r12.f34793e = r15;
                                r12.f34794f = interfaceC5753h6;
                                r12.f34795s = interfaceC5753h5;
                                r12.f34790H = abstractC6843a3;
                                r12.f34792M = 2;
                                objM17354c = m17354c(r15, byteBuffer, (int) j11, (int) j12, r12);
                                if (objM17354c != enumC9174a) {
                                    r14 = r15;
                                    r11 = r12;
                                    abstractC6843a = abstractC6843a3;
                                    InterfaceC5753h0 interfaceC5753h9 = interfaceC5753h5;
                                    interfaceC5753h3 = interfaceC5753h6;
                                    interfaceC5753h4 = interfaceC5753h9;
                                    iIntValue = ((Number) objM17354c).intValue();
                                    c8257c = r11;
                                    r19 = abstractC6843a;
                                    interfaceC5753h1 = interfaceC5753h4;
                                    interfaceC5753h0 = interfaceC5753h3;
                                    r13 = r14;
                                    c8257c.f34793e = r13;
                                    c8257c.f34794f = interfaceC5753h0;
                                    c8257c.f34795s = interfaceC5753h1;
                                    c8257c.f34790H = r19;
                                    c8257c.f34792M = 3;
                                    Object objM20651a2 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                    r17 = c8257c;
                                    interfaceC5753h7 = interfaceC5753h0;
                                    r16 = r13;
                                }
                            }
                        }
                    }
                    return enumC9174a;
                }
                try {
                    if (r19 == 1) {
                        InterfaceC5753h0 interfaceC5753h10 = (InterfaceC5753h0) c8257c.f34795s;
                        InterfaceC5753h0 interfaceC5753h11 = c8257c.f34794f;
                        InterfaceC5793k0 interfaceC5793k1 = c8257c.f34793e;
                        try {
                            AbstractC11267qe.m20542b(objM17354c);
                            r12 = c8257c;
                            r15 = interfaceC5793k1;
                            interfaceC5753h5 = interfaceC5753h10;
                            interfaceC5753h6 = interfaceC5753h11;
                            abstractC6843a2 = (AbstractC6843a) objM17354c;
                            if (abstractC6843a2 == null) {
                                abstractC6843a2 = C7308b.f30891l;
                            }
                            abstractC6843a3 = abstractC6843a2;
                            byteBuffer = abstractC6843a3.f29794a;
                            j11 = abstractC6843a3.f29795b;
                            j12 = abstractC6843a3.f29796c;
                            if (j12 == j11) {
                                r13 = r15;
                                c8257c = r12;
                                r19 = abstractC6843a3;
                                InterfaceC5753h0 interfaceC5753h12 = interfaceC5753h5;
                                interfaceC5753h0 = interfaceC5753h6;
                                interfaceC5753h1 = interfaceC5753h12;
                                iIntValue = 0;
                                c8257c.f34793e = r13;
                                c8257c.f34794f = interfaceC5753h0;
                                c8257c.f34795s = interfaceC5753h1;
                                c8257c.f34790H = r19;
                                c8257c.f34792M = 3;
                                Object objM20651a3 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                r17 = c8257c;
                                interfaceC5753h7 = interfaceC5753h0;
                                r16 = r13;
                            } else {
                                r12.f34793e = r15;
                                r12.f34794f = interfaceC5753h6;
                                r12.f34795s = interfaceC5753h5;
                                r12.f34790H = abstractC6843a3;
                                r12.f34792M = 2;
                                objM17354c = m17354c(r15, byteBuffer, (int) j11, (int) j12, r12);
                                if (objM17354c != enumC9174a) {
                                    r14 = r15;
                                    r11 = r12;
                                    abstractC6843a = abstractC6843a3;
                                    InterfaceC5753h0 interfaceC5753h13 = interfaceC5753h5;
                                    interfaceC5753h3 = interfaceC5753h6;
                                    interfaceC5753h4 = interfaceC5753h13;
                                    iIntValue = ((Number) objM17354c).intValue();
                                    c8257c = r11;
                                    r19 = abstractC6843a;
                                    interfaceC5753h1 = interfaceC5753h4;
                                    interfaceC5753h0 = interfaceC5753h3;
                                    r13 = r14;
                                    c8257c.f34793e = r13;
                                    c8257c.f34794f = interfaceC5753h0;
                                    c8257c.f34795s = interfaceC5753h1;
                                    c8257c.f34790H = r19;
                                    c8257c.f34792M = 3;
                                    Object objM20651a4 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                    r17 = c8257c;
                                    interfaceC5753h7 = interfaceC5753h0;
                                    r16 = r13;
                                }
                            }
                            return enumC9174a;
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = interfaceC5753h11;
                            c8257c = interfaceC5793k1;
                        }
                    } else {
                        if (r19 != 2) {
                            if (r19 != 3) {
                                if (r19 == 4) {
                                    Throwable th3 = (Throwable) c8257c.f34795s;
                                    InterfaceC5753h0 interfaceC5753h14 = c8257c.f34794f;
                                    InterfaceC5793k0 interfaceC5793k2 = c8257c.f34793e;
                                    AbstractC11267qe.m20542b(objM17354c);
                                    throw th3;
                                }
                                if (r19 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                r5 = c8257c.f34794f;
                                c8257c = c8257c.f34793e;
                                try {
                                    AbstractC11267qe.m20542b(objM17354c);
                                    r18 = c8257c;
                                    ((C5743c0) r18).m13334s(1);
                                } catch (Throwable th4) {
                                    th = th4;
                                    c8257c.mo13305b(th);
                                    ((C5743c0) r5).mo13305b(th);
                                }
                                return Unit.f28134a;
                            }
                            AbstractC6843a abstractC6843a4 = c8257c.f34790H;
                            InterfaceC5753h0 interfaceC5753h15 = c8257c.f34794f;
                            InterfaceC5793k0 interfaceC5793k3 = c8257c.f34793e;
                            AbstractC11267qe.m20542b(objM17354c);
                            r17 = c8257c;
                            interfaceC5753h7 = interfaceC5753h15;
                            r16 = interfaceC5793k3;
                            r1 = r17;
                            interfaceC5753h2 = interfaceC5753h7;
                            c8257c = r16;
                            i12 = 1;
                            c5743c1 = (C5743c0) interfaceC5753h2;
                            if (c5743c1.m13339v()) {
                                try {
                                    r1.f34793e = c8257c;
                                    r1.f34794f = c5743c1;
                                    r1.f34795s = c5743c1;
                                    r1.f34790H = null;
                                    r1.f34792M = i12;
                                    c5764i = c5743c1.f26058g;
                                    if (c5764i == null) {
                                        objM20652b = AbstractC11391xa.m20652b(c5743c1, i12, r1);
                                    } else {
                                        c7308bM13354b = c5764i.m13354b(i12);
                                        if (c7308bM13354b != null) {
                                            objM20652b = c7308bM13354b;
                                        } else {
                                            objM20652b = AbstractC11391xa.m20653c(c5764i, i12, r1);
                                        }
                                    }
                                    if (objM20652b == enumC9174a) {
                                        try {
                                            Object obj2 = objM20652b;
                                            r12 = r1;
                                            objM17354c = obj2;
                                            interfaceC5753h5 = c5743c1;
                                            r15 = c8257c;
                                            interfaceC5753h6 = c5743c1;
                                            abstractC6843a2 = (AbstractC6843a) objM17354c;
                                            if (abstractC6843a2 == null) {
                                                abstractC6843a2 = C7308b.f30891l;
                                            }
                                            abstractC6843a3 = abstractC6843a2;
                                            byteBuffer = abstractC6843a3.f29794a;
                                            j11 = abstractC6843a3.f29795b;
                                            j12 = abstractC6843a3.f29796c;
                                            if (j12 == j11) {
                                                r13 = r15;
                                                c8257c = r12;
                                                r19 = abstractC6843a3;
                                                InterfaceC5753h0 interfaceC5753h16 = interfaceC5753h5;
                                                interfaceC5753h0 = interfaceC5753h6;
                                                interfaceC5753h1 = interfaceC5753h16;
                                                iIntValue = 0;
                                                c8257c.f34793e = r13;
                                                c8257c.f34794f = interfaceC5753h0;
                                                c8257c.f34795s = interfaceC5753h1;
                                                c8257c.f34790H = r19;
                                                c8257c.f34792M = 3;
                                                Object objM20651a5 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                                r17 = c8257c;
                                                interfaceC5753h7 = interfaceC5753h0;
                                                r16 = r13;
                                            } else {
                                                r12.f34793e = r15;
                                                r12.f34794f = interfaceC5753h6;
                                                r12.f34795s = interfaceC5753h5;
                                                r12.f34790H = abstractC6843a3;
                                                r12.f34792M = 2;
                                                objM17354c = m17354c(r15, byteBuffer, (int) j11, (int) j12, r12);
                                                if (objM17354c != enumC9174a) {
                                                    r14 = r15;
                                                    r11 = r12;
                                                    abstractC6843a = abstractC6843a3;
                                                    InterfaceC5753h0 interfaceC5753h17 = interfaceC5753h5;
                                                    interfaceC5753h3 = interfaceC5753h6;
                                                    interfaceC5753h4 = interfaceC5753h17;
                                                    iIntValue = ((Number) objM17354c).intValue();
                                                    c8257c = r11;
                                                    r19 = abstractC6843a;
                                                    interfaceC5753h1 = interfaceC5753h4;
                                                    interfaceC5753h0 = interfaceC5753h3;
                                                    r13 = r14;
                                                    c8257c.f34793e = r13;
                                                    c8257c.f34794f = interfaceC5753h0;
                                                    c8257c.f34795s = interfaceC5753h1;
                                                    c8257c.f34790H = r19;
                                                    c8257c.f34792M = 3;
                                                    Object objM20651a6 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                                                    r17 = c8257c;
                                                    interfaceC5753h7 = interfaceC5753h0;
                                                    r16 = r13;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r13 = r15;
                                            c8257c = r12;
                                            r19 = abstractC6843a3;
                                            InterfaceC5753h0 interfaceC5753h18 = interfaceC5753h5;
                                            interfaceC5753h0 = interfaceC5753h6;
                                            interfaceC5753h1 = interfaceC5753h18;
                                            try {
                                                c8257c.f34793e = r13;
                                                c8257c.f34794f = interfaceC5753h0;
                                                c8257c.f34795s = th;
                                                c8257c.f34790H = null;
                                                c8257c.f34792M = 4;
                                                if (AbstractC11391xa.m20651a(interfaceC5753h1, r19, 0, c8257c) != enumC9174a) {
                                                    throw th;
                                                }
                                                return enumC9174a;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                r5 = interfaceC5753h0;
                                                c8257c = r13;
                                            }
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    r5 = c5743c1;
                                    c8257c.mo13305b(th);
                                    ((C5743c0) r5).mo13305b(th);
                                }
                            } else {
                                thM13337u = c5743c1.m13337u();
                                if (thM13337u == null) {
                                    throw thM13337u;
                                }
                                byte[] bArr2 = f34805c;
                                r1.f34793e = c8257c;
                                r1.f34794f = c5743c1;
                                r1.f34795s = null;
                                r1.f34790H = null;
                                r1.f34792M = 5;
                                Object objM20602b2 = AbstractC11355va.m20602b(c8257c, bArr2, r1);
                                r18 = c8257c;
                            }
                            return enumC9174a;
                        }
                        AbstractC6843a abstractC6843a5 = c8257c.f34790H;
                        InterfaceC5753h0 interfaceC5753h19 = (InterfaceC5753h0) c8257c.f34795s;
                        InterfaceC5753h0 interfaceC5753h20 = c8257c.f34794f;
                        InterfaceC5793k0 interfaceC5793k4 = c8257c.f34793e;
                        AbstractC11267qe.m20542b(objM17354c);
                        r11 = c8257c;
                        abstractC6843a = abstractC6843a5;
                        interfaceC5753h4 = interfaceC5753h19;
                        interfaceC5753h3 = interfaceC5753h20;
                        r14 = interfaceC5793k4;
                        iIntValue = ((Number) objM17354c).intValue();
                        c8257c = r11;
                        r19 = abstractC6843a;
                        interfaceC5753h1 = interfaceC5753h4;
                        interfaceC5753h0 = interfaceC5753h3;
                        r13 = r14;
                        c8257c.f34793e = r13;
                        c8257c.f34794f = interfaceC5753h0;
                        c8257c.f34795s = interfaceC5753h1;
                        c8257c.f34790H = r19;
                        c8257c.f34792M = 3;
                        Object objM20651a7 = AbstractC11391xa.m20651a(interfaceC5753h1, r19, iIntValue, c8257c);
                        r17 = c8257c;
                        interfaceC5753h7 = interfaceC5753h0;
                        r16 = r13;
                    }
                    c8257c.mo13305b(th);
                    ((C5743c0) r5).mo13305b(th);
                    return Unit.f28134a;
                } finally {
                    ((C5743c0) c8257c).m13334s(1);
                }
            } catch (Throwable th8) {
                th = th8;
                r5 = r19;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cb, code lost:
    
        if (p522w9.AbstractC11355va.m20602b(r8, ps.AbstractC8259e.f34804b, r0) == r1) goto L36;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m17354c(InterfaceC5793k0 interfaceC5793k0, ByteBuffer byteBuffer, int i11, int i12, AbstractC9529c abstractC9529c) {
        C8258d c8258d;
        int i13;
        ByteBuffer byteBuffer2;
        int i14;
        InterfaceC5793k0 interfaceC5793k1;
        int i15;
        Object objM13323m0;
        InterfaceC5793k0 interfaceC5793k2;
        if (abstractC9529c instanceof C8258d) {
            c8258d = (C8258d) abstractC9529c;
            int i16 = c8258d.f34799Q;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c8258d.f34799Q = i16 - Integer.MIN_VALUE;
            } else {
                c8258d = new C8258d(abstractC9529c);
            }
        } else {
            c8258d = new C8258d(abstractC9529c);
        }
        Object obj = c8258d.f34798M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i17 = c8258d.f34799Q;
        if (i17 == 0) {
            AbstractC11267qe.m20542b(obj);
            i13 = i12 - i11;
            c8258d.f34800e = interfaceC5793k0;
            c8258d.f34801f = byteBuffer;
            c8258d.f34802s = i11;
            c8258d.f34796H = i12;
            c8258d.f34797L = i13;
            c8258d.f34799Q = 1;
            if (AbstractC8695i.m17858d(interfaceC5793k0, i13, c8258d) != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i17 == 1) {
            int i18 = c8258d.f34797L;
            i12 = c8258d.f34796H;
            i11 = c8258d.f34802s;
            byteBuffer = c8258d.f34801f;
            InterfaceC5793k0 interfaceC5793k3 = c8258d.f34800e;
            AbstractC11267qe.m20542b(obj);
            i13 = i18;
            interfaceC5793k0 = interfaceC5793k3;
        } else {
            if (i17 == 2) {
                i15 = c8258d.f34797L;
                i14 = c8258d.f34796H;
                i11 = c8258d.f34802s;
                byteBuffer2 = c8258d.f34801f;
                interfaceC5793k1 = c8258d.f34800e;
                AbstractC11267qe.m20542b(obj);
                c8258d.f34800e = interfaceC5793k1;
                c8258d.f34801f = null;
                c8258d.f34802s = i15;
                c8258d.f34799Q = 3;
                C5743c0 c5743c0 = (C5743c0) interfaceC5793k1;
                c5743c0.getClass();
                ByteBuffer byteBuffer3 = AbstractC6191b.f27533a;
                objM13323m0 = c5743c0.m13323m0(AbstractC11151kc.m20443c(byteBuffer2, i11, i14 - i11), c8258d);
                if (objM13323m0 != enumC9174a) {
                    objM13323m0 = Unit.f28134a;
                }
                if (objM13323m0 != enumC9174a) {
                    interfaceC5793k2 = interfaceC5793k1;
                    c8258d.f34800e = interfaceC5793k2;
                    c8258d.f34802s = i15;
                    c8258d.f34799Q = 4;
                }
                return enumC9174a;
            }
            if (i17 == 3) {
                i15 = c8258d.f34802s;
                interfaceC5793k2 = c8258d.f34800e;
                AbstractC11267qe.m20542b(obj);
                c8258d.f34800e = interfaceC5793k2;
                c8258d.f34802s = i15;
                c8258d.f34799Q = 4;
            } else {
                if (i17 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i15 = c8258d.f34802s;
                interfaceC5793k2 = c8258d.f34800e;
                AbstractC11267qe.m20542b(obj);
            }
        }
        ((C5743c0) interfaceC5793k2).m13334s(1);
        return new Integer(i15);
        c8258d.f34800e = interfaceC5793k0;
        c8258d.f34801f = byteBuffer;
        c8258d.f34802s = i11;
        c8258d.f34796H = i12;
        c8258d.f34797L = i13;
        c8258d.f34799Q = 2;
        C5743c0 c5743c1 = (C5743c0) interfaceC5793k0;
        c5743c1.getClass();
        if (C5743c0.m13275t0(c5743c1, (short) 3338, c8258d) != enumC9174a) {
            int i19 = i12;
            byteBuffer2 = byteBuffer;
            i14 = i19;
            interfaceC5793k1 = interfaceC5793k0;
            i15 = i13;
            c8258d.f34800e = interfaceC5793k1;
            c8258d.f34801f = null;
            c8258d.f34802s = i15;
            c8258d.f34799Q = 3;
            C5743c0 c5743c2 = (C5743c0) interfaceC5793k1;
            c5743c2.getClass();
            ByteBuffer byteBuffer4 = AbstractC6191b.f27533a;
            objM13323m0 = c5743c2.m13323m0(AbstractC11151kc.m20443c(byteBuffer2, i11, i14 - i11), c8258d);
            if (objM13323m0 != enumC9174a) {
                objM13323m0 = Unit.f28134a;
            }
            if (objM13323m0 != enumC9174a) {
                interfaceC5793k2 = interfaceC5793k1;
                c8258d.f34800e = interfaceC5793k2;
                c8258d.f34802s = i15;
                c8258d.f34799Q = 4;
            }
        }
        return enumC9174a;
    }
}
