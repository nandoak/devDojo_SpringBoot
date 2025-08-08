package controller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class AnimeController {
    @GetMapping("/animes")
    public List<model.Anime> list() {
        return List.of(new model.Anime("DBZ"), new model.Anime("Berserk"));
    }
}
