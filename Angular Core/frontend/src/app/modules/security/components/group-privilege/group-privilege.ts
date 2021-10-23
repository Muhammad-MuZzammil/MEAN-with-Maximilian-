

export interface GroupPrivilege {
    sysSeq: number;
    policySysSeq: number;
    groupSysSeq: number;
    tableId: number;
    taskId: number;

    expanded: boolean;
    selected: boolean;
    text: string;
    id: string;
    parentId?: string;
    items?: GroupPrivilege[];
}