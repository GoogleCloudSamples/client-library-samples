/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START dataplex_v1_metadataservice_entity_get]
'use strict';

const {MetadataServiceClient} = require('@google-cloud/dataplex');

const client = new MetadataServiceClient({fallback: 'rest'});

/**
 * Retrieves a Dataplex metadata entity.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex resources reside.
 * @param {string} lakeId - The ID of the Dataplex lake.
 * @param {string} zoneId - The ID of the Dataplex zone.
 * @param {string} entityId - The ID of the metadata entity to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getEntity(locationId, lakeId, zoneId, entityId, projectId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/entities/${entityId}`;
    const request = {
      name,
    };

    const [entity] = await client.getEntity(request);

    console.log(`Entity name: ${entity.name}`);
    console.log(`Type: ${entity.type}`);
    console.log(`Data path: ${entity.dataPath}`);
    console.log(`System: ${entity.system}`);
  } catch (err) {
    console.error(
      `error: failed to get entity ${entityId} in project ${projectId}, location ${locationId}, lake ${lakeId}, zone ${zoneId}: ${err.message}`,
    );
    throw err;
  }
}

module.exports = { getEntity };
// [END dataplex_v1_metadataservice_entity_get]