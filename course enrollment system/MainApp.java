public class MainApp{
	private Stage stage;
	private FileManager fileManager;

	public MainApp(){
	 	fileManager = new FileManager("Student.txt");
}
	public void start(Stage stage){
		this.stage = stage;
		stage.setTitle("Course Enrollment System");
		showHome();
		stage.show();
	
}
		public void showHome(){
			HomeView home = new HomeView(this);
			stage.setscene(home.getScene());
	}
		public void showForm(){
			EnrollmentForm form = new EnrollmentForm(this,fileManager);
			stage.setScene(form.getScene());
	}
	public void showRecords(){
			RecordsWindow records = new RecordsWindow(fileManager);
			record.show();
	}
		
	public void main(String[] args){

}

}