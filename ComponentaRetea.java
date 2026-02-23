package Tema1;

public abstract class ComponentaRetea implements Comparable<ComponentaRetea>{
	private String id;
	private boolean statusOperational;
	private String tip;

	public boolean getStatusOperational() {
		return statusOperational;
	}

	public void setStatusOperational(boolean statusOperational) {
		this.statusOperational = statusOperational;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}

	public String getTip() {
		return tip;
	}
	public void setTip(String tip) {
		this.tip = tip;
	}

	public int compareTo(ComponentaRetea o) {
		return 0;
	}
}
