export interface Menu {
  id: number;
  text: String;
  routerPath: String;
  actionUrl: String;
  component: any;
  items?: Menu[];
  fldrCod: number;
  fldrKey: string;
}
