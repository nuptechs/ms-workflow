package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3;

import com.cloudsupport.business.ws.Order;
import com.cloudsupport.persistence.BaseEntity;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @param <T> The returning entity type.
 */
@Builder
public class PageableQuery<T extends BaseEntity, R> {
    private Class<T> clazz;
    private EntityManager entityManager;
    private Integer first;
    private Integer last;
    private String order;
    private String fetch;
    private PredicateConsumer<T> predicate;
    private Function<T, R> converter;

    @FunctionalInterface
    public interface PredicateConsumer<T> {
        /**
         * Add the predicate (WHERE clause) to the criteria query
         * @param criteria Criteria query
         * @param from Root
         */
        void consume(CriteriaQuery<Long> criteria, Root<T> from);
    }

    @Getter
    @AllArgsConstructor
    public static class Result<R> {
        private long total;
        private List<R> list;
    }

    public Result<R> query() {
        // Step 1/3 - get the total
        long total = queryTotal();

        // Step 2/3 - get entity ids of the page, without join fetch
        List<Long> ids = queryEntityIds();

        // Step 3/4 - get entities of the page, with join fetch
        List<T> entities = queryEntities(ids);

        // Convert
        List<R> list = (List<R>) entities;
        if (converter != null)
            list = entities.stream().map(converter).collect(Collectors.toList());

        return new Result<>(total, list);
    }

    private long queryTotal() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = cb.createQuery(Long.class);  // Resulting class
        Root<T> from = criteria.from(clazz);                        // FROM clause
        criteria.select(cb.count(from));                            // SELECT clause
        predicate.consume(criteria, from);                          // WHERE clause
        return entityManager.createQuery(criteria).getSingleResult();
    }

    private List<Long> queryEntityIds() {
        Order order = new Order(this.order);

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> criteria = cb.createQuery(Long.class);  // Resulting class
        Root<T> from = criteria.from(clazz);                        // FROM clause
        criteria.select(from.get("id"));                            // SELECT clause
        predicate.consume(criteria, from);                          // WHERE clause
        criteria.orderBy(order.isOrderAsc() ?                       // ORDER BY clause
                cb.asc(from.get(order.getOrderBy())) :
                cb.desc(from.get(order.getOrderBy())));

        return entityManager.createQuery(criteria)
                .setMaxResults(last - first + 1)                    // LIMIT clause
                .setFirstResult(first)
                .getResultList();
    }

    private List<T> queryEntities(List<Long> ids) {
        if (ids.isEmpty())
            return new ArrayList<>();

        Order order = new Order(this.order);

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> criteria = cb.createQuery(clazz);          // Resulting class
        Root<T> from = criteria.from(clazz);                        // FROM clause
        criteria.select(from);                                      // SELECT clause
        criteria.where(from.get("id").in(ids));                     // WHERE clause
        criteria.orderBy(order.isOrderAsc() ?                       // ORDER BY clause
                cb.asc(from.get(order.getOrderBy())) :
                cb.desc(from.get(order.getOrderBy())));

        setFetchJoin(from, fetch);                                  // FETCH
        return entityManager.createQuery(criteria).getResultList();
    }

    // See PersistenceContext#setFetchJoin
    private void setFetchJoin(Root<T> from, String fetch) {
        if (StringUtils.isNotEmpty(fetch)) {
            for (String item : fetch.split(",")) {
                from.fetch(item.trim());
            }
        }
    }
}
