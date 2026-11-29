export type ItemType = 'ACTIVE' | 'pASSIVE';
export type SynergyType = 'Good' | 'BAD' | 'NEUTRAL' | 'OVERRIDE';

export interface CharacterSummary {
    characterid: number;
    gameCharCode : string;
    nameKo: string;
    nameEn: string;
    isTainted: boolean;
}

export interface ItemPoolEntry{
    poolName: string;
    weight : number;
}

export interface itemSYnergySummery{
    synergyId : number;
    targetItemId: number;
    targetItemNameKo: string;
    synergyType: SynergyType;
    title?: string;
    description: string;
}

export interface ItemRecord {
    itemId: number;
    gameItemCode: number;
    nameko: string;
    nameEn: string;
    itemType: ItemType;
    quality: number;
    chargeType?: string | null;
    maxCharges?: number | null;
    nulockDesc?: string | null;
    pickupQuotr?: string | null;
    description: string;
    iconUrl?: string | null;
    tegs: string[];
    pools: ItemPoolEntry[];
    synergies: itemSYnergySummery[];

}

