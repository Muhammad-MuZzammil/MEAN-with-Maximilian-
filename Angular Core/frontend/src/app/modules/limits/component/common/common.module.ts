export class CommonComponent {
  constructor() {}

  filterCBLimit(gridData: any) {
    let gridIntermediateDS = [];
    let gridDataSource = [];
    let shdTempList = [];

    for (let i = 0; i < gridData.content.length; i++) {
      if (gridData.content[i].lmtEntitySysSeq != 100) {
        gridIntermediateDS.push(gridData.content[i]);
      }
    }

    //--SHD_A--
    for (let j = 0; j < gridIntermediateDS.length; j++) {
      if (gridIntermediateDS[j].prntDETSysSeq != null) {
        //  //commentRemoved("filterLmtType: ",this.gridIntermediateDS[j].prntDETSysSeq)
        shdTempList.push(gridIntermediateDS[j]);
      }
    }

    for (let j = 0; j < gridIntermediateDS.length; j++) {
      var flag = false;
      for (let x = 0; x < shdTempList.length; x++) {
        //   //commentRemoved("shdList: " + x + "=:",this.shdTempList[x].prntDETSysSeq)
        //   //commentRemoved("Inter: " + j + "=:",this.gridIntermediateDS[j].sysSeq)
        //   //commentRemoved("Result ", parseInt(this.gridIntermediateDS[j].sysSeq)  == parseInt(this.shdTempList[x].prntDETSysSeq))
        if (
          parseInt(gridIntermediateDS[j].sysSeq) ==
          parseInt(shdTempList[x].prntDETSysSeq)
        ) {
          flag = true;

          break;
        }
      }
      if (flag == false) {
        gridDataSource.push(gridIntermediateDS[j]);
      }
    }
    //---
    return gridDataSource;
  }
}
