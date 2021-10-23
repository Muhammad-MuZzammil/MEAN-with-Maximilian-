import { Menu } from 'app/modules/common/components/Menu/menu';

export interface MenuState {
  menuData: Menu[];
  menuDataOriginal: Menu[];
  currentUrl: String;
  currentModule: string;
  currentfFldrCod: number;
  currentFldrKey: string;
  currentMenuSysSeq: number;
}
