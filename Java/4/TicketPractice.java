import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public class TicketPractice {
    private abstract static class Ticket {
        private final String number;
        private final String name;
        private final long basePrice;
        private final LocalDate date;

        protected Ticket(String number, String name, long basePrice, LocalDate date) {
            this.number = number;
            this.name = name;
            this.basePrice = basePrice;
            this.date = date;
        }

        protected final long basePrice() {
            return basePrice;
        }

        public abstract String getDescription();

        public abstract long calculateFinalPrice();

        @Override
        public final String toString() {
            return String.format(Locale.ROOT, "%s | %s | %s | %s | %d ₽",
                    number, name, date, getDescription(), calculateFinalPrice());
        }

        @Override
        public final boolean equals(Object other) {
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            Ticket ticket = (Ticket) other;
            return number.equals(ticket.number);
        }

        @Override
        public final int hashCode() {
            return Objects.hash(getClass(), number);
        }
    }

    private static final class TrainTicket extends Ticket {
        private final int carriage;
        private final boolean bedding;

        TrainTicket(String number, String name, long basePrice, LocalDate date,
                    int carriage, boolean bedding) {
            super(number, name, basePrice, date);
            this.carriage = carriage;
            this.bedding = bedding;
        }

        @Override
        public String getDescription() {
            return "Поезд, вагон " + carriage + (bedding ? ", с бельём" : ", без белья");
        }

        @Override
        public long calculateFinalPrice() {
            return basePrice() + (bedding ? 250 : 0);
        }
    }

    private static final class AirTicket extends Ticket {
        private final String flight;
        private final int bags;

        AirTicket(String number, String name, long basePrice, LocalDate date,
                  String flight, int bags) {
            super(number, name, basePrice, date);
            this.flight = flight;
            this.bags = bags;
        }

        @Override
        public String getDescription() {
            return "Рейс " + flight + ", мест багажа: " + bags;
        }

        @Override
        public long calculateFinalPrice() {
            return basePrice() + 1000L * bags;
        }
    }

    private static final class TheaterTicket extends Ticket {
        private final String play;
        private final boolean frontRow;

        TheaterTicket(String number, String name, long basePrice, LocalDate date,
                      String play, boolean frontRow) {
            super(number, name, basePrice, date);
            this.play = play;
            this.frontRow = frontRow;
        }

        @Override
        public String getDescription() {
            return "Спектакль «" + play + "»" + (frontRow ? ", первый ряд" : "");
        }

        @Override
        public long calculateFinalPrice() {
            return basePrice() + (frontRow ? 500 : 0);
        }
    }

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 12, 10);
        Ticket[] tickets = {
                new TrainTicket("T1", "Анна", 2300, date, 5, true),
                new TrainTicket("T2", "Иван", 2100, date, 7, false),
                new AirTicket("A1", "Ольга", 7000, date, "SU 1401", 1),
                new AirTicket("A2", "Марк", 6800, date, "SU 1403", 0),
                new TheaterTicket("H1", "Елена", 1400, date, "Ревизор", true),
                new TheaterTicket("H2", "Дмитрий", 1200, date, "Чайка", false)
        };

        long total = 0;
        for (Ticket ticket : tickets) {
            System.out.println(ticket.toString());
            total += ticket.calculateFinalPrice();
        }
        System.out.println("Общая стоимость: " + total + " ₽");

        Ticket copy = new TrainTicket("T1", "Анна", 2300, date, 5, true);
        System.out.println("Билеты равны: " + tickets[0].equals(copy));
        System.out.println("Хеш-коды совпадают: " + (tickets[0].hashCode() == copy.hashCode()));
    }
}
