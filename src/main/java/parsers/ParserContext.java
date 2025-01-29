package parsers;

import parsers.ParsingStrategy;

public class ParserContext<T> {
    private ParsingStrategy<T> strategy;

    public ParserContext(ParsingStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public T executeParsing(String[] parts) {
        return strategy.parse(parts);
    }

    public void setStrategy(ParsingStrategy<T> strategy) {
        this.strategy = strategy;
    }
}
