package com.accenture.liq.nacha.old_classes;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

/**
 * Tuple to hold the value of the batch detail when getting information
 * about the batch extract enumeration.
 *
 * @param <ID>
 *            The ID of the extract.
 * @param <NAME>
 *            The Name of the extract.
 */
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public final class ExtractDetail<ID, NAME> {

    private @NonNull final ID id;
    private @NonNull final NAME name;

    /**
     * Creates a new {@link ExtractDetail} for the specified batch extract.
     *
     * @param id
     *            must not be {@literal null}.
     * @param name
     *            must not be {@literal null}.
     * @return a tuple that holds the details about the batch extract.
     */
    static <ID, NAME> ExtractDetail<ID, NAME> of(ID id, NAME name) {
        return new ExtractDetail<>(id, name);
    }

    /**
     * Returns the ID of the Extract.
     *
     * @return extract ID.
     */
    public ID getId() {
        return id;
    }

    /**
     * Returns the Name of the Extract.
     *
     * @return extract name.
     */
    public NAME getName() {
        return name;
    }

}
