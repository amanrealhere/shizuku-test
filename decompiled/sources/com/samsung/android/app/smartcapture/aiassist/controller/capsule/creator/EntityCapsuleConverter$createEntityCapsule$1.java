package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/EntityCapsule;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter$createEntityCapsule$1", m18691f = "EntityCapsuleConverter.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class EntityCapsuleConverter$createEntityCapsule$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EntityCapsuleConverter f10965e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f10966f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Pair f10967s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityCapsuleConverter$createEntityCapsule$1(EntityCapsuleConverter entityCapsuleConverter, String str, Pair pair, Continuation continuation) {
        super(2, continuation);
        this.f10965e = entityCapsuleConverter;
        this.f10966f = str;
        this.f10967s = pair;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new EntityCapsuleConverter$createEntityCapsule$1(this.f10965e, this.f10966f, this.f10967s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EntityCapsuleConverter$createEntityCapsule$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0223  */
    /* JADX WARN: Code duplicated, block: B:101:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x022e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0230  */
    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0240  */
    /* JADX WARN: Code duplicated, block: B:114:0x0263  */
    /* JADX WARN: Code duplicated, block: B:122:0x0279  */
    /* JADX WARN: Code duplicated, block: B:125:0x029f  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x0310  */
    /* JADX WARN: Code duplicated, block: B:145:0x0331  */
    /* JADX WARN: Code duplicated, block: B:147:0x033e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0340  */
    /* JADX WARN: Code duplicated, block: B:150:0x0343  */
    /* JADX WARN: Code duplicated, block: B:151:0x0346  */
    /* JADX WARN: Code duplicated, block: B:153:0x0351  */
    /* JADX WARN: Code duplicated, block: B:157:0x0358  */
    /* JADX WARN: Code duplicated, block: B:160:0x035d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0363  */
    /* JADX WARN: Code duplicated, block: B:164:0x0366  */
    /* JADX WARN: Code duplicated, block: B:167:0x0371  */
    /* JADX WARN: Code duplicated, block: B:176:0x0387  */
    /* JADX WARN: Code duplicated, block: B:181:0x0392 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0393  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e1 A[LOOP:7: B:189:0x03db->B:191:0x03e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x032b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x037b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x036b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x03aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01db  */
    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0202  */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0217  */
    /* JADX WARN: Code duplicated, block: B:97:0x021a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x0304: PHI (r3 I:??) = (r3v2 java.lang.Object), (r3v8 java.lang.Object) binds: [B:134:0x0302, B:199:0x0304] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x02f9: CHECK_CAST (com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.EntityCapsuleConverter$createEntityCapsule$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
