package GaneshPakage;

import java.util.ArrayList;

public class RootForResource {
private int page;
private int per_page;
private int total;
private int total_pages;
private ArrayList<DataForResource> data;
private SupportForResource support;

public int getPage() {
	return page;
}

public int getPer_Page() {
	return per_page;
}

public int getTotal() {
	return total;
}

public int getTotal_Pages() {
	return total_pages;
}

public ArrayList<DataForResource> getData(){
	return data;
}

public SupportForResource getSupport() {
	return support;
}
}
