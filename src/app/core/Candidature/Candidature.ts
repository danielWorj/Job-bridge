import { Offre } from "../Model/Offre";
import { candidat } from "./Candidat";
import { StatusCandidature } from "./StatusCandidature";

export interface Candidature{
    id :number ; 
    localDate : string ; 
    status : StatusCandidature; 
    candidat : candidat; 
    offre : Offre; 

}