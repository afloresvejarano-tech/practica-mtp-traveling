package traveling.proveedores.externos;

// Clase de datos propia del proveedor de hoteles
public class HabitacionExterna {
    private int roomId;
    private String hotelName;
    private double price;

    public HabitacionExterna(int roomId, String hotelName, double price) {
        this.roomId = roomId;
        this.hotelName = hotelName;
        this.price = price;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public double getPrice() {
        return price;
    }
}
