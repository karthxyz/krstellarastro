package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

@GwtIncompatible
class AppendableWriter extends Writer {
    private boolean closed;
    private final Appendable target;

    public AppendableWriter(Appendable appendable) {
        this.target = (Appendable) Preconditions.checkNotNull(appendable);
    }

    private void checkNotClosed() {
        if (this.closed) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    public Writer append(char c3) {
        checkNotClosed();
        this.target.append(c3);
        return this;
    }

    public void close() {
        this.closed = true;
        Appendable appendable = this.target;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    public void flush() {
        checkNotClosed();
        Appendable appendable = this.target;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    public void write(int i2) {
        checkNotClosed();
        this.target.append((char) i2);
    }

    public Writer append(CharSequence charSequence) {
        checkNotClosed();
        this.target.append(charSequence);
        return this;
    }

    public void write(String str) {
        checkNotClosed();
        this.target.append(str);
    }

    public Writer append(CharSequence charSequence, int i2, int i3) {
        checkNotClosed();
        this.target.append(charSequence, i2, i3);
        return this;
    }

    public void write(String str, int i2, int i3) {
        checkNotClosed();
        this.target.append(str, i2, i3 + i2);
    }

    public void write(char[] cArr, int i2, int i3) {
        checkNotClosed();
        this.target.append(new String(cArr, i2, i3));
    }
}
