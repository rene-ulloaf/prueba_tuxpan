package cl.tuxpan.pruebaingreso.controllers;

import cl.tuxpan.pruebaingreso.dtos.*;
import cl.tuxpan.pruebaingreso.services.interfaces.FrontService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class FrontController {

  FrontService frontService;

  FrontController(FrontService frontService) {
    this.frontService = frontService;
  }

  @PostMapping("/item")
  public ResItemDto addItem(@RequestBody ReqAddItemDto reqAddItemDto) {
    return frontService.addItem(reqAddItemDto);
  }

  @GetMapping("/item/{id}")
  public ResItemDto getItem(@PathVariable Integer id) {
    return frontService.getItem(id);
  }

  @GetMapping("/item")
  public ResGetItemsDto getItems() {
    return frontService.getItems();
  }

  @PostMapping("/apuesta")
  public ResApuestaDto addApuesta(@Valid @RequestBody ReqAddApuestaDto reqAddApuestaDto) {
    return frontService.addApuesta(reqAddApuestaDto);
  }

  @GetMapping("/apuesta/total/{idUsuario}")
  public ResApuestaTotal getApuestaTotal(@PathVariable Integer idUsuario) {
    return frontService.getApuestaTotal(idUsuario);
  }

  @GetMapping("/winner/{itemId}")
  public ResWinnerDto getWinner(@PathVariable Integer itemId) {
    return frontService.getWinner(itemId);
  }
}
