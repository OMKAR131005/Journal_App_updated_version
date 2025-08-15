package net.engineeringdigest.journalApp.Service;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class CustomArgumentsProvider implements ArgumentsProvider {
        @Override
        public Stream<Arguments> provideArguments(org.junit.jupiter.api.extension.ExtensionContext context) {
            return Stream.of(
                    Arguments.of(1, 2, 3),
                    Arguments.of(4, 5, 9),
                    Arguments.of(7, 8, 15)
            );
        }


}
