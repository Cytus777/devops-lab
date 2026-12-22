package com.example.devops_lab

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals

@SpringBootTest
class NoteRepositoryTests(@Autowired private val repo: NoteRepository) {

    @Test
    fun `save and read back a note`() {
        val saved = repo.save(Note(title = "from test"))
        assertEquals("from test BROKEN", repo.findById(saved.id!!).get().title)
    }
}