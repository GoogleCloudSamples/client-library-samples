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

// [START dataplex_v1_metadataservice_entity_update]
'use strict';

const {MetadataServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new MetadataServiceClient();

/**
 * Updates an existing Dataplex metadata entity.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, us-central1).
 * @param {string} lakeId - The Dataplex lake identifier.
 * @param {string} zoneId - The Dataplex zone identifier.
 * @param {string} entityId - The Dataplex entity identifier.
 */
async function updateEntity(projectId, locationId, lakeId, zoneId, entityId) {
  try {
    const entityName = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/entities/${entityId}`;

    // Retrieve the existing entity with full view to obtain current metadata, schema, and etag
    const [existingEntity] = await client.getEntity({
      name: entityName,
      view: 'FULL',
    });

    // MetadataService.UpdateEntity requires a full resource update
    const entity = {
      ...existingEntity,
      name: entityName,
      description: 'Updated entity description',
    };

    const [response] = await client.updateEntity({
      entity,
    });

    console.log(`Updated entity: ${response.name}`);
    console.log(`Asset: ${response.asset}`);
    console.log(`Description: ${response.description}`);
    console.log(`System: ${response.system}`);
  } catch (err) {
    const context = `project=${projectId} location=${locationId} lake=${lakeId} zone=${zoneId} entity=${entityId}`;
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Entity not found (${context}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed (${context}): ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Entity already exists (${context}): ${err.message}`);
    } else {
      console.error(`error: Failed to update entity (${context}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateEntity };
// [END dataplex_v1_metadataservice_entity_update]