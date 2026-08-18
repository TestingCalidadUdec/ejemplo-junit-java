package org.udec.expendedor;

public enum EnumBebidas {
    COCA(1200) {
        @Override
        public Bebida createBebida(int serie) {
            return new Coca(serie);
        }
    },
    FANTA(1500) {
        @Override
        public Bebida createBebida(int serie) {
            return new Fanta(serie);
        }
    },
    SPRITE(1300) {
        @Override
        public Bebida createBebida(int serie) {
            return new Sprite(serie);
        }
    };

    private final int precio;

    EnumBebidas(int precio) {
        this.precio = precio;
    }

    public int getPrecio() {
        return precio;
    }

    public abstract Bebida createBebida(int serie);
}
