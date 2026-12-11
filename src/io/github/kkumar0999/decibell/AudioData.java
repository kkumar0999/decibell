package io.github.kkumar0999.decibell;

import java.util.Arrays;
import javax.sound.sampled.AudioFormat;

/**
 * @author  Krish Kumar
 * @since   July 23, 2026
 */
public class AudioData<T extends AudioFile> {
    private final int numChannels;
    private final int sampleRate;
    private final int byteRate;
    private final int blockAlign;
    private final int bitsPerSample;
    private final int validBitsPerSample;
    private final int channelMask;

    private final byte[] rawBytes;
    private final float[][] channels;

    private final double durationSeconds;

    private final AudioFormat format;

    public AudioData(T file, AudioFileParser<T> parser) {
        AudioFileInfo info = parser.getInfo(file);

        numChannels = info.getNumChannels();
        sampleRate = info.getSampleRate();
        byteRate = info.getByteRate();
        blockAlign = info.getBlockAlign();
        bitsPerSample = info.getBitsPerSample();
        validBitsPerSample = info.getValidBitsPerSample();
        channelMask = info.getChannelMask();
        rawBytes = info.getBytes();
        channels = info.getChannels();
        durationSeconds = info.getDurationSeconds();

        //TODO make other formats
        format = new AudioFormat(
                sampleRate,
                bitsPerSample,
                numChannels,
                true,
                false
        );
    }

    public float[] getChannel(int index) {
        return Arrays.copyOf(channels[index], channels[index].length);
    }

    public int getNumChannels() {
        return numChannels;
    }

    public int getSampleRate() {
        return sampleRate;
    }

    public int getBlockAlign() {
        return blockAlign;
    }

    public int getBitsPerSample() {
        return bitsPerSample;
    }

    public int getValidBitsPerSample() {
        return validBitsPerSample;
    }

    public int getChannelMask() {
        return channelMask;
    }

    public int getByteRate() {
        return byteRate;
    }

    public AudioFormat getFormat() {
        return format;
    }

    public byte[] getRawBytes() {
        return rawBytes;
    }

    public double getDurationSeconds() {
        return durationSeconds;
    }
}
