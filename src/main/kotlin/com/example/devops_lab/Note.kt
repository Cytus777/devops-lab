package com.example.devops_lab

import jakarta.persistence.*
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@Entity
@Table(name = "notes")
class Note(
    @Column(nullable = false) var title: String = "",
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
)

interface NoteRepository : JpaRepository<Note, Long>

data class CreateNote(@field:NotBlank val title: String)

@RestController
@RequestMapping("/api/notes")
class NoteController(private val repo: NoteRepository) {
    @GetMapping
    fun list(): List<Note> = repo.findAll()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody body: CreateNote): Note = repo.save(Note(title = body.title))
}