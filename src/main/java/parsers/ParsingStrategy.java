package parsers;

public interface ParsingStrategy<T>{
    T parse(String[] parts);
}
