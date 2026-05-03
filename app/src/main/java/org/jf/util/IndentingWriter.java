package org.jf.util;

import java.io.IOException;
import java.io.Writer;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class IndentingWriter extends Writer {
    private static final String newLine = System.getProperty("line.separator");
    protected final Writer writer;
    protected final char[] buffer = new char[24];
    protected int indentLevel = 0;
    private boolean beginningOfLine = true;

    public IndentingWriter(Writer writer) {
        this.writer = writer;
    }

    private void writeLine(char[] cArr, int i, int i2) throws IOException {
        if (this.beginningOfLine && i2 > 0) {
            writeIndent();
            this.beginningOfLine = false;
        }
        this.writer.write(cArr, i, i2);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.writer.close();
    }

    public void deindent(int i) {
        int i2 = this.indentLevel - i;
        this.indentLevel = i2;
        if (i2 < 0) {
            this.indentLevel = 0;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.writer.flush();
    }

    public void indent(int i) {
        int i2 = this.indentLevel + i;
        this.indentLevel = i2;
        if (i2 < 0) {
            this.indentLevel = 0;
        }
    }

    public void printSignedIntAsDec(int i) throws IOException {
        int i2 = 15;
        if (i < 0) {
            i *= -1;
            write(45);
        }
        while (true) {
            char[] cArr = this.buffer;
            int i3 = i2 - 1;
            cArr[i2] = (char) ((i % 10) + 48);
            i /= 10;
            if (i == 0) {
                writeLine(cArr, i2, 16 - i2);
                return;
            }
            i2 = i3;
        }
    }

    public void printSignedLongAsDec(long j) throws IOException {
        int i = 23;
        if (j < 0) {
            j *= -1;
            write(45);
        }
        while (true) {
            char[] cArr = this.buffer;
            int i2 = i - 1;
            cArr[i] = (char) ((j % 10) + 48);
            j /= 10;
            if (j == 0) {
                writeLine(cArr, i, 24 - i);
                return;
            }
            i = i2;
        }
    }

    public void printUnsignedIntAsDec(int i) throws IOException {
        if (i < 0) {
            printSignedLongAsDec(((long) i) & InternalZipConstants.ZIP_64_LIMIT);
        } else {
            printSignedIntAsDec(i);
        }
    }

    public void printUnsignedLongAsHex(long j) throws IOException {
        int i;
        int i2 = 23;
        do {
            int i3 = (int) (15 & j);
            if (i3 < 10) {
                i = i2 - 1;
                this.buffer[i2] = (char) (i3 + 48);
            } else {
                i = i2 - 1;
                this.buffer[i2] = (char) (i3 + 87);
            }
            i2 = i;
            j >>>= 4;
        } while (j != 0);
        int i4 = i2 + 1;
        writeLine(this.buffer, i4, 24 - i4);
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        if (i == 10) {
            this.writer.write(newLine);
            this.beginningOfLine = true;
        } else {
            if (this.beginningOfLine) {
                writeIndent();
            }
            this.beginningOfLine = false;
            this.writer.write(i);
        }
    }

    protected void writeIndent() throws IOException {
        for (int i = 0; i < this.indentLevel; i++) {
            this.writer.write(32);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        write(charSequence.toString());
        return this;
    }

    private void writeLine(String str, int i, int i2) throws IOException {
        if (this.beginningOfLine && i2 > 0) {
            writeIndent();
            this.beginningOfLine = false;
        }
        this.writer.write(str, i, i2);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        write(charSequence.subSequence(i, i2).toString());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        write(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            if (cArr[i] == '\n') {
                writeLine(cArr, i4, i - i4);
                this.writer.write(newLine);
                this.beginningOfLine = true;
                i4 = i + 1;
                i = i4;
            } else {
                i++;
            }
        }
        writeLine(cArr, i4, i - i4);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            i = str.indexOf(10, i4);
            if (i != -1 && i < i3) {
                writeLine(str, i4, i - i4);
                this.writer.write(newLine);
                this.beginningOfLine = true;
                i4 = i + 1;
            } else {
                writeLine(str, i4, i3 - i4);
                return;
            }
        }
    }
}
