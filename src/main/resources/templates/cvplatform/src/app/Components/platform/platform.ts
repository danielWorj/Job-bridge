import { Component, signal } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { ResponseServer } from '../../core/Model/ResponseServer';
import { CandidatureService } from '../../core/Service/Candidature/candidature-service';
import { Secteur } from '../../core/Model/Secteur';
import { GeneralService } from '../../core/Service/General/general-service';
import { Offre } from '../../core/Model/Offre';

@Component({
  selector: 'app-platform',
  imports: [ReactiveFormsModule],
  templateUrl: './platform.html',
  styleUrl: './platform.css',
})
export class Platform {
  candidatureForm!:FormGroup; 
  constructor(private fb:FormBuilder, private candidatureService : CandidatureService , private generalService : GeneralService){
    this.candidatureForm = this.fb.group({
      id : new FormControl(), 
      nom : new FormControl(), 
      prenom : new FormControl(), 
      email : new FormControl(), 
      password : new FormControl(), 
      telephone : new FormControl(), 
      anneeexperience : new FormControl(), 
      cv : new FormControl(), 
      secteur : new FormControl(), 
    }); 

 
    this.getCurrentDate(); 

    this.FetchAllSecteur(); 


  }

 
  showImage = signal<boolean>(false);
  cvFile!:File;
  fichierUrl=signal<string>('');
  fileName = signal<string>('');

  onSelectImage(e :any){
    this.showImage.set(true);
    if (e.target.files) {
      let reader = new FileReader();
      reader.readAsDataURL(e.target.files[0]);

      reader.onload=(event :any)=>{

        this.fichierUrl.set(event.target.result) ;

        this.cvFile = e.target.files[0];

        this.fileName.set(this.cvFile.name); 

        console.log('Nom du fichier :'+this.fileName); 
      }

   }
  }
  messageErrorPassword=signal<string>('');
  showErrormessage=signal<boolean>(false); 
  showaccountIsCreated = signal<boolean>(false); 
  createAccount(){

    this.correspondancePassword(this.password(), this.confirmpassword());

    if (this.password()!=this.confirmpassword()) {
      this.showErrormessage.set(true); 
      this.messageErrorPassword.set("Les mots de passes ne correspondent pas.")
    }else{
      const formData : FormData = new FormData(); 

      this.candidatureForm.controls['password'].setValue(this.passwordToStore); 

      formData.append("cv", this.cvFile); 
      formData.append("candidat", JSON.stringify(this.candidatureForm.value)); 

        console.log(this.candidatureForm.value) ; 
      this.candidatureService.candidature(formData).subscribe({
        next: (data: ResponseServer) => {
          if (data.status) {
            this.candidatureForm.reset();
            this.showaccountIsCreated.set(true); 
          }
        },
        error: () => {
          console.log('create secteur : failed');
        }
      })
    }
  }

   currentDateString = signal(''); 
  getCurrentDate(){
    const currentDate: Date = new Date();

  // Example 1: US English (Month/Day/Year)
  const usDate = new Intl.DateTimeFormat('en-US').format(currentDate); 

  this.currentDateString.set(usDate); 
  
  console.log(usDate);

  }


  listSecteur = signal<Secteur[]>([]);
  
  FetchAllSecteur(){
    this.generalService.fetchAllSecteur().subscribe({
      next : (data : Secteur[])=>{
        this.listSecteur.set(data);
      }, 
      error:()=>{
        console.log('Fecth secteur : failed');
      }
    })
  }

  passwordToStore = signal<string>(''); 

  password=signal<string>(''); 
  passwordChange(e:any){
    this.password.set(e.target.value);
    console.log('mot de passe : '+this.password()) ;
  }

  confirmpassword=signal<string>(''); 
  confirmPasswordChange(e:any){
    this.confirmpassword.set(e.target.value); 
    console.log('confirmer le mot de passe : '+this.confirmpassword()) ;

    this.correspondancePassword(this.password(), this.confirmpassword()); 
  }

  correspondancePassword(pass:string , cpass : string){
    if (pass!='' && cpass !='') {
      console.log('Confirmation de mot de passe'); 

      if (pass!=cpass) {
          this.showErrormessage.set(true); 
          this.messageErrorPassword.set("Les mots de passes ne correspondent pas.")
        
      }else{
        this.showErrormessage.set(false);
        this.passwordToStore.set(pass); 
      }
    }else{
      alert('Remplir la case du mot de passe et celle du confirm mot de passe'); 
    }
  }


  // getTextForPdf(){
  //   const formData : FormData = new FormData();

  //   formData.append("file", this.cvFile);
  //   this.candidatureService.extractTextFromCv(formData).subscribe({
  //     next: (data:any) => {
  //         //console.log('Texte extrait : '+data); 
  //         console.log('Extraction de texte : success');
  //     },
  //     error: () => {
  //       console.log('Extraction de texte : failed');
  //     }
  //   })
  // }

  getTextForPdf(){
    const formData : FormData = new FormData();
    formData.append("file", this.cvFile);
    this.candidatureService.extractTextFromCv(formData).subscribe({
      next: (data:any) => {
          console.log('Texte extrait : '+data); 
          console.log('Extraction de texte : success');
      },
      error: () => {
        console.log('Extraction de texte : failed');
      }
    })
  }

  getPointsToImproveCv(){
    let fileName = "cv.pdf";
    this.candidatureService.getPointsToImproveCv(fileName).subscribe({
      next: (data:any[]) => {

        for (let j = 0; j < data.length; j++) {
          console.log('Point a ameliorer '+(j+1)+' : '+data[j].intitule);
          
        }
         
      },
      error: () => {
        console.log('Analyse IA : failed');
      }
    }); 
  }
 
}
