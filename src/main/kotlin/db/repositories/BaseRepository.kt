package db.repositories

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import web.pageable.PageResult
import web.pageable.Pagination

interface BaseRepository<T, ID> {
    suspend fun save(entity: T): T
    suspend fun update(entity: T): T
    suspend fun findById(id: ID): T?
    suspend fun findAll(): Flow<T>
    fun saveAll(entities: Flow<T>): Flow<T> {
        return entities.map { save(it) }
    }
    suspend fun findAll(pagination: Pagination): PageResult<T>

    /**
     * As entidades dos [ids]. Id que não existe fica de fora, sem erro, e a ordem não é garantida.
     *
     * O padrão busca uma por uma. Quem usa banco deve sobrescrever com uma consulta só.
     */
    suspend fun findAllByIds(ids: List<ID>): Flow<T> = ids.distinct().asFlow().mapNotNull { findById(it) }

    suspend fun delete(entity: T)
    suspend fun deleteAll()
    suspend fun deleteAll(ids: List<ID>)
    suspend fun deleteById(id: ID)
    suspend fun count(): Long
    suspend fun exists(id: ID): Boolean
    suspend fun saveAll(entities: Iterable<T>): List<T> {
        return entities.map { save(it) }
    }
}