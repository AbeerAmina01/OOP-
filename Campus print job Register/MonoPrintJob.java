public class MonoPrintJob extends PrintJob implements Serializable{
	
	public MonoPrintJob(String jobId, String documentName, int pages){
		super(jobId, documentName,pages);
	}
@Override 
	public String getType(){
		return "Black and White";
	}
@Override 
	public int getCharges(){
		return getPages()*5;
	}
@Override 
	public String toString(){}
	return "Job ID:"+getJobId()+"Pages:"+getPages()+"Type:"+getType()+"Charges:"+getCharges();
}