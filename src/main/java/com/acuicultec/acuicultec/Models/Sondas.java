package com.acuicultec.acuicultec.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Clase que representa una sonda con sus respectivas propiedades.
 * Incluye métodos para acceder y modificar cada propiedad de la sonda.
 */
public class Sondas {
    private IntegerProperty idSonda = new SimpleIntegerProperty();
    private StringProperty idsonda_disp = new SimpleStringProperty();
    private StringProperty mac = new SimpleStringProperty();
    private StringProperty numero = new SimpleStringProperty();
    private StringProperty identificador = new SimpleStringProperty();
    private IntegerProperty s1 = new SimpleIntegerProperty();
    private IntegerProperty s2 = new SimpleIntegerProperty();
    private IntegerProperty s3 = new SimpleIntegerProperty();
    private IntegerProperty s4 = new SimpleIntegerProperty();
    private IntegerProperty s5 = new SimpleIntegerProperty();
    private IntegerProperty s6 = new SimpleIntegerProperty();
    private IntegerProperty s7 = new SimpleIntegerProperty();
    private IntegerProperty s8 = new SimpleIntegerProperty();
    private IntegerProperty s9 = new SimpleIntegerProperty();
    private IntegerProperty s10 = new SimpleIntegerProperty();
    private IntegerProperty idEstanque = new SimpleIntegerProperty();
    private IntegerProperty idMonitor = new SimpleIntegerProperty();

    public int getIdSonda() {
        return idSonda.get();
    }

    public IntegerProperty idSondaProperty() {
        return idSonda;
    }

    public void setIdSonda(int idSonda) {
        this.idSonda.set(idSonda);
    }

    public String getIdsonda_disp() {
        return idsonda_disp.get();
    }

    public StringProperty idsonda_dispProperty() {
        return idsonda_disp;
    }

    public void setIdsonda_disp(String idsonda_disp) {
        this.idsonda_disp.set(idsonda_disp.toUpperCase());
    }

    public String getMac() {
        return mac.get();
    }

    public StringProperty macProperty() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac.set(mac.toUpperCase());
    }

    public String getNumero() {
        return numero.get();
    }

    public StringProperty numeroProperty() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero.set(numero);
    }

    public String getIdentificador() {
        return identificador.get();
    }

    public StringProperty identificadorProperty() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador.set(identificador);
    }

    public int getS1() {
        return s1.get();
    }

    public IntegerProperty s1Property() {
        return s1;
    }

    public void setS1(int s1) {
        this.s1.set(s1);
    }

    public int getS2() {
        return s2.get();
    }

    public IntegerProperty s2Property() {
        return s2;
    }

    public void setS2(int s2) {
        this.s2.set(s2);
    }

    public int getS3() {
        return s3.get();
    }

    public IntegerProperty s3Property() {
        return s3;
    }

    public void setS3(int s3) {
        this.s3.set(s3);
    }

    public int getS4() {
        return s4.get();
    }

    public IntegerProperty s4Property() {
        return s4;
    }

    public void setS4(int s4) {
        this.s4.set(s4);
    }

    public int getS5() {
        return s5.get();
    }

    public IntegerProperty s5Property() {
        return s5;
    }

    public void setS5(int s5) {
        this.s5.set(s5);
    }

    public int getS6() {
        return s6.get();
    }

    public IntegerProperty s6Property() {
        return s6;
    }

    public void setS6(int s6) {
        this.s6.set(s6);
    }

    public int getS7() {
        return s7.get();
    }

    public IntegerProperty s7Property() {
        return s7;
    }

    public void setS7(int s7) {
        this.s7.set(s7);
    }

    public int getS8() {
        return s8.get();
    }

    public IntegerProperty s8Property() {
        return s8;
    }

    public void setS8(int s8) {
        this.s8.set(s8);
    }

    public int getS9() {
        return s9.get();
    }

    public IntegerProperty s9Property() {
        return s9;
    }

    public void setS9(int s9) {
        this.s9.set(s9);
    }

    public int getS10() {
        return s10.get();
    }

    public IntegerProperty s10Property() {
        return s10;
    }

    public void setS10(int s10) {
        this.s10.set(s10);
    }

    public int getIdEstanque() {
        return idEstanque.get();
    }

    public IntegerProperty idEstanqueProperty() {
        return idEstanque;
    }

    public void setIdEstanque(int idEstanque) {
        this.idEstanque.set(idEstanque);
    }

    public int getIdMonitor() {
        return idMonitor.get();
    }

    public IntegerProperty idMonitorProperty() {
        return idMonitor;
    }

    public void setIdMonitor(int idMonitor) {
        this.idMonitor.set(idMonitor);
    }
}
