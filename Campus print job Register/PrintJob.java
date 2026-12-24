public abstract class PrintJob implements Serializable{
	private String jobId;
	private String documentName;
	private int pages;

	public PrintJob(String jobId, String documentName, int pages){
		this.jobId = jobId;
		this.documentName = documentName;
		this.pages = pages;
	}
	public String getJobId(){
		return jobId;
	}
	public int getPages(){
		return pages;
	}
	public abstract String getType();

	public abstract int getCharges();

	public String toString(){
		return "Job ID:"+getJobId()+"Pages:"+getPages();
	}

}