package com.amc.util;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for converting between Entity and DTO objects using {@link ModelMapper}.
 * <p>
 * Provides helper methods to:
 * <ul>
 *   <li>Map a single object</li>
 *   <li>Map a list of objects</li>
 *   <li>Map paginated entities into paginated DTOs</li>
 * </ul>
 * <p>
 * This class is registered as a Spring {@link Component}, so it can be injected wherever needed.
 */
@Component
public class ObjectMapperUtils {

    private final ModelMapper modelMapper;

    /**
     * Constructs the ObjectMapperUtils with a provided {@link ModelMapper}.
     * The matching strategy is set to {@link MatchingStrategies#LOOSE} to allow
     * flexible property mapping between source and destination objects.
     *
     * @param modelMapper the {@link ModelMapper} instance to use for object conversions
     */
    public ObjectMapperUtils(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
        this.modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT);
    }

    /**
     * Maps a source object of type {@code T} into a destination object of type {@code D}.
     *
     * @param entity   the source object to map
     * @param outClass the target class to map to
     * @param <D>      the type of the destination object
     * @param <T>      the type of the source object
     * @return the mapped object of type {@code D}
     */
    public <D, T> D map(final T entity, Class<D> outClass) {
        return modelMapper.map(entity, outClass);
    }

    /**
     * Maps a collection of source objects of type {@code T} into a list of destination
     * objects of type {@code D}.
     *
     * @param entityList the collection of source objects to map
     * @param outClass   the target class to map to
     * @param <D>        the type of the destination objects
     * @param <T>        the type of the source objects
     * @return a list of mapped objects of type {@code D}
     */
    public <D, T> List<D> mapAll(final Collection<T> entityList, Class<D> outClass) {
        return entityList.stream()
                .map(entity -> map(entity, outClass))
                .collect(Collectors.toList());
    }

    /**
     * Maps a paginated list of entities ({@code Page<T>}) into a paginated list of DTOs ({@code Page<D>}).
     * <p>
     * Preserves pagination metadata such as page number, page size, and total elements.
     *
     * @param entities the page of entities to map
     * @param dtoClass the target DTO class
     * @param <D>      the type of the destination objects
     * @param <T>      the type of the source objects
     * @return a page of mapped DTOs
     */
    public <D, T> Page<D> mapEntityPageIntoDTOPage(Page<T> entities, Class<D> dtoClass) {
        return entities.map(entity -> modelMapper.map(entity, dtoClass));
    }
}
