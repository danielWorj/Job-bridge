import { Routes } from '@angular/router';
import { Platform } from './Components/platform/platform';
import { Dashboard } from './Components/dashboard/dashboard';
import { Jobview } from './Components/jobview/jobview';

export const routes: Routes = [
    {
        path : "", 
        component : Platform
    }, 
    {
        path : "dashboard", 
        component : Dashboard
    }, 
    
    {
        path : "jobview", 
        component : Jobview
    }
];
