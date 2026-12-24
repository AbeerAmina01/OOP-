public class ColorPrintJob implements Serializable{

	public ColorPrintJob(String jobId, String documentName, int pages){
		super(jobId, documentName, pages);
	}
@Override
	public String getType(){
		return "Color Print";
	}
@Override
	public int getCharges(){
		return 15*getPages()+20;
	}
@Override 
	public String toString(){}
	return "Job ID:"+getJobId()+"Pages:"+getPages()+"Type:"+getType()+"Charges:"+getCharges();

}