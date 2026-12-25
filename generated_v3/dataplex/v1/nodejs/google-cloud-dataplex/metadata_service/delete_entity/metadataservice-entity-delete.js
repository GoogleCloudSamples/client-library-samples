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

// [START dataplex_v1_metadataservice_entity_delete]
'use strict';

const {MetadataServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new MetadataServiceClient();

/**
 * Deletes a Dataplex metadata entity after retrieving its current etag.
 *
 * @param {string} locationId - The Google Cloud region where the Dataplex lake is located.
 * @param {string} lakeId - The ID of the Dataplex lake containing the entity.
 * @param {string} zoneId - The ID of the Dataplex zone containing the entity.
 * @param {string} entityId - The user-provided ID of the metadata entity to delete.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteEntity(locationId, lakeId, zoneId, entityId, projectId) {
  const name = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/zones/${zoneId}/entities/${entityId}`;
  const maxAttempts = 3;

  for (let attempt = 1; attempt <= maxAttempts; attempt++) {
    try {
      // Retrieve the current entity to obtain its etag prior to deletion
      const [entity] = await client.getEntity({name, view: 'FULL'});
      const etag = entity.etag;

      await client.deleteEntity({name, etag});
      console.log(`Successfully deleted entity: ${name}`);
      return;
    } catch (err) {
      if (err.code === status.ABORTED && attempt < maxAttempts) {
        continue;
      }
      if (err.code === status.NOT_FOUND) {
        console.error(`error: Entity not found (${name}, project_id=${projectId}, location=${locationId}, lake_id=${lakeId}, zone_id=${zoneId}, entity_id=${entityId}): ${err.message}`);
      } else if (err.code === status.ABORTED) {
        console.error(`error: Concurrency conflict encountered (${name}, project_id=${projectId}, location=${locationId}, lake_id=${lakeId}, zone_id=${zoneId}, entity_id=${entityId}): ${err.message}`);
      } else {
        console.error(`error: Failed to delete entity (${name}, project_id=${projectId}, location=${locationId}, lake_id=${lakeId}, zone_id=${zoneId}, entity_id=${entityId}): ${err.message}`);
      }
      throw err;
    }
  }
}

module.exports = { deleteEntity };
// [END dataplex_v1_metadataservice_entity_delete]