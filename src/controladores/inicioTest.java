package controladores;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class inicioTest {

	@Test
	void verificarNull() {
		ValidadorPassword v = new ValidadorPassword();
		assertEquals("Error: Nulo", v.verificarLongitud(null));
		
	}
	
	
	@Test 
	void verificarLongitudTest() {
		ValidadorPassword v = new ValidadorPassword();
		assertEquals("Válido", v.verificarLongitud("123456789"));
		assertEquals("Válido", v.verificarLongitud("12345678"));
		assertEquals("Válido", v.verificarLongitud("1234567"));
	}
	
	 @Test
	    void comprobarModoSeguroPorDefecto() {
	        ValidadorPassword v = new ValidadorPassword();
	        assertEquals(true, v.esModoSeguro());
	    }

	    @Test
	    void activarModoSeguro() {
	        ValidadorPassword v = new ValidadorPassword();
	        v.setModoSeguro(true);
	        assertEquals(true, v.esModoSeguro());
	    }

	    @Test
	    void desactivarModoSeguro() {
	        ValidadorPassword v = new ValidadorPassword();
	        v.setModoSeguro(false);
	        assertEquals(false, v.esModoSeguro());
	    }
	
	

}
