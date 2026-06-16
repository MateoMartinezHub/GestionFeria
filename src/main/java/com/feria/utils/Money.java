package com.feria.utils;

import java.math.BigDecimal;

public record Money(BigDecimal monto){

    public Money{
        if (monto == null) throw new IllegalArgumentException("Monto Nulo");
        if (monto.compareTo(BigDecimal.ZERO)<0) throw new IllegalArgumentException("Monto menor que 0");

// Acá se puede redondear a 2 decimales
    }

    public Money() {
        this(BigDecimal.ZERO);
    }
    public Money(double valor) {
        this(BigDecimal.valueOf(valor));
    }

    public Money multiplicar(int cantidad){
        BigDecimal result = this.monto.multiply(new BigDecimal(cantidad));
        return new Money(result);
    }
    public Money sumar(Money other){
        return new Money(this.monto.add(other.monto));
    }
    public Money aplicarDescuento(double porcentaje){
        BigDecimal factor = BigDecimal.valueOf(1 - porcentaje);
        BigDecimal total = this.monto.multiply(factor);
        return new Money(total);
    }

    public boolean esMayor(Money dinero) {
        return this.monto.compareTo(dinero.monto()) > 0;
    }

    @Override
    public String toString(){
        return String.format("$ %.2f",monto.doubleValue());
    }
}
