package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

@Immutable
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c  reason: collision with root package name */
    private final int f4319c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4320d;

    /* renamed from: k0  reason: collision with root package name */
    private final long f4321k0;

    /* renamed from: k1  reason: collision with root package name */
    private final long f4322k1;

    public static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* renamed from: b  reason: collision with root package name */
        private long f4323b = 0;

        /* renamed from: c  reason: collision with root package name */
        private final int f4324c;

        /* renamed from: d  reason: collision with root package name */
        private final int f4325d;
        private long finalM = 0;

        /* renamed from: v0  reason: collision with root package name */
        private long f4326v0;

        /* renamed from: v1  reason: collision with root package name */
        private long f4327v1;
        private long v2;
        private long v3;

        public SipHasher(int i2, int i3, long j2, long j3) {
            super(8);
            this.f4324c = i2;
            this.f4325d = i3;
            this.f4326v0 = 8317987319222330741L ^ j2;
            this.f4327v1 = 7237128888997146477L ^ j3;
            this.v2 = 7816392313619706465L ^ j2;
            this.v3 = 8387220255154660723L ^ j3;
        }

        private void processM(long j2) {
            this.v3 ^= j2;
            sipRound(this.f4324c);
            this.f4326v0 = j2 ^ this.f4326v0;
        }

        private void sipRound(int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = this.f4326v0;
                long j3 = this.f4327v1;
                this.f4326v0 = j2 + j3;
                this.v2 += this.v3;
                this.f4327v1 = Long.rotateLeft(j3, 13);
                long rotateLeft = Long.rotateLeft(this.v3, 16);
                long j4 = this.f4327v1;
                long j5 = this.f4326v0;
                this.f4327v1 = j4 ^ j5;
                this.v3 = rotateLeft ^ this.v2;
                long rotateLeft2 = Long.rotateLeft(j5, 32);
                long j6 = this.v2;
                long j7 = this.f4327v1;
                this.v2 = j6 + j7;
                this.f4326v0 = rotateLeft2 + this.v3;
                this.f4327v1 = Long.rotateLeft(j7, 17);
                long rotateLeft3 = Long.rotateLeft(this.v3, 21);
                long j8 = this.f4327v1;
                long j9 = this.v2;
                this.f4327v1 = j8 ^ j9;
                this.v3 = rotateLeft3 ^ this.f4326v0;
                this.v2 = Long.rotateLeft(j9, 32);
            }
        }

        public HashCode makeHash() {
            long j2 = this.finalM ^ (this.f4323b << 56);
            this.finalM = j2;
            processM(j2);
            this.v2 ^= 255;
            sipRound(this.f4325d);
            return HashCode.fromLong(((this.f4326v0 ^ this.f4327v1) ^ this.v2) ^ this.v3);
        }

        public void process(ByteBuffer byteBuffer) {
            this.f4323b += 8;
            processM(byteBuffer.getLong());
        }

        public void processRemaining(ByteBuffer byteBuffer) {
            this.f4323b += (long) byteBuffer.remaining();
            int i2 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i2;
                i2 += 8;
            }
        }
    }

    public SipHashFunction(int i2, int i3, long j2, long j3) {
        boolean z2 = false;
        Preconditions.checkArgument(i2 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i2);
        Preconditions.checkArgument(i3 > 0 ? true : z2, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i3);
        this.f4319c = i2;
        this.f4320d = i3;
        this.f4321k0 = j2;
        this.f4322k1 = j3;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f4319c == sipHashFunction.f4319c && this.f4320d == sipHashFunction.f4320d && this.f4321k0 == sipHashFunction.f4321k0 && this.f4322k1 == sipHashFunction.f4322k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f4319c) ^ this.f4320d)) ^ this.f4321k0) ^ this.f4322k1);
    }

    public Hasher newHasher() {
        return new SipHasher(this.f4319c, this.f4320d, this.f4321k0, this.f4322k1);
    }

    public String toString() {
        return "Hashing.sipHash" + this.f4319c + "" + this.f4320d + "(" + this.f4321k0 + ", " + this.f4322k1 + ")";
    }
}
