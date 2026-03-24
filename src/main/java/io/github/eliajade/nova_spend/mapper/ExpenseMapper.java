package io.github.eliajade.nova_spend.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import io.github.eliajade.nova_spend.ai.ExpenseExtraction;
import io.github.eliajade.nova_spend.entities.Expense;
import io.github.eliajade.nova_spend.utils.DateMapperUtils;

@Mapper(componentModel = "spring", uses = DateMapperUtils.class)
public interface ExpenseMapper {

	@Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
	Expense toEntity(ExpenseExtraction data);
}
