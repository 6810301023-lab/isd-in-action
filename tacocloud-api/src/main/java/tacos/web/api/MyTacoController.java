package tacos.web.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tacos.Taco;
import tacos.data.TacoRepository;

@RestController
public class MyTacoController {
  private final TacoRepository tacoRepo;

  public MyTacoController(TacoRepository tacoRepo) {
    this.tacoRepo = tacoRepo;
  }

  @PostMapping(path="/api/mytaco", consumes="application/json", produces="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public Taco addMyTaco(@RequestBody Taco taco) {
    return tacoRepo.save(taco);
  }
}