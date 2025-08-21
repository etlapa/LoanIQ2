package com.accenture.liq.nacha.old_classes;

import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Extract Execution Context will hold the information containing the last
 * execution date.
 * The class will hold an instance of the {@link ExtractDetail} and
 * {@link LocalDateTime}
 * to give the executing extract the information it needs to operate.
 *
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public class ExtractExecutionContext {

    private final ExtractDetail<Integer, String> detail;
    private final LocalDateTime lastRanDate;

}
