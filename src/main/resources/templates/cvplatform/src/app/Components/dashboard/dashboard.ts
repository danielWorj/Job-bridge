import { Component, signal } from '@angular/core';
import { Offre } from '../../core/Model/Offre';
import { Candidature } from '../../core/Candidature/Candidature';
import { CandidatureService } from '../../core/Service/Candidature/candidature-service';
import { NgClass } from '@angular/common';

@Component({
  selector: 'app-dashboard',
  imports: [NgClass],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard {
  activeTab = 'recommended';

  constructor(private candidatureService : CandidatureService){
    this.getAlCandidatureByCandidature(); 
  }


  listCandidature = signal<Candidature[]>([]); 
  
  getAlCandidatureByCandidature(){
    //let id = parseInt(sessionStorage.getItem('idCandidat')!); 
    
    let id =  1; 
    this.candidatureService.getAllCandidature(id).subscribe({
      next:(data :Candidature[])=>{
        this.listCandidature.set(data); 

        console.log(`liste des candidatures`, this.listCandidature());
      }, 
      error:()=>{
        console.log('All candidature by candidat id : failed'); 
      }
    })
  }
}
