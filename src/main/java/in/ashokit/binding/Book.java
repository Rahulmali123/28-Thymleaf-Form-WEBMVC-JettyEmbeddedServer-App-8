package in.ashokit.binding;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book 
{
	private String bookName;
	
	private String authorName;
	
	private String bookPrice;
}
