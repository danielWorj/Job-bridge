import { Secteur } from "./Secteur";
import { TypeContrat } from "./TypeContrat";

export interface Offre {
    id : number ; 
    intitule : string ; 
    description : string ; 
    entreprise : string ; 
    localisation : string ; 
    salaireMin : number ; 
    salaireMax : number ; 
    date : string ;
    typeContrat:TypeContrat; 
    secteur: Secteur ;
    
}