export type itemType = 'ACTIVE' | 'PASSIVE';
export type SynergyType = 'good' | 'baa' | 'Neutral' | 'OVERRIDE';

export interface item {
    character: number;
    gameCharacter: string;
    nameKo: string;
    nameEn: string;
    isTainted: boolean;
}

export interface ItemPoolEntry {
    pool: string;
    weight: number;
}

export interface ItemSynergySUmmary {
    synergyId: number;
    targetItemId: number;
    targetItemnameKo: string;
    synergyType: SynergyType;
    title?: string;
    description: string;
}

export interface ItemSynergyDetail {
    itemid: number;
    gameItemcode: number;
    nameko: string;
    nameEn: string;
    itemType: itemType;
    quantity: number;
    chargeType?: string | null;
    maxCharges?: number | null;
    unlockDesc?: string | null;
    pickupQuote?: string | null;
    description: string;
    iconUrl?: string | null;
    tags: string[];
    pools: ItemPoolEntry[];
    synergies: ItemSynergySUmmary[];
}