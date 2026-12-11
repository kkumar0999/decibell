package io.github.kkumar0999.decibell.wav;

/**
 * @author  Krish Kumar
 * @since   July 23, 2026
 * @param <T>
 */
public interface WavChunkParser<T extends WavChunk> {
    T parse(String id, byte[] payload);
}
