package io.github.kkumar0999.decibell;

/**
 * @author      Krish Kumar
 * @since       August 4, 2026
 * @param <T>
 */
public interface AudioFileParser<T extends AudioFile> {
    AudioFileInfo getInfo(T file);
}
