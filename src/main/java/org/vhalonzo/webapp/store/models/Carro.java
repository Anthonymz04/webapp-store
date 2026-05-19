package org.vhalonzo.webapp.store.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Carro {
    private List<ItemCarro> items;

    public Carro() {
        this.items = new ArrayList<>();
    }

    public void addItemCarro(ItemCarro itemCarro) {
        if (items.contains(itemCarro)) {
            Optional<ItemCarro> optionalItemCarro = items.stream().filter(i -> i.equals(itemCarro)).findAny();
            if (optionalItemCarro.isPresent()) {
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad(i.getCantidad() + 1);
            }
        } else {
            this.items.add(itemCarro);
        }
    }

    public void updateItemCarro(ItemCarro itemCarro, int cantidad){
        Optional<ItemCarro> optionalItemCarro = items.stream().filter(i -> i.equals(itemCarro)).findAny();
        if (optionalItemCarro.isPresent()) {
            ItemCarro i = optionalItemCarro.get();
            i.setCantidad(cantidad);
        }
    }

    private Optional<ItemCarro> findProducto(String productoId) {
        return  items.stream()
                .filter(itemCarro -> productoId.equals(Long.toString(itemCarro.getProducto().getId())))
                .findAny();
    }

    public void removeItemsCarro(List<String> productoIds){
        if (productoIds != null) {
            for(String productoId: productoIds){
                Optional<ItemCarro> producto = findProducto(productoId);
                producto.ifPresent(itemCarro -> items.remove(itemCarro));
            }
        }
    }

    public List<ItemCarro> getItems() {
        return items;
    }

    public int getTotal(){
        //return items.stream().mapToInt(i -> i.getImporte()).sum();
        return items.stream().mapToInt(ItemCarro::getImporte).sum();
    }
}
