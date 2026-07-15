package com.example.myFirstProject.service;

import com.example.myFirstProject.entity.User;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.stream.Stream;

@Disabled
public class UserArgumentProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context)
            throws Exception {

        return Stream.of(
                Arguments.of(User.builder().username("Mowne").password("Scenanne")),
                Arguments.of(User.builder().username("thetta").password(""))

        );
    }
}
