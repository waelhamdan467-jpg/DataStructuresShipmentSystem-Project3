package application;

public class LogStock implements Comparable<LogStock> {

	private String type;
	private Shipment shipment;

	public LogStock(String type, Shipment shipment) {
		setType(type);
		setShipment(shipment);
	}

	public String getType() {
		return type;
	}

	public void setType(String actionType) {
		this.type = actionType;
	}

	public Shipment getShipment() {
		return shipment;
	}

	public void setShipment(Shipment shipment) {
		this.shipment = shipment;
	}

	@Override
	public String toString() {
		return type + "," + shipment;
	}

	@Override
	public int compareTo(LogStock o) {
		return this.type.compareToIgnoreCase(o.type);
	}

}
