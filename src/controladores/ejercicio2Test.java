package controladores;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ejercicio2Test {

	   @Test
	    void ingresarCorrecto() {
	        CuentaBancaria c = new CuentaBancaria("Dani", 100);
	        assertEquals(true, c.ingresar(50));
	        assertEquals(150, c.getSaldo());
	    }

	    @Test
	    void ingresarCuentaBloqueada() {
	        CuentaBancaria c = new CuentaBancaria("Dani", 100);
	        c.setBloqueada(true);
	        assertEquals(false, c.ingresar(50));
	        assertEquals(100, c.getSaldo());
	    }

	    @Test
	    void retirarCorrecto() {
	        CuentaBancaria c = new CuentaBancaria("Dani", 200);
	        assertEquals(true, c.retirar(100));
	        assertEquals(100, c.getSaldo());
	    }

	    @Test
	    void retirarIncorrecto() {
	        CuentaBancaria c = new CuentaBancaria("Dani", 50);
	        assertEquals(false, c.retirar(100));
	        assertEquals(false, c.retirar(0));
	        assertEquals(false, c.retirar(-10));
	        c.setBloqueada(true);
	        assertEquals(false, c.retirar(20));
	        c.setBloqueada(false);
	    }
	    
	    @Test
	    void transferirNull() {
	        CuentaBancaria origen = new CuentaBancaria("A", 200);
	        assertEquals(false, origen.transferir(null, 50));
	    }

	    @Test
	    void transferirCorrecto() {
	        CuentaBancaria origen = new CuentaBancaria("A", 200);
	        CuentaBancaria destino = new CuentaBancaria("B", 100);

	        assertEquals(true, origen.transferir(destino, 50));
	        assertEquals(150, origen.getSaldo());
	        assertEquals(150, destino.getSaldo());
	    }
	    @Test
	    void transferirInCorrecto() {
	    	CuentaBancaria origen = new CuentaBancaria("A", 200);
	        CuentaBancaria destino = new CuentaBancaria("B", 100);
	        
	        assertEquals(false, origen.transferir(destino, 250));
	        assertEquals(false, origen.transferir(destino, -10));
	        assertEquals(false, origen.transferir(destino, 0));
	        assertEquals(false, origen.transferir(destino, 200));
	        
	        origen.setBloqueada(true);
	        
	        assertEquals(false, origen.transferir(destino, 250));
	        assertEquals(false, origen.transferir(destino, -10));
	        assertEquals(false, origen.transferir(destino, 0));
	        assertEquals(false, origen.transferir(destino, 200));
	        
	        origen.setBloqueada(false);
	        
	        assertEquals(true, origen.transferir(destino, 100));
	        
	        
	    }

	    @Test
	    void calcularInteres() {
	        CuentaBancaria c = new CuentaBancaria("Dani", 1000);
	        assertEquals(100, c.calcularInteres(10));
	        assertEquals(0, c.calcularInteres(0));
	    }
	}


