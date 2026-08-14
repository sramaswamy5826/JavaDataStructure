package performance;

@Data
public class ReportDTO {
	private final Long investmentId;
	private final LocalDate date;
	private final String firmName;
	
	private final List<Item> investmentItems;
	
	@Data
	public static class Item{
		private final Long productId;
		private final String productName;
		private final Integer quantity;
	}	
}
