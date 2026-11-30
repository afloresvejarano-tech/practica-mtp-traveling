package traveling.proveedores.externos;

import java.util.ArrayList;
import java.util.List;

// Simula la API de un proveedor de hoteles (no la podemos modificar)
public class ApiHotelesExterna {
    private int contadorConfirmaciones = 5000;

    public List<HabitacionExterna> findRooms(String city) {
        List<HabitacionExterna> habitaciones = new ArrayList<>();
        habitaciones.add(new HabitacionExterna(11, "Grand " + city, 300.0));
        habitaciones.add(new HabitacionExterna(12, "Hostal Centro " + city, 150.0));
        return habitaciones;
    }

    public int reserveRoom(int roomId, String guestName) {
        contadorConfirmaciones++;
        System.out.println("   [API Hoteles] reserveRoom(" + roomId + ", " + guestName + ")");
        return contadorConfirmaciones;
    }

    public void cancelRoom(int confirmationNumber) {
        System.out.println("   [API Hoteles] cancelRoom(" + confirmationNumber + ")");
    }
}
