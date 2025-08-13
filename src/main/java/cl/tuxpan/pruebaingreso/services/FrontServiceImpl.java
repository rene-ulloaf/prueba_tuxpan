package cl.tuxpan.pruebaingreso.services;

import cl.tuxpan.pruebaingreso.dtos.*;
import cl.tuxpan.pruebaingreso.models.ItemModel;
import cl.tuxpan.pruebaingreso.models.ApuestaModel;
import cl.tuxpan.pruebaingreso.models.UsuarioModel;
import cl.tuxpan.pruebaingreso.repositories.ItemRepository;
import cl.tuxpan.pruebaingreso.repositories.ApuestaRepository;
import cl.tuxpan.pruebaingreso.repositories.UsuarioRepository;
import cl.tuxpan.pruebaingreso.services.interfaces.FrontService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;

@Slf4j
@Service
public class FrontServiceImpl implements FrontService {

  ItemRepository itemRepository;
  ApuestaRepository apuestaRepository;
  UsuarioRepository usuarioRepository;

  FrontServiceImpl(
      ItemRepository itemRepository,
      ApuestaRepository apuestaRepository,
      UsuarioRepository usuarioRepository) {
    this.itemRepository = itemRepository;
    this.apuestaRepository = apuestaRepository;
    this.usuarioRepository = usuarioRepository;
  }

  @Override
  public ResItemDto addItem(ReqAddItemDto reqAddItemDto) {
    log.warn("addItem: {}", reqAddItemDto);
    ItemModel item = itemRepository.save(new ItemModel(null, reqAddItemDto.name(), Collections.emptyList()));
    return new ResItemDto(item.getId(), item.getName(), Collections.emptyList());
  }

  @Override
  public ResGetItemsDto getItems() {
    return new ResGetItemsDto(
        itemRepository.findAll().stream()
            .map(
                itemModel ->
                    new ResItemDto(
                        itemModel.getId(),
                        itemModel.getName(),
                        itemModel.getApuestas().stream().map(ApuestaModel::getId).toList()))
            .toList());
  }

  @Override
  public ResItemDto getItem(Integer id) {
    return itemRepository
        .findById(id)
        .map(
            itemModel ->
                new ResItemDto(
                    itemModel.getId(),
                    itemModel.getName(),
                    itemModel.getApuestas().stream().map(ApuestaModel::getId).toList()))
        .orElse(null);
  }

  @Override
  public ResApuestaDto addApuesta(ReqAddApuestaDto reqAddApuestaDto) {
    //Validaciones
    if (reqAddApuestaDto.usuarioNombre() == null || reqAddApuestaDto.usuarioNombre().length() < 5) {
        throw new IllegalArgumentException("El nombre del usuario debe tener al menos 5 caracteres.");
    }
    if (reqAddApuestaDto.usuarioNombre().length() > 50) {
        throw new IllegalArgumentException("El nombre del usuario no puede superar los 50 caracteres.");
    }

    if (reqAddApuestaDto.montoApuesta() == null || reqAddApuestaDto.montoApuesta() < 1000) {
        throw new IllegalArgumentException("El monto no puede ser menor a 1000.");
    }
    if (reqAddApuestaDto.montoApuesta() > 999_999_999) {
        throw new IllegalArgumentException("El monto no puede ser mayor a 999999999.");
    }

    Optional<ItemModel> itemModel = itemRepository.findById(reqAddApuestaDto.itemId());
    ItemModel item = itemModel.orElseThrow();

    Optional<UsuarioModel> usuarioModel =
        usuarioRepository.findByName(reqAddApuestaDto.usuarioNombre());

    UsuarioModel usuario =
        usuarioModel.orElseGet(
            () ->
                usuarioRepository.save(
                    new UsuarioModel(null, reqAddApuestaDto.usuarioNombre(), new ArrayList<>())));

    ApuestaModel apuesta =
        apuestaRepository.save(new ApuestaModel(null, reqAddApuestaDto.montoApuesta(), usuario, item));

    return new ResApuestaDto(apuesta.getId(), apuesta.getAmount());
  }

  @Override
  public ResWinnerDto getWinner(Integer id) {
    Optional<ApuestaModel> apuestaModel = apuestaRepository.findMaxBid(id);
    return apuestaModel
        .map(
            apuesta ->
                new ResWinnerDto(
                    apuesta.getItem().getId(),
                    apuesta.getItem().getName(),
                    apuesta.getUsuario().getId(),
                    apuesta.getUsuario().getName(),
                    apuesta.getAmount()))
        .orElse(null);
  }

  @Override
  public ResApuestaTotal getApuestaTotal(Integer idUsuario) {
        UsuarioModel usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        Double total = apuestaRepository.findByUsuarioId(idUsuario)
                        .stream()
                        .mapToDouble(ApuestaModel::getAmount)
                        .sum();
        if (total == null) total = 0.0;

        return new ResApuestaTotal(usuario.getName(), total);
    }
}
