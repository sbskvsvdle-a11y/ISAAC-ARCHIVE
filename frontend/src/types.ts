export type ItemType = 'ACTIVE' | 'PASSIVE';
export type SynergyType = 'GOOD' | 'BAD' | 'NEUTRAL' | 'OVERRIDE';

export interface CharacterSummary {
  characterId: number;
  gameCharCode: string;
  nameKo: string;
  nameEn: string;
  isTainted: boolean;
}

export interface ItemPoolEntry {
  poolName: string;
  weight: number;
}

export interface ItemSynergySummary {
  synergyId: number;
  targetItemId: number;
  targetItemNameKo: string;
  synergyType: SynergyType;
  title?: string;
  description: string;
}

export interface ItemRecord {
  itemId: number;
  gameItemCode: number;
  nameKo: string;
  nameEn: string;
  itemType: ItemType;
  quality: number;
  chargeType?: string | null;
  maxCharges?: number | null;
  unlockDesc?: string | null;
  pickupQuote?: string | null;
  description: string;
  iconUrl?: string | null;
  tags: string[];
  pools: ItemPoolEntry[];
  synergies: ItemSynergySummary[];
}
