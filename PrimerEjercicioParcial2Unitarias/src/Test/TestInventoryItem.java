package Test;
import Ejercicio.InventoryItem;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestInventoryItem {
	// Atributos
	private InventoryItem item;
	// Configuracion
	@BeforeEach
	public void setUp() {
		item = new InventoryItem("TestItem", 10, 5);// Cantidad inicial 10, precio 5 dolares
	}
	@AfterEach
	public void tearDown() {
		item = null;
	}
	
	// Pruebas funcionales:
	
	// Crear item correctamente
	@Test
	public void testAddStock() {
		item.addStock(5);// Agregar 5 unidades
		assertEquals(15, item.getQuantity());// Verificar cantidad
	}
	
	// Vender item correctamente
	@Test
	public void testSell() {
		item.sell(4);// Vender 4 unidades
		assertEquals(6, item.getQuantity());// Verificar cantidad
	}
	// Calcular valor total correctamente
	@Test
	public void testTotalValue() {
		assertEquals(50, item.totalValue());// 10 unidades * 5 dolares = 50 dolares
	}
	// Pruebas de excepciones:
	
	// Crear item con cantidad negativa
	@Test
	public void testCreateItemWithNegativeQuantity() {
		assertThrows(IllegalArgumentException.class, () -> {
			new InventoryItem("InvalidItem", -1, 5);// Cantidad negativa
		});
	}
	// Crear item con precio negativo
	@Test
	public void testCreateItemWithNegativePrice() {
		assertThrows(IllegalArgumentException.class, () -> {
			new InventoryItem("InvalidItem", 10, -5.0);// Precio negativo
		});
	}
	// Agregar stock con cantidad no positiva
	@Test
	public void testAddStockWithNonPositiveAmount() {
		assertThrows(IllegalArgumentException.class, () -> {
			item.addStock(0);// Cantidad no positiva
		});
	}
	// Vender item con cantidad no positiva
	@Test
	public void testSellWithNonPositiveAmount() {
		assertThrows(IllegalArgumentException.class, () -> {
			item.sell(0);// Cantidad no positiva
		});
	}
	// Vender item con cantidad mayor al stock disponible
	@Test
	public void testSellWithAmountGreaterThanStock() {
		assertThrows(IllegalStateException.class, () -> {
			item.sell(20);// Cantidad mayor al stock disponible
		});
	}
	// Invariantes:
	// quantity nunca puede ser negativo
	@Test
	public void testQuantityNeverNegative() {
		assertThrows(IllegalStateException.class, () -> {
			item.sell(11);// Vender mas de lo que hay en stock
		});
	}
	// price nunca puede ser negativo
	@Test
	public void testPriceNeverNegative() {
		assertThrows(IllegalArgumentException.class, () -> {
			new InventoryItem("InvalidItem", 10, -1.0);// Precio negativo
		});
	}
}
