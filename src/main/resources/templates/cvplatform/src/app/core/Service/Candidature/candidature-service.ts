import { Injectable } from '@angular/core';
import { ResponseServer } from '../../Model/ResponseServer';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CvPlatform } from '../../Constants/EndPoints';
import { Candidature } from '../../Candidature/Candidature';

@Injectable({
  providedIn: 'root',
})
export class CandidatureService {
   constructor(private http:HttpClient){}

   getAllCandidature(id : number):Observable<Candidature[]>{
    return this.http.get<Candidature[]>(CvPlatform.candidature.all+id); 
   }

  candidature(request:any):Observable<ResponseServer>{
    return this.http.post<ResponseServer>(CvPlatform.candidature.create, request); 
  }


  applyToAJob(request:any):Observable<ResponseServer>{
    return this.http.post<ResponseServer>(CvPlatform.applyForAJob.create, request); 
  }

  extractTextFromCv(request:any):Observable<any>{
    return this.http.post<any>(CvPlatform.Extract.TextFromCv, request); 
  }

  getPointsToImproveCv(cvname:string):Observable<any[]>{
    return this.http.get<any[]>(CvPlatform.AnylyseIA.analyseCv+'?cv='+cvname); 
  }
}

