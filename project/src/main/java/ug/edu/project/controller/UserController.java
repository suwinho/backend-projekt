package ug.edu.project.controller;

import java.net.URI;
import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import ug.edu.project.dto.CreateCommentDto;
import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.dto.ShowCommentDto;
import ug.edu.project.dto.ShowUserDto;
import ug.edu.project.entity.UserStatus;
import ug.edu.project.service.CommentService;
import ug.edu.project.service.UserService;

@RestController 
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final CommentService commentService;

    public UserController(UserService userService, CommentService commentService) {
        this.userService = userService;
        this.commentService = commentService;
    }

    @Operation(summary = "Pobierz listę użytkowników", description = "Zwraca stronicowaną listę użytkowników z opcjonalnym filtrem po statusie")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Zwrócono listę użytkowników")
    })
    @GetMapping("")
    public ResponseEntity<Page<ShowUserDto>> getUsers(
            @ParameterObject Pageable pageable,
            @RequestParam(required = false) UserStatus status) {
        return ResponseEntity.ok(userService.getUsers(pageable, status));
    }

    @Operation(summary = "Pobierz użytkownika po ID", description = "Zwraca dane użytkownika lub 404, jeśli nie istnieje")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Znaleziono użytkownika"),
        @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ShowUserDto> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @Operation(summary = "Utwórz użytkownika", description = "Tworzy nowego użytkownika i zwraca jego dane")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Utworzono użytkownika"),
        @ApiResponse(responseCode = "400", description = "Błąd walidacji danych wejściowych")
    })
    @PostMapping
    public ResponseEntity<ShowUserDto> createUser(@Valid @RequestBody CreateUserDto dto) {
        ShowUserDto created = userService.createUser(dto);
        return ResponseEntity.created(URI.create("/user/" + created.id())).body(created);
    }

    @Operation(summary = "Zaktualizuj użytkownika", description = "Aktualizuje dane użytkownika o podanym ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Zaktualizowano użytkownika"),
        @ApiResponse(responseCode = "400", description = "Błąd walidacji danych wejściowych"),
        @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika"),
        @ApiResponse(responseCode = "409", description = "Konflikt podczas aktualizacji")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ShowUserDto> updateUser(@PathVariable Integer id, @Valid @RequestBody CreateUserDto dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    @Operation(summary = "Usuń użytkownika", description = "Usuwa użytkownika o podanym ID")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Usunięto użytkownika"),
        @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Pobierz komentarze użytkownika", description = "Zwraca listę komentarzy użytkownika o podanym ID lub 404, jeśli użytkownik nie istnieje")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Zwrócono listę komentarzy użytkownika"),
        @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika")
    })
    @GetMapping("/{userId}/comments")
    public ResponseEntity<List<ShowCommentDto>> getUserComments(@PathVariable Integer userId) {
        return ResponseEntity.ok(commentService.getCommentsByUserId(userId));
    }

    @Operation(summary = "Dodaj komentarz użytkownika", description = "Tworzy nowy komentarz przypisany do użytkownika o podanym ID")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Utworzono komentarz"),
        @ApiResponse(responseCode = "400", description = "Błąd walidacji danych wejściowych"),
        @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika")
    })
    @PostMapping("/{userId}/comments")
    public ResponseEntity<ShowCommentDto> addComment(
            @PathVariable Integer userId,
            @Valid @RequestBody CreateCommentDto dto) {
        ShowCommentDto created = commentService.addComment(userId, dto);
        return ResponseEntity.created(URI.create("/comments/" + created.id())).body(created);
    }
}
