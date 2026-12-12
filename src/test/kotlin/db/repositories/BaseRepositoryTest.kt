package db.repositories

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import web.pageable.PageResult
import web.pageable.Pagination
import kotlin.test.Test
import kotlin.test.assertEquals

class BaseRepositoryTest {

    private data class Item(val id: Int)

    private class Items(private val store: Map<Int, Item>) : BaseRepository<Item, Int> {
        override suspend fun findById(id: Int): Item? = store[id]
        override suspend fun findAll(): Flow<Item> = store.values.asFlow()
        override suspend fun save(entity: Item): Item = entity
        override suspend fun update(entity: Item): Item = entity
        override suspend fun findAll(pagination: Pagination): PageResult<Item> = error("não usado")
        override suspend fun delete(entity: Item) = Unit
        override suspend fun deleteAll() = Unit
        override suspend fun deleteAll(ids: List<Int>) = Unit
        override suspend fun deleteById(id: Int) = Unit
        override suspend fun count(): Long = store.size.toLong()
        override suspend fun exists(id: Int): Boolean = id in store
    }

    private val items = Items(listOf(1, 2, 3).associateWith(::Item))

    @Test
    fun `findAllByIds devolve so as que existem e nao repete`() = runTest {
        assertEquals(listOf(Item(1), Item(3)), items.findAllByIds(listOf(1, 3, 3, 99)).toList())
    }

    @Test
    fun `findAllByIds sem ids devolve vazio`() = runTest {
        assertEquals(emptyList(), items.findAllByIds(emptyList()).toList())
    }
}
