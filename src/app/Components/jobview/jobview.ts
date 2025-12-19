import { Component, signal } from '@angular/core';
import { GeneralService } from '../../core/Service/General/general-service';
import { Avantage } from '../../core/Model/Avantage';
import { Competence } from '../../core/Model/Competence';
import { Technologie } from '../../core/Model/Technologie';
import { Offre } from '../../core/Model/Offre';
import { FormBuilder, FormControl, FormGroup } from '@angular/forms';
import { CandidatureService } from '../../core/Service/Candidature/candidature-service';
import { ResponseServer } from '../../core/Model/ResponseServer';

@Component({
  selector: 'app-jobview',
  imports: [],
  templateUrl: './jobview.html',
  styleUrl: './jobview.css',
})
export class Jobview {
  applyJobForm!:FormGroup; 

  constructor(private fb:FormBuilder, private configurationService :GeneralService ,  private candidatureService : CandidatureService ){
    
    this.getAllOffre();

    this.applyJobForm = this.fb.group({
      id : new FormControl(), 
      localDate : new FormControl(), 
      status : new FormControl(), 
      candidat : new FormControl(), 
      offre : new FormControl(), 

    });

  }

   idOffreSelected = signal<number>(0); 

  displayDetailOffre(){
    this.getAllCompetenceByOffre(this.idOffreSelected()); 
    this.getAllAvantageByOffre(this.idOffreSelected()); 
    this.getAllTechnologieByOffre(this.idOffreSelected()); 
  }

  listOffre = signal<Offre[]>([]); 
  getAllOffre(){
     this.configurationService.fetchAllOffre().subscribe({
      next:(data:Offre[])=>{
        this.listOffre.set(data); 

        console.log(this.listCompetence());
      }, 
      error:()=>{
        console.log('Get all competence by offre : failed'); 
      }
    })
  }

  listCompetence=signal<Competence[]>([]); 
  getAllCompetenceByOffre(id:number){
     this.configurationService.fetchAllCompetenceByOffre(id).subscribe({
      next:(data:Competence[])=>{
        this.listCompetence.set(data); 

        console.log(this.listCompetence());
      }, 
      error:()=>{
        console.log('Get all competence by offre : failed'); 
      }
    })
  }


  listAvantage=signal<Avantage[]>([]); 

  getAllAvantageByOffre(id:number){
     this.configurationService.fetchAllAvantageByOffre(id).subscribe({
      next:(data:Avantage[])=>{
        this.listAvantage.set(data); 

        console.log(this.listAvantage());
      }, 
      error:()=>{
        console.log('Get all avantage by offre : failed'); 
      }
    })
  }

 

  listTechnologie=signal<Avantage[]>([]); 

  getAllTechnologieByOffre(id:number){
     this.configurationService.fetchAllTechnologieByOffre(id).subscribe({
      next:(data:Technologie[])=>{
        this.listTechnologie.set(data); 

        console.log(this.listTechnologie());
      }, 
      error:()=>{
        console.log('Get all technologie by offre : failed'); 
      }
    })
  }

 
  showDetail=signal<boolean>(false);
  offreSelected = signal<Offre>({
    id: 0,
    intitule: '',
    description: '',
    entreprise: '',
    localisation: '',
    salaireMin: 0,
    salaireMax: 0,
    date: '',
    typeContrat: null as any,
    secteur: null as any
  });

  findDetailOffre(o:Offre){

    this.showDetail.set(true);
    this.offreSelected.set(o);

    this.getAllCompetenceByOffre(o.id);
    this.getAllAvantageByOffre(o.id);
    this.getAllTechnologieByOffre(o.id);
  }

  applyingForAJob(){
    //On va prendre des ids de 1 q 3

    const min = 1 ; 
    const max = 3 ; 

    const randomNumber = Math.floor(Math.random()*(max - min+1))+min ; 

    console.log(`Nombre aleatoire `, randomNumber); 

    let idCandidat = sessionStorage.getItem('idCandidat'); 

    console.log(`id candidat : `, idCandidat); 

    let id = 0 ; 
    let lastValueOfId = id ; 
    if (idCandidat==null) {
      id = randomNumber; 

      if (lastValueOfId==id) {
        alert('Memme valeur'); 
        
      }
    }else {
      id = parseInt(idCandidat); 
      
    }


    const formData:FormData = new FormData(); 

    this.applyJobForm.controls['offre'].setValue(this.offreSelected().id);
    this.applyJobForm.controls['candidat'].setValue(id);
    //Status de candidature : 1 (En cours d'examination)
    this.applyJobForm.controls['status'].setValue(1);

    formData.append("candidature", JSON.stringify(this.applyJobForm.value)); 

    this.candidatureService.applyToAJob(formData).subscribe({
      next:(data :ResponseServer)=>{
        if(data.status){
          alert('Votre candidature a bien ete enregistre'); 
        }
      },
      error :()=>{
        console.log('Create Candidature failed: false');
      }
    });
  }
  
}
