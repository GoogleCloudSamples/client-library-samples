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

'use strict';

// [START datamigration_v1_datamigrationservice_mappingrules_list]

const {DataMigrationServiceClient} = require('@google-cloud/dms');
const {status} = require('@grpc/grpc-js');

const client = new DataMigrationServiceClient();

/**
 * Lists mapping rules in a conversion workspace.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the conversion workspace is located.
 * @param {string} conversionWorkspaceId - The ID of the conversion workspace.
 */
async function listMappingRules(projectId, locationId, conversionWorkspaceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/conversionWorkspaces/${conversionWorkspaceId}`;

    const [mappingRules] = await client.listMappingRules({
      parent,
    });

    console.log(`Listed mapping rules for conversion workspace: ${conversionWorkspaceId}`);
    if (mappingRules.length === 0) {
      console.log('No mapping rules found.');
    } else {
      for (const rule of mappingRules) {
        console.log(`Mapping rule: ${rule.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListMappingRules request failed for conversion workspace ${conversionWorkspaceId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datamigration_v1_datamigrationservice_mappingrules_list]

module.exports = { listMappingRules };