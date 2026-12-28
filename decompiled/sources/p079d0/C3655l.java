package p079d0;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6413r;
import p042c2.C1439j0;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7056j0;
import p333o1.AbstractC7764c;
import p333o1.C7763b;
import p333o1.C7767f;
import p333o1.InterfaceC7765d;
import p522w9.AbstractC11151kc;

/* JADX INFO: renamed from: d0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3655l extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19681b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f19682c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f19683d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19684e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19685f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3655l(long j11, ByteBuffer byteBuffer, long j12, C6413r c6413r) {
        super(1);
        this.f19682c = j11;
        this.f19684e = byteBuffer;
        this.f19683d = j12;
        this.f19685f = c6413r;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19681b) {
            case 0:
                C1439j0 c1439j0 = (C1439j0) obj;
                c1439j0.m3203a();
                AbstractC7044d0 abstractC7044d0 = (AbstractC7044d0) this.f19684e;
                AbstractC7764c abstractC7764c = (AbstractC7764c) this.f19685f;
                long j11 = (104 & 2) != 0 ? 0L : this.f19682c;
                long jM16448F = (104 & 4) != 0 ? InterfaceC7765d.m16448F(c1439j0.f5805a.mo3204c(), j11) : this.f19683d;
                float f11 = (104 & 8) != 0 ? 1.0f : 0.0f;
                if ((104 & 16) != 0) {
                    abstractC7764c = C7767f.f32519b;
                }
                C7763b c7763b = c1439j0.f5805a;
                c7763b.f32514a.f32512c.mo15251i(C6518c.m14522d(j11), C6518c.m14523e(j11), C6521f.m14539d(jM16448F) + C6518c.m14522d(j11), C6521f.m14537b(jM16448F) + C6518c.m14523e(j11), c7763b.m16445d(abstractC7044d0, abstractC7764c, f11, null, 3, 1));
                break;
            default:
                ByteBuffer nioBuffer = (ByteBuffer) obj;
                ByteBuffer byteBuffer = (ByteBuffer) this.f19684e;
                AbstractC6405j.m14278f(nioBuffer, "nioBuffer");
                if (nioBuffer.remaining() > 0) {
                    ByteBuffer byteBufferDuplicate = nioBuffer.duplicate();
                    AbstractC6405j.m14275c(byteBufferDuplicate);
                    byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) 0));
                    int iLimit = byteBufferDuplicate.limit();
                    long jLimit = byteBuffer.limit();
                    long j12 = this.f19683d;
                    byteBufferDuplicate.limit((int) Math.min(byteBufferDuplicate.limit(), Math.min(this.f19682c, jLimit - j12)));
                    ((C6413r) this.f19685f).f28153a = byteBufferDuplicate.remaining();
                    AbstractC11151kc.m20442b(byteBufferDuplicate, byteBuffer, (int) j12);
                    byteBufferDuplicate.limit(iLimit);
                }
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3655l(C7056j0 c7056j0, long j11, long j12, AbstractC7764c abstractC7764c) {
        super(1);
        this.f19684e = c7056j0;
        this.f19682c = j11;
        this.f19683d = j12;
        this.f19685f = abstractC7764c;
    }
}
