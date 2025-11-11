package org.mayur.todoapp.data.mapper

import org.mayur.todoapp.data.dto.TodoDto
import org.mayur.todoapp.domain.model.Todo

object TodoMapper {
    fun TodoDto.toDomain(): Todo {
        return Todo(
            id = id,
            title = title,
            description = description,
            isCompleted = isCompleted,
            createdAt = createdAt
        )
    }

    fun Todo.toDto(): TodoDto {
        return TodoDto(
            id = id,
            title = title,
            description = description,
            isCompleted = isCompleted,
            createdAt = createdAt
        )
    }
}