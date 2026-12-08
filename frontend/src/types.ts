export interface Professional {
  id: number;
  name: string;
  specialty: string;
  city: string;
  address: string;
  bio: string;
  fee: number;
  latitude?: number | null;
  longitude?: number | null;
  distanceKm?: number | null;
}
export type ProfessionalSummary = Pick<Professional, 'id' | 'name' | 'specialty' | 'city' | 'address' | 'fee'>;
export type AppView = 'search' | 'appointments' | 'recherche' | 'espace' | 'admin' | 'pro';
export interface AppointmentHistoryEntry {
  action: string;
  label: string;
  createdAt: string;
}
export interface BookingChoice {
  professional: Professional;
  slot: Slot;
}
export interface Slot {
  id: number;
  professionalId: number;
  startsAt: string;
  endsAt: string;
}
export interface Appointment {
  id: number;
  slotId: number;
  professionalId: number;
  professionalName: string;
  specialty: string;
  address: string;
  city: string;
  startsAt: string;
  status: 'CONFIRMED' | 'CANCELLED';
}
export interface Identity {
  id: number;
  name: string;
  email: string;
  role: string;
}
export interface Clinic {
  slug: string;
  name: string;
  city: string;
  color: string;
}
export interface Page<T> {
  items: T[];
  page: number;
  size: number;
  total: number;
}
export interface Notice {
  id: number;
  message: string;
  createdAt: string;
}
export const specialties: Record<string, string> = {
  general: 'Médecine générale',
  cardiology: 'Cardiologie',
  dermatology: 'Dermatologie',
  dentistry: 'Chirurgie dentaire',
};
export const dateLabel = (date: string) =>
  new Intl.DateTimeFormat('fr-FR', { weekday: 'long', day: 'numeric', month: 'long', timeZone: 'Europe/Paris' }).format(
    new Date(date),
  );
export const timeLabel = (date: string) =>
  new Intl.DateTimeFormat('fr-FR', { hour: '2-digit', minute: '2-digit', timeZone: 'Europe/Paris' }).format(
    new Date(date),
  );
export interface PlatformClinic {
  slug: string;
  name: string;
  city: string;
  color: string;
  practitioners: number;
  appointments30d: number;
  createdAt: string;
}
export interface ClinicStats {
  patients: number;
  practitioners: number;
  slots: number;
  appointments: number;
}
export interface ClinicLog {
  id: number;
  action: string;
  label: string;
  appointmentId: number;
  practitioner: string;
  createdAt: string;
}
export interface PlatformEvent {
  id: number;
  action: string;
  label: string;
  actorEmail: string;
  clinicSlug: string;
  clinicName: string;
  createdAt: string;
}
export interface ClinicDetails {
  slug: string;
  name: string;
  city: string;
  address: string | null;
  color: string;
  hasLogo: boolean;
}
export interface ClinicPractitioner {
  id: number;
  name: string;
  specialty: string;
}
/** An appointment as platform administrators see it: the patient is only a pseudonym. */
export interface CalendarEntry {
  id: number;
  startsAt: string;
  patient: string;
  status: string;
}

export interface consul {
  medicine: string;
  dosage: string;
  duration: number;
}